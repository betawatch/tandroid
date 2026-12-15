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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class i3d implements Runnable {
    public final /* synthetic */ n3d a;

    public i3d(n3d n3dVar) {
        this.a = n3dVar;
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
        l3d l3dVar;
        hm hmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        b3d b3dVar;
        float f5;
        db9 y;
        double d;
        float f6;
        float f7;
        l3d l3dVar2;
        float f8;
        float f9;
        boolean optBoolean;
        n3d n3dVar = this.a;
        if (n3dVar.b1 || !n3dVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = n3dVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        n3dVar.N0 = uptimeMillis;
        if (n3dVar.B()) {
            Iterator it = n3dVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                m3d m3dVar = (m3d) it.next();
                long j2 = j;
                boolean z3 = m3dVar.K;
                l3d l3dVar3 = m3dVar.m;
                l3d l3dVar4 = m3dVar.i;
                String str = m3dVar.a;
                l3d l3dVar5 = m3dVar.j;
                hm hmVar2 = m3dVar.c;
                l3d l3dVar6 = m3dVar.g;
                l3d l3dVar7 = m3dVar.f;
                l3d l3dVar8 = m3dVar.e;
                l3d l3dVar9 = m3dVar.h;
                Iterator it2 = it;
                if (!z3) {
                    m3dVar.K = true;
                    String string = n3dVar.b ? null : n3dVar.e.getString(str, null);
                    if (n3dVar.c1 != null) {
                        TL_wallet.cardSticker S = n3dVar.S(str);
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
                                n3dVar.L(m3dVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            n3dVar.L(m3dVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                hmVar = hmVar2;
                                l3dVar = l3dVar6;
                                try {
                                    l3dVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    l3dVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    m3dVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * n3dVar.Z0, ((float) jSONObject.getDouble("y")) * n3dVar.a1, l3dVar9.b};
                                    l3dVar8.a(fArr[0]);
                                    l3dVar7.a(fArr[1]);
                                    l3dVar9.a(fArr[2]);
                                    m3dVar.H = (byte) 2;
                                    long j3 = n3dVar.O0 + 1;
                                    n3dVar.O0 = j3;
                                    m3dVar.I = j3;
                                    l3dVar3.a(1.0f);
                                    if (m3dVar.J == j2) {
                                        long j4 = n3dVar.S0 + 1;
                                        n3dVar.S0 = j4;
                                        m3dVar.J = j4;
                                    }
                                    if (str.equals(n3dVar.Q0)) {
                                        n3dVar.U0 = m3dVar;
                                        n3dVar.T0 = m3dVar;
                                        n3dVar.V0 = 1.0f;
                                        n3dVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (m3dVar.b()) {
                                m3dVar.a();
                            }
                            for (l3d l3dVar10 : m3dVar.s) {
                                z |= l3dVar10.b(min);
                            }
                            b2 = m3dVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(l3dVar8.a + m3dVar.n.a, l3dVar7.a + m3dVar.o.a, l3dVar8.b, l3dVar7.b);
                                if (m3dVar.M || l3dVar5.a >= 0.36f || t >= bm.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    m3dVar.M = true;
                                    ArrayList arrayList2 = n3dVar.n;
                                    float f10 = l3dVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = l3dVar7.b;
                                    j3d j3dVar = new j3d();
                                    j3dVar.a = f10;
                                    j3dVar.b = f11;
                                    arrayList2.add(j3dVar);
                                }
                                if (m3dVar.L || l3dVar5.a >= 0.22f || t >= bm.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    m3dVar.L = true;
                                    l3d l3dVar11 = m3dVar.p;
                                    l3dVar11.a(1.0f);
                                    l3dVar11.b = 0.0f;
                                    l3d l3dVar12 = n3dVar.Q;
                                    boolean z4 = m3dVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    l3dVar12.d = f8;
                                    l3dVar12.e = f9;
                                    l3dVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    l3d l3dVar13 = n3dVar.R;
                                    float f13 = l3dVar13.c;
                                    float f14 = l3dVar8.b;
                                    f7 = 1.4f;
                                    l3dVar13.c = (((f14 / n3dVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    l3d l3dVar14 = n3dVar.S;
                                    float f15 = l3dVar14.c;
                                    float f16 = l3dVar7.b;
                                    l3dVar14.c = (((f16 / n3dVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            k3d k3dVar = new k3d();
                                            float e = ct8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * bm.M(180.0f)) + bm.M(265.0f);
                                            k3dVar.a = f14;
                                            k3dVar.b = f16;
                                            double d2 = e;
                                            k3dVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            k3dVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            k3dVar.e = (random.nextFloat() * bm.M(1.1f)) + bm.M(0.8f);
                                            k3dVar.f = ct8.e(random, 0.35f, 0.7f);
                                            k3dVar.g = random.nextFloat() * 360.0f;
                                            n3dVar.T.add(k3dVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(n3dVar.R0)) {
                                        n3dVar.Y(m3dVar, false);
                                        n3dVar.R0 = null;
                                    }
                                }
                                if (m3dVar.Q || m3dVar.k.a >= 0.3f) {
                                    l3dVar2 = l3dVar;
                                } else {
                                    m3dVar.Q = true;
                                    l3dVar2 = l3dVar;
                                    l3dVar2.c -= f7;
                                    n3dVar.performHapticFeedback(3);
                                }
                                if (m3dVar.Q && f6 < 0.5f && Math.abs(l3dVar2.a - 1.0f) < 0.004f && Math.abs(l3dVar2.c) < 0.02f) {
                                    m3dVar.H = (byte) 2;
                                    l3dVar8.a(l3dVar8.b);
                                    l3dVar7.a(l3dVar7.b);
                                }
                                f2 = min;
                            } else {
                                l3d l3dVar15 = l3dVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float w = d37.w(min, m3dVar.b0, m3dVar.W, 1.0f);
                                    m3dVar.W = w;
                                    float f18 = 1.0f - w;
                                    float f19 = 1.0f - (f18 * f18);
                                    b3d j5 = n3dVar.j(m3dVar);
                                    float l = Utilities.l(w / 0.5f);
                                    if (j5 != null) {
                                        f3 = w;
                                        f17 = 1.0f;
                                        f4 = bm.U1(m3dVar.c0, 1.0f, j4c.z(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = w;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = n3dVar.b0(m3dVar);
                                    if (b0 == null) {
                                        l3dVar15.a((f17 - f19) * m3dVar.Z);
                                        f2 = min;
                                        b3dVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        b3dVar = j5;
                                        float min2 = Math.min(bm.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), m3dVar.X, m3dVar.Y) * 0.28f);
                                        l3dVar8.a(bm.U1(m3dVar.X, b0.centerX(), f19));
                                        l3dVar7.a(bm.U1(m3dVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        l3dVar15.a(bm.U1(1.0f, f4, f19) * j4c.f(sin, 0.05f, 1.0f, bm.U1(m3dVar.Z, (n3dVar.f(m3dVar) * (b0.width() / f4)) / n3dVar.V(), f19)));
                                        l3dVar5.a(sin * 0.8f);
                                        float f20 = m3dVar.a0;
                                        l3dVar4.a((n3d.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        l3dVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        n3dVar.g(m3dVar);
                                        if (b3dVar != null) {
                                            b3dVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new e3d(b3dVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (l3dVar15.a < 0.03f) {
                                            n3dVar.g(m3dVar);
                                        }
                                    }
                                    if (!m3dVar.b()) {
                                        m3dVar.R = true;
                                    } else if (m3dVar.H == 0) {
                                        m3dVar.R = false;
                                    }
                                    y = hmVar.y();
                                    if (y == null && y.l0) {
                                        db9 y2 = hmVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            m3dVar.T = true;
                                        }
                                        boolean z5 = m3dVar.S && !m3dVar.T && m3dVar.H == 2;
                                        if (m3dVar.l.b == 0.0f && !z5 && y2 != null && i3 < 2) {
                                            hmVar.x0();
                                            hmVar.v0 = false;
                                            m3dVar.S = false;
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
                            if (!m3dVar.b()) {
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
                    l3dVar = l3dVar6;
                    if (m3dVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = m3dVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!m3dVar.b()) {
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
                l3dVar = l3dVar6;
                if (m3dVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = m3dVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!m3dVar.b()) {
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
            boolean Z = z2 | n3dVar.Z(min);
            int size = n3dVar.T.size();
            while (true) {
                size--;
                arrayList = n3dVar.T;
                if (size < 0) {
                    break;
                }
                k3d k3dVar2 = (k3d) arrayList.get(size);
                k3dVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = k3dVar2.c * exp;
                k3dVar2.c = f21;
                float f22 = k3dVar2.d * exp;
                k3dVar2.d = f22;
                k3dVar2.a = (f21 * min) + k3dVar2.a;
                k3dVar2.b = (f22 * min) + k3dVar2.b;
                k3dVar2.g = (min * 90.0f) + k3dVar2.g;
                if (k3dVar2.h >= k3dVar2.f) {
                    n3dVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = n3dVar.n.size() - 1; size2 >= 0; size2--) {
                j3d j3dVar2 = (j3d) n3dVar.n.get(size2);
                float f23 = j3dVar2.c + min;
                j3dVar2.c = f23;
                if (f23 > 0.42f) {
                    n3dVar.n.remove(size2);
                }
            }
            float f24 = n3dVar.V0;
            if (f24 < 1.0f) {
                n3dVar.V0 = d37.w(min, n3dVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                n3dVar.e();
                Z = true;
            }
            Iterator it3 = n3dVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((m3d) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            l3d l3dVar16 = n3dVar.O;
            l3dVar16.b = ((n3dVar.n0 && n3dVar.p0 && l3dVar16.b > 0.0f) || z6 || n3dVar.g0) ? 1.0f : 0.0f;
            l3d l3dVar17 = n3dVar.P;
            boolean z7 = n3dVar.u0;
            l3dVar17.b = (z7 || z6 || n3dVar.g0) ? 1.0f : 0.0f;
            boolean z8 = n3dVar.g0;
            l3d l3dVar18 = n3dVar.d0;
            if (z8) {
                l3dVar18.a(Math.min(66.0f, (60.0f * min) + l3dVar18.a));
                l3d l3dVar19 = n3dVar.d0;
                if (l3dVar19.a >= 66.0f) {
                    n3dVar.g0 = false;
                    f = 0.0f;
                    l3dVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                l3dVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | l3dVar18.b(min);
            }
            boolean b3 = b | n3dVar.O.b(min) | n3dVar.P.b(min) | n3dVar.Q.b(min) | n3dVar.R.b(min) | n3dVar.S.b(min);
            n3dVar.c.setStickerImpact(n3dVar.Q.a);
            u1d u1dVar = n3dVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, n3dVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, n3dVar.S.a));
            int i4 = u1dVar.c0;
            if (i4 == 0) {
                gh4 gh4Var = new gh4();
                float[] fArr2 = new float[8];
                gh4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                u1dVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                gh4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                u1dVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = u1dVar.d0 * max * 10.0f;
            o1d o1dVar = u1dVar.E;
            if (o1dVar.m0 != f25 || o1dVar.n0 != f26) {
                o1dVar.m0 = f25;
                o1dVar.n0 = f26;
                o1dVar.b(o1dVar.d0, o1dVar.g0);
            }
            n3dVar.b0 = n3dVar.c.getCardRotationX();
            n3dVar.c0 = n3dVar.c.getCardRotationY();
            ArrayList arrayList3 = n3dVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                b3d b3dVar2 = (b3d) obj;
                m3d m3dVar2 = (m3d) n3dVar.f.get(b3dVar2.y0.address);
                if (m3dVar2 != null) {
                    b3dVar2.k(m3dVar2.R, true, m3dVar2.H == 0 ? f : 1.0f);
                }
            }
            n3dVar.invalidate();
            n3dVar.M.invalidate();
            n3dVar.N.invalidate();
            if (b3 || !n3dVar.n.isEmpty() || n3dVar.q0) {
                n3dVar.postOnAnimation(this);
            } else {
                n3dVar.N0 = j6;
            }
        }
    }
}
