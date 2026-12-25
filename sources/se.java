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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements cxc {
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

    /* JADX WARN: Removed duplicated region for block: B:249:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0762 A[SYNTHETIC] */
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        int i;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull P0;
        TLRPC.Document document;
        int i2;
        byte b = 5;
        int i3 = 2;
        int i4 = 4;
        char c = 4;
        boolean z = true;
        boolean z2 = false;
        int i5 = 0;
        switch (this.a) {
            case 0:
                te teVar = (te) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (teVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    ef efVar = teVar.o;
                    ho0 ho0Var = efVar.H0;
                    if (ho0Var != null) {
                        ho0Var.updateColors();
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
                    int i6 = 0;
                    for (int i7 = 0; i7 < uRLSpanArr.length; i7++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i7]), length);
                        i6 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i7]), i6);
                    }
                    oVar.l0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length <= 0 || length != 0 || i6 <= 0) && (uri == null || uri.getScheme() == null)) {
                        ib.b(activity, str);
                        gy0 webView = mVar.getWebView();
                        String str2 = hda.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = k31.x(uri, "https", null, uri.getEncodedPath(), "/");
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
                cq7.w1(oVar2.b0).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    cq7.w1(oVar2.b0).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.P1 = new zu(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 3:
                k10 k10Var = (k10) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(k10Var.getContext(), (z6c) this.d, k10Var.f2, (List) obj).show();
                break;
            case 4:
                v10 v10Var = (v10) this.b;
                boolean[] zArr = (boolean[]) this.c;
                z6c z6cVar = (z6c) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (v10Var.g2 != null) {
                    new p5(v10Var.getContext(), z6cVar, v10Var.g2, list).show();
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
                    tLMethod_messages_uploadMedia.peer = cq7.w1(a50Var.a).n1(yuc.h(a50Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tLMethod_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(a50Var.a).sendRequest(tLMethod_messages_uploadMedia, new ln(a50Var, efVar2, r7 ? (byte) 1 : (byte) 0));
                    break;
                }
            case 6:
                ly0 ly0Var = (ly0) this.b;
                String str5 = (String) this.c;
                iy0 iy0Var = (iy0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    ly0Var.u(iy0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 7:
                yj1 yj1Var = (yj1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                cxc cxcVar = (cxc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                yj1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                yj1Var.a(tL_premium_myBoosts);
                cxcVar.a(yj1Var);
                break;
            case 8:
                wx1 wx1Var = (wx1) this.b;
                lh7 lh7Var = (lh7) this.c;
                qh7 qh7Var = (qh7) this.d;
                Long l = (Long) obj;
                if (lh7Var != null) {
                    ArrayList arrayList2 = lh7Var.d;
                    int i8 = 0;
                    while (i8 < arrayList2.size()) {
                        if (!wx1Var.getSendMessagesHelper().j0(l.longValue(), (qh7) arrayList2.get(i8), false)) {
                            z = false;
                        }
                        i8++;
                        z = z;
                    }
                    if (z && wx1Var.k4 == 0) {
                        wx1Var.la(false);
                        break;
                    }
                } else if (wx1Var.getSendMessagesHelper().j0(l.longValue(), qh7Var, false)) {
                    wx1Var.Vd(false);
                    if (wx1Var.k4 == 0) {
                        wx1Var.la(false);
                        break;
                    }
                }
                break;
            case 9:
                wx1 wx1Var2 = (wx1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (wx1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", h03.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (str6.startsWith("+")) {
                        i = 2;
                    } else {
                        TLRPC.User f2 = wx1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            e = e2;
                            i = i3;
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                c33 c33Var = new c33();
                                c33Var.a = split[i3];
                                String str7 = split[0];
                                c33Var.c = str7;
                                i = i3;
                                try {
                                    c33Var.d = split[1];
                                    List list2 = (List) hashMap.get(str7);
                                    if (list2 == null) {
                                        String str8 = split[0];
                                        ArrayList arrayList4 = new ArrayList();
                                        hashMap.put(str8, arrayList4);
                                        list2 = arrayList4;
                                    }
                                    list2.add(c33Var);
                                    i3 = i;
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            } else {
                                i = i3;
                                bufferedReader.close();
                                String str9 = f2.phone;
                                while (true) {
                                    if (i4 >= 1) {
                                        List list3 = (List) hashMap.get(str9.substring(0, i4));
                                        if (list3 == null || list3.size() <= 0) {
                                            i4--;
                                        } else {
                                            String str10 = ((c33) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = jz6.n("+", str10, str6);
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
                                    str6 = jz6.n("+", upperCase, str6);
                                }
                            }
                            e = e3;
                            rk4.g(e, true);
                            String str92 = f2.phone;
                            while (true) {
                                if (i4 >= 1) {
                                }
                                i4--;
                            }
                            if (!z2) {
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", Integer.valueOf(i));
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    wx1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 10:
                ((wx1) this.b).r9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 11:
                gx1 gx1Var = (gx1) this.b;
                ef efVar3 = (ef) this.c;
                dg2 dg2Var = (dg2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                efVar3.b(200L);
                boolean z3 = gx1Var.a.getMessagesController().r4.l.f && !TextUtils.isEmpty(gx1Var.a.getMessagesController().r4.e3.f);
                boolean z4 = (contentsettings == null || !contentsettings.sensitive_can_change) && z3;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(gx1Var.a.getParentActivity());
                if (z3) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    hl2 hl2Var = new hl2(1, gx1Var.a.getResourceProvider(), gx1Var.a.getParentActivity());
                    hl2Var.setBackground(d7c.L0(false));
                    hl2Var.e(uo6.M0(2131748121, null), "", zArr2[0], false, false);
                    hl2Var.setPadding(uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                    frameLayout.addView(hl2Var, eff.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    hl2Var.setOnClickListener(new zf(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gx1Var.a.getResourceProvider(), gx1Var.a.getParentActivity());
                alertDialog$Builder.a.V = uo6.M0(2131748112, null);
                alertDialog$Builder.a.X = uo6.M0(z4 ? 2131748114 : 2131748115, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.K = (byte) 9;
                alertDialog$Builder.g(uo6.M0(z4 ? 2131748113 : 2131752532, null), null);
                if (!z4) {
                    alertDialog$Builder.j(uo6.M0(2131748120, null), new nh(gx1Var, dg2Var, zArr2, z3, contentsettings));
                }
                gx1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 12:
                gx1 gx1Var2 = (gx1) this.b;
                qh7 qh7Var2 = (qh7) this.c;
                pw1 pw1Var = (pw1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    wx1 wx1Var3 = gx1Var2.a;
                    int G0 = qh7Var2.G0();
                    TLRPC.MessageMedia r1 = qh7.r1(qh7Var2.k);
                    if (r1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) r1).game_outcome;
                    }
                    x0 x0Var = new x0(gx1Var2, qh7Var2, (byte) 27);
                    int i9 = c9b.X1;
                    TLRPC.EmojiGameInfo emojiGameInfo = cq7.w1(wx1Var3.getCurrentAccount()).u5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        b51 b51Var = new b51(wx1Var3.getContext(), wx1Var3.getResourceProvider());
                        b51Var.a.setScaleX(1.25f);
                        b51Var.a.setScaleY(1.25f);
                        if (G0 == 1) {
                            b51Var.a.setImageResource(R.drawable.dice1);
                        } else if (G0 == 2) {
                            b51Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            yi9 yi9Var = b51Var.a;
                            if (G0 == 3) {
                                yi9Var.setImageResource(R.drawable.dice3);
                            } else if (G0 == 4) {
                                yi9Var.setImageResource(R.drawable.dice4);
                            } else if (G0 == 5) {
                                yi9Var.setImageResource(R.drawable.dice5);
                            } else if (G0 == 6) {
                                yi9Var.setImageResource(R.drawable.dice6);
                            } else {
                                yi9Var.setScaleX(0.8f);
                                b51Var.a.setScaleY(0.8f);
                                b51Var.a.setImageDrawable(s24.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(uo6.M0(2131744689, null));
                        spannableStringBuilder2.append((CharSequence) eib.S0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) a81.b(uo6.M0(2131744687, null), new yka((Object) wx1Var3, (Object) x0Var, (byte) 25), wx1Var3.getResourceProvider(), null));
                        cn.F2(b51Var.b);
                        z71 z71Var = new z71(wx1Var3.getContext());
                        b51Var.b = z71Var;
                        z71Var.setSingleLine();
                        b51Var.b.setTypeface(Typeface.SANS_SERIF);
                        b51Var.b.setTextSize(1, 15.0f);
                        b51Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        b51Var.b.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
                        b51Var.addView(b51Var.b, eff.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        b51Var.b.setText(eib.a1(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        f8c.G(b51Var.b, d7c.pj, wx1Var3.getResourceProvider());
                        b51Var.setTextColor(d7c.u0(d7c.qj, wx1Var3.getResourceProvider()));
                        b51Var.b.setSingleLine(false);
                        b51Var.b.setMaxLines(2);
                        s51 s51Var = new s51(wx1Var3.getResourceProvider(), wx1Var3.getContext(), true);
                        s51Var.e(uo6.M0(2131744688, null));
                        s51Var.b = new t5a(x0Var, j, c);
                        b51Var.setButton(s51Var);
                        b61.b0(wx1Var3).b(b51Var, 2750).j();
                        break;
                    }
                } else {
                    pw1Var.run();
                    break;
                }
                break;
            case 13:
                ta2 ta2Var = (ta2) this.b;
                wx1 wx1Var4 = (wx1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (wx1Var4.c8()) {
                    el.J(wx1Var4.getParentActivity(), wx1Var4.a(), new eg((Object) ta2Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    ta2Var.y0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    ta2Var.d.V(true);
                    break;
                }
            case 14:
                ((eq3) this.b).k4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 15:
                eq3 eq3Var = (eq3) this.b;
                ef efVar4 = (ef) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                efVar4.r(150L);
                Boolean bool4 = eq3Var.K.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    eq3Var.getMessagesController().k(l3.longValue(), eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.L)), null, eq3Var, false, runnable, new qf(runnable, (byte) 11));
                    break;
                }
                break;
            case 16:
                m84 m84Var = (m84) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList6 = (ArrayList) obj;
                int size = arrayList6.size();
                while (i5 < size) {
                    Object obj2 = arrayList6.get(i5);
                    i5++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet n0 = i57.e0(m84Var.a.J.g1).n0(i57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new g84(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 17:
                dg4 dg4Var = (dg4) this.b;
                cg4 cg4Var = (cg4) this.c;
                qh7 qh7Var3 = (qh7) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                dg4Var.b.put(cg4Var.b, tL_factCheck);
                qh7Var3.k.factcheck = tL_factCheck;
                break;
            case 18:
                Utilities.d.b(new br1((ol4) this.b, (String) this.c, (String) this.d, (fob) obj, (byte) 17));
                break;
            case 19:
                c cVar = (c) this.b;
                vwc vwcVar = (vwc) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    vwcVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.Q.put(str11, walletuseraddress);
                    vwcVar.a(walletuseraddress, null);
                    break;
                }
            case 20:
                c cVar2 = (c) this.b;
                cxc cxcVar2 = (cxc) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, cxcVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 21:
                hf5 hf5Var = (hf5) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    hf5Var.k(walletstakinginfo);
                } else {
                    hf5Var.p();
                    hf5Var.j(true);
                }
                cVar3.O();
                break;
            case 22:
                bh5 bh5Var = (bh5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                ea2 ea2Var = (ea2) this.d;
                bh5Var.getClass();
                cn.g3(new br1(bh5Var, tonconnectsession, (String) obj, ea2Var, (byte) 25));
                break;
            case 23:
                bh5 bh5Var2 = (bh5) this.b;
                xg5 xg5Var = (xg5) this.c;
                db2 db2Var = (db2) this.d;
                String str12 = (String) obj;
                bh5Var2.getClass();
                xg5Var.p = !xg5Var.n && !bh5Var2.i(xg5Var) && bh5Var2.A(xg5Var) && str12 == null;
                db2Var.a(null, str12);
                break;
            case 24:
                bh5 bh5Var3 = (bh5) this.b;
                xg5 xg5Var2 = (xg5) this.c;
                cxc cxcVar3 = (cxc) this.d;
                String str13 = (String) obj;
                xg5Var2.m = false;
                if (xg5Var2.r == null && bh5Var3.g == xg5Var2) {
                    bh5Var3.g = null;
                }
                cxcVar3.a(str13);
                break;
            case 25:
                ph6 ph6Var = (ph6) this.b;
                pn6 pn6Var = (pn6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                pn6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    ph6Var.V1.boosts++;
                    if (ph6Var.b2 == 32 && (P0 = cq7.w1(ph6Var.a).P0(-ph6Var.U1)) != null) {
                        P0.boosts_applied++;
                    }
                    ph6Var.g1();
                    ph6Var.m1(tL_premium_boostsStatus2, ph6Var.Y1);
                    yj1 yj1Var2 = ph6Var.W1;
                    yj1Var2.m = ph6Var.V1.next_level_boosts <= 0;
                    yj1Var2.l = true;
                    yj1Var2.a(tL_premium_myBoosts2);
                    ph6Var.i1();
                    break;
                }
                break;
            case 26:
                ij6 ij6Var = (ij6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                ti5 ti5Var = (ti5) this.d;
                Long l4 = (Long) obj;
                TLRPC.User b2 = l4 == null ? null : cq7.w1(ij6Var.b).b2(l4);
                userArr[0] = b2;
                if (b2 == null) {
                    ij6Var.c();
                    bxb.v(null, 2131747703, ij6.d(), null);
                    break;
                } else {
                    ti5Var.run();
                    break;
                }
            case 27:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                z37 z37Var = (z37) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    z37Var.run();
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
                    ArrayList j2 = s24.j(str14, null);
                    for (int i10 = 0; i10 < j2.size(); i10++) {
                        ((q24) j2.get(i10)).c = s24.c(((q24) j2.get(i10)).c.toString());
                    }
                    int i11 = 0;
                    while (true) {
                        if (i11 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i11);
                            int size2 = j2.size();
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj3 = j2.get(i12);
                                i12++;
                                q24 q24Var = (q24) obj3;
                                for (0; i2 < tL_messages_stickerSet.packs.size(); i2 + 1) {
                                    i2 = (tL_messages_stickerSet.packs.get(i2).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(s24.c(tL_messages_stickerSet.packs.get(i2).emoticon), q24Var.c)) ? 0 : i2 + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i11++;
                    }
                    if (document != null) {
                        yg0Var.q(tz5.b(document), str15, fw3.f(document, d7c.g6, 0.2f, null), document);
                        yg0Var.invalidate();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr4 = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                em7 em7Var = (em7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr4[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    cn.g3(em7Var);
                    break;
                }
                break;
        }
    }
}
