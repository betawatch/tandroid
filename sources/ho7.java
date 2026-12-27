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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho7 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ho7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ege
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull P0;
        TLRPC.Document document;
        int i;
        byte b = 5;
        byte b2 = 24;
        r10 = false;
        r10 = false;
        r10 = false;
        boolean z = false;
        int i2 = 0;
        Object[] objArr = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                wp7 wp7Var = (wp7) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                co7 co7Var = (co7) this.d;
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) obj;
                ArrayList arrayList3 = new ArrayList();
                if (!tL_messages_messages.messages.isEmpty()) {
                    dv6 dv6Var = new dv6();
                    dv6 dv6Var2 = new dv6();
                    for (int i3 = 0; i3 < tL_messages_messages.users.size(); i3++) {
                        dv6Var.k(tL_messages_messages.users.get(i3).id, tL_messages_messages.users.get(i3));
                    }
                    for (int i4 = 0; i4 < tL_messages_messages.chats.size(); i4++) {
                        dv6Var2.k(tL_messages_messages.chats.get(i4).id, tL_messages_messages.chats.get(i4));
                    }
                    for (int i5 = 0; i5 < tL_messages_messages.messages.size(); i5++) {
                        hh7 hh7Var = new hh7(wp7Var.currentAccount, tL_messages_messages.messages.get(i5), dv6Var, dv6Var2, true, false);
                        hh7Var.R();
                        arrayList3.add(hh7Var);
                    }
                    wp7Var.getFileLoader().m(arrayList3);
                }
                an.h3(new i75((Object) wp7Var, (Object) tL_messages_messages, (Object) arrayList2, (Object) arrayList3, (Object) co7Var, (byte) 26));
                break;
            case 1:
                se seVar = (se) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (seVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    df dfVar = seVar.o;
                    eo0 eo0Var = dfVar.H0;
                    if (eo0Var != null) {
                        eo0Var.updateColors();
                        dfVar.b1.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.trim());
                    an.c(spannableStringBuilder, 1, false, true);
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
                        cy0 webView = mVar.getWebView();
                        String str2 = ada.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = f31.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str);
                        break;
                    }
                }
                break;
            case 3:
                o oVar2 = (o) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                wp7.w1(oVar2.b0).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    wp7.w1(oVar2.b0).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.P1 = new xu(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 4:
                i10 i10Var = (i10) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(i10Var.getContext(), (bqd) this.d, i10Var.f2, (List) obj).show();
                break;
            case 5:
                t10 t10Var = (t10) this.b;
                boolean[] zArr = (boolean[]) this.c;
                bqd bqdVar = (bqd) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (t10Var.g2 != null) {
                    new p5(t10Var.getContext(), bqdVar, t10Var.g2, list).show();
                    t10Var.dismiss();
                    break;
                }
                break;
            case 6:
                y40 y40Var = (y40) this.b;
                df dfVar2 = (df) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    dfVar2.dismiss();
                    break;
                } else {
                    dbd dbdVar = new dbd();
                    dbdVar.peer = wp7.w1(y40Var.a).n1(aee.h(y40Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    dbdVar.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(y40Var.a).sendRequest(dbdVar, new jn(y40Var, dfVar2, b3));
                    break;
                }
            case 7:
                hy0 hy0Var = (hy0) this.b;
                String str5 = (String) this.c;
                ey0 ey0Var = (ey0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    hy0Var.u(ey0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 8:
                tj1 tj1Var = (tj1) this.b;
                goc gocVar = (goc) this.c;
                ege egeVar = (ege) this.d;
                hoc hocVar = (hoc) obj;
                tj1Var.m = gocVar.next_level_boosts <= 0;
                tj1Var.a(hocVar);
                egeVar.a(tj1Var);
                break;
            case 9:
                qx1 qx1Var = (qx1) this.b;
                ch7 ch7Var = (ch7) this.c;
                hh7 hh7Var2 = (hh7) this.d;
                Long l = (Long) obj;
                if (ch7Var != null) {
                    ArrayList arrayList4 = ch7Var.d;
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        if (!qx1Var.getSendMessagesHelper().j0(l.longValue(), (hh7) arrayList4.get(i8), false)) {
                            b3 = 0;
                        }
                    }
                    if (b3 != 0 && qx1Var.k4 == 0) {
                        qx1Var.oa(false);
                        break;
                    }
                } else if (qx1Var.getSendMessagesHelper().j0(l.longValue(), hh7Var2, false)) {
                    qx1Var.Zd(false);
                    if (qx1Var.k4 == 0) {
                        qx1Var.oa(false);
                        break;
                    }
                }
                break;
            case 10:
                qx1 qx1Var2 = (qx1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (qx1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", a03.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f2 = qx1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            lk4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                v23 v23Var = new v23();
                                v23Var.a = split[2];
                                String str7 = split[0];
                                v23Var.c = str7;
                                v23Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList6 = new ArrayList();
                                    hashMap.put(str8, arrayList6);
                                    list2 = arrayList6;
                                }
                                list2.add(v23Var);
                            } else {
                                bufferedReader.close();
                                String str9 = f2.phone;
                                int i9 = 4;
                                while (true) {
                                    if (i9 >= 1) {
                                        List list3 = (List) hashMap.get(str9.substring(0, i9));
                                        if (list3 == null || list3.size() <= 0) {
                                            i9--;
                                        } else {
                                            String str10 = ((v23) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = cz6.n("+", str10, str6);
                                            objArr = 1;
                                        }
                                    }
                                }
                                if (objArr == null) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str6.startsWith("0")) {
                                        str6 = str6.substring(1);
                                    }
                                    str6 = cz6.n("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList5.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList5);
                    qx1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 11:
                ((qx1) this.b).u9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 12:
                ax1 ax1Var = (ax1) this.b;
                df dfVar3 = (df) this.c;
                vf2 vf2Var = (vf2) this.d;
                sfc sfcVar = (sfc) obj;
                dfVar3.b(200L);
                boolean z2 = ax1Var.a.getMessagesController().r4.l.f && !TextUtils.isEmpty(ax1Var.a.getMessagesController().r4.f3.f);
                Object[] objArr2 = (sfcVar == null || !sfcVar.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(ax1Var.a.getParentActivity());
                if (z2) {
                    zArr2[0] = true;
                } else if (sfcVar != null && sfcVar.sensitive_can_change) {
                    zk2 zk2Var = new zk2(1, ax1Var.a.getResourceProvider(), ax1Var.a.getParentActivity());
                    zk2Var.setBackground(fqd.L0(false));
                    zk2Var.e(oo6.M0(2131748121, null), "", zArr2[0], false, false);
                    zk2Var.setPadding(oo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, oo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                    frameLayout.addView(zk2Var, hyg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    zk2Var.setOnClickListener(new yf(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ax1Var.a.getResourceProvider(), ax1Var.a.getParentActivity());
                alertDialog$Builder.a.V = oo6.M0(2131748112, null);
                alertDialog$Builder.a.X = oo6.M0(objArr2 != false ? 2131748114 : 2131748115, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.K = (byte) 9;
                alertDialog$Builder.g(oo6.M0(objArr2 != false ? 2131748113 : 2131752532, null), null);
                if (objArr2 == false) {
                    alertDialog$Builder.j(oo6.M0(2131748120, null), new mh(ax1Var, vf2Var, zArr2, z2, sfcVar));
                }
                ax1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 13:
                ax1 ax1Var2 = (ax1) this.b;
                hh7 hh7Var3 = (hh7) this.c;
                kw1 kw1Var = (kw1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    qx1 qx1Var3 = ax1Var2.a;
                    int G0 = hh7Var3.G0();
                    TLRPC.MessageMedia r1 = hh7.r1(hh7Var3.k);
                    if (r1 instanceof TLRPC.TL_messageMediaDice) {
                        ikc ikcVar = ((TLRPC.TL_messageMediaDice) r1).game_outcome;
                    }
                    x0 x0Var = new x0(ax1Var2, hh7Var3, (byte) 27);
                    int i10 = v8b.X1;
                    TLRPC.EmojiGameInfo emojiGameInfo = wp7.w1(qx1Var3.getCurrentAccount()).u5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        w41 w41Var = new w41(qx1Var3.getContext(), qx1Var3.getResourceProvider());
                        w41Var.a.setScaleX(1.25f);
                        w41Var.a.setScaleY(1.25f);
                        if (G0 == 1) {
                            w41Var.a.setImageResource(R.drawable.dice1);
                        } else if (G0 == 2) {
                            w41Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            ti9 ti9Var = w41Var.a;
                            if (G0 == 3) {
                                ti9Var.setImageResource(R.drawable.dice3);
                            } else if (G0 == 4) {
                                ti9Var.setImageResource(R.drawable.dice4);
                            } else if (G0 == 5) {
                                ti9Var.setImageResource(R.drawable.dice5);
                            } else if (G0 == 6) {
                                ti9Var.setImageResource(R.drawable.dice6);
                            } else {
                                ti9Var.setScaleX(0.8f);
                                w41Var.a.setScaleY(0.8f);
                                w41Var.a.setImageDrawable(o24.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(oo6.M0(2131744689, null));
                        spannableStringBuilder2.append((CharSequence) xhb.S0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) v71.b(oo6.M0(2131744687, null), new oma(qx1Var3, x0Var, b2), qx1Var3.getResourceProvider(), null));
                        an.F2(w41Var.b);
                        u71 u71Var = new u71(qx1Var3.getContext());
                        w41Var.b = u71Var;
                        u71Var.setSingleLine();
                        w41Var.b.setTypeface(Typeface.SANS_SERIF);
                        w41Var.b.setTextSize(1, 15.0f);
                        w41Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        w41Var.b.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
                        w41Var.addView(w41Var.b, hyg.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        w41Var.b.setText(xhb.a1(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        hrd.G(w41Var.b, fqd.pj, qx1Var3.getResourceProvider());
                        w41Var.setTextColor(fqd.u0(fqd.qj, qx1Var3.getResourceProvider()));
                        w41Var.b.setSingleLine(false);
                        w41Var.b.setMaxLines(2);
                        n51 n51Var = new n51(qx1Var3.getResourceProvider(), qx1Var3.getContext(), true);
                        n51Var.e(oo6.M0(2131744688, null));
                        n51Var.b = new f6a(x0Var, j, (byte) 3);
                        w41Var.setButton(n51Var);
                        w51.b0(qx1Var3).b(w41Var, 2750).j();
                        break;
                    }
                } else {
                    kw1Var.run();
                    break;
                }
                break;
            case 14:
                na2 na2Var = (na2) this.b;
                qx1 qx1Var4 = (qx1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (qx1Var4.f8()) {
                    dl.J(qx1Var4.getParentActivity(), qx1Var4.a(), new dg(na2Var, tL_messageMediaToDo, l2, b2));
                    break;
                } else {
                    na2Var.y0.c(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    na2Var.d.V(true);
                    break;
                }
            case 15:
                ((yp3) this.b).k4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 16:
                yp3 yp3Var = (yp3) this.b;
                df dfVar4 = (df) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                dfVar4.r(150L);
                Boolean bool4 = yp3Var.K.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    yp3Var.getMessagesController().k(l3.longValue(), yp3Var.getMessagesController().b2(Long.valueOf(yp3Var.L)), null, yp3Var, false, runnable, new pf(runnable, (byte) 11));
                    break;
                }
                break;
            case 17:
                h84 h84Var = (h84) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                int size = arrayList8.size();
                while (i2 < size) {
                    Object obj2 = arrayList8.get(i2);
                    i2++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet n0 = c57.e0(h84Var.a.J.g1).n0(c57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList7.add(new b84(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 18:
                xf4 xf4Var = (xf4) this.b;
                wf4 wf4Var = (wf4) this.c;
                hh7 hh7Var4 = (hh7) this.d;
                v1c v1cVar = (v1c) obj;
                xf4Var.b.put(wf4Var.b, v1cVar);
                hh7Var4.k.factcheck = v1cVar;
                break;
            case 19:
                Utilities.d.b(new wq1((il4) this.b, (String) this.c, (String) this.d, (ynb) obj, (byte) 17));
                break;
            case 20:
                c cVar = (c) this.b;
                xfe xfeVar = (xfe) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    xfeVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.Q.put(str11, walletuseraddress);
                    xfeVar.a(walletuseraddress, null);
                    break;
                }
            case 21:
                c cVar2 = (c) this.b;
                ege egeVar2 = (ege) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, egeVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 22:
                bf5 bf5Var = (bf5) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    bf5Var.l(walletstakinginfo);
                } else {
                    bf5Var.q(0L);
                    bf5Var.k(true);
                }
                cVar3.O();
                break;
            case 23:
                ug5 ug5Var = (ug5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                y92 y92Var = (y92) this.d;
                ug5Var.getClass();
                an.h3(new wq1(ug5Var, tonconnectsession, (String) obj, y92Var, (byte) 26));
                break;
            case 24:
                ug5 ug5Var2 = (ug5) this.b;
                rg5 rg5Var = (rg5) this.c;
                xa2 xa2Var = (xa2) this.d;
                String str12 = (String) obj;
                ug5Var2.getClass();
                if (!rg5Var.n && !ug5Var2.i(rg5Var) && ug5Var2.A(rg5Var) && str12 == null) {
                    z = true;
                }
                rg5Var.p = z;
                xa2Var.a(null, str12);
                break;
            case 25:
                ug5 ug5Var3 = (ug5) this.b;
                rg5 rg5Var2 = (rg5) this.c;
                ege egeVar3 = (ege) this.d;
                String str13 = (String) obj;
                rg5Var2.m = false;
                if (rg5Var2.r == null && ug5Var3.g == rg5Var2) {
                    ug5Var3.g = null;
                }
                egeVar3.a(str13);
                break;
            case 26:
                ih6 ih6Var = (ih6) this.b;
                jn6 jn6Var = (jn6) this.c;
                hoc hocVar2 = (hoc) this.d;
                goc gocVar2 = (goc) obj;
                jn6Var.setLoading(false);
                if (gocVar2 != null) {
                    ih6Var.V1.boosts++;
                    if (ih6Var.b2 == 32 && (P0 = wp7.w1(ih6Var.a).P0(-ih6Var.U1)) != null) {
                        P0.boosts_applied++;
                    }
                    ih6Var.g1();
                    ih6Var.m1(gocVar2, ih6Var.Y1);
                    tj1 tj1Var2 = ih6Var.W1;
                    tj1Var2.m = ih6Var.V1.next_level_boosts <= 0;
                    tj1Var2.l = true;
                    tj1Var2.a(hocVar2);
                    ih6Var.i1();
                    break;
                }
                break;
            case 27:
                cj6 cj6Var = (cj6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                mi5 mi5Var = (mi5) this.d;
                Long l4 = (Long) obj;
                TLRPC.User b22 = l4 == null ? null : wp7.w1(cj6Var.b).b2(l4);
                userArr[0] = b22;
                if (b22 == null) {
                    cj6Var.c();
                    uwb.v(null, 2131747703, cj6.d(), null);
                    break;
                } else {
                    mi5Var.run();
                    break;
                }
            case 28:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                s37 s37Var = (s37) this.d;
                ArrayList arrayList9 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList9;
                    s37Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            default:
                String str14 = (String) this.b;
                vg0 vg0Var = (vg0) this.c;
                String str15 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = o24.j(str14, null);
                    for (int i11 = 0; i11 < j2.size(); i11++) {
                        ((m24) j2.get(i11)).c = o24.c(((m24) j2.get(i11)).c.toString());
                    }
                    int i12 = 0;
                    while (true) {
                        if (i12 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i12);
                            int size2 = j2.size();
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj3 = j2.get(i13);
                                i13++;
                                m24 m24Var = (m24) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(o24.c(tL_messages_stickerSet.packs.get(i).emoticon), m24Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i12++;
                    }
                    if (document != null) {
                        vg0Var.q(mz5.b(document), str15, aw3.f(document, fqd.g6, 0.2f, null), document);
                        vg0Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }
}
