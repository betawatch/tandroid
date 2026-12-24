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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ se(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // kyc
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull O0;
        TLRPC.Document document;
        int i;
        byte b = 5;
        boolean z = true;
        boolean z2 = false;
        int i2 = 0;
        switch (this.a) {
            case 0:
                te teVar = (te) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (teVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    ef efVar = teVar.o;
                    io0 io0Var = efVar.H0;
                    if (io0Var != null) {
                        io0Var.updateColors();
                        efVar.b1.invalidate();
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
                    cn.c(spannableStringBuilder, 1, false, true);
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
                        hy0 webView = mVar.getWebView();
                        String str2 = hea.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = m31.x(uri, "https", null, uri.getEncodedPath(), "/");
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
                pq7.v1(oVar2.b0).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    pq7.v1(oVar2.b0).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.Q1 = new zu(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 3:
                k10 k10Var = (k10) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(k10Var.getContext(), (h8c) this.d, k10Var.f2, (List) obj).show();
                break;
            case 4:
                v10 v10Var = (v10) this.b;
                boolean[] zArr = (boolean[]) this.c;
                h8c h8cVar = (h8c) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (v10Var.g2 != null) {
                    new p5(v10Var.getContext(), h8cVar, v10Var.g2, list).show();
                    v10Var.dismiss();
                    break;
                }
                break;
            case 5:
                a50 a50Var = (a50) this.b;
                ef efVar2 = (ef) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    efVar2.dismiss();
                    break;
                } else {
                    TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia = new TLMethod_messages_uploadMedia();
                    tLMethod_messages_uploadMedia.peer = pq7.v1(a50Var.a).m1(hwc.h(a50Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tLMethod_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(a50Var.a).sendRequest(tLMethod_messages_uploadMedia, new ln(a50Var, efVar2, true ? (byte) 1 : (byte) 0));
                    break;
                }
            case 6:
                my0 my0Var = (my0) this.b;
                String str5 = (String) this.c;
                jy0 jy0Var = (jy0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    my0Var.u(jy0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 7:
                ak1 ak1Var = (ak1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                kyc kycVar = (kyc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                ak1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                ak1Var.a(tL_premium_myBoosts);
                kycVar.a(ak1Var);
                break;
            case 8:
                yx1 yx1Var = (yx1) this.b;
                ai7 ai7Var = (ai7) this.c;
                fi7 fi7Var = (fi7) this.d;
                Long l = (Long) obj;
                if (ai7Var != null) {
                    ArrayList arrayList2 = ai7Var.d;
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        if (!yx1Var.getSendMessagesHelper().j0(l.longValue(), (fi7) arrayList2.get(i5), false)) {
                            z = false;
                        }
                        i5++;
                        z = z;
                    }
                    if (z && yx1Var.k4 == 0) {
                        yx1Var.ka(false);
                        break;
                    }
                } else if (yx1Var.getSendMessagesHelper().j0(l.longValue(), fi7Var, false)) {
                    yx1Var.Ud(false);
                    if (yx1Var.k4 == 0) {
                        yx1Var.ka(false);
                        break;
                    }
                }
                break;
            case 9:
                yx1 yx1Var2 = (yx1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (yx1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", j03.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f2 = yx1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            tk4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                e33 e33Var = new e33();
                                e33Var.a = split[2];
                                String str7 = split[0];
                                e33Var.c = str7;
                                e33Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str8, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(e33Var);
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
                                            String str10 = ((e33) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = yz6.m("+", str10, str6);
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
                                    str6 = yz6.m("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    yx1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 10:
                ((yx1) this.b).q9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 11:
                ix1 ix1Var = (ix1) this.b;
                ef efVar3 = (ef) this.c;
                eg2 eg2Var = (eg2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                efVar3.b(200L);
                boolean z3 = ix1Var.a.getMessagesController().r4.l.f && !TextUtils.isEmpty(ix1Var.a.getMessagesController().r4.e3.f);
                boolean z4 = (contentsettings == null || !contentsettings.sensitive_can_change) && z3;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(ix1Var.a.getParentActivity());
                if (z3) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    jl2 jl2Var = new jl2(1, ix1Var.a.getResourceProvider(), ix1Var.a.getParentActivity());
                    jl2Var.setBackground(l8c.L0(false));
                    jl2Var.e(xo6.M0(2131748118, null), "", zArr2[0], false, false);
                    jl2Var.setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                    frameLayout.addView(jl2Var, mgf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    jl2Var.setOnClickListener(new zf(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ix1Var.a.getResourceProvider(), ix1Var.a.getParentActivity());
                alertDialog$Builder.a.V = xo6.M0(2131748109, null);
                alertDialog$Builder.a.X = xo6.M0(z4 ? 2131748111 : 2131748112, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.K = (byte) 9;
                alertDialog$Builder.g(xo6.M0(z4 ? 2131748110 : 2131752532, null), null);
                if (!z4) {
                    alertDialog$Builder.j(xo6.M0(2131748117, null), new nh(ix1Var, eg2Var, zArr2, z3, contentsettings));
                }
                ix1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 12:
                ix1 ix1Var2 = (ix1) this.b;
                fi7 fi7Var2 = (fi7) this.c;
                rw1 rw1Var = (rw1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    yx1 yx1Var3 = ix1Var2.a;
                    int G0 = fi7Var2.G0();
                    TLRPC.MessageMedia r1 = fi7.r1(fi7Var2.k);
                    if (r1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) r1).game_outcome;
                    }
                    x0 x0Var = new x0(ix1Var2, fi7Var2, (byte) 27);
                    int i7 = bab.X1;
                    TLRPC.EmojiGameInfo emojiGameInfo = pq7.v1(yx1Var3.getCurrentAccount()).u5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        d51 d51Var = new d51(yx1Var3.getContext(), yx1Var3.getResourceProvider());
                        d51Var.a.setScaleX(1.25f);
                        d51Var.a.setScaleY(1.25f);
                        if (G0 == 1) {
                            d51Var.a.setImageResource(R.drawable.dice1);
                        } else if (G0 == 2) {
                            d51Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            yj9 yj9Var = d51Var.a;
                            if (G0 == 3) {
                                yj9Var.setImageResource(R.drawable.dice3);
                            } else if (G0 == 4) {
                                yj9Var.setImageResource(R.drawable.dice4);
                            } else if (G0 == 5) {
                                yj9Var.setImageResource(R.drawable.dice5);
                            } else if (G0 == 6) {
                                yj9Var.setImageResource(R.drawable.dice6);
                            } else {
                                yj9Var.setScaleX(0.8f);
                                d51Var.a.setScaleY(0.8f);
                                d51Var.a.setImageDrawable(u24.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131744686, null));
                        spannableStringBuilder2.append((CharSequence) djb.S0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) c81.b(xo6.M0(2131744684, null), new aha((Object) yx1Var3, (Object) x0Var, (byte) 29), yx1Var3.getResourceProvider(), null));
                        cn.F2(d51Var.b);
                        b81 b81Var = new b81(yx1Var3.getContext());
                        d51Var.b = b81Var;
                        b81Var.setSingleLine();
                        d51Var.b.setTypeface(Typeface.SANS_SERIF);
                        d51Var.b.setTextSize(1, 15.0f);
                        d51Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        d51Var.b.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
                        d51Var.addView(d51Var.b, mgf.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        d51Var.b.setText(djb.a1(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        n9c.G(d51Var.b, l8c.pj, yx1Var3.getResourceProvider());
                        d51Var.setTextColor(l8c.u0(l8c.qj, yx1Var3.getResourceProvider()));
                        d51Var.b.setSingleLine(false);
                        d51Var.b.setMaxLines(2);
                        u51 u51Var = new u51(yx1Var3.getResourceProvider(), yx1Var3.getContext(), true);
                        u51Var.e(xo6.M0(2131744685, null));
                        u51Var.b = new yx9(x0Var, j, b);
                        d51Var.setButton(u51Var);
                        d61.b0(yx1Var3).b(d51Var, 2750).j();
                        break;
                    }
                } else {
                    rw1Var.run();
                    break;
                }
                break;
            case 13:
                va2 va2Var = (va2) this.b;
                yx1 yx1Var4 = (yx1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (yx1Var4.b8()) {
                    el.J(yx1Var4.getParentActivity(), yx1Var4.a(), new eg((Object) va2Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    va2Var.y0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    va2Var.d.V(true);
                    break;
                }
            case 14:
                ((gq3) this.b).k4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 15:
                gq3 gq3Var = (gq3) this.b;
                ef efVar4 = (ef) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                efVar4.r(150L);
                Boolean bool4 = gq3Var.K.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    gq3Var.getMessagesController().k(l3.longValue(), gq3Var.getMessagesController().a2(Long.valueOf(gq3Var.L)), null, gq3Var, false, runnable, new qf(runnable, (byte) 11));
                    break;
                }
                break;
            case 16:
                o84 o84Var = (o84) this.b;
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
                        TLRPC.TL_messages_stickerSet n0 = x57.e0(o84Var.a.J.g1).n0(x57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new i84(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 17:
                fg4 fg4Var = (fg4) this.b;
                eg4 eg4Var = (eg4) this.c;
                fi7 fi7Var3 = (fi7) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                fg4Var.b.put(eg4Var.b, tL_factCheck);
                fi7Var3.k.factcheck = tL_factCheck;
                break;
            case 18:
                Utilities.d.b(new dr1((ql4) this.b, (String) this.c, (String) this.d, (epb) obj, (byte) 17));
                break;
            case 19:
                c cVar = (c) this.b;
                dyc dycVar = (dyc) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    dycVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.Q.put(str11, walletuseraddress);
                    dycVar.a(walletuseraddress, null);
                    break;
                }
            case 20:
                c cVar2 = (c) this.b;
                kyc kycVar2 = (kyc) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, kycVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 21:
                lf5 lf5Var = (lf5) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    lf5Var.k(walletstakinginfo);
                } else {
                    lf5Var.p();
                    lf5Var.j(true);
                }
                cVar3.O();
                break;
            case 22:
                fh5 fh5Var = (fh5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                ga2 ga2Var = (ga2) this.d;
                fh5Var.getClass();
                cn.g3(new dr1(fh5Var, tonconnectsession, (String) obj, ga2Var, (byte) 25));
                break;
            case 23:
                fh5 fh5Var2 = (fh5) this.b;
                bh5 bh5Var = (bh5) this.c;
                fb2 fb2Var = (fb2) this.d;
                String str12 = (String) obj;
                fh5Var2.getClass();
                bh5Var.p = !bh5Var.n && !fh5Var2.i(bh5Var) && fh5Var2.A(bh5Var) && str12 == null;
                fb2Var.a(null, str12);
                break;
            case 24:
                fh5 fh5Var3 = (fh5) this.b;
                bh5 bh5Var2 = (bh5) this.c;
                kyc kycVar3 = (kyc) this.d;
                String str13 = (String) obj;
                bh5Var2.m = false;
                if (bh5Var2.r == null && fh5Var3.g == bh5Var2) {
                    fh5Var3.g = null;
                }
                kycVar3.a(str13);
                break;
            case 25:
                rh6 rh6Var = (rh6) this.b;
                sn6 sn6Var = (sn6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                sn6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    rh6Var.V1.boosts++;
                    if (rh6Var.b2 == 32 && (O0 = pq7.v1(rh6Var.a).O0(-rh6Var.U1)) != null) {
                        O0.boosts_applied++;
                    }
                    rh6Var.g1();
                    rh6Var.m1(tL_premium_boostsStatus2, rh6Var.Y1);
                    ak1 ak1Var2 = rh6Var.W1;
                    ak1Var2.m = rh6Var.V1.next_level_boosts <= 0;
                    ak1Var2.l = true;
                    ak1Var2.a(tL_premium_myBoosts2);
                    rh6Var.i1();
                    break;
                }
                break;
            case 26:
                kj6 kj6Var = (kj6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                xi5 xi5Var = (xi5) this.d;
                Long l4 = (Long) obj;
                TLRPC.User a2 = l4 == null ? null : pq7.v1(kj6Var.b).a2(l4);
                userArr[0] = a2;
                if (a2 == null) {
                    kj6Var.c();
                    xyb.v(null, 2131747700, kj6.d(), null);
                    break;
                } else {
                    xi5Var.run();
                    break;
                }
            case 27:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                n47 n47Var = (n47) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    n47Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            case 28:
                String str14 = (String) this.b;
                yg0 yg0Var = (yg0) this.c;
                String str15 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = u24.j(str14, null);
                    for (int i8 = 0; i8 < j2.size(); i8++) {
                        ((s24) j2.get(i8)).c = u24.c(((s24) j2.get(i8)).c.toString());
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
                                s24 s24Var = (s24) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(u24.c(tL_messages_stickerSet.packs.get(i).emoticon), s24Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i9++;
                    }
                    if (document != null) {
                        yg0Var.q(xz5.b(document), str15, hw3.f(document, l8c.g6, 0.2f, null), document);
                        yg0Var.invalidate();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr4 = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                tm7 tm7Var = (tm7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr4[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    cn.g3(tm7Var);
                    break;
                }
                break;
        }
    }
}
