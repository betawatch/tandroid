// default package

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.TextView;
import java.io.EOFException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kn4 implements m58, mfa, lv4, u9, n3d, vu5, cv5, t80, kc8, tu5, mq9, i68, pc1, ya9, u94, nt8, y73, ro8, hyc {
    public Object a;

    public kn4(byte b) {
        switch (b) {
            case 19:
                this.a = new Bundle();
                break;
            default:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                break;
        }
    }

    public static xj6 o(Looper looper, Object obj, String str) {
        mif.i(obj, "Listener must not be null");
        mif.i(looper, "Looper must not be null");
        return new xj6(looper, obj, str);
    }

    public static float[] r(ArrayList arrayList) {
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
            arrayList2.add((PointF) y40.g(1, arrayList));
        }
        int i20 = i;
        float f12 = ((PointF) arrayList2.get(i20)).x;
        if (f12 > f3) {
            for (int i21 = (int) f12; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f13 = ((PointF) y40.g(1, arrayList2)).x;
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

    public final void A(CharSequence charSequence, String str) {
        Integer num = (Integer) p57.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        } else {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    @Override // mq9
    public final void A0() {
        ((rr8) this.a).x.setViewHidden(true);
    }

    public final byte B() {
        int read = ((l71) this.a).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // pc1
    public final void C(String str) {
        String c = l21.c(str);
        if (TextUtils.isEmpty(c)) {
            cm.f3(new us6((byte) 6));
        } else {
            ep7.s1(((jy7) this.a).a).a2().a(c, null, new ao0((byte) 18));
        }
    }

    @Override // mq9
    public final void D() {
        rr8 rr8Var = (rr8) this.a;
        rr8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new yk6(rr8Var, (byte) 5)).setInterpolator(i83.h);
    }

    public final int F() {
        return ((B() & 255) << 24) | ((B() & 255) << 16) | ((B() & 255) << 8) | (B() & 255);
    }

    @Override // y73
    public final void F0(boolean z) {
        ((tn8) this.a).c.setAspectLock(z);
    }

    @Override // u94
    public final void H() {
        vsb vsbVar = (vsb) this.a;
        vsbVar.x0(null, true);
        if (vsbVar.q0) {
            qtb qtbVar = vsbVar.i2;
            qtbVar.g1.f.l();
            qtbVar.l0(-1, false, true);
            vsbVar.q0 = false;
        }
        vsbVar.I0(false);
    }

    public final int I() {
        return ((B() & Byte.MAX_VALUE) << 21) | ((B() & Byte.MAX_VALUE) << 14) | ((B() & Byte.MAX_VALUE) << 7) | (B() & Byte.MAX_VALUE);
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        ui7 ui7Var = (ui7) this.a;
        u16 I0 = cm.I0(codVar, false);
        ui7Var.d = I0;
        ui7Var.J.setPadding(I0.a, I0.b, I0.c, I0.d);
        ui7Var.I.requestLayout();
        return cod.b;
    }

    public final void K(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((l71) this.a).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // pc1
    public final boolean M(String str, ic1 ic1Var) {
        return false;
    }

    @Override // nt8
    public final TextureView N() {
        return null;
    }

    @Override // y73
    public final void N0(boolean z) {
        sn8 sn8Var = ((tn8) this.a).a;
        if (sn8Var != null) {
            ((dq8) sn8Var).b(z);
        }
    }

    @Override // pc1
    public final String O0() {
        return null;
    }

    @Override // mq9
    public final boolean P() {
        return true;
    }

    @Override // y73
    public final void X0() {
        sn8 sn8Var = ((tn8) this.a).a;
        if (sn8Var != null) {
            PhotoViewer photoViewer = ((dq8) sn8Var).a;
            if (photoViewer.g2 == 1) {
                photoViewer.K2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override // lv4
    public final Cursor Y(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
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

    @Override // n3d
    public final boolean b() {
        return true;
    }

    @Override // m58
    public final void b1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        sp4 sp4Var = (sp4) this.a;
        Handler handler = sp4Var.E0;
        rz3 rz3Var = sp4Var.F0;
        handler.removeCallbacks(rz3Var);
        TextView textView = sp4Var.K0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(rz3Var, 2000L);
    }

    @Override // ro8
    public final void c() {
        ap8 ap8Var = (ap8) this.a;
        ap8Var.a.j0();
        ap8Var.b.j0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lv4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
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

    @Override // n3d
    public final void d(int i, boolean z) {
        u75 u75Var = (u75) this.a;
        if (u75Var.k2 == i) {
            return;
        }
        u75Var.n2 = true;
        u75Var.k2 = i;
        u75Var.c2.g();
        u75Var.S1.O(true);
    }

    @Override // kc8
    public final void d1(float f) {
        sr8 sr8Var = (sr8) this.a;
        jm8.e(sr8Var.t1).k(String.valueOf(v21.a.indexOf(sr8Var.A0.getCurrentBrush())), f);
        qyb qybVar = sr8Var.o1;
        qybVar.c = f;
        sr8Var.o0(qybVar, null);
    }

    @Override // t80
    public final void dismiss() {
        ((co5) this.a).closeOpenMenuOverlay(true);
    }

    @Override // t80
    public final void e(int i, int i2) {
        co5 co5Var = (co5) this.a;
        co5Var.Y = i;
        cm.Y3(co5Var.b);
    }

    @Override // mfa
    public final int g0() {
        return 0;
    }

    @Override // kc8
    public final float get() {
        sr8 sr8Var = (sr8) this.a;
        v21 currentBrush = sr8Var.A0.getCurrentBrush();
        int i = sr8Var.t1;
        return currentBrush == null ? jm8.e(i).i : jm8.e(i).f(String.valueOf(v21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // mfa
    public final CharSequence getContentDescription() {
        at4 at4Var = (at4) this.a;
        float f = at4Var.b;
        return String.valueOf(Math.round((at4Var.a.getProgress() * (at4Var.c - f)) + f));
    }

    @Override // ya9
    public final void h() {
        ((y38) this.a).b();
    }

    @Override // ro8
    public final void i(String str) {
        ((ap8) this.a).t0(str);
    }

    @Override // nt8
    public final void i0(ug7 ug7Var) {
        ((bub) ((xl8) this.a).u1).f(false);
    }

    @Override // hyc
    public final void invalidate() {
        ((PhotoViewer) this.a).i0.invalidate();
    }

    public final void k(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            if (str == null) {
                nn6.k("category must not be null");
                return;
            }
            ArrayList arrayList2 = (ArrayList) this.a;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.a = arrayList2;
            }
            if (!arrayList2.contains(str)) {
                ((ArrayList) this.a).add(str);
            }
        }
    }

    @Override // nt8
    public final void l(ug7 ug7Var) {
        ((bub) ((xl8) this.a).u1).f(true);
    }

    public final b87 m() {
        if (((ArrayList) this.a) == null) {
            return b87.c;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("controlCategories", (ArrayList) this.a);
        return new b87(bundle, (ArrayList) this.a);
    }

    @Override // mfa
    public final void n(boolean z, float f) {
        at4 at4Var = (at4) this.a;
        float f2 = at4Var.b;
        float z2 = nk4.z(at4Var.c, f2, f, f2);
        at4Var.d = z2;
        if (z) {
            to toVar = at4Var.e;
            toVar.getClass();
            toVar.b(null, z2);
        }
        at4Var.invalidate();
    }

    @Override // tu5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((jp6) this.a).m(location);
    }

    public final ClipDescription p() {
        return ((p16) this.a).getDescription();
    }

    @Override // mq9
    public final void p0() {
        rr8 rr8Var = (rr8) this.a;
        rr8Var.b.a.a();
        rr8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = rr8Var.O;
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.g2(true, true);
    }

    @Override // n3d
    public final boolean q(int i) {
        return false;
    }

    @Override // y73
    public final void r0() {
        sn8 sn8Var = ((tn8) this.a).a;
        if (sn8Var != null) {
            ((dq8) sn8Var).a.i0.invalidate();
        }
    }

    @Override // u9
    public final void s(Object obj) {
        t9 t9Var = (t9) obj;
        dy4 dy4Var = (dy4) this.a;
        zx4 zx4Var = (zx4) dy4Var.F.pollFirst();
        if (zx4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = zx4Var.a;
        int i = zx4Var.b;
        ax4 u = dy4Var.c.u(str);
        if (u != null) {
            u.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // u94
    public final ca4 s0() {
        return ((vsb) this.a).n0;
    }

    public final void t() {
        uv7 uv7Var = (uv7) this.a;
        uv7Var.q = true;
        if (!uv7Var.i.isEmpty()) {
            uv7Var.b();
            return;
        }
        wi3 wi3Var = uv7Var.n;
        wi3Var.getClass();
        wi3Var.k();
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        n35 n35Var;
        boolean z2;
        m35 m35Var = (m35) this.a;
        int i = m35.w;
        n35 n35Var2 = m35Var.f;
        c1 c1Var = m35Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = m35Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            m35Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & v18.d4;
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
            if (m35Var.g != null && n35Var2.a()) {
                boolean hasMessages = c1Var.hasMessages(3);
                if (hasMessages) {
                    c1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = m35Var.m;
                if (motionEvent4 != null && (motionEvent3 = m35Var.n) != null && hasMessages && m35Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < m35Var.b) {
                        m35Var.o = true;
                        z = m35Var.g.onDoubleTap(m35Var.m) | m35Var.g.onDoubleTapEvent(motionEvent);
                        m35Var.p = f4;
                        m35Var.r = f4;
                        m35Var.q = f5;
                        m35Var.s = f5;
                        motionEvent2 = m35Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        m35Var.m = MotionEvent.obtain(motionEvent);
                        m35Var.k = true;
                        m35Var.l = true;
                        m35Var.h = true;
                        m35Var.j = false;
                        m35Var.i = false;
                        if (m35Var.t) {
                            c1Var.removeMessages(2);
                            c1Var.sendEmptyMessageAtTime(2, m35Var.m.getDownTime() + i + m35Var.u);
                        }
                        c1Var.sendEmptyMessageAtTime(1, m35Var.m.getDownTime() + i);
                        return z | n35Var2.onDown(motionEvent);
                    }
                }
                c1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            m35Var.p = f4;
            m35Var.r = f4;
            m35Var.q = f5;
            m35Var.s = f5;
            motionEvent2 = m35Var.m;
            if (motionEvent2 != null) {
            }
            m35Var.m = MotionEvent.obtain(motionEvent);
            m35Var.k = true;
            m35Var.l = true;
            m35Var.h = true;
            m35Var.j = false;
            m35Var.i = false;
            if (m35Var.t) {
            }
            c1Var.sendEmptyMessageAtTime(1, m35Var.m.getDownTime() + i);
            return z | n35Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            m35Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (m35Var.o) {
                onFling = m35Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (m35Var.j) {
                    c1Var.removeMessages(3);
                    m35Var.j = false;
                } else if (m35Var.k) {
                    boolean onSingleTapUp = n35Var2.onSingleTapUp(motionEvent);
                    if (m35Var.i && (n35Var = m35Var.g) != null) {
                        n35Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = m35Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, m35Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > m35Var.c || Math.abs(xVelocity) > m35Var.c) {
                        onFling = n35Var2.onFling(m35Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = m35Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            m35Var.n = obtain;
            VelocityTracker velocityTracker3 = m35Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                m35Var.v = null;
            }
            m35Var.o = false;
            m35Var.i = false;
            c1Var.removeMessages(1);
            c1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                m35Var.v.recycle();
                m35Var.v = null;
                m35Var.o = false;
                m35Var.h = false;
                m35Var.k = false;
                m35Var.l = false;
                m35Var.i = false;
                if (m35Var.j) {
                    m35Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                m35Var.p = f4;
                m35Var.r = f4;
                m35Var.q = f5;
                m35Var.s = f5;
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                m35Var.o = false;
                m35Var.k = false;
                m35Var.l = false;
                m35Var.i = false;
                if (m35Var.j) {
                    m35Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                m35Var.p = f4;
                m35Var.r = f4;
                m35Var.q = f5;
                m35Var.s = f5;
                m35Var.v.computeCurrentVelocity(1000, m35Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = m35Var.v.getXVelocity(pointerId2);
                float yVelocity2 = m35Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((m35Var.v.getYVelocity(pointerId3) * yVelocity2) + (m35Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            m35Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!m35Var.j) {
            float f6 = m35Var.p - f4;
            float f7 = m35Var.q - f5;
            if (m35Var.o) {
                return m35Var.g.onDoubleTapEvent(motionEvent);
            }
            if (m35Var.k) {
                int i5 = (int) (f4 - m35Var.r);
                int i6 = (int) (f5 - m35Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > m35Var.a) {
                    z2 = n35Var2.onScroll(m35Var.m, motionEvent, f6, f7);
                    m35Var.p = f4;
                    m35Var.q = f5;
                    m35Var.k = false;
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    c1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > m35Var.a) {
                    m35Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = n35Var2.onScroll(m35Var.m, motionEvent, f6, f7);
                m35Var.p = f4;
                m35Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    public final void v(String str, Bitmap bitmap) {
        Integer num = (Integer) p57.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public final void x(long j, String str) {
        Integer num = (Integer) p57.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.a).putLong(str, j);
        } else {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a long"));
        }
    }

    public final void y(String str, vi9 vi9Var) {
        Rating rating;
        float f = vi9Var.b;
        Integer num = (Integer) p57.c.get(str);
        if (num != null && num.intValue() != 3) {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = vi9Var.c;
        if (rating2 == null) {
            boolean b = vi9Var.b();
            int i = vi9Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        vi9Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        vi9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, vi9Var.a());
                        vi9Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !vi9Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        vi9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            vi9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void z(String str, String str2) {
        Integer num = (Integer) p57.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // mq9
    public final void E() {
    }

    @Override // mq9
    public final void G() {
    }

    @Override // n3d
    public final void S() {
    }

    @Override // n3d
    public final void f() {
    }

    @Override // t80
    public final void j() {
    }

    @Override // pc1
    public final void onDismiss() {
    }

    @Override // mfa
    public final void w() {
    }

    @Override // n3d
    public final void J(ArrayList arrayList) {
    }

    @Override // n3d
    public final void a(float f) {
    }

    @Override // ya9
    public final void g(g48 g48Var) {
    }

    @Override // pc1
    public final void x1(pu7 pu7Var) {
    }

    public /* synthetic */ kn4(Object obj) {
        this.a = obj;
    }

    public kn4(Context context, n35 n35Var) {
        this.a = new m35(context, n35Var);
    }
}
