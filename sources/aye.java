// default package

import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class aye implements Runnable {
    public final /* synthetic */ gye a;

    public aye(gye gyeVar) {
        this.a = gyeVar;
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
        dye dyeVar;
        gn gnVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        txe txeVar;
        float f5;
        qi9 x;
        double d;
        float f6;
        float f7;
        dye dyeVar2;
        float f8;
        float f9;
        boolean optBoolean;
        gye gyeVar = this.a;
        if (gyeVar.e1 || !gyeVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = gyeVar.Q0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        gyeVar.Q0 = uptimeMillis;
        if (gyeVar.B()) {
            Iterator it = gyeVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                fye fyeVar = (fye) it.next();
                long j2 = j;
                boolean z3 = fyeVar.K;
                dye dyeVar3 = fyeVar.m;
                dye dyeVar4 = fyeVar.i;
                String str = fyeVar.a;
                dye dyeVar5 = fyeVar.j;
                gn gnVar2 = fyeVar.c;
                dye dyeVar6 = fyeVar.g;
                dye dyeVar7 = fyeVar.f;
                dye dyeVar8 = fyeVar.e;
                dye dyeVar9 = fyeVar.h;
                Iterator it2 = it;
                if (!z3) {
                    fyeVar.K = true;
                    String string = gyeVar.b ? null : gyeVar.e.getString(str, null);
                    if (gyeVar.f1 != null) {
                        ipc S = gyeVar.S(str);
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
                                gyeVar.L(fyeVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            gyeVar.L(fyeVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                gnVar = gnVar2;
                                dyeVar = dyeVar6;
                                try {
                                    dyeVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    dyeVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    fyeVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * gyeVar.c1, ((float) jSONObject.getDouble("y")) * gyeVar.d1, dyeVar9.b};
                                    dyeVar8.a(fArr[0]);
                                    dyeVar7.a(fArr[1]);
                                    dyeVar9.a(fArr[2]);
                                    fyeVar.H = (byte) 2;
                                    long j3 = gyeVar.R0 + 1;
                                    gyeVar.R0 = j3;
                                    fyeVar.I = j3;
                                    dyeVar3.a(1.0f);
                                    if (fyeVar.J == j2) {
                                        long j4 = gyeVar.V0 + 1;
                                        gyeVar.V0 = j4;
                                        fyeVar.J = j4;
                                    }
                                    if (str.equals(gyeVar.T0)) {
                                        gyeVar.X0 = fyeVar;
                                        gyeVar.W0 = fyeVar;
                                        gyeVar.Y0 = 1.0f;
                                        gyeVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (fyeVar.b()) {
                                fyeVar.a();
                            }
                            for (dye dyeVar10 : fyeVar.s) {
                                z |= dyeVar10.b(min);
                            }
                            b2 = fyeVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(dyeVar8.a + fyeVar.n.a, dyeVar7.a + fyeVar.o.a, dyeVar8.b, dyeVar7.b);
                                if (fyeVar.M || dyeVar5.a >= 0.36f || t >= an.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    fyeVar.M = true;
                                    ArrayList arrayList2 = gyeVar.n;
                                    float f10 = dyeVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = dyeVar7.b;
                                    bye byeVar = new bye();
                                    byeVar.a = f10;
                                    byeVar.b = f11;
                                    arrayList2.add(byeVar);
                                }
                                if (fyeVar.L || dyeVar5.a >= 0.22f || t >= an.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    fyeVar.L = true;
                                    dye dyeVar11 = fyeVar.p;
                                    dyeVar11.a(1.0f);
                                    dyeVar11.b = 0.0f;
                                    dye dyeVar12 = gyeVar.T;
                                    boolean z4 = fyeVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    dyeVar12.d = f8;
                                    dyeVar12.e = f9;
                                    dyeVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    dye dyeVar13 = gyeVar.U;
                                    float f13 = dyeVar13.c;
                                    float f14 = dyeVar8.b;
                                    f7 = 1.4f;
                                    dyeVar13.c = (((f14 / gyeVar.c1) - 0.5f) * 2.0f * f12) + f13;
                                    dye dyeVar14 = gyeVar.V;
                                    float f15 = dyeVar14.c;
                                    float f16 = dyeVar7.b;
                                    dyeVar14.c = (((f16 / gyeVar.d1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            cye cyeVar = new cye();
                                            float f17 = g09.f(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * an.M(180.0f)) + an.M(265.0f);
                                            cyeVar.a = f14;
                                            cyeVar.b = f16;
                                            double d2 = f17;
                                            cyeVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            cyeVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            cyeVar.e = (random.nextFloat() * an.M(1.1f)) + an.M(0.8f);
                                            cyeVar.f = g09.f(random, 0.35f, 0.7f);
                                            cyeVar.g = random.nextFloat() * 360.0f;
                                            gyeVar.W.add(cyeVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(gyeVar.U0)) {
                                        gyeVar.Y(fyeVar, false);
                                        gyeVar.U0 = null;
                                    }
                                }
                                if (fyeVar.Q || fyeVar.k.a >= 0.3f) {
                                    dyeVar2 = dyeVar;
                                } else {
                                    fyeVar.Q = true;
                                    dyeVar2 = dyeVar;
                                    dyeVar2.c -= f7;
                                    gyeVar.performHapticFeedback(3);
                                }
                                if (fyeVar.Q && f6 < 0.5f && Math.abs(dyeVar2.a - 1.0f) < 0.004f && Math.abs(dyeVar2.c) < 0.02f) {
                                    fyeVar.H = (byte) 2;
                                    dyeVar8.a(dyeVar8.b);
                                    dyeVar7.a(dyeVar7.b);
                                }
                                f2 = min;
                            } else {
                                dye dyeVar15 = dyeVar;
                                if (b2 == 4) {
                                    float f18 = 1.0f;
                                    float A = cz6.A(min, fyeVar.b0, fyeVar.W, 1.0f);
                                    fyeVar.W = A;
                                    float f19 = 1.0f - A;
                                    float f20 = 1.0f - (f19 * f19);
                                    txe j5 = gyeVar.j(fyeVar);
                                    float l = Utilities.l(A / 0.5f);
                                    if (j5 != null) {
                                        f3 = A;
                                        f18 = 1.0f;
                                        f4 = an.V1(fyeVar.c0, 1.0f, uwb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = A;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = gyeVar.b0(fyeVar);
                                    if (b0 == null) {
                                        dyeVar15.a((f18 - f20) * fyeVar.Z);
                                        f2 = min;
                                        txeVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f20 * 3.141592653589793d);
                                        f2 = min;
                                        txeVar = j5;
                                        float min2 = Math.min(an.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), fyeVar.X, fyeVar.Y) * 0.28f);
                                        dyeVar8.a(an.V1(fyeVar.X, b0.centerX(), f20));
                                        dyeVar7.a(an.V1(fyeVar.Y, b0.centerY(), f20) - ((((1.0f - f20) * 2.0f) * f20) * min2));
                                        dyeVar15.a(an.V1(1.0f, f4, f20) * uwb.A(sin, 0.05f, 1.0f, an.V1(fyeVar.Z, (gyeVar.f(fyeVar) * (b0.width() / f4)) / gyeVar.V(), f20)));
                                        dyeVar5.a(sin * 0.8f);
                                        float f21 = fyeVar.a0;
                                        dyeVar4.a((gye.c(-f21) * f20) + f21);
                                        f5 = 1.0f;
                                        dyeVar3.a(Utilities.l(1.0f - ((f20 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        gyeVar.g(fyeVar);
                                        if (txeVar != null) {
                                            txeVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new wxe(txeVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (dyeVar15.a < 0.03f) {
                                            gyeVar.g(fyeVar);
                                        }
                                    }
                                    if (!fyeVar.b()) {
                                        fyeVar.R = true;
                                    } else if (fyeVar.H == 0) {
                                        fyeVar.R = false;
                                    }
                                    x = gnVar.x();
                                    if (x == null && x.m0) {
                                        qi9 x2 = gnVar.x();
                                        int i3 = x2 == null ? 0 : x2.e0;
                                        if (i3 >= 2) {
                                            fyeVar.T = true;
                                        }
                                        boolean z5 = fyeVar.S && !fyeVar.T && fyeVar.H == 2;
                                        if (fyeVar.l.b == 0.0f && !z5 && x2 != null && i3 < 2) {
                                            gnVar.w0();
                                            gnVar.y0 = false;
                                            fyeVar.S = false;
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
                            if (!fyeVar.b()) {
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
                    dyeVar = dyeVar6;
                    if (fyeVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = fyeVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!fyeVar.b()) {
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
                dyeVar = dyeVar6;
                if (fyeVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = fyeVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!fyeVar.b()) {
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
            boolean Z = z2 | gyeVar.Z(min);
            int size = gyeVar.W.size();
            while (true) {
                size--;
                arrayList = gyeVar.W;
                if (size < 0) {
                    break;
                }
                cye cyeVar2 = (cye) arrayList.get(size);
                cyeVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f22 = cyeVar2.c * exp;
                cyeVar2.c = f22;
                float f23 = cyeVar2.d * exp;
                cyeVar2.d = f23;
                cyeVar2.a = (f22 * min) + cyeVar2.a;
                cyeVar2.b = (f23 * min) + cyeVar2.b;
                cyeVar2.g = (min * 90.0f) + cyeVar2.g;
                if (cyeVar2.h >= cyeVar2.f) {
                    gyeVar.W.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = gyeVar.n.size() - 1; size2 >= 0; size2--) {
                bye byeVar2 = (bye) gyeVar.n.get(size2);
                float f24 = byeVar2.c + min;
                byeVar2.c = f24;
                if (f24 > 0.42f) {
                    gyeVar.n.remove(size2);
                }
            }
            float f25 = gyeVar.Y0;
            if (f25 < 1.0f) {
                gyeVar.Y0 = cz6.A(min, gyeVar.b1 ? 0.45f : 1.2f, f25, 1.0f);
                gyeVar.e();
                Z = true;
            }
            Iterator it3 = gyeVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((fye) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            dye dyeVar16 = gyeVar.R;
            dyeVar16.b = ((gyeVar.q0 && gyeVar.s0 && dyeVar16.b > 0.0f) || z6 || gyeVar.j0) ? 1.0f : 0.0f;
            dye dyeVar17 = gyeVar.S;
            boolean z7 = gyeVar.x0;
            dyeVar17.b = (z7 || z6 || gyeVar.j0) ? 1.0f : 0.0f;
            boolean z8 = gyeVar.j0;
            dye dyeVar18 = gyeVar.g0;
            if (z8) {
                dyeVar18.a(Math.min(66.0f, (60.0f * min) + dyeVar18.a));
                dye dyeVar19 = gyeVar.g0;
                if (dyeVar19.a >= 66.0f) {
                    gyeVar.j0 = false;
                    f = 0.0f;
                    dyeVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                dyeVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | dyeVar18.b(min);
            }
            boolean b3 = b | gyeVar.R.b(min) | gyeVar.S.b(min) | gyeVar.T.b(min) | gyeVar.U.b(min) | gyeVar.V.b(min);
            gyeVar.c.setStickerImpact(gyeVar.T.a);
            nwe nweVar = gyeVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, gyeVar.U.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, gyeVar.V.a));
            int i4 = nweVar.g0;
            if (i4 == 0) {
                f0e f0eVar = new f0e((byte) 3);
                float[] fArr2 = new float[8];
                f0eVar.e(1000, 600, 0.0f, 5.0f, false, fArr2);
                nweVar.h0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                f0eVar.e(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                nweVar.g0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f26 = i4 * max2 * 10.0f;
            float f27 = nweVar.h0 * max * 10.0f;
            hwe hweVar = nweVar.H;
            if (hweVar.p0 != f26 || hweVar.q0 != f27) {
                hweVar.p0 = f26;
                hweVar.q0 = f27;
                hweVar.b(hweVar.g0, hweVar.j0);
            }
            gyeVar.e0 = gyeVar.c.getCardRotationX();
            gyeVar.f0 = gyeVar.c.getCardRotationY();
            ArrayList arrayList3 = gyeVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                txe txeVar2 = (txe) obj;
                fye fyeVar2 = (fye) gyeVar.f.get(txeVar2.B0.address);
                if (fyeVar2 != null) {
                    txeVar2.k(fyeVar2.R, true, fyeVar2.H == 0 ? f : 1.0f);
                }
            }
            gyeVar.invalidate();
            gyeVar.P.invalidate();
            gyeVar.Q.invalidate();
            if (b3 || !gyeVar.n.isEmpty() || gyeVar.t0) {
                gyeVar.postOnAnimation(this);
            } else {
                gyeVar.Q0 = j6;
            }
        }
    }
}
