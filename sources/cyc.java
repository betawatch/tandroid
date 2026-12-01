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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class cyc implements Runnable {
    public final /* synthetic */ hyc a;

    public cyc(hyc hycVar) {
        this.a = hycVar;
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
        fyc fycVar;
        ml mlVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        vxc vxcVar;
        float f5;
        r69 y;
        double d;
        float f6;
        float f7;
        fyc fycVar2;
        float f8;
        float f9;
        boolean optBoolean;
        hyc hycVar = this.a;
        if (hycVar.b1 || !hycVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = hycVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        hycVar.N0 = uptimeMillis;
        if (hycVar.B()) {
            Iterator it = hycVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                gyc gycVar = (gyc) it.next();
                long j2 = j;
                boolean z3 = gycVar.K;
                fyc fycVar3 = gycVar.m;
                fyc fycVar4 = gycVar.i;
                String str = gycVar.a;
                fyc fycVar5 = gycVar.j;
                ml mlVar2 = gycVar.c;
                fyc fycVar6 = gycVar.g;
                fyc fycVar7 = gycVar.f;
                fyc fycVar8 = gycVar.e;
                fyc fycVar9 = gycVar.h;
                Iterator it2 = it;
                if (!z3) {
                    gycVar.K = true;
                    String string = hycVar.b ? null : hycVar.e.getString(str, null);
                    if (hycVar.c1 != null) {
                        TL_wallet.cardSticker S = hycVar.S(str);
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
                                hycVar.L(gycVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            hycVar.L(gycVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                mlVar = mlVar2;
                                fycVar = fycVar6;
                                try {
                                    fycVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    fycVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    gycVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * hycVar.Z0, ((float) jSONObject.getDouble("y")) * hycVar.a1, fycVar9.b};
                                    fycVar8.a(fArr[0]);
                                    fycVar7.a(fArr[1]);
                                    fycVar9.a(fArr[2]);
                                    gycVar.H = (byte) 2;
                                    long j3 = hycVar.O0 + 1;
                                    hycVar.O0 = j3;
                                    gycVar.I = j3;
                                    fycVar3.a(1.0f);
                                    if (gycVar.J == j2) {
                                        long j4 = hycVar.S0 + 1;
                                        hycVar.S0 = j4;
                                        gycVar.J = j4;
                                    }
                                    if (str.equals(hycVar.Q0)) {
                                        hycVar.U0 = gycVar;
                                        hycVar.T0 = gycVar;
                                        hycVar.V0 = 1.0f;
                                        hycVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (gycVar.b()) {
                                gycVar.a();
                            }
                            for (fyc fycVar10 : gycVar.s) {
                                z |= fycVar10.b(min);
                            }
                            b2 = gycVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(fycVar8.a + gycVar.n.a, fycVar7.a + gycVar.o.a, fycVar8.b, fycVar7.b);
                                if (gycVar.M || fycVar5.a >= 0.36f || t >= gl.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    gycVar.M = true;
                                    ArrayList arrayList2 = hycVar.n;
                                    float f10 = fycVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = fycVar7.b;
                                    dyc dycVar = new dyc();
                                    dycVar.a = f10;
                                    dycVar.b = f11;
                                    arrayList2.add(dycVar);
                                }
                                if (gycVar.L || fycVar5.a >= 0.22f || t >= gl.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    gycVar.L = true;
                                    fyc fycVar11 = gycVar.p;
                                    fycVar11.a(1.0f);
                                    fycVar11.b = 0.0f;
                                    fyc fycVar12 = hycVar.Q;
                                    boolean z4 = gycVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    fycVar12.d = f8;
                                    fycVar12.e = f9;
                                    fycVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    fyc fycVar13 = hycVar.R;
                                    float f13 = fycVar13.c;
                                    float f14 = fycVar8.b;
                                    f7 = 1.4f;
                                    fycVar13.c = (((f14 / hycVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    fyc fycVar14 = hycVar.S;
                                    float f15 = fycVar14.c;
                                    float f16 = fycVar7.b;
                                    fycVar14.c = (((f16 / hycVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            eyc eycVar = new eyc();
                                            float e = yo8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * gl.M(180.0f)) + gl.M(265.0f);
                                            eycVar.a = f14;
                                            eycVar.b = f16;
                                            double d2 = e;
                                            eycVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            eycVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            eycVar.e = (random.nextFloat() * gl.M(1.1f)) + gl.M(0.8f);
                                            eycVar.f = yo8.e(random, 0.35f, 0.7f);
                                            eycVar.g = random.nextFloat() * 360.0f;
                                            hycVar.T.add(eycVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(hycVar.R0)) {
                                        hycVar.Y(gycVar, false);
                                        hycVar.R0 = null;
                                    }
                                }
                                if (gycVar.Q || gycVar.k.a >= 0.3f) {
                                    fycVar2 = fycVar;
                                } else {
                                    gycVar.Q = true;
                                    fycVar2 = fycVar;
                                    fycVar2.c -= f7;
                                    hycVar.performHapticFeedback(3);
                                }
                                if (gycVar.Q && f6 < 0.5f && Math.abs(fycVar2.a - 1.0f) < 0.004f && Math.abs(fycVar2.c) < 0.02f) {
                                    gycVar.H = (byte) 2;
                                    fycVar8.a(fycVar8.b);
                                    fycVar7.a(fycVar7.b);
                                }
                                f2 = min;
                            } else {
                                fyc fycVar15 = fycVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float A = sw6.A(min, gycVar.b0, gycVar.W, 1.0f);
                                    gycVar.W = A;
                                    float f18 = 1.0f - A;
                                    float f19 = 1.0f - (f18 * f18);
                                    vxc j5 = hycVar.j(gycVar);
                                    float l = Utilities.l(A / 0.5f);
                                    if (j5 != null) {
                                        f3 = A;
                                        f17 = 1.0f;
                                        f4 = gl.S1(gycVar.c0, 1.0f, nsb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = A;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = hycVar.b0(gycVar);
                                    if (b0 == null) {
                                        fycVar15.a((f17 - f19) * gycVar.Z);
                                        f2 = min;
                                        vxcVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        vxcVar = j5;
                                        float min2 = Math.min(gl.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), gycVar.X, gycVar.Y) * 0.28f);
                                        fycVar8.a(gl.S1(gycVar.X, b0.centerX(), f19));
                                        fycVar7.a(gl.S1(gycVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        fycVar15.a(gl.S1(1.0f, f4, f19) * nsb.A(sin, 0.05f, 1.0f, gl.S1(gycVar.Z, (hycVar.f(gycVar) * (b0.width() / f4)) / hycVar.V(), f19)));
                                        fycVar5.a(sin * 0.8f);
                                        float f20 = gycVar.a0;
                                        fycVar4.a((hyc.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        fycVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        hycVar.g(gycVar);
                                        if (vxcVar != null) {
                                            vxcVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new yxc(vxcVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (fycVar15.a < 0.03f) {
                                            hycVar.g(gycVar);
                                        }
                                    }
                                    if (!gycVar.b()) {
                                        gycVar.R = true;
                                    } else if (gycVar.H == 0) {
                                        gycVar.R = false;
                                    }
                                    y = mlVar.y();
                                    if (y == null && y.l0) {
                                        r69 y2 = mlVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            gycVar.T = true;
                                        }
                                        boolean z5 = gycVar.S && !gycVar.T && gycVar.H == 2;
                                        if (gycVar.l.b == 0.0f && !z5 && y2 != null && i3 < 2) {
                                            mlVar.x0();
                                            mlVar.v0 = false;
                                            gycVar.S = false;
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
                            if (!gycVar.b()) {
                            }
                            y = mlVar.y();
                            if (y == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    mlVar = mlVar2;
                    fycVar = fycVar6;
                    if (gycVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = gycVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!gycVar.b()) {
                    }
                    y = mlVar.y();
                    if (y == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                mlVar = mlVar2;
                fycVar = fycVar6;
                if (gycVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = gycVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!gycVar.b()) {
                }
                y = mlVar.y();
                if (y == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | hycVar.Z(min);
            int size = hycVar.T.size();
            while (true) {
                size--;
                arrayList = hycVar.T;
                if (size < 0) {
                    break;
                }
                eyc eycVar2 = (eyc) arrayList.get(size);
                eycVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = eycVar2.c * exp;
                eycVar2.c = f21;
                float f22 = eycVar2.d * exp;
                eycVar2.d = f22;
                eycVar2.a = (f21 * min) + eycVar2.a;
                eycVar2.b = (f22 * min) + eycVar2.b;
                eycVar2.g = (min * 90.0f) + eycVar2.g;
                if (eycVar2.h >= eycVar2.f) {
                    hycVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = hycVar.n.size() - 1; size2 >= 0; size2--) {
                dyc dycVar2 = (dyc) hycVar.n.get(size2);
                float f23 = dycVar2.c + min;
                dycVar2.c = f23;
                if (f23 > 0.42f) {
                    hycVar.n.remove(size2);
                }
            }
            float f24 = hycVar.V0;
            if (f24 < 1.0f) {
                hycVar.V0 = sw6.A(min, hycVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                hycVar.e();
                Z = true;
            }
            Iterator it3 = hycVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((gyc) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            fyc fycVar16 = hycVar.O;
            fycVar16.b = ((hycVar.n0 && hycVar.p0 && fycVar16.b > 0.0f) || z6 || hycVar.g0) ? 1.0f : 0.0f;
            fyc fycVar17 = hycVar.P;
            boolean z7 = hycVar.u0;
            fycVar17.b = (z7 || z6 || hycVar.g0) ? 1.0f : 0.0f;
            boolean z8 = hycVar.g0;
            fyc fycVar18 = hycVar.d0;
            if (z8) {
                fycVar18.a(Math.min(66.0f, (60.0f * min) + fycVar18.a));
                fyc fycVar19 = hycVar.d0;
                if (fycVar19.a >= 66.0f) {
                    hycVar.g0 = false;
                    f = 0.0f;
                    fycVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                fycVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | fycVar18.b(min);
            }
            boolean b3 = b | hycVar.O.b(min) | hycVar.P.b(min) | hycVar.Q.b(min) | hycVar.R.b(min) | hycVar.S.b(min);
            hycVar.c.setStickerImpact(hycVar.Q.a);
            owc owcVar = hycVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, hycVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, hycVar.S.a));
            int i4 = owcVar.c0;
            if (i4 == 0) {
                ef4 ef4Var = new ef4();
                float[] fArr2 = new float[8];
                ef4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                owcVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                ef4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                owcVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = owcVar.d0 * max * 10.0f;
            iwc iwcVar = owcVar.E;
            if (iwcVar.m0 != f25 || iwcVar.n0 != f26) {
                iwcVar.m0 = f25;
                iwcVar.n0 = f26;
                iwcVar.b(iwcVar.d0, iwcVar.g0);
            }
            hycVar.b0 = hycVar.c.getCardRotationX();
            hycVar.c0 = hycVar.c.getCardRotationY();
            ArrayList arrayList3 = hycVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                vxc vxcVar2 = (vxc) obj;
                gyc gycVar2 = (gyc) hycVar.f.get(vxcVar2.x0.address);
                if (gycVar2 != null) {
                    vxcVar2.k(gycVar2.R, true, gycVar2.H == 0 ? f : 1.0f);
                }
            }
            hycVar.invalidate();
            hycVar.M.invalidate();
            hycVar.N.invalidate();
            if (b3 || !hycVar.n.isEmpty() || hycVar.q0) {
                hycVar.postOnAnimation(this);
            } else {
                hycVar.N0 = j6;
            }
        }
    }
}
