// default package

import android.app.NotificationManager;
import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class o6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o6a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0147 A[LOOP:1: B:32:0x0145->B:33:0x0147, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0475  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ArrayList arrayList;
        float f;
        boolean b;
        int i;
        boolean z;
        w1g w1gVar;
        vm vmVar;
        byte b2;
        float f2;
        float f3;
        float f4;
        o1g o1gVar;
        float f5;
        a79 x;
        double d;
        float f6;
        float f7;
        w1g w1gVar2;
        float f8;
        float f9;
        boolean optBoolean;
        y1g y1gVar = (y1g) this.b;
        if (y1gVar.e1 || !y1gVar.isAttachedToWindow()) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = 0;
        float min = y1gVar.Q0 == 0 ? 0.016666668f : Math.min(0.032f, (uptimeMillis - r4) / 1000.0f);
        y1gVar.Q0 = uptimeMillis;
        if (y1gVar.B()) {
            Iterator it = y1gVar.f.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                x1g x1gVar = (x1g) it.next();
                long j2 = j;
                boolean z3 = x1gVar.K;
                w1g w1gVar3 = x1gVar.m;
                w1g w1gVar4 = x1gVar.i;
                String str = x1gVar.a;
                w1g w1gVar5 = x1gVar.j;
                vm vmVar2 = x1gVar.c;
                w1g w1gVar6 = x1gVar.g;
                w1g w1gVar7 = x1gVar.f;
                w1g w1gVar8 = x1gVar.e;
                w1g w1gVar9 = x1gVar.h;
                Iterator it2 = it;
                if (!z3) {
                    x1gVar.K = true;
                    String string = y1gVar.b ? null : y1gVar.e.getString(str, null);
                    if (y1gVar.f1 != null) {
                        pud S = y1gVar.S(str);
                        if (S != null) {
                            s9c s9cVar = S.coordinates;
                            if (string == null) {
                                z = z2;
                            } else {
                                z = z2;
                                try {
                                    optBoolean = new JSONObject(string).optBoolean("q");
                                } catch (Exception unused) {
                                }
                                y1gVar.L(x1gVar, s9cVar, optBoolean);
                            }
                            optBoolean = false;
                            y1gVar.L(x1gVar, s9cVar, optBoolean);
                        }
                    } else {
                        z = z2;
                        if (string != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(string);
                                vmVar = vmVar2;
                                w1gVar = w1gVar6;
                                try {
                                    w1gVar9.a((float) jSONObject.optDouble("s", 1.0d));
                                    w1gVar4.a((float) jSONObject.optDouble("r", 0.0d));
                                    x1gVar.N = jSONObject.optBoolean("q");
                                    float[] fArr = {((float) jSONObject.getDouble("x")) * y1gVar.c1, ((float) jSONObject.getDouble("y")) * y1gVar.d1, w1gVar9.b};
                                    w1gVar8.a(fArr[0]);
                                    w1gVar7.a(fArr[1]);
                                    w1gVar9.a(fArr[2]);
                                    x1gVar.H = (byte) 2;
                                    long j3 = y1gVar.R0 + 1;
                                    y1gVar.R0 = j3;
                                    x1gVar.I = j3;
                                    w1gVar3.a(1.0f);
                                    if (x1gVar.J == j2) {
                                        long j4 = y1gVar.V0 + 1;
                                        y1gVar.V0 = j4;
                                        x1gVar.J = j4;
                                    }
                                    if (str.equals(y1gVar.T0)) {
                                        y1gVar.X0 = x1gVar;
                                        y1gVar.W0 = x1gVar;
                                        y1gVar.Y0 = 1.0f;
                                        y1gVar.e();
                                    }
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                            if (x1gVar.b()) {
                                x1gVar.a();
                            }
                            for (w1g w1gVar10 : x1gVar.s) {
                                z |= w1gVar10.b(min);
                            }
                            b2 = x1gVar.H;
                            if (b2 == 1) {
                                float u = Utilities.u(w1gVar8.a + x1gVar.n.a, w1gVar7.a + x1gVar.o.a, w1gVar8.b, w1gVar7.b);
                                if (x1gVar.M || w1gVar5.a >= 0.36f || u >= pm.M(24.0f)) {
                                    d = 3.141592653589793d;
                                } else {
                                    x1gVar.M = true;
                                    ArrayList arrayList2 = y1gVar.n;
                                    float f10 = w1gVar8.b;
                                    d = 3.141592653589793d;
                                    float f11 = w1gVar7.b;
                                    u1g u1gVar = new u1g();
                                    u1gVar.a = f10;
                                    u1gVar.b = f11;
                                    arrayList2.add(u1gVar);
                                }
                                if (x1gVar.L || w1gVar5.a >= 0.22f || u >= pm.M(12.0f)) {
                                    f6 = u;
                                    f7 = 1.4f;
                                } else {
                                    x1gVar.L = true;
                                    w1g w1gVar11 = x1gVar.p;
                                    w1gVar11.a(1.0f);
                                    w1gVar11.b = 0.0f;
                                    w1g w1gVar12 = y1gVar.T;
                                    boolean z4 = x1gVar.P;
                                    if (z4) {
                                        f8 = 420.0f;
                                        f9 = 0.38f;
                                    } else {
                                        f8 = 260.0f;
                                        f9 = 0.85f;
                                    }
                                    w1gVar12.d = f8;
                                    w1gVar12.e = f9;
                                    w1gVar12.c -= z4 ? 0.75f : 0.28f;
                                    float f12 = z4 ? 3.4f : 1.4f;
                                    w1g w1gVar13 = y1gVar.U;
                                    float f13 = w1gVar13.c;
                                    float f14 = w1gVar8.b;
                                    f7 = 1.4f;
                                    w1gVar13.c = (((f14 / y1gVar.c1) - 0.5f) * 2.0f * f12) + f13;
                                    w1g w1gVar14 = y1gVar.V;
                                    float f15 = w1gVar14.c;
                                    float f16 = w1gVar7.b;
                                    w1gVar14.c = (((f16 / y1gVar.d1) - 0.5f) * 2.0f * f12) + f15;
                                    if (z4) {
                                        Random random = new Random();
                                        int i2 = 0;
                                        while (i2 < 14) {
                                            v1g v1gVar = new v1g();
                                            float f17 = qp8.f(random, 0.35f, (float) ((i2 / 14.0f) * d * 2.0d));
                                            float nextFloat = (random.nextFloat() * pm.M(180.0f)) + pm.M(265.0f);
                                            v1gVar.a = f14;
                                            v1gVar.b = f16;
                                            double d2 = f17;
                                            v1gVar.c = ((float) Math.cos(d2)) * nextFloat;
                                            v1gVar.d = ((float) Math.sin(d2)) * nextFloat;
                                            v1gVar.e = (random.nextFloat() * pm.M(1.1f)) + pm.M(0.8f);
                                            v1gVar.f = qp8.f(random, 0.35f, 0.7f);
                                            v1gVar.g = random.nextFloat() * 360.0f;
                                            y1gVar.W.add(v1gVar);
                                            i2++;
                                            u = u;
                                        }
                                    }
                                    f6 = u;
                                    if (str.equals(y1gVar.U0)) {
                                        y1gVar.Y(x1gVar, false);
                                        y1gVar.U0 = null;
                                    }
                                }
                                if (x1gVar.Q || x1gVar.k.a >= 0.3f) {
                                    w1gVar2 = w1gVar;
                                } else {
                                    x1gVar.Q = true;
                                    w1gVar2 = w1gVar;
                                    w1gVar2.c -= f7;
                                    y1gVar.performHapticFeedback(3);
                                }
                                if (x1gVar.Q && f6 < 0.5f && Math.abs(w1gVar2.a - 1.0f) < 0.004f && Math.abs(w1gVar2.c) < 0.02f) {
                                    x1gVar.H = (byte) 2;
                                    w1gVar8.a(w1gVar8.b);
                                    w1gVar7.a(w1gVar7.b);
                                }
                                f2 = min;
                            } else {
                                w1g w1gVar15 = w1gVar;
                                if (b2 == 4) {
                                    float f18 = 1.0f;
                                    float d3 = dd8.d(min, x1gVar.b0, x1gVar.W, 1.0f);
                                    x1gVar.W = d3;
                                    float f19 = 1.0f - d3;
                                    float f20 = 1.0f - (f19 * f19);
                                    o1g j5 = y1gVar.j(x1gVar);
                                    float l = Utilities.l(d3 / 0.5f);
                                    if (j5 != null) {
                                        f3 = d3;
                                        f18 = 1.0f;
                                        f4 = pm.V1(x1gVar.c0, 1.0f, loa.B(l, 2.0f, 3.0f, l * l));
                                        j5.setScaleX(f4);
                                        j5.setScaleY(f4);
                                    } else {
                                        f3 = d3;
                                        f4 = 1.0f;
                                    }
                                    RectF b0 = y1gVar.b0(x1gVar);
                                    if (b0 == null) {
                                        w1gVar15.a((f18 - f20) * x1gVar.Z);
                                        f2 = min;
                                        o1gVar = j5;
                                        f5 = 1.0f;
                                    } else {
                                        float sin = (float) Math.sin(f20 * 3.141592653589793d);
                                        f2 = min;
                                        o1gVar = j5;
                                        float min2 = Math.min(pm.M(90.0f), Utilities.u(b0.centerX(), b0.centerY(), x1gVar.X, x1gVar.Y) * 0.28f);
                                        w1gVar8.a(pm.V1(x1gVar.X, b0.centerX(), f20));
                                        w1gVar7.a(pm.V1(x1gVar.Y, b0.centerY(), f20) - ((((1.0f - f20) * 2.0f) * f20) * min2));
                                        w1gVar15.a(pm.V1(1.0f, f4, f20) * loa.A(sin, 0.05f, 1.0f, pm.V1(x1gVar.Z, (y1gVar.f(x1gVar) * (b0.width() / f4)) / y1gVar.V(), f20)));
                                        w1gVar5.a(sin * 0.8f);
                                        float f21 = x1gVar.a0;
                                        w1gVar4.a((y1g.c(-f21) * f20) + f21);
                                        f5 = 1.0f;
                                        w1gVar3.a(Utilities.l(1.0f - ((f20 - 0.35f) / 0.4f)));
                                    }
                                    if (f3 >= f5) {
                                        y1gVar.g(x1gVar);
                                        if (o1gVar != null) {
                                            o1gVar.animate().scaleX(0.955f).scaleY(0.955f).setDuration(70L).setInterpolator(null).withEndAction(new r1g(o1gVar, (byte) 1)).start();
                                        }
                                    }
                                } else {
                                    f2 = min;
                                    if (b2 == 5) {
                                        if (w1gVar15.a < 0.03f) {
                                            y1gVar.g(x1gVar);
                                        }
                                    }
                                    if (!x1gVar.b()) {
                                        x1gVar.R = true;
                                    } else if (x1gVar.H == 0) {
                                        x1gVar.R = false;
                                    }
                                    x = vmVar.x();
                                    if (x == null && x.m0) {
                                        a79 x2 = vmVar.x();
                                        int i3 = x2 == null ? 0 : x2.e0;
                                        if (i3 >= 2) {
                                            x1gVar.T = true;
                                        }
                                        boolean z5 = x1gVar.S && !x1gVar.T && x1gVar.H == 2;
                                        if (x1gVar.l.b == 0.0f && !z5 && x2 != null && i3 < 2) {
                                            vmVar.v0();
                                            vmVar.y0 = false;
                                            x1gVar.S = false;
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
                            if (!x1gVar.b()) {
                            }
                            x = vmVar.x();
                            if (x == null) {
                            }
                            z2 = z;
                            j = j2;
                            it = it2;
                            min = f2;
                        }
                    }
                    vmVar = vmVar2;
                    w1gVar = w1gVar6;
                    if (x1gVar.b()) {
                    }
                    while (r6 < r5) {
                    }
                    b2 = x1gVar.H;
                    if (b2 == 1) {
                    }
                    z = true;
                    if (!x1gVar.b()) {
                    }
                    x = vmVar.x();
                    if (x == null) {
                    }
                    z2 = z;
                    j = j2;
                    it = it2;
                    min = f2;
                }
                z = z2;
                vmVar = vmVar2;
                w1gVar = w1gVar6;
                if (x1gVar.b()) {
                }
                while (r6 < r5) {
                }
                b2 = x1gVar.H;
                if (b2 == 1) {
                }
                z = true;
                if (!x1gVar.b()) {
                }
                x = vmVar.x();
                if (x == null) {
                }
                z2 = z;
                j = j2;
                it = it2;
                min = f2;
            }
            long j6 = j;
            boolean Z = z2 | y1gVar.Z(min);
            int size = y1gVar.W.size();
            while (true) {
                size--;
                arrayList = y1gVar.W;
                if (size < 0) {
                    break;
                }
                v1g v1gVar2 = (v1g) arrayList.get(size);
                v1gVar2.h += min;
                float exp = (float) Math.exp((-2.4f) * min);
                float f22 = v1gVar2.c * exp;
                v1gVar2.c = f22;
                float f23 = v1gVar2.d * exp;
                v1gVar2.d = f23;
                v1gVar2.a = (f22 * min) + v1gVar2.a;
                v1gVar2.b = (f23 * min) + v1gVar2.b;
                v1gVar2.g = (min * 90.0f) + v1gVar2.g;
                if (v1gVar2.h >= v1gVar2.f) {
                    y1gVar.W.remove(size);
                }
            }
            if (!arrayList.isEmpty()) {
                Z = true;
            }
            for (int size2 = y1gVar.n.size() - 1; size2 >= 0; size2--) {
                u1g u1gVar2 = (u1g) y1gVar.n.get(size2);
                float f24 = u1gVar2.c + min;
                u1gVar2.c = f24;
                if (f24 > 0.42f) {
                    y1gVar.n.remove(size2);
                }
            }
            float f25 = y1gVar.Y0;
            if (f25 < 1.0f) {
                y1gVar.Y0 = dd8.d(min, y1gVar.b1 ? 0.45f : 1.2f, f25, 1.0f);
                y1gVar.e();
                Z = true;
            }
            Iterator it3 = y1gVar.f.values().iterator();
            boolean z6 = false;
            while (it3.hasNext()) {
                if (((x1g) it3.next()).H == 5) {
                    z6 = true;
                }
            }
            w1g w1gVar16 = y1gVar.R;
            w1gVar16.b = ((y1gVar.q0 && y1gVar.s0 && w1gVar16.b > 0.0f) || z6 || y1gVar.j0) ? 1.0f : 0.0f;
            w1g w1gVar17 = y1gVar.S;
            boolean z7 = y1gVar.x0;
            w1gVar17.b = (z7 || z6 || y1gVar.j0) ? 1.0f : 0.0f;
            boolean z8 = y1gVar.j0;
            w1g w1gVar18 = y1gVar.g0;
            if (z8) {
                w1gVar18.a(Math.min(66.0f, (60.0f * min) + w1gVar18.a));
                w1g w1gVar19 = y1gVar.g0;
                if (w1gVar19.a >= 66.0f) {
                    y1gVar.j0 = false;
                    f = 0.0f;
                    w1gVar19.a(0.0f);
                } else {
                    f = 0.0f;
                }
                b = true;
            } else {
                f = 0.0f;
                w1gVar18.b = z7 ? 28.0f : 0.0f;
                b = Z | w1gVar18.b(min);
            }
            boolean b3 = b | y1gVar.R.b(min) | y1gVar.S.b(min) | y1gVar.T.b(min) | y1gVar.U.b(min) | y1gVar.V.b(min);
            y1gVar.c.setStickerImpact(y1gVar.T.a);
            i0g i0gVar = y1gVar.c;
            float max = Math.max(-1.0f, Math.min(1.0f, y1gVar.U.a));
            float max2 = Math.max(-1.0f, Math.min(1.0f, y1gVar.V.a));
            int i4 = i0gVar.g0;
            if (i4 == 0) {
                o4f o4fVar = new o4f((byte) 3);
                float[] fArr2 = new float[8];
                o4fVar.e(1000, 600, 0.0f, 5.0f, false, fArr2);
                i0gVar.h0 = Math.hypot((double) (fArr2[2] - fArr2[4]), (double) (fArr2[3] - fArr2[5])) < Math.hypot((double) (fArr2[0] - fArr2[6]), (double) (fArr2[1] - fArr2[7])) ? 1 : -1;
                o4fVar.e(1000, 600, 5.0f, 0.0f, false, fArr2);
                i = 0;
                int i5 = Math.hypot((double) (fArr2[4] - fArr2[6]), (double) (fArr2[5] - fArr2[7])) < Math.hypot((double) (fArr2[0] - fArr2[2]), (double) (fArr2[1] - fArr2[3])) ? 1 : -1;
                i0gVar.g0 = i5;
                i4 = i5;
            } else {
                i = 0;
            }
            float f26 = i4 * max2 * 10.0f;
            float f27 = i0gVar.h0 * max * 10.0f;
            c0g c0gVar = i0gVar.H;
            if (c0gVar.p0 != f26 || c0gVar.q0 != f27) {
                c0gVar.p0 = f26;
                c0gVar.q0 = f27;
                c0gVar.b(c0gVar.g0, c0gVar.j0);
            }
            y1gVar.e0 = y1gVar.c.getCardRotationX();
            y1gVar.f0 = y1gVar.c.getCardRotationY();
            ArrayList arrayList3 = y1gVar.h;
            int size3 = arrayList3.size();
            int i6 = i;
            while (i6 < size3) {
                Object obj = arrayList3.get(i6);
                i6++;
                o1g o1gVar2 = (o1g) obj;
                x1g x1gVar2 = (x1g) y1gVar.f.get(o1gVar2.B0.address);
                if (x1gVar2 != null) {
                    o1gVar2.k(x1gVar2.R, true, x1gVar2.H == 0 ? f : 1.0f);
                }
            }
            y1gVar.invalidate();
            y1gVar.P.invalidate();
            y1gVar.Q.invalidate();
            if (b3 || !y1gVar.n.isEmpty() || y1gVar.t0) {
                y1gVar.postOnAnimation(this);
            } else {
                y1gVar.Q0 = j6;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03a4  */
    /* JADX WARN: Type inference failed for: r2v24, types: [k52] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        lab labVar;
        q8b q8bVar;
        e9 e9Var;
        r38 r38Var;
        mab mabVar;
        mab mabVar2;
        ArrayList arrayList;
        mab mabVar3;
        boolean z;
        float height;
        qi8 qi8Var;
        ph8 ph8Var;
        int i;
        float M;
        di8 di8Var;
        int i2;
        byte b = this.a;
        byte b2 = 21;
        char c = 1;
        final byte b3 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                q6a q6aVar = (q6a) obj;
                String str = q6aVar.h2;
                if (str != null) {
                    q6aVar.W0(q6aVar.l2, str, false);
                    break;
                }
                break;
            case 1:
                u8a u8aVar = (u8a) obj;
                u8aVar.a();
                RectF rectF = u8aVar.r;
                u8aVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                pm.i3(u8aVar.H, 1000L);
                break;
            case 2:
                tia tiaVar = (tia) obj;
                zg0 zg0Var = tiaVar.b;
                if (zg0Var == null) {
                    zg0Var = new zg0(tiaVar, (byte) 4);
                    tiaVar.b = zg0Var;
                }
                int i3 = tiaVar.c + 1;
                tiaVar.c = i3;
                zg0Var.b = i3;
                tiaVar.postDelayed(zg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                break;
            case 3:
                nma nmaVar = (nma) obj;
                RectF rectF2 = nmaVar.s;
                nmaVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                pm.i3(nmaVar.J, 1000L);
                break;
            case 4:
                ShutterButton shutterButton = (ShutterButton) obj;
                gna gnaVar = shutterButton.e;
                if (gnaVar != null) {
                    final l52 l52Var = (l52) gnaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = l52Var.e;
                    s12 s12Var = chatAttachAlertPhotoLayout.d;
                    v52 v52Var = chatAttachAlertPhotoLayout.j0;
                    byte b4 = s12Var.c2;
                    e eVar = s12Var.n1;
                    if ((b4 == 2 || (eVar instanceof wu1)) && !chatAttachAlertPhotoLayout.H0 && !s12Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !s12Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.R();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                loa.v(null, 2131749197, new j41(chatAttachAlertPhotoLayout.h0, l52Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                for (int i4 = 0; i4 < 2; i4++) {
                                    chatAttachAlertPhotoLayout.k0[i4].animate().alpha(0.0f).translationX(pm.M(30.0f)).setDuration(150L).setInterpolator(t43.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-pm.M(30.0f)).setDuration(150L);
                                t43 t43Var = t43.f;
                                duration.setInterpolator(t43Var).start();
                                chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                                e eVar2 = s12Var.n1;
                                l52Var.a = pm.t0((eVar2 instanceof wu1) && ((wu1) eVar2).B());
                                pm.W3(v52Var, true);
                                v52Var.setText(pm.h0(0, true, false));
                                chatAttachAlertPhotoLayout.v0 = 0;
                                chatAttachAlertPhotoLayout.w0 = new Runnable() { // from class: k52
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        l52 l52Var2 = l52Var;
                                        switch (b5) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = l52Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i5 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i5;
                                                    chatAttachAlertPhotoLayout2.j0.setText(pm.h0(i5, true, false));
                                                    pm.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    break;
                                                }
                                                break;
                                            default:
                                                pm.i3(l52Var2.e.w0, 1000L);
                                                break;
                                        }
                                    }
                                };
                                pm.h2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                File file = l52Var.a;
                                boolean z2 = s12Var.c2 != 0;
                                xc1 xc1Var = new xc1((Object) l52Var, (byte) 18);
                                final char c2 = c == true ? 1 : 0;
                                cameraController.recordVideo(cameraSessionObject, file, z2, xc1Var, new Runnable() { // from class: k52
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = c2;
                                        l52 l52Var2 = l52Var;
                                        switch (b5) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = l52Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i5 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i5;
                                                    chatAttachAlertPhotoLayout2.j0.setText(pm.h0(i5, true, false));
                                                    pm.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    break;
                                                }
                                                break;
                                            default:
                                                pm.i3(l52Var2.e.w0, 1000L);
                                                break;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.h0);
                                chatAttachAlertPhotoLayout.z0.a(hna.b);
                                chatAttachAlertPhotoLayout.h0.runHaptic();
                                break;
                            } else {
                                chatAttachAlertPhotoLayout.l1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            }
                        }
                    }
                    shutterButton.w = false;
                    break;
                }
                break;
            case 5:
                gya gyaVar = (gya) obj;
                try {
                    fya fyaVar = gyaVar.a;
                    if (fyaVar != null) {
                        fyaVar.g();
                        gyaVar.invalidate();
                        break;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
                break;
            case 6:
                ((t4b) obj).e0.animate().alpha(1.0f).setDuration(230L);
                break;
            case 7:
                long currentTimeMillis = System.currentTimeMillis();
                v4b v4bVar = (v4b) obj;
                int[][] iArr = v4bVar.f;
                int[][] iArr2 = v4bVar.e;
                long[][] jArr = v4bVar.d;
                long[][] jArr2 = v4bVar.c;
                RandomAccessFile randomAccessFile = v4bVar.r;
                or5 or5Var = v4bVar.s;
                if (Math.abs(currentTimeMillis - v4bVar.b) >= 2000) {
                    v4bVar.b = currentTimeMillis;
                    try {
                        or5Var.b();
                        int i5 = 0;
                        while (i5 < 3) {
                            int i6 = 0;
                            while (i6 < 7) {
                                or5Var.write(v4bVar.k(jArr2[i5][i6]), 0, 8);
                                int[][] iArr3 = iArr2;
                                or5Var.write(v4bVar.k(jArr[i5][i6]), 0, 8);
                                or5Var.write(v4bVar.j(iArr3[i5][i6]), 0, 4);
                                or5Var.write(v4bVar.j(iArr[i5][i6]), 0, 4);
                                i6++;
                                iArr2 = iArr3;
                            }
                            or5Var.write(v4bVar.j(v4bVar.n[i5]), 0, 4);
                            or5Var.write(v4bVar.k(v4bVar.h[i5]), 0, 8);
                            i5++;
                            iArr2 = iArr2;
                        }
                        int[][] iArr4 = iArr2;
                        int i7 = 0;
                        while (i7 < 3) {
                            or5 or5Var2 = or5Var;
                            or5Var2.write(v4bVar.k(jArr2[i7][7]), 0, 8);
                            or5Var2.write(v4bVar.k(jArr[i7][7]), 0, 8);
                            or5Var2.write(v4bVar.j(iArr4[i7][7]), 0, 4);
                            or5Var2.write(v4bVar.j(iArr[i7][7]), 0, 4);
                            i7++;
                            or5Var = or5Var2;
                        }
                        or5 or5Var3 = or5Var;
                        randomAccessFile.seek(0L);
                        randomAccessFile.write(or5Var3.a, 0, or5Var3.b);
                        randomAccessFile.getFD().sync();
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 8:
                r5b r5bVar = (r5b) obj;
                View view = r5bVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    break;
                } else {
                    r5bVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    break;
                }
            case 9:
                ((veb) obj).P0 = false;
                break;
            case 10:
                n9b n9bVar = (n9b) obj;
                n9bVar.b = false;
                n9bVar.invalidate();
                break;
            case 11:
                qab qabVar = (qab) obj;
                TreeMap treeMap = qabVar.t;
                if (!qabVar.i && (labVar = qabVar.y) != null && qabVar.m >= 0) {
                    int c3 = qab.c(labVar.get());
                    boolean z3 = qabVar.n;
                    int i8 = qabVar.m;
                    if (!z3 ? i8 < c3 || i8 > Math.max(0, qabVar.d) + c3 : i8 != c3) {
                        qe4.b("Dictation: captions: chunk " + qabVar.m + " dropped, the video is in " + c3);
                        AtomicBoolean atomicBoolean = qabVar.o;
                        if (atomicBoolean != null) {
                            atomicBoolean.set(true);
                            qabVar.o = null;
                            break;
                        } else if (!qabVar.n && (q8bVar = qabVar.I) != null) {
                            q8bVar.run();
                            qabVar.I = null;
                            gab gabVar = (gab) treeMap.get(Integer.valueOf(qabVar.m));
                            if (gabVar != null && !gabVar.c) {
                                treeMap.remove(Integer.valueOf(qabVar.m));
                            }
                            qabVar.m = -1;
                            qabVar.A = false;
                            qabVar.t();
                            qabVar.q();
                            break;
                        } else {
                            pm.i3(this, 100L);
                            break;
                        }
                    } else {
                        pm.i3(this, 100L);
                        break;
                    }
                }
                break;
            case 12:
                ((ThemeEditorView) obj).a = false;
                try {
                    ave.k();
                    ave.n();
                    ave.p();
                    ave.j(false, false);
                    bwe.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null) {
                        launchActivity.c0();
                        break;
                    }
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
                break;
            case 13:
                dze dzeVar = (dze) obj;
                View view2 = dzeVar.a;
                if (dzeVar.j) {
                    float e3 = dzeVar.e();
                    if (!dzeVar.d || e3 == 0.0f) {
                        dzeVar.j = false;
                        break;
                    } else {
                        float min = Math.min(r4 - dzeVar.k, 32L) / 1000.0f;
                        dzeVar.k = SystemClock.uptimeMillis();
                        float f = dzeVar.f;
                        float i9 = Utilities.i(vp1.f(e3, 1.0f, min, f), 0.0f, 1.0f - dzeVar.e);
                        dzeVar.f = i9;
                        float f2 = i9 - f;
                        if (f2 != 0.0f) {
                            dzeVar.q = f;
                            dzeVar.b.d((-f2) * dzeVar.c.c * dzeVar.i);
                            dzeVar.q = Float.NaN;
                        }
                        if (dzeVar.f == f) {
                            dzeVar.j = false;
                            break;
                        } else {
                            view2.invalidate();
                            view2.postOnAnimation(this);
                            break;
                        }
                    }
                }
                break;
            case 14:
                a4f a4fVar = (a4f) obj;
                a4fVar.J.setVisibility(0);
                a4fVar.J.setAlpha(0.0f);
                a4fVar.J.animate().alpha(1.0f).start();
                break;
            case 15:
                ActionMenuView actionMenuView = ((Toolbar) obj).a;
                if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
                    e9Var.l();
                    break;
                }
                break;
            case 16:
                mo6 mo6Var = (mo6) obj;
                int i10 = mo6Var.b;
                ArrayList arrayList2 = (ArrayList) mo6Var.e;
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList(arrayList2);
                    arrayList2.clear();
                    hme hmeVar = new hme();
                    hmeVar.id = new ArrayList<>();
                    for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                        hmeVar.id.add(gg7.w1(i10).n1(((Long) arrayList3.get(i11)).longValue()));
                    }
                    ConnectionsManager.getInstance(i10).sendRequestTyped(hmeVar, new mc(b3), new cd7(this, arrayList3, b2));
                    break;
                }
                break;
            case 17:
                qif qifVar = (qif) obj;
                String str2 = qifVar.h2;
                if (str2 != null) {
                    if (qifVar.p2 >= 0) {
                        ConnectionsManager.getInstance(qifVar.a).cancelRequest(qifVar.p2, true);
                        qifVar.p2 = -1;
                    }
                    o5e o5eVar = new o5e();
                    o5eVar.q = str2;
                    qifVar.p2 = ConnectionsManager.getInstance(qifVar.a).sendRequest(o5eVar, new oka(qifVar, b2));
                    break;
                }
                break;
            case 18:
                dof dofVar = (dof) obj;
                if (dofVar.d && (r38Var = dofVar.f) != null && r38Var.isAttachedToWindow()) {
                    dofVar.p();
                    PhotoViewer photoViewer = dofVar.a.a;
                    bof bofVar = photoViewer.J2;
                    long S = bofVar != null ? bofVar.S() : 0L;
                    qab qabVar2 = dofVar.b;
                    if (qabVar2 != null) {
                        qabVar2.o(S);
                    }
                    if (dofVar.g != null) {
                        for (int i12 = 0; i12 < dofVar.g.size(); i12++) {
                            mabVar = (mab) dofVar.g.get(i12);
                            if (S >= mabVar.a && S < mabVar.b) {
                                if ((mabVar != null || TextUtils.isEmpty(mabVar.c)) && dofVar.l && (mabVar2 = dofVar.h) != null && (arrayList = dofVar.g) != null && arrayList.contains(mabVar2)) {
                                    mabVar3 = dofVar.h;
                                    if (S >= mabVar3.a && S - mabVar3.b < 3000) {
                                        mabVar = mabVar3;
                                    }
                                }
                                z = mabVar == null && !TextUtils.isEmpty(mabVar.c);
                                if (z) {
                                    if (mabVar != dofVar.h || !TextUtils.equals(mabVar.c, dofVar.f.getText())) {
                                        dofVar.h = mabVar;
                                        dofVar.f.setText(mabVar.c);
                                    }
                                    r38 r38Var2 = dofVar.f;
                                    qab qabVar3 = dofVar.b;
                                    r38Var2.setSpokenWords((qabVar3 == null || qabVar3.L == null) ? mabVar.d : null);
                                    dofVar.f.B(S);
                                }
                                if (z != dofVar.l) {
                                    dofVar.l = z;
                                    dofVar.f.animate().cancel();
                                    dofVar.f.animate().alpha(z ? 1.0f : 0.0f).setDuration(z ? 120L : 180L).start();
                                }
                                height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - pm.M(8.0f);
                                qi8Var = photoViewer.l3;
                                if (qi8Var != null && qi8Var.getVisibility() == 0) {
                                    height = pm.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                                }
                                ph8Var = photoViewer.X1;
                                if (ph8Var != null && photoViewer.d2 != null && ph8Var.getVisibility() == 0 && (di8Var = photoViewer.U1) != null && di8Var.getVisibility() == 0) {
                                    height = pm.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                                }
                                for (i = 0; i < photoViewer.i0.getChildCount(); i++) {
                                    View childAt = photoViewer.i0.getChildAt(i);
                                    if (childAt instanceof ViewGroup) {
                                        ViewGroup viewGroup = (ViewGroup) childAt;
                                        if (viewGroup.getChildCount() > 0) {
                                            View childAt2 = viewGroup.getChildAt(0);
                                            if ((childAt2 instanceof h31) && !((h31) childAt2).top && childAt2.getVisibility() == 0 && childAt2.getHeight() > 0) {
                                                float y = childAt2.getY() + childAt.getY();
                                                if (y < photoViewer.i0.getHeight()) {
                                                    height = Math.min(height, y);
                                                }
                                            }
                                        }
                                    }
                                }
                                M = (height - pm.M(8.0f)) - photoViewer.i0.getHeight();
                                if (dofVar.f.getTranslationY() != M) {
                                    dofVar.f.setTranslationY(M);
                                }
                                dofVar.f.postOnAnimation(this);
                                break;
                            }
                        }
                    }
                    mabVar = null;
                    if (mabVar != null) {
                    }
                    mabVar3 = dofVar.h;
                    if (S >= mabVar3.a) {
                        mabVar = mabVar3;
                    }
                    if (mabVar == null) {
                    }
                    if (z) {
                    }
                    if (z != dofVar.l) {
                    }
                    height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - pm.M(8.0f);
                    qi8Var = photoViewer.l3;
                    if (qi8Var != null) {
                        height = pm.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    ph8Var = photoViewer.X1;
                    if (ph8Var != null) {
                        height = pm.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    while (i < photoViewer.i0.getChildCount()) {
                    }
                    M = (height - pm.M(8.0f)) - photoViewer.i0.getHeight();
                    if (dofVar.f.getTranslationY() != M) {
                    }
                    dofVar.f.postOnAnimation(this);
                }
                break;
            case 19:
                erf erfVar = (erf) obj;
                erfVar.setScrollState(0);
                erfVar.s();
                break;
            case 20:
                trf trfVar = (trf) obj;
                if (trfVar.N) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f3 = (elapsedRealtime / 200.0f) + trfVar.j0;
                    trfVar.j0 = f3;
                    trfVar.setAnimationIdicatorProgress(trfVar.e0.getInterpolation(f3));
                    float f4 = trfVar.j0;
                    if (f4 > 1.0f) {
                        trfVar.j0 = 1.0f;
                        f4 = 1.0f;
                    }
                    if (f4 < 1.0f) {
                        pm.h3(trfVar.m0);
                        break;
                    } else {
                        trfVar.N = false;
                        trfVar.setEnabled(true);
                        srf srfVar = trfVar.H;
                        if (srfVar != null) {
                            srfVar.a(1.0f);
                            break;
                        }
                    }
                }
                break;
            case 21:
                euf eufVar = (euf) obj;
                sa1 sa1Var = eufVar.b;
                if (sa1Var != null) {
                    sa1Var.b();
                }
                long c4 = q5h.c();
                boolean a = sa1.a(VoIPService.getSharedInstance());
                if (c4 != eufVar.c || a != eufVar.d) {
                    eufVar.c = c4;
                    eufVar.d = a;
                    vj8 vj8Var = eufVar.a;
                    if (vj8Var != null) {
                        vj8Var.e();
                    }
                }
                pm.i3(this, 500L);
                break;
            case 22:
                wzf wzfVar = (wzf) obj;
                if (wzfVar.a != null && wzfVar.e != null) {
                    wzfVar.p1();
                    if (wzfVar.s) {
                        wzfVar.a.postOnAnimation(this);
                        break;
                    }
                }
                break;
            case 23:
                c0g c0gVar = (c0g) obj;
                l0g l0gVar = c0gVar.K;
                if (c0gVar.e0) {
                    long nanoTime = System.nanoTime();
                    if (l0gVar.a) {
                        if (l0gVar.j == 0) {
                            l0gVar.j = nanoTime;
                        } else {
                            float min2 = Math.min(0.1f, Math.max(0.0f, (nanoTime - r5) * 1.0E-9f));
                            l0gVar.j = nanoTime;
                            if (l0gVar.i - l0gVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min2) / 1.0f));
                                float f5 = l0gVar.d;
                                l0gVar.d = of4.A(l0gVar.b, f5, exp, f5);
                                float f6 = l0gVar.e;
                                l0gVar.e = of4.A(l0gVar.c, f6, exp, f6);
                            }
                        }
                    }
                    c0gVar.O = l0gVar.a ? loa.z(l0gVar.b, l0gVar.d, 15.0f, -15.0f) : 0.0f;
                    float c5 = c0g.c((l0gVar.a ? loa.z(l0gVar.c, l0gVar.e, 15.0f, -15.0f) : 0.0f) * 1.5f, -15.0f, 15.0f);
                    float f7 = c0gVar.P;
                    float A = of4.A(c0gVar.O, f7, 1.0f, f7);
                    c0gVar.P = A;
                    float f8 = c0gVar.Q;
                    float A2 = of4.A(c5, f8, 1.0f, f8);
                    c0gVar.Q = A2;
                    float f9 = c0gVar.i0;
                    c0gVar.b((A * f9) + c0gVar.R + c0gVar.h0, (A2 * f9) + c0gVar.S);
                    c0gVar.postOnAnimation(this);
                    break;
                }
                break;
            case 24:
                a();
                break;
            case 25:
                o8g o8gVar = (o8g) obj;
                z77 z77Var = o8gVar.n;
                if (z77Var != null && o8gVar.getParentActivity() != null && o8gVar.s != null) {
                    i2 = ((e) o8gVar).currentAccount;
                    gg7.w1(i2).U4(6, 0, z77.E0(z77Var.k), 0L, null);
                    pm.i3(o8gVar.s, 25000L);
                    break;
                }
                break;
            case 26:
                if (q9g.h.remove(this)) {
                    pm.r(this);
                    ((om1) obj).run();
                    break;
                }
                break;
            case 27:
                dfg dfgVar = (dfg) obj;
                b55 b55Var = dfgVar.d;
                Context context = dfgVar.c;
                b55Var.getClass();
                if (!u55.a.getAndSet(true)) {
                    try {
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                        if (notificationManager != null) {
                            notificationManager.cancel(10436);
                            break;
                        }
                    } catch (SecurityException e4) {
                        Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e4);
                        return;
                    }
                }
                break;
            case 28:
                ((ofg) obj).a();
                break;
            default:
                w45 w45Var = ((ofg) ((y6g) obj).b).b;
                w45Var.d(w45Var.getClass().getName().concat(" disconnecting because it was signed out."));
                break;
        }
    }
}
