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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class o1d implements Runnable {
    public final /* synthetic */ t1d a;

    public o1d(t1d t1dVar) {
        this.a = t1dVar;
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
        r1d r1dVar;
        hm hmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        h1d h1dVar;
        float f5;
        ia9 y;
        double d;
        float f6;
        float f7;
        r1d r1dVar2;
        float f8;
        float f9;
        boolean optBoolean;
        t1d t1dVar = this.a;
        if (t1dVar.b1 || !t1dVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = t1dVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        t1dVar.N0 = uptimeMillis;
        if (t1dVar.B()) {
            Iterator it = t1dVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                s1d s1dVar = (s1d) it.next();
                long j2 = j;
                boolean z3 = s1dVar.K;
                r1d r1dVar3 = s1dVar.m;
                r1d r1dVar4 = s1dVar.i;
                String str = s1dVar.a;
                r1d r1dVar5 = s1dVar.j;
                hm hmVar2 = s1dVar.c;
                r1d r1dVar6 = s1dVar.g;
                r1d r1dVar7 = s1dVar.f;
                r1d r1dVar8 = s1dVar.e;
                r1d r1dVar9 = s1dVar.h;
                Iterator it2 = it;
                if (!z3) {
                    s1dVar.K = true;
                    String string = t1dVar.b ? null : t1dVar.e.getString(str, null);
                    if (t1dVar.c1 != null) {
                        TL_wallet.cardSticker S = t1dVar.S(str);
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
                                t1dVar.L(s1dVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            t1dVar.L(s1dVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                hmVar = hmVar2;
                                r1dVar = r1dVar6;
                                try {
                                    r1dVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    r1dVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    s1dVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * t1dVar.Z0, ((float) jSONObject.getDouble("y")) * t1dVar.a1, r1dVar9.b};
                                    r1dVar8.a(fArr[0]);
                                    r1dVar7.a(fArr[1]);
                                    r1dVar9.a(fArr[2]);
                                    s1dVar.H = (byte) 2;
                                    long j3 = t1dVar.O0 + 1;
                                    t1dVar.O0 = j3;
                                    s1dVar.I = j3;
                                    r1dVar3.a(1.0f);
                                    if (s1dVar.J == j2) {
                                        long j4 = t1dVar.S0 + 1;
                                        t1dVar.S0 = j4;
                                        s1dVar.J = j4;
                                    }
                                    if (str.equals(t1dVar.Q0)) {
                                        t1dVar.U0 = s1dVar;
                                        t1dVar.T0 = s1dVar;
                                        t1dVar.V0 = 1.0f;
                                        t1dVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (s1dVar.b()) {
                                s1dVar.a();
                            }
                            for (r1d r1dVar10 : s1dVar.s) {
                                z |= r1dVar10.b(min);
                            }
                            b2 = s1dVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(r1dVar8.a + s1dVar.n.a, r1dVar7.a + s1dVar.o.a, r1dVar8.b, r1dVar7.b);
                                if (s1dVar.M || r1dVar5.a >= 0.36f || t >= bm.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    s1dVar.M = true;
                                    ArrayList arrayList2 = t1dVar.n;
                                    float f10 = r1dVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = r1dVar7.b;
                                    p1d p1dVar = new p1d();
                                    p1dVar.a = f10;
                                    p1dVar.b = f11;
                                    arrayList2.add(p1dVar);
                                }
                                if (s1dVar.L || r1dVar5.a >= 0.22f || t >= bm.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    s1dVar.L = true;
                                    r1d r1dVar11 = s1dVar.p;
                                    r1dVar11.a(1.0f);
                                    r1dVar11.b = 0.0f;
                                    r1d r1dVar12 = t1dVar.Q;
                                    boolean z4 = s1dVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    r1dVar12.d = f8;
                                    r1dVar12.e = f9;
                                    r1dVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    r1d r1dVar13 = t1dVar.R;
                                    float f13 = r1dVar13.c;
                                    float f14 = r1dVar8.b;
                                    f7 = 1.4f;
                                    r1dVar13.c = (((f14 / t1dVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    r1d r1dVar14 = t1dVar.S;
                                    float f15 = r1dVar14.c;
                                    float f16 = r1dVar7.b;
                                    r1dVar14.c = (((f16 / t1dVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            q1d q1dVar = new q1d();
                                            float e = js8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * bm.M(180.0f)) + bm.M(265.0f);
                                            q1dVar.a = f14;
                                            q1dVar.b = f16;
                                            double d2 = e;
                                            q1dVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            q1dVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            q1dVar.e = (random.nextFloat() * bm.M(1.1f)) + bm.M(0.8f);
                                            q1dVar.f = js8.e(random, 0.35f, 0.7f);
                                            q1dVar.g = random.nextFloat() * 360.0f;
                                            t1dVar.T.add(q1dVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(t1dVar.R0)) {
                                        t1dVar.Y(s1dVar, false);
                                        t1dVar.R0 = null;
                                    }
                                }
                                if (s1dVar.Q || s1dVar.k.a >= 0.3f) {
                                    r1dVar2 = r1dVar;
                                } else {
                                    s1dVar.Q = true;
                                    r1dVar2 = r1dVar;
                                    r1dVar2.c -= f7;
                                    t1dVar.performHapticFeedback(3);
                                }
                                if (s1dVar.Q && f6 < 0.5f && Math.abs(r1dVar2.a - 1.0f) < 0.004f && Math.abs(r1dVar2.c) < 0.02f) {
                                    s1dVar.H = (byte) 2;
                                    r1dVar8.a(r1dVar8.b);
                                    r1dVar7.a(r1dVar7.b);
                                }
                                f2 = min;
                            } else {
                                r1d r1dVar15 = r1dVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float z5 = j07.z(min, s1dVar.b0, s1dVar.W, 1.0f);
                                    s1dVar.W = z5;
                                    float f18 = 1.0f - z5;
                                    float f19 = 1.0f - (f18 * f18);
                                    h1d j5 = t1dVar.j(s1dVar);
                                    float l = Utilities.l(z5 / 0.5f);
                                    if (j5 != null) {
                                        f3 = z5;
                                        f17 = 1.0f;
                                        f4 = bm.U1(s1dVar.c0, 1.0f, kwb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = z5;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = t1dVar.b0(s1dVar);
                                    if (b0 == null) {
                                        r1dVar15.a((f17 - f19) * s1dVar.Z);
                                        f2 = min;
                                        h1dVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        h1dVar = j5;
                                        float min2 = Math.min(bm.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), s1dVar.X, s1dVar.Y) * 0.28f);
                                        r1dVar8.a(bm.U1(s1dVar.X, b0.centerX(), f19));
                                        r1dVar7.a(bm.U1(s1dVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        r1dVar15.a(bm.U1(1.0f, f4, f19) * kwb.z(sin, 0.05f, 1.0f, bm.U1(s1dVar.Z, (t1dVar.f(s1dVar) * (b0.width() / f4)) / t1dVar.V(), f19)));
                                        r1dVar5.a(sin * 0.8f);
                                        float f20 = s1dVar.a0;
                                        r1dVar4.a((t1d.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        r1dVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        t1dVar.g(s1dVar);
                                        if (h1dVar != null) {
                                            h1dVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new k1d(h1dVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (r1dVar15.a < 0.03f) {
                                            t1dVar.g(s1dVar);
                                        }
                                    }
                                    if (!s1dVar.b()) {
                                        s1dVar.R = true;
                                    } else if (s1dVar.H == 0) {
                                        s1dVar.R = false;
                                    }
                                    y = hmVar.y();
                                    if (y == null && y.l0) {
                                        ia9 y2 = hmVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            s1dVar.T = true;
                                        }
                                        boolean z6 = s1dVar.S && !s1dVar.T && s1dVar.H == 2;
                                        if (s1dVar.l.b == 0.0f && !z6 && y2 != null && i3 < 2) {
                                            hmVar.x0();
                                            hmVar.v0 = false;
                                            s1dVar.S = false;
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
                            if (!s1dVar.b()) {
                            }
                            y = hmVar.y();
                            if (y == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    hmVar = hmVar2;
                    r1dVar = r1dVar6;
                    if (s1dVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = s1dVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!s1dVar.b()) {
                    }
                    y = hmVar.y();
                    if (y == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                hmVar = hmVar2;
                r1dVar = r1dVar6;
                if (s1dVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = s1dVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!s1dVar.b()) {
                }
                y = hmVar.y();
                if (y == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | t1dVar.Z(min);
            int size = t1dVar.T.size();
            while (true) {
                size--;
                arrayList = t1dVar.T;
                if (size < 0) {
                    break;
                }
                q1d q1dVar2 = (q1d) arrayList.get(size);
                q1dVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = q1dVar2.c * exp;
                q1dVar2.c = f21;
                float f22 = q1dVar2.d * exp;
                q1dVar2.d = f22;
                q1dVar2.a = (f21 * min) + q1dVar2.a;
                q1dVar2.b = (f22 * min) + q1dVar2.b;
                q1dVar2.g = (min * 90.0f) + q1dVar2.g;
                if (q1dVar2.h >= q1dVar2.f) {
                    t1dVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = t1dVar.n.size() - 1; size2 >= 0; size2--) {
                p1d p1dVar2 = (p1d) t1dVar.n.get(size2);
                float f23 = p1dVar2.c + min;
                p1dVar2.c = f23;
                if (f23 > 0.42f) {
                    t1dVar.n.remove(size2);
                }
            }
            float f24 = t1dVar.V0;
            if (f24 < 1.0f) {
                t1dVar.V0 = j07.z(min, t1dVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                t1dVar.e();
                Z = true;
            }
            Iterator it3 = t1dVar.f.values().iterator();
            boolean z7 = false;
            while (it3.hasNext()) {
                if (((s1d) it3.next()).H == 5) {
                    z7 = true;
                }
            }
            r1d r1dVar16 = t1dVar.O;
            r1dVar16.b = ((t1dVar.n0 && t1dVar.p0 && r1dVar16.b > 0.0f) || z7 || t1dVar.g0) ? 1.0f : 0.0f;
            r1d r1dVar17 = t1dVar.P;
            boolean z8 = t1dVar.u0;
            r1dVar17.b = (z8 || z7 || t1dVar.g0) ? 1.0f : 0.0f;
            boolean z9 = t1dVar.g0;
            r1d r1dVar18 = t1dVar.d0;
            if (z9) {
                r1dVar18.a(Math.min(66.0f, (60.0f * min) + r1dVar18.a));
                r1d r1dVar19 = t1dVar.d0;
                if (r1dVar19.a >= 66.0f) {
                    t1dVar.g0 = false;
                    f = 0.0f;
                    r1dVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                r1dVar18.b = z8 ? 28.0f : 0.0f;
                b = Z | r1dVar18.b(min);
            }
            boolean b3 = b | t1dVar.O.b(min) | t1dVar.P.b(min) | t1dVar.Q.b(min) | t1dVar.R.b(min) | t1dVar.S.b(min);
            t1dVar.c.setStickerImpact(t1dVar.Q.a);
            b0d b0dVar = t1dVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, t1dVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, t1dVar.S.a));
            int i4 = b0dVar.c0;
            if (i4 == 0) {
                rg4 rg4Var = new rg4();
                float[] fArr2 = new float[8];
                rg4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                b0dVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                rg4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                b0dVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = b0dVar.d0 * max * 10.0f;
            vzc vzcVar = b0dVar.E;
            if (vzcVar.m0 != f25 || vzcVar.n0 != f26) {
                vzcVar.m0 = f25;
                vzcVar.n0 = f26;
                vzcVar.b(vzcVar.d0, vzcVar.g0);
            }
            t1dVar.b0 = t1dVar.c.getCardRotationX();
            t1dVar.c0 = t1dVar.c.getCardRotationY();
            ArrayList arrayList3 = t1dVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                h1d h1dVar2 = (h1d) obj;
                s1d s1dVar2 = (s1d) t1dVar.f.get(h1dVar2.y0.address);
                if (s1dVar2 != null) {
                    h1dVar2.k(s1dVar2.R, true, s1dVar2.H == 0 ? f : 1.0f);
                }
            }
            t1dVar.invalidate();
            t1dVar.M.invalidate();
            t1dVar.N.invalidate();
            if (b3 || !t1dVar.n.isEmpty() || t1dVar.q0) {
                t1dVar.postOnAnimation(this);
            } else {
                t1dVar.N0 = j6;
            }
        }
    }
}
