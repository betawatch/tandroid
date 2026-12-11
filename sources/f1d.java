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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class f1d implements Runnable {
    public final /* synthetic */ k1d a;

    public f1d(k1d k1dVar) {
        this.a = k1dVar;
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
        i1d i1dVar;
        gm gmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        y0d y0dVar;
        float f5;
        z99 y;
        double d;
        float f6;
        float f7;
        i1d i1dVar2;
        float f8;
        float f9;
        boolean optBoolean;
        k1d k1dVar = this.a;
        if (k1dVar.b1 || !k1dVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = k1dVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        k1dVar.N0 = uptimeMillis;
        if (k1dVar.B()) {
            Iterator it = k1dVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                j1d j1dVar = (j1d) it.next();
                long j2 = j;
                boolean z3 = j1dVar.K;
                i1d i1dVar3 = j1dVar.m;
                i1d i1dVar4 = j1dVar.i;
                String str = j1dVar.a;
                i1d i1dVar5 = j1dVar.j;
                gm gmVar2 = j1dVar.c;
                i1d i1dVar6 = j1dVar.g;
                i1d i1dVar7 = j1dVar.f;
                i1d i1dVar8 = j1dVar.e;
                i1d i1dVar9 = j1dVar.h;
                Iterator it2 = it;
                if (!z3) {
                    j1dVar.K = true;
                    String string = k1dVar.b ? null : k1dVar.e.getString(str, null);
                    if (k1dVar.c1 != null) {
                        TL_wallet.cardSticker S = k1dVar.S(str);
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
                                k1dVar.L(j1dVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            k1dVar.L(j1dVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                gmVar = gmVar2;
                                i1dVar = i1dVar6;
                                try {
                                    i1dVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    i1dVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    j1dVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * k1dVar.Z0, ((float) jSONObject.getDouble("y")) * k1dVar.a1, i1dVar9.b};
                                    i1dVar8.a(fArr[0]);
                                    i1dVar7.a(fArr[1]);
                                    i1dVar9.a(fArr[2]);
                                    j1dVar.H = (byte) 2;
                                    long j3 = k1dVar.O0 + 1;
                                    k1dVar.O0 = j3;
                                    j1dVar.I = j3;
                                    i1dVar3.a(1.0f);
                                    if (j1dVar.J == j2) {
                                        long j4 = k1dVar.S0 + 1;
                                        k1dVar.S0 = j4;
                                        j1dVar.J = j4;
                                    }
                                    if (str.equals(k1dVar.Q0)) {
                                        k1dVar.U0 = j1dVar;
                                        k1dVar.T0 = j1dVar;
                                        k1dVar.V0 = 1.0f;
                                        k1dVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (j1dVar.b()) {
                                j1dVar.a();
                            }
                            for (i1d i1dVar10 : j1dVar.s) {
                                z |= i1dVar10.b(min);
                            }
                            b2 = j1dVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(i1dVar8.a + j1dVar.n.a, i1dVar7.a + j1dVar.o.a, i1dVar8.b, i1dVar7.b);
                                if (j1dVar.M || i1dVar5.a >= 0.36f || t >= am.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    j1dVar.M = true;
                                    ArrayList arrayList2 = k1dVar.n;
                                    float f10 = i1dVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = i1dVar7.b;
                                    g1d g1dVar = new g1d();
                                    g1dVar.a = f10;
                                    g1dVar.b = f11;
                                    arrayList2.add(g1dVar);
                                }
                                if (j1dVar.L || i1dVar5.a >= 0.22f || t >= am.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    j1dVar.L = true;
                                    i1d i1dVar11 = j1dVar.p;
                                    i1dVar11.a(1.0f);
                                    i1dVar11.b = 0.0f;
                                    i1d i1dVar12 = k1dVar.Q;
                                    boolean z4 = j1dVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    i1dVar12.d = f8;
                                    i1dVar12.e = f9;
                                    i1dVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    i1d i1dVar13 = k1dVar.R;
                                    float f13 = i1dVar13.c;
                                    float f14 = i1dVar8.b;
                                    f7 = 1.4f;
                                    i1dVar13.c = (((f14 / k1dVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    i1d i1dVar14 = k1dVar.S;
                                    float f15 = i1dVar14.c;
                                    float f16 = i1dVar7.b;
                                    i1dVar14.c = (((f16 / k1dVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            h1d h1dVar = new h1d();
                                            float e = zr8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * am.M(180.0f)) + am.M(265.0f);
                                            h1dVar.a = f14;
                                            h1dVar.b = f16;
                                            double d2 = e;
                                            h1dVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            h1dVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            h1dVar.e = (random.nextFloat() * am.M(1.1f)) + am.M(0.8f);
                                            h1dVar.f = zr8.e(random, 0.35f, 0.7f);
                                            h1dVar.g = random.nextFloat() * 360.0f;
                                            k1dVar.T.add(h1dVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(k1dVar.R0)) {
                                        k1dVar.Y(j1dVar, false);
                                        k1dVar.R0 = null;
                                    }
                                }
                                if (j1dVar.Q || j1dVar.k.a >= 0.3f) {
                                    i1dVar2 = i1dVar;
                                } else {
                                    j1dVar.Q = true;
                                    i1dVar2 = i1dVar;
                                    i1dVar2.c -= f7;
                                    k1dVar.performHapticFeedback(3);
                                }
                                if (j1dVar.Q && f6 < 0.5f && Math.abs(i1dVar2.a - 1.0f) < 0.004f && Math.abs(i1dVar2.c) < 0.02f) {
                                    j1dVar.H = (byte) 2;
                                    i1dVar8.a(i1dVar8.b);
                                    i1dVar7.a(i1dVar7.b);
                                }
                                f2 = min;
                            } else {
                                i1d i1dVar15 = i1dVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float z5 = xz6.z(min, j1dVar.b0, j1dVar.W, 1.0f);
                                    j1dVar.W = z5;
                                    float f18 = 1.0f - z5;
                                    float f19 = 1.0f - (f18 * f18);
                                    y0d j5 = k1dVar.j(j1dVar);
                                    float l = Utilities.l(z5 / 0.5f);
                                    if (j5 != null) {
                                        f3 = z5;
                                        f17 = 1.0f;
                                        f4 = am.U1(j1dVar.c0, 1.0f, gwb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = z5;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = k1dVar.b0(j1dVar);
                                    if (b0 == null) {
                                        i1dVar15.a((f17 - f19) * j1dVar.Z);
                                        f2 = min;
                                        y0dVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        y0dVar = j5;
                                        float min2 = Math.min(am.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), j1dVar.X, j1dVar.Y) * 0.28f);
                                        i1dVar8.a(am.U1(j1dVar.X, b0.centerX(), f19));
                                        i1dVar7.a(am.U1(j1dVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        i1dVar15.a(am.U1(1.0f, f4, f19) * gwb.z(sin, 0.05f, 1.0f, am.U1(j1dVar.Z, (k1dVar.f(j1dVar) * (b0.width() / f4)) / k1dVar.V(), f19)));
                                        i1dVar5.a(sin * 0.8f);
                                        float f20 = j1dVar.a0;
                                        i1dVar4.a((k1d.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        i1dVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        k1dVar.g(j1dVar);
                                        if (y0dVar != null) {
                                            y0dVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new b1d(y0dVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (i1dVar15.a < 0.03f) {
                                            k1dVar.g(j1dVar);
                                        }
                                    }
                                    if (!j1dVar.b()) {
                                        j1dVar.R = true;
                                    } else if (j1dVar.H == 0) {
                                        j1dVar.R = false;
                                    }
                                    y = gmVar.y();
                                    if (y == null && y.l0) {
                                        z99 y2 = gmVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            j1dVar.T = true;
                                        }
                                        boolean z6 = j1dVar.S && !j1dVar.T && j1dVar.H == 2;
                                        if (j1dVar.l.b == 0.0f && !z6 && y2 != null && i3 < 2) {
                                            gmVar.x0();
                                            gmVar.v0 = false;
                                            j1dVar.S = false;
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
                            if (!j1dVar.b()) {
                            }
                            y = gmVar.y();
                            if (y == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    gmVar = gmVar2;
                    i1dVar = i1dVar6;
                    if (j1dVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = j1dVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!j1dVar.b()) {
                    }
                    y = gmVar.y();
                    if (y == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                gmVar = gmVar2;
                i1dVar = i1dVar6;
                if (j1dVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = j1dVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!j1dVar.b()) {
                }
                y = gmVar.y();
                if (y == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | k1dVar.Z(min);
            int size = k1dVar.T.size();
            while (true) {
                size--;
                arrayList = k1dVar.T;
                if (size < 0) {
                    break;
                }
                h1d h1dVar2 = (h1d) arrayList.get(size);
                h1dVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = h1dVar2.c * exp;
                h1dVar2.c = f21;
                float f22 = h1dVar2.d * exp;
                h1dVar2.d = f22;
                h1dVar2.a = (f21 * min) + h1dVar2.a;
                h1dVar2.b = (f22 * min) + h1dVar2.b;
                h1dVar2.g = (min * 90.0f) + h1dVar2.g;
                if (h1dVar2.h >= h1dVar2.f) {
                    k1dVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = k1dVar.n.size() - 1; size2 >= 0; size2--) {
                g1d g1dVar2 = (g1d) k1dVar.n.get(size2);
                float f23 = g1dVar2.c + min;
                g1dVar2.c = f23;
                if (f23 > 0.42f) {
                    k1dVar.n.remove(size2);
                }
            }
            float f24 = k1dVar.V0;
            if (f24 < 1.0f) {
                k1dVar.V0 = xz6.z(min, k1dVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                k1dVar.e();
                Z = true;
            }
            Iterator it3 = k1dVar.f.values().iterator();
            boolean z7 = false;
            while (it3.hasNext()) {
                if (((j1d) it3.next()).H == 5) {
                    z7 = true;
                }
            }
            i1d i1dVar16 = k1dVar.O;
            i1dVar16.b = ((k1dVar.n0 && k1dVar.p0 && i1dVar16.b > 0.0f) || z7 || k1dVar.g0) ? 1.0f : 0.0f;
            i1d i1dVar17 = k1dVar.P;
            boolean z8 = k1dVar.u0;
            i1dVar17.b = (z8 || z7 || k1dVar.g0) ? 1.0f : 0.0f;
            boolean z9 = k1dVar.g0;
            i1d i1dVar18 = k1dVar.d0;
            if (z9) {
                i1dVar18.a(Math.min(66.0f, (60.0f * min) + i1dVar18.a));
                i1d i1dVar19 = k1dVar.d0;
                if (i1dVar19.a >= 66.0f) {
                    k1dVar.g0 = false;
                    f = 0.0f;
                    i1dVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                i1dVar18.b = z8 ? 28.0f : 0.0f;
                b = Z | i1dVar18.b(min);
            }
            boolean b3 = b | k1dVar.O.b(min) | k1dVar.P.b(min) | k1dVar.Q.b(min) | k1dVar.R.b(min) | k1dVar.S.b(min);
            k1dVar.c.setStickerImpact(k1dVar.Q.a);
            tzc tzcVar = k1dVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, k1dVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, k1dVar.S.a));
            int i4 = tzcVar.c0;
            if (i4 == 0) {
                qg4 qg4Var = new qg4();
                float[] fArr2 = new float[8];
                qg4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                tzcVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                qg4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                tzcVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = tzcVar.d0 * max * 10.0f;
            nzc nzcVar = tzcVar.E;
            if (nzcVar.m0 != f25 || nzcVar.n0 != f26) {
                nzcVar.m0 = f25;
                nzcVar.n0 = f26;
                nzcVar.b(nzcVar.d0, nzcVar.g0);
            }
            k1dVar.b0 = k1dVar.c.getCardRotationX();
            k1dVar.c0 = k1dVar.c.getCardRotationY();
            ArrayList arrayList3 = k1dVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                y0d y0dVar2 = (y0d) obj;
                j1d j1dVar2 = (j1d) k1dVar.f.get(y0dVar2.y0.address);
                if (j1dVar2 != null) {
                    y0dVar2.k(j1dVar2.R, true, j1dVar2.H == 0 ? f : 1.0f);
                }
            }
            k1dVar.invalidate();
            k1dVar.M.invalidate();
            k1dVar.N.invalidate();
            if (b3 || !k1dVar.n.isEmpty() || k1dVar.q0) {
                k1dVar.postOnAnimation(this);
            } else {
                k1dVar.N0 = j6;
            }
        }
    }
}
