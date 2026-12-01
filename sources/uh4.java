// default package

import android.animation.AnimatorSet;
import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uh4 implements jv7, n3a, rp4, r9, za6, eda, h54, fx4, yn6, k0a, ujb, ya1, sc1, yia, o7, sd8, vkc {
    public final /* synthetic */ byte a;
    public Object b;

    public uh4(Context context, u07 u07Var) {
        this.a = (byte) 18;
        t07 t07Var = ((k07) u07Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new ds6(context, t07Var);
        } else {
            this.b = new cs6(context, t07Var);
        }
    }

    public static float[] P(ArrayList arrayList) {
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
            arrayList2.add((PointF) m00.g(1, arrayList));
        }
        int i20 = i;
        float f12 = ((PointF) arrayList2.get(i20)).x;
        if (f12 > f3) {
            for (int i21 = (int) f12; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f13 = ((PointF) m00.g(1, arrayList2)).x;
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

    @Override // rp4
    public final Cursor A(Uri uri, String[] strArr, String[] strArr2) {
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

    @Override // ujb
    public final void B(byte[] bArr, int i, int i2, tjb tjbVar, ru2 ru2Var) {
        s53 a;
        m28 m28Var = (m28) this.b;
        m28Var.L(i2 + i, bArr);
        m28Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (m28Var.a() > 0) {
            x1f.e("Incomplete Mp4Webvtt Top Level box header found.", m28Var.a() >= 8);
            int m = m28Var.m() - 8;
            if (m28Var.m() == 1987343459) {
                CharSequence charSequence = null;
                r53 r53Var = null;
                while (m > 0) {
                    x1f.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = m28Var.m();
                    int m3 = m28Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = m28Var.a;
                    int i4 = m28Var.b;
                    String str = jhc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    m28Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        h5d h5dVar = new h5d();
                        i5d.e(str2, h5dVar);
                        r53Var = h5dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = i5d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (r53Var != null) {
                    r53Var.a = charSequence;
                    r53Var.b = null;
                    a = r53Var.a();
                } else {
                    Pattern pattern = i5d.a;
                    h5d h5dVar2 = new h5d();
                    h5dVar2.c = charSequence;
                    a = h5dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                m28Var.O(m);
            }
        }
        ru2Var.accept(new v53(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // fx4
    public final void C() {
        dr1 dr1Var = (dr1) this.b;
        View view = dr1Var.a;
        if (view != null) {
            view.setPressed(false);
            dr1Var.a.setSelected(false);
        }
        View view2 = dr1Var.n;
        if (view2 == null || dr1Var.d) {
            return;
        }
        view2.callOnClick();
        dr1Var.d = true;
    }

    @Override // jv7
    public final void C0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        ak4 ak4Var = (ak4) this.b;
        Handler handler = ak4Var.B0;
        mv3 mv3Var = ak4Var.C0;
        handler.removeCallbacks(mv3Var);
        TextView textView = ak4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(mv3Var, 2000L);
    }

    @Override // sc1
    public final long D() {
        cdb cdbVar = ((yfb) this.b).b2;
        if (cdbVar == null) {
            return 0L;
        }
        return (long) (cdbVar.Z * cdbVar.h0);
    }

    @Override // h54
    public final p54 E() {
        return ((tg8) this.b).I0;
    }

    @Override // sc1
    public final void F(yc1 yc1Var) {
        ((yfb) this.b).a0(yc1Var);
    }

    @Override // k0a
    public final boolean F1(int i) {
        return true;
    }

    @Override // yia
    public final boolean G() {
        ((xa8) this.b).I0();
        return true;
    }

    @Override // k0a
    public final gl6 G0() {
        return null;
    }

    @Override // sc1
    public final void H(long j) {
        z74 z74Var;
        jgb jgbVar = ((yfb) this.b).W1;
        if (jgbVar != null) {
            okc okcVar = jgbVar.e;
            if (okcVar == null || ((z74Var = okcVar.d) != null && z74Var.c0())) {
                jgbVar.m(j);
            }
        }
    }

    @Override // ya1
    public final boolean I(String str, ra1 ra1Var) {
        byte b = this.a;
        return false;
    }

    @Override // za6
    public final void J(int i, int i2) {
        ((bc9) this.b).p(i, i2);
    }

    @Override // sc1
    public final void K(p54 p54Var) {
        ((yfb) this.b).B0(p54Var);
    }

    @Override // ujb
    public final int L() {
        return 2;
    }

    public final String N(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            xz5 xz5Var = (xz5) this.b;
            d06 d06Var = new d06(stringWriter, xz5Var.a, xz5Var.b, xz5Var.c, xz5Var.d);
            d06Var.h(obj);
            d06Var.j();
            d06Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final ClipDescription O() {
        return ((it5) this.b).getDescription();
    }

    public final void S() {
        xj5 xj5Var = (xj5) this.b;
        int i = xj5Var.I - 1;
        xj5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (wk5 wk5Var : xj5Var.K) {
            wk5Var.g();
            i2 += wk5Var.Z.a;
        }
        w6c[] w6cVarArr = new w6c[i2];
        int i3 = 0;
        for (wk5 wk5Var2 : xj5Var.K) {
            wk5Var2.g();
            int i4 = wk5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                wk5Var2.g();
                w6cVarArr[i3] = wk5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        xj5Var.J = new x6c(w6cVarArr);
        xj5Var.H.a(xj5Var);
    }

    @Override // ya1
    public final String V() {
        byte b = this.a;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean W(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        ix4 ix4Var;
        boolean z2;
        hx4 hx4Var = (hx4) this.b;
        int i = hx4.w;
        ix4 ix4Var2 = hx4Var.f;
        d1 d1Var = hx4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = hx4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            hx4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & nr7.d4;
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
            if (hx4Var.g != null && ix4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = hx4Var.m;
                if (motionEvent4 != null && (motionEvent3 = hx4Var.n) != null && hasMessages && hx4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < hx4Var.b) {
                        hx4Var.o = true;
                        z = hx4Var.g.onDoubleTap(hx4Var.m) | hx4Var.g.onDoubleTapEvent(motionEvent);
                        hx4Var.p = f4;
                        hx4Var.r = f4;
                        hx4Var.q = f5;
                        hx4Var.s = f5;
                        motionEvent2 = hx4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        hx4Var.m = MotionEvent.obtain(motionEvent);
                        hx4Var.k = true;
                        hx4Var.l = true;
                        hx4Var.h = true;
                        hx4Var.j = false;
                        hx4Var.i = false;
                        if (hx4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, hx4Var.m.getDownTime() + i + hx4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, hx4Var.m.getDownTime() + i);
                        return z | ix4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            hx4Var.p = f4;
            hx4Var.r = f4;
            hx4Var.q = f5;
            hx4Var.s = f5;
            motionEvent2 = hx4Var.m;
            if (motionEvent2 != null) {
            }
            hx4Var.m = MotionEvent.obtain(motionEvent);
            hx4Var.k = true;
            hx4Var.l = true;
            hx4Var.h = true;
            hx4Var.j = false;
            hx4Var.i = false;
            if (hx4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, hx4Var.m.getDownTime() + i);
            return z | ix4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            hx4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (hx4Var.o) {
                onFling = hx4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (hx4Var.j) {
                    d1Var.removeMessages(3);
                    hx4Var.j = false;
                } else if (hx4Var.k) {
                    boolean onSingleTapUp = ix4Var2.onSingleTapUp(motionEvent);
                    if (hx4Var.i && (ix4Var = hx4Var.g) != null) {
                        ix4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = hx4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, hx4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > hx4Var.c || Math.abs(xVelocity) > hx4Var.c) {
                        onFling = ix4Var2.onFling(hx4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = hx4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            hx4Var.n = obtain;
            VelocityTracker velocityTracker3 = hx4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                hx4Var.v = null;
            }
            hx4Var.o = false;
            hx4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                hx4Var.v.recycle();
                hx4Var.v = null;
                hx4Var.o = false;
                hx4Var.h = false;
                hx4Var.k = false;
                hx4Var.l = false;
                hx4Var.i = false;
                if (hx4Var.j) {
                    hx4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                hx4Var.p = f4;
                hx4Var.r = f4;
                hx4Var.q = f5;
                hx4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                hx4Var.o = false;
                hx4Var.k = false;
                hx4Var.l = false;
                hx4Var.i = false;
                if (hx4Var.j) {
                    hx4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                hx4Var.p = f4;
                hx4Var.r = f4;
                hx4Var.q = f5;
                hx4Var.s = f5;
                hx4Var.v.computeCurrentVelocity(1000, hx4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = hx4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = hx4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((hx4Var.v.getYVelocity(pointerId3) * yVelocity2) + (hx4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            hx4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!hx4Var.j) {
            float f6 = hx4Var.p - f4;
            float f7 = hx4Var.q - f5;
            if (hx4Var.o) {
                return hx4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (hx4Var.k) {
                int i5 = (int) (f4 - hx4Var.r);
                int i6 = (int) (f5 - hx4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > hx4Var.a) {
                    z2 = ix4Var2.onScroll(hx4Var.m, motionEvent, f6, f7);
                    hx4Var.p = f4;
                    hx4Var.q = f5;
                    hx4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > hx4Var.a) {
                    hx4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = ix4Var2.onScroll(hx4Var.m, motionEvent, f6, f7);
                hx4Var.p = f4;
                hx4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // za6
    public final void X(int i, int i2) {
        ((bc9) this.b).q(i, i2);
    }

    @Override // k0a
    public final void a2(ArrayList arrayList) {
        w47 w47Var = (w47) this.b;
        String str = w47Var.a0;
        if (str != null) {
            w47Var.U(str, w47Var.d0, w47Var.e0, w47Var.c0, w47Var.b0);
        }
    }

    @Override // sd8
    public final void b() {
        be8 be8Var = (be8) this.b;
        be8Var.a.b0();
        be8Var.b.b0();
    }

    public final jx6 c() {
        jx6 jx6Var = (jx6) this.b;
        if (jx6Var.a == null) {
            ue6.j("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(jx6Var.d) && jx6Var.d < 0.0d) {
            ue6.j("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(jx6Var.e)) {
            ue6.j("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(jx6Var.f) && jx6Var.f >= 0.0d) {
            return jx6Var;
        }
        ue6.j("preloadTime cannot be negative or Nan.");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rp4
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

    @Override // yn6
    public final Object d(Object obj, Object obj2) {
        return ((du4) this.b).apply(obj2);
    }

    @Override // k0a
    public final gl6 e1() {
        return null;
    }

    @Override // sc1
    public final void f(boolean z) {
        jgb jgbVar = ((yfb) this.b).W1;
        if (jgbVar != null) {
            jgbVar.x(-8713, z);
        }
    }

    @Override // vkc
    public final void g(float f) {
        zg8 zg8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 != null || ((zg8Var = photoViewer.g0) != null && zg8Var.y)) {
            if (!photoViewer.H8 && photoViewer.X7.getVisibility() == 0) {
                f = ((photoViewer.Y7.getRightProgress() - photoViewer.Y7.getLeftProgress()) * f) + photoViewer.Y7.getLeftProgress();
            }
            if (photoViewer.z0() == -9223372036854775807L) {
                photoViewer.a3 = f;
            } else {
                photoViewer.C1((int) (f * r0));
            }
            photoViewer.l2(false);
            photoViewer.u3 = false;
        }
    }

    @Override // za6
    public final void g0(int i, int i2) {
        ((bc9) this.b).n(i, i2, null);
    }

    @Override // n3a
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 2:
                jn4 jn4Var = (jn4) this.b;
                float f = jn4Var.b;
                return String.valueOf(Math.round((jn4Var.a.getProgress() * (jn4Var.c - f)) + f));
            default:
                StringBuilder sb = new StringBuilder();
                t73 t73Var = (t73) this.b;
                sb.append((Object) t73Var.a.getText());
                sb.append(" ");
                sb.append((Object) t73Var.b.getText());
                return sb.toString();
        }
    }

    @Override // h54
    public final void h() {
        ((tg8) this.b).u0(null, true);
    }

    @Override // o7
    public final void h2() {
        td8 td8Var = (td8) this.b;
        td8Var.R.setText(ve6.M0(td8Var.Z ? 2131745066 : 2131745065, null));
        td8Var.R.setIcon(td8Var.Z ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // vkc
    public final void i(float f) {
        lg8 lg8Var;
        lg8 lg8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        zg8 zg8Var = photoViewer.g0;
        if (zg8Var != null && zg8Var.y && (lg8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - wkc.S;
            lg8Var2.O = zg8Var;
            if (lg8Var2.a0 != 0) {
                lg8Var2.a0 = 0L;
                lg8Var2.g0 = null;
                lg8Var2.f0 = null;
                lg8Var2.e0 = null;
                lg8Var2.b(-1);
            }
            if (i != 0) {
                lg8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (lg8Var2.n != i2) {
                    lg8Var2.n = i2;
                }
            }
            lg8Var2.E = gl.h0((int) (((long) (zg8Var.getVideoDuration() * f)) / 1000), false, false);
            lg8Var2.F = (int) Math.ceil(lg8Var2.G.measureText(r0));
            lg8Var2.invalidate();
            if (lg8Var2.f != null) {
                Utilities.e.a(lg8Var2.f);
            }
            double videoDuration = (f * zg8Var.getVideoDuration()) / 1000.0d;
            lg8Var2.P = videoDuration;
            String b = zg8Var.b((int) videoDuration);
            if (b != null) {
                lg8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (lg8Var = photoViewer.s3) != null) {
            lg8Var.e(photoViewer.S4, f, photoViewer.q3.h - wkc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override // sc1
    public final FrameLayout j() {
        return ((yfb) this.b).C1;
    }

    @Override // n3a
    public final int j0() {
        byte b = this.a;
        return 0;
    }

    @Override // r9
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        js4 js4Var = (js4) this.b;
        fs4 fs4Var = (fs4) js4Var.F.pollFirst();
        if (fs4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = fs4Var.a;
        int i = fs4Var.b;
        gr4 n = js4Var.c.n(str);
        if (n != null) {
            n.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // sc1
    public final ysb l() {
        return ((yfb) this.b).w1;
    }

    @Override // sc1
    public final yc1 m() {
        yfb yfbVar = (yfb) this.b;
        yfbVar.f2 = true;
        return yfbVar.e0();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0069  */
    @Override // n3a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        switch (this.a) {
            case 2:
                jn4 jn4Var = (jn4) this.b;
                float f2 = jn4Var.b;
                float A = of4.A(jn4Var.c, f2, f, f2);
                jn4Var.d = A;
                if (z) {
                    qn qnVar = jn4Var.e;
                    qnVar.getClass();
                    qnVar.c(null, A);
                }
                jn4Var.invalidate();
                break;
            default:
                t73 t73Var = (t73) this.b;
                if (f > 0.25f) {
                    float f3 = f - 0.25f;
                    if (f3 >= 0.25f) {
                        float f4 = f3 - 0.25f;
                        if (f4 > 0.25f) {
                            i = (int) ((((f4 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                            long j = i;
                            t73Var.b.setText(ve6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, gl.j0(j, false, false)));
                            t73Var.d = j;
                            zpb[] zpbVarArr = t73Var.h;
                            AnimatorSet[] animatorSetArr = t73Var.n;
                            i2 = t73Var.e;
                            i3 = t73Var.r.videosRow;
                            if (i2 != i3) {
                                t73Var.f.setText(ve6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, gl.j0(j, false, false)));
                                boolean z2 = i > 2097152;
                                if (z2 != zpbVarArr[0].isEnabled()) {
                                    ArrayList arrayList = new ArrayList();
                                    zpbVarArr[0].e(arrayList, z2);
                                    AnimatorSet animatorSet = animatorSetArr[0];
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        animatorSetArr[0] = null;
                                    }
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    animatorSetArr[0] = animatorSet2;
                                    animatorSet2.playTogether(arrayList);
                                    animatorSetArr[0].addListener(new rh2(t73Var, (byte) 6));
                                    animatorSetArr[0].setDuration(150L);
                                    animatorSetArr[0].start();
                                    break;
                                }
                            }
                        } else {
                            B = m00.B(f4, 0.25f, 9.437184E7f, 1.048576E7f);
                        }
                    } else {
                        B = m00.B(f3, 0.25f, 9437184.0f, 1048576.0f);
                    }
                } else {
                    B = m00.B(f, 0.25f, 536576.0f, 512000.0f);
                }
                i = (int) B;
                long j2 = i;
                t73Var.b.setText(ve6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, gl.j0(j2, false, false)));
                t73Var.d = j2;
                zpb[] zpbVarArr2 = t73Var.h;
                AnimatorSet[] animatorSetArr2 = t73Var.n;
                i2 = t73Var.e;
                i3 = t73Var.r.videosRow;
                if (i2 != i3) {
                }
                break;
        }
    }

    @Override // k0a
    public final void o(int i) {
        ((w47) this.b).f();
    }

    @Override // ya1
    public final void onDismiss() {
        byte b = this.a;
    }

    @Override // fx4
    public final boolean onDown(MotionEvent motionEvent) {
        dr1 dr1Var = (dr1) this.b;
        View view = dr1Var.a;
        if (view != null) {
            view.setPressed(true);
            dr1Var.a.setSelected(true);
            dr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // fx4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // fx4
    public final void onLongPress(MotionEvent motionEvent) {
        dr1 dr1Var = (dr1) this.b;
        ov1 ov1Var = dr1Var.x;
        if (dr1Var.a != null) {
            ov1Var.i9 = pd0.b(ov1Var, dr1Var.w, ov1Var.l6, ov1Var.c(), ov1Var.Da);
            m8 m8Var = ov1Var.i9;
            if (m8Var != null) {
                dr1Var.b = m8Var;
                m8Var.setOnDismissListener(new x6(dr1Var, (byte) 3));
                ov1Var.A0.G0();
                ov1Var.C0.R = false;
                ImageView imageView = dr1Var.w;
                ov1Var.Mb(imageView);
                ov1Var.x6(false, imageView != ov1Var.y1, 0.3f);
                ov1Var.F7(false);
                zs1 zs1Var = ov1Var.O3;
                if (zs1Var != null) {
                    zs1Var.d(1, true);
                }
                UndoView undoView = ov1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                as1 as1Var = ov1Var.a0;
                if (as1Var == null || as1Var.getEditField() == null) {
                    return;
                }
                ov1Var.a0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // fx4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // fx4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        dr1 dr1Var = (dr1) this.b;
        if (dr1Var.e || (view = dr1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        dr1Var.e = true;
        return true;
    }

    @Override // sc1
    public final yc1 p() {
        g18 g18Var = ((yfb) this.b).H0;
        for (int i = 0; i < g18Var.getChildCount(); i++) {
            if (g18Var.getChildAt(i) instanceof yc1) {
                return (yc1) g18Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // sc1
    public final long q() {
        jgb jgbVar = ((yfb) this.b).W1;
        if (jgbVar != null) {
            return jgbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // za6
    public final void r(int i, int i2) {
        ((bc9) this.b).j(i, i2);
    }

    @Override // ujb
    public final /* synthetic */ kjb s(int i, int i2, byte[] bArr) {
        return mm9.c(this, bArr, i2);
    }

    @Override // sc1
    public final FrameLayout t() {
        return (yfb) this.b;
    }

    @Override // sd8
    public final void u(String str) {
        ((be8) this.b).l0(str);
    }

    @Override // ya1
    public final void u0(rl7 rl7Var) {
        switch (this.a) {
            case 22:
                break;
            default:
                j58 j58Var = (j58) this.b;
                if (!TextUtils.isEmpty(rl7Var.b)) {
                    j58Var.Z[0].setText(rl7Var.b);
                }
                if (!TextUtils.isEmpty(rl7Var.d)) {
                    j58Var.Z[1].setText(rl7Var.d);
                }
                if (!TextUtils.isEmpty(rl7Var.c)) {
                    j58Var.Z[2].setText(rl7Var.c);
                }
                int i = rl7Var.n;
                if (i != 0) {
                    if (i == 1) {
                        j58Var.x = "male";
                        j58Var.Z[4].setText(ve6.M0(2131747227, null));
                    } else if (i == 2) {
                        j58Var.x = "female";
                        j58Var.Z[4].setText(ve6.M0(2131747288, null));
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.m)) {
                    String str = rl7Var.m;
                    j58Var.s = str;
                    String str2 = (String) j58Var.Z0.get(str);
                    if (str2 != null) {
                        j58Var.Z[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.l)) {
                    String str3 = rl7Var.l;
                    j58Var.w = str3;
                    String str4 = (String) j58Var.Z0.get(str3);
                    if (str4 != null) {
                        j58Var.Z[6].setText(str4);
                    }
                }
                int i2 = rl7Var.k;
                if (i2 > 0 && rl7Var.j > 0 && rl7Var.i > 0) {
                    j58Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(rl7Var.j), Integer.valueOf(rl7Var.i)));
                    break;
                }
                break;
        }
    }

    @Override // ya1
    public final void v(String str) {
        switch (this.a) {
            case 22:
                String c = y01.c(str);
                if (!TextUtils.isEmpty(c)) {
                    fg7.s1(((ep7) this.b).a).a2().a(c, null, new mm0((byte) 19));
                    break;
                } else {
                    gl.d3(new xj6((byte) 6));
                    break;
                }
        }
    }

    @Override // n3a
    public final void x() {
        byte b = this.a;
    }

    @Override // sc1
    public final long y() {
        cdb cdbVar = ((yfb) this.b).b2;
        if (cdbVar == null) {
            return 0L;
        }
        return (long) (cdbVar.a0 * cdbVar.h0);
    }

    @Override // eda
    public final void z(fda fdaVar) {
        xj5 xj5Var = (xj5) this.b;
        xj5Var.H.z(xj5Var);
    }

    private final void M(String str) {
    }

    private final void Q() {
    }

    private final void R() {
    }

    private final void T() {
    }

    private final void U() {
    }

    private final void e(rl7 rl7Var) {
    }

    @Override // ujb
    public final void reset() {
    }

    @Override // yia
    public final void w() {
    }

    @Override // o7
    public final void z0() {
    }

    public uh4(MediaInfo mediaInfo) {
        this.a = (byte) 19;
        jx6 jx6Var = new jx6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = jx6Var;
        } else {
            ue6.j("media cannot be null.");
            throw null;
        }
    }

    public uh4(JSONObject jSONObject) {
        this.a = (byte) 19;
        this.b = new jx6(jSONObject);
    }

    public uh4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new m28();
                break;
        }
    }

    public uh4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new ht5(uri, clipDescription, uri2);
        } else {
            this.b = new vn3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 12);
        }
    }

    public uh4(Context context, Uri uri) {
        this.a = (byte) 3;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public uh4(Context context, ix4 ix4Var) {
        this.a = (byte) 5;
        this.b = new hx4(context, ix4Var);
    }

    public /* synthetic */ uh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
