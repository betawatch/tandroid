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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sd implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // yvc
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
                td tdVar = (td) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (tdVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    ee eeVar = tdVar.o;
                    hn0 hn0Var = eeVar.H0;
                    if (hn0Var != null) {
                        hn0Var.updateColors();
                        eeVar.b1.invalidate();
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
                    cm.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i3 = 0;
                    for (int i4 = 0; i4 < uRLSpanArr.length; i4++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i4]), length);
                        i3 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i4]), i3);
                    }
                    oVar.l0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length <= 0 || length != 0 || i3 <= 0) && (uri == null || uri.getScheme() == null)) {
                        ib.b(activity, str);
                        ix0 webView = mVar.getWebView();
                        String str2 = sca.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = l21.x(uri, "https", null, uri.getEncodedPath(), "/");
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
                ep7.s1(oVar2.b0).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    ep7.s1(oVar2.b0).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.N1 = new zt(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 3:
                k00 k00Var = (k00) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(k00Var.getContext(), (f6c) this.d, k00Var.f2, (List) obj).show();
                break;
            case 4:
                v00 v00Var = (v00) this.b;
                boolean[] zArr = (boolean[]) this.c;
                f6c f6cVar = (f6c) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (v00Var.g2 != null) {
                    new p5(v00Var.getContext(), f6cVar, v00Var.g2, list).show();
                    v00Var.dismiss();
                    break;
                }
                break;
            case 5:
                z30 z30Var = (z30) this.b;
                ee eeVar2 = (ee) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    eeVar2.dismiss();
                    break;
                } else {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = ep7.s1(z30Var.a).j1(ztc.h(z30Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(z30Var.a).sendRequest(tL_messages_uploadMedia, new lm(z30Var, eeVar2, true ? (byte) 1 : (byte) 0));
                    break;
                }
            case 6:
                nx0 nx0Var = (nx0) this.b;
                String str5 = (String) this.c;
                kx0 kx0Var = (kx0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    nx0Var.u(kx0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 7:
                cj1 cj1Var = (cj1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                yvc yvcVar = (yvc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                cj1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                cj1Var.a(tL_premium_myBoosts);
                yvcVar.a(cj1Var);
                break;
            case 8:
                zw1 zw1Var = (zw1) this.b;
                pg7 pg7Var = (pg7) this.c;
                ug7 ug7Var = (ug7) this.d;
                Long l = (Long) obj;
                if (pg7Var != null) {
                    ArrayList arrayList2 = pg7Var.d;
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        if (!zw1Var.getSendMessagesHelper().j0(l.longValue(), (ug7) arrayList2.get(i5), false)) {
                            z = false;
                        }
                        i5++;
                        z = z;
                    }
                    if (z && zw1Var.j4 == 0) {
                        zw1Var.ha(false);
                        break;
                    }
                } else if (zw1Var.getSendMessagesHelper().j0(l.longValue(), ug7Var, false)) {
                    zw1Var.Od(false);
                    if (zw1Var.j4 == 0) {
                        zw1Var.ha(false);
                        break;
                    }
                }
                break;
            case 9:
                zw1 zw1Var2 = (zw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (zw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", gz2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f2 = zw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                c23 c23Var = new c23();
                                c23Var.a = split[2];
                                String str7 = split[0];
                                c23Var.c = str7;
                                c23Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str8, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(c23Var);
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
                                            String str10 = ((c23) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = ny6.m("+", str10, str6);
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
                                    str6 = ny6.m("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    zw1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 10:
                ((zw1) this.b).n9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 11:
                jw1 jw1Var = (jw1) this.b;
                ee eeVar3 = (ee) this.c;
                bf2 bf2Var = (bf2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                eeVar3.b(200L);
                boolean z3 = jw1Var.a.getMessagesController().q4.l.f && !TextUtils.isEmpty(jw1Var.a.getMessagesController().q4.Z2.f);
                boolean z4 = (contentsettings == null || !contentsettings.sensitive_can_change) && z3;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(jw1Var.a.getParentActivity());
                if (z3) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    gk2 gk2Var = new gk2(1, jw1Var.a.getResourceProvider(), jw1Var.a.getParentActivity());
                    gk2Var.setBackground(j6c.K0(false));
                    gk2Var.e(on6.M0(2131748164, null), "", zArr2[0], false, false);
                    gk2Var.setPadding(on6.a0 ? cm.M(16.0f) : cm.M(8.0f), 0, on6.a0 ? cm.M(8.0f) : cm.M(16.0f), 0);
                    frameLayout.addView(gk2Var, zdf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    gk2Var.setOnClickListener(new ye(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jw1Var.a.getResourceProvider(), jw1Var.a.getParentActivity());
                alertDialog$Builder.a.V = on6.M0(2131748155, null);
                alertDialog$Builder.a.X = on6.M0(z4 ? 2131748157 : 2131748158, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.K = (byte) 9;
                alertDialog$Builder.g(on6.M0(z4 ? 2131748156 : 2131752564, null), null);
                if (!z4) {
                    alertDialog$Builder.j(on6.M0(2131748163, null), new ng(jw1Var, bf2Var, zArr2, z3, contentsettings));
                }
                jw1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 12:
                jw1 jw1Var2 = (jw1) this.b;
                ug7 ug7Var2 = (ug7) this.c;
                tv1 tv1Var = (tv1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    zw1 zw1Var3 = jw1Var2.a;
                    int D0 = ug7Var2.D0();
                    TLRPC.MessageMedia o1 = ug7.o1(ug7Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    x0 x0Var = new x0(jw1Var2, ug7Var2, (byte) 26);
                    int i7 = f8b.X1;
                    TLRPC.EmojiGameInfo emojiGameInfo = ep7.s1(zw1Var3.getCurrentAccount()).t5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        d41 d41Var = new d41(zw1Var3.getContext(), zw1Var3.getResourceProvider());
                        d41Var.a.setScaleX(1.25f);
                        d41Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            d41Var.a.setImageResource(R.drawable.dice1);
                        } else if (D0 == 2) {
                            d41Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            ei9 ei9Var = d41Var.a;
                            if (D0 == 3) {
                                ei9Var.setImageResource(R.drawable.dice3);
                            } else if (D0 == 4) {
                                ei9Var.setImageResource(R.drawable.dice4);
                            } else if (D0 == 5) {
                                ei9Var.setImageResource(R.drawable.dice5);
                            } else if (D0 == 6) {
                                ei9Var.setImageResource(R.drawable.dice6);
                            } else {
                                ei9Var.setScaleX(0.8f);
                                d41Var.a.setScaleY(0.8f);
                                d41Var.a.setImageDrawable(m14.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131744760, null));
                        spannableStringBuilder2.append((CharSequence) fhb.S0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) c71.b(on6.M0(2131744758, null), new gka((Object) zw1Var3, (Object) x0Var, (byte) 21), zw1Var3.getResourceProvider(), null));
                        cm.E2(d41Var.b);
                        b71 b71Var = new b71(zw1Var3.getContext());
                        d41Var.b = b71Var;
                        b71Var.setSingleLine();
                        d41Var.b.setTypeface(Typeface.SANS_SERIF);
                        d41Var.b.setTextSize(1, 15.0f);
                        d41Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        d41Var.b.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
                        d41Var.addView(d41Var.b, zdf.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        d41Var.b.setText(fhb.a1(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        m7c.G(d41Var.b, j6c.pj, zw1Var3.getResourceProvider());
                        d41Var.setTextColor(j6c.u0(j6c.qj, zw1Var3.getResourceProvider()));
                        d41Var.b.setSingleLine(false);
                        d41Var.b.setMaxLines(2);
                        u41 u41Var = new u41(zw1Var3.getResourceProvider(), zw1Var3.getContext(), true);
                        u41Var.e(on6.M0(2131744759, null));
                        u41Var.b = new hw9(x0Var, j, b);
                        d41Var.setButton(u41Var);
                        d51.b0(zw1Var3).b(d41Var, 2750).j();
                        break;
                    }
                } else {
                    tv1Var.run();
                    break;
                }
                break;
            case 13:
                y92 y92Var = (y92) this.b;
                zw1 zw1Var4 = (zw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (zw1Var4.a8()) {
                    ek.J(zw1Var4.getParentActivity(), zw1Var4.a(), new df((Object) y92Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    y92Var.y0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    y92Var.d.V(true);
                    break;
                }
            case 14:
                ((bp3) this.b).k4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 15:
                bp3 bp3Var = (bp3) this.b;
                ee eeVar4 = (ee) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                eeVar4.r(150L);
                Boolean bool4 = bp3Var.K.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    bp3Var.getMessagesController().k(l3.longValue(), bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.L)), null, bp3Var, false, runnable, new pe(runnable, (byte) 11));
                    break;
                }
                break;
            case 16:
                h74 h74Var = (h74) this.b;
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
                        TLRPC.TL_messages_stickerSet m0 = l47.d0(h74Var.a.J.g1).m0(l47.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new b74(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 17:
                bf4 bf4Var = (bf4) this.b;
                af4 af4Var = (af4) this.c;
                ug7 ug7Var3 = (ug7) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                bf4Var.b.put(af4Var.b, tL_factCheck);
                ug7Var3.k.factcheck = tL_factCheck;
                break;
            case 18:
                Utilities.d.b(new eq1(this.b, this.c, this.d, obj, (byte) 19));
                break;
            case 19:
                c cVar = (c) this.b;
                rvc rvcVar = (rvc) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    rvcVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.Q.put(str11, walletuseraddress);
                    rvcVar.a(walletuseraddress, null);
                    break;
                }
            case 20:
                c cVar2 = (c) this.b;
                yvc yvcVar2 = (yvc) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, yvcVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 21:
                ce5 ce5Var = (ce5) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    ce5Var.h(walletstakinginfo);
                } else {
                    ce5Var.m();
                    ce5Var.g(true);
                }
                cVar3.M();
                break;
            case 22:
                wf5 wf5Var = (wf5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                j92 j92Var = (j92) this.d;
                wf5Var.getClass();
                cm.f3(new eq1((Object) wf5Var, (Object) tonconnectsession, obj, (Object) j92Var, (byte) 28));
                break;
            case 23:
                wf5 wf5Var2 = (wf5) this.b;
                sf5 sf5Var = (sf5) this.c;
                ia2 ia2Var = (ia2) this.d;
                String str12 = (String) obj;
                wf5Var2.getClass();
                sf5Var.p = !sf5Var.n && !wf5Var2.i(sf5Var) && wf5Var2.A(sf5Var) && str12 == null;
                ia2Var.a(null, str12);
                break;
            case 24:
                wf5 wf5Var3 = (wf5) this.b;
                sf5 sf5Var2 = (sf5) this.c;
                yvc yvcVar3 = (yvc) this.d;
                String str13 = (String) obj;
                sf5Var2.m = false;
                if (sf5Var2.r == null && wf5Var3.g == sf5Var2) {
                    wf5Var3.g = null;
                }
                yvcVar3.a(str13);
                break;
            case 25:
                ig6 ig6Var = (ig6) this.b;
                jm6 jm6Var = (jm6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                jm6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    ig6Var.V1.boosts++;
                    if (ig6Var.b2 == 32 && (N0 = ep7.s1(ig6Var.a).N0(-ig6Var.U1)) != null) {
                        N0.boosts_applied++;
                    }
                    ig6Var.f1();
                    ig6Var.l1(tL_premium_boostsStatus2, ig6Var.Y1);
                    cj1 cj1Var2 = ig6Var.W1;
                    cj1Var2.m = ig6Var.V1.next_level_boosts <= 0;
                    cj1Var2.l = true;
                    cj1Var2.a(tL_premium_myBoosts2);
                    ig6Var.h1();
                    break;
                }
                break;
            case 26:
                bi6 bi6Var = (bi6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                yf5 yf5Var = (yf5) this.d;
                Long l4 = (Long) obj;
                TLRPC.User X1 = l4 == null ? null : ep7.s1(bi6Var.b).X1(l4);
                userArr[0] = X1;
                if (X1 == null) {
                    bi6Var.c();
                    cyb.v(null, 2131747744, bi6.d(), null);
                    break;
                } else {
                    yf5Var.run();
                    break;
                }
            case 27:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                e37 e37Var = (e37) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    e37Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            case 28:
                String str14 = (String) this.b;
                xf0 xf0Var = (xf0) this.c;
                String str15 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = m14.j(str14, null);
                    for (int i8 = 0; i8 < j2.size(); i8++) {
                        ((k14) j2.get(i8)).c = m14.c(((k14) j2.get(i8)).c.toString());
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
                                k14 k14Var = (k14) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(m14.c(tL_messages_stickerSet.packs.get(i).emoticon), k14Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i9++;
                    }
                    if (document != null) {
                        xf0Var.q(qy5.b(document), str15, av3.f(document, j6c.g6, 0.2f, null), document);
                        xf0Var.invalidate();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr4 = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                fl7 fl7Var = (fl7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr4[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    cm.f3(fl7Var);
                    break;
                }
                break;
        }
    }
}
