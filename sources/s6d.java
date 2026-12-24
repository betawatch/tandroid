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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class s6d implements Runnable {
    public final /* synthetic */ x6d a;

    public s6d(x6d x6dVar) {
        this.a = x6dVar;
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
        v6d v6dVar;
        hm hmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        l6d l6dVar;
        float f5;
        cd9 x;
        double d;
        float f6;
        float f7;
        v6d v6dVar2;
        float f8;
        float f9;
        boolean optBoolean;
        x6d x6dVar = this.a;
        if (x6dVar.b1 || !x6dVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = x6dVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        x6dVar.N0 = uptimeMillis;
        if (x6dVar.B()) {
            Iterator it = x6dVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                w6d w6dVar = (w6d) it.next();
                long j2 = j;
                boolean z3 = w6dVar.K;
                v6d v6dVar3 = w6dVar.m;
                v6d v6dVar4 = w6dVar.i;
                String str = w6dVar.a;
                v6d v6dVar5 = w6dVar.j;
                hm hmVar2 = w6dVar.c;
                v6d v6dVar6 = w6dVar.g;
                v6d v6dVar7 = w6dVar.f;
                v6d v6dVar8 = w6dVar.e;
                v6d v6dVar9 = w6dVar.h;
                Iterator it2 = it;
                if (!z3) {
                    w6dVar.K = true;
                    String string = x6dVar.b ? null : x6dVar.e.getString(str, null);
                    if (x6dVar.c1 != null) {
                        TL_wallet.cardSticker S = x6dVar.S(str);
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
                                x6dVar.L(w6dVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            x6dVar.L(w6dVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                hmVar = hmVar2;
                                v6dVar = v6dVar6;
                                try {
                                    v6dVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    v6dVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    w6dVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * x6dVar.Z0, ((float) jSONObject.getDouble("y")) * x6dVar.a1, v6dVar9.b};
                                    v6dVar8.a(fArr[0]);
                                    v6dVar7.a(fArr[1]);
                                    v6dVar9.a(fArr[2]);
                                    w6dVar.H = (byte) 2;
                                    long j3 = x6dVar.O0 + 1;
                                    x6dVar.O0 = j3;
                                    w6dVar.I = j3;
                                    v6dVar3.a(1.0f);
                                    if (w6dVar.J == j2) {
                                        long j4 = x6dVar.S0 + 1;
                                        x6dVar.S0 = j4;
                                        w6dVar.J = j4;
                                    }
                                    if (str.equals(x6dVar.Q0)) {
                                        x6dVar.U0 = w6dVar;
                                        x6dVar.T0 = w6dVar;
                                        x6dVar.V0 = 1.0f;
                                        x6dVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (w6dVar.b()) {
                                w6dVar.a();
                            }
                            for (v6d v6dVar10 : w6dVar.s) {
                                z |= v6dVar10.b(min);
                            }
                            b2 = w6dVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(v6dVar8.a + w6dVar.n.a, v6dVar7.a + w6dVar.o.a, v6dVar8.b, v6dVar7.b);
                                if (w6dVar.M || v6dVar5.a >= 0.36f || t >= bm.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    w6dVar.M = true;
                                    ArrayList arrayList2 = x6dVar.n;
                                    float f10 = v6dVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = v6dVar7.b;
                                    t6d t6dVar = new t6d();
                                    t6dVar.a = f10;
                                    t6dVar.b = f11;
                                    arrayList2.add(t6dVar);
                                }
                                if (w6dVar.L || v6dVar5.a >= 0.22f || t >= bm.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    w6dVar.L = true;
                                    v6d v6dVar11 = w6dVar.p;
                                    v6dVar11.a(1.0f);
                                    v6dVar11.b = 0.0f;
                                    v6d v6dVar12 = x6dVar.Q;
                                    boolean z4 = w6dVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    v6dVar12.d = f8;
                                    v6dVar12.e = f9;
                                    v6dVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    v6d v6dVar13 = x6dVar.R;
                                    float f13 = v6dVar13.c;
                                    float f14 = v6dVar8.b;
                                    f7 = 1.4f;
                                    v6dVar13.c = (((f14 / x6dVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    v6d v6dVar14 = x6dVar.S;
                                    float f15 = v6dVar14.c;
                                    float f16 = v6dVar7.b;
                                    v6dVar14.c = (((f16 / x6dVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            u6d u6dVar = new u6d();
                                            float f17 = vu8.f(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * bm.M(180.0f)) + bm.M(265.0f);
                                            u6dVar.a = f14;
                                            u6dVar.b = f16;
                                            double d2 = f17;
                                            u6dVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            u6dVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            u6dVar.e = (random.nextFloat() * bm.M(1.1f)) + bm.M(0.8f);
                                            u6dVar.f = vu8.f(random, 0.35f, 0.7f);
                                            u6dVar.g = random.nextFloat() * 360.0f;
                                            x6dVar.T.add(u6dVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(x6dVar.R0)) {
                                        x6dVar.Y(w6dVar, false);
                                        x6dVar.R0 = null;
                                    }
                                }
                                if (w6dVar.Q || w6dVar.k.a >= 0.3f) {
                                    v6dVar2 = v6dVar;
                                } else {
                                    w6dVar.Q = true;
                                    v6dVar2 = v6dVar;
                                    v6dVar2.c -= f7;
                                    x6dVar.performHapticFeedback(3);
                                }
                                if (w6dVar.Q && f6 < 0.5f && Math.abs(v6dVar2.a - 1.0f) < 0.004f && Math.abs(v6dVar2.c) < 0.02f) {
                                    w6dVar.H = (byte) 2;
                                    v6dVar8.a(v6dVar8.b);
                                    v6dVar7.a(v6dVar7.b);
                                }
                                f2 = min;
                            } else {
                                v6d v6dVar15 = v6dVar;
                                if (b2 == 4) {
                                    float f18 = 1.0f;
                                    float w = j47.w(min, w6dVar.b0, w6dVar.W, 1.0f);
                                    w6dVar.W = w;
                                    float f19 = 1.0f - w;
                                    float f20 = 1.0f - (f19 * f19);
                                    l6d j5 = x6dVar.j(w6dVar);
                                    float l = Utilities.l(w / 0.5f);
                                    if (j5 != null) {
                                        f3 = w;
                                        f18 = 1.0f;
                                        f4 = bm.V1(w6dVar.c0, 1.0f, m0c.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = w;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = x6dVar.b0(w6dVar);
                                    if (b0 == null) {
                                        v6dVar15.a((f18 - f20) * w6dVar.Z);
                                        f2 = min;
                                        l6dVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f20 * 3.141592653589793d);
                                        f2 = min;
                                        l6dVar = j5;
                                        float min2 = Math.min(bm.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), w6dVar.X, w6dVar.Y) * 0.28f);
                                        v6dVar8.a(bm.V1(w6dVar.X, b0.centerX(), f20));
                                        v6dVar7.a(bm.V1(w6dVar.Y, b0.centerY(), f20) - ((((1.0f - f20) * 2.0f) * f20) * min2));
                                        v6dVar15.a(bm.V1(1.0f, f4, f20) * m0c.z(sin, 0.05f, 1.0f, bm.V1(w6dVar.Z, (x6dVar.f(w6dVar) * (b0.width() / f4)) / x6dVar.V(), f20)));
                                        v6dVar5.a(sin * 0.8f);
                                        float f21 = w6dVar.a0;
                                        v6dVar4.a((x6d.c(-f21) * f20) + f21);
                                        f5 = 1.0f;
                                        v6dVar3.a(Utilities.l(1.0f - ((f20 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        x6dVar.g(w6dVar);
                                        if (l6dVar != null) {
                                            l6dVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new o6d(l6dVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (v6dVar15.a < 0.03f) {
                                            x6dVar.g(w6dVar);
                                        }
                                    }
                                    if (!w6dVar.b()) {
                                        w6dVar.R = true;
                                    } else if (w6dVar.H == 0) {
                                        w6dVar.R = false;
                                    }
                                    x = hmVar.x();
                                    if (x == null && x.j0) {
                                        cd9 x2 = hmVar.x();
                                        int i3 = x2 == null ? 0 : x2.b0;
                                        if (i3 >= 2) {
                                            w6dVar.T = true;
                                        }
                                        boolean z5 = w6dVar.S && !w6dVar.T && w6dVar.H == 2;
                                        if (w6dVar.l.b == 0.0f && !z5 && x2 != null && i3 < 2) {
                                            hmVar.v0();
                                            hmVar.v0 = false;
                                            w6dVar.S = false;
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
                            if (!w6dVar.b()) {
                            }
                            x = hmVar.x();
                            if (x == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    hmVar = hmVar2;
                    v6dVar = v6dVar6;
                    if (w6dVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = w6dVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!w6dVar.b()) {
                    }
                    x = hmVar.x();
                    if (x == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                hmVar = hmVar2;
                v6dVar = v6dVar6;
                if (w6dVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = w6dVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!w6dVar.b()) {
                }
                x = hmVar.x();
                if (x == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | x6dVar.Z(min);
            int size = x6dVar.T.size();
            while (true) {
                size--;
                arrayList = x6dVar.T;
                if (size < 0) {
                    break;
                }
                u6d u6dVar2 = (u6d) arrayList.get(size);
                u6dVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f22 = u6dVar2.c * exp;
                u6dVar2.c = f22;
                float f23 = u6dVar2.d * exp;
                u6dVar2.d = f23;
                u6dVar2.a = (f22 * min) + u6dVar2.a;
                u6dVar2.b = (f23 * min) + u6dVar2.b;
                u6dVar2.g = (min * 90.0f) + u6dVar2.g;
                if (u6dVar2.h >= u6dVar2.f) {
                    x6dVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = x6dVar.n.size() - 1; size2 >= 0; size2--) {
                t6d t6dVar2 = (t6d) x6dVar.n.get(size2);
                float f24 = t6dVar2.c + min;
                t6dVar2.c = f24;
                if (f24 > 0.42f) {
                    x6dVar.n.remove(size2);
                }
            }
            float f25 = x6dVar.V0;
            if (f25 < 1.0f) {
                x6dVar.V0 = j47.w(min, x6dVar.Y0 ? 0.45f : 1.2f, f25, 1.0f);
                x6dVar.e();
                Z = true;
            }
            Iterator it3 = x6dVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((w6d) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            v6d v6dVar16 = x6dVar.O;
            v6dVar16.b = ((x6dVar.n0 && x6dVar.p0 && v6dVar16.b > 0.0f) || z6 || x6dVar.g0) ? 1.0f : 0.0f;
            v6d v6dVar17 = x6dVar.P;
            boolean z7 = x6dVar.u0;
            v6dVar17.b = (z7 || z6 || x6dVar.g0) ? 1.0f : 0.0f;
            boolean z8 = x6dVar.g0;
            v6d v6dVar18 = x6dVar.d0;
            if (z8) {
                v6dVar18.a(Math.min(66.0f, (60.0f * min) + v6dVar18.a));
                v6d v6dVar19 = x6dVar.d0;
                if (v6dVar19.a >= 66.0f) {
                    x6dVar.g0 = false;
                    f = 0.0f;
                    v6dVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                v6dVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | v6dVar18.b(min);
            }
            boolean b3 = b | x6dVar.O.b(min) | x6dVar.P.b(min) | x6dVar.Q.b(min) | x6dVar.R.b(min) | x6dVar.S.b(min);
            x6dVar.c.setStickerImpact(x6dVar.Q.a);
            f5d f5dVar = x6dVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, x6dVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, x6dVar.S.a));
            int i4 = f5dVar.d0;
            if (i4 == 0) {
                qac qacVar = new qac((byte) 3);
                float[] fArr2 = new float[8];
                qacVar.e(1000, 600, 0.0f, 5.0f, false, fArr2);
                f5dVar.e0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                qacVar.e(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                f5dVar.d0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f26 = i4 * max2 * 10.0f;
            float f27 = f5dVar.e0 * max * 10.0f;
            y4d y4dVar = f5dVar.E;
            if (y4dVar.m0 != f26 || y4dVar.n0 != f27) {
                y4dVar.m0 = f26;
                y4dVar.n0 = f27;
                y4dVar.b(y4dVar.d0, y4dVar.g0);
            }
            x6dVar.b0 = x6dVar.c.getCardRotationX();
            x6dVar.c0 = x6dVar.c.getCardRotationY();
            ArrayList arrayList3 = x6dVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                l6d l6dVar2 = (l6d) obj;
                w6d w6dVar2 = (w6d) x6dVar.f.get(l6dVar2.y0.address);
                if (w6dVar2 != null) {
                    l6dVar2.k(w6dVar2.R, true, w6dVar2.H == 0 ? f : 1.0f);
                }
            }
            x6dVar.invalidate();
            x6dVar.M.invalidate();
            x6dVar.N.invalidate();
            if (b3 || !x6dVar.n.isEmpty() || x6dVar.q0) {
                x6dVar.postOnAnimation(this);
            } else {
                x6dVar.N0 = j6;
            }
        }
    }
}
