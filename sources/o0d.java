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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class o0d implements Runnable {
    public final /* synthetic */ t0d a;

    public o0d(t0d t0dVar) {
        this.a = t0dVar;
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
        r0d r0dVar;
        vl vlVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        h0d h0dVar;
        float f5;
        u89 y;
        double d;
        float f6;
        float f7;
        r0d r0dVar2;
        float f8;
        float f9;
        boolean optBoolean;
        t0d t0dVar = this.a;
        if (t0dVar.b1 || !t0dVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = t0dVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        t0dVar.N0 = uptimeMillis;
        if (t0dVar.B()) {
            Iterator it = t0dVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                s0d s0dVar = (s0d) it.next();
                long j2 = j;
                boolean z3 = s0dVar.K;
                r0d r0dVar3 = s0dVar.m;
                r0d r0dVar4 = s0dVar.i;
                String str = s0dVar.a;
                r0d r0dVar5 = s0dVar.j;
                vl vlVar2 = s0dVar.c;
                r0d r0dVar6 = s0dVar.g;
                r0d r0dVar7 = s0dVar.f;
                r0d r0dVar8 = s0dVar.e;
                r0d r0dVar9 = s0dVar.h;
                Iterator it2 = it;
                if (!z3) {
                    s0dVar.K = true;
                    String string = t0dVar.b ? null : t0dVar.e.getString(str, null);
                    if (t0dVar.c1 != null) {
                        TL_wallet.cardSticker S = t0dVar.S(str);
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
                                t0dVar.L(s0dVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            t0dVar.L(s0dVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                vlVar = vlVar2;
                                r0dVar = r0dVar6;
                                try {
                                    r0dVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    r0dVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    s0dVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * t0dVar.Z0, ((float) jSONObject.getDouble("y")) * t0dVar.a1, r0dVar9.b};
                                    r0dVar8.a(fArr[0]);
                                    r0dVar7.a(fArr[1]);
                                    r0dVar9.a(fArr[2]);
                                    s0dVar.H = (byte) 2;
                                    long j3 = t0dVar.O0 + 1;
                                    t0dVar.O0 = j3;
                                    s0dVar.I = j3;
                                    r0dVar3.a(1.0f);
                                    if (s0dVar.J == j2) {
                                        long j4 = t0dVar.S0 + 1;
                                        t0dVar.S0 = j4;
                                        s0dVar.J = j4;
                                    }
                                    if (str.equals(t0dVar.Q0)) {
                                        t0dVar.U0 = s0dVar;
                                        t0dVar.T0 = s0dVar;
                                        t0dVar.V0 = 1.0f;
                                        t0dVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (s0dVar.b()) {
                                s0dVar.a();
                            }
                            for (r0d r0dVar10 : s0dVar.s) {
                                z |= r0dVar10.b(min);
                            }
                            b2 = s0dVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(r0dVar8.a + s0dVar.n.a, r0dVar7.a + s0dVar.o.a, r0dVar8.b, r0dVar7.b);
                                if (s0dVar.M || r0dVar5.a >= 0.36f || t >= pl.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    s0dVar.M = true;
                                    ArrayList arrayList2 = t0dVar.n;
                                    float f10 = r0dVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = r0dVar7.b;
                                    p0d p0dVar = new p0d();
                                    p0dVar.a = f10;
                                    p0dVar.b = f11;
                                    arrayList2.add(p0dVar);
                                }
                                if (s0dVar.L || r0dVar5.a >= 0.22f || t >= pl.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    s0dVar.L = true;
                                    r0d r0dVar11 = s0dVar.p;
                                    r0dVar11.a(1.0f);
                                    r0dVar11.b = 0.0f;
                                    r0d r0dVar12 = t0dVar.Q;
                                    boolean z4 = s0dVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    r0dVar12.d = f8;
                                    r0dVar12.e = f9;
                                    r0dVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    r0d r0dVar13 = t0dVar.R;
                                    float f13 = r0dVar13.c;
                                    float f14 = r0dVar8.b;
                                    f7 = 1.4f;
                                    r0dVar13.c = (((f14 / t0dVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    r0d r0dVar14 = t0dVar.S;
                                    float f15 = r0dVar14.c;
                                    float f16 = r0dVar7.b;
                                    r0dVar14.c = (((f16 / t0dVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            q0d q0dVar = new q0d();
                                            float e = xq8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * pl.M(180.0f)) + pl.M(265.0f);
                                            q0dVar.a = f14;
                                            q0dVar.b = f16;
                                            double d2 = e;
                                            q0dVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            q0dVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            q0dVar.e = (random.nextFloat() * pl.M(1.1f)) + pl.M(0.8f);
                                            q0dVar.f = xq8.e(random, 0.35f, 0.7f);
                                            q0dVar.g = random.nextFloat() * 360.0f;
                                            t0dVar.T.add(q0dVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(t0dVar.R0)) {
                                        t0dVar.Y(s0dVar, false);
                                        t0dVar.R0 = null;
                                    }
                                }
                                if (s0dVar.Q || s0dVar.k.a >= 0.3f) {
                                    r0dVar2 = r0dVar;
                                } else {
                                    s0dVar.Q = true;
                                    r0dVar2 = r0dVar;
                                    r0dVar2.c -= f7;
                                    t0dVar.performHapticFeedback(3);
                                }
                                if (s0dVar.Q && f6 < 0.5f && Math.abs(r0dVar2.a - 1.0f) < 0.004f && Math.abs(r0dVar2.c) < 0.02f) {
                                    s0dVar.H = (byte) 2;
                                    r0dVar8.a(r0dVar8.b);
                                    r0dVar7.a(r0dVar7.b);
                                }
                                f2 = min;
                            } else {
                                r0d r0dVar15 = r0dVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float A = wx6.A(min, s0dVar.b0, s0dVar.W, 1.0f);
                                    s0dVar.W = A;
                                    float f18 = 1.0f - A;
                                    float f19 = 1.0f - (f18 * f18);
                                    h0d j5 = t0dVar.j(s0dVar);
                                    float l = Utilities.l(A / 0.5f);
                                    if (j5 != null) {
                                        f3 = A;
                                        f17 = 1.0f;
                                        f4 = pl.T1(s0dVar.c0, 1.0f, wub.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = A;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = t0dVar.b0(s0dVar);
                                    if (b0 == null) {
                                        r0dVar15.a((f17 - f19) * s0dVar.Z);
                                        f2 = min;
                                        h0dVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        h0dVar = j5;
                                        float min2 = Math.min(pl.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), s0dVar.X, s0dVar.Y) * 0.28f);
                                        r0dVar8.a(pl.T1(s0dVar.X, b0.centerX(), f19));
                                        r0dVar7.a(pl.T1(s0dVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        r0dVar15.a(pl.T1(1.0f, f4, f19) * wub.A(sin, 0.05f, 1.0f, pl.T1(s0dVar.Z, (t0dVar.f(s0dVar) * (b0.width() / f4)) / t0dVar.V(), f19)));
                                        r0dVar5.a(sin * 0.8f);
                                        float f20 = s0dVar.a0;
                                        r0dVar4.a((t0d.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        r0dVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        t0dVar.g(s0dVar);
                                        if (h0dVar != null) {
                                            h0dVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new k0d(h0dVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (r0dVar15.a < 0.03f) {
                                            t0dVar.g(s0dVar);
                                        }
                                    }
                                    if (!s0dVar.b()) {
                                        s0dVar.R = true;
                                    } else if (s0dVar.H == 0) {
                                        s0dVar.R = false;
                                    }
                                    y = vlVar.y();
                                    if (y == null && y.l0) {
                                        u89 y2 = vlVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            s0dVar.T = true;
                                        }
                                        boolean z5 = s0dVar.S && !s0dVar.T && s0dVar.H == 2;
                                        if (s0dVar.l.b == 0.0f && !z5 && y2 != null && i3 < 2) {
                                            vlVar.x0();
                                            vlVar.v0 = false;
                                            s0dVar.S = false;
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
                            if (!s0dVar.b()) {
                            }
                            y = vlVar.y();
                            if (y == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    vlVar = vlVar2;
                    r0dVar = r0dVar6;
                    if (s0dVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = s0dVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!s0dVar.b()) {
                    }
                    y = vlVar.y();
                    if (y == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                vlVar = vlVar2;
                r0dVar = r0dVar6;
                if (s0dVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = s0dVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!s0dVar.b()) {
                }
                y = vlVar.y();
                if (y == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | t0dVar.Z(min);
            int size = t0dVar.T.size();
            while (true) {
                size--;
                arrayList = t0dVar.T;
                if (size < 0) {
                    break;
                }
                q0d q0dVar2 = (q0d) arrayList.get(size);
                q0dVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = q0dVar2.c * exp;
                q0dVar2.c = f21;
                float f22 = q0dVar2.d * exp;
                q0dVar2.d = f22;
                q0dVar2.a = (f21 * min) + q0dVar2.a;
                q0dVar2.b = (f22 * min) + q0dVar2.b;
                q0dVar2.g = (min * 90.0f) + q0dVar2.g;
                if (q0dVar2.h >= q0dVar2.f) {
                    t0dVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = t0dVar.n.size() - 1; size2 >= 0; size2--) {
                p0d p0dVar2 = (p0d) t0dVar.n.get(size2);
                float f23 = p0dVar2.c + min;
                p0dVar2.c = f23;
                if (f23 > 0.42f) {
                    t0dVar.n.remove(size2);
                }
            }
            float f24 = t0dVar.V0;
            if (f24 < 1.0f) {
                t0dVar.V0 = wx6.A(min, t0dVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                t0dVar.e();
                Z = true;
            }
            Iterator it3 = t0dVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((s0d) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            r0d r0dVar16 = t0dVar.O;
            r0dVar16.b = ((t0dVar.n0 && t0dVar.p0 && r0dVar16.b > 0.0f) || z6 || t0dVar.g0) ? 1.0f : 0.0f;
            r0d r0dVar17 = t0dVar.P;
            boolean z7 = t0dVar.u0;
            r0dVar17.b = (z7 || z6 || t0dVar.g0) ? 1.0f : 0.0f;
            boolean z8 = t0dVar.g0;
            r0d r0dVar18 = t0dVar.d0;
            if (z8) {
                r0dVar18.a(Math.min(66.0f, (60.0f * min) + r0dVar18.a));
                r0d r0dVar19 = t0dVar.d0;
                if (r0dVar19.a >= 66.0f) {
                    t0dVar.g0 = false;
                    f = 0.0f;
                    r0dVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                r0dVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | r0dVar18.b(min);
            }
            boolean b3 = b | t0dVar.O.b(min) | t0dVar.P.b(min) | t0dVar.Q.b(min) | t0dVar.R.b(min) | t0dVar.S.b(min);
            t0dVar.c.setStickerImpact(t0dVar.Q.a);
            czc czcVar = t0dVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, t0dVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, t0dVar.S.a));
            int i4 = czcVar.c0;
            if (i4 == 0) {
                jg4 jg4Var = new jg4();
                float[] fArr2 = new float[8];
                jg4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                czcVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                jg4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                czcVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = czcVar.d0 * max * 10.0f;
            wyc wycVar = czcVar.E;
            if (wycVar.m0 != f25 || wycVar.n0 != f26) {
                wycVar.m0 = f25;
                wycVar.n0 = f26;
                wycVar.b(wycVar.d0, wycVar.g0);
            }
            t0dVar.b0 = t0dVar.c.getCardRotationX();
            t0dVar.c0 = t0dVar.c.getCardRotationY();
            ArrayList arrayList3 = t0dVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                h0d h0dVar2 = (h0d) obj;
                s0d s0dVar2 = (s0d) t0dVar.f.get(h0dVar2.x0.address);
                if (s0dVar2 != null) {
                    h0dVar2.k(s0dVar2.R, true, s0dVar2.H == 0 ? f : 1.0f);
                }
            }
            t0dVar.invalidate();
            t0dVar.M.invalidate();
            t0dVar.N.invalidate();
            if (b3 || !t0dVar.n.isEmpty() || t0dVar.q0) {
                t0dVar.postOnAnimation(this);
            } else {
                t0dVar.N0 = j6;
            }
        }
    }
}
