// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.Window;
import android.widget.FrameLayout;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_uploadMedia;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // cqc
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull N0;
        TLRPC.Document document;
        int i;
        byte b = 5;
        boolean z = true;
        boolean z2 = false;
        int i2 = 0;
        switch (this.a) {
            case 0:
                sd sdVar = (sd) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (sdVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    de deVar = sdVar.o;
                    qm0 qm0Var = deVar.E0;
                    if (qm0Var != null) {
                        qm0Var.updateColors();
                        deVar.Y0.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.trim());
                    bm.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i3 = 0;
                    for (int i4 = 0; i4 < uRLSpanArr.length; i4++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i4]), length);
                        i3 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i4]), i3);
                    }
                    oVar.i0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length <= 0 || length != 0 || i3 <= 0) && (uri == null || uri.getScheme() == null)) {
                        ib.b(activity, str);
                        qw0 webView = mVar.getWebView();
                        String str2 = x6a.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = s11.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str);
                        break;
                    }
                }
                break;
            case 2:
                o oVar2 = (o) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                pk7.u1(oVar2.Y).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    pk7.u1(oVar2.Y).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.N1 = new xt(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 3:
                f00 f00Var = (f00) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(f00Var.getContext(), (k0c) this.d, f00Var.c2, (List) obj).show();
                break;
            case 4:
                q00 q00Var = (q00) this.b;
                boolean[] zArr = (boolean[]) this.c;
                k0c k0cVar = (k0c) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (q00Var.d2 != null) {
                    new p5(q00Var.getContext(), k0cVar, q00Var.d2, list).show();
                    q00Var.dismiss();
                    break;
                }
                break;
            case 5:
                p30 p30Var = (p30) this.b;
                de deVar2 = (de) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    deVar2.dismiss();
                    break;
                } else {
                    TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia = new TLMethod_messages_uploadMedia();
                    tLMethod_messages_uploadMedia.peer = pk7.u1(p30Var.a).l1(znc.h(p30Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tLMethod_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(p30Var.a).sendRequest(tLMethod_messages_uploadMedia, new km(p30Var, deVar2, true ? (byte) 1 : (byte) 0));
                    break;
                }
            case 6:
                vw0 vw0Var = (vw0) this.b;
                String str5 = (String) this.c;
                sw0 sw0Var = (sw0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    vw0Var.u(sw0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 7:
                fi1 fi1Var = (fi1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                cqc cqcVar = (cqc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                fi1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                fi1Var.a(tL_premium_myBoosts);
                cqcVar.a(fi1Var);
                break;
            case 8:
                zv1 zv1Var = (zv1) this.b;
                ac7 ac7Var = (ac7) this.c;
                fc7 fc7Var = (fc7) this.d;
                Long l = (Long) obj;
                if (ac7Var != null) {
                    ArrayList arrayList2 = ac7Var.d;
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        if (!zv1Var.getSendMessagesHelper().j0(l.longValue(), (fc7) arrayList2.get(i5), false)) {
                            z = false;
                        }
                        i5++;
                        z = z;
                    }
                    if (z && zv1Var.h4 == 0) {
                        zv1Var.ca(false);
                        break;
                    }
                } else if (zv1Var.getSendMessagesHelper().j0(l.longValue(), fc7Var, false)) {
                    zv1Var.Ld(false);
                    if (zv1Var.h4 == 0) {
                        zv1Var.ca(false);
                        break;
                    }
                }
                break;
            case 9:
                zv1 zv1Var2 = (zv1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (zv1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", yx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f2 = zv1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                u03 u03Var = new u03();
                                u03Var.a = split[2];
                                String str7 = split[0];
                                u03Var.c = str7;
                                u03Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str8, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(u03Var);
                            } else {
                                bufferedReader.close();
                                String str9 = f2.phone;
                                int i6 = 4;
                                while (true) {
                                    if (i6 >= 1) {
                                        List list3 = (List) hashMap.get(str9.substring(0, i6));
                                        if (list3 == null || list3.size() <= 0) {
                                            i6--;
                                        } else {
                                            String str10 = ((u03) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = ho4.x("+", str10, str6);
                                            z2 = true;
                                        }
                                    }
                                }
                                if (!z2) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str6.startsWith("0")) {
                                        str6 = str6.substring(1);
                                    }
                                    str6 = ho4.x("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    zv1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 10:
                ((zv1) this.b).i9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 11:
                jv1 jv1Var = (jv1) this.b;
                de deVar3 = (de) this.c;
                yd2 yd2Var = (yd2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                deVar3.b(200L);
                boolean z3 = jv1Var.a.getMessagesController().n4.l.f && !TextUtils.isEmpty(jv1Var.a.getMessagesController().n4.e3.f);
                boolean z4 = (contentsettings == null || !contentsettings.sensitive_can_change) && z3;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(jv1Var.a.getParentActivity());
                if (z3) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    dj2 dj2Var = new dj2(1, jv1Var.a.getResourceProvider(), jv1Var.a.getParentActivity());
                    dj2Var.setBackground(p0c.L0(false));
                    dj2Var.e(wi6.M0(2131748151, null), "", zArr2[0], false, false);
                    dj2Var.setPadding(wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                    frameLayout.addView(dj2Var, n6f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    dj2Var.setOnClickListener(new xe(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jv1Var.a.getResourceProvider(), jv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = wi6.M0(2131748142, null);
                alertDialog$Builder.a.U = wi6.M0(z4 ? 2131748144 : 2131748145, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                alertDialog$Builder.g(wi6.M0(z4 ? 2131748143 : 2131752564, null), null);
                if (!z4) {
                    alertDialog$Builder.j(wi6.M0(2131748150, null), new mg(jv1Var, yd2Var, zArr2, z3, contentsettings));
                }
                jv1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 12:
                jv1 jv1Var2 = (jv1) this.b;
                fc7 fc7Var2 = (fc7) this.c;
                tu1 tu1Var = (tu1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    zv1 zv1Var3 = jv1Var2.a;
                    int G0 = fc7Var2.G0();
                    TLRPC.MessageMedia r1 = fc7.r1(fc7Var2.k);
                    if (r1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) r1).game_outcome;
                    }
                    y0 y0Var = new y0(jv1Var2, fc7Var2, (byte) 26);
                    int i7 = g2b.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = pk7.u1(zv1Var3.getCurrentAccount()).q5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        i31 i31Var = new i31(zv1Var3.getContext(), zv1Var3.getResourceProvider());
                        i31Var.a.setScaleX(1.25f);
                        i31Var.a.setScaleY(1.25f);
                        if (G0 == 1) {
                            i31Var.a.setImageResource(R.drawable.dice1);
                        } else if (G0 == 2) {
                            i31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            fd9 fd9Var = i31Var.a;
                            if (G0 == 3) {
                                fd9Var.setImageResource(R.drawable.dice3);
                            } else if (G0 == 4) {
                                fd9Var.setImageResource(R.drawable.dice4);
                            } else if (G0 == 5) {
                                fd9Var.setImageResource(R.drawable.dice5);
                            } else if (G0 == 6) {
                                fd9Var.setImageResource(R.drawable.dice6);
                            } else {
                                fd9Var.setScaleX(0.8f);
                                i31Var.a.setScaleY(0.8f);
                                i31Var.a.setImageDrawable(sy3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wi6.M0(2131744717, null));
                        spannableStringBuilder2.append((CharSequence) fbb.L0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) i61.b(wi6.M0(2131744715, null), new qma((Object) zv1Var3, (Object) y0Var, (byte) 15), zv1Var3.getResourceProvider(), null));
                        bm.F2(i31Var.b);
                        h61 h61Var = new h61(zv1Var3.getContext());
                        i31Var.b = h61Var;
                        h61Var.setSingleLine();
                        i31Var.b.setTypeface(Typeface.SANS_SERIF);
                        i31Var.b.setTextSize(1, 15.0f);
                        i31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        i31Var.b.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                        i31Var.addView(i31Var.b, n6f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        i31Var.b.setText(fbb.T0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        r1c.G(i31Var.b, p0c.pj, zv1Var3.getResourceProvider());
                        i31Var.setTextColor(p0c.u0(p0c.qj, zv1Var3.getResourceProvider()));
                        i31Var.b.setSingleLine(false);
                        i31Var.b.setMaxLines(2);
                        z31 z31Var = new z31(zv1Var3.getResourceProvider(), zv1Var3.getContext(), true);
                        z31Var.e(wi6.M0(2131744716, null));
                        z31Var.b = new fr9(y0Var, j, (byte) 2);
                        i31Var.setButton(z31Var);
                        j41.b0(zv1Var3).b(i31Var, 2750).j();
                        break;
                    }
                } else {
                    tu1Var.run();
                    break;
                }
                break;
            case 13:
                q82 q82Var = (q82) this.b;
                zv1 zv1Var4 = (zv1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (zv1Var4.U7()) {
                    dk.J(zv1Var4.getParentActivity(), zv1Var4.a(), new cf((Object) q82Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    q82Var.v0.c(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    q82Var.d.V(true);
                    break;
                }
            case 14:
                ((om3) this.b).d4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 15:
                om3 om3Var = (om3) this.b;
                de deVar4 = (de) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                deVar4.r(150L);
                Boolean bool4 = om3Var.H.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    om3Var.getMessagesController().k(l3.longValue(), om3Var.getMessagesController().Z1(Long.valueOf(om3Var.I)), null, om3Var, false, runnable, new oe(runnable, (byte) 11));
                    break;
                }
                break;
            case 16:
                m44 m44Var = (m44) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList6 = (ArrayList) obj;
                int size = arrayList6.size();
                while (i2 < size) {
                    Object obj2 = arrayList6.get(i2);
                    i2++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet n0 = uz6.e0(m44Var.a.G.d1).n0(uz6.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new g44(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 17:
                lb4 lb4Var = (lb4) this.b;
                kb4 kb4Var = (kb4) this.c;
                fc7 fc7Var3 = (fc7) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                lb4Var.b.put(kb4Var.b, tL_factCheck);
                fc7Var3.k.factcheck = tL_factCheck;
                break;
            case 18:
                Utilities.d.b(new hp1((vg4) this.b, (String) this.c, (String) this.d, (khb) obj, (byte) 17));
                break;
            case 19:
                c cVar = (c) this.b;
                vpc vpcVar = (vpc) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    vpcVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.Q.put(str11, walletuseraddress);
                    vpcVar.a(walletuseraddress, null);
                    break;
                }
            case 20:
                c cVar2 = (c) this.b;
                cqc cqcVar2 = (cqc) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, cqcVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 21:
                u95 u95Var = (u95) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    u95Var.k(walletstakinginfo);
                } else {
                    u95Var.p();
                    u95Var.j(true);
                }
                cVar3.O();
                break;
            case 22:
                pb5 pb5Var = (pb5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                b82 b82Var = (b82) this.d;
                pb5Var.getClass();
                bm.g3(new hp1(pb5Var, tonconnectsession, (String) obj, b82Var, (byte) 25));
                break;
            case 23:
                pb5 pb5Var2 = (pb5) this.b;
                lb5 lb5Var = (lb5) this.c;
                a92 a92Var = (a92) this.d;
                String str12 = (String) obj;
                pb5Var2.getClass();
                lb5Var.p = !lb5Var.n && !pb5Var2.i(lb5Var) && pb5Var2.A(lb5Var) && str12 == null;
                a92Var.a(null, str12);
                break;
            case 24:
                pb5 pb5Var3 = (pb5) this.b;
                lb5 lb5Var2 = (lb5) this.c;
                cqc cqcVar3 = (cqc) this.d;
                String str13 = (String) obj;
                lb5Var2.m = false;
                if (lb5Var2.r == null && pb5Var3.g == lb5Var2) {
                    pb5Var3.g = null;
                }
                cqcVar3.a(str13);
                break;
            case 25:
                qb6 qb6Var = (qb6) this.b;
                rh6 rh6Var = (rh6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                rh6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    qb6Var.S1.boosts++;
                    if (qb6Var.Y1 == 32 && (N0 = pk7.u1(qb6Var.a).N0(-qb6Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    qb6Var.g1();
                    qb6Var.m1(tL_premium_boostsStatus2, qb6Var.V1);
                    fi1 fi1Var2 = qb6Var.T1;
                    fi1Var2.m = qb6Var.S1.next_level_boosts <= 0;
                    fi1Var2.l = true;
                    fi1Var2.a(tL_premium_myBoosts2);
                    qb6Var.i1();
                    break;
                }
                break;
            case 26:
                jd6 jd6Var = (jd6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                hd5 hd5Var = (hd5) this.d;
                Long l4 = (Long) obj;
                TLRPC.User Z1 = l4 == null ? null : pk7.u1(jd6Var.b).Z1(l4);
                userArr[0] = Z1;
                if (Z1 == null) {
                    jd6Var.c();
                    m0c.x(null, 2131747731, jd6.d(), null);
                    break;
                } else {
                    hd5Var.run();
                    break;
                }
            case 27:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                ly6 ly6Var = (ly6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    ly6Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            case 28:
                String str14 = (String) this.b;
                mf0 mf0Var = (mf0) this.c;
                String str15 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = sy3.j(str14, null);
                    for (int i8 = 0; i8 < j2.size(); i8++) {
                        ((qy3) j2.get(i8)).c = sy3.c(((qy3) j2.get(i8)).c.toString());
                    }
                    int i9 = 0;
                    while (true) {
                        if (i9 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i9);
                            int size2 = j2.size();
                            int i10 = 0;
                            while (i10 < size2) {
                                Object obj3 = j2.get(i10);
                                i10++;
                                qy3 qy3Var = (qy3) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(sy3.c(tL_messages_stickerSet.packs.get(i).emoticon), qy3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i9++;
                    }
                    if (document != null) {
                        mf0Var.q(gu5.b(document), str15, os3.f(document, p0c.g6, 0.2f, null), document);
                        mf0Var.invalidate();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr4 = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                tg7 tg7Var = (tg7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr4[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    bm.g3(tg7Var);
                    break;
                }
                break;
        }
    }
}
