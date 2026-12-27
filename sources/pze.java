// default package

import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class pze implements Runnable {
    public final /* synthetic */ uze a;

    public pze(uze uzeVar) {
        this.a = uzeVar;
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
        sze szeVar;
        gn gnVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        ize izeVar;
        float f5;
        qj9 x;
        double d;
        float f6;
        float f7;
        sze szeVar2;
        float f8;
        float f9;
        boolean optBoolean;
        uze uzeVar = this.a;
        if (uzeVar.e1 || !uzeVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = uzeVar.Q0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        uzeVar.Q0 = uptimeMillis;
        if (uzeVar.B()) {
            Iterator it = uzeVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                tze tzeVar = (tze) it.next();
                long j2 = j;
                boolean z3 = tzeVar.K;
                sze szeVar3 = tzeVar.m;
                sze szeVar4 = tzeVar.i;
                String str = tzeVar.a;
                sze szeVar5 = tzeVar.j;
                gn gnVar2 = tzeVar.c;
                sze szeVar6 = tzeVar.g;
                sze szeVar7 = tzeVar.f;
                sze szeVar8 = tzeVar.e;
                sze szeVar9 = tzeVar.h;
                Iterator it2 = it;
                if (!z3) {
                    tzeVar.K = true;
                    String string = uzeVar.b ? null : uzeVar.e.getString(str, null);
                    if (uzeVar.f1 != null) {
                        qqc S = uzeVar.S(str);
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
                                uzeVar.L(tzeVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            uzeVar.L(tzeVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                gnVar = gnVar2;
                                szeVar = szeVar6;
                                try {
                                    szeVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    szeVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    tzeVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * uzeVar.c1, ((float) jSONObject.getDouble("y")) * uzeVar.d1, szeVar9.b};
                                    szeVar8.a(fArr[0]);
                                    szeVar7.a(fArr[1]);
                                    szeVar9.a(fArr[2]);
                                    tzeVar.H = (byte) 2;
                                    long j3 = uzeVar.R0 + 1;
                                    uzeVar.R0 = j3;
                                    tzeVar.I = j3;
                                    szeVar3.a(1.0f);
                                    if (tzeVar.J == j2) {
                                        long j4 = uzeVar.V0 + 1;
                                        uzeVar.V0 = j4;
                                        tzeVar.J = j4;
                                    }
                                    if (str.equals(uzeVar.T0)) {
                                        uzeVar.X0 = tzeVar;
                                        uzeVar.W0 = tzeVar;
                                        uzeVar.Y0 = 1.0f;
                                        uzeVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (tzeVar.b()) {
                                tzeVar.a();
                            }
                            for (sze szeVar10 : tzeVar.s) {
                                z |= szeVar10.b(min);
                            }
                            b2 = tzeVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(szeVar8.a + tzeVar.n.a, szeVar7.a + tzeVar.o.a, szeVar8.b, szeVar7.b);
                                if (tzeVar.M || szeVar5.a >= 0.36f || t >= an.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    tzeVar.M = true;
                                    ArrayList arrayList2 = uzeVar.n;
                                    float f10 = szeVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = szeVar7.b;
                                    qze qzeVar = new qze();
                                    qzeVar.a = f10;
                                    qzeVar.b = f11;
                                    arrayList2.add(qzeVar);
                                }
                                if (tzeVar.L || szeVar5.a >= 0.22f || t >= an.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    tzeVar.L = true;
                                    sze szeVar11 = tzeVar.p;
                                    szeVar11.a(1.0f);
                                    szeVar11.b = 0.0f;
                                    sze szeVar12 = uzeVar.T;
                                    boolean z4 = tzeVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    szeVar12.d = f8;
                                    szeVar12.e = f9;
                                    szeVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    sze szeVar13 = uzeVar.U;
                                    float f13 = szeVar13.c;
                                    float f14 = szeVar8.b;
                                    f7 = 1.4f;
                                    szeVar13.c = (((f14 / uzeVar.c1) - 0.5f) * 2.0f * f12) + f13;
                                    sze szeVar14 = uzeVar.V;
                                    float f15 = szeVar14.c;
                                    float f16 = szeVar7.b;
                                    szeVar14.c = (((f16 / uzeVar.d1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            rze rzeVar = new rze();
                                            float f17 = g19.f(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * an.M(180.0f)) + an.M(265.0f);
                                            rzeVar.a = f14;
                                            rzeVar.b = f16;
                                            double d2 = f17;
                                            rzeVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            rzeVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            rzeVar.e = (random.nextFloat() * an.M(1.1f)) + an.M(0.8f);
                                            rzeVar.f = g19.f(random, 0.35f, 0.7f);
                                            rzeVar.g = random.nextFloat() * 360.0f;
                                            uzeVar.W.add(rzeVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(uzeVar.U0)) {
                                        uzeVar.Y(tzeVar, false);
                                        uzeVar.U0 = null;
                                    }
                                }
                                if (tzeVar.Q || tzeVar.k.a >= 0.3f) {
                                    szeVar2 = szeVar;
                                } else {
                                    tzeVar.Q = true;
                                    szeVar2 = szeVar;
                                    szeVar2.c -= f7;
                                    uzeVar.performHapticFeedback(3);
                                }
                                if (tzeVar.Q && f6 < 0.5f && Math.abs(szeVar2.a - 1.0f) < 0.004f && Math.abs(szeVar2.c) < 0.02f) {
                                    tzeVar.H = (byte) 2;
                                    szeVar8.a(szeVar8.b);
                                    szeVar7.a(szeVar7.b);
                                }
                                f2 = min;
                            } else {
                                sze szeVar15 = szeVar;
                                if (b2 == 4) {
                                    float f18 = 1.0f;
                                    float A = qz6.A(min, tzeVar.b0, tzeVar.W, 1.0f);
                                    tzeVar.W = A;
                                    float f19 = 1.0f - A;
                                    float f20 = 1.0f - (f19 * f19);
                                    ize j5 = uzeVar.j(tzeVar);
                                    float l = Utilities.l(A / 0.5f);
                                    if (j5 != null) {
                                        f3 = A;
                                        f18 = 1.0f;
                                        f4 = an.V1(tzeVar.c0, 1.0f, ayb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = A;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = uzeVar.b0(tzeVar);
                                    if (b0 == null) {
                                        szeVar15.a((f18 - f20) * tzeVar.Z);
                                        f2 = min;
                                        izeVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f20 * 3.141592653589793d);
                                        f2 = min;
                                        izeVar = j5;
                                        float min2 = Math.min(an.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), tzeVar.X, tzeVar.Y) * 0.28f);
                                        szeVar8.a(an.V1(tzeVar.X, b0.centerX(), f20));
                                        szeVar7.a(an.V1(tzeVar.Y, b0.centerY(), f20) - ((((1.0f - f20) * 2.0f) * f20) * min2));
                                        szeVar15.a(an.V1(1.0f, f4, f20) * ayb.A(sin, 0.05f, 1.0f, an.V1(tzeVar.Z, (uzeVar.f(tzeVar) * (b0.width() / f4)) / uzeVar.V(), f20)));
                                        szeVar5.a(sin * 0.8f);
                                        float f21 = tzeVar.a0;
                                        szeVar4.a((uze.c(-f21) * f20) + f21);
                                        f5 = 1.0f;
                                        szeVar3.a(Utilities.l(1.0f - ((f20 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        uzeVar.g(tzeVar);
                                        if (izeVar != null) {
                                            izeVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new lze(izeVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (szeVar15.a < 0.03f) {
                                            uzeVar.g(tzeVar);
                                        }
                                    }
                                    if (!tzeVar.b()) {
                                        tzeVar.R = true;
                                    } else if (tzeVar.H == 0) {
                                        tzeVar.R = false;
                                    }
                                    x = gnVar.x();
                                    if (x == null && x.m0) {
                                        qj9 x2 = gnVar.x();
                                        int i3 = x2 == null ? 0 : x2.e0;
                                        if (i3 >= 2) {
                                            tzeVar.T = true;
                                        }
                                        boolean z5 = tzeVar.S && !tzeVar.T && tzeVar.H == 2;
                                        if (tzeVar.l.b == 0.0f && !z5 && x2 != null && i3 < 2) {
                                            gnVar.w0();
                                            gnVar.y0 = false;
                                            tzeVar.S = false;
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
                            if (!tzeVar.b()) {
                            }
                            x = gnVar.x();
                            if (x == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    gnVar = gnVar2;
                    szeVar = szeVar6;
                    if (tzeVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = tzeVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!tzeVar.b()) {
                    }
                    x = gnVar.x();
                    if (x == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                gnVar = gnVar2;
                szeVar = szeVar6;
                if (tzeVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = tzeVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!tzeVar.b()) {
                }
                x = gnVar.x();
                if (x == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | uzeVar.Z(min);
            int size = uzeVar.W.size();
            while (true) {
                size--;
                arrayList = uzeVar.W;
                if (size < 0) {
                    break;
                }
                rze rzeVar2 = (rze) arrayList.get(size);
                rzeVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f22 = rzeVar2.c * exp;
                rzeVar2.c = f22;
                float f23 = rzeVar2.d * exp;
                rzeVar2.d = f23;
                rzeVar2.a = (f22 * min) + rzeVar2.a;
                rzeVar2.b = (f23 * min) + rzeVar2.b;
                rzeVar2.g = (min * 90.0f) + rzeVar2.g;
                if (rzeVar2.h >= rzeVar2.f) {
                    uzeVar.W.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = uzeVar.n.size() - 1; size2 >= 0; size2--) {
                qze qzeVar2 = (qze) uzeVar.n.get(size2);
                float f24 = qzeVar2.c + min;
                qzeVar2.c = f24;
                if (f24 > 0.42f) {
                    uzeVar.n.remove(size2);
                }
            }
            float f25 = uzeVar.Y0;
            if (f25 < 1.0f) {
                uzeVar.Y0 = qz6.A(min, uzeVar.b1 ? 0.45f : 1.2f, f25, 1.0f);
                uzeVar.e();
                Z = true;
            }
            Iterator it3 = uzeVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((tze) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            sze szeVar16 = uzeVar.R;
            szeVar16.b = ((uzeVar.q0 && uzeVar.s0 && szeVar16.b > 0.0f) || z6 || uzeVar.j0) ? 1.0f : 0.0f;
            sze szeVar17 = uzeVar.S;
            boolean z7 = uzeVar.x0;
            szeVar17.b = (z7 || z6 || uzeVar.j0) ? 1.0f : 0.0f;
            boolean z8 = uzeVar.j0;
            sze szeVar18 = uzeVar.g0;
            if (z8) {
                szeVar18.a(Math.min(66.0f, (60.0f * min) + szeVar18.a));
                sze szeVar19 = uzeVar.g0;
                if (szeVar19.a >= 66.0f) {
                    uzeVar.j0 = false;
                    f = 0.0f;
                    szeVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                szeVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | szeVar18.b(min);
            }
            boolean b3 = b | uzeVar.R.b(min) | uzeVar.S.b(min) | uzeVar.T.b(min) | uzeVar.U.b(min) | uzeVar.V.b(min);
            uzeVar.c.setStickerImpact(uzeVar.T.a);
            cye cyeVar = uzeVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, uzeVar.U.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, uzeVar.V.a));
            int i4 = cyeVar.g0;
            if (i4 == 0) {
                r1e r1eVar = new r1e((byte) 3);
                float[] fArr2 = new float[8];
                r1eVar.e(1000, 600, 0.0f, 5.0f, false, fArr2);
                cyeVar.h0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                r1eVar.e(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                cyeVar.g0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f26 = i4 * max2 * 10.0f;
            float f27 = cyeVar.h0 * max * 10.0f;
            vxe vxeVar = cyeVar.H;
            if (vxeVar.p0 != f26 || vxeVar.q0 != f27) {
                vxeVar.p0 = f26;
                vxeVar.q0 = f27;
                vxeVar.b(vxeVar.g0, vxeVar.j0);
            }
            uzeVar.e0 = uzeVar.c.getCardRotationX();
            uzeVar.f0 = uzeVar.c.getCardRotationY();
            ArrayList arrayList3 = uzeVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                ize izeVar2 = (ize) obj;
                tze tzeVar2 = (tze) uzeVar.f.get(izeVar2.B0.address);
                if (tzeVar2 != null) {
                    izeVar2.k(tzeVar2.R, true, tzeVar2.H == 0 ? f : 1.0f);
                }
            }
            uzeVar.invalidate();
            uzeVar.P.invalidate();
            uzeVar.Q.invalidate();
            if (b3 || !uzeVar.n.isEmpty() || uzeVar.t0) {
                uzeVar.postOnAnimation(this);
            } else {
                uzeVar.Q0 = j6;
            }
        }
    }
}
