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
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class se7 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ se7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x06c6 A[SYNTHETIC] */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        int i;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        lqb P0;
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
                gg7 gg7Var = (gg7) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ne7 ne7Var = (ne7) this.d;
                rnd rndVar = (rnd) obj;
                ArrayList arrayList3 = new ArrayList();
                if (!rndVar.messages.isEmpty()) {
                    bm6 bm6Var = new bm6();
                    bm6 bm6Var2 = new bm6();
                    for (int i5 = 0; i5 < rndVar.users.size(); i5++) {
                        bm6Var.k(rndVar.users.get(i5).id, rndVar.users.get(i5));
                    }
                    for (int i6 = 0; i6 < rndVar.chats.size(); i6++) {
                        bm6Var2.k(rndVar.chats.get(i6).id, rndVar.chats.get(i6));
                    }
                    for (int i7 = 0; i7 < rndVar.messages.size(); i7++) {
                        z77 z77Var = new z77(gg7Var.currentAccount, rndVar.messages.get(i7), bm6Var, bm6Var2, true, false);
                        z77Var.R();
                        arrayList3.add(z77Var);
                    }
                    gg7Var.getFileLoader().m(arrayList3);
                }
                pm.h3(new t05((Object) gg7Var, (Object) rndVar, (Object) arrayList2, (Object) arrayList3, (Object) ne7Var, (byte) 26));
                break;
            case 1:
                qe qeVar = (qe) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (qeVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    bf bfVar = qeVar.o;
                    cn0 cn0Var = bfVar.H0;
                    if (cn0Var != null) {
                        cn0Var.updateColors();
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
                        sw0 webView = kVar.getWebView();
                        String str2 = c0a.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = j4h.x(uri, "https", null, uri.getEncodedPath(), "/");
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
                gg7.w1(lVar2.b0).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    gg7.w1(lVar2.b0).m(str4, true);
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
                p00 p00Var = (p00) this.b;
                ((boolean[]) this.c)[0] = false;
                new q5(p00Var.getContext(), (wue) this.d, p00Var.f2, (List) obj).show();
                break;
            case 5:
                a10 a10Var = (a10) this.b;
                boolean[] zArr = (boolean[]) this.c;
                wue wueVar = (wue) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (a10Var.g2 != null) {
                    new q5(a10Var.getContext(), wueVar, a10Var.g2, list).show();
                    a10Var.dismiss();
                    break;
                }
                break;
            case 6:
                e40 e40Var = (e40) this.b;
                bf bfVar2 = (bf) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                k1c k1cVar = (k1c) obj;
                if (k1cVar == null) {
                    bfVar2.dismiss();
                    break;
                } else {
                    jge jgeVar = new jge();
                    jgeVar.peer = gg7.w1(e40Var.a).n1(zhf.h(e40Var.a).e());
                    n3c n3cVar = new n3c();
                    jgeVar.media = n3cVar;
                    n3cVar.file = k1cVar;
                    n3cVar.mime_type = document.mime_type;
                    n3cVar.attributes.addAll(document.attributes);
                    ConnectionsManager.getInstance(e40Var.a).sendRequest(jgeVar, new ym(e40Var, bfVar2, b2));
                    break;
                }
            case 7:
                ww0 ww0Var = (ww0) this.b;
                String str5 = (String) this.c;
                uw0 uw0Var = (uw0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    ww0Var.u(uw0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 8:
                vh1 vh1Var = (vh1) this.b;
                osd osdVar = (osd) this.c;
                yjf yjfVar = (yjf) this.d;
                psd psdVar = (psd) obj;
                vh1Var.m = osdVar.next_level_boosts <= 0;
                vh1Var.a(psdVar);
                yjfVar.a(vh1Var);
                break;
            case 9:
                wu1 wu1Var = (wu1) this.b;
                u77 u77Var = (u77) this.c;
                z77 z77Var2 = (z77) this.d;
                Long l = (Long) obj;
                if (u77Var != null) {
                    ArrayList arrayList4 = u77Var.d;
                    for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                        if (!wu1Var.getSendMessagesHelper().j0(l.longValue(), (z77) arrayList4.get(i10), false)) {
                            b2 = 0;
                        }
                    }
                    if (b2 != 0 && wu1Var.k4 == 0) {
                        wu1Var.oa(false);
                        break;
                    }
                } else if (wu1Var.getSendMessagesHelper().j0(l.longValue(), z77Var2, false)) {
                    wu1Var.be(false);
                    if (wu1Var.k4 == 0) {
                        wu1Var.oa(false);
                        break;
                    }
                }
                break;
            case 10:
                wu1 wu1Var2 = (wu1) this.b;
                s8d s8dVar = (s8d) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (wu1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (s8dVar != null) {
                        intent2.putExtra("name", uv2.m(0, s8dVar.first_name, s8dVar.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (str6.startsWith("+")) {
                        i = 2;
                    } else {
                        s8d f2 = wu1Var2.getUserConfig().f();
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
                                oy2 oy2Var = new oy2();
                                oy2Var.a = split[i2];
                                String str7 = split[0];
                                oy2Var.c = str7;
                                i = i2;
                                try {
                                    oy2Var.d = split[1];
                                    List list2 = (List) hashMap.get(str7);
                                    if (list2 == null) {
                                        String str8 = split[0];
                                        ArrayList arrayList6 = new ArrayList();
                                        hashMap.put(str8, arrayList6);
                                        list2 = arrayList6;
                                    }
                                    list2.add(oy2Var);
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
                                            String str10 = ((oy2) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = zo6.o("+", str10, str6);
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
                                    str6 = zo6.o("+", upperCase, str6);
                                }
                            }
                            e = e3;
                            qe4.g(e, true);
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
                    wu1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 11:
                ((wu1) this.b).u9((mkb) this.d, (s8d) this.c);
                break;
            case 12:
                ((wu1) this.b).ec((c8) this.c, (String) obj, (String) this.d);
                break;
            case 13:
                iu1 iu1Var = (iu1) this.b;
                bf bfVar3 = (bf) this.c;
                hc2 hc2Var = (hc2) this.d;
                bed bedVar = (bed) obj;
                bfVar3.b(200L);
                boolean z2 = iu1Var.a.getMessagesController().r4.l.f && !TextUtils.isEmpty((String) iu1Var.a.getMessagesController().r4.h3.g);
                Object[] objArr2 = (bedVar == null || !bedVar.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(iu1Var.a.getParentActivity());
                if (z2) {
                    zArr2[0] = true;
                } else if (bedVar != null && bedVar.sensitive_can_change) {
                    bh2 bh2Var = new bh2(1, iu1Var.a.getResourceProvider(), iu1Var.a.getParentActivity());
                    bh2Var.setBackground(ave.L0(false));
                    bh2Var.e(rf6.M0(2131748088, null), "", zArr2[0], false, false);
                    bh2Var.setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                    frameLayout.addView(bh2Var, g2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    bh2Var.setOnClickListener(new nf(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iu1Var.a.getResourceProvider(), iu1Var.a.getParentActivity());
                alertDialog$Builder.a.V = rf6.M0(2131748079, null);
                alertDialog$Builder.a.X = rf6.M0(objArr2 != false ? 2131748081 : 2131748082, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.K = (byte) 9;
                alertDialog$Builder.g(rf6.M0(objArr2 != false ? 2131748080 : 2131752532, null), null);
                if (objArr2 == false) {
                    alertDialog$Builder.j(rf6.M0(2131748087, null), new lh(iu1Var, hc2Var, zArr2, z2, bedVar));
                }
                iu1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 14:
                iu1 iu1Var2 = (iu1) this.b;
                z77 z77Var3 = (z77) this.c;
                au1 au1Var = (au1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    wu1 wu1Var3 = iu1Var2.a;
                    int G0 = z77Var3.G0();
                    mfc s1 = z77.s1(z77Var3.k);
                    if (s1 instanceof pfc) {
                        nmd nmdVar = ((pfc) s1).game_outcome;
                    }
                    x0 x0Var = new x0(iu1Var2, z77Var3, (byte) 26);
                    int i11 = vta.X1;
                    kmd kmdVar = gg7.w1(wu1Var3.getCurrentAccount()).u5;
                    if (kmdVar instanceof lmd) {
                        long j = ((lmd) kmdVar).prev_stake;
                        j31 j31Var = new j31(wu1Var3.getContext(), wu1Var3.getResourceProvider());
                        j31Var.a.setScaleX(1.25f);
                        j31Var.a.setScaleY(1.25f);
                        if (G0 == 1) {
                            j31Var.a.setImageResource(R.drawable.dice1);
                        } else if (G0 == 2) {
                            j31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            d79 d79Var = j31Var.a;
                            if (G0 == 3) {
                                d79Var.setImageResource(R.drawable.dice3);
                            } else if (G0 == 4) {
                                d79Var.setImageResource(R.drawable.dice4);
                            } else if (G0 == 5) {
                                d79Var.setImageResource(R.drawable.dice5);
                            } else if (G0 == 6) {
                                d79Var.setImageResource(R.drawable.dice6);
                            } else {
                                d79Var.setScaleX(0.8f);
                                j31Var.a.setScaleY(0.8f);
                                j31Var.a.setImageDrawable(wx3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131744654, null));
                        spannableStringBuilder2.append((CharSequence) n2b.S0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) h61.b(rf6.M0(2131744652, null), new s2a((Object) wu1Var3, (Object) x0Var, (byte) 29), wu1Var3.getResourceProvider(), null));
                        pm.F2(j31Var.b);
                        g61 g61Var = new g61(wu1Var3.getContext());
                        j31Var.b = g61Var;
                        g61Var.setSingleLine();
                        j31Var.b.setTypeface(Typeface.SANS_SERIF);
                        j31Var.b.setTextSize(1, 15.0f);
                        j31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        j31Var.b.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
                        j31Var.addView(j31Var.b, g2i.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        j31Var.b.setText(n2b.a1(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        bwe.G(j31Var.b, ave.pj, wu1Var3.getResourceProvider());
                        j31Var.setTextColor(ave.u0(ave.qj, wu1Var3.getResourceProvider()));
                        j31Var.b.setSingleLine(false);
                        j31Var.b.setMaxLines(2);
                        a41 a41Var = new a41(wu1Var3.getResourceProvider(), wu1Var3.getContext(), true);
                        a41Var.e(rf6.M0(2131744653, null));
                        a41Var.b = new ys9(x0Var, j, c);
                        j31Var.setButton(a41Var);
                        j41.b0(wu1Var3).b(j31Var, 2750).j();
                        break;
                    }
                } else {
                    au1Var.run();
                    break;
                }
                break;
            case 15:
                i72 i72Var = (i72) this.b;
                wu1 wu1Var4 = (wu1) this.c;
                kgc kgcVar = (kgc) this.d;
                Long l2 = (Long) obj;
                if (wu1Var4.f8()) {
                    sk.J(wu1Var4.getParentActivity(), wu1Var4.a(), new cg((Object) i72Var, (Object) kgcVar, (Object) l2, (byte) 24));
                    break;
                } else {
                    i72Var.y0.b(kgcVar, null, null, null, true, 0, l2.longValue());
                    i72Var.d.V(true);
                    break;
                }
            case 16:
                ((jl3) this.b).k4((mkb) this.c, (LaunchActivity) this.d);
                break;
            case 17:
                jl3 jl3Var = (jl3) this.b;
                bf bfVar4 = (bf) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                bfVar4.r(150L);
                Boolean bool4 = jl3Var.K.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    jl3Var.getMessagesController().k(l3.longValue(), jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.L)), null, jl3Var, false, runnable, new eg(runnable, (byte) 11));
                    break;
                }
            case 18:
                y24 y24Var = (y24) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                int size = arrayList8.size();
                while (i4 < size) {
                    Object obj2 = arrayList8.get(i4);
                    i4++;
                    szc szcVar = (szc) obj2;
                    if (szcVar instanceof uzc) {
                        arrayList = ((uzc) szcVar).documents;
                    } else if (szcVar instanceof xzc) {
                        dpd n0 = cw6.e0(y24Var.a.J.g1).n0(cw6.c0(szcVar.set), Integer.valueOf(szcVar.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = szcVar.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList7.add(new t24(szcVar, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 19:
                ia4 ia4Var = (ia4) this.b;
                ha4 ha4Var = (ha4) this.c;
                z77 z77Var4 = (z77) this.d;
                uxb uxbVar = (uxb) obj;
                ia4Var.b.put(ha4Var.b, uxbVar);
                z77Var4.k.factcheck = uxbVar;
                break;
            case 20:
                Utilities.d.b(new wo1((nf4) this.b, (String) this.c, (String) this.d, (e8b) obj, (byte) 17));
                break;
            case 21:
                c cVar = (c) this.b;
                rjf rjfVar = (rjf) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    rjfVar.a(null, null);
                    break;
                } else {
                    mcd mcdVar = new mcd();
                    mcdVar.user_id = 0L;
                    mcdVar.address = str11;
                    mcdVar.public_key = bArr;
                    cVar.Q.put(str11, mcdVar);
                    rjfVar.a(mcdVar, null);
                    break;
                }
            case 22:
                c cVar2 = (c) this.b;
                yjf yjfVar2 = (yjf) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, yjfVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 23:
                h85 h85Var = (h85) this.b;
                avd avdVar = (avd) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    h85Var.l(avdVar);
                } else {
                    h85Var.q(0L);
                    h85Var.k(true);
                }
                cVar3.O();
                break;
            case 24:
                aa5 aa5Var = (aa5) this.b;
                u1d u1dVar = (u1d) this.c;
                v62 v62Var = (v62) this.d;
                aa5Var.getClass();
                pm.h3(new wo1(aa5Var, u1dVar, (String) obj, v62Var, (byte) 26));
                break;
            case 25:
                aa5 aa5Var2 = (aa5) this.b;
                x95 x95Var = (x95) this.c;
                s72 s72Var = (s72) this.d;
                String str12 = (String) obj;
                aa5Var2.getClass();
                if (!x95Var.n && !aa5Var2.i(x95Var) && aa5Var2.A(x95Var) && str12 == null) {
                    z = true;
                }
                x95Var.p = z;
                s72Var.a(null, str12);
                break;
            case 26:
                aa5 aa5Var3 = (aa5) this.b;
                x95 x95Var2 = (x95) this.c;
                yjf yjfVar3 = (yjf) this.d;
                String str13 = (String) obj;
                x95Var2.m = false;
                if (x95Var2.r == null && aa5Var3.g == x95Var2) {
                    aa5Var3.g = null;
                }
                yjfVar3.a(str13);
                break;
            case 27:
                z76 z76Var = (z76) this.b;
                vd6 vd6Var = (vd6) this.c;
                psd psdVar2 = (psd) this.d;
                osd osdVar2 = (osd) obj;
                vd6Var.setLoading(false);
                if (osdVar2 != null) {
                    z76Var.V1.boosts++;
                    if (z76Var.b2 == 32 && (P0 = gg7.w1(z76Var.a).P0(-z76Var.U1)) != null) {
                        P0.boosts_applied++;
                    }
                    z76Var.g1();
                    z76Var.m1(osdVar2, z76Var.Y1);
                    vh1 vh1Var2 = z76Var.W1;
                    vh1Var2.m = z76Var.V1.next_level_boosts <= 0;
                    vh1Var2.l = true;
                    vh1Var2.a(psdVar2);
                    z76Var.i1();
                    break;
                }
                break;
            case 28:
                p96 p96Var = (p96) this.b;
                s8d[] s8dVarArr = (s8d[]) this.c;
                tb5 tb5Var = (tb5) this.d;
                Long l4 = (Long) obj;
                s8d b22 = l4 == null ? null : gg7.w1(p96Var.b).b2(l4);
                s8dVarArr[0] = b22;
                if (b22 == null) {
                    p96Var.c();
                    loa.v(null, 2131747670, p96.d(), null);
                    break;
                } else {
                    tb5Var.run();
                    break;
                }
            default:
                boolean[] zArr3 = (boolean[]) this.b;
                int[] iArr = (int[]) this.c;
                yjf yjfVar4 = (yjf) this.d;
                if (!((Boolean) obj).booleanValue()) {
                    zArr3[0] = true;
                }
                int i12 = iArr[0] - 1;
                iArr[0] = i12;
                if (i12 == 0 && yjfVar4 != null) {
                    yjfVar4.a(Boolean.valueOf(!zArr3[0]));
                    break;
                }
                break;
        }
    }
}
