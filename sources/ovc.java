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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ovc implements Runnable {
    public final /* synthetic */ tvc a;

    public ovc(tvc tvcVar) {
        this.a = tvcVar;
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
        rvc rvcVar;
        ml mlVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        hvc hvcVar;
        float f5;
        j49 y;
        double d;
        float f6;
        float f7;
        rvc rvcVar2;
        float f8;
        float f9;
        boolean optBoolean;
        tvc tvcVar = this.a;
        if (tvcVar.b1 || !tvcVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = tvcVar.N0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        tvcVar.N0 = uptimeMillis;
        if (tvcVar.B()) {
            Iterator it = tvcVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                svc svcVar = (svc) it.next();
                long j2 = j;
                boolean z3 = svcVar.K;
                rvc rvcVar3 = svcVar.m;
                rvc rvcVar4 = svcVar.i;
                String str = svcVar.a;
                rvc rvcVar5 = svcVar.j;
                ml mlVar2 = svcVar.c;
                rvc rvcVar6 = svcVar.g;
                rvc rvcVar7 = svcVar.f;
                rvc rvcVar8 = svcVar.e;
                rvc rvcVar9 = svcVar.h;
                Iterator it2 = it;
                if (!z3) {
                    svcVar.K = true;
                    String string = tvcVar.b ? null : tvcVar.e.getString(str, null);
                    if (tvcVar.c1 != null) {
                        TL_wallet.cardSticker S = tvcVar.S(str);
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
                                tvcVar.L(svcVar, mediaAreaCoordinates, optBoolean);
                            }
                            optBoolean = false;
                            tvcVar.L(svcVar, mediaAreaCoordinates, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                mlVar = mlVar2;
                                rvcVar = rvcVar6;
                                try {
                                    rvcVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    rvcVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    svcVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * tvcVar.Z0, ((float) jSONObject.getDouble("y")) * tvcVar.a1, rvcVar9.b};
                                    rvcVar8.a(fArr[0]);
                                    rvcVar7.a(fArr[1]);
                                    rvcVar9.a(fArr[2]);
                                    svcVar.H = (byte) 2;
                                    long j3 = tvcVar.O0 + 1;
                                    tvcVar.O0 = j3;
                                    svcVar.I = j3;
                                    rvcVar3.a(1.0f);
                                    if (svcVar.J == j2) {
                                        long j4 = tvcVar.S0 + 1;
                                        tvcVar.S0 = j4;
                                        svcVar.J = j4;
                                    }
                                    if (str.equals(tvcVar.Q0)) {
                                        tvcVar.U0 = svcVar;
                                        tvcVar.T0 = svcVar;
                                        tvcVar.V0 = 1.0f;
                                        tvcVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (svcVar.b()) {
                                svcVar.a();
                            }
                            for (rvc rvcVar10 : svcVar.s) {
                                z |= rvcVar10.b(min);
                            }
                            b2 = svcVar.H;
                            if (b2 == 1) {
                                float t = Utilities.t(rvcVar8.a + svcVar.n.a, rvcVar7.a + svcVar.o.a, rvcVar8.b, rvcVar7.b);
                                if (svcVar.M || rvcVar5.a >= 0.36f || t >= gl.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    svcVar.M = true;
                                    ArrayList arrayList2 = tvcVar.n;
                                    float f10 = rvcVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = rvcVar7.b;
                                    pvc pvcVar = new pvc();
                                    pvcVar.a = f10;
                                    pvcVar.b = f11;
                                    arrayList2.add(pvcVar);
                                }
                                if (svcVar.L || rvcVar5.a >= 0.22f || t >= gl.M(12.0f)) {
                                    f6 = t;
                                    f7 = 1.4f;
                                } else {
                                    svcVar.L = true;
                                    rvc rvcVar11 = svcVar.p;
                                    rvcVar11.a(1.0f);
                                    rvcVar11.b = 0.0f;
                                    rvc rvcVar12 = tvcVar.Q;
                                    boolean z4 = svcVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    rvcVar12.d = f8;
                                    rvcVar12.e = f9;
                                    rvcVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    rvc rvcVar13 = tvcVar.R;
                                    float f13 = rvcVar13.c;
                                    float f14 = rvcVar8.b;
                                    f7 = 1.4f;
                                    rvcVar13.c = (((f14 / tvcVar.Z0) - 0.5f) * 2.0f * f12) + f13;
                                    rvc rvcVar14 = tvcVar.S;
                                    float f15 = rvcVar14.c;
                                    float f16 = rvcVar7.b;
                                    rvcVar14.c = (((f16 / tvcVar.a1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            qvc qvcVar = new qvc();
                                            float e = km8.e(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * gl.M(180.0f)) + gl.M(265.0f);
                                            qvcVar.a = f14;
                                            qvcVar.b = f16;
                                            double d2 = e;
                                            qvcVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            qvcVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            qvcVar.e = (random.nextFloat() * gl.M(1.1f)) + gl.M(0.8f);
                                            qvcVar.f = km8.e(random, 0.35f, 0.7f);
                                            qvcVar.g = random.nextFloat() * 360.0f;
                                            tvcVar.T.add(qvcVar);
                                            i2++;
                                            t = t;
                                        }
                                    }
                                    f6 = t;
                                    if (str.equals(tvcVar.R0)) {
                                        tvcVar.Y(svcVar, false);
                                        tvcVar.R0 = null;
                                    }
                                }
                                if (svcVar.Q || svcVar.k.a >= 0.3f) {
                                    rvcVar2 = rvcVar;
                                } else {
                                    svcVar.Q = true;
                                    rvcVar2 = rvcVar;
                                    rvcVar2.c -= f7;
                                    tvcVar.performHapticFeedback(3);
                                }
                                if (svcVar.Q && f6 < 0.5f && Math.abs(rvcVar2.a - 1.0f) < 0.004f && Math.abs(rvcVar2.c) < 0.02f) {
                                    svcVar.H = (byte) 2;
                                    rvcVar8.a(rvcVar8.b);
                                    rvcVar7.a(rvcVar7.b);
                                }
                                f2 = min;
                            } else {
                                rvc rvcVar15 = rvcVar;
                                if (b2 == 4) {
                                    float f17 = 1.0f;
                                    float z5 = uv6.z(min, svcVar.b0, svcVar.W, 1.0f);
                                    svcVar.W = z5;
                                    float f18 = 1.0f - z5;
                                    float f19 = 1.0f - (f18 * f18);
                                    hvc j5 = tvcVar.j(svcVar);
                                    float l = Utilities.l(z5 / 0.5f);
                                    if (j5 != null) {
                                        f3 = z5;
                                        f17 = 1.0f;
                                        f4 = gl.S1(svcVar.c0, 1.0f, mqb.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = z5;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = tvcVar.b0(svcVar);
                                    if (b0 == null) {
                                        rvcVar15.a((f17 - f19) * svcVar.Z);
                                        f2 = min;
                                        hvcVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f19 * 3.141592653589793d);
                                        f2 = min;
                                        hvcVar = j5;
                                        float min2 = Math.min(gl.M(90.0f), Utilities.t(b0.centerX(), b0.centerY(), svcVar.X, svcVar.Y) * 0.28f);
                                        rvcVar8.a(gl.S1(svcVar.X, b0.centerX(), f19));
                                        rvcVar7.a(gl.S1(svcVar.Y, b0.centerY(), f19) - ((((1.0f - f19) * 2.0f) * f19) * min2));
                                        rvcVar15.a(gl.S1(1.0f, f4, f19) * mqb.z(sin, 0.05f, 1.0f, gl.S1(svcVar.Z, (tvcVar.f(svcVar) * (b0.width() / f4)) / tvcVar.V(), f19)));
                                        rvcVar5.a(sin * 0.8f);
                                        float f20 = svcVar.a0;
                                        rvcVar4.a((tvc.c(-f20) * f19) + f20);
                                        f5 = 1.0f;
                                        rvcVar3.a(Utilities.l(1.0f - ((f19 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        tvcVar.g(svcVar);
                                        if (hvcVar != null) {
                                            hvcVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new kvc(hvcVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (rvcVar15.a < 0.03f) {
                                            tvcVar.g(svcVar);
                                        }
                                    }
                                    if (!svcVar.b()) {
                                        svcVar.R = true;
                                    } else if (svcVar.H == 0) {
                                        svcVar.R = false;
                                    }
                                    y = mlVar.y();
                                    if (y == null && y.l0) {
                                        j49 y2 = mlVar.y();
                                        int i3 = y2 == null ? 0 : y2.b0;
                                        if (i3 >= 2) {
                                            svcVar.T = true;
                                        }
                                        boolean z6 = svcVar.S && !svcVar.T && svcVar.H == 2;
                                        if (svcVar.l.b == 0.0f && !z6 && y2 != null && i3 < 2) {
                                            mlVar.x0();
                                            mlVar.v0 = false;
                                            svcVar.S = false;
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
                            if (!svcVar.b()) {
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
                    rvcVar = rvcVar6;
                    if (svcVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = svcVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!svcVar.b()) {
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
                rvcVar = rvcVar6;
                if (svcVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = svcVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!svcVar.b()) {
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
            boolean Z = z2 | tvcVar.Z(min);
            int size = tvcVar.T.size();
            while (true) {
                size--;
                arrayList = tvcVar.T;
                if (size < 0) {
                    break;
                }
                qvc qvcVar2 = (qvc) arrayList.get(size);
                qvcVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f21 = qvcVar2.c * exp;
                qvcVar2.c = f21;
                float f22 = qvcVar2.d * exp;
                qvcVar2.d = f22;
                qvcVar2.a = (f21 * min) + qvcVar2.a;
                qvcVar2.b = (f22 * min) + qvcVar2.b;
                qvcVar2.g = (min * 90.0f) + qvcVar2.g;
                if (qvcVar2.h >= qvcVar2.f) {
                    tvcVar.T.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = tvcVar.n.size() - 1; size2 >= 0; size2--) {
                pvc pvcVar2 = (pvc) tvcVar.n.get(size2);
                float f23 = pvcVar2.c + min;
                pvcVar2.c = f23;
                if (f23 > 0.42f) {
                    tvcVar.n.remove(size2);
                }
            }
            float f24 = tvcVar.V0;
            if (f24 < 1.0f) {
                tvcVar.V0 = uv6.z(min, tvcVar.Y0 ? 0.45f : 1.2f, f24, 1.0f);
                tvcVar.e();
                Z = true;
            }
            Iterator it3 = tvcVar.f.values().iterator();
            boolean z7 = false;
            while (it3.hasNext()) {
                if (((svc) it3.next()).H == 5) {
                    z7 = true;
                }
            }
            rvc rvcVar16 = tvcVar.O;
            rvcVar16.b = ((tvcVar.n0 && tvcVar.p0 && rvcVar16.b > 0.0f) || z7 || tvcVar.g0) ? 1.0f : 0.0f;
            rvc rvcVar17 = tvcVar.P;
            boolean z8 = tvcVar.u0;
            rvcVar17.b = (z8 || z7 || tvcVar.g0) ? 1.0f : 0.0f;
            boolean z9 = tvcVar.g0;
            rvc rvcVar18 = tvcVar.d0;
            if (z9) {
                rvcVar18.a(Math.min(66.0f, (60.0f * min) + rvcVar18.a));
                rvc rvcVar19 = tvcVar.d0;
                if (rvcVar19.a >= 66.0f) {
                    tvcVar.g0 = false;
                    f = 0.0f;
                    rvcVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                rvcVar18.b = z8 ? 28.0f : 0.0f;
                b = Z | rvcVar18.b(min);
            }
            boolean b3 = b | tvcVar.O.b(min) | tvcVar.P.b(min) | tvcVar.Q.b(min) | tvcVar.R.b(min) | tvcVar.S.b(min);
            tvcVar.c.setStickerImpact(tvcVar.Q.a);
            auc aucVar = tvcVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, tvcVar.R.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, tvcVar.S.a));
            int i4 = aucVar.c0;
            if (i4 == 0) {
                f0c f0cVar = new f0c();
                float[] fArr2 = new float[8];
                f0cVar.a(1000, 600, 0.0f, 5.0f, false, fArr2);
                aucVar.d0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                f0cVar.a(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                aucVar.c0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f25 = i4 * max2 * 10.0f;
            float f26 = aucVar.d0 * max * 10.0f;
            utc utcVar = aucVar.E;
            if (utcVar.m0 != f25 || utcVar.n0 != f26) {
                utcVar.m0 = f25;
                utcVar.n0 = f26;
                utcVar.b(utcVar.d0, utcVar.g0);
            }
            tvcVar.b0 = tvcVar.c.getCardRotationX();
            tvcVar.c0 = tvcVar.c.getCardRotationY();
            ArrayList arrayList3 = tvcVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                hvc hvcVar2 = (hvc) obj;
                svc svcVar2 = (svc) tvcVar.f.get(hvcVar2.x0.address);
                if (svcVar2 != null) {
                    hvcVar2.k(svcVar2.R, true, svcVar2.H == 0 ? f : 1.0f);
                }
            }
            tvcVar.invalidate();
            tvcVar.M.invalidate();
            tvcVar.N.invalidate();
            if (b3 || !tvcVar.n.isEmpty() || tvcVar.q0) {
                tvcVar.postOnAnimation(this);
            } else {
                tvcVar.N0 = j6;
            }
        }
    }
}
