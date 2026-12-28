// default package

import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class bqf implements Runnable {
    public final /* synthetic */ hqf a;

    public bqf(hqf hqfVar) {
        this.a = hqfVar;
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
        eqf eqfVar;
        tm tmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        upf upfVar;
        float f5;
        pa9 x;
        double d;
        float f6;
        float f7;
        eqf eqfVar2;
        float f8;
        float f9;
        boolean optBoolean;
        hqf hqfVar = this.a;
        if (hqfVar.e1 || !hqfVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = hqfVar.Q0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        hqfVar.Q0 = uptimeMillis;
        if (hqfVar.B()) {
            Iterator it = hqfVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                gqf gqfVar = (gqf) it.next();
                long j2 = j;
                boolean z3 = gqfVar.K;
                eqf eqfVar3 = gqfVar.m;
                eqf eqfVar4 = gqfVar.i;
                String str = gqfVar.a;
                eqf eqfVar5 = gqfVar.j;
                tm tmVar2 = gqfVar.c;
                eqf eqfVar6 = gqfVar.g;
                eqf eqfVar7 = gqfVar.f;
                eqf eqfVar8 = gqfVar.e;
                eqf eqfVar9 = gqfVar.h;
                Iterator it2 = it;
                if (!z3) {
                    gqfVar.K = true;
                    String string = hqfVar.b ? null : hqfVar.e.getString(str, null);
                    if (hqfVar.f1 != null) {
                        zid S = hqfVar.S(str);
                        if (S != null) {
                            vac vacVar = S.coordinates;
                            if (string == null) {
                                z = z2;
                            } else {
                                z = z2;
                                try {
                                    optBoolean = new JSONObject(string).optBoolean("q");
                                } catch (Exception unused) {
                                }
                                hqfVar.L(gqfVar, vacVar, optBoolean);
                            }
                            optBoolean = false;
                            hqfVar.L(gqfVar, vacVar, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                tmVar = tmVar2;
                                eqfVar = eqfVar6;
                                try {
                                    eqfVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    eqfVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    gqfVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * hqfVar.c1, ((float) jSONObject.getDouble("y")) * hqfVar.d1, eqfVar9.b};
                                    eqfVar8.a(fArr[0]);
                                    eqfVar7.a(fArr[1]);
                                    eqfVar9.a(fArr[2]);
                                    gqfVar.H = (byte) 2;
                                    long j3 = hqfVar.R0 + 1;
                                    hqfVar.R0 = j3;
                                    gqfVar.I = j3;
                                    eqfVar3.a(1.0f);
                                    if (gqfVar.J == j2) {
                                        long j4 = hqfVar.V0 + 1;
                                        hqfVar.V0 = j4;
                                        gqfVar.J = j4;
                                    }
                                    if (str.equals(hqfVar.T0)) {
                                        hqfVar.X0 = gqfVar;
                                        hqfVar.W0 = gqfVar;
                                        hqfVar.Y0 = 1.0f;
                                        hqfVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (gqfVar.b()) {
                                gqfVar.a();
                            }
                            for (eqf eqfVar10 : gqfVar.s) {
                                z |= eqfVar10.b(min);
                            }
                            b2 = gqfVar.H;
                            if (b2 == 1) {
                                float u = Utilities.u(eqfVar8.a + gqfVar.n.a, eqfVar7.a + gqfVar.o.a, eqfVar8.b, eqfVar7.b);
                                if (gqfVar.M || eqfVar5.a >= 0.36f || u >= nm.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    gqfVar.M = true;
                                    ArrayList arrayList2 = hqfVar.n;
                                    float f10 = eqfVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = eqfVar7.b;
                                    cqf cqfVar = new cqf();
                                    cqfVar.a = f10;
                                    cqfVar.b = f11;
                                    arrayList2.add(cqfVar);
                                }
                                if (gqfVar.L || eqfVar5.a >= 0.22f || u >= nm.M(12.0f)) {
                                    f6 = u;
                                    f7 = 1.4f;
                                } else {
                                    gqfVar.L = true;
                                    eqf eqfVar11 = gqfVar.p;
                                    eqfVar11.a(1.0f);
                                    eqfVar11.b = 0.0f;
                                    eqf eqfVar12 = hqfVar.T;
                                    boolean z4 = gqfVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    eqfVar12.d = f8;
                                    eqfVar12.e = f9;
                                    eqfVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    eqf eqfVar13 = hqfVar.U;
                                    float f13 = eqfVar13.c;
                                    float f14 = eqfVar8.b;
                                    f7 = 1.4f;
                                    eqfVar13.c = (((f14 / hqfVar.c1) - 0.5f) * 2.0f * f12) + f13;
                                    eqf eqfVar14 = hqfVar.V;
                                    float f15 = eqfVar14.c;
                                    float f16 = eqfVar7.b;
                                    eqfVar14.c = (((f16 / hqfVar.d1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            dqf dqfVar = new dqf();
                                            float f17 = vs8.f(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * nm.M(180.0f)) + nm.M(265.0f);
                                            dqfVar.a = f14;
                                            dqfVar.b = f16;
                                            double d2 = f17;
                                            dqfVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            dqfVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            dqfVar.e = (random.nextFloat() * nm.M(1.1f)) + nm.M(0.8f);
                                            dqfVar.f = vs8.f(random, 0.35f, 0.7f);
                                            dqfVar.g = random.nextFloat() * 360.0f;
                                            hqfVar.W.add(dqfVar);
                                            i2++;
                                            u = u;
                                        }
                                    }
                                    f6 = u;
                                    if (str.equals(hqfVar.U0)) {
                                        hqfVar.Y(gqfVar, false);
                                        hqfVar.U0 = null;
                                    }
                                }
                                if (gqfVar.Q || gqfVar.k.a >= 0.3f) {
                                    eqfVar2 = eqfVar;
                                } else {
                                    gqfVar.Q = true;
                                    eqfVar2 = eqfVar;
                                    eqfVar2.c -= f7;
                                    hqfVar.performHapticFeedback(3);
                                }
                                if (gqfVar.Q && f6 < 0.5f && Math.abs(eqfVar2.a - 1.0f) < 0.004f && Math.abs(eqfVar2.c) < 0.02f) {
                                    gqfVar.H = (byte) 2;
                                    eqfVar8.a(eqfVar8.b);
                                    eqfVar7.a(eqfVar7.b);
                                }
                                f2 = min;
                            } else {
                                eqf eqfVar15 = eqfVar;
                                if (b2 == 4) {
                                    float f18 = 1.0f;
                                    float B = ss6.B(min, gqfVar.b0, gqfVar.W, 1.0f);
                                    gqfVar.W = B;
                                    float f19 = 1.0f - B;
                                    float f20 = 1.0f - (f19 * f19);
                                    upf j5 = hqfVar.j(gqfVar);
                                    float l = Utilities.l(B / 0.5f);
                                    if (j5 != null) {
                                        f3 = B;
                                        f18 = 1.0f;
                                        f4 = nm.V1(gqfVar.c0, 1.0f, emb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = B;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = hqfVar.b0(gqfVar);
                                    if (b0 == null) {
                                        eqfVar15.a((f18 - f20) * gqfVar.Z);
                                        f2 = min;
                                        upfVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f20 * 3.141592653589793d);
                                        f2 = min;
                                        upfVar = j5;
                                        float min2 = Math.min(nm.M(90.0f), Utilities.u(b0.centerX(), b0.centerY(), gqfVar.X, gqfVar.Y) * 0.28f);
                                        eqfVar8.a(nm.V1(gqfVar.X, b0.centerX(), f20));
                                        eqfVar7.a(nm.V1(gqfVar.Y, b0.centerY(), f20) - ((((1.0f - f20) * 2.0f) * f20) * min2));
                                        eqfVar15.a(nm.V1(1.0f, f4, f20) * emb.A(sin, 0.05f, 1.0f, nm.V1(gqfVar.Z, (hqfVar.f(gqfVar) * (b0.width() / f4)) / hqfVar.V(), f20)));
                                        eqfVar5.a(sin * 0.8f);
                                        float f21 = gqfVar.a0;
                                        eqfVar4.a((hqf.c(-f21) * f20) + f21);
                                        f5 = 1.0f;
                                        eqfVar3.a(Utilities.l(1.0f - ((f20 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        hqfVar.g(gqfVar);
                                        if (upfVar != null) {
                                            upfVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new xpf(upfVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (eqfVar15.a < 0.03f) {
                                            hqfVar.g(gqfVar);
                                        }
                                    }
                                    if (!gqfVar.b()) {
                                        gqfVar.R = true;
                                    } else if (gqfVar.H == 0) {
                                        gqfVar.R = false;
                                    }
                                    x = tmVar.x();
                                    if (x == null && x.m0) {
                                        pa9 x2 = tmVar.x();
                                        int i3 = x2 == null ? 0 : x2.e0;
                                        if (i3 >= 2) {
                                            gqfVar.T = true;
                                        }
                                        boolean z5 = gqfVar.S && !gqfVar.T && gqfVar.H == 2;
                                        if (gqfVar.l.b == 0.0f && !z5 && x2 != null && i3 < 2) {
                                            tmVar.v0();
                                            tmVar.y0 = false;
                                            gqfVar.S = false;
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
                            if (!gqfVar.b()) {
                            }
                            x = tmVar.x();
                            if (x == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    tmVar = tmVar2;
                    eqfVar = eqfVar6;
                    if (gqfVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = gqfVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!gqfVar.b()) {
                    }
                    x = tmVar.x();
                    if (x == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                tmVar = tmVar2;
                eqfVar = eqfVar6;
                if (gqfVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = gqfVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!gqfVar.b()) {
                }
                x = tmVar.x();
                if (x == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | hqfVar.Z(min);
            int size = hqfVar.W.size();
            while (true) {
                size--;
                arrayList = hqfVar.W;
                if (size < 0) {
                    break;
                }
                dqf dqfVar2 = (dqf) arrayList.get(size);
                dqfVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f22 = dqfVar2.c * exp;
                dqfVar2.c = f22;
                float f23 = dqfVar2.d * exp;
                dqfVar2.d = f23;
                dqfVar2.a = (f22 * min) + dqfVar2.a;
                dqfVar2.b = (f23 * min) + dqfVar2.b;
                dqfVar2.g = (min * 90.0f) + dqfVar2.g;
                if (dqfVar2.h >= dqfVar2.f) {
                    hqfVar.W.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = hqfVar.n.size() - 1; size2 >= 0; size2--) {
                cqf cqfVar2 = (cqf) hqfVar.n.get(size2);
                float f24 = cqfVar2.c + min;
                cqfVar2.c = f24;
                if (f24 > 0.42f) {
                    hqfVar.n.remove(size2);
                }
            }
            float f25 = hqfVar.Y0;
            if (f25 < 1.0f) {
                hqfVar.Y0 = ss6.B(min, hqfVar.b1 ? 0.45f : 1.2f, f25, 1.0f);
                hqfVar.e();
                Z = true;
            }
            Iterator it3 = hqfVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((gqf) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            eqf eqfVar16 = hqfVar.R;
            eqfVar16.b = ((hqfVar.q0 && hqfVar.s0 && eqfVar16.b > 0.0f) || z6 || hqfVar.j0) ? 1.0f : 0.0f;
            eqf eqfVar17 = hqfVar.S;
            boolean z7 = hqfVar.x0;
            eqfVar17.b = (z7 || z6 || hqfVar.j0) ? 1.0f : 0.0f;
            boolean z8 = hqfVar.j0;
            eqf eqfVar18 = hqfVar.g0;
            if (z8) {
                eqfVar18.a(Math.min(66.0f, (60.0f * min) + eqfVar18.a));
                eqf eqfVar19 = hqfVar.g0;
                if (eqfVar19.a >= 66.0f) {
                    hqfVar.j0 = false;
                    f = 0.0f;
                    eqfVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                eqfVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | eqfVar18.b(min);
            }
            boolean b3 = b | hqfVar.R.b(min) | hqfVar.S.b(min) | hqfVar.T.b(min) | hqfVar.U.b(min) | hqfVar.V.b(min);
            hqfVar.c.setStickerImpact(hqfVar.T.a);
            oof oofVar = hqfVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, hqfVar.U.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, hqfVar.V.a));
            int i4 = oofVar.g0;
            if (i4 == 0) {
                rse rseVar = new rse((byte) 3);
                float[] fArr2 = new float[8];
                rseVar.e(1000, 600, 0.0f, 5.0f, false, fArr2);
                oofVar.h0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                rseVar.e(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                oofVar.g0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f26 = i4 * max2 * 10.0f;
            float f27 = oofVar.h0 * max * 10.0f;
            iof iofVar = oofVar.H;
            if (iofVar.p0 != f26 || iofVar.q0 != f27) {
                iofVar.p0 = f26;
                iofVar.q0 = f27;
                iofVar.b(iofVar.g0, iofVar.j0);
            }
            hqfVar.e0 = hqfVar.c.getCardRotationX();
            hqfVar.f0 = hqfVar.c.getCardRotationY();
            ArrayList arrayList3 = hqfVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                upf upfVar2 = (upf) obj;
                gqf gqfVar2 = (gqf) hqfVar.f.get(upfVar2.B0.address);
                if (gqfVar2 != null) {
                    upfVar2.k(gqfVar2.R, true, gqfVar2.H == 0 ? f : 1.0f);
                }
            }
            hqfVar.invalidate();
            hqfVar.P.invalidate();
            hqfVar.Q.invalidate();
            if (b3 || !hqfVar.n.isEmpty() || hqfVar.t0) {
                hqfVar.postOnAnimation(this);
            } else {
                hqfVar.Q0 = j6;
            }
        }
    }
}
