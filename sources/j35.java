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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class j35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ j35(og5 og5Var, ze zeVar, TLObject tLObject, uae uaeVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = og5Var;
        this.e = zeVar;
        this.d = tLObject;
        this.f = uaeVar;
        this.b = tL_error;
    }

    private final void a() {
        mk7 mk7Var = (mk7) this.c;
        kfd kfdVar = (kfd) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ui7 ui7Var = (ui7) this.b;
        mk7Var.o4(kfdVar.users, true);
        mk7Var.h4(kfdVar.chats, true);
        int i = ((dc7) arrayList.get(arrayList.size() - 1)).k.date;
        int i2 = 0;
        int i3 = 0;
        while (i2 < arrayList2.size()) {
            dc7 dc7Var = (dc7) arrayList2.get(i2);
            if (dc7Var.k.date < i) {
                break;
            }
            while (i3 < arrayList.size() && ((dc7) arrayList.get(i3)).k.date > dc7Var.k.date) {
                i3++;
            }
            arrayList.add(i3, dc7Var);
            i2++;
            i3++;
        }
        ui7Var.run();
    }

    private final void b() {
        mk7 mk7Var = (mk7) this.c;
        hfd hfdVar = (hfd) this.d;
        sp6 sp6Var = (sp6) this.e;
        sp6 sp6Var2 = (sp6) this.f;
        sp6 sp6Var3 = (sp6) this.b;
        mk7Var.o4(hfdVar.users, false);
        mk7Var.h4(hfdVar.chats, false);
        mk7Var.getNotificationCenter().k(ex7.Q0, sp6Var, sp6Var2, sp6Var3, Boolean.FALSE);
    }

    private final void c() {
        ((rbf) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:241:0x05d3, code lost:
    
        if ("THEME_FORMAT_INVALID".equals(r0.text) != false) goto L194;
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
        fb5 fb5Var;
        String h;
        byte[] bArr;
        r3c r3cVar;
        byte b;
        byte b2;
        byte b3;
        rn rnVar;
        q4d q4dVar;
        m mVar;
        v41 d;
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
                o35 o35Var = (o35) this.c;
                e21 e21Var = (e21) this.d;
                ze zeVar = (ze) this.e;
                y1d y1dVar = (y1d) this.f;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                f1b f1bVar = o35Var.C1;
                if (f1bVar != null) {
                    f1bVar.run();
                }
                e21Var.c(false);
                zeVar.dismiss();
                o35Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (y1dVar == null) {
                        v41.b0(T).g0(tL_error, false);
                        return;
                    }
                    o41 I = v41.b0(T).I(R.raw.forward, fj6.M0(2131749548, null), nm.X2(fj6.a0(null, null, 2131749549, o35Var.m1, gj3.s(o35Var.n1))));
                    I.u = true;
                    I.j();
                    return;
                }
                return;
            case 1:
                a45 a45Var = (a45) this.c;
                TLObject tLObject = (TLObject) this.d;
                l2d l2dVar = (l2d) this.e;
                osb osbVar = (osb) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                uy0 uy0Var = a45Var.c;
                if (mob.d(psb.b, tLObject)) {
                    o41 Q = new v41(uy0Var, a45Var.K0).Q(R.raw.contact_check, 36, fj6.M0(2131746389, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                }
                if (l2dVar != null) {
                    int i5 = l2dVar.flags2;
                    if (osbVar == null) {
                        l2dVar.flags2 = i5 & (-33);
                    } else {
                        l2dVar.flags2 = i5 | 32;
                    }
                    l2dVar.birthday = osbVar;
                    cn7.c0(a45Var.a).r2(l2dVar, false);
                }
                if (tL_error2 == null || (str = tL_error2.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    eu2.v(null, 2131743294, new v41(uy0Var, a45Var.K0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a45Var.K0, a45Var.getContext());
                    alertDialog$Builder.a.V = fj6.M0(2131746385, null);
                    alertDialog$Builder.a.X = fj6.M0(2131746386, null);
                    h50.v(null, 2131747363, alertDialog$Builder, null);
                }
                a45Var.h2.O(true);
                return;
            case 2:
                c cVar = (c) this.c;
                pa5 pa5Var = (pa5) this.d;
                ze zeVar2 = (ze) this.e;
                y95 y95Var = (y95) this.f;
                String str3 = (String) this.b;
                try {
                    zeVar2.dismiss();
                    if (pa5Var != null && !pa5Var.e()) {
                        u4d u4dVar = cVar.e;
                        if ((u4dVar instanceof v4d) && (fb5Var = cVar.c) != null && !fb5Var.f(((v4d) u4dVar).public_key)) {
                            cVar.c.q(t9f.h(cVar.a).e(), ((v4d) cVar.e).public_key, pa5Var, null);
                        }
                    }
                    y95Var.a(pa5Var, str3);
                    if (pa5Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (pa5Var != null) {
                        pa5Var.close();
                    }
                }
            case 3:
                uc5 uc5Var = (uc5) this.c;
                bfe bfeVar = (bfe) this.d;
                rc5 rc5Var = (rc5) this.e;
                ubf ubfVar = (ubf) this.f;
                pa5 pa5Var2 = (pa5) this.b;
                try {
                    if (!mk7.w1(uc5Var.a).d4.edit().putString(uc5.k(rc5Var.a.id, rc5Var.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(bfeVar.data_normal, 2)).put("randomId", bfeVar.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e) {
                    str2 = uc5.h("save transfer", e);
                }
                nm.h3(new qg7((Object) uc5Var, str2, (Object) ubfVar, (Object) rc5Var, (Object) pa5Var2, (Object) bfeVar, (byte) 14));
                return;
            case 4:
                uc5 uc5Var2 = (uc5) this.c;
                JSONObject jSONObject = (JSONObject) this.d;
                ubf ubfVar2 = (ubf) this.e;
                String str4 = (String) this.f;
                rc5 rc5Var2 = (rc5) this.b;
                if (jSONObject == null) {
                    ubfVar2.a(str4);
                    return;
                } else {
                    uc5Var2.E(rc5Var2.a.id, rc5Var2.b, jSONObject, ubfVar2);
                    return;
                }
            case 5:
                pa5 pa5Var3 = (pa5) this.c;
                rc5 rc5Var3 = (rc5) this.d;
                cmd cmdVar = (cmd) this.e;
                ca5 ca5Var = (ca5) this.f;
                mc5 mc5Var = (mc5) this.b;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(pa5Var3, rc5Var3.a, rc5Var3.h, rc5Var3.g, new JSONObject().put("challenge", Base64.encodeToString(cmdVar.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e2) {
                    h = uc5.h("decrypt challenge", e2);
                    bArr = null;
                }
                nm.h3(new qp1(bArr, ca5Var, h, mc5Var, (byte) 24));
                return;
            case 6:
                og5 og5Var = (og5) this.c;
                ze zeVar3 = (ze) this.e;
                TLObject tLObject2 = (TLObject) this.d;
                uae uaeVar = (uae) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                zeVar3.dismiss();
                if (!(tLObject2 instanceof hjd)) {
                    if (tL_error3 != null) {
                        new v41(og5Var.H, new x73()).g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                Context context = og5Var.getContext();
                int i6 = og5Var.a;
                y6c y6cVar = uaeVar.call;
                String str5 = ((hjd) tLObject2).link;
                ule uleVar = og5Var.K0;
                oe2 oe2Var = og5Var.S2;
                ab1.u0(context, i6, y6cVar, str5, uleVar, false, (oe2Var == null || (r3cVar = oe2Var.b) == null || !r3cVar.creator) ? false : true);
                return;
            case 7:
                og5 og5Var2 = (og5) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                String str6 = (String) this.b;
                og5Var2.getClass();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    kb6 kb6Var = new kb6(34, og5Var2.a, new x73(), T2.getContext(), T2);
                    kb6Var.p1(null, arrayList, arrayList2, arrayList3, str6);
                    kb6Var.show();
                    return;
                }
                return;
            case 8:
                rh5 rh5Var = (rh5) this.c;
                ie ieVar = (ie) this.d;
                WindowManager windowManager = (WindowManager) this.e;
                FrameLayout frameLayout = (FrameLayout) this.f;
                t91 t91Var = (t91) this.b;
                rh5Var.setVisibility(8);
                ieVar.setVisibility(8);
                windowManager.removeView(rh5Var);
                windowManager.removeView(ieVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(t91Var);
                return;
            case 9:
                nt5 nt5Var = (nt5) this.c;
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
                                    au5 au5Var = animatedFileDrawableStream.d;
                                    b2 = b5;
                                    long j3 = rnVar2.Q;
                                    b = b8;
                                    int i8 = rnVar2.N;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = rnVar2.w0;
                                    rnVar = new rn(file, false, j2, z ? 1 : 0, document, au5Var, document, j3, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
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
                            if (imageReceiver.f0(rnVar, nt5Var.d, nt5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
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
                            nt5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).f0(drawable, nt5Var.d, ((Integer) nt5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 10:
                yt5 yt5Var = (yt5) this.c;
                String str8 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.f;
                ArrayList arrayList7 = (ArrayList) this.b;
                yt5Var.a();
                xt5 xt5Var = yt5Var.c;
                if (xt5Var.b != null) {
                    StringBuilder l = h50.l(str8, "@");
                    l.append(xt5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).f0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                yt5Var.d.c.p(str9, bitmapDrawable);
                return;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                m66 m66Var = (m66) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                q4d q4dVar2 = (q4d) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str10 = LaunchActivity.I1;
                try {
                    m66Var.run();
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                if (!(tLObject3 instanceof q4d)) {
                    launchActivity.G0(qk.K(launchActivity, null, fj6.M0(2131751028, null) + "\n" + tL_error4.text));
                    return;
                }
                q4d q4dVar3 = (q4d) tLObject3;
                if (q4dVar3.pattern) {
                    String str11 = q4dVar3.slug;
                    n4d n4dVar = q4dVar2.settings;
                    mxf mxfVar = new mxf(str11, n4dVar.background_color, n4dVar.second_background_color, n4dVar.third_background_color, n4dVar.fourth_background_color, nm.u1(n4dVar.rotation, false), r0.intensity / 100.0f, q4dVar2.settings.motion);
                    mxfVar.g = q4dVar3;
                    q4dVar3 = mxfVar;
                }
                ooe ooeVar = new ooe(q4dVar3, null, true);
                n4d n4dVar2 = q4dVar2.settings;
                ooeVar.q1(n4dVar2.blur, n4dVar2.motion, n4dVar2.intensity / 100.0f);
                launchActivity.u0(ooeVar);
                return;
            case 12:
                LaunchActivity launchActivity2 = (LaunchActivity) this.c;
                an3 an3Var = (an3) this.d;
                e eVar = (e) this.e;
                k2d k2dVar = (k2d) this.f;
                String str12 = (String) this.b;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList8 = launchActivity2.G0;
                if (an3Var == null) {
                    if (eVar instanceof yv1) {
                        ((yv1) eVar).wa(k2dVar.id, str12, true);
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
                launchActivity2.u0(an3Var);
                return;
            case 13:
                LaunchActivity launchActivity3 = (LaunchActivity) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                e5e e5eVar = (e5e) this.e;
                String str14 = (String) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                e T3 = LaunchActivity.T();
                if (tLObject4 == null) {
                    if (tL_error5 != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error5.text)) {
                            n08.a().I(R.raw.error, fj6.M0(2131753083, null), fj6.M0(2131753084, null)).j();
                            return;
                        } else {
                            n08.a().g0(tL_error5, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof j2d) {
                    n08.b(false, launchActivity3.S, e5eVar, (j2d) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof h2d) {
                    n08.b(false, launchActivity3.S, e5eVar, (h2d) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof i2d) {
                        qk.n0(T3, str14, false, true);
                        return;
                    }
                    return;
                }
            case 14:
                LaunchActivity launchActivity4 = (LaunchActivity) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                ze zeVar4 = (ze) this.e;
                m66 m66Var2 = (m66) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                String str15 = LaunchActivity.I1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    avc avcVar = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (avcVar != null) {
                        xle Q0 = yle.Q0(yle.p0(avcVar));
                        if (Q0 != null) {
                            m4d m4dVar = avcVar.wallpaper;
                            if (m4dVar instanceof q4d) {
                                q4d q4dVar4 = (q4d) m4dVar;
                                pg4.I(launchActivity4.S);
                                if (!pg4.M(q4dVar4.document, null, true, true).exists()) {
                                    launchActivity4.Y0 = zeVar4;
                                    launchActivity4.X0 = true;
                                    launchActivity4.V0 = Q0;
                                    launchActivity4.W0 = tL_theme;
                                    launchActivity4.U0 = q4dVar4;
                                    launchActivity4.T0 = pg4.t(null, q4dVar4.document);
                                    pg4.I(launchActivity4.S).a0(q4dVar4.document, q4dVar4, 1, 1);
                                    return;
                                }
                                q4dVar = q4dVar4;
                            } else {
                                q4dVar = null;
                            }
                            try {
                                m66Var2.run();
                            } catch (Exception e4) {
                                ug4.g(e4, true);
                            }
                            launchActivity4.s0(tL_theme, q4dVar, Q0);
                        } else {
                            b6 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = tL_theme.document;
                        if (document2 != null) {
                            launchActivity4.X0 = false;
                            launchActivity4.W0 = tL_theme;
                            launchActivity4.S0 = pg4.t(null, document2);
                            launchActivity4.Y0 = zeVar4;
                            pg4.I(launchActivity4.S).a0(launchActivity4.W0.document, tL_theme, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b6;
                } else if (tL_error6 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        m66Var2.run();
                    } catch (Exception e5) {
                        ug4.g(e5, true);
                    }
                    if (b4 == 1) {
                        launchActivity4.G0(qk.K(launchActivity4, fj6.M0(2131743605, null), fj6.M0(2131743588, null)));
                        return;
                    } else {
                        launchActivity4.G0(qk.K(launchActivity4, fj6.M0(2131743605, null), fj6.M0(2131743589, null)));
                        return;
                    }
                }
                return;
            case 15:
                dd6 dd6Var = (dd6) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                i7c i7cVar = (i7c) this.e;
                String str16 = (String) this.f;
                int i12 = dd6Var.b;
                LaunchActivity launchActivity5 = dd6Var.a;
                if (tL_error7 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error7.text)) {
                        d = dd6.d();
                        i = 2131746927;
                    } else {
                        d = dd6.d();
                        i = 2131746928;
                    }
                    mob.w(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof vhd) {
                        oea oeaVar = launchActivity5.b1;
                        launchActivity5.b1 = null;
                        h7b.v(i12, false).X(null, i7cVar, (vhd) tLObject6, new ad6(dd6Var, b4), new e76(oeaVar, b7));
                        return;
                    }
                    if (tLObject6 instanceof shd) {
                        shd shdVar = (shd) tLObject6;
                        mk7.w1(i12).o4(shdVar.users, false);
                        mVar = new m(shdVar, null, str16, LaunchActivity.T());
                    } else {
                        mVar = tLObject6 instanceof whd ? new m((whd) tLObject6) : null;
                    }
                    if (mVar != null) {
                        oea oeaVar2 = launchActivity5.b1;
                        if (oeaVar2 != null) {
                            launchActivity5.b1 = null;
                            mVar.d1 = new f76(oeaVar2, b7);
                        }
                        dd6Var.v(mVar, false);
                    }
                }
                dd6Var.c();
                return;
            case 16:
                ((kp6) this.c).L1((TLRPC.TL_error) this.b, (String) this.d, (String) this.e, (String) this.f);
                return;
            case 17:
                vm6 vm6Var = (vm6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                rrd rrdVar = (rrd) this.f;
                kp6 kp6Var = vm6Var.d0;
                if (tLObject7 instanceof y8d) {
                    kp6Var.F1(bundle, (y8d) tLObject7, true);
                    return;
                } else {
                    if (tL_error8 == null || tL_error8.text == null) {
                        return;
                    }
                    i2 = ((e) kp6Var).currentAccount;
                    qk.c0(i2, tL_error8, kp6Var, rrdVar, new Object[0]);
                    return;
                }
            case 18:
                bo6 bo6Var = (bo6) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                Bundle bundle2 = (Bundle) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.b;
                nqd nqdVar = (nqd) this.f;
                kp6 kp6Var2 = bo6Var.I;
                if ((tLObject8 instanceof b6d) && kp6Var2.J == 3) {
                    kp6Var2.finishFragment();
                    kp6Var2.j0.run();
                    return;
                }
                if (tLObject8 instanceof c6d) {
                    c6d c6dVar = (c6d) tLObject8;
                    bundle2.putString("email", c6dVar.email);
                    kp6Var2.F1(bundle2, c6dVar.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131751123, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131751120, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i3 = ((e) kp6Var2).currentAccount;
                                qk.c0(i3, tL_error9, kp6Var2, nqdVar, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                bo6 bo6Var2 = (bo6) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                Bundle bundle3 = (Bundle) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.b;
                dpd dpdVar = (dpd) this.f;
                kp6 kp6Var3 = bo6Var2.I;
                kp6Var3.O1(false, true);
                bo6Var2.r = false;
                if (tLObject9 instanceof d7d) {
                    d7d d7dVar = (d7d) tLObject9;
                    bundle3.putString("emailPattern", d7dVar.email_pattern);
                    bundle3.putInt("length", d7dVar.length);
                    kp6Var3.a2(13, true, bundle3, false);
                    return;
                }
                String str17 = tL_error10.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        bo6Var2.n();
                        return;
                    }
                    if (tL_error10.text.contains("EMAIL_NOT_ALLOWED")) {
                        kp6Var3.P1(fj6.M0(2131745599, null), fj6.M0(2131751123, null));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_PASSWORD_FLOOD")) {
                        kp6Var3.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, "FloodWait"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_NUMBER_FLOOD")) {
                        kp6Var3.P1(fj6.M0(2131745599, null), fj6.M0(2131746818, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                        kp6Var3.P1(fj6.M0(2131745599, null), fj6.M0(2131748825, "InvalidCode"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                        kp6Var3.a2(0, true, null, true);
                        kp6Var3.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                        return;
                    } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                        kp6Var3.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, "FloodWait"));
                        return;
                    } else {
                        if (tL_error10.code != -1000) {
                            i4 = ((e) kp6Var3).currentAccount;
                            qk.c0(i4, tL_error10, kp6Var3, dpdVar, bo6Var2.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                ((po6) this.c).x((String) this.d, (hac) this.e, (jac) this.f, (String) this.b, false);
                return;
            case 21:
                final uo6 uo6Var = (uo6) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                f7c f7cVar = (f7c) this.e;
                final ebc ebcVar = (ebc) this.f;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.b;
                kp6 kp6Var4 = uo6Var.w;
                uo6Var.b.setLoading(false);
                if (tLObject10 instanceof shd) {
                    final shd shdVar2 = (shd) tLObject10;
                    kp6Var4.getMessagesController().o4(shdVar2.users, false);
                    m mVar2 = new m(f7cVar, shdVar2, null, null, 4, null, null, null, null, null, null, false, null, kp6Var4, true);
                    mVar2.Z0 = true;
                    mVar2.g1 = new ubf() { // from class: ro6
                        @Override // ubf
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final shd shdVar3 = shdVar2;
                            final ebc ebcVar2 = ebcVar;
                            final uo6 uo6Var2 = uo6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 1;
                                    nm.h3(new Runnable() { // from class: so6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            shd shdVar4 = shdVar3;
                                            ebc ebcVar3 = ebcVar2;
                                            uo6 uo6Var3 = uo6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = ebcVar3.phone_number;
                                                    String str19 = ebcVar3.phone_code_hash;
                                                    long j4 = shdVar4.form_id;
                                                    if (!uo6Var3.f) {
                                                        uo6Var3.f = true;
                                                        uo6Var3.h = str18;
                                                        uo6Var3.n = str19;
                                                        uo6Var3.r = j4;
                                                        uo6Var3.b.setLoading(true);
                                                        uo6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = ebcVar3.phone_number;
                                                    String str21 = ebcVar3.phone_code_hash;
                                                    long j5 = shdVar4.form_id;
                                                    if (!uo6Var3.f) {
                                                        uo6Var3.f = true;
                                                        uo6Var3.h = str20;
                                                        uo6Var3.n = str21;
                                                        uo6Var3.r = j5;
                                                        uo6Var3.b.setLoading(true);
                                                        uo6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 0;
                                    nm.h3(new Runnable() { // from class: so6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            shd shdVar4 = shdVar3;
                                            ebc ebcVar3 = ebcVar2;
                                            uo6 uo6Var3 = uo6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = ebcVar3.phone_number;
                                                    String str19 = ebcVar3.phone_code_hash;
                                                    long j4 = shdVar4.form_id;
                                                    if (!uo6Var3.f) {
                                                        uo6Var3.f = true;
                                                        uo6Var3.h = str18;
                                                        uo6Var3.n = str19;
                                                        uo6Var3.r = j4;
                                                        uo6Var3.b.setLoading(true);
                                                        uo6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = ebcVar3.phone_number;
                                                    String str21 = ebcVar3.phone_code_hash;
                                                    long j5 = shdVar4.form_id;
                                                    if (!uo6Var3.f) {
                                                        uo6Var3.f = true;
                                                        uo6Var3.h = str20;
                                                        uo6Var3.n = str21;
                                                        uo6Var3.r = j5;
                                                        uo6Var3.b.setLoading(true);
                                                        uo6Var3.o();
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
                    mVar2.h1 = new ubf() { // from class: ro6
                        @Override // ubf
                        public final void a(Object obj) {
                            byte b9 = b7;
                            final shd shdVar3 = shdVar2;
                            final ebc ebcVar2 = ebcVar;
                            final uo6 uo6Var2 = uo6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 1;
                                    nm.h3(new Runnable() { // from class: so6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            shd shdVar4 = shdVar3;
                                            ebc ebcVar3 = ebcVar2;
                                            uo6 uo6Var3 = uo6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = ebcVar3.phone_number;
                                                    String str19 = ebcVar3.phone_code_hash;
                                                    long j4 = shdVar4.form_id;
                                                    if (!uo6Var3.f) {
                                                        uo6Var3.f = true;
                                                        uo6Var3.h = str18;
                                                        uo6Var3.n = str19;
                                                        uo6Var3.r = j4;
                                                        uo6Var3.b.setLoading(true);
                                                        uo6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = ebcVar3.phone_number;
                                                    String str21 = ebcVar3.phone_code_hash;
                                                    long j5 = shdVar4.form_id;
                                                    if (!uo6Var3.f) {
                                                        uo6Var3.f = true;
                                                        uo6Var3.h = str20;
                                                        uo6Var3.n = str21;
                                                        uo6Var3.r = j5;
                                                        uo6Var3.b.setLoading(true);
                                                        uo6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 0;
                                    nm.h3(new Runnable() { // from class: so6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            shd shdVar4 = shdVar3;
                                            ebc ebcVar3 = ebcVar2;
                                            uo6 uo6Var3 = uo6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = ebcVar3.phone_number;
                                                    String str19 = ebcVar3.phone_code_hash;
                                                    long j4 = shdVar4.form_id;
                                                    if (!uo6Var3.f) {
                                                        uo6Var3.f = true;
                                                        uo6Var3.h = str18;
                                                        uo6Var3.n = str19;
                                                        uo6Var3.r = j4;
                                                        uo6Var3.b.setLoading(true);
                                                        uo6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = ebcVar3.phone_number;
                                                    String str21 = ebcVar3.phone_code_hash;
                                                    long j5 = shdVar4.form_id;
                                                    if (!uo6Var3.f) {
                                                        uo6Var3.f = true;
                                                        uo6Var3.h = str20;
                                                        uo6Var3.n = str21;
                                                        uo6Var3.r = j5;
                                                        uo6Var3.b.setLoading(true);
                                                        uo6Var3.o();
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
                    mVar2.i1 = new y22(uo6Var, (byte) 5);
                    kp6Var4.presentFragment(mVar2);
                    return;
                }
                if (tL_error11 == null) {
                    new v41(kp6Var4.d0, null).H(R.raw.error, fj6.M0(2131743294, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error11.text)) {
                        nm.h3(new qo6(uo6Var, b4));
                        return;
                    }
                    String str18 = tL_error11.text;
                    uo6Var.e = str18;
                    new v41(kp6Var4.d0, null).H(R.raw.error, fj6.a0(null, null, 2131743293, str18));
                    return;
                }
            case 22:
                je7 je7Var = (je7) this.c;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.b;
                em1 em1Var = (em1) this.d;
                String str19 = (String) this.e;
                mce mceVar = (mce) this.f;
                je7Var.H = true;
                if (tL_error12 != null || em1Var == null) {
                    je7Var.u0();
                    return;
                }
                je7Var.w.p(str19, em1Var);
                fbb fbbVar = je7Var.r;
                fbbVar.e = em1Var;
                fbbVar.c = mceVar.x;
                je7Var.u0();
                return;
            case 23:
                mk7 mk7Var = (mk7) this.c;
                zkd zkdVar = (zkd) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                sp6 sp6Var = (sp6) this.f;
                sp6 sp6Var2 = (sp6) this.b;
                mk7Var.getMessagesStorage().s1(zkdVar.users, zkdVar.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        nyc nycVar = (nyc) arrayList9.get(i13);
                        long[] h2 = mk7Var.getMessagesStorage().h2(nycVar.random_id, 0L, null, nycVar.id, 0, -1, 0);
                        if (h2 != null) {
                            sparseArray.put(nycVar.id, h2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        nm.h3(new ig7(mk7Var, sparseArray, b5));
                    }
                }
                Utilities.d.b(new jg7(mk7Var, zkdVar, sp6Var, sp6Var2, (byte) 0));
                return;
            case 24:
                mk7 mk7Var2 = (mk7) this.c;
                String str20 = (String) this.d;
                String str21 = (String) this.e;
                wle wleVar = (wle) this.f;
                xle xleVar = (xle) this.b;
                HashMap hashMap = mk7Var2.N2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, wleVar != null ? wleVar : xleVar);
                if (wleVar == null) {
                    xleVar.M = str21;
                    xleVar.L = str20;
                } else {
                    wleVar.v = str21;
                    wleVar.u = str20;
                }
                mk7Var2.getFileLoader().k0(false, 67108864, str21, true);
                mk7Var2.getFileLoader().k0(false, 16777216, str20, true);
                return;
            case 25:
                mk7 mk7Var3 = (mk7) this.c;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.b;
                Object obj = (TLObject) this.d;
                Long l2 = (Long) this.e;
                w24 w24Var = (w24) this.f;
                if (tL_error13 == null) {
                    g9d g9dVar = (g9d) obj;
                    mk7Var3.o4(g9dVar.users, false);
                    mk7Var3.h4(g9dVar.chats, false);
                    mk7Var3.getMessagesStorage().s1(g9dVar.users, g9dVar.chats, true, true);
                    cn7 messagesStorage = mk7Var3.getMessagesStorage();
                    messagesStorage.a.b(new im7(messagesStorage, l2.longValue(), (ArrayList) g9dVar.participants, (byte) 6));
                    mk7Var3.t1.add(l2);
                }
                mk7Var3.s1.remove(l2);
                if (w24Var != null) {
                    w24Var.a(obj instanceof g9d ? (g9d) obj : null);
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
                cn7 cn7Var = (cn7) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.f;
                sp6 sp6Var3 = (sp6) this.b;
                cn7Var.getMessagesController().o4(arrayList10, true);
                cn7Var.getMessagesController().h4(arrayList11, true);
                cn7Var.getMessagesController().l4(arrayList12);
                for (int i14 = 0; i14 < sp6Var3.m(); i14++) {
                    long j4 = sp6Var3.j(i14);
                    ym7 ym7Var = (ym7) sp6Var3.n(i14);
                    if (cn7Var.getMessagesController().z2(j4) || cn7Var.w0(8, j4) || cn7Var.getMessagesController().G2(j4)) {
                        mk7 messagesController = cn7Var.getMessagesController();
                        cn7 messagesStorage2 = messagesController.getMessagesStorage();
                        j = j4;
                        messagesStorage2.a.b(new og2((Object) messagesStorage2, j, (Object) new ih7(messagesController, j4), (byte) 5));
                    } else {
                        j = j4;
                    }
                    mk7 messagesController2 = cn7Var.getMessagesController();
                    int i15 = ym7Var.a;
                    messagesController2.u3(j, i15, i15, ym7Var.b, false, 0L, ym7Var.c, true, 0);
                }
                return;
        }
    }

    public /* synthetic */ j35(axa axaVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = axaVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public /* synthetic */ j35(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }

    public /* synthetic */ j35(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
