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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class dyc implements Runnable {
    public final /* synthetic */ iyc a;

    public dyc(iyc iycVar) {
        this.a = iycVar;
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
        gyc gycVar;
        ml mlVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        wxc wxcVar;
        float f5;
        t69 y;
        double d;
        float f6;
        float f7;
        gyc gycVar2;
        float f8;
        float f9;
        boolean optBoolean;
        iyc iycVar = this.a;
        if (iycVar.b1 || !iycVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = iycVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        iycVar.N0 = uptimeMillis;
        if (iycVar.B()) {
            Iterator it = iycVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                hyc hycVar = (hyc) it.next();
                long j2 = j;
                boolean z3 = hycVar.K;
                gyc gycVar3 = hycVar.m;
                gyc gycVar4 = hycVar.i;
                String str = hycVar.a;
                gyc gycVar5 = hycVar.j;
                ml mlVar2 = hycVar.c;
                gyc gycVar6 = hycVar.g;
                gyc gycVar7 = hycVar.f;
                gyc gycVar8 = hycVar.e;
                gyc gycVar9 = hycVar.h;
                Iterator it2 = it;
                if (!z3) {
                    hycVar.K = true;
                    String string = iycVar.b ? null : iycVar.e.getString(str, null);
                    if (iycVar.c1 != null) {
                        TL_wallet.cardSticker S = iycVar.S(str);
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
                                iycVar.L(hycVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            iycVar.L(hycVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                mlVar = mlVar2;
                                gycVar = gycVar6;
                                try {
                                    gycVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    gycVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    hycVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * iycVar.Z0, ((float) jSONObject.getDouble("y")) * iycVar.a1, gycVar9.b};
                                    gycVar8.a(fArr[0]);
                                    gycVar7.a(fArr[1]);
                                    gycVar9.a(fArr[2]);
                                    hycVar.H = (byte) 2;
                                    long j3 = iycVar.O0 + 1;
                                    iycVar.O0 = j3;
                                    hycVar.I = j3;
                                    gycVar3.a(1.0f);
                                    if (hycVar.J == j2) {
                                        long j4 = iycVar.S0 + 1;
                                        iycVar.S0 = j4;
                                        hycVar.J = j4;
                                    }
                                    if (str.equals(iycVar.Q0)) {
                                        iycVar.U0 = hycVar;
                                        iycVar.T0 = hycVar;
                                        iycVar.V0 = 1.0f;
                                        iycVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (hycVar.b()) {
                                hycVar.a();
                            }
                            for (gyc gycVar10 : hycVar.s) {
                                z |= gycVar10.b(min);
                            }
                            b2 = hycVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(gycVar8.a + hycVar.n.a, gycVar7.a + hycVar.o.a, gycVar8.b, gycVar7.b);
                                if (hycVar.M || gycVar5.a >= 0.36f || t >= gl.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    hycVar.M = true;
                                    ArrayList arrayList2 = iycVar.n;
                                    float f10 = gycVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = gycVar7.b;
                                    eyc eycVar = new eyc();
                                    eycVar.a = f10;
                                    eycVar.b = f11;
                                    arrayList2.add(eycVar);
                                }
                                if (hycVar.L || gycVar5.a >= 0.22f || t >= gl.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    hycVar.L = true;
                                    gyc gycVar11 = hycVar.p;
                                    gycVar11.a(1.0f);
                                    gycVar11.b = 0.0f;
                                    gyc gycVar12 = iycVar.Q;
                                    boolean z4 = hycVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    gycVar12.d = f8;
                                    gycVar12.e = f9;
                                    gycVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    gyc gycVar13 = iycVar.R;
                                    float f13 = gycVar13.c;
                                    float f14 = gycVar8.b;
                                    f7 = 1.4f;
                                    gycVar13.c = (((f14 / iycVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    gyc gycVar14 = iycVar.S;
                                    float f15 = gycVar14.c;
                                    float f16 = gycVar7.b;
                                    gycVar14.c = (((f16 / iycVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            fyc fycVar = new fyc();
                                            float e = zo8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * gl.M(180.0f)) + gl.M(265.0f);
                                            fycVar.a = f14;
                                            fycVar.b = f16;
                                            double d2 = e;
                                            fycVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            fycVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            fycVar.e = (random.nextFloat() * gl.M(1.1f)) + gl.M(0.8f);
                                            fycVar.f = zo8.e(random, 0.35f, 0.7f);
                                            fycVar.g = random.nextFloat() * 360.0f;
                                            iycVar.T.add(fycVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(iycVar.R0)) {
                                        iycVar.Y(hycVar, false);
                                        iycVar.R0 = null;
                                    }
                                }
                                if (hycVar.Q || hycVar.k.a >= 0.3f) {
                                    gycVar2 = gycVar;
                                } else {
                                    hycVar.Q = true;
                                    gycVar2 = gycVar;
                                    gycVar2.c -= f7;
                                    iycVar.performHapticFeedback(3);
                                }
                                if (hycVar.Q && f6 < 0.5f && Math.abs(gycVar2.a - 1.0f) < 0.004f && Math.abs(gycVar2.c) < 0.02f) {
                                    hycVar.H = (byte) 2;
                                    gycVar8.a(gycVar8.b);
                                    gycVar7.a(gycVar7.b);
                                }
                                f2 = min;
                            } else {
                                gyc gycVar15 = gycVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float A = rw6.A(min, hycVar.b0, hycVar.W, 1.0f);
                                    hycVar.W = A;
                                    float f18 = 1.0f - A;
                                    float f19 = 1.0f - (f18 * f18);
                                    wxc j5 = iycVar.j(hycVar);
                                    float l = Utilities.l(A / 0.5f);
                                    if (j5 != null) {
                                        f3 = A;
                                        f17 = 1.0f;
                                        f4 = gl.S1(hycVar.c0, 1.0f, psb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = A;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = iycVar.b0(hycVar);
                                    if (b0 == null) {
                                        gycVar15.a((f17 - f19) * hycVar.Z);
                                        f2 = min;
                                        wxcVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        wxcVar = j5;
                                        float min2 = Math.min(gl.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), hycVar.X, hycVar.Y) * 0.28f);
                                        gycVar8.a(gl.S1(hycVar.X, b0.centerX(), f19));
                                        gycVar7.a(gl.S1(hycVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        gycVar15.a(gl.S1(1.0f, f4, f19) * psb.A(sin, 0.05f, 1.0f, gl.S1(hycVar.Z, (iycVar.f(hycVar) * (b0.width() / f4)) / iycVar.V(), f19)));
                                        gycVar5.a(sin * 0.8f);
                                        float f20 = hycVar.a0;
                                        gycVar4.a((iyc.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        gycVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        iycVar.g(hycVar);
                                        if (wxcVar != null) {
                                            wxcVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new zxc(wxcVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (gycVar15.a < 0.03f) {
                                            iycVar.g(hycVar);
                                        }
                                    }
                                    if (!hycVar.b()) {
                                        hycVar.R = true;
                                    } else if (hycVar.H == 0) {
                                        hycVar.R = false;
                                    }
                                    y = mlVar.y();
                                    if (y == null && y.l0) {
                                        t69 y2 = mlVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            hycVar.T = true;
                                        }
                                        boolean z5 = hycVar.S && !hycVar.T && hycVar.H == 2;
                                        if (hycVar.l.b == 0.0f && !z5 && y2 != null && i3 < 2) {
                                            mlVar.x0();
                                            mlVar.v0 = false;
                                            hycVar.S = false;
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
                            if (!hycVar.b()) {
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
                    gycVar = gycVar6;
                    if (hycVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = hycVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!hycVar.b()) {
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
                gycVar = gycVar6;
                if (hycVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = hycVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!hycVar.b()) {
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
            boolean Z = z2 | iycVar.Z(min);
            int size = iycVar.T.size();
            while (true) {
                size--;
                arrayList = iycVar.T;
                if (size < 0) {
                    break;
                }
                fyc fycVar2 = (fyc) arrayList.get(size);
                fycVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = fycVar2.c * exp;
                fycVar2.c = f21;
                float f22 = fycVar2.d * exp;
                fycVar2.d = f22;
                fycVar2.a = (f21 * min) + fycVar2.a;
                fycVar2.b = (f22 * min) + fycVar2.b;
                fycVar2.g = (min * 90.0f) + fycVar2.g;
                if (fycVar2.h >= fycVar2.f) {
                    iycVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = iycVar.n.size() - 1; size2 >= 0; size2--) {
                eyc eycVar2 = (eyc) iycVar.n.get(size2);
                float f23 = eycVar2.c + min;
                eycVar2.c = f23;
                if (f23 > 0.42f) {
                    iycVar.n.remove(size2);
                }
            }
            float f24 = iycVar.V0;
            if (f24 < 1.0f) {
                iycVar.V0 = rw6.A(min, iycVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                iycVar.e();
                Z = true;
            }
            Iterator it3 = iycVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((hyc) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            gyc gycVar16 = iycVar.O;
            gycVar16.b = ((iycVar.n0 && iycVar.p0 && gycVar16.b > 0.0f) || z6 || iycVar.g0) ? 1.0f : 0.0f;
            gyc gycVar17 = iycVar.P;
            boolean z7 = iycVar.u0;
            gycVar17.b = (z7 || z6 || iycVar.g0) ? 1.0f : 0.0f;
            boolean z8 = iycVar.g0;
            gyc gycVar18 = iycVar.d0;
            if (z8) {
                gycVar18.a(Math.min(66.0f, (60.0f * min) + gycVar18.a));
                gyc gycVar19 = iycVar.d0;
                if (gycVar19.a >= 66.0f) {
                    iycVar.g0 = false;
                    f = 0.0f;
                    gycVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                gycVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | gycVar18.b(min);
            }
            boolean b3 = b | iycVar.O.b(min) | iycVar.P.b(min) | iycVar.Q.b(min) | iycVar.R.b(min) | iycVar.S.b(min);
            iycVar.c.setStickerImpact(iycVar.Q.a);
            pwc pwcVar = iycVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, iycVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, iycVar.S.a));
            int i4 = pwcVar.c0;
            if (i4 == 0) {
                df4 df4Var = new df4();
                float[] fArr2 = new float[8];
                df4Var.d(1000, 600, 0.0f, 5.0f, false, fArr2);
                pwcVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                df4Var.d(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                pwcVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = pwcVar.d0 * max * 10.0f;
            jwc jwcVar = pwcVar.E;
            if (jwcVar.m0 != f25 || jwcVar.n0 != f26) {
                jwcVar.m0 = f25;
                jwcVar.n0 = f26;
                jwcVar.b(jwcVar.d0, jwcVar.g0);
            }
            iycVar.b0 = iycVar.c.getCardRotationX();
            iycVar.c0 = iycVar.c.getCardRotationY();
            ArrayList arrayList3 = iycVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                wxc wxcVar2 = (wxc) obj;
                hyc hycVar2 = (hyc) iycVar.f.get(wxcVar2.x0.address);
                if (hycVar2 != null) {
                    wxcVar2.k(hycVar2.R, true, hycVar2.H == 0 ? f : 1.0f);
                }
            }
            iycVar.invalidate();
            iycVar.M.invalidate();
            iycVar.N.invalidate();
            if (b3 || !iycVar.n.isEmpty() || iycVar.q0) {
                iycVar.postOnAnimation(this);
            } else {
                iycVar.N0 = j6;
            }
        }
    }
}
