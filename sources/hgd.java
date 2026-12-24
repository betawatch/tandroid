// default package

import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class hgd implements Runnable {
    public final /* synthetic */ mgd a;

    public hgd(mgd mgdVar) {
        this.a = mgdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0145 A[LOOP:1: B:32:0x0143->B:33:0x0145, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0473  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        float f;
        boolean b;
        int i;
        boolean z;
        kgd kgdVar;
        in inVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        agd agdVar;
        float f5;
        vj9 x;
        double d;
        float f6;
        float f7;
        kgd kgdVar2;
        float f8;
        float f9;
        boolean optBoolean;
        mgd mgdVar = this.a;
        if (mgdVar.e1 || !mgdVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = mgdVar.Q0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        mgdVar.Q0 = uptimeMillis;
        if (mgdVar.B()) {
            Iterator it = mgdVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                lgd lgdVar = (lgd) it.next();
                long j2 = j;
                boolean z3 = lgdVar.K;
                kgd kgdVar3 = lgdVar.m;
                kgd kgdVar4 = lgdVar.i;
                String str = lgdVar.a;
                kgd kgdVar5 = lgdVar.j;
                in inVar2 = lgdVar.c;
                kgd kgdVar6 = lgdVar.g;
                kgd kgdVar7 = lgdVar.f;
                kgd kgdVar8 = lgdVar.e;
                kgd kgdVar9 = lgdVar.h;
                Iterator it2 = it;
                if (!z3) {
                    lgdVar.K = true;
                    String string = mgdVar.b ? null : mgdVar.e.getString(str, null);
                    if (mgdVar.f1 != null) {
                        TL_wallet.cardSticker S = mgdVar.S(str);
                        if (S != null) {
                            TL_stories.MediaAreaCoordinates mediaAreaCoordinates = S.coordinates;
                            if (string == null) {
                                z = z2;
                            } else {
                                z = z2;
                                try {
                                    optBoolean = new JSONObject(string).optBoolean("q");
                                } catch (Exception unused) {
                                }
                                mgdVar.L(lgdVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            mgdVar.L(lgdVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                inVar = inVar2;
                                kgdVar = kgdVar6;
                                try {
                                    kgdVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    kgdVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    lgdVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * mgdVar.c1, ((float) jSONObject.getDouble("y")) * mgdVar.d1, kgdVar9.b};
                                    kgdVar8.a(fArr[0]);
                                    kgdVar7.a(fArr[1]);
                                    kgdVar9.a(fArr[2]);
                                    lgdVar.H = (byte) 2;
                                    long j3 = mgdVar.R0 + 1;
                                    mgdVar.R0 = j3;
                                    lgdVar.I = j3;
                                    kgdVar3.a(1.0f);
                                    if (lgdVar.J == j2) {
                                        long j4 = mgdVar.V0 + 1;
                                        mgdVar.V0 = j4;
                                        lgdVar.J = j4;
                                    }
                                    if (str.equals(mgdVar.T0)) {
                                        mgdVar.X0 = lgdVar;
                                        mgdVar.W0 = lgdVar;
                                        mgdVar.Y0 = 1.0f;
                                        mgdVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (lgdVar.b()) {
                                lgdVar.a();
                            }
                            for (kgd kgdVar10 : lgdVar.s) {
                                z |= kgdVar10.b(min);
                            }
                            b2 = lgdVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(kgdVar8.a + lgdVar.n.a, kgdVar7.a + lgdVar.o.a, kgdVar8.b, kgdVar7.b);
                                if (lgdVar.M || kgdVar5.a >= 0.36f || t >= cn.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    lgdVar.M = true;
                                    ArrayList arrayList2 = mgdVar.n;
                                    float f10 = kgdVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = kgdVar7.b;
                                    igd igdVar = new igd();
                                    igdVar.a = f10;
                                    igdVar.b = f11;
                                    arrayList2.add(igdVar);
                                }
                                if (lgdVar.L || kgdVar5.a >= 0.22f || t >= cn.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    lgdVar.L = true;
                                    kgd kgdVar11 = lgdVar.p;
                                    kgdVar11.a(1.0f);
                                    kgdVar11.b = 0.0f;
                                    kgd kgdVar12 = mgdVar.T;
                                    boolean z4 = lgdVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    kgdVar12.d = f8;
                                    kgdVar12.e = f9;
                                    kgdVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    kgd kgdVar13 = mgdVar.U;
                                    float f13 = kgdVar13.c;
                                    float f14 = kgdVar8.b;
                                    f7 = 1.4f;
                                    kgdVar13.c = (((f14 / mgdVar.c1) - 0.5f) * 2.0f * f12) + f13;
                                    kgd kgdVar14 = mgdVar.V;
                                    float f15 = kgdVar14.c;
                                    float f16 = kgdVar7.b;
                                    kgdVar14.c = (((f16 / mgdVar.d1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            jgd jgdVar = new jgd();
                                            float f17 = j19.f(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * cn.M(180.0f)) + cn.M(265.0f);
                                            jgdVar.a = f14;
                                            jgdVar.b = f16;
                                            double d2 = f17;
                                            jgdVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            jgdVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            jgdVar.e = (random.nextFloat() * cn.M(1.1f)) + cn.M(0.8f);
                                            jgdVar.f = j19.f(random, 0.35f, 0.7f);
                                            jgdVar.g = random.nextFloat() * 360.0f;
                                            mgdVar.W.add(jgdVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(mgdVar.U0)) {
                                        mgdVar.Y(lgdVar, false);
                                        mgdVar.U0 = null;
                                    }
                                }
                                if (lgdVar.Q || lgdVar.k.a >= 0.3f) {
                                    kgdVar2 = kgdVar;
                                } else {
                                    lgdVar.Q = true;
                                    kgdVar2 = kgdVar;
                                    kgdVar2.c -= f7;
                                    mgdVar.performHapticFeedback(3);
                                }
                                if (lgdVar.Q && f6 < 0.5f && Math.abs(kgdVar2.a - 1.0f) < 0.004f && Math.abs(kgdVar2.c) < 0.02f) {
                                    lgdVar.H = (byte) 2;
                                    kgdVar8.a(kgdVar8.b);
                                    kgdVar7.a(kgdVar7.b);
                                }
                                f2 = min;
                            } else {
                                kgd kgdVar15 = kgdVar;
                                if (b2 == 4) {
                                    float f18 = 1.0f;
                                    float A = yz6.A(min, lgdVar.b0, lgdVar.W, 1.0f);
                                    lgdVar.W = A;
                                    float f19 = 1.0f - A;
                                    float f20 = 1.0f - (f19 * f19);
                                    agd j5 = mgdVar.j(lgdVar);
                                    float l = Utilities.l(A / 0.5f);
                                    if (j5 != null) {
                                        f3 = A;
                                        f18 = 1.0f;
                                        f4 = cn.V1(lgdVar.c0, 1.0f, xyb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = A;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = mgdVar.b0(lgdVar);
                                    if (b0 == null) {
                                        kgdVar15.a((f18 - f20) * lgdVar.Z);
                                        f2 = min;
                                        agdVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f20 * 3.141592653589793d);
                                        f2 = min;
                                        agdVar = j5;
                                        float min2 = Math.min(cn.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), lgdVar.X, lgdVar.Y) * 0.28f);
                                        kgdVar8.a(cn.V1(lgdVar.X, b0.centerX(), f20));
                                        kgdVar7.a(cn.V1(lgdVar.Y, b0.centerY(), f20) - ((((1.0f - f20) * 2.0f) * f20) * min2));
                                        kgdVar15.a(cn.V1(1.0f, f4, f20) * xyb.A(sin, 0.05f, 1.0f, cn.V1(lgdVar.Z, (mgdVar.f(lgdVar) * (b0.width() / f4)) / mgdVar.V(), f20)));
                                        kgdVar5.a(sin * 0.8f);
                                        float f21 = lgdVar.a0;
                                        kgdVar4.a((mgd.c(-f21) * f20) + f21);
                                        f5 = 1.0f;
                                        kgdVar3.a(Utilities.l(1.0f - ((f20 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        mgdVar.g(lgdVar);
                                        if (agdVar != null) {
                                            agdVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new dgd(agdVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (kgdVar15.a < 0.03f) {
                                            mgdVar.g(lgdVar);
                                        }
                                    }
                                    if (!lgdVar.b()) {
                                        lgdVar.R = true;
                                    } else if (lgdVar.H == 0) {
                                        lgdVar.R = false;
                                    }
                                    x = inVar.x();
                                    if (x == null && x.m0) {
                                        vj9 x2 = inVar.x();
                                        int i3 = x2 == null ? 0 : x2.e0;
                                        if (i3 >= 2) {
                                            lgdVar.T = true;
                                        }
                                        boolean z5 = lgdVar.S && !lgdVar.T && lgdVar.H == 2;
                                        if (lgdVar.l.b == 0.0f && !z5 && x2 != null && i3 < 2) {
                                            inVar.w0();
                                            inVar.y0 = false;
                                            lgdVar.S = false;
                                        }
                                        z2 = true;
                                    } else {
                                        z2 = z;
                                    }
                                    j = j2;
                                    it = it2;
                                    min = f2;
                                }
                            }
                            z = true;
                            if (!lgdVar.b()) {
                            }
                            x = inVar.x();
                            if (x == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    inVar = inVar2;
                    kgdVar = kgdVar6;
                    if (lgdVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = lgdVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!lgdVar.b()) {
                    }
                    x = inVar.x();
                    if (x == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                inVar = inVar2;
                kgdVar = kgdVar6;
                if (lgdVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = lgdVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!lgdVar.b()) {
                }
                x = inVar.x();
                if (x == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | mgdVar.Z(min);
            int size = mgdVar.W.size();
            while (true) {
                size--;
                arrayList = mgdVar.W;
                if (size < 0) {
                    break;
                }
                jgd jgdVar2 = (jgd) arrayList.get(size);
                jgdVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f22 = jgdVar2.c * exp;
                jgdVar2.c = f22;
                float f23 = jgdVar2.d * exp;
                jgdVar2.d = f23;
                jgdVar2.a = (f22 * min) + jgdVar2.a;
                jgdVar2.b = (f23 * min) + jgdVar2.b;
                jgdVar2.g = (min * 90.0f) + jgdVar2.g;
                if (jgdVar2.h >= jgdVar2.f) {
                    mgdVar.W.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = mgdVar.n.size() - 1; size2 >= 0; size2--) {
                igd igdVar2 = (igd) mgdVar.n.get(size2);
                float f24 = igdVar2.c + min;
                igdVar2.c = f24;
                if (f24 > 0.42f) {
                    mgdVar.n.remove(size2);
                }
            }
            float f25 = mgdVar.Y0;
            if (f25 < 1.0f) {
                mgdVar.Y0 = yz6.A(min, mgdVar.b1 ? 0.45f : 1.2f, f25, 1.0f);
                mgdVar.e();
                Z = true;
            }
            Iterator it3 = mgdVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((lgd) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            kgd kgdVar16 = mgdVar.R;
            kgdVar16.b = ((mgdVar.q0 && mgdVar.s0 && kgdVar16.b > 0.0f) || z6 || mgdVar.j0) ? 1.0f : 0.0f;
            kgd kgdVar17 = mgdVar.S;
            boolean z7 = mgdVar.x0;
            kgdVar17.b = (z7 || z6 || mgdVar.j0) ? 1.0f : 0.0f;
            boolean z8 = mgdVar.j0;
            kgd kgdVar18 = mgdVar.g0;
            if (z8) {
                kgdVar18.a(Math.min(66.0f, (60.0f * min) + kgdVar18.a));
                kgd kgdVar19 = mgdVar.g0;
                if (kgdVar19.a >= 66.0f) {
                    mgdVar.j0 = false;
                    f = 0.0f;
                    kgdVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                kgdVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | kgdVar18.b(min);
            }
            boolean b3 = b | mgdVar.R.b(min) | mgdVar.S.b(min) | mgdVar.T.b(min) | mgdVar.U.b(min) | mgdVar.V.b(min);
            mgdVar.c.setStickerImpact(mgdVar.T.a);
            ved vedVar = mgdVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, mgdVar.U.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, mgdVar.V.a));
            int i4 = vedVar.g0;
            if (i4 == 0) {
                oic oicVar = new oic((byte) 3);
                float[] fArr2 = new float[8];
                oicVar.e(1000, 600, 0.0f, 5.0f, false, fArr2);
                vedVar.h0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                oicVar.e(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                vedVar.g0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f26 = i4 * max2 * 10.0f;
            float f27 = vedVar.h0 * max * 10.0f;
            oed oedVar = vedVar.H;
            if (oedVar.p0 != f26 || oedVar.q0 != f27) {
                oedVar.p0 = f26;
                oedVar.q0 = f27;
                oedVar.b(oedVar.g0, oedVar.j0);
            }
            mgdVar.e0 = mgdVar.c.getCardRotationX();
            mgdVar.f0 = mgdVar.c.getCardRotationY();
            ArrayList arrayList3 = mgdVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                agd agdVar2 = (agd) obj;
                lgd lgdVar2 = (lgd) mgdVar.f.get(agdVar2.B0.address);
                if (lgdVar2 != null) {
                    agdVar2.k(lgdVar2.R, true, lgdVar2.H == 0 ? f : 1.0f);
                }
            }
            mgdVar.invalidate();
            mgdVar.P.invalidate();
            mgdVar.Q.invalidate();
            if (b3 || !mgdVar.n.isEmpty() || mgdVar.t0) {
                mgdVar.postOnAnimation(this);
            } else {
                mgdVar.Q0 = j6;
            }
        }
    }
}
