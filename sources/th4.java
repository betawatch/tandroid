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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class th4 implements kv7, o3a, qp4, r9, za6, fda, g54, ex4, xn6, l0a, vjb, ya1, sc1, zia, o7, td8, ykc {
    public final /* synthetic */ byte a;
    public Object b;

    public th4(Context context, t07 t07Var) {
        this.a = (byte) 18;
        s07 s07Var = ((j07) t07Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new cs6(context, s07Var);
        } else {
            this.b = new bs6(context, s07Var);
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

    @Override // qp4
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

    @Override // vjb
    public final void B(byte[] bArr, int i, int i2, ujb ujbVar, ru2 ru2Var) {
        s53 a;
        n28 n28Var = (n28) this.b;
        n28Var.L(i2 + i, bArr);
        n28Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (n28Var.a() > 0) {
            y1f.e("Incomplete Mp4Webvtt Top Level box header found.", n28Var.a() >= 8);
            int m = n28Var.m() - 8;
            if (n28Var.m() == 1987343459) {
                CharSequence charSequence = null;
                r53 r53Var = null;
                while (m > 0) {
                    y1f.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = n28Var.m();
                    int m3 = n28Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = n28Var.a;
                    int i4 = n28Var.b;
                    String str = mhc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    n28Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        j5d j5dVar = new j5d();
                        k5d.e(str2, j5dVar);
                        r53Var = j5dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = k5d.f(null, str2.trim(), Collections.EMPTY_LIST);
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
                    Pattern pattern = k5d.a;
                    j5d j5dVar2 = new j5d();
                    j5dVar2.c = charSequence;
                    a = j5dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                n28Var.O(m);
            }
        }
        ru2Var.accept(new v53(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // ex4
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

    @Override // kv7
    public final void C0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        ak4 ak4Var = (ak4) this.b;
        Handler handler = ak4Var.B0;
        lv3 lv3Var = ak4Var.C0;
        handler.removeCallbacks(lv3Var);
        TextView textView = ak4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(lv3Var, 2000L);
    }

    @Override // sc1
    public final long D() {
        ddb ddbVar = ((zfb) this.b).b2;
        if (ddbVar == null) {
            return 0L;
        }
        return (long) (ddbVar.Z * ddbVar.h0);
    }

    @Override // g54
    public final o54 E() {
        return ((ug8) this.b).I0;
    }

    @Override // sc1
    public final void F(yc1 yc1Var) {
        ((zfb) this.b).a0(yc1Var);
    }

    @Override // l0a
    public final boolean F1(int i) {
        return true;
    }

    @Override // zia
    public final boolean G() {
        ((ya8) this.b).I0();
        return true;
    }

    @Override // l0a
    public final fl6 G0() {
        return null;
    }

    @Override // sc1
    public final void H(long j) {
        y74 y74Var;
        kgb kgbVar = ((zfb) this.b).W1;
        if (kgbVar != null) {
            rkc rkcVar = kgbVar.e;
            if (rkcVar == null || ((y74Var = rkcVar.d) != null && y74Var.c0())) {
                kgbVar.m(j);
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
        ((cc9) this.b).p(i, i2);
    }

    @Override // sc1
    public final void K(o54 o54Var) {
        ((zfb) this.b).B0(o54Var);
    }

    @Override // vjb
    public final int L() {
        return 2;
    }

    public final String N(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            wz5 wz5Var = (wz5) this.b;
            c06 c06Var = new c06(stringWriter, wz5Var.a, wz5Var.b, wz5Var.c, wz5Var.d);
            c06Var.h(obj);
            c06Var.j();
            c06Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final ClipDescription O() {
        return ((ht5) this.b).getDescription();
    }

    public final void S() {
        wj5 wj5Var = (wj5) this.b;
        int i = wj5Var.I - 1;
        wj5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (vk5 vk5Var : wj5Var.K) {
            vk5Var.g();
            i2 += vk5Var.Z.a;
        }
        y6c[] y6cVarArr = new y6c[i2];
        int i3 = 0;
        for (vk5 vk5Var2 : wj5Var.K) {
            vk5Var2.g();
            int i4 = vk5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                vk5Var2.g();
                y6cVarArr[i3] = vk5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        wj5Var.J = new z6c(y6cVarArr);
        wj5Var.H.a(wj5Var);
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
        hx4 hx4Var;
        boolean z2;
        gx4 gx4Var = (gx4) this.b;
        int i = gx4.w;
        hx4 hx4Var2 = gx4Var.f;
        d1 d1Var = gx4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = gx4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            gx4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & or7.d4;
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
            if (gx4Var.g != null && hx4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = gx4Var.m;
                if (motionEvent4 != null && (motionEvent3 = gx4Var.n) != null && hasMessages && gx4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < gx4Var.b) {
                        gx4Var.o = true;
                        z = gx4Var.g.onDoubleTap(gx4Var.m) | gx4Var.g.onDoubleTapEvent(motionEvent);
                        gx4Var.p = f4;
                        gx4Var.r = f4;
                        gx4Var.q = f5;
                        gx4Var.s = f5;
                        motionEvent2 = gx4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        gx4Var.m = MotionEvent.obtain(motionEvent);
                        gx4Var.k = true;
                        gx4Var.l = true;
                        gx4Var.h = true;
                        gx4Var.j = false;
                        gx4Var.i = false;
                        if (gx4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, gx4Var.m.getDownTime() + i + gx4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, gx4Var.m.getDownTime() + i);
                        return z | hx4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            gx4Var.p = f4;
            gx4Var.r = f4;
            gx4Var.q = f5;
            gx4Var.s = f5;
            motionEvent2 = gx4Var.m;
            if (motionEvent2 != null) {
            }
            gx4Var.m = MotionEvent.obtain(motionEvent);
            gx4Var.k = true;
            gx4Var.l = true;
            gx4Var.h = true;
            gx4Var.j = false;
            gx4Var.i = false;
            if (gx4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, gx4Var.m.getDownTime() + i);
            return z | hx4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            gx4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (gx4Var.o) {
                onFling = gx4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (gx4Var.j) {
                    d1Var.removeMessages(3);
                    gx4Var.j = false;
                } else if (gx4Var.k) {
                    boolean onSingleTapUp = hx4Var2.onSingleTapUp(motionEvent);
                    if (gx4Var.i && (hx4Var = gx4Var.g) != null) {
                        hx4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = gx4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, gx4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > gx4Var.c || Math.abs(xVelocity) > gx4Var.c) {
                        onFling = hx4Var2.onFling(gx4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = gx4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            gx4Var.n = obtain;
            VelocityTracker velocityTracker3 = gx4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                gx4Var.v = null;
            }
            gx4Var.o = false;
            gx4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                gx4Var.v.recycle();
                gx4Var.v = null;
                gx4Var.o = false;
                gx4Var.h = false;
                gx4Var.k = false;
                gx4Var.l = false;
                gx4Var.i = false;
                if (gx4Var.j) {
                    gx4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                gx4Var.p = f4;
                gx4Var.r = f4;
                gx4Var.q = f5;
                gx4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                gx4Var.o = false;
                gx4Var.k = false;
                gx4Var.l = false;
                gx4Var.i = false;
                if (gx4Var.j) {
                    gx4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                gx4Var.p = f4;
                gx4Var.r = f4;
                gx4Var.q = f5;
                gx4Var.s = f5;
                gx4Var.v.computeCurrentVelocity(1000, gx4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = gx4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = gx4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((gx4Var.v.getYVelocity(pointerId3) * yVelocity2) + (gx4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            gx4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!gx4Var.j) {
            float f6 = gx4Var.p - f4;
            float f7 = gx4Var.q - f5;
            if (gx4Var.o) {
                return gx4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (gx4Var.k) {
                int i5 = (int) (f4 - gx4Var.r);
                int i6 = (int) (f5 - gx4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > gx4Var.a) {
                    z2 = hx4Var2.onScroll(gx4Var.m, motionEvent, f6, f7);
                    gx4Var.p = f4;
                    gx4Var.q = f5;
                    gx4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > gx4Var.a) {
                    gx4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = hx4Var2.onScroll(gx4Var.m, motionEvent, f6, f7);
                gx4Var.p = f4;
                gx4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // za6
    public final void X(int i, int i2) {
        ((cc9) this.b).q(i, i2);
    }

    @Override // l0a
    public final void a2(ArrayList arrayList) {
        v47 v47Var = (v47) this.b;
        String str = v47Var.a0;
        if (str != null) {
            v47Var.U(str, v47Var.d0, v47Var.e0, v47Var.c0, v47Var.b0);
        }
    }

    @Override // td8
    public final void b() {
        ce8 ce8Var = (ce8) this.b;
        ce8Var.a.c0();
        ce8Var.b.c0();
    }

    public final ix6 c() {
        ix6 ix6Var = (ix6) this.b;
        if (ix6Var.a == null) {
            te6.i("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(ix6Var.d) && ix6Var.d < 0.0d) {
            te6.i("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(ix6Var.e)) {
            te6.i("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(ix6Var.f) && ix6Var.f >= 0.0d) {
            return ix6Var;
        }
        te6.i("preloadTime cannot be negative or Nan.");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qp4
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

    @Override // xn6
    public final Object d(Object obj, Object obj2) {
        return ((cu4) this.b).apply(obj2);
    }

    @Override // l0a
    public final fl6 e1() {
        return null;
    }

    @Override // sc1
    public final void f(boolean z) {
        kgb kgbVar = ((zfb) this.b).W1;
        if (kgbVar != null) {
            kgbVar.x(-8713, z);
        }
    }

    @Override // ykc
    public final void g(float f) {
        ah8 ah8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 != null || ((ah8Var = photoViewer.g0) != null && ah8Var.y)) {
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
        ((cc9) this.b).n(i, i2, null);
    }

    @Override // o3a
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 2:
                in4 in4Var = (in4) this.b;
                float f = in4Var.b;
                return String.valueOf(Math.round((in4Var.a.getProgress() * (in4Var.c - f)) + f));
            default:
                StringBuilder sb = new StringBuilder();
                t73 t73Var = (t73) this.b;
                sb.append((Object) t73Var.a.getText());
                sb.append(" ");
                sb.append((Object) t73Var.b.getText());
                return sb.toString();
        }
    }

    @Override // g54
    public final void h() {
        ((ug8) this.b).t0(null, true);
    }

    @Override // o7
    public final void h2() {
        ud8 ud8Var = (ud8) this.b;
        ud8Var.R.setText(ue6.M0(ud8Var.Z ? 2131745064 : 2131745063, null));
        ud8Var.R.setIcon(ud8Var.Z ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // ykc
    public final void i(float f) {
        mg8 mg8Var;
        mg8 mg8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ah8 ah8Var = photoViewer.g0;
        if (ah8Var != null && ah8Var.y && (mg8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - zkc.S;
            mg8Var2.O = ah8Var;
            if (mg8Var2.a0 != 0) {
                mg8Var2.a0 = 0L;
                mg8Var2.g0 = null;
                mg8Var2.f0 = null;
                mg8Var2.e0 = null;
                mg8Var2.b(-1);
            }
            if (i != 0) {
                mg8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (mg8Var2.n != i2) {
                    mg8Var2.n = i2;
                }
            }
            mg8Var2.E = gl.h0((int) (((long) (ah8Var.getVideoDuration() * f)) / 1000), false, false);
            mg8Var2.F = (int) Math.ceil(mg8Var2.G.measureText(r0));
            mg8Var2.invalidate();
            if (mg8Var2.f != null) {
                Utilities.e.a(mg8Var2.f);
            }
            double videoDuration = (f * ah8Var.getVideoDuration()) / 1000.0d;
            mg8Var2.P = videoDuration;
            String b = ah8Var.b((int) videoDuration);
            if (b != null) {
                mg8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (mg8Var = photoViewer.s3) != null) {
            mg8Var.e(photoViewer.S4, f, photoViewer.q3.h - zkc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override // sc1
    public final FrameLayout j() {
        return ((zfb) this.b).C1;
    }

    @Override // o3a
    public final int j0() {
        byte b = this.a;
        return 0;
    }

    @Override // r9
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        is4 is4Var = (is4) this.b;
        es4 es4Var = (es4) is4Var.F.pollFirst();
        if (es4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = es4Var.a;
        int i = es4Var.b;
        fr4 n = is4Var.c.n(str);
        if (n != null) {
            n.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // sc1
    public final atb l() {
        return ((zfb) this.b).w1;
    }

    @Override // sc1
    public final yc1 m() {
        zfb zfbVar = (zfb) this.b;
        zfbVar.f2 = true;
        return zfbVar.e0();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0069  */
    @Override // o3a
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
                in4 in4Var = (in4) this.b;
                float f2 = in4Var.b;
                float A = nf4.A(in4Var.c, f2, f, f2);
                in4Var.d = A;
                if (z) {
                    qn qnVar = in4Var.e;
                    qnVar.getClass();
                    qnVar.c(null, A);
                }
                in4Var.invalidate();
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
                            t73Var.b.setText(ue6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, gl.j0(j, false, false)));
                            t73Var.d = j;
                            bqb[] bqbVarArr = t73Var.h;
                            AnimatorSet[] animatorSetArr = t73Var.n;
                            i2 = t73Var.e;
                            i3 = t73Var.r.videosRow;
                            if (i2 != i3) {
                                t73Var.f.setText(ue6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, gl.j0(j, false, false)));
                                boolean z2 = i > 2097152;
                                if (z2 != bqbVarArr[0].isEnabled()) {
                                    ArrayList arrayList = new ArrayList();
                                    bqbVarArr[0].e(arrayList, z2);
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
                t73Var.b.setText(ue6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, gl.j0(j2, false, false)));
                t73Var.d = j2;
                bqb[] bqbVarArr2 = t73Var.h;
                AnimatorSet[] animatorSetArr2 = t73Var.n;
                i2 = t73Var.e;
                i3 = t73Var.r.videosRow;
                if (i2 != i3) {
                }
                break;
        }
    }

    @Override // l0a
    public final void o(int i) {
        ((v47) this.b).f();
    }

    @Override // ya1
    public final void onDismiss() {
        byte b = this.a;
    }

    @Override // ex4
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

    @Override // ex4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // ex4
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
                ov1Var.Nb(imageView);
                ov1Var.y6(false, imageView != ov1Var.y1, 0.3f);
                ov1Var.G7(false);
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

    @Override // ex4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // ex4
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
        h18 h18Var = ((zfb) this.b).H0;
        for (int i = 0; i < h18Var.getChildCount(); i++) {
            if (h18Var.getChildAt(i) instanceof yc1) {
                return (yc1) h18Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // sc1
    public final long q() {
        kgb kgbVar = ((zfb) this.b).W1;
        if (kgbVar != null) {
            return kgbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // za6
    public final void r(int i, int i2) {
        ((cc9) this.b).j(i, i2);
    }

    @Override // vjb
    public final /* synthetic */ ljb s(int i, int i2, byte[] bArr) {
        return nm9.c(this, bArr, i2);
    }

    @Override // sc1
    public final FrameLayout t() {
        return (zfb) this.b;
    }

    @Override // td8
    public final void u(String str) {
        ((ce8) this.b).m0(str);
    }

    @Override // ya1
    public final void u0(rl7 rl7Var) {
        switch (this.a) {
            case 22:
                break;
            default:
                l58 l58Var = (l58) this.b;
                if (!TextUtils.isEmpty(rl7Var.b)) {
                    l58Var.Z[0].setText(rl7Var.b);
                }
                if (!TextUtils.isEmpty(rl7Var.d)) {
                    l58Var.Z[1].setText(rl7Var.d);
                }
                if (!TextUtils.isEmpty(rl7Var.c)) {
                    l58Var.Z[2].setText(rl7Var.c);
                }
                int i = rl7Var.n;
                if (i != 0) {
                    if (i == 1) {
                        l58Var.x = "male";
                        l58Var.Z[4].setText(ue6.M0(2131747225, null));
                    } else if (i == 2) {
                        l58Var.x = "female";
                        l58Var.Z[4].setText(ue6.M0(2131747286, null));
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.m)) {
                    String str = rl7Var.m;
                    l58Var.s = str;
                    String str2 = (String) l58Var.Z0.get(str);
                    if (str2 != null) {
                        l58Var.Z[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.l)) {
                    String str3 = rl7Var.l;
                    l58Var.w = str3;
                    String str4 = (String) l58Var.Z0.get(str3);
                    if (str4 != null) {
                        l58Var.Z[6].setText(str4);
                    }
                }
                int i2 = rl7Var.k;
                if (i2 > 0 && rl7Var.j > 0 && rl7Var.i > 0) {
                    l58Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(rl7Var.j), Integer.valueOf(rl7Var.i)));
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
                    gl.d3(new wj6((byte) 6));
                    break;
                }
        }
    }

    @Override // o3a
    public final void x() {
        byte b = this.a;
    }

    @Override // sc1
    public final long y() {
        ddb ddbVar = ((zfb) this.b).b2;
        if (ddbVar == null) {
            return 0L;
        }
        return (long) (ddbVar.a0 * ddbVar.h0);
    }

    @Override // fda
    public final void z(gda gdaVar) {
        wj5 wj5Var = (wj5) this.b;
        wj5Var.H.z(wj5Var);
    }

    private final void Q() {
    }

    private final void R() {
    }

    private final void T() {
    }

    private final void U() {
    }

    @Override // vjb
    public final void reset() {
    }

    @Override // zia
    public final void w() {
    }

    @Override // o7
    public final void z0() {
    }

    private final void M(String str) {
    }

    private final void e(rl7 rl7Var) {
    }

    public th4(MediaInfo mediaInfo) {
        this.a = (byte) 19;
        ix6 ix6Var = new ix6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = ix6Var;
        } else {
            te6.i("media cannot be null.");
            throw null;
        }
    }

    public th4(JSONObject jSONObject) {
        this.a = (byte) 19;
        this.b = new ix6(jSONObject);
    }

    public th4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new n28();
                break;
        }
    }

    public th4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new gt5(uri, clipDescription, uri2);
        } else {
            this.b = new un3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 12);
        }
    }

    public th4(Context context, Uri uri) {
        this.a = (byte) 3;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public th4(Context context, hx4 hx4Var) {
        this.a = (byte) 5;
        this.b = new gx4(context, hx4Var);
    }

    public /* synthetic */ th4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
