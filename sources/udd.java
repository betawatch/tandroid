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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class udd implements Runnable {
    public final /* synthetic */ zdd a;

    public udd(zdd zddVar) {
        this.a = zddVar;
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
        xdd xddVar;
        im imVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        mdd mddVar;
        float f5;
        bi9 x;
        double d;
        float f6;
        float f7;
        xdd xddVar2;
        float f8;
        float f9;
        boolean optBoolean;
        zdd zddVar = this.a;
        if (zddVar.e1 || !zddVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = zddVar.Q0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        zddVar.Q0 = uptimeMillis;
        if (zddVar.B()) {
            Iterator it = zddVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                ydd yddVar = (ydd) it.next();
                long j2 = j;
                boolean z3 = yddVar.K;
                xdd xddVar3 = yddVar.m;
                xdd xddVar4 = yddVar.i;
                String str = yddVar.a;
                xdd xddVar5 = yddVar.j;
                im imVar2 = yddVar.c;
                xdd xddVar6 = yddVar.g;
                xdd xddVar7 = yddVar.f;
                xdd xddVar8 = yddVar.e;
                xdd xddVar9 = yddVar.h;
                Iterator it2 = it;
                if (!z3) {
                    yddVar.K = true;
                    String string = zddVar.b ? null : zddVar.e.getString(str, null);
                    if (zddVar.f1 != null) {
                        TL_wallet.cardSticker S = zddVar.S(str);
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
                                zddVar.L(yddVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            zddVar.L(yddVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                imVar = imVar2;
                                xddVar = xddVar6;
                                try {
                                    xddVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    xddVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    yddVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * zddVar.c1, ((float) jSONObject.getDouble("y")) * zddVar.d1, xddVar9.b};
                                    xddVar8.a(fArr[0]);
                                    xddVar7.a(fArr[1]);
                                    xddVar9.a(fArr[2]);
                                    yddVar.H = (byte) 2;
                                    long j3 = zddVar.R0 + 1;
                                    zddVar.R0 = j3;
                                    yddVar.I = j3;
                                    xddVar3.a(1.0f);
                                    if (yddVar.J == j2) {
                                        long j4 = zddVar.V0 + 1;
                                        zddVar.V0 = j4;
                                        yddVar.J = j4;
                                    }
                                    if (str.equals(zddVar.T0)) {
                                        zddVar.X0 = yddVar;
                                        zddVar.W0 = yddVar;
                                        zddVar.Y0 = 1.0f;
                                        zddVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (yddVar.b()) {
                                yddVar.a();
                            }
                            for (xdd xddVar10 : yddVar.s) {
                                z |= xddVar10.b(min);
                            }
                            b2 = yddVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(xddVar8.a + yddVar.n.a, xddVar7.a + yddVar.o.a, xddVar8.b, xddVar7.b);
                                if (yddVar.M || xddVar5.a >= 0.36f || t >= cm.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    yddVar.M = true;
                                    ArrayList arrayList2 = zddVar.n;
                                    float f10 = xddVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = xddVar7.b;
                                    vdd vddVar = new vdd();
                                    vddVar.a = f10;
                                    vddVar.b = f11;
                                    arrayList2.add(vddVar);
                                }
                                if (yddVar.L || xddVar5.a >= 0.22f || t >= cm.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    yddVar.L = true;
                                    xdd xddVar11 = yddVar.p;
                                    xddVar11.a(1.0f);
                                    xddVar11.b = 0.0f;
                                    xdd xddVar12 = zddVar.T;
                                    boolean z4 = yddVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    xddVar12.d = f8;
                                    xddVar12.e = f9;
                                    xddVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    xdd xddVar13 = zddVar.U;
                                    float f13 = xddVar13.c;
                                    float f14 = xddVar8.b;
                                    f7 = 1.4f;
                                    xddVar13.c = (((f14 / zddVar.c1) - 0.5f) * 2.0f * f12) + f13;
                                    xdd xddVar14 = zddVar.V;
                                    float f15 = xddVar14.c;
                                    float f16 = xddVar7.b;
                                    xddVar14.c = (((f16 / zddVar.d1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            wdd wddVar = new wdd();
                                            float e = wz8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * cm.M(180.0f)) + cm.M(265.0f);
                                            wddVar.a = f14;
                                            wddVar.b = f16;
                                            double d2 = e;
                                            wddVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            wddVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            wddVar.e = (random.nextFloat() * cm.M(1.1f)) + cm.M(0.8f);
                                            wddVar.f = wz8.e(random, 0.35f, 0.7f);
                                            wddVar.g = random.nextFloat() * 360.0f;
                                            zddVar.W.add(wddVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(zddVar.U0)) {
                                        zddVar.Y(yddVar, false);
                                        zddVar.U0 = null;
                                    }
                                }
                                if (yddVar.Q || yddVar.k.a >= 0.3f) {
                                    xddVar2 = xddVar;
                                } else {
                                    yddVar.Q = true;
                                    xddVar2 = xddVar;
                                    xddVar2.c -= f7;
                                    zddVar.performHapticFeedback(3);
                                }
                                if (yddVar.Q && f6 < 0.5f && Math.abs(xddVar2.a - 1.0f) < 0.004f && Math.abs(xddVar2.c) < 0.02f) {
                                    yddVar.H = (byte) 2;
                                    xddVar8.a(xddVar8.b);
                                    xddVar7.a(xddVar7.b);
                                }
                                f2 = min;
                            } else {
                                xdd xddVar15 = xddVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float A = ny6.A(min, yddVar.b0, yddVar.W, 1.0f);
                                    yddVar.W = A;
                                    float f18 = 1.0f - A;
                                    float f19 = 1.0f - (f18 * f18);
                                    mdd j5 = zddVar.j(yddVar);
                                    float l = Utilities.l(A / 0.5f);
                                    if (j5 != null) {
                                        f3 = A;
                                        f17 = 1.0f;
                                        f4 = cm.U1(yddVar.c0, 1.0f, cyb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = A;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = zddVar.b0(yddVar);
                                    if (b0 == null) {
                                        xddVar15.a((f17 - f19) * yddVar.Z);
                                        f2 = min;
                                        mddVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        mddVar = j5;
                                        float min2 = Math.min(cm.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), yddVar.X, yddVar.Y) * 0.28f);
                                        xddVar8.a(cm.U1(yddVar.X, b0.centerX(), f19));
                                        xddVar7.a(cm.U1(yddVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        xddVar15.a(cm.U1(1.0f, f4, f19) * cyb.A(sin, 0.05f, 1.0f, cm.U1(yddVar.Z, (zddVar.f(yddVar) * (b0.width() / f4)) / zddVar.V(), f19)));
                                        xddVar5.a(sin * 0.8f);
                                        float f20 = yddVar.a0;
                                        xddVar4.a((zdd.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        xddVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        zddVar.g(yddVar);
                                        if (mddVar != null) {
                                            mddVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new qdd(mddVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (xddVar15.a < 0.03f) {
                                            zddVar.g(yddVar);
                                        }
                                    }
                                    if (!yddVar.b()) {
                                        yddVar.R = true;
                                    } else if (yddVar.H == 0) {
                                        yddVar.R = false;
                                    }
                                    x = imVar.x();
                                    if (x == null && x.m0) {
                                        bi9 x2 = imVar.x();
                                        int i3 = x2 == null ? 0 : x2.e0;
                                        if (i3 >= 2) {
                                            yddVar.T = true;
                                        }
                                        boolean z5 = yddVar.S && !yddVar.T && yddVar.H == 2;
                                        if (yddVar.l.b == 0.0f && !z5 && x2 != null && i3 < 2) {
                                            imVar.w0();
                                            imVar.y0 = false;
                                            yddVar.S = false;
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
                            if (!yddVar.b()) {
                            }
                            x = imVar.x();
                            if (x == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    imVar = imVar2;
                    xddVar = xddVar6;
                    if (yddVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = yddVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!yddVar.b()) {
                    }
                    x = imVar.x();
                    if (x == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                imVar = imVar2;
                xddVar = xddVar6;
                if (yddVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = yddVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!yddVar.b()) {
                }
                x = imVar.x();
                if (x == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | zddVar.Z(min);
            int size = zddVar.W.size();
            while (true) {
                size--;
                arrayList = zddVar.W;
                if (size < 0) {
                    break;
                }
                wdd wddVar2 = (wdd) arrayList.get(size);
                wddVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = wddVar2.c * exp;
                wddVar2.c = f21;
                float f22 = wddVar2.d * exp;
                wddVar2.d = f22;
                wddVar2.a = (f21 * min) + wddVar2.a;
                wddVar2.b = (f22 * min) + wddVar2.b;
                wddVar2.g = (min * 90.0f) + wddVar2.g;
                if (wddVar2.h >= wddVar2.f) {
                    zddVar.W.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = zddVar.n.size() - 1; size2 >= 0; size2--) {
                vdd vddVar2 = (vdd) zddVar.n.get(size2);
                float f23 = vddVar2.c + min;
                vddVar2.c = f23;
                if (f23 > 0.42f) {
                    zddVar.n.remove(size2);
                }
            }
            float f24 = zddVar.Y0;
            if (f24 < 1.0f) {
                zddVar.Y0 = ny6.A(min, zddVar.b1 ? 0.45f : 1.2f, f24, 1.0f);
                zddVar.e();
                Z = true;
            }
            Iterator it3 = zddVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((ydd) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            xdd xddVar16 = zddVar.R;
            xddVar16.b = ((zddVar.q0 && zddVar.s0 && xddVar16.b > 0.0f) || z6 || zddVar.j0) ? 1.0f : 0.0f;
            xdd xddVar17 = zddVar.S;
            boolean z7 = zddVar.x0;
            xddVar17.b = (z7 || z6 || zddVar.j0) ? 1.0f : 0.0f;
            boolean z8 = zddVar.j0;
            xdd xddVar18 = zddVar.g0;
            if (z8) {
                xddVar18.a(Math.min(66.0f, (60.0f * min) + xddVar18.a));
                xdd xddVar19 = zddVar.g0;
                if (xddVar19.a >= 66.0f) {
                    zddVar.j0 = false;
                    f = 0.0f;
                    xddVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                xddVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | xddVar18.b(min);
            }
            boolean b3 = b | zddVar.R.b(min) | zddVar.S.b(min) | zddVar.T.b(min) | zddVar.U.b(min) | zddVar.V.b(min);
            zddVar.c.setStickerImpact(zddVar.T.a);
            hcd hcdVar = zddVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, zddVar.U.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, zddVar.V.a));
            int i4 = hcdVar.g0;
            if (i4 == 0) {
                wk4 wk4Var = new wk4();
                float[] fArr2 = new float[8];
                wk4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                hcdVar.h0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                wk4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                hcdVar.g0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = hcdVar.h0 * max * 10.0f;
            bcd bcdVar = hcdVar.H;
            if (bcdVar.p0 != f25 || bcdVar.q0 != f26) {
                bcdVar.p0 = f25;
                bcdVar.q0 = f26;
                bcdVar.b(bcdVar.g0, bcdVar.j0);
            }
            zddVar.e0 = zddVar.c.getCardRotationX();
            zddVar.f0 = zddVar.c.getCardRotationY();
            ArrayList arrayList3 = zddVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                mdd mddVar2 = (mdd) obj;
                ydd yddVar2 = (ydd) zddVar.f.get(mddVar2.B0.address);
                if (yddVar2 != null) {
                    mddVar2.k(yddVar2.R, true, yddVar2.H == 0 ? f : 1.0f);
                }
            }
            zddVar.invalidate();
            zddVar.P.invalidate();
            zddVar.Q.invalidate();
            if (b3 || !zddVar.n.isEmpty() || zddVar.t0) {
                zddVar.postOnAnimation(this);
            } else {
                zddVar.Q0 = j6;
            }
        }
    }
}
