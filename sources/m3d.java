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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class m3d implements Runnable {
    public final /* synthetic */ r3d a;

    public m3d(r3d r3dVar) {
        this.a = r3dVar;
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
        p3d p3dVar;
        hm hmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        f3d f3dVar;
        float f5;
        gb9 y;
        double d;
        float f6;
        float f7;
        p3d p3dVar2;
        float f8;
        float f9;
        boolean optBoolean;
        r3d r3dVar = this.a;
        if (r3dVar.b1 || !r3dVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = r3dVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        r3dVar.N0 = uptimeMillis;
        if (r3dVar.B()) {
            Iterator it = r3dVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                q3d q3dVar = (q3d) it.next();
                long j2 = j;
                boolean z3 = q3dVar.K;
                p3d p3dVar3 = q3dVar.m;
                p3d p3dVar4 = q3dVar.i;
                String str = q3dVar.a;
                p3d p3dVar5 = q3dVar.j;
                hm hmVar2 = q3dVar.c;
                p3d p3dVar6 = q3dVar.g;
                p3d p3dVar7 = q3dVar.f;
                p3d p3dVar8 = q3dVar.e;
                p3d p3dVar9 = q3dVar.h;
                Iterator it2 = it;
                if (!z3) {
                    q3dVar.K = true;
                    String string = r3dVar.b ? null : r3dVar.e.getString(str, null);
                    if (r3dVar.c1 != null) {
                        TL_wallet.cardSticker S = r3dVar.S(str);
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
                                r3dVar.L(q3dVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            r3dVar.L(q3dVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                hmVar = hmVar2;
                                p3dVar = p3dVar6;
                                try {
                                    p3dVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    p3dVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    q3dVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * r3dVar.Z0, ((float) jSONObject.getDouble("y")) * r3dVar.a1, p3dVar9.b};
                                    p3dVar8.a(fArr[0]);
                                    p3dVar7.a(fArr[1]);
                                    p3dVar9.a(fArr[2]);
                                    q3dVar.H = (byte) 2;
                                    long j3 = r3dVar.O0 + 1;
                                    r3dVar.O0 = j3;
                                    q3dVar.I = j3;
                                    p3dVar3.a(1.0f);
                                    if (q3dVar.J == j2) {
                                        long j4 = r3dVar.S0 + 1;
                                        r3dVar.S0 = j4;
                                        q3dVar.J = j4;
                                    }
                                    if (str.equals(r3dVar.Q0)) {
                                        r3dVar.U0 = q3dVar;
                                        r3dVar.T0 = q3dVar;
                                        r3dVar.V0 = 1.0f;
                                        r3dVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (q3dVar.b()) {
                                q3dVar.a();
                            }
                            for (p3d p3dVar10 : q3dVar.s) {
                                z |= p3dVar10.b(min);
                            }
                            b2 = q3dVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(p3dVar8.a + q3dVar.n.a, p3dVar7.a + q3dVar.o.a, p3dVar8.b, p3dVar7.b);
                                if (q3dVar.M || p3dVar5.a >= 0.36f || t >= bm.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    q3dVar.M = true;
                                    ArrayList arrayList2 = r3dVar.n;
                                    float f10 = p3dVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = p3dVar7.b;
                                    n3d n3dVar = new n3d();
                                    n3dVar.a = f10;
                                    n3dVar.b = f11;
                                    arrayList2.add(n3dVar);
                                }
                                if (q3dVar.L || p3dVar5.a >= 0.22f || t >= bm.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    q3dVar.L = true;
                                    p3d p3dVar11 = q3dVar.p;
                                    p3dVar11.a(1.0f);
                                    p3dVar11.b = 0.0f;
                                    p3d p3dVar12 = r3dVar.Q;
                                    boolean z4 = q3dVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    p3dVar12.d = f8;
                                    p3dVar12.e = f9;
                                    p3dVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    p3d p3dVar13 = r3dVar.R;
                                    float f13 = p3dVar13.c;
                                    float f14 = p3dVar8.b;
                                    f7 = 1.4f;
                                    p3dVar13.c = (((f14 / r3dVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    p3d p3dVar14 = r3dVar.S;
                                    float f15 = p3dVar14.c;
                                    float f16 = p3dVar7.b;
                                    p3dVar14.c = (((f16 / r3dVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            o3d o3dVar = new o3d();
                                            float e = ft8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * bm.M(180.0f)) + bm.M(265.0f);
                                            o3dVar.a = f14;
                                            o3dVar.b = f16;
                                            double d2 = e;
                                            o3dVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            o3dVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            o3dVar.e = (random.nextFloat() * bm.M(1.1f)) + bm.M(0.8f);
                                            o3dVar.f = ft8.e(random, 0.35f, 0.7f);
                                            o3dVar.g = random.nextFloat() * 360.0f;
                                            r3dVar.T.add(o3dVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(r3dVar.R0)) {
                                        r3dVar.Y(q3dVar, false);
                                        r3dVar.R0 = null;
                                    }
                                }
                                if (q3dVar.Q || q3dVar.k.a >= 0.3f) {
                                    p3dVar2 = p3dVar;
                                } else {
                                    q3dVar.Q = true;
                                    p3dVar2 = p3dVar;
                                    p3dVar2.c -= f7;
                                    r3dVar.performHapticFeedback(3);
                                }
                                if (q3dVar.Q && f6 < 0.5f && Math.abs(p3dVar2.a - 1.0f) < 0.004f && Math.abs(p3dVar2.c) < 0.02f) {
                                    q3dVar.H = (byte) 2;
                                    p3dVar8.a(p3dVar8.b);
                                    p3dVar7.a(p3dVar7.b);
                                }
                                f2 = min;
                            } else {
                                p3d p3dVar15 = p3dVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float w = g37.w(min, q3dVar.b0, q3dVar.W, 1.0f);
                                    q3dVar.W = w;
                                    float f18 = 1.0f - w;
                                    float f19 = 1.0f - (f18 * f18);
                                    f3d j5 = r3dVar.j(q3dVar);
                                    float l = Utilities.l(w / 0.5f);
                                    if (j5 != null) {
                                        f3 = w;
                                        f17 = 1.0f;
                                        f4 = bm.U1(q3dVar.c0, 1.0f, n4c.z(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = w;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = r3dVar.b0(q3dVar);
                                    if (b0 == null) {
                                        p3dVar15.a((f17 - f19) * q3dVar.Z);
                                        f2 = min;
                                        f3dVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        f3dVar = j5;
                                        float min2 = Math.min(bm.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), q3dVar.X, q3dVar.Y) * 0.28f);
                                        p3dVar8.a(bm.U1(q3dVar.X, b0.centerX(), f19));
                                        p3dVar7.a(bm.U1(q3dVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        p3dVar15.a(bm.U1(1.0f, f4, f19) * n4c.f(sin, 0.05f, 1.0f, bm.U1(q3dVar.Z, (r3dVar.f(q3dVar) * (b0.width() / f4)) / r3dVar.V(), f19)));
                                        p3dVar5.a(sin * 0.8f);
                                        float f20 = q3dVar.a0;
                                        p3dVar4.a((r3d.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        p3dVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        r3dVar.g(q3dVar);
                                        if (f3dVar != null) {
                                            f3dVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new i3d(f3dVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (p3dVar15.a < 0.03f) {
                                            r3dVar.g(q3dVar);
                                        }
                                    }
                                    if (!q3dVar.b()) {
                                        q3dVar.R = true;
                                    } else if (q3dVar.H == 0) {
                                        q3dVar.R = false;
                                    }
                                    y = hmVar.y();
                                    if (y == null && y.l0) {
                                        gb9 y2 = hmVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            q3dVar.T = true;
                                        }
                                        boolean z5 = q3dVar.S && !q3dVar.T && q3dVar.H == 2;
                                        if (q3dVar.l.b == 0.0f && !z5 && y2 != null && i3 < 2) {
                                            hmVar.x0();
                                            hmVar.v0 = false;
                                            q3dVar.S = false;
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
                            if (!q3dVar.b()) {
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
                    p3dVar = p3dVar6;
                    if (q3dVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = q3dVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!q3dVar.b()) {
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
                p3dVar = p3dVar6;
                if (q3dVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = q3dVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!q3dVar.b()) {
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
            boolean Z = z2 | r3dVar.Z(min);
            int size = r3dVar.T.size();
            while (true) {
                size--;
                arrayList = r3dVar.T;
                if (size < 0) {
                    break;
                }
                o3d o3dVar2 = (o3d) arrayList.get(size);
                o3dVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = o3dVar2.c * exp;
                o3dVar2.c = f21;
                float f22 = o3dVar2.d * exp;
                o3dVar2.d = f22;
                o3dVar2.a = (f21 * min) + o3dVar2.a;
                o3dVar2.b = (f22 * min) + o3dVar2.b;
                o3dVar2.g = (min * 90.0f) + o3dVar2.g;
                if (o3dVar2.h >= o3dVar2.f) {
                    r3dVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = r3dVar.n.size() - 1; size2 >= 0; size2--) {
                n3d n3dVar2 = (n3d) r3dVar.n.get(size2);
                float f23 = n3dVar2.c + min;
                n3dVar2.c = f23;
                if (f23 > 0.42f) {
                    r3dVar.n.remove(size2);
                }
            }
            float f24 = r3dVar.V0;
            if (f24 < 1.0f) {
                r3dVar.V0 = g37.w(min, r3dVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                r3dVar.e();
                Z = true;
            }
            Iterator it3 = r3dVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((q3d) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            p3d p3dVar16 = r3dVar.O;
            p3dVar16.b = ((r3dVar.n0 && r3dVar.p0 && p3dVar16.b > 0.0f) || z6 || r3dVar.g0) ? 1.0f : 0.0f;
            p3d p3dVar17 = r3dVar.P;
            boolean z7 = r3dVar.u0;
            p3dVar17.b = (z7 || z6 || r3dVar.g0) ? 1.0f : 0.0f;
            boolean z8 = r3dVar.g0;
            p3d p3dVar18 = r3dVar.d0;
            if (z8) {
                p3dVar18.a(Math.min(66.0f, (60.0f * min) + p3dVar18.a));
                p3d p3dVar19 = r3dVar.d0;
                if (p3dVar19.a >= 66.0f) {
                    r3dVar.g0 = false;
                    f = 0.0f;
                    p3dVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                p3dVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | p3dVar18.b(min);
            }
            boolean b3 = b | r3dVar.O.b(min) | r3dVar.P.b(min) | r3dVar.Q.b(min) | r3dVar.R.b(min) | r3dVar.S.b(min);
            r3dVar.c.setStickerImpact(r3dVar.Q.a);
            y1d y1dVar = r3dVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, r3dVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, r3dVar.S.a));
            int i4 = y1dVar.c0;
            if (i4 == 0) {
                hh4 hh4Var = new hh4();
                float[] fArr2 = new float[8];
                hh4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                y1dVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                hh4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                y1dVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = y1dVar.d0 * max * 10.0f;
            s1d s1dVar = y1dVar.E;
            if (s1dVar.m0 != f25 || s1dVar.n0 != f26) {
                s1dVar.m0 = f25;
                s1dVar.n0 = f26;
                s1dVar.b(s1dVar.d0, s1dVar.g0);
            }
            r3dVar.b0 = r3dVar.c.getCardRotationX();
            r3dVar.c0 = r3dVar.c.getCardRotationY();
            ArrayList arrayList3 = r3dVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                f3d f3dVar2 = (f3d) obj;
                q3d q3dVar2 = (q3d) r3dVar.f.get(f3dVar2.y0.address);
                if (q3dVar2 != null) {
                    f3dVar2.k(q3dVar2.R, true, q3dVar2.H == 0 ? f : 1.0f);
                }
            }
            r3dVar.invalidate();
            r3dVar.M.invalidate();
            r3dVar.N.invalidate();
            if (b3 || !r3dVar.n.isEmpty() || r3dVar.q0) {
                r3dVar.postOnAnimation(this);
            } else {
                r3dVar.N0 = j6;
            }
        }
    }
}
