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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class v0d implements Runnable {
    public final /* synthetic */ a1d a;

    public v0d(a1d a1dVar) {
        this.a = a1dVar;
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
        y0d y0dVar;
        am amVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        o0d o0dVar;
        float f5;
        d99 y;
        double d;
        float f6;
        float f7;
        y0d y0dVar2;
        float f8;
        float f9;
        boolean optBoolean;
        a1d a1dVar = this.a;
        if (a1dVar.b1 || !a1dVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = a1dVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        a1dVar.N0 = uptimeMillis;
        if (a1dVar.B()) {
            Iterator it = a1dVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                z0d z0dVar = (z0d) it.next();
                long j2 = j;
                boolean z3 = z0dVar.K;
                y0d y0dVar3 = z0dVar.m;
                y0d y0dVar4 = z0dVar.i;
                String str = z0dVar.a;
                y0d y0dVar5 = z0dVar.j;
                am amVar2 = z0dVar.c;
                y0d y0dVar6 = z0dVar.g;
                y0d y0dVar7 = z0dVar.f;
                y0d y0dVar8 = z0dVar.e;
                y0d y0dVar9 = z0dVar.h;
                Iterator it2 = it;
                if (!z3) {
                    z0dVar.K = true;
                    String string = a1dVar.b ? null : a1dVar.e.getString(str, null);
                    if (a1dVar.c1 != null) {
                        TL_wallet.cardSticker S = a1dVar.S(str);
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
                                a1dVar.L(z0dVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            a1dVar.L(z0dVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                amVar = amVar2;
                                y0dVar = y0dVar6;
                                try {
                                    y0dVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    y0dVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    z0dVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * a1dVar.Z0, ((float) jSONObject.getDouble("y")) * a1dVar.a1, y0dVar9.b};
                                    y0dVar8.a(fArr[0]);
                                    y0dVar7.a(fArr[1]);
                                    y0dVar9.a(fArr[2]);
                                    z0dVar.H = (byte) 2;
                                    long j3 = a1dVar.O0 + 1;
                                    a1dVar.O0 = j3;
                                    z0dVar.I = j3;
                                    y0dVar3.a(1.0f);
                                    if (z0dVar.J == j2) {
                                        long j4 = a1dVar.S0 + 1;
                                        a1dVar.S0 = j4;
                                        z0dVar.J = j4;
                                    }
                                    if (str.equals(a1dVar.Q0)) {
                                        a1dVar.U0 = z0dVar;
                                        a1dVar.T0 = z0dVar;
                                        a1dVar.V0 = 1.0f;
                                        a1dVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (z0dVar.b()) {
                                z0dVar.a();
                            }
                            for (y0d y0dVar10 : z0dVar.s) {
                                z |= y0dVar10.b(min);
                            }
                            b2 = z0dVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(y0dVar8.a + z0dVar.n.a, y0dVar7.a + z0dVar.o.a, y0dVar8.b, y0dVar7.b);
                                if (z0dVar.M || y0dVar5.a >= 0.36f || t >= ul.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    z0dVar.M = true;
                                    ArrayList arrayList2 = a1dVar.n;
                                    float f10 = y0dVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = y0dVar7.b;
                                    w0d w0dVar = new w0d();
                                    w0dVar.a = f10;
                                    w0dVar.b = f11;
                                    arrayList2.add(w0dVar);
                                }
                                if (z0dVar.L || y0dVar5.a >= 0.22f || t >= ul.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    z0dVar.L = true;
                                    y0d y0dVar11 = z0dVar.p;
                                    y0dVar11.a(1.0f);
                                    y0dVar11.b = 0.0f;
                                    y0d y0dVar12 = a1dVar.Q;
                                    boolean z4 = z0dVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    y0dVar12.d = f8;
                                    y0dVar12.e = f9;
                                    y0dVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    y0d y0dVar13 = a1dVar.R;
                                    float f13 = y0dVar13.c;
                                    float f14 = y0dVar8.b;
                                    f7 = 1.4f;
                                    y0dVar13.c = (((f14 / a1dVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    y0d y0dVar14 = a1dVar.S;
                                    float f15 = y0dVar14.c;
                                    float f16 = y0dVar7.b;
                                    y0dVar14.c = (((f16 / a1dVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            x0d x0dVar = new x0d();
                                            float e = er8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * ul.M(180.0f)) + ul.M(265.0f);
                                            x0dVar.a = f14;
                                            x0dVar.b = f16;
                                            double d2 = e;
                                            x0dVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            x0dVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            x0dVar.e = (random.nextFloat() * ul.M(1.1f)) + ul.M(0.8f);
                                            x0dVar.f = er8.e(random, 0.35f, 0.7f);
                                            x0dVar.g = random.nextFloat() * 360.0f;
                                            a1dVar.T.add(x0dVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(a1dVar.R0)) {
                                        a1dVar.Y(z0dVar, false);
                                        a1dVar.R0 = null;
                                    }
                                }
                                if (z0dVar.Q || z0dVar.k.a >= 0.3f) {
                                    y0dVar2 = y0dVar;
                                } else {
                                    z0dVar.Q = true;
                                    y0dVar2 = y0dVar;
                                    y0dVar2.c -= f7;
                                    a1dVar.performHapticFeedback(3);
                                }
                                if (z0dVar.Q && f6 < 0.5f && Math.abs(y0dVar2.a - 1.0f) < 0.004f && Math.abs(y0dVar2.c) < 0.02f) {
                                    z0dVar.H = (byte) 2;
                                    y0dVar8.a(y0dVar8.b);
                                    y0dVar7.a(y0dVar7.b);
                                }
                                f2 = min;
                            } else {
                                y0d y0dVar15 = y0dVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float z5 = ez6.z(min, z0dVar.b0, z0dVar.W, 1.0f);
                                    z0dVar.W = z5;
                                    float f18 = 1.0f - z5;
                                    float f19 = 1.0f - (f18 * f18);
                                    o0d j5 = a1dVar.j(z0dVar);
                                    float l = Utilities.l(z5 / 0.5f);
                                    if (j5 != null) {
                                        f3 = z5;
                                        f17 = 1.0f;
                                        f4 = ul.T1(z0dVar.c0, 1.0f, pvb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = z5;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = a1dVar.b0(z0dVar);
                                    if (b0 == null) {
                                        y0dVar15.a((f17 - f19) * z0dVar.Z);
                                        f2 = min;
                                        o0dVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        o0dVar = j5;
                                        float min2 = Math.min(ul.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), z0dVar.X, z0dVar.Y) * 0.28f);
                                        y0dVar8.a(ul.T1(z0dVar.X, b0.centerX(), f19));
                                        y0dVar7.a(ul.T1(z0dVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        y0dVar15.a(ul.T1(1.0f, f4, f19) * pvb.z(sin, 0.05f, 1.0f, ul.T1(z0dVar.Z, (a1dVar.f(z0dVar) * (b0.width() / f4)) / a1dVar.V(), f19)));
                                        y0dVar5.a(sin * 0.8f);
                                        float f20 = z0dVar.a0;
                                        y0dVar4.a((a1d.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        y0dVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        a1dVar.g(z0dVar);
                                        if (o0dVar != null) {
                                            o0dVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new r0d(o0dVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (y0dVar15.a < 0.03f) {
                                            a1dVar.g(z0dVar);
                                        }
                                    }
                                    if (!z0dVar.b()) {
                                        z0dVar.R = true;
                                    } else if (z0dVar.H == 0) {
                                        z0dVar.R = false;
                                    }
                                    y = amVar.y();
                                    if (y == null && y.l0) {
                                        d99 y2 = amVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            z0dVar.T = true;
                                        }
                                        boolean z6 = z0dVar.S && !z0dVar.T && z0dVar.H == 2;
                                        if (z0dVar.l.b == 0.0f && !z6 && y2 != null && i3 < 2) {
                                            amVar.x0();
                                            amVar.v0 = false;
                                            z0dVar.S = false;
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
                            if (!z0dVar.b()) {
                            }
                            y = amVar.y();
                            if (y == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    amVar = amVar2;
                    y0dVar = y0dVar6;
                    if (z0dVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = z0dVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!z0dVar.b()) {
                    }
                    y = amVar.y();
                    if (y == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                amVar = amVar2;
                y0dVar = y0dVar6;
                if (z0dVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = z0dVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!z0dVar.b()) {
                }
                y = amVar.y();
                if (y == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | a1dVar.Z(min);
            int size = a1dVar.T.size();
            while (true) {
                size--;
                arrayList = a1dVar.T;
                if (size < 0) {
                    break;
                }
                x0d x0dVar2 = (x0d) arrayList.get(size);
                x0dVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = x0dVar2.c * exp;
                x0dVar2.c = f21;
                float f22 = x0dVar2.d * exp;
                x0dVar2.d = f22;
                x0dVar2.a = (f21 * min) + x0dVar2.a;
                x0dVar2.b = (f22 * min) + x0dVar2.b;
                x0dVar2.g = (min * 90.0f) + x0dVar2.g;
                if (x0dVar2.h >= x0dVar2.f) {
                    a1dVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = a1dVar.n.size() - 1; size2 >= 0; size2--) {
                w0d w0dVar2 = (w0d) a1dVar.n.get(size2);
                float f23 = w0dVar2.c + min;
                w0dVar2.c = f23;
                if (f23 > 0.42f) {
                    a1dVar.n.remove(size2);
                }
            }
            float f24 = a1dVar.V0;
            if (f24 < 1.0f) {
                a1dVar.V0 = ez6.z(min, a1dVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                a1dVar.e();
                Z = true;
            }
            Iterator it3 = a1dVar.f.values().iterator();
            boolean z7 = false;
            while (it3.hasNext()) {
                if (((z0d) it3.next()).H == 5) {
                    z7 = true;
                }
            }
            y0d y0dVar16 = a1dVar.O;
            y0dVar16.b = ((a1dVar.n0 && a1dVar.p0 && y0dVar16.b > 0.0f) || z7 || a1dVar.g0) ? 1.0f : 0.0f;
            y0d y0dVar17 = a1dVar.P;
            boolean z8 = a1dVar.u0;
            y0dVar17.b = (z8 || z7 || a1dVar.g0) ? 1.0f : 0.0f;
            boolean z9 = a1dVar.g0;
            y0d y0dVar18 = a1dVar.d0;
            if (z9) {
                y0dVar18.a(Math.min(66.0f, (60.0f * min) + y0dVar18.a));
                y0d y0dVar19 = a1dVar.d0;
                if (y0dVar19.a >= 66.0f) {
                    a1dVar.g0 = false;
                    f = 0.0f;
                    y0dVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                y0dVar18.b = z8 ? 28.0f : 0.0f;
                b = Z | y0dVar18.b(min);
            }
            boolean b3 = b | a1dVar.O.b(min) | a1dVar.P.b(min) | a1dVar.Q.b(min) | a1dVar.R.b(min) | a1dVar.S.b(min);
            a1dVar.c.setStickerImpact(a1dVar.Q.a);
            jzc jzcVar = a1dVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, a1dVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, a1dVar.S.a));
            int i4 = jzcVar.c0;
            if (i4 == 0) {
                ng4 ng4Var = new ng4();
                float[] fArr2 = new float[8];
                ng4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                jzcVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                ng4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                jzcVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = jzcVar.d0 * max * 10.0f;
            dzc dzcVar = jzcVar.E;
            if (dzcVar.m0 != f25 || dzcVar.n0 != f26) {
                dzcVar.m0 = f25;
                dzcVar.n0 = f26;
                dzcVar.b(dzcVar.d0, dzcVar.g0);
            }
            a1dVar.b0 = a1dVar.c.getCardRotationX();
            a1dVar.c0 = a1dVar.c.getCardRotationY();
            ArrayList arrayList3 = a1dVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                o0d o0dVar2 = (o0d) obj;
                z0d z0dVar2 = (z0d) a1dVar.f.get(o0dVar2.y0.address);
                if (z0dVar2 != null) {
                    o0dVar2.k(z0dVar2.R, true, z0dVar2.H == 0 ? f : 1.0f);
                }
            }
            a1dVar.invalidate();
            a1dVar.M.invalidate();
            a1dVar.N.invalidate();
            if (b3 || !a1dVar.n.isEmpty() || a1dVar.q0) {
                a1dVar.postOnAnimation(this);
            } else {
                a1dVar.N0 = j6;
            }
        }
    }
}
