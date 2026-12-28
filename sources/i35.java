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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ i35(mg5 mg5Var, ze zeVar, TLObject tLObject, x7e x7eVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = mg5Var;
        this.e = zeVar;
        this.d = tLObject;
        this.f = x7eVar;
        this.b = tL_error;
    }

    private final void a() {
        gj7 gj7Var = (gj7) this.c;
        rcd rcdVar = (rcd) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ph7 ph7Var = (ph7) this.b;
        gj7Var.q4(rcdVar.users, true);
        gj7Var.j4(rcdVar.chats, true);
        int i = ((xa7) arrayList.get(arrayList.size() - 1)).k.date;
        int i2 = 0;
        int i3 = 0;
        while (i2 < arrayList2.size()) {
            xa7 xa7Var = (xa7) arrayList2.get(i2);
            if (xa7Var.k.date < i) {
                break;
            }
            while (i3 < arrayList.size() && ((xa7) arrayList.get(i3)).k.date > xa7Var.k.date) {
                i3++;
            }
            arrayList.add(i3, xa7Var);
            i2++;
            i3++;
        }
        ph7Var.run();
    }

    private final void b() {
        gj7 gj7Var = (gj7) this.c;
        ocd ocdVar = (ocd) this.d;
        xo6 xo6Var = (xo6) this.e;
        xo6 xo6Var2 = (xo6) this.f;
        xo6 xo6Var3 = (xo6) this.b;
        gj7Var.q4(ocdVar.users, false);
        gj7Var.j4(ocdVar.chats, false);
        gj7Var.getNotificationCenter().k(yv7.Q0, xo6Var, xo6Var2, xo6Var3, Boolean.FALSE);
    }

    private final void c() {
        ((a8f) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:241:0x05d3, code lost:
    
        if ("THEME_FORMAT_INVALID".equals(r0.text) != false) goto L194;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:350:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:352:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        db5 db5Var;
        String h;
        byte[] bArr;
        a1c a1cVar;
        byte b;
        byte b2;
        byte b3;
        rn rnVar;
        w1d w1dVar;
        m mVar;
        u41 d;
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
                n35 n35Var = (n35) this.c;
                d21 d21Var = (d21) this.d;
                ze zeVar = (ze) this.e;
                ezc ezcVar = (ezc) this.f;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                lza lzaVar = n35Var.C1;
                if (lzaVar != null) {
                    lzaVar.run();
                }
                d21Var.c(false);
                zeVar.dismiss();
                n35Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (ezcVar == null) {
                        u41.b0(T).g0(tL_error, false);
                        return;
                    }
                    n41 I = u41.b0(T).I(R.raw.forward, ki6.M0(2131749548, null), nm.X2(ki6.a0(null, null, 2131749549, n35Var.m1, fj3.s(n35Var.n1))));
                    I.u = true;
                    I.j();
                    return;
                }
                return;
            case 1:
                z35 z35Var = (z35) this.c;
                TLObject tLObject = (TLObject) this.d;
                rzc rzcVar = (rzc) this.e;
                gqb gqbVar = (gqb) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                uy0 uy0Var = z35Var.c;
                if (emb.d(hqb.b, tLObject)) {
                    n41 Q = new u41(uy0Var, z35Var.K0).Q(R.raw.contact_check, 36, ki6.M0(2131746422, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                }
                if (rzcVar != null) {
                    int i5 = rzcVar.flags2;
                    if (gqbVar == null) {
                        rzcVar.flags2 = i5 & (-33);
                    } else {
                        rzcVar.flags2 = i5 | 32;
                    }
                    rzcVar.birthday = gqbVar;
                    xl7.b0(z35Var.a).q2(rzcVar, false);
                }
                if (tL_error2 == null || (str = tL_error2.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    du2.v(null, 2131743328, new u41(uy0Var, z35Var.K0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z35Var.K0, z35Var.getContext());
                    alertDialog$Builder.a.V = ki6.M0(2131746418, null);
                    alertDialog$Builder.a.X = ki6.M0(2131746419, null);
                    h50.v(null, 2131747396, alertDialog$Builder, null);
                }
                z35Var.h2.O(true);
                return;
            case 2:
                c cVar = (c) this.c;
                oa5 oa5Var = (oa5) this.d;
                ze zeVar2 = (ze) this.e;
                x95 x95Var = (x95) this.f;
                String str3 = (String) this.b;
                try {
                    zeVar2.dismiss();
                    if (oa5Var != null && !oa5Var.e()) {
                        a2d a2dVar = cVar.e;
                        if ((a2dVar instanceof b2d) && (db5Var = cVar.c) != null && !db5Var.f(((b2d) a2dVar).public_key)) {
                            cVar.c.q(b6f.h(cVar.a).e(), ((b2d) cVar.e).public_key, oa5Var, null);
                        }
                    }
                    x95Var.a(oa5Var, str3);
                    if (oa5Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (oa5Var != null) {
                        oa5Var.close();
                    }
                }
            case 3:
                sc5 sc5Var = (sc5) this.c;
                fce fceVar = (fce) this.d;
                pc5 pc5Var = (pc5) this.e;
                d8f d8fVar = (d8f) this.f;
                oa5 oa5Var2 = (oa5) this.b;
                try {
                    if (!gj7.w1(sc5Var.a).d4.edit().putString(sc5.k(pc5Var.a.id, pc5Var.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(fceVar.data_normal, 2)).put("randomId", fceVar.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e) {
                    str2 = sc5.h("save transfer", e);
                }
                nm.h3(new jf7((Object) sc5Var, str2, (Object) d8fVar, (Object) pc5Var, (Object) oa5Var2, (Object) fceVar, (byte) 14));
                return;
            case 4:
                sc5 sc5Var2 = (sc5) this.c;
                JSONObject jSONObject = (JSONObject) this.d;
                d8f d8fVar2 = (d8f) this.e;
                String str4 = (String) this.f;
                pc5 pc5Var2 = (pc5) this.b;
                if (jSONObject == null) {
                    d8fVar2.a(str4);
                    return;
                } else {
                    sc5Var2.E(pc5Var2.a.id, pc5Var2.b, jSONObject, d8fVar2);
                    return;
                }
            case 5:
                oa5 oa5Var3 = (oa5) this.c;
                pc5 pc5Var3 = (pc5) this.d;
                ijd ijdVar = (ijd) this.e;
                aa5 aa5Var = (aa5) this.f;
                kc5 kc5Var = (kc5) this.b;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(oa5Var3, pc5Var3.a, pc5Var3.h, pc5Var3.g, new JSONObject().put("challenge", Base64.encodeToString(ijdVar.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e2) {
                    h = sc5.h("decrypt challenge", e2);
                    bArr = null;
                }
                nm.h3(new mp1(bArr, aa5Var, h, kc5Var, (byte) 24));
                return;
            case 6:
                mg5 mg5Var = (mg5) this.c;
                ze zeVar3 = (ze) this.e;
                TLObject tLObject2 = (TLObject) this.d;
                x7e x7eVar = (x7e) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                zeVar3.dismiss();
                if (!(tLObject2 instanceof ngd)) {
                    if (tL_error3 != null) {
                        new u41(mg5Var.H, new w73()).g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                Context context = mg5Var.getContext();
                int i6 = mg5Var.a;
                h4c h4cVar = x7eVar.call;
                String str5 = ((ngd) tLObject2).link;
                wie wieVar = mg5Var.K0;
                ne2 ne2Var = mg5Var.S2;
                za1.u0(context, i6, h4cVar, str5, wieVar, false, (ne2Var == null || (a1cVar = ne2Var.b) == null || !a1cVar.creator) ? false : true);
                return;
            case 7:
                mg5 mg5Var2 = (mg5) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                String str6 = (String) this.b;
                mg5Var2.getClass();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    gb6 gb6Var = new gb6(34, mg5Var2.a, new w73(), T2.getContext(), T2);
                    gb6Var.p1(null, arrayList, arrayList2, arrayList3, str6);
                    gb6Var.show();
                    return;
                }
                return;
            case 8:
                ph5 ph5Var = (ph5) this.c;
                ie ieVar = (ie) this.d;
                WindowManager windowManager = (WindowManager) this.e;
                FrameLayout frameLayout = (FrameLayout) this.f;
                s91 s91Var = (s91) this.b;
                ph5Var.setVisibility(8);
                ieVar.setVisibility(8);
                windowManager.removeView(ph5Var);
                windowManager.removeView(ieVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(s91Var);
                return;
            case 9:
                lt5 lt5Var = (lt5) this.c;
                Drawable drawable = (Drawable) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = (ArrayList) this.f;
                String str7 = (String) this.b;
                if (drawable instanceof rn) {
                    rn rnVar2 = (rn) drawable;
                    if (!rnVar2.r0) {
                        int i7 = 0;
                        byte b8 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                rnVar = rnVar2;
                                b = b8;
                                b2 = b5;
                                b3 = b7;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = rnVar2.w0;
                                if (animatedFileDrawableStream != null) {
                                    File file = rnVar2.K;
                                    long j2 = rnVar2.L;
                                    boolean z = rnVar2.M;
                                    b3 = b7;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    yt5 yt5Var = animatedFileDrawableStream.d;
                                    b2 = b5;
                                    long j3 = rnVar2.Q;
                                    b = b8;
                                    int i8 = rnVar2.N;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = rnVar2.w0;
                                    rnVar = new rn(file, false, j2, z ? 1 : 0, document, yt5Var, document, j3, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b8;
                                    b2 = b5;
                                    b3 = b7;
                                    rnVar = new rn(rnVar2.K, false, rnVar2.L, rnVar2.M ? 1 : 0, rnVar2.s0, null, null, rnVar2.Q, rnVar2.N, false);
                                }
                                int[] iArr = rnVar.d;
                                int[] iArr2 = rnVar2.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                            }
                            if (imageReceiver.f0(rnVar, lt5Var.d, lt5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (rnVar == rnVar2) {
                                    b8 = b3;
                                    i7++;
                                    b7 = b3;
                                    b5 = b2;
                                }
                            } else if (rnVar != rnVar2) {
                                rnVar.u();
                            }
                            b8 = b;
                            i7++;
                            b7 = b3;
                            b5 = b2;
                        }
                        if (b8 == 0) {
                            rnVar2.u();
                        }
                        if (str7 == null) {
                            lt5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).f0(drawable, lt5Var.d, ((Integer) lt5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 10:
                wt5 wt5Var = (wt5) this.c;
                String str8 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.f;
                ArrayList arrayList7 = (ArrayList) this.b;
                wt5Var.a();
                vt5 vt5Var = wt5Var.c;
                if (vt5Var.b != null) {
                    StringBuilder l = h50.l(str8, "@");
                    l.append(vt5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).f0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                wt5Var.d.c.p(str9, bitmapDrawable);
                return;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                j66 j66Var = (j66) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                w1d w1dVar2 = (w1d) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str10 = LaunchActivity.I1;
                try {
                    j66Var.run();
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                if (!(tLObject3 instanceof w1d)) {
                    launchActivity.G0(qk.K(launchActivity, null, ki6.M0(2131751028, null) + "\n" + tL_error4.text));
                    return;
                }
                w1d w1dVar3 = (w1d) tLObject3;
                if (w1dVar3.pattern) {
                    String str11 = w1dVar3.slug;
                    t1d t1dVar = w1dVar2.settings;
                    qtf qtfVar = new qtf(str11, t1dVar.background_color, t1dVar.second_background_color, t1dVar.third_background_color, t1dVar.fourth_background_color, nm.u1(t1dVar.rotation, false), r0.intensity / 100.0f, w1dVar2.settings.motion);
                    qtfVar.g = w1dVar3;
                    w1dVar3 = qtfVar;
                }
                ple pleVar = new ple(w1dVar3, null, true);
                t1d t1dVar2 = w1dVar2.settings;
                boolean z2 = t1dVar2.blur;
                boolean z3 = t1dVar2.motion;
                float f = t1dVar2.intensity;
                pleVar.K1 = z2;
                pleVar.J1 = z3;
                pleVar.s1 = f;
                launchActivity.u0(pleVar);
                return;
            case 12:
                LaunchActivity launchActivity2 = (LaunchActivity) this.c;
                zm3 zm3Var = (zm3) this.d;
                e eVar = (e) this.e;
                qzc qzcVar = (qzc) this.f;
                String str12 = (String) this.b;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList8 = launchActivity2.G0;
                if (zm3Var == null) {
                    if (eVar instanceof yv1) {
                        ((yv1) eVar).wa(qzcVar.id, str12, true);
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
                launchActivity2.u0(zm3Var);
                return;
            case 13:
                LaunchActivity launchActivity3 = (LaunchActivity) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                h2e h2eVar = (h2e) this.e;
                String str14 = (String) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                e T3 = LaunchActivity.T();
                if (tLObject4 == null) {
                    if (tL_error5 != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error5.text)) {
                            hz7.a().I(R.raw.error, ki6.M0(2131753083, null), ki6.M0(2131753084, null)).j();
                            return;
                        } else {
                            hz7.a().g0(tL_error5, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof pzc) {
                    hz7.b(false, launchActivity3.S, h2eVar, (pzc) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof nzc) {
                    hz7.b(false, launchActivity3.S, h2eVar, (nzc) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof ozc) {
                        qk.n0(T3, str14, false, true);
                        return;
                    }
                    return;
                }
            case 14:
                LaunchActivity launchActivity4 = (LaunchActivity) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                ze zeVar4 = (ze) this.e;
                j66 j66Var2 = (j66) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                String str15 = LaunchActivity.I1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    hsc hscVar = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (hscVar != null) {
                        zie Q0 = aje.Q0(aje.p0(hscVar));
                        if (Q0 != null) {
                            s1d s1dVar = hscVar.wallpaper;
                            if (s1dVar instanceof w1d) {
                                w1d w1dVar4 = (w1d) s1dVar;
                                og4.I(launchActivity4.S);
                                if (!og4.M(w1dVar4.document, null, true, true).exists()) {
                                    launchActivity4.Y0 = zeVar4;
                                    launchActivity4.X0 = true;
                                    launchActivity4.V0 = Q0;
                                    launchActivity4.W0 = tL_theme;
                                    launchActivity4.U0 = w1dVar4;
                                    launchActivity4.T0 = og4.t(null, w1dVar4.document);
                                    og4.I(launchActivity4.S).a0(w1dVar4.document, w1dVar4, 1, 1);
                                    return;
                                }
                                w1dVar = w1dVar4;
                            } else {
                                w1dVar = null;
                            }
                            try {
                                j66Var2.run();
                            } catch (Exception e4) {
                                tg4.g(e4, true);
                            }
                            launchActivity4.s0(tL_theme, w1dVar, Q0);
                        } else {
                            b6 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = tL_theme.document;
                        if (document2 != null) {
                            launchActivity4.X0 = false;
                            launchActivity4.W0 = tL_theme;
                            launchActivity4.S0 = og4.t(null, document2);
                            launchActivity4.Y0 = zeVar4;
                            og4.I(launchActivity4.S).a0(launchActivity4.W0.document, tL_theme, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b6;
                } else if (tL_error6 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        j66Var2.run();
                    } catch (Exception e5) {
                        tg4.g(e5, true);
                    }
                    if (b4 == 1) {
                        launchActivity4.G0(qk.K(launchActivity4, ki6.M0(2131743639, null), ki6.M0(2131743622, null)));
                        return;
                    } else {
                        launchActivity4.G0(qk.K(launchActivity4, ki6.M0(2131743639, null), ki6.M0(2131743623, null)));
                        return;
                    }
                }
                return;
            case 15:
                zc6 zc6Var = (zc6) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                r4c r4cVar = (r4c) this.e;
                String str16 = (String) this.f;
                int i12 = zc6Var.b;
                LaunchActivity launchActivity5 = zc6Var.a;
                if (tL_error7 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error7.text)) {
                        d = zc6.d();
                        i = 2131746960;
                    } else {
                        d = zc6.d();
                        i = 2131746961;
                    }
                    emb.w(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof bfd) {
                        uca ucaVar = launchActivity5.b1;
                        launchActivity5.b1 = null;
                        o5b.v(i12, false).X(null, r4cVar, (bfd) tLObject6, new wc6(zc6Var, b4), new b76(ucaVar, b7));
                        return;
                    }
                    if (tLObject6 instanceof yed) {
                        yed yedVar = (yed) tLObject6;
                        gj7.w1(i12).q4(yedVar.users, false);
                        mVar = new m(yedVar, null, str16, LaunchActivity.T());
                    } else {
                        mVar = tLObject6 instanceof cfd ? new m((cfd) tLObject6) : null;
                    }
                    if (mVar != null) {
                        uca ucaVar2 = launchActivity5.b1;
                        if (ucaVar2 != null) {
                            launchActivity5.b1 = null;
                            mVar.d1 = new c76(ucaVar2, b7);
                        }
                        zc6Var.v(mVar, false);
                    }
                }
                zc6Var.c();
                return;
            case 16:
                ((po6) this.c).L1((TLRPC.TL_error) this.b, (String) this.d, (String) this.e, (String) this.f);
                return;
            case 17:
                bm6 bm6Var = (bm6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                wod wodVar = (wod) this.f;
                po6 po6Var = bm6Var.d0;
                if (tLObject7 instanceof e6d) {
                    po6Var.F1(bundle, (e6d) tLObject7, true);
                    return;
                } else {
                    if (tL_error8 == null || tL_error8.text == null) {
                        return;
                    }
                    i2 = ((e) po6Var).currentAccount;
                    qk.c0(i2, tL_error8, po6Var, wodVar, new Object[0]);
                    return;
                }
            case 18:
                en6 en6Var = (en6) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                Bundle bundle2 = (Bundle) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.b;
                snd sndVar = (snd) this.f;
                po6 po6Var2 = en6Var.I;
                if ((tLObject8 instanceof h3d) && po6Var2.J == 3) {
                    po6Var2.finishFragment();
                    po6Var2.j0.run();
                    return;
                }
                if (tLObject8 instanceof i3d) {
                    i3d i3dVar = (i3d) tLObject8;
                    bundle2.putString("email", i3dVar.email);
                    po6Var2.F1(bundle2, i3dVar.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131751123, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131751120, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i3 = ((e) po6Var2).currentAccount;
                                qk.c0(i3, tL_error9, po6Var2, sndVar, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                en6 en6Var2 = (en6) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                Bundle bundle3 = (Bundle) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.b;
                imd imdVar = (imd) this.f;
                po6 po6Var3 = en6Var2.I;
                po6Var3.O1(false, true);
                en6Var2.r = false;
                if (tLObject9 instanceof j4d) {
                    j4d j4dVar = (j4d) tLObject9;
                    bundle3.putString("emailPattern", j4dVar.email_pattern);
                    bundle3.putInt("length", j4dVar.length);
                    po6Var3.a2(13, true, bundle3, false);
                    return;
                }
                String str17 = tL_error10.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        en6Var2.n();
                        return;
                    }
                    if (tL_error10.text.contains("EMAIL_NOT_ALLOWED")) {
                        po6Var3.P1(ki6.M0(2131745632, null), ki6.M0(2131751123, null));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_PASSWORD_FLOOD")) {
                        po6Var3.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, "FloodWait"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_NUMBER_FLOOD")) {
                        po6Var3.P1(ki6.M0(2131745632, null), ki6.M0(2131746851, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                        po6Var3.P1(ki6.M0(2131745632, null), ki6.M0(2131748825, "InvalidCode"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                        po6Var3.a2(0, true, null, true);
                        po6Var3.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                        return;
                    } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                        po6Var3.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, "FloodWait"));
                        return;
                    } else {
                        if (tL_error10.code != -1000) {
                            i4 = ((e) po6Var3).currentAccount;
                            qk.c0(i4, tL_error10, po6Var3, imdVar, en6Var2.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                ((un6) this.c).x((String) this.d, (q7c) this.e, (s7c) this.f, (String) this.b, false);
                return;
            case 21:
                final zn6 zn6Var = (zn6) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                o4c o4cVar = (o4c) this.e;
                final n8c n8cVar = (n8c) this.f;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.b;
                po6 po6Var4 = zn6Var.w;
                zn6Var.b.setLoading(false);
                if (tLObject10 instanceof yed) {
                    final yed yedVar2 = (yed) tLObject10;
                    po6Var4.getMessagesController().q4(yedVar2.users, false);
                    m mVar2 = new m(o4cVar, yedVar2, null, null, 4, null, null, null, null, null, null, false, null, po6Var4, true);
                    mVar2.Z0 = true;
                    mVar2.g1 = new d8f() { // from class: wn6
                        @Override // d8f
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final yed yedVar3 = yedVar2;
                            final n8c n8cVar2 = n8cVar;
                            final zn6 zn6Var2 = zn6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 1;
                                    nm.h3(new Runnable() { // from class: xn6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            yed yedVar4 = yedVar3;
                                            n8c n8cVar3 = n8cVar2;
                                            zn6 zn6Var3 = zn6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = n8cVar3.phone_number;
                                                    String str19 = n8cVar3.phone_code_hash;
                                                    long j4 = yedVar4.form_id;
                                                    if (!zn6Var3.f) {
                                                        zn6Var3.f = true;
                                                        zn6Var3.h = str18;
                                                        zn6Var3.n = str19;
                                                        zn6Var3.r = j4;
                                                        zn6Var3.b.setLoading(true);
                                                        zn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = n8cVar3.phone_number;
                                                    String str21 = n8cVar3.phone_code_hash;
                                                    long j5 = yedVar4.form_id;
                                                    if (!zn6Var3.f) {
                                                        zn6Var3.f = true;
                                                        zn6Var3.h = str20;
                                                        zn6Var3.n = str21;
                                                        zn6Var3.r = j5;
                                                        zn6Var3.b.setLoading(true);
                                                        zn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 0;
                                    nm.h3(new Runnable() { // from class: xn6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            yed yedVar4 = yedVar3;
                                            n8c n8cVar3 = n8cVar2;
                                            zn6 zn6Var3 = zn6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = n8cVar3.phone_number;
                                                    String str19 = n8cVar3.phone_code_hash;
                                                    long j4 = yedVar4.form_id;
                                                    if (!zn6Var3.f) {
                                                        zn6Var3.f = true;
                                                        zn6Var3.h = str18;
                                                        zn6Var3.n = str19;
                                                        zn6Var3.r = j4;
                                                        zn6Var3.b.setLoading(true);
                                                        zn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = n8cVar3.phone_number;
                                                    String str21 = n8cVar3.phone_code_hash;
                                                    long j5 = yedVar4.form_id;
                                                    if (!zn6Var3.f) {
                                                        zn6Var3.f = true;
                                                        zn6Var3.h = str20;
                                                        zn6Var3.n = str21;
                                                        zn6Var3.r = j5;
                                                        zn6Var3.b.setLoading(true);
                                                        zn6Var3.o();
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
                    mVar2.h1 = new d8f() { // from class: wn6
                        @Override // d8f
                        public final void a(Object obj) {
                            byte b9 = b7;
                            final yed yedVar3 = yedVar2;
                            final n8c n8cVar2 = n8cVar;
                            final zn6 zn6Var2 = zn6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 1;
                                    nm.h3(new Runnable() { // from class: xn6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            yed yedVar4 = yedVar3;
                                            n8c n8cVar3 = n8cVar2;
                                            zn6 zn6Var3 = zn6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = n8cVar3.phone_number;
                                                    String str19 = n8cVar3.phone_code_hash;
                                                    long j4 = yedVar4.form_id;
                                                    if (!zn6Var3.f) {
                                                        zn6Var3.f = true;
                                                        zn6Var3.h = str18;
                                                        zn6Var3.n = str19;
                                                        zn6Var3.r = j4;
                                                        zn6Var3.b.setLoading(true);
                                                        zn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = n8cVar3.phone_number;
                                                    String str21 = n8cVar3.phone_code_hash;
                                                    long j5 = yedVar4.form_id;
                                                    if (!zn6Var3.f) {
                                                        zn6Var3.f = true;
                                                        zn6Var3.h = str20;
                                                        zn6Var3.n = str21;
                                                        zn6Var3.r = j5;
                                                        zn6Var3.b.setLoading(true);
                                                        zn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 0;
                                    nm.h3(new Runnable() { // from class: xn6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            yed yedVar4 = yedVar3;
                                            n8c n8cVar3 = n8cVar2;
                                            zn6 zn6Var3 = zn6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = n8cVar3.phone_number;
                                                    String str19 = n8cVar3.phone_code_hash;
                                                    long j4 = yedVar4.form_id;
                                                    if (!zn6Var3.f) {
                                                        zn6Var3.f = true;
                                                        zn6Var3.h = str18;
                                                        zn6Var3.n = str19;
                                                        zn6Var3.r = j4;
                                                        zn6Var3.b.setLoading(true);
                                                        zn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = n8cVar3.phone_number;
                                                    String str21 = n8cVar3.phone_code_hash;
                                                    long j5 = yedVar4.form_id;
                                                    if (!zn6Var3.f) {
                                                        zn6Var3.f = true;
                                                        zn6Var3.h = str20;
                                                        zn6Var3.n = str21;
                                                        zn6Var3.r = j5;
                                                        zn6Var3.b.setLoading(true);
                                                        zn6Var3.o();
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
                    mVar2.i1 = new x22(zn6Var, (byte) 5);
                    po6Var4.presentFragment(mVar2);
                    return;
                }
                if (tL_error11 == null) {
                    new u41(po6Var4.d0, null).H(R.raw.error, ki6.M0(2131743328, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error11.text)) {
                        nm.h3(new vn6(zn6Var, b4));
                        return;
                    }
                    String str18 = tL_error11.text;
                    zn6Var.e = str18;
                    new u41(po6Var4.d0, null).H(R.raw.error, ki6.a0(null, null, 2131743327, str18));
                    return;
                }
            case 22:
                dd7 dd7Var = (dd7) this.c;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.b;
                dm1 dm1Var = (dm1) this.d;
                String str19 = (String) this.e;
                p9e p9eVar = (p9e) this.f;
                dd7Var.H = true;
                if (tL_error12 != null || dm1Var == null) {
                    dd7Var.u0();
                    return;
                }
                dd7Var.w.p(str19, dm1Var);
                m9b m9bVar = dd7Var.r;
                m9bVar.e = dm1Var;
                m9bVar.c = p9eVar.x;
                dd7Var.u0();
                return;
            case 23:
                gj7 gj7Var = (gj7) this.c;
                fid fidVar = (fid) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                xo6 xo6Var = (xo6) this.f;
                xo6 xo6Var2 = (xo6) this.b;
                gj7Var.getMessagesStorage().r1(fidVar.users, fidVar.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        uvc uvcVar = (uvc) arrayList9.get(i13);
                        long[] g2 = gj7Var.getMessagesStorage().g2(uvcVar.random_id, 0L, null, uvcVar.id, 0, -1, 0);
                        if (g2 != null) {
                            sparseArray.put(uvcVar.id, g2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        nm.h3(new bf7(gj7Var, sparseArray, b5));
                    }
                }
                Utilities.d.b(new cf7(gj7Var, fidVar, xo6Var, xo6Var2, (byte) 0));
                return;
            case 24:
                gj7 gj7Var2 = (gj7) this.c;
                String str20 = (String) this.d;
                String str21 = (String) this.e;
                yie yieVar = (yie) this.f;
                zie zieVar = (zie) this.b;
                HashMap hashMap = gj7Var2.N2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, yieVar != null ? yieVar : zieVar);
                if (yieVar == null) {
                    zieVar.M = str21;
                    zieVar.L = str20;
                } else {
                    yieVar.v = str21;
                    yieVar.u = str20;
                }
                gj7Var2.getFileLoader().k0(false, 67108864, str21, true);
                gj7Var2.getFileLoader().k0(false, 16777216, str20, true);
                return;
            case 25:
                gj7 gj7Var3 = (gj7) this.c;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.b;
                Object obj = (TLObject) this.d;
                Long l2 = (Long) this.e;
                v24 v24Var = (v24) this.f;
                if (tL_error13 == null) {
                    m6d m6dVar = (m6d) obj;
                    gj7Var3.q4(m6dVar.users, false);
                    gj7Var3.j4(m6dVar.chats, false);
                    gj7Var3.getMessagesStorage().r1(m6dVar.users, m6dVar.chats, true, true);
                    xl7 messagesStorage = gj7Var3.getMessagesStorage();
                    messagesStorage.a.b(new dl7(messagesStorage, l2.longValue(), (ArrayList) m6dVar.participants, (byte) 6));
                    gj7Var3.t1.add(l2);
                }
                gj7Var3.s1.remove(l2);
                if (v24Var != null) {
                    v24Var.a(obj instanceof m6d ? (m6d) obj : null);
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
                xl7 xl7Var = (xl7) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.f;
                xo6 xo6Var3 = (xo6) this.b;
                xl7Var.getMessagesController().q4(arrayList10, true);
                xl7Var.getMessagesController().j4(arrayList11, true);
                xl7Var.getMessagesController().n4(arrayList12);
                for (int i14 = 0; i14 < xo6Var3.m(); i14++) {
                    long j4 = xo6Var3.j(i14);
                    tl7 tl7Var = (tl7) xo6Var3.n(i14);
                    if (xl7Var.getMessagesController().z2(j4) || xl7Var.v0(8, j4) || xl7Var.getMessagesController().G2(j4)) {
                        gj7 messagesController = xl7Var.getMessagesController();
                        xl7 messagesStorage2 = messagesController.getMessagesStorage();
                        j = j4;
                        messagesStorage2.a.b(new ng2((Object) messagesStorage2, j, (Object) new cg7(messagesController, j4), (byte) 5));
                    } else {
                        j = j4;
                    }
                    gj7 messagesController2 = xl7Var.getMessagesController();
                    int i15 = tl7Var.a;
                    messagesController2.w3(j, i15, i15, tl7Var.b, false, 0L, tl7Var.c, true, 0);
                }
                return;
        }
    }

    public /* synthetic */ i35(fva fvaVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = fvaVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public /* synthetic */ i35(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }

    public /* synthetic */ i35(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
