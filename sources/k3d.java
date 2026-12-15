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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class k3d implements Runnable {
    public final /* synthetic */ p3d a;

    public k3d(p3d p3dVar) {
        this.a = p3dVar;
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
        n3d n3dVar;
        hm hmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        d3d d3dVar;
        float f5;
        eb9 y;
        double d;
        float f6;
        float f7;
        n3d n3dVar2;
        float f8;
        float f9;
        boolean optBoolean;
        p3d p3dVar = this.a;
        if (p3dVar.b1 || !p3dVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = p3dVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        p3dVar.N0 = uptimeMillis;
        if (p3dVar.B()) {
            Iterator it = p3dVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                o3d o3dVar = (o3d) it.next();
                long j2 = j;
                boolean z3 = o3dVar.K;
                n3d n3dVar3 = o3dVar.m;
                n3d n3dVar4 = o3dVar.i;
                String str = o3dVar.a;
                n3d n3dVar5 = o3dVar.j;
                hm hmVar2 = o3dVar.c;
                n3d n3dVar6 = o3dVar.g;
                n3d n3dVar7 = o3dVar.f;
                n3d n3dVar8 = o3dVar.e;
                n3d n3dVar9 = o3dVar.h;
                Iterator it2 = it;
                if (!z3) {
                    o3dVar.K = true;
                    String string = p3dVar.b ? null : p3dVar.e.getString(str, null);
                    if (p3dVar.c1 != null) {
                        TL_wallet.cardSticker S = p3dVar.S(str);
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
                                p3dVar.L(o3dVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            p3dVar.L(o3dVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                hmVar = hmVar2;
                                n3dVar = n3dVar6;
                                try {
                                    n3dVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    n3dVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    o3dVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * p3dVar.Z0, ((float) jSONObject.getDouble("y")) * p3dVar.a1, n3dVar9.b};
                                    n3dVar8.a(fArr[0]);
                                    n3dVar7.a(fArr[1]);
                                    n3dVar9.a(fArr[2]);
                                    o3dVar.H = (byte) 2;
                                    long j3 = p3dVar.O0 + 1;
                                    p3dVar.O0 = j3;
                                    o3dVar.I = j3;
                                    n3dVar3.a(1.0f);
                                    if (o3dVar.J == j2) {
                                        long j4 = p3dVar.S0 + 1;
                                        p3dVar.S0 = j4;
                                        o3dVar.J = j4;
                                    }
                                    if (str.equals(p3dVar.Q0)) {
                                        p3dVar.U0 = o3dVar;
                                        p3dVar.T0 = o3dVar;
                                        p3dVar.V0 = 1.0f;
                                        p3dVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (o3dVar.b()) {
                                o3dVar.a();
                            }
                            for (n3d n3dVar10 : o3dVar.s) {
                                z |= n3dVar10.b(min);
                            }
                            b2 = o3dVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(n3dVar8.a + o3dVar.n.a, n3dVar7.a + o3dVar.o.a, n3dVar8.b, n3dVar7.b);
                                if (o3dVar.M || n3dVar5.a >= 0.36f || t >= bm.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    o3dVar.M = true;
                                    ArrayList arrayList2 = p3dVar.n;
                                    float f10 = n3dVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = n3dVar7.b;
                                    l3d l3dVar = new l3d();
                                    l3dVar.a = f10;
                                    l3dVar.b = f11;
                                    arrayList2.add(l3dVar);
                                }
                                if (o3dVar.L || n3dVar5.a >= 0.22f || t >= bm.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    o3dVar.L = true;
                                    n3d n3dVar11 = o3dVar.p;
                                    n3dVar11.a(1.0f);
                                    n3dVar11.b = 0.0f;
                                    n3d n3dVar12 = p3dVar.Q;
                                    boolean z4 = o3dVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    n3dVar12.d = f8;
                                    n3dVar12.e = f9;
                                    n3dVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    n3d n3dVar13 = p3dVar.R;
                                    float f13 = n3dVar13.c;
                                    float f14 = n3dVar8.b;
                                    f7 = 1.4f;
                                    n3dVar13.c = (((f14 / p3dVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    n3d n3dVar14 = p3dVar.S;
                                    float f15 = n3dVar14.c;
                                    float f16 = n3dVar7.b;
                                    n3dVar14.c = (((f16 / p3dVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            m3d m3dVar = new m3d();
                                            float e = dt8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * bm.M(180.0f)) + bm.M(265.0f);
                                            m3dVar.a = f14;
                                            m3dVar.b = f16;
                                            double d2 = e;
                                            m3dVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            m3dVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            m3dVar.e = (random.nextFloat() * bm.M(1.1f)) + bm.M(0.8f);
                                            m3dVar.f = dt8.e(random, 0.35f, 0.7f);
                                            m3dVar.g = random.nextFloat() * 360.0f;
                                            p3dVar.T.add(m3dVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(p3dVar.R0)) {
                                        p3dVar.Y(o3dVar, false);
                                        p3dVar.R0 = null;
                                    }
                                }
                                if (o3dVar.Q || o3dVar.k.a >= 0.3f) {
                                    n3dVar2 = n3dVar;
                                } else {
                                    o3dVar.Q = true;
                                    n3dVar2 = n3dVar;
                                    n3dVar2.c -= f7;
                                    p3dVar.performHapticFeedback(3);
                                }
                                if (o3dVar.Q && f6 < 0.5f && Math.abs(n3dVar2.a - 1.0f) < 0.004f && Math.abs(n3dVar2.c) < 0.02f) {
                                    o3dVar.H = (byte) 2;
                                    n3dVar8.a(n3dVar8.b);
                                    n3dVar7.a(n3dVar7.b);
                                }
                                f2 = min;
                            } else {
                                n3d n3dVar15 = n3dVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float w = e37.w(min, o3dVar.b0, o3dVar.W, 1.0f);
                                    o3dVar.W = w;
                                    float f18 = 1.0f - w;
                                    float f19 = 1.0f - (f18 * f18);
                                    d3d j5 = p3dVar.j(o3dVar);
                                    float l = Utilities.l(w / 0.5f);
                                    if (j5 != null) {
                                        f3 = w;
                                        f17 = 1.0f;
                                        f4 = bm.U1(o3dVar.c0, 1.0f, l4c.z(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = w;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = p3dVar.b0(o3dVar);
                                    if (b0 == null) {
                                        n3dVar15.a((f17 - f19) * o3dVar.Z);
                                        f2 = min;
                                        d3dVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        d3dVar = j5;
                                        float min2 = Math.min(bm.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), o3dVar.X, o3dVar.Y) * 0.28f);
                                        n3dVar8.a(bm.U1(o3dVar.X, b0.centerX(), f19));
                                        n3dVar7.a(bm.U1(o3dVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        n3dVar15.a(bm.U1(1.0f, f4, f19) * l4c.f(sin, 0.05f, 1.0f, bm.U1(o3dVar.Z, (p3dVar.f(o3dVar) * (b0.width() / f4)) / p3dVar.V(), f19)));
                                        n3dVar5.a(sin * 0.8f);
                                        float f20 = o3dVar.a0;
                                        n3dVar4.a((p3d.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        n3dVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        p3dVar.g(o3dVar);
                                        if (d3dVar != null) {
                                            d3dVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new g3d(d3dVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (n3dVar15.a < 0.03f) {
                                            p3dVar.g(o3dVar);
                                        }
                                    }
                                    if (!o3dVar.b()) {
                                        o3dVar.R = true;
                                    } else if (o3dVar.H == 0) {
                                        o3dVar.R = false;
                                    }
                                    y = hmVar.y();
                                    if (y == null && y.l0) {
                                        eb9 y2 = hmVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            o3dVar.T = true;
                                        }
                                        boolean z5 = o3dVar.S && !o3dVar.T && o3dVar.H == 2;
                                        if (o3dVar.l.b == 0.0f && !z5 && y2 != null && i3 < 2) {
                                            hmVar.x0();
                                            hmVar.v0 = false;
                                            o3dVar.S = false;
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
                            if (!o3dVar.b()) {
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
                    n3dVar = n3dVar6;
                    if (o3dVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = o3dVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!o3dVar.b()) {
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
                n3dVar = n3dVar6;
                if (o3dVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = o3dVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!o3dVar.b()) {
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
            boolean Z = z2 | p3dVar.Z(min);
            int size = p3dVar.T.size();
            while (true) {
                size--;
                arrayList = p3dVar.T;
                if (size < 0) {
                    break;
                }
                m3d m3dVar2 = (m3d) arrayList.get(size);
                m3dVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = m3dVar2.c * exp;
                m3dVar2.c = f21;
                float f22 = m3dVar2.d * exp;
                m3dVar2.d = f22;
                m3dVar2.a = (f21 * min) + m3dVar2.a;
                m3dVar2.b = (f22 * min) + m3dVar2.b;
                m3dVar2.g = (min * 90.0f) + m3dVar2.g;
                if (m3dVar2.h >= m3dVar2.f) {
                    p3dVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = p3dVar.n.size() - 1; size2 >= 0; size2--) {
                l3d l3dVar2 = (l3d) p3dVar.n.get(size2);
                float f23 = l3dVar2.c + min;
                l3dVar2.c = f23;
                if (f23 > 0.42f) {
                    p3dVar.n.remove(size2);
                }
            }
            float f24 = p3dVar.V0;
            if (f24 < 1.0f) {
                p3dVar.V0 = e37.w(min, p3dVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                p3dVar.e();
                Z = true;
            }
            Iterator it3 = p3dVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((o3d) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            n3d n3dVar16 = p3dVar.O;
            n3dVar16.b = ((p3dVar.n0 && p3dVar.p0 && n3dVar16.b > 0.0f) || z6 || p3dVar.g0) ? 1.0f : 0.0f;
            n3d n3dVar17 = p3dVar.P;
            boolean z7 = p3dVar.u0;
            n3dVar17.b = (z7 || z6 || p3dVar.g0) ? 1.0f : 0.0f;
            boolean z8 = p3dVar.g0;
            n3d n3dVar18 = p3dVar.d0;
            if (z8) {
                n3dVar18.a(Math.min(66.0f, (60.0f * min) + n3dVar18.a));
                n3d n3dVar19 = p3dVar.d0;
                if (n3dVar19.a >= 66.0f) {
                    p3dVar.g0 = false;
                    f = 0.0f;
                    n3dVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                n3dVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | n3dVar18.b(min);
            }
            boolean b3 = b | p3dVar.O.b(min) | p3dVar.P.b(min) | p3dVar.Q.b(min) | p3dVar.R.b(min) | p3dVar.S.b(min);
            p3dVar.c.setStickerImpact(p3dVar.Q.a);
            w1d w1dVar = p3dVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, p3dVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, p3dVar.S.a));
            int i4 = w1dVar.c0;
            if (i4 == 0) {
                hh4 hh4Var = new hh4();
                float[] fArr2 = new float[8];
                hh4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                w1dVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                hh4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                w1dVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = w1dVar.d0 * max * 10.0f;
            q1d q1dVar = w1dVar.E;
            if (q1dVar.m0 != f25 || q1dVar.n0 != f26) {
                q1dVar.m0 = f25;
                q1dVar.n0 = f26;
                q1dVar.b(q1dVar.d0, q1dVar.g0);
            }
            p3dVar.b0 = p3dVar.c.getCardRotationX();
            p3dVar.c0 = p3dVar.c.getCardRotationY();
            ArrayList arrayList3 = p3dVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                d3d d3dVar2 = (d3d) obj;
                o3d o3dVar2 = (o3d) p3dVar.f.get(d3dVar2.y0.address);
                if (o3dVar2 != null) {
                    d3dVar2.k(o3dVar2.R, true, o3dVar2.H == 0 ? f : 1.0f);
                }
            }
            p3dVar.invalidate();
            p3dVar.M.invalidate();
            p3dVar.N.invalidate();
            if (b3 || !p3dVar.n.isEmpty() || p3dVar.q0) {
                p3dVar.postOnAnimation(this);
            } else {
                p3dVar.N0 = j6;
            }
        }
    }
}
