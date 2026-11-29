// default package

import android.app.Activity;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.EOFException;
import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tk3 implements jk2, ht7, m1a, uo4, r9, sl5, z70, v94, iz8, oz7, u40, fh4, m22, ab9 {
    public final /* synthetic */ byte a;
    public Object b;

    public tk3(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            case 22:
                File file = new File(System.getProperty("java.io.tmpdir"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.b = new ArrayList();
                break;
            case 29:
                this.b = new HashMap();
                break;
            default:
                this.b = kq5.p();
                break;
        }
    }

    public static float[] E(ArrayList arrayList) {
        float f;
        int i;
        int i2;
        float f2;
        double d;
        double d2;
        double[] dArr;
        ArrayList arrayList2;
        float f3;
        int i3;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            f = 255.0f;
            if (i5 >= size) {
                break;
            }
            PointF pointF = (PointF) arrayList.get(i5);
            pointF.x *= 255.0f;
            pointF.y *= 255.0f;
            i5++;
        }
        int size2 = arrayList.size();
        int i6 = 1;
        double d3 = 1.0d;
        if (size2 <= 0 || size2 == 1) {
            i = 0;
            i2 = 1;
            f2 = 255.0f;
            d = 1.0d;
            d2 = 6.0d;
            dArr = null;
        } else {
            char c = 2;
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size2, 3);
            double[] dArr3 = new double[size2];
            double[] dArr4 = dArr2[0];
            dArr4[1] = 1.0d;
            double d4 = 0.0d;
            dArr4[0] = 0.0d;
            dArr4[2] = 0.0d;
            int i7 = 1;
            while (true) {
                i3 = size2 - 1;
                if (i7 >= i3) {
                    break;
                }
                PointF pointF2 = (PointF) arrayList.get(i7 - 1);
                PointF pointF3 = (PointF) arrayList.get(i7);
                int i8 = i7 + 1;
                double d5 = d3;
                PointF pointF4 = (PointF) arrayList.get(i8);
                double[] dArr5 = dArr2[i7];
                char c2 = c;
                float f4 = pointF3.x;
                double d6 = d4;
                int i9 = i4;
                int i10 = i6;
                double d7 = f4 - pointF2.x;
                dArr5[i9] = d7 / 6.0d;
                float f5 = pointF4.x;
                float f6 = f;
                dArr5[i10] = (f5 - r14) / 3.0d;
                double d8 = f5 - f4;
                dArr5[c2] = d8 / 6.0d;
                float f7 = pointF4.y;
                float f8 = pointF3.y;
                dArr3[i7] = ((f7 - f8) / d8) - ((f8 - pointF2.y) / d7);
                i7 = i8;
                c = c2;
                d3 = d5;
                d4 = d6;
                i4 = i9;
                i6 = i10;
                f = f6;
            }
            i = i4;
            i2 = i6;
            f2 = f;
            d = d3;
            char c3 = c;
            double d9 = d4;
            d2 = 6.0d;
            dArr3[i] = d9;
            dArr3[i3] = d9;
            double[] dArr6 = dArr2[i3];
            dArr6[i2] = d;
            dArr6[i] = d9;
            dArr6[c3] = d9;
            for (int i11 = i2; i11 < size2; i11++) {
                double[] dArr7 = dArr2[i11];
                double d10 = dArr7[i];
                int i12 = i11 - 1;
                double[] dArr8 = dArr2[i12];
                double d11 = d10 / dArr8[i2];
                dArr7[i2] = dArr7[i2] - (dArr8[c3] * d11);
                dArr7[i] = d9;
                dArr3[i11] = dArr3[i11] - (d11 * dArr3[i12]);
            }
            for (int i13 = size2 - 2; i13 >= 0; i13--) {
                double[] dArr9 = dArr2[i13];
                double d12 = dArr9[c3];
                int i14 = i13 + 1;
                double[] dArr10 = dArr2[i14];
                double d13 = d12 / dArr10[i2];
                dArr9[i2] = dArr9[i2] - (dArr10[i] * d13);
                dArr9[c3] = d9;
                dArr3[i13] = dArr3[i13] - (d13 * dArr3[i14]);
            }
            dArr = new double[size2];
            for (int i15 = i; i15 < size2; i15++) {
                dArr[i15] = dArr3[i15] / dArr2[i15][i2];
            }
        }
        int length = dArr.length;
        if (length < i2) {
            arrayList2 = null;
            f3 = 0.0f;
        } else {
            arrayList2 = new ArrayList(length + 1);
            int i16 = i;
            while (i16 < length - 1) {
                PointF pointF5 = (PointF) arrayList.get(i16);
                int i17 = i16 + 1;
                PointF pointF6 = (PointF) arrayList.get(i17);
                int i18 = (int) pointF5.x;
                while (true) {
                    float f9 = pointF6.x;
                    if (i18 < ((int) f9)) {
                        float f10 = i18;
                        PointF pointF7 = pointF5;
                        double d14 = f9 - pointF5.x;
                        double d15 = (f10 - r12) / d14;
                        double d16 = d - d15;
                        int i19 = length;
                        double[] dArr11 = dArr;
                        float f11 = (float) (((((((d15 * d15) * d15) - d15) * dArr11[i17]) + ((((d16 * d16) * d16) - d16) * dArr11[i16])) * ((d14 * d14) / d2)) + (pointF6.y * d15) + (pointF7.y * d16));
                        if (f11 > f2) {
                            f11 = f2;
                        } else if (f11 < 0.0f) {
                            f11 = 0.0f;
                        }
                        arrayList2.add(new PointF(f10, f11));
                        i18++;
                        dArr = dArr11;
                        pointF5 = pointF7;
                        length = i19;
                    }
                }
                i16 = i17;
            }
            f3 = 0.0f;
            arrayList2.add((PointF) b10.g(1, arrayList));
        }
        int i20 = i;
        float f12 = ((PointF) arrayList2.get(i20)).x;
        if (f12 > f3) {
            for (int i21 = (int) f12; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f13 = ((PointF) b10.g(1, arrayList2)).x;
        if (f13 < f2) {
            for (int i22 = ((int) f13) + 1; i22 <= 255; i22++) {
                arrayList2.add(new PointF(i22, f2));
            }
        }
        float[] fArr = new float[arrayList2.size()];
        int size3 = arrayList2.size();
        while (i20 < size3) {
            PointF pointF8 = (PointF) arrayList2.get(i20);
            float sqrt = (float) Math.sqrt(Math.pow(pointF8.x - pointF8.y, 2.0d));
            if (pointF8.x > pointF8.y) {
                sqrt = -sqrt;
            }
            fArr[i20] = sqrt;
            i20++;
        }
        return fArr;
    }

    @Override // oz7
    public final void A(float f) {
        switch (this.a) {
            case 17:
                qe8 qe8Var = (qe8) this.b;
                j98.e(qe8Var.a).k("-1", f);
                qe8Var.e.setBrushSize(f);
                break;
            default:
                wdb wdbVar = (wdb) this.b;
                j98.e(wdbVar.v1).k(String.valueOf(v11.a.indexOf(wdbVar.E0.getCurrentBrush())), f);
                ijb ijbVar = wdbVar.q1;
                ijbVar.c = f;
                wdbVar.D0(ijbVar, null, false);
                break;
        }
    }

    @Override // u40
    public final void A0(long j, int i, long j2) {
        nz6 nz6Var = ((io6) this.b).b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new l40((Object) nz6Var, i, j, j2, (byte) 0));
        }
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        ((z86) this.b).h(f);
    }

    @Override // u40
    public final void C() {
        z74 z74Var = ((io6) this.b).Y;
        if (z74Var != null) {
            z74Var.a.j0 = true;
        }
    }

    @Override // z70
    public final void D(int i, int i2) {
        re5 re5Var = (re5) this.b;
        re5Var.X = i;
        hm.V3(re5Var.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean F(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        lw4 lw4Var;
        boolean z2;
        kw4 kw4Var = (kw4) this.b;
        int i = kw4.w;
        lw4 lw4Var2 = kw4Var.f;
        d1 d1Var = kw4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = kw4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            kw4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & op7.d4;
        boolean z3 = i2 == 6;
        int actionIndex = z3 ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i3 = 0; i3 < pointerCount; i3++) {
            if (actionIndex != i3) {
                f = motionEvent.getX(i3) + f;
                f2 = motionEvent.getY(i3) + f2;
            }
        }
        float f3 = z3 ? pointerCount - 1 : pointerCount;
        float f4 = f / f3;
        float f5 = f2 / f3;
        if (i2 == 0) {
            if (kw4Var.g != null && lw4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = kw4Var.m;
                if (motionEvent4 != null && (motionEvent3 = kw4Var.n) != null && hasMessages && kw4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < kw4Var.b) {
                        kw4Var.o = true;
                        z = kw4Var.g.onDoubleTap(kw4Var.m) | kw4Var.g.onDoubleTapEvent(motionEvent);
                        kw4Var.p = f4;
                        kw4Var.r = f4;
                        kw4Var.q = f5;
                        kw4Var.s = f5;
                        motionEvent2 = kw4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        kw4Var.m = MotionEvent.obtain(motionEvent);
                        kw4Var.k = true;
                        kw4Var.l = true;
                        kw4Var.h = true;
                        kw4Var.j = false;
                        kw4Var.i = false;
                        if (kw4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, kw4Var.m.getDownTime() + i + kw4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, kw4Var.m.getDownTime() + i);
                        return z | lw4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            kw4Var.p = f4;
            kw4Var.r = f4;
            kw4Var.q = f5;
            kw4Var.s = f5;
            motionEvent2 = kw4Var.m;
            if (motionEvent2 != null) {
            }
            kw4Var.m = MotionEvent.obtain(motionEvent);
            kw4Var.k = true;
            kw4Var.l = true;
            kw4Var.h = true;
            kw4Var.j = false;
            kw4Var.i = false;
            if (kw4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, kw4Var.m.getDownTime() + i);
            return z | lw4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            kw4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (kw4Var.o) {
                onFling = kw4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (kw4Var.j) {
                    d1Var.removeMessages(3);
                    kw4Var.j = false;
                } else if (kw4Var.k) {
                    boolean onSingleTapUp = lw4Var2.onSingleTapUp(motionEvent);
                    if (kw4Var.i && (lw4Var = kw4Var.g) != null) {
                        lw4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = kw4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, kw4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > kw4Var.c || Math.abs(xVelocity) > kw4Var.c) {
                        onFling = lw4Var2.onFling(kw4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = kw4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            kw4Var.n = obtain;
            VelocityTracker velocityTracker3 = kw4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                kw4Var.v = null;
            }
            kw4Var.o = false;
            kw4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                kw4Var.v.recycle();
                kw4Var.v = null;
                kw4Var.o = false;
                kw4Var.h = false;
                kw4Var.k = false;
                kw4Var.l = false;
                kw4Var.i = false;
                if (kw4Var.j) {
                    kw4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                kw4Var.p = f4;
                kw4Var.r = f4;
                kw4Var.q = f5;
                kw4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                kw4Var.o = false;
                kw4Var.k = false;
                kw4Var.l = false;
                kw4Var.i = false;
                if (kw4Var.j) {
                    kw4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                kw4Var.p = f4;
                kw4Var.r = f4;
                kw4Var.q = f5;
                kw4Var.s = f5;
                kw4Var.v.computeCurrentVelocity(1000, kw4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = kw4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = kw4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((kw4Var.v.getYVelocity(pointerId3) * yVelocity2) + (kw4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            kw4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!kw4Var.j) {
            float f6 = kw4Var.p - f4;
            float f7 = kw4Var.q - f5;
            if (kw4Var.o) {
                return kw4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (kw4Var.k) {
                int i5 = (int) (f4 - kw4Var.r);
                int i6 = (int) (f5 - kw4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > kw4Var.a) {
                    z2 = lw4Var2.onScroll(kw4Var.m, motionEvent, f6, f7);
                    kw4Var.p = f4;
                    kw4Var.q = f5;
                    kw4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > kw4Var.a) {
                    kw4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = lw4Var2.onScroll(kw4Var.m, motionEvent, f6, f7);
                kw4Var.p = f4;
                kw4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    public final byte H() {
        int read = ((i61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // m22
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o22 o22Var;
        j38 j38Var = (j38) this.b;
        if (j38Var.getParentActivity() == null || (o22Var = j38Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                o22Var.I(i);
                j38Var.I1(i);
                return;
            }
            o22Var.a(true);
        }
        HashMap<Object, Object> selectedPhotos = j38Var.S0.d2.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = j38Var.S0.d2.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            lq6 lq6Var = (lq6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            iaa iaaVar = new iaa();
            String str = lq6Var.h;
            if (str != null) {
                iaaVar.c = str;
            } else {
                iaaVar.c = lq6Var.I;
            }
            arrayList.add(iaaVar);
            lq6Var.e();
        }
        j38Var.J1(arrayList);
    }

    @Override // jk2
    public final void I(float f, float f2) {
        qm5 qm5Var;
        qm5Var = ((e) ((uk3) this.b).u0).parentLayout;
        ((ActionBarLayout) qm5Var).p();
    }

    @Override // m22
    public final boolean J() {
        return false;
    }

    public final int K() {
        return ((H() & 255) << 24) | ((H() & 255) << 16) | ((H() & 255) << 8) | (H() & 255);
    }

    @Override // u40
    public final void L(jh5 jh5Var) {
        nz6 nz6Var = ((io6) this.b).b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new m40(nz6Var, jh5Var, (byte) 1));
        }
    }

    public final int M() {
        return ((H() & Byte.MAX_VALUE) << 21) | ((H() & Byte.MAX_VALUE) << 14) | ((H() & Byte.MAX_VALUE) << 7) | (H() & Byte.MAX_VALUE);
    }

    public final void N(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((i61) this.b).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // m22
    public final boolean O0() {
        return false;
    }

    @Override // jk2
    public final boolean V0(float f, float f2) {
        return ((uk3) this.b).u0.isInPreviewMode();
    }

    @Override // jk2
    public final boolean W0(View view, float f, float f2) {
        return false;
    }

    @Override // v94
    public final void X(float f, int i) {
        ((z86) this.b).h(f);
    }

    @Override // u40
    public final void Y() {
        ((io6) this.b).u();
    }

    @Override // jk2
    public final boolean Y1() {
        return false;
    }

    @Override // fh4
    public final boolean b() {
        return !((qo7) this.b).M;
    }

    @Override // r9
    public final void c(Object obj) {
        q9 q9Var = (q9) obj;
        mr4 mr4Var = (mr4) this.b;
        ir4 ir4Var = (ir4) mr4Var.F.pollFirst();
        if (ir4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = ir4Var.a;
        int i = ir4Var.b;
        jq4 o = mr4Var.c.o(str);
        if (o != null) {
            o.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // m22
    public final void c1(vr0 vr0Var) {
        vr0Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uo4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != 0) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                a3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override // u40
    public final void d(int i) {
        fk6 fk6Var;
        io6 io6Var = (io6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (fk6Var = io6Var.d1) != null) {
            fk6Var.d(i);
        }
        nz6 nz6Var = io6Var.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new ze((Object) nz6Var, i, (byte) 4));
        }
    }

    @Override // ht7
    public final void d1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        gj4 gj4Var = (gj4) this.b;
        Handler handler = gj4Var.B0;
        e14 e14Var = gj4Var.C0;
        handler.removeCallbacks(e14Var);
        TextView textView = gj4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(e14Var, 2000L);
    }

    @Override // z70
    public final void dismiss() {
        ((re5) this.b).x.d(true);
    }

    @Override // fh4
    public final void e() {
        ((qo7) this.b).u();
    }

    @Override // jk2
    public final boolean e0() {
        return true;
    }

    @Override // fh4
    public final boolean f(ih4 ih4Var) {
        return false;
    }

    @Override // u40
    public final void g0(Exception exc) {
        rid.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        nz6 nz6Var = ((io6) this.b).b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new j40(nz6Var, exc, (byte) 1));
        }
    }

    @Override // oz7
    public final float get() {
        switch (this.a) {
            case 17:
                qe8 qe8Var = (qe8) this.b;
                v11 currentBrush = qe8Var.e.getCurrentBrush();
                int i = qe8Var.a;
                return currentBrush == null ? j98.e(i).i : j98.e(i).f("-1", currentBrush.c());
            default:
                wdb wdbVar = (wdb) this.b;
                v11 currentBrush2 = wdbVar.E0.getCurrentBrush();
                int i2 = wdbVar.v1;
                return currentBrush2 == null ? j98.e(i2).i : j98.e(i2).f(String.valueOf(v11.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override // m1a
    public final CharSequence getContentDescription() {
        om4 om4Var = (om4) this.b;
        float f = om4Var.b;
        return String.valueOf(Math.round((om4Var.a.getProgress() * (om4Var.c - f)) + f));
    }

    @Override // jk2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // u40
    public final void h(boolean z) {
        nz6 nz6Var = ((io6) this.b).b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new zdc((byte) 3, nz6Var, z));
        }
    }

    @Override // fh4
    public final boolean i() {
        return false;
    }

    @Override // m1a
    public final int i0() {
        return 0;
    }

    @Override // u40
    public final void j0() {
        ((io6) this.b).l1 = true;
    }

    @Override // ab9
    public final void k0(View view, boolean z) {
        if (z == ((sb8) this.b).Y && (view instanceof ma8)) {
            ma8 ma8Var = (ma8) view;
            ma8Var.y.e(ma8Var);
        }
    }

    @Override // fh4
    public final int m(int i) {
        return 0;
    }

    @Override // m22
    public final void m0() {
        hm.t1(((j38) this.b).fragmentView.findFocus());
    }

    @Override // u40
    public final void n(long j) {
        io6 io6Var = (io6) this.b;
        io6Var.o1 = true;
        nz6 nz6Var = io6Var.b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new ju((Object) nz6Var, j, (byte) 2));
        }
    }

    @Override // m1a
    public final void o(boolean z, float f) {
        om4 om4Var = (om4) this.b;
        float f2 = om4Var.b;
        float A = te4.A(om4Var.c, f2, f, f2);
        om4Var.d = A;
        if (z) {
            so soVar = om4Var.e;
            soVar.getClass();
            soVar.c(null, A);
        }
        om4Var.invalidate();
    }

    @Override // fh4
    public final void p(gh4 gh4Var, boolean z) {
        is1 is1Var = ((qo7) this.b).w;
        if (is1Var != null) {
            is1Var.F(gh4Var.a);
        }
    }

    public final void q(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            hm.r(runnable2);
        }
    }

    @Override // ab9
    public final boolean q0(int i) {
        sb8 sb8Var = (sb8) this.b;
        bq6 bq6Var = sb8Var.K;
        return sb8Var.b.containsKey(bq6Var != null ? Integer.valueOf(((lq6) bq6Var.e.get(i)).C) : ((pq6) sb8Var.f.get(i)).B);
    }

    @Override // ab9
    public final void s(boolean z) {
        qm5 qm5Var;
        sb8 sb8Var = (sb8) this.b;
        sb8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            qm5Var = ((e) sb8Var).parentLayout;
            qm5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        sb8Var.L.g1(true);
    }

    @Override // u40
    public final void s0() {
        z74 z74Var = ((io6) this.b).Y;
        if (z74Var != null) {
            z74Var.a();
        }
    }

    @Override // uo4
    public final Cursor t(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 12:
                zfb zfbVar = zfb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ia) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 20:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // u40
    public final void u(jh5 jh5Var) {
        nz6 nz6Var = ((io6) this.b).b1;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new m40(nz6Var, jh5Var, (byte) 0));
        }
    }

    public final void v() {
        switch (this.a) {
            case 22:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (obj != null) {
                        xjc.d();
                        return;
                    }
                    try {
                        throw null;
                        break;
                    } catch (Exception e) {
                        tm7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
                    }
                }
                arrayList.clear();
                return;
            default:
                HashMap hashMap = (HashMap) this.b;
                Iterator it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    hm.r((Runnable) ((Map.Entry) it.next()).getValue());
                }
                hashMap.clear();
                return;
        }
    }

    @Override // ab9
    public final boolean w(int i) {
        return ((sb8) this.b).M.d(i) == 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0355, code lost:
    
        if (r7.equals("HOME") == false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup y(Activity activity, int i) {
        boolean z;
        String str;
        y98 y98Var;
        gm gmVar;
        int i2;
        String str2;
        aa8 aa8Var = (aa8) this.b;
        ArrayList arrayList = aa8Var.F1;
        ArrayList arrayList2 = aa8Var.G1;
        boolean z2 = i != 0;
        if (z2) {
            y98 y98Var2 = new y98(activity);
            TextView textView = new TextView(activity);
            y98Var2.a = textView;
            int i3 = brb.G6;
            int i4 = aa8.I1;
            wqb wqbVar = aa8Var.J0;
            boolean z3 = aa8Var.D1;
            asb.X(textView, i3, wqbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((nd6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = nd6.a0;
            y98Var2.addView(textView, dve.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            y98Var2.b = textView2;
            asb.X(textView2, brb.z6, aa8Var.J0);
            um8.w(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(nd6.a0 ? 5 : 3);
            boolean z5 = nd6.a0;
            y98Var2.addView(textView2, dve.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            y98Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            asb.s(imageView, brb.m6, aa8Var.J0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = nd6.a0;
            y98Var2.addView(imageView, dve.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            y98Var = y98Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                y98Var2.d = r8;
                int i5 = brb.M6;
                int i6 = brb.N6;
                int i7 = brb.d6;
                r8.d(i5, i6, i7, i7);
                y98Var2.addView(r8, dve.d(37, 40.0f, (nd6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                y98Var = y98Var2;
            }
        } else {
            ?? z98Var = new z98(activity);
            z98Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = aa8Var.H1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((gm) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = nd6.d0(aa8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            rc0 rc0Var = new rc0((wqb) null);
            rc0Var.s(hm.L(30.0f));
            rc0Var.q(tL_userContact_old2);
            df0 df0Var = new df0(activity);
            df0Var.setRoundRadius(hm.L(40.0f));
            df0Var.g(tL_userContact_old2, rc0Var);
            z98Var.addView(df0Var, dve.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            um8.v(textView3, 1, 17.0f);
            asb.X(textView3, brb.j5, aa8Var.J0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(rw2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            z98Var.addView(textView3, dve.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            y98Var = z98Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                asb.X(textView4, brb.r5, aa8Var.J0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                z98Var.addView(textView4, dve.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                y98Var = z98Var;
            }
        }
        if (z2) {
            y98 y98Var3 = y98Var;
            int i8 = aa8Var.z1;
            char c = 2;
            if (i < i8 || i >= aa8Var.A1) {
                gmVar = (gm) arrayList.get(i - aa8Var.B1);
                int i9 = gmVar.c;
                if (i9 == 1) {
                    i2 = R.drawable.msg_mention;
                } else if (i9 == 2) {
                    i2 = R.drawable.msg_location;
                } else if (i9 == 3) {
                    i2 = R.drawable.msg_link;
                } else {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            i2 = R.drawable.msg_calendar2;
                        } else if (i9 == 6) {
                            i2 = "ORG".equalsIgnoreCase(gmVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                gmVar = (gm) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != aa8Var.y1 - 1;
            y98Var3.a.setText(gmVar.c(true));
            TextView textView5 = y98Var3.b;
            int i10 = gmVar.c;
            if (i10 == 4) {
                str2 = nd6.M0(2131751720, null);
            } else if (i10 == 3) {
                str2 = nd6.M0(2131751714, null);
            } else if (i10 == 5) {
                str2 = nd6.M0(2131751736, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(gmVar.a(true)) ? nd6.M0(2131751725, null) : nd6.M0(2131751724, null);
            } else {
                int indexOf = gmVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = gmVar.b.substring(0, indexOf);
                    if (gmVar.c != 20) {
                        String[] split = substring.split(";");
                        for (int i11 = 0; i11 < split.length; i11++) {
                            if (split[i11].indexOf(61) < 0) {
                                substring = split[i11];
                            }
                        }
                        if (substring.startsWith("X-")) {
                            substring = substring.substring(2);
                        }
                        switch (substring.hashCode()) {
                            case -2015525726:
                                if (substring.equals("MOBILE")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                substring = nd6.M0(2131746986, null);
                                break;
                            case 2:
                                substring = nd6.M0(2131746988, null);
                                break;
                            case 3:
                                substring = nd6.M0(2131746987, null);
                                break;
                            case 4:
                                substring = nd6.M0(2131746976, null);
                                break;
                            case 5:
                                substring = nd6.M0(2131746977, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = y98Var3.d;
            if (r2 != null) {
                r2.c(gmVar.d, false);
            }
            y98Var3.c.setImageResource(i2);
            y98Var3.e = z7;
            y98Var3.setWillNotDraw(!z7);
        }
        return y98Var;
    }

    @Override // u40
    public final void z() {
        ((io6) this.b).n1 = true;
    }

    @Override // z70
    public final void G() {
    }

    @Override // m22
    public final void f0() {
    }

    @Override // jk2
    public final void p0() {
    }

    @Override // m1a
    public final void x() {
    }

    @Override // jk2
    public final void x0() {
    }

    @Override // m22
    public final void E0(TLRPC.User user) {
    }

    @Override // fh4
    public final void a(float f) {
    }

    @Override // fh4
    public final void j(int i) {
    }

    @Override // m22
    public final void v0(Object obj) {
    }

    @Override // fh4
    public final void k(int i, int i2) {
    }

    @Override // jk2
    public final void l(float f, float f2) {
    }

    public /* synthetic */ tk3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ tk3(byte b, boolean z) {
        this.a = b;
    }

    public tk3(TextView textView) {
        this.a = (byte) 1;
        this.b = new e04(textView);
    }

    public tk3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override // jk2
    public final void D1(View view, float f, float f2) {
    }

    @Override // jk2
    public final void g(View view, float f, float f2) {
    }

    @Override // jk2
    public final void r(View view, float f, float f2) {
    }

    public tk3(Context context, lw4 lw4Var) {
        this.a = (byte) 7;
        this.b = new kw4(context, lw4Var);
    }

    @Override // jz8
    public final Object get() {
        return new zc6((Context) ((a54) this.b).b);
    }

    @Override // m22
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
