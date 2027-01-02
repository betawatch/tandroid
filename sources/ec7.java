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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec7 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ec7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:214:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x06c2 A[SYNTHETIC] */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        int i;
        BufferedReader bufferedReader;
        ArrayList<dsb> arrayList;
        nlb P0;
        byte b = 5;
        int i2 = 2;
        int i3 = 4;
        char c = 4;
        r9 = false;
        r9 = false;
        r9 = false;
        boolean z = false;
        int i4 = 0;
        Object[] objArr = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                rd7 rd7Var = (rd7) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                zb7 zb7Var = (zb7) this.d;
                wnd wndVar = (wnd) obj;
                ArrayList arrayList3 = new ArrayList();
                if (!wndVar.messages.isEmpty()) {
                    xj6 xj6Var = new xj6();
                    xj6 xj6Var2 = new xj6();
                    for (int i5 = 0; i5 < wndVar.users.size(); i5++) {
                        xj6Var.k(wndVar.users.get(i5).id, wndVar.users.get(i5));
                    }
                    for (int i6 = 0; i6 < wndVar.chats.size(); i6++) {
                        xj6Var2.k(wndVar.chats.get(i6).id, wndVar.chats.get(i6));
                    }
                    for (int i7 = 0; i7 < wndVar.messages.size(); i7++) {
                        n57 n57Var = new n57(rd7Var.currentAccount, wndVar.messages.get(i7), xj6Var, xj6Var2, true, false);
                        n57Var.R();
                        arrayList3.add(n57Var);
                    }
                    rd7Var.getFileLoader().m(arrayList3);
                }
                pm.h3(new xy4((Object) rd7Var, (Object) wndVar, (Object) arrayList2, (Object) arrayList3, (Object) zb7Var, (byte) 26));
                break;
            case 1:
                qe qeVar = (qe) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (qeVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    bf bfVar = qeVar.o;
                    zm0 zm0Var = bfVar.H0;
                    if (zm0Var != null) {
                        zm0Var.updateColors();
                        bfVar.b1.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                l lVar = (l) this.b;
                k kVar = (k) this.c;
                Activity activity = (Activity) this.d;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str) && kVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.trim());
                    pm.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i8 = 0;
                    for (int i9 = 0; i9 < uRLSpanArr.length; i9++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i9]), length);
                        i8 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i9]), i8);
                    }
                    lVar.l0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length <= 0 || length != 0 || i8 <= 0) && (uri == null || uri.getScheme() == null)) {
                        ib.b(activity, str);
                        ow0 webView = kVar.getWebView();
                        String str2 = sv9.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = i4h.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        kVar.getWebView().loadUrl(str);
                        break;
                    }
                }
                break;
            case 3:
                l lVar2 = (l) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                rd7.w1(lVar2.b0).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    rd7.w1(lVar2.b0).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.P1 = new ku(lVar2, b);
                    break;
                } else {
                    lVar2.a0();
                    break;
                }
                break;
            case 4:
                o00 o00Var = (o00) this.b;
                ((boolean[]) this.c)[0] = false;
                new q5(o00Var.getContext(), (ave) this.d, o00Var.f2, (List) obj).show();
                break;
            case 5:
                z00 z00Var = (z00) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ave aveVar = (ave) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (z00Var.g2 != null) {
                    new q5(z00Var.getContext(), aveVar, z00Var.g2, list).show();
                    z00Var.dismiss();
                    break;
                }
                break;
            case 6:
                d40 d40Var = (d40) this.b;
                bf bfVar2 = (bf) this.c;
                dsb dsbVar = (dsb) this.d;
                qzb qzbVar = (qzb) obj;
                if (qzbVar == null) {
                    bfVar2.dismiss();
                    break;
                } else {
                    rge rgeVar = new rge();
                    rgeVar.peer = rd7.w1(d40Var.a).n1(yhf.h(d40Var.a).e());
                    w1c w1cVar = new w1c();
                    rgeVar.media = w1cVar;
                    w1cVar.file = qzbVar;
                    w1cVar.mime_type = dsbVar.mime_type;
                    w1cVar.attributes.addAll(dsbVar.attributes);
                    ConnectionsManager.getInstance(d40Var.a).sendRequest(rgeVar, new ym(d40Var, bfVar2, b2));
                    break;
                }
            case 7:
                sw0 sw0Var = (sw0) this.b;
                String str5 = (String) this.c;
                qw0 qw0Var = (qw0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    sw0Var.u(qw0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 8:
                ph1 ph1Var = (ph1) this.b;
                usd usdVar = (usd) this.c;
                xjf xjfVar = (xjf) this.d;
                vsd vsdVar = (vsd) obj;
                ph1Var.m = usdVar.next_level_boosts <= 0;
                ph1Var.a(vsdVar);
                xjfVar.a(ph1Var);
                break;
            case 9:
                ku1 ku1Var = (ku1) this.b;
                i57 i57Var = (i57) this.c;
                n57 n57Var2 = (n57) this.d;
                Long l = (Long) obj;
                if (i57Var != null) {
                    ArrayList arrayList4 = i57Var.d;
                    for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                        if (!ku1Var.getSendMessagesHelper().j0(l.longValue(), (n57) arrayList4.get(i10), false)) {
                            b2 = 0;
                        }
                    }
                    if (b2 != 0 && ku1Var.k4 == 0) {
                        ku1Var.oa(false);
                        break;
                    }
                } else if (ku1Var.getSendMessagesHelper().j0(l.longValue(), n57Var2, false)) {
                    ku1Var.be(false);
                    if (ku1Var.k4 == 0) {
                        ku1Var.oa(false);
                        break;
                    }
                }
                break;
            case 10:
                ku1 ku1Var2 = (ku1) this.b;
                w8d w8dVar = (w8d) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (ku1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (w8dVar != null) {
                        intent2.putExtra("name", wu2.m(0, w8dVar.first_name, w8dVar.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (str6.startsWith("+")) {
                        i = 2;
                    } else {
                        w8d f2 = ku1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            e = e2;
                            i = i2;
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                ox2 ox2Var = new ox2();
                                ox2Var.a = split[i2];
                                String str7 = split[0];
                                ox2Var.c = str7;
                                i = i2;
                                try {
                                    ox2Var.d = split[1];
                                    List list2 = (List) hashMap.get(str7);
                                    if (list2 == null) {
                                        String str8 = split[0];
                                        ArrayList arrayList6 = new ArrayList();
                                        hashMap.put(str8, arrayList6);
                                        list2 = arrayList6;
                                    }
                                    list2.add(ox2Var);
                                    i2 = i;
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            } else {
                                i = i2;
                                bufferedReader.close();
                                String str9 = f2.phone;
                                while (true) {
                                    if (i3 >= 1) {
                                        List list3 = (List) hashMap.get(str9.substring(0, i3));
                                        if (list3 == null || list3.size() <= 0) {
                                            i3--;
                                        } else {
                                            String str10 = ((ox2) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = tm6.p("+", str10, str6);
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
                                    str6 = tm6.p("+", upperCase, str6);
                                }
                            }
                            e = e3;
                            xc4.g(e, true);
                            String str92 = f2.phone;
                            while (true) {
                                if (i3 >= 1) {
                                }
                                i3--;
                            }
                            if (objArr == null) {
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", Integer.valueOf(i));
                    arrayList5.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList5);
                    ku1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 11:
                ((ku1) this.b).u9((efb) this.d, (w8d) this.c);
                break;
            case 12:
                ((ku1) this.b).ec((c8) this.c, (String) obj, (String) this.d);
                break;
            case 13:
                wt1 wt1Var = (wt1) this.b;
                bf bfVar3 = (bf) this.c;
                nb2 nb2Var = (nb2) this.d;
                eed eedVar = (eed) obj;
                bfVar3.b(200L);
                boolean z2 = wt1Var.a.getMessagesController().r4.l.f && !TextUtils.isEmpty((String) wt1Var.a.getMessagesController().r4.h3.g);
                Object[] objArr2 = (eedVar == null || !eedVar.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(wt1Var.a.getParentActivity());
                if (z2) {
                    zArr2[0] = true;
                } else if (eedVar != null && eedVar.sensitive_can_change) {
                    gg2 gg2Var = new gg2(1, wt1Var.a.getResourceProvider(), wt1Var.a.getParentActivity());
                    gg2Var.setBackground(eve.L0(false));
                    gg2Var.e(md6.M0(2131748088, null), "", zArr2[0], false, false);
                    gg2Var.setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                    frameLayout.addView(gg2Var, f2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    gg2Var.setOnClickListener(new kf(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wt1Var.a.getResourceProvider(), wt1Var.a.getParentActivity());
                alertDialog$Builder.a.V = md6.M0(2131748079, null);
                alertDialog$Builder.a.X = md6.M0(objArr2 != false ? 2131748081 : 2131748082, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.K = (byte) 9;
                alertDialog$Builder.g(md6.M0(objArr2 != false ? 2131748080 : 2131752532, null), null);
                if (objArr2 == false) {
                    alertDialog$Builder.j(md6.M0(2131748087, null), new nh(wt1Var, nb2Var, zArr2, z2, eedVar));
                }
                wt1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 14:
                wt1 wt1Var2 = (wt1) this.b;
                n57 n57Var3 = (n57) this.c;
                pt1 pt1Var = (pt1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    ku1 ku1Var3 = wt1Var2.a;
                    int G0 = n57Var3.G0();
                    fec s1 = n57.s1(n57Var3.k);
                    if (s1 instanceof iec) {
                        smd smdVar = ((iec) s1).game_outcome;
                    }
                    x0 x0Var = new x0(wt1Var2, n57Var3, (byte) 26);
                    int i11 = zoa.X1;
                    pmd pmdVar = rd7.w1(ku1Var3.getCurrentAccount()).u5;
                    if (pmdVar instanceof qmd) {
                        long j = ((qmd) pmdVar).prev_stake;
                        e31 e31Var = new e31(ku1Var3.getContext(), ku1Var3.getResourceProvider());
                        e31Var.a.setScaleX(1.25f);
                        e31Var.a.setScaleY(1.25f);
                        if (G0 == 1) {
                            e31Var.a.setImageResource(R.drawable.dice1);
                        } else if (G0 == 2) {
                            e31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            p39 p39Var = e31Var.a;
                            if (G0 == 3) {
                                p39Var.setImageResource(R.drawable.dice3);
                            } else if (G0 == 4) {
                                p39Var.setImageResource(R.drawable.dice4);
                            } else if (G0 == 5) {
                                p39Var.setImageResource(R.drawable.dice5);
                            } else if (G0 == 6) {
                                p39Var.setImageResource(R.drawable.dice6);
                            } else {
                                p39Var.setScaleX(0.8f);
                                e31Var.a.setScaleY(0.8f);
                                e31Var.a.setImageDrawable(lw3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(md6.M0(2131744653, null));
                        spannableStringBuilder2.append((CharSequence) oxa.S0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) b61.b(md6.M0(2131744651, null), new iy9((Object) ku1Var3, (Object) x0Var, (byte) 29), ku1Var3.getResourceProvider(), null));
                        pm.F2(e31Var.b);
                        a61 a61Var = new a61(ku1Var3.getContext());
                        e31Var.b = a61Var;
                        a61Var.setSingleLine();
                        e31Var.b.setTypeface(Typeface.SANS_SERIF);
                        e31Var.b.setTextSize(1, 15.0f);
                        e31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        e31Var.b.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
                        e31Var.addView(e31Var.b, f2i.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        e31Var.b.setText(oxa.a1(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        fwe.G(e31Var.b, eve.pj, ku1Var3.getResourceProvider());
                        e31Var.setTextColor(eve.u0(eve.qj, ku1Var3.getResourceProvider()));
                        e31Var.b.setSingleLine(false);
                        e31Var.b.setMaxLines(2);
                        u31 u31Var = new u31(ku1Var3.getResourceProvider(), ku1Var3.getContext(), true);
                        u31Var.e(md6.M0(2131744652, null));
                        u31Var.b = new po9(x0Var, j, c);
                        e31Var.setButton(u31Var);
                        d41.b0(ku1Var3).b(e31Var, 2750).j();
                        break;
                    }
                } else {
                    pt1Var.run();
                    break;
                }
                break;
            case 15:
                s62 s62Var = (s62) this.b;
                ku1 ku1Var4 = (ku1) this.c;
                efc efcVar = (efc) this.d;
                Long l2 = (Long) obj;
                if (ku1Var4.f8()) {
                    sk.J(ku1Var4.getParentActivity(), ku1Var4.a(), new eg((Object) s62Var, (Object) efcVar, (Object) l2, (byte) 24));
                    break;
                } else {
                    s62Var.y0.a(efcVar, null, null, null, true, 0, l2.longValue());
                    s62Var.d.V(true);
                    break;
                }
            case 16:
                ((dk3) this.b).k4((efb) this.c, (LaunchActivity) this.d);
                break;
            case 17:
                dk3 dk3Var = (dk3) this.b;
                bf bfVar4 = (bf) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                bfVar4.r(150L);
                if (dk3Var.K.bot_participant) {
                    dk3Var.getMessagesController().k(l3.longValue(), dk3Var.getMessagesController().b2(Long.valueOf(dk3Var.L)), null, dk3Var, false, runnable, new gg(runnable, (byte) 11));
                    break;
                } else {
                    runnable.run();
                    break;
                }
            case 18:
                zq3 zq3Var = (zq3) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                int size = arrayList8.size();
                while (i4 < size) {
                    Object obj2 = arrayList8.get(i4);
                    i4++;
                    vzc vzcVar = (vzc) obj2;
                    if (vzcVar instanceof xzc) {
                        arrayList = ((xzc) vzcVar).documents;
                    } else if (vzcVar instanceof a0d) {
                        jpd n0 = ut6.e0(((h14) zq3Var.b).J.g1).n0(ut6.c0(vzcVar.set), Integer.valueOf(vzcVar.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = vzcVar.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList7.add(new c14(vzcVar, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 19:
                q84 q84Var = (q84) this.b;
                p84 p84Var = (p84) this.c;
                n57 n57Var4 = (n57) this.d;
                mvb mvbVar = (mvb) obj;
                q84Var.b.put(p84Var.b, mvbVar);
                n57Var4.k.factcheck = mvbVar;
                break;
            case 20:
                Utilities.d.b(new po1((ud4) this.b, (String) this.c, (String) this.d, (z2b) obj, (byte) 17));
                break;
            case 21:
                c cVar = (c) this.b;
                qjf qjfVar = (qjf) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    qjfVar.a(null, null);
                    break;
                } else {
                    qcd qcdVar = new qcd();
                    qcdVar.user_id = 0L;
                    qcdVar.address = str11;
                    qcdVar.public_key = bArr;
                    cVar.Q.put(str11, qcdVar);
                    qjfVar.a(qcdVar, null);
                    break;
                }
            case 22:
                c cVar2 = (c) this.b;
                xjf xjfVar2 = (xjf) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, xjfVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 23:
                l65 l65Var = (l65) this.b;
                fvd fvdVar = (fvd) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    l65Var.l(fvdVar);
                } else {
                    l65Var.q(0L);
                    l65Var.k(true);
                }
                cVar3.O();
                break;
            case 24:
                e85 e85Var = (e85) this.b;
                y1d y1dVar = (y1d) this.c;
                h62 h62Var = (h62) this.d;
                e85Var.getClass();
                pm.h3(new po1(e85Var, y1dVar, (String) obj, h62Var, (byte) 26));
                break;
            case 25:
                e85 e85Var2 = (e85) this.b;
                b85 b85Var = (b85) this.c;
                c72 c72Var = (c72) this.d;
                String str12 = (String) obj;
                e85Var2.getClass();
                if (!b85Var.n && !e85Var2.i(b85Var) && e85Var2.A(b85Var) && str12 == null) {
                    z = true;
                }
                b85Var.p = z;
                c72Var.a(null, str12);
                break;
            case 26:
                e85 e85Var3 = (e85) this.b;
                b85 b85Var2 = (b85) this.c;
                xjf xjfVar3 = (xjf) this.d;
                String str13 = (String) obj;
                b85Var2.m = false;
                if (b85Var2.r == null && e85Var3.g == b85Var2) {
                    e85Var3.g = null;
                }
                xjfVar3.a(str13);
                break;
            case 27:
                u56 u56Var = (u56) this.b;
                tb6 tb6Var = (tb6) this.c;
                vsd vsdVar2 = (vsd) this.d;
                usd usdVar2 = (usd) obj;
                tb6Var.setLoading(false);
                if (usdVar2 != null) {
                    u56Var.V1.boosts++;
                    if (u56Var.b2 == 32 && (P0 = rd7.w1(u56Var.a).P0(-u56Var.U1)) != null) {
                        P0.boosts_applied++;
                    }
                    u56Var.g1();
                    u56Var.m1(usdVar2, u56Var.Y1);
                    ph1 ph1Var2 = u56Var.W1;
                    ph1Var2.m = u56Var.V1.next_level_boosts <= 0;
                    ph1Var2.l = true;
                    ph1Var2.a(vsdVar2);
                    u56Var.i1();
                    break;
                }
                break;
            case 28:
                m76 m76Var = (m76) this.b;
                w8d[] w8dVarArr = (w8d[]) this.c;
                x95 x95Var = (x95) this.d;
                Long l4 = (Long) obj;
                w8d b22 = l4 == null ? null : rd7.w1(m76Var.b).b2(l4);
                w8dVarArr[0] = b22;
                if (b22 == null) {
                    m76Var.c();
                    dja.u(null, 2131747670, m76.d(), null);
                    break;
                } else {
                    x95Var.run();
                    break;
                }
            default:
                boolean[] zArr3 = (boolean[]) this.b;
                int[] iArr = (int[]) this.c;
                xjf xjfVar4 = (xjf) this.d;
                if (!((Boolean) obj).booleanValue()) {
                    zArr3[0] = true;
                }
                int i12 = iArr[0] - 1;
                iArr[0] = i12;
                if (i12 == 0 && xjfVar4 != null) {
                    xjfVar4.a(Boolean.valueOf(!zArr3[0]));
                    break;
                }
                break;
        }
    }
}
