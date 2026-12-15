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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd implements zmc {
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

    @Override // zmc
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
                    rm0 rm0Var = deVar.E0;
                    if (rm0Var != null) {
                        rm0Var.updateColors();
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
                        uw0 webView = mVar.getWebView();
                        String str2 = z4a.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = v11.x(uri, "https", null, uri.getEncodedPath(), "/");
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
                mj7.s1(oVar2.Y).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    mj7.s1(oVar2.Y).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.K1 = new xt(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 3:
                e00 e00Var = (e00) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(e00Var.getContext(), (ayb) this.d, e00Var.c2, (List) obj).show();
                break;
            case 4:
                p00 p00Var = (p00) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ayb aybVar = (ayb) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (p00Var.d2 != null) {
                    new p5(p00Var.getContext(), aybVar, p00Var.d2, list).show();
                    p00Var.dismiss();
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
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = mj7.s1(p30Var.a).j1(glc.h(p30Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(p30Var.a).sendRequest(tL_messages_uploadMedia, new km(p30Var, deVar2, true ? (byte) 1 : (byte) 0));
                    break;
                }
            case 6:
                zw0 zw0Var = (zw0) this.b;
                String str5 = (String) this.c;
                ww0 ww0Var = (ww0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    zw0Var.u(ww0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 7:
                ii1 ii1Var = (ii1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                zmc zmcVar = (zmc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                ii1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                ii1Var.a(tL_premium_myBoosts);
                zmcVar.a(ii1Var);
                break;
            case 8:
                gw1 gw1Var = (gw1) this.b;
                wa7 wa7Var = (wa7) this.c;
                bb7 bb7Var = (bb7) this.d;
                Long l = (Long) obj;
                if (wa7Var != null) {
                    ArrayList arrayList2 = wa7Var.d;
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        if (!gw1Var.getSendMessagesHelper().j0(l.longValue(), (bb7) arrayList2.get(i5), false)) {
                            z = false;
                        }
                        i5++;
                        z = z;
                    }
                    if (z && gw1Var.g4 == 0) {
                        gw1Var.aa(false);
                        break;
                    }
                } else if (gw1Var.getSendMessagesHelper().j0(l.longValue(), bb7Var, false)) {
                    gw1Var.Hd(false);
                    if (gw1Var.g4 == 0) {
                        gw1Var.aa(false);
                        break;
                    }
                }
                break;
            case 9:
                gw1 gw1Var2 = (gw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (gw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", by2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f2 = gw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                x03 x03Var = new x03();
                                x03Var.a = split[2];
                                String str7 = split[0];
                                x03Var.c = str7;
                                x03Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str8, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(x03Var);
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
                                            String str10 = ((x03) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = jo4.x("+", str10, str6);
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
                                    str6 = jo4.x("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    gw1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 10:
                ((gw1) this.b).g9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 11:
                qv1 qv1Var = (qv1) this.b;
                de deVar3 = (de) this.c;
                yd2 yd2Var = (yd2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                deVar3.b(200L);
                boolean z3 = qv1Var.a.getMessagesController().n4.l.f && !TextUtils.isEmpty(qv1Var.a.getMessagesController().n4.Y2.f);
                boolean z4 = (contentsettings == null || !contentsettings.sensitive_can_change) && z3;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(qv1Var.a.getParentActivity());
                if (z3) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    dj2 dj2Var = new dj2(1, qv1Var.a.getResourceProvider(), qv1Var.a.getParentActivity());
                    dj2Var.setBackground(eyb.K0(false));
                    dj2Var.e(ii6.M0(2131748200, null), "", zArr2[0], false, false);
                    dj2Var.setPadding(ii6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, ii6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                    frameLayout.addView(dj2Var, j3f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    dj2Var.setOnClickListener(new xe(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qv1Var.a.getResourceProvider(), qv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = ii6.M0(2131748191, null);
                alertDialog$Builder.a.U = ii6.M0(z4 ? 2131748193 : 2131748194, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                alertDialog$Builder.g(ii6.M0(z4 ? 2131748192 : 2131752564, null), null);
                if (!z4) {
                    alertDialog$Builder.j(ii6.M0(2131748199, null), new mg(qv1Var, yd2Var, zArr2, z3, contentsettings));
                }
                qv1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 12:
                qv1 qv1Var2 = (qv1) this.b;
                bb7 bb7Var2 = (bb7) this.c;
                av1 av1Var = (av1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    gw1 gw1Var3 = qv1Var2.a;
                    int D0 = bb7Var2.D0();
                    TLRPC.MessageMedia o1 = bb7.o1(bb7Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    y0 y0Var = new y0(qv1Var2, bb7Var2, (byte) 26);
                    int i7 = k0b.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = mj7.s1(gw1Var3.getCurrentAccount()).q5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        l31 l31Var = new l31(gw1Var3.getContext(), gw1Var3.getResourceProvider());
                        l31Var.a.setScaleX(1.25f);
                        l31Var.a.setScaleY(1.25f);
                        byte b2 = 6;
                        if (D0 == 1) {
                            l31Var.a.setImageResource(R.drawable.dice1);
                        } else if (D0 == 2) {
                            l31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            hb9 hb9Var = l31Var.a;
                            if (D0 == 3) {
                                hb9Var.setImageResource(R.drawable.dice3);
                            } else if (D0 == 4) {
                                hb9Var.setImageResource(R.drawable.dice4);
                            } else if (D0 == 5) {
                                hb9Var.setImageResource(R.drawable.dice5);
                            } else if (D0 == 6) {
                                hb9Var.setImageResource(R.drawable.dice6);
                            } else {
                                hb9Var.setScaleX(0.8f);
                                l31Var.a.setScaleY(0.8f);
                                l31Var.a.setImageDrawable(ry3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ii6.M0(2131744796, null));
                        spannableStringBuilder2.append((CharSequence) k9b.L0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) l61.b(ii6.M0(2131744794, null), new bra(gw1Var3, y0Var, b2), gw1Var3.getResourceProvider(), null));
                        bm.E2(l31Var.b);
                        k61 k61Var = new k61(gw1Var3.getContext());
                        l31Var.b = k61Var;
                        k61Var.setSingleLine();
                        l31Var.b.setTypeface(Typeface.SANS_SERIF);
                        l31Var.b.setTextSize(1, 15.0f);
                        l31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        l31Var.b.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                        l31Var.addView(l31Var.b, j3f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        l31Var.b.setText(k9b.T0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        gzb.G(l31Var.b, eyb.pj, gw1Var3.getResourceProvider());
                        l31Var.setTextColor(eyb.u0(eyb.qj, gw1Var3.getResourceProvider()));
                        l31Var.b.setSingleLine(false);
                        l31Var.b.setMaxLines(2);
                        c41 c41Var = new c41(gw1Var3.getResourceProvider(), gw1Var3.getContext(), true);
                        c41Var.e(ii6.M0(2131744795, null));
                        c41Var.b = new h0b(y0Var, j, (byte) 0);
                        l31Var.setButton(c41Var);
                        m41.b0(gw1Var3).b(l31Var, 2750).j();
                        break;
                    }
                } else {
                    av1Var.run();
                    break;
                }
                break;
            case 13:
                v82 v82Var = (v82) this.b;
                gw1 gw1Var4 = (gw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (gw1Var4.T7()) {
                    dk.J(gw1Var4.getParentActivity(), gw1Var4.a(), new cf((Object) v82Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    v82Var.v0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    v82Var.d.W(true);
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
                    om3Var.getMessagesController().k(l3.longValue(), om3Var.getMessagesController().X1(Long.valueOf(om3Var.I)), null, om3Var, false, runnable, new oe(runnable, (byte) 11));
                    break;
                }
                break;
            case 16:
                o44 o44Var = (o44) this.b;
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
                        TLRPC.TL_messages_stickerSet m0 = qy6.d0(o44Var.a.G.d1).m0(qy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new i44(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 17:
                ob4 ob4Var = (ob4) this.b;
                nb4 nb4Var = (nb4) this.c;
                bb7 bb7Var3 = (bb7) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ob4Var.b.put(nb4Var.b, tL_factCheck);
                bb7Var3.k.factcheck = tL_factCheck;
                break;
            case 18:
                Utilities.d.b(new kp1((yg4) this.b, (String) this.c, (String) this.d, (ofb) obj, (byte) 19));
                break;
            case 19:
                c cVar = (c) this.b;
                smc smcVar = (smc) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    smcVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.Q.put(str11, walletuseraddress);
                    smcVar.a(walletuseraddress, null);
                    break;
                }
            case 20:
                c cVar2 = (c) this.b;
                zmc zmcVar2 = (zmc) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, zmcVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 21:
                m95 m95Var = (m95) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    m95Var.h(walletstakinginfo);
                } else {
                    m95Var.m();
                    m95Var.g(true);
                }
                cVar3.M();
                break;
            case 22:
                fb5 fb5Var = (fb5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                g82 g82Var = (g82) this.d;
                fb5Var.getClass();
                bm.f3(new kp1(fb5Var, tonconnectsession, (String) obj, g82Var, (byte) 28));
                break;
            case 23:
                fb5 fb5Var2 = (fb5) this.b;
                bb5 bb5Var = (bb5) this.c;
                f92 f92Var = (f92) this.d;
                String str12 = (String) obj;
                fb5Var2.getClass();
                bb5Var.p = !bb5Var.n && !fb5Var2.i(bb5Var) && fb5Var2.A(bb5Var) && str12 == null;
                f92Var.a(null, str12);
                break;
            case 24:
                fb5 fb5Var3 = (fb5) this.b;
                bb5 bb5Var2 = (bb5) this.c;
                zmc zmcVar3 = (zmc) this.d;
                String str13 = (String) obj;
                bb5Var2.m = false;
                if (bb5Var2.r == null && fb5Var3.g == bb5Var2) {
                    fb5Var3.g = null;
                }
                zmcVar3.a(str13);
                break;
            case 25:
                cb6 cb6Var = (cb6) this.b;
                dh6 dh6Var = (dh6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                dh6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    cb6Var.S1.boosts++;
                    if (cb6Var.Y1 == 32 && (N0 = mj7.s1(cb6Var.a).N0(-cb6Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    cb6Var.f1();
                    cb6Var.l1(tL_premium_boostsStatus2, cb6Var.V1);
                    ii1 ii1Var2 = cb6Var.T1;
                    ii1Var2.m = cb6Var.S1.next_level_boosts <= 0;
                    ii1Var2.l = true;
                    ii1Var2.a(tL_premium_myBoosts2);
                    cb6Var.h1();
                    break;
                }
                break;
            case 26:
                vc6 vc6Var = (vc6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                hb5 hb5Var = (hb5) this.d;
                Long l4 = (Long) obj;
                TLRPC.User X1 = l4 == null ? null : mj7.s1(vc6Var.b).X1(l4);
                userArr[0] = X1;
                if (X1 == null) {
                    vc6Var.c();
                    l4c.x(null, 2131747780, vc6.d(), null);
                    break;
                } else {
                    hb5Var.run();
                    break;
                }
            case 27:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                kx6 kx6Var = (kx6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    kx6Var.run();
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
                    ArrayList j2 = ry3.j(str14, null);
                    for (int i8 = 0; i8 < j2.size(); i8++) {
                        ((py3) j2.get(i8)).c = ry3.c(((py3) j2.get(i8)).c.toString());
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
                                py3 py3Var = (py3) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(ry3.c(tL_messages_stickerSet.packs.get(i).emoticon), py3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i9++;
                    }
                    if (document != null) {
                        mf0Var.q(tt5.b(document), str15, ls3.f(document, eyb.g6, 0.2f, null), document);
                        mf0Var.invalidate();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr4 = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                of7 of7Var = (of7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr4[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    bm.f3(of7Var);
                    break;
                }
                break;
        }
    }
}
