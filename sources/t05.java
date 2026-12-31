// default package

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Base64;
import android.util.SparseArray;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ t05(rd5 rd5Var, bf bfVar, TLObject tLObject, vje vjeVar, jxb jxbVar) {
        this.a = (byte) 6;
        this.c = rd5Var;
        this.e = bfVar;
        this.d = tLObject;
        this.f = vjeVar;
        this.b = jxbVar;
    }

    private final void a() {
        gg7 gg7Var = (gg7) this.c;
        rnd rndVar = (rnd) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ne7 ne7Var = (ne7) this.b;
        gg7Var.o4(rndVar.users, true);
        gg7Var.h4(rndVar.chats, true);
        int i = ((z77) arrayList.get(arrayList.size() - 1)).k.date;
        int i2 = 0;
        int i3 = 0;
        while (i2 < arrayList2.size()) {
            z77 z77Var = (z77) arrayList2.get(i2);
            if (z77Var.k.date < i) {
                break;
            }
            while (i3 < arrayList.size() && ((z77) arrayList.get(i3)).k.date > z77Var.k.date) {
                i3++;
            }
            arrayList.add(i3, z77Var);
            i2++;
            i3++;
        }
        ne7Var.run();
    }

    private final void b() {
        gg7 gg7Var = (gg7) this.c;
        ond ondVar = (ond) this.d;
        bm6 bm6Var = (bm6) this.e;
        bm6 bm6Var2 = (bm6) this.f;
        bm6 bm6Var3 = (bm6) this.b;
        gg7Var.o4(ondVar.users, false);
        gg7Var.h4(ondVar.chats, false);
        gg7Var.getNotificationCenter().k(ws7.Q0, bm6Var, bm6Var2, bm6Var3, Boolean.FALSE);
    }

    private final void c() {
        ((vjf) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:300:0x0736, code lost:
    
        if ("THEME_FORMAT_INVALID".equals(r0.text) != false) goto L239;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:350:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:352:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        l85 l85Var;
        String h;
        byte[] bArr;
        tyb tybVar;
        byte b;
        byte b2;
        byte b3;
        tn tnVar;
        mbd mbdVar;
        m mVar;
        j41 d;
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        byte b4 = 2;
        String str2 = null;
        final byte b5 = 0;
        r12 = 0;
        byte b6 = 0;
        final byte b7 = 1;
        switch (this.a) {
            case 0:
                x05 x05Var = (x05) this.c;
                t11 t11Var = (t11) this.d;
                bf bfVar = (bf) this.e;
                g8d g8dVar = (g8d) this.f;
                jxb jxbVar = (jxb) this.b;
                rua ruaVar = x05Var.C1;
                if (ruaVar != null) {
                    ruaVar.run();
                }
                t11Var.c(false);
                bfVar.dismiss();
                x05Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (g8dVar == null) {
                        j41.b0(T).f0(jxbVar, false);
                        return;
                    }
                    c41 I = j41.b0(T).I(R.raw.forward, rf6.M0(2131749548, null), pm.X2(rf6.a0(null, null, 2131749549, x05Var.m1, nth.s(x05Var.n1))));
                    I.u = true;
                    I.j();
                    return;
                }
                return;
            case 1:
                i15 i15Var = (i15) this.c;
                TLObject tLObject = (TLObject) this.d;
                t8d t8dVar = (t8d) this.e;
                elb elbVar = (elb) this.f;
                jxb jxbVar2 = (jxb) this.b;
                jy0 jy0Var = i15Var.c;
                if (loa.d(flb.b, tLObject)) {
                    c41 Q = new j41(jy0Var, i15Var.K0).Q(R.raw.contact_check, 36, rf6.M0(2131746389, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                }
                if (t8dVar != null) {
                    int i5 = t8dVar.flags2;
                    if (elbVar == null) {
                        t8dVar.flags2 = i5 & (-33);
                    } else {
                        t8dVar.flags2 = i5 | 32;
                    }
                    t8dVar.birthday = elbVar;
                    wi7.c0(i15Var.a).r2(t8dVar, false);
                }
                if (jxbVar2 == null || (str = jxbVar2.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    os2.v(null, 2131743292, new j41(jy0Var, i15Var.K0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, i15Var.K0, i15Var.getContext());
                    alertDialog$Builder.a.V = rf6.M0(2131746385, null);
                    alertDialog$Builder.a.X = rf6.M0(2131746386, null);
                    c50.v(null, 2131747363, alertDialog$Builder, null);
                }
                i15Var.h2.O(true);
                return;
            case 2:
                c cVar = (c) this.c;
                v75 v75Var = (v75) this.d;
                bf bfVar2 = (bf) this.e;
                f75 f75Var = (f75) this.f;
                String str3 = (String) this.b;
                try {
                    bfVar2.dismiss();
                    if (v75Var != null && !v75Var.e()) {
                        acd acdVar = cVar.e;
                        if ((acdVar instanceof bcd) && (l85Var = cVar.c) != null && !l85Var.f(((bcd) acdVar).public_key)) {
                            cVar.c.q(zhf.h(cVar.a).e(), ((bcd) cVar.e).public_key, v75Var, null);
                        }
                    }
                    f75Var.a(v75Var, str3);
                    if (v75Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (v75Var != null) {
                        v75Var.close();
                    }
                }
            case 3:
                aa5 aa5Var = (aa5) this.c;
                coe coeVar = (coe) this.d;
                x95 x95Var = (x95) this.e;
                yjf yjfVar = (yjf) this.f;
                v75 v75Var2 = (v75) this.b;
                try {
                    if (!gg7.w1(aa5Var.a).d4.edit().putString(aa5.k(x95Var.a.id, x95Var.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(coeVar.data_normal, 2)).put("randomId", coeVar.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e) {
                    str2 = aa5.h("save transfer", e);
                }
                pm.h3(new vb7((Object) aa5Var, str2, (Object) yjfVar, (Object) x95Var, (Object) v75Var2, (Object) coeVar, (byte) 14));
                return;
            case 4:
                aa5 aa5Var2 = (aa5) this.c;
                JSONObject jSONObject = (JSONObject) this.d;
                yjf yjfVar2 = (yjf) this.e;
                String str4 = (String) this.f;
                x95 x95Var2 = (x95) this.b;
                if (jSONObject == null) {
                    yjfVar2.a(str4);
                    return;
                } else {
                    aa5Var2.E(x95Var2.a.id, x95Var2.b, jSONObject, yjfVar2);
                    return;
                }
            case 5:
                v75 v75Var3 = (v75) this.c;
                x95 x95Var3 = (x95) this.d;
                evd evdVar = (evd) this.e;
                i75 i75Var = (i75) this.f;
                s95 s95Var = (s95) this.b;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(v75Var3, x95Var3.a, x95Var3.h, x95Var3.g, new JSONObject().put("challenge", Base64.encodeToString(evdVar.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e2) {
                    h = aa5.h("decrypt challenge", e2);
                    bArr = null;
                }
                pm.h3(new wo1(bArr, i75Var, h, s95Var, (byte) 24));
                return;
            case 6:
                rd5 rd5Var = (rd5) this.c;
                bf bfVar3 = (bf) this.e;
                TLObject tLObject2 = (TLObject) this.d;
                vje vjeVar = (vje) this.f;
                jxb jxbVar3 = (jxb) this.b;
                bfVar3.dismiss();
                if (!(tLObject2 instanceof bsd)) {
                    if (jxbVar3 != null) {
                        new j41(rd5Var.H, new i63()).f0(jxbVar3, false);
                        return;
                    }
                    return;
                }
                Context context = rd5Var.getContext();
                int i6 = rd5Var.a;
                c2c c2cVar = vjeVar.call;
                String str5 = ((bsd) tLObject2).link;
                wue wueVar = rd5Var.K0;
                ed2 ed2Var = rd5Var.S2;
                la1.t0(context, i6, c2cVar, str5, wueVar, false, (ed2Var == null || (tybVar = ed2Var.b) == null || !tybVar.creator) ? false : true);
                return;
            case 7:
                rd5 rd5Var2 = (rd5) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                String str6 = (String) this.b;
                rd5Var2.getClass();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    z76 z76Var = new z76(34, rd5Var2.a, new i63(), T2.getContext(), T2);
                    z76Var.p1(null, arrayList, arrayList2, arrayList3, str6);
                    z76Var.show();
                    return;
                }
                return;
            case 8:
                ue5 ue5Var = (ue5) this.c;
                ke keVar = (ke) this.d;
                WindowManager windowManager = (WindowManager) this.e;
                FrameLayout frameLayout = (FrameLayout) this.f;
                h91 h91Var = (h91) this.b;
                ue5Var.setVisibility(8);
                keVar.setVisibility(8);
                windowManager.removeView(ue5Var);
                windowManager.removeView(keVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(h91Var);
                return;
            case 9:
                gq5 gq5Var = (gq5) this.c;
                Drawable drawable = (Drawable) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = (ArrayList) this.f;
                String str7 = (String) this.b;
                if (drawable instanceof tn) {
                    tn tnVar2 = (tn) drawable;
                    if (!tnVar2.r0) {
                        int i7 = 0;
                        byte b8 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                tnVar = tnVar2;
                                b = b8;
                                b2 = b5;
                                b3 = b7;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = tnVar2.w0;
                                if (animatedFileDrawableStream != null) {
                                    File file = tnVar2.K;
                                    long j2 = tnVar2.L;
                                    boolean z = tnVar2.M;
                                    b3 = b7;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    tq5 tq5Var = animatedFileDrawableStream.d;
                                    b2 = b5;
                                    long j3 = tnVar2.Q;
                                    b = b8;
                                    int i8 = tnVar2.N;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = tnVar2.w0;
                                    tnVar = new tn(file, false, j2, z ? 1 : 0, document, tq5Var, document, j3, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b8;
                                    b2 = b5;
                                    b3 = b7;
                                    tnVar = new tn(tnVar2.K, false, tnVar2.L, tnVar2.M ? 1 : 0, tnVar2.s0, null, null, tnVar2.Q, tnVar2.N, false);
                                }
                                int[] iArr = tnVar.d;
                                int[] iArr2 = tnVar2.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                            }
                            if (imageReceiver.f0(tnVar, gq5Var.d, gq5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (tnVar == tnVar2) {
                                    b8 = b3;
                                    i7++;
                                    b7 = b3;
                                    b5 = b2;
                                }
                            } else if (tnVar != tnVar2) {
                                tnVar.u();
                            }
                            b8 = b;
                            i7++;
                            b7 = b3;
                            b5 = b2;
                        }
                        if (b8 == 0) {
                            tnVar2.u();
                        }
                        if (str7 == null) {
                            gq5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).f0(drawable, gq5Var.d, ((Integer) gq5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 10:
                rq5 rq5Var = (rq5) this.c;
                String str8 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.f;
                ArrayList arrayList7 = (ArrayList) this.b;
                rq5Var.a();
                qq5 qq5Var = rq5Var.c;
                if (qq5Var.b != null) {
                    StringBuilder l = c50.l(str8, "@");
                    l.append(qq5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).f0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                rq5Var.d.c.p(str9, bitmapDrawable);
                return;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                bf bfVar4 = (bf) this.e;
                b36 b36Var = (b36) this.f;
                jxb jxbVar4 = (jxb) this.b;
                String str10 = LaunchActivity.I1;
                if (tLObject3 instanceof c1d) {
                    c1d c1dVar = (c1d) tLObject3;
                    d1d d1dVar = c1dVar.settings.size() > 0 ? c1dVar.settings.get(0) : null;
                    if (d1dVar != null) {
                        zue Q0 = ave.Q0(ave.p0(d1dVar));
                        if (Q0 != null) {
                            ibd ibdVar = d1dVar.wallpaper;
                            if (ibdVar instanceof mbd) {
                                mbd mbdVar2 = (mbd) ibdVar;
                                le4.I(launchActivity.S);
                                if (!le4.M(mbdVar2.document, null, true, true).exists()) {
                                    launchActivity.Y0 = bfVar4;
                                    launchActivity.X0 = true;
                                    launchActivity.V0 = Q0;
                                    launchActivity.W0 = c1dVar;
                                    launchActivity.U0 = mbdVar2;
                                    launchActivity.T0 = le4.t(null, mbdVar2.document);
                                    le4.I(launchActivity.S).a0(mbdVar2.document, mbdVar2, 1, 1);
                                    return;
                                }
                                mbdVar = mbdVar2;
                            } else {
                                mbdVar = null;
                            }
                            try {
                                b36Var.run();
                            } catch (Exception e3) {
                                qe4.g(e3, true);
                            }
                            launchActivity.s0(c1dVar, mbdVar, Q0);
                        } else {
                            b6 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = c1dVar.document;
                        if (document2 != null) {
                            launchActivity.X0 = false;
                            launchActivity.W0 = c1dVar;
                            launchActivity.S0 = le4.t(null, document2);
                            launchActivity.Y0 = bfVar4;
                            le4.I(launchActivity.S).a0(launchActivity.W0.document, c1dVar, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b6;
                } else if (jxbVar4 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        b36Var.run();
                    } catch (Exception e4) {
                        qe4.g(e4, true);
                    }
                    if (b4 == 1) {
                        launchActivity.G0(sk.K(launchActivity, rf6.M0(2131743603, null), rf6.M0(2131743586, null)));
                        return;
                    } else {
                        launchActivity.G0(sk.K(launchActivity, rf6.M0(2131743603, null), rf6.M0(2131743587, null)));
                        return;
                    }
                }
                return;
            case 12:
                LaunchActivity launchActivity2 = (LaunchActivity) this.c;
                b36 b36Var2 = (b36) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                mbd mbdVar3 = (mbd) this.f;
                jxb jxbVar5 = (jxb) this.b;
                String str11 = LaunchActivity.I1;
                try {
                    b36Var2.run();
                } catch (Exception e5) {
                    qe4.g(e5, true);
                }
                if (!(tLObject4 instanceof mbd)) {
                    launchActivity2.G0(sk.K(launchActivity2, null, rf6.M0(2131751028, null) + "\n" + jxbVar5.text));
                    return;
                }
                mbd mbdVar4 = (mbd) tLObject4;
                if (mbdVar4.pattern) {
                    String str12 = mbdVar4.slug;
                    jbd jbdVar = mbdVar3.settings;
                    g5g g5gVar = new g5g(str12, jbdVar.background_color, jbdVar.second_background_color, jbdVar.third_background_color, jbdVar.fourth_background_color, pm.u1(jbdVar.rotation, false), r0.intensity / 100.0f, mbdVar3.settings.motion);
                    g5gVar.g = mbdVar4;
                    mbdVar4 = g5gVar;
                }
                kxe kxeVar = new kxe(mbdVar4, null, true);
                jbd jbdVar2 = mbdVar3.settings;
                kxeVar.q1(jbdVar2.blur, jbdVar2.motion, jbdVar2.intensity / 100.0f);
                launchActivity2.u0(kxeVar);
                return;
            case 13:
                LaunchActivity launchActivity3 = (LaunchActivity) this.c;
                jl3 jl3Var = (jl3) this.d;
                e eVar = (e) this.e;
                s8d s8dVar = (s8d) this.f;
                String str13 = (String) this.b;
                String str14 = LaunchActivity.I1;
                ArrayList arrayList8 = launchActivity3.G0;
                if (jl3Var == null) {
                    if (eVar instanceof wu1) {
                        ((wu1) eVar).wa(s8dVar.id, str13, true);
                        return;
                    }
                    return;
                }
                if (eVar != null) {
                    eVar.dismissCurrentDialog();
                }
                for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                    if (((Dialog) arrayList8.get(i11)).isShowing()) {
                        ((Dialog) arrayList8.get(i11)).dismiss();
                    }
                }
                arrayList8.clear();
                launchActivity3.u0(jl3Var);
                return;
            case 14:
                LaunchActivity launchActivity4 = (LaunchActivity) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                fee feeVar = (fee) this.e;
                String str15 = (String) this.f;
                jxb jxbVar6 = (jxb) this.b;
                e T3 = LaunchActivity.T();
                if (tLObject5 == null) {
                    if (jxbVar6 != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(jxbVar6.text)) {
                            gw7.a().I(R.raw.error, rf6.M0(2131753083, null), rf6.M0(2131753084, null)).j();
                            return;
                        } else {
                            gw7.a().f0(jxbVar6, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject5 instanceof r8d) {
                    gw7.b(false, launchActivity4.S, feeVar, (r8d) tLObject5, null, null, null, false, null);
                    return;
                } else if (tLObject5 instanceof p8d) {
                    gw7.b(false, launchActivity4.S, feeVar, (p8d) tLObject5, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject5 instanceof q8d) {
                        sk.n0(T3, str15, false, true);
                        return;
                    }
                    return;
                }
            case 15:
                p96 p96Var = (p96) this.c;
                jxb jxbVar7 = (jxb) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                m2c m2cVar = (m2c) this.e;
                String str16 = (String) this.f;
                int i12 = p96Var.b;
                LaunchActivity launchActivity5 = p96Var.a;
                if (jxbVar7 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(jxbVar7.text)) {
                        d = p96.d();
                        i = 2131746927;
                    } else {
                        d = p96.d();
                        i = 2131746928;
                    }
                    loa.v(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof kqd) {
                        m8a m8aVar = launchActivity5.b1;
                        launchActivity5.b1 = null;
                        l0b.v(i12, false).X(null, m2cVar, (kqd) tLObject6, new m96(p96Var, b4), new v36(m8aVar, b7));
                        return;
                    }
                    if (tLObject6 instanceof hqd) {
                        hqd hqdVar = (hqd) tLObject6;
                        gg7.w1(i12).o4(hqdVar.users, false);
                        mVar = new m(hqdVar, null, str16, LaunchActivity.T());
                    } else {
                        mVar = tLObject6 instanceof lqd ? new m((lqd) tLObject6) : null;
                    }
                    if (mVar != null) {
                        m8a m8aVar2 = launchActivity5.b1;
                        if (m8aVar2 != null) {
                            launchActivity5.b1 = null;
                            mVar.d1 = new w36(m8aVar2, b7);
                        }
                        p96Var.v(mVar, false);
                    }
                }
                p96Var.c();
                return;
            case 16:
                ((tl6) this.c).L1((jxb) this.b, (String) this.d, (String) this.e, (String) this.f);
                return;
            case 17:
                ej6 ej6Var = (ej6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.e;
                jxb jxbVar8 = (jxb) this.b;
                t0e t0eVar = (t0e) this.f;
                tl6 tl6Var = ej6Var.d0;
                if (tLObject7 instanceof ahd) {
                    tl6Var.F1(bundle, (ahd) tLObject7, true);
                    return;
                } else {
                    if (jxbVar8 == null || jxbVar8.text == null) {
                        return;
                    }
                    i2 = ((e) tl6Var).currentAccount;
                    sk.c0(i2, jxbVar8, tl6Var, t0eVar, new Object[0]);
                    return;
                }
            case 18:
                kk6 kk6Var = (kk6) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                Bundle bundle2 = (Bundle) this.e;
                jxb jxbVar9 = (jxb) this.b;
                fyd fydVar = (fyd) this.f;
                tl6 tl6Var2 = kk6Var.I;
                tl6Var2.O1(false, true);
                kk6Var.r = false;
                if (tLObject8 instanceof ffd) {
                    ffd ffdVar = (ffd) tLObject8;
                    bundle2.putString("emailPattern", ffdVar.email_pattern);
                    bundle2.putInt("length", ffdVar.length);
                    tl6Var2.a2(13, true, bundle2, false);
                    return;
                }
                String str17 = jxbVar9.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        kk6Var.n();
                        return;
                    }
                    if (jxbVar9.text.contains("EMAIL_NOT_ALLOWED")) {
                        tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131751123, null));
                        return;
                    }
                    if (jxbVar9.text.contains("PHONE_PASSWORD_FLOOD")) {
                        tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, "FloodWait"));
                        return;
                    }
                    if (jxbVar9.text.contains("PHONE_NUMBER_FLOOD")) {
                        tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131746818, "PhoneNumberFlood"));
                        return;
                    }
                    if (jxbVar9.text.contains("PHONE_CODE_EMPTY") || jxbVar9.text.contains("PHONE_CODE_INVALID")) {
                        tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131748825, "InvalidCode"));
                        return;
                    }
                    if (jxbVar9.text.contains("PHONE_CODE_EXPIRED")) {
                        tl6Var2.a2(0, true, null, true);
                        tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                        return;
                    } else if (jxbVar9.text.startsWith("FLOOD_WAIT")) {
                        tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, "FloodWait"));
                        return;
                    } else {
                        if (jxbVar9.code != -1000) {
                            i3 = ((e) tl6Var2).currentAccount;
                            sk.c0(i3, jxbVar9, tl6Var2, fydVar, kk6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 19:
                kk6 kk6Var2 = (kk6) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                Bundle bundle3 = (Bundle) this.e;
                jxb jxbVar10 = (jxb) this.b;
                pzd pzdVar = (pzd) this.f;
                tl6 tl6Var3 = kk6Var2.I;
                if ((tLObject9 instanceof ded) && tl6Var3.J == 3) {
                    tl6Var3.finishFragment();
                    tl6Var3.j0.run();
                    return;
                }
                if (tLObject9 instanceof eed) {
                    eed eedVar = (eed) tLObject9;
                    bundle3.putString("email", eedVar.email);
                    tl6Var3.F1(bundle3, eedVar.sent_code, true);
                    return;
                } else {
                    if (jxbVar10 != null) {
                        if (jxbVar10.text.contains("EMAIL_NOT_ALLOWED")) {
                            tl6Var3.P1(rf6.M0(2131745599, null), rf6.M0(2131751123, null));
                            return;
                        }
                        if (jxbVar10.text.contains("EMAIL_TOKEN_INVALID")) {
                            tl6Var3.P1(rf6.M0(2131745599, null), rf6.M0(2131751120, null));
                            return;
                        } else {
                            if (jxbVar10.code != -1000) {
                                i4 = ((e) tl6Var3).currentAccount;
                                sk.c0(i4, jxbVar10, tl6Var3, pzdVar, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 20:
                ((yk6) this.c).w((String) this.d, (j6c) this.e, (l6c) this.f, (String) this.b, false);
                return;
            case 21:
                final dl6 dl6Var = (dl6) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                j2c j2cVar = (j2c) this.e;
                final i7c i7cVar = (i7c) this.f;
                jxb jxbVar11 = (jxb) this.b;
                tl6 tl6Var4 = dl6Var.w;
                dl6Var.b.setLoading(false);
                if (tLObject10 instanceof hqd) {
                    final hqd hqdVar2 = (hqd) tLObject10;
                    tl6Var4.getMessagesController().o4(hqdVar2.users, false);
                    m mVar2 = new m(j2cVar, hqdVar2, null, null, 4, null, null, null, null, null, null, false, null, tl6Var4, true);
                    mVar2.Z0 = true;
                    mVar2.g1 = new yjf() { // from class: al6
                        @Override // yjf
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final hqd hqdVar3 = hqdVar2;
                            final i7c i7cVar2 = i7cVar;
                            final dl6 dl6Var2 = dl6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 1;
                                    pm.h3(new Runnable() { // from class: bl6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            hqd hqdVar4 = hqdVar3;
                                            i7c i7cVar3 = i7cVar2;
                                            dl6 dl6Var3 = dl6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = i7cVar3.phone_number;
                                                    String str19 = i7cVar3.phone_code_hash;
                                                    long j4 = hqdVar4.form_id;
                                                    if (!dl6Var3.f) {
                                                        dl6Var3.f = true;
                                                        dl6Var3.h = str18;
                                                        dl6Var3.n = str19;
                                                        dl6Var3.r = j4;
                                                        dl6Var3.b.setLoading(true);
                                                        dl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = i7cVar3.phone_number;
                                                    String str21 = i7cVar3.phone_code_hash;
                                                    long j5 = hqdVar4.form_id;
                                                    if (!dl6Var3.f) {
                                                        dl6Var3.f = true;
                                                        dl6Var3.h = str20;
                                                        dl6Var3.n = str21;
                                                        dl6Var3.r = j5;
                                                        dl6Var3.b.setLoading(true);
                                                        dl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 0;
                                    pm.h3(new Runnable() { // from class: bl6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            hqd hqdVar4 = hqdVar3;
                                            i7c i7cVar3 = i7cVar2;
                                            dl6 dl6Var3 = dl6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = i7cVar3.phone_number;
                                                    String str19 = i7cVar3.phone_code_hash;
                                                    long j4 = hqdVar4.form_id;
                                                    if (!dl6Var3.f) {
                                                        dl6Var3.f = true;
                                                        dl6Var3.h = str18;
                                                        dl6Var3.n = str19;
                                                        dl6Var3.r = j4;
                                                        dl6Var3.b.setLoading(true);
                                                        dl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = i7cVar3.phone_number;
                                                    String str21 = i7cVar3.phone_code_hash;
                                                    long j5 = hqdVar4.form_id;
                                                    if (!dl6Var3.f) {
                                                        dl6Var3.f = true;
                                                        dl6Var3.h = str20;
                                                        dl6Var3.n = str21;
                                                        dl6Var3.r = j5;
                                                        dl6Var3.b.setLoading(true);
                                                        dl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                            }
                        }
                    };
                    mVar2.h1 = new yjf() { // from class: al6
                        @Override // yjf
                        public final void a(Object obj) {
                            byte b9 = b7;
                            final hqd hqdVar3 = hqdVar2;
                            final i7c i7cVar2 = i7cVar;
                            final dl6 dl6Var2 = dl6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 1;
                                    pm.h3(new Runnable() { // from class: bl6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            hqd hqdVar4 = hqdVar3;
                                            i7c i7cVar3 = i7cVar2;
                                            dl6 dl6Var3 = dl6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = i7cVar3.phone_number;
                                                    String str19 = i7cVar3.phone_code_hash;
                                                    long j4 = hqdVar4.form_id;
                                                    if (!dl6Var3.f) {
                                                        dl6Var3.f = true;
                                                        dl6Var3.h = str18;
                                                        dl6Var3.n = str19;
                                                        dl6Var3.r = j4;
                                                        dl6Var3.b.setLoading(true);
                                                        dl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = i7cVar3.phone_number;
                                                    String str21 = i7cVar3.phone_code_hash;
                                                    long j5 = hqdVar4.form_id;
                                                    if (!dl6Var3.f) {
                                                        dl6Var3.f = true;
                                                        dl6Var3.h = str20;
                                                        dl6Var3.n = str21;
                                                        dl6Var3.r = j5;
                                                        dl6Var3.b.setLoading(true);
                                                        dl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 0;
                                    pm.h3(new Runnable() { // from class: bl6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            hqd hqdVar4 = hqdVar3;
                                            i7c i7cVar3 = i7cVar2;
                                            dl6 dl6Var3 = dl6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = i7cVar3.phone_number;
                                                    String str19 = i7cVar3.phone_code_hash;
                                                    long j4 = hqdVar4.form_id;
                                                    if (!dl6Var3.f) {
                                                        dl6Var3.f = true;
                                                        dl6Var3.h = str18;
                                                        dl6Var3.n = str19;
                                                        dl6Var3.r = j4;
                                                        dl6Var3.b.setLoading(true);
                                                        dl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = i7cVar3.phone_number;
                                                    String str21 = i7cVar3.phone_code_hash;
                                                    long j5 = hqdVar4.form_id;
                                                    if (!dl6Var3.f) {
                                                        dl6Var3.f = true;
                                                        dl6Var3.h = str20;
                                                        dl6Var3.n = str21;
                                                        dl6Var3.r = j5;
                                                        dl6Var3.b.setLoading(true);
                                                        dl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                            }
                        }
                    };
                    mVar2.i1 = new u12(dl6Var, (byte) 5);
                    tl6Var4.presentFragment(mVar2);
                    return;
                }
                if (jxbVar11 == null) {
                    new j41(tl6Var4.d0, null).H(R.raw.error, rf6.M0(2131743292, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(jxbVar11.text)) {
                        pm.h3(new zk6(dl6Var, b4));
                        return;
                    }
                    String str18 = jxbVar11.text;
                    dl6Var.e = str18;
                    new j41(tl6Var4.d0, null).H(R.raw.error, rf6.a0(null, null, 2131743291, str18));
                    return;
                }
            case 22:
                da7 da7Var = (da7) this.c;
                jxb jxbVar12 = (jxb) this.b;
                ll1 ll1Var = (ll1) this.d;
                String str19 = (String) this.e;
                nle nleVar = (nle) this.f;
                da7Var.H = true;
                if (jxbVar12 != null || ll1Var == null) {
                    da7Var.t0();
                    return;
                }
                da7Var.w.p(str19, ll1Var);
                g4b g4bVar = da7Var.r;
                g4bVar.e = ll1Var;
                g4bVar.c = nleVar.x;
                da7Var.t0();
                return;
            case 23:
                gg7 gg7Var = (gg7) this.c;
                utd utdVar = (utd) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                bm6 bm6Var = (bm6) this.f;
                bm6 bm6Var2 = (bm6) this.b;
                gg7Var.getMessagesStorage().s1(utdVar.users, utdVar.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        v4d v4dVar = (v4d) arrayList9.get(i13);
                        long[] h2 = gg7Var.getMessagesStorage().h2(v4dVar.random_id, 0L, null, v4dVar.id, 0, -1, 0);
                        if (h2 != null) {
                            sparseArray.put(v4dVar.id, h2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        pm.h3(new hc7(gg7Var, sparseArray, b5));
                    }
                }
                Utilities.d.b(new ic7(gg7Var, utdVar, bm6Var, bm6Var2, (byte) 0));
                return;
            case 24:
                gg7 gg7Var2 = (gg7) this.c;
                String str20 = (String) this.d;
                String str21 = (String) this.e;
                yue yueVar = (yue) this.f;
                zue zueVar = (zue) this.b;
                HashMap hashMap = gg7Var2.N2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, yueVar != null ? yueVar : zueVar);
                if (yueVar == null) {
                    zueVar.M = str21;
                    zueVar.L = str20;
                } else {
                    yueVar.v = str21;
                    yueVar.u = str20;
                }
                gg7Var2.getFileLoader().k0(false, 67108864, str21, true);
                gg7Var2.getFileLoader().k0(false, 16777216, str20, true);
                return;
            case 25:
                gg7 gg7Var3 = (gg7) this.c;
                jxb jxbVar13 = (jxb) this.b;
                Object obj = (TLObject) this.d;
                Long l2 = (Long) this.e;
                c14 c14Var = (c14) this.f;
                if (jxbVar13 == null) {
                    ihd ihdVar = (ihd) obj;
                    gg7Var3.o4(ihdVar.users, false);
                    gg7Var3.h4(ihdVar.chats, false);
                    gg7Var3.getMessagesStorage().s1(ihdVar.users, ihdVar.chats, true, true);
                    wi7 messagesStorage = gg7Var3.getMessagesStorage();
                    messagesStorage.a.b(new di7(messagesStorage, l2.longValue(), (ArrayList) ihdVar.participants, (byte) 6));
                    gg7Var3.t1.add(l2);
                }
                gg7Var3.s1.remove(l2);
                if (c14Var != null) {
                    c14Var.a(obj instanceof ihd ? (ihd) obj : null);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                wi7 wi7Var = (wi7) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.f;
                bm6 bm6Var3 = (bm6) this.b;
                wi7Var.getMessagesController().o4(arrayList10, true);
                wi7Var.getMessagesController().h4(arrayList11, true);
                wi7Var.getMessagesController().l4(arrayList12);
                for (int i14 = 0; i14 < bm6Var3.m(); i14++) {
                    long j4 = bm6Var3.j(i14);
                    si7 si7Var = (si7) bm6Var3.n(i14);
                    if (wi7Var.getMessagesController().z2(j4) || wi7Var.w0(8, j4) || wi7Var.getMessagesController().G2(j4)) {
                        gg7 messagesController = wi7Var.getMessagesController();
                        wi7 messagesStorage2 = messagesController.getMessagesStorage();
                        j = j4;
                        messagesStorage2.a.b(new bf2((Object) messagesStorage2, j, (Object) new id7(messagesController, j4), (byte) 5));
                    } else {
                        j = j4;
                    }
                    gg7 messagesController2 = wi7Var.getMessagesController();
                    int i15 = si7Var.a;
                    messagesController2.u3(j, i15, i15, si7Var.b, false, 0L, si7Var.c, true, 0);
                }
                return;
        }
    }

    public /* synthetic */ t05(iqa iqaVar, TLObject tLObject, Bundle bundle, jxb jxbVar, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = iqaVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = jxbVar;
        this.f = tLMethod;
    }

    public /* synthetic */ t05(Object obj, jxb jxbVar, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = jxbVar;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ t05(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }
}
