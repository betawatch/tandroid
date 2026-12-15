// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class aj9 implements yz7, qr, qd6, yb1, u7a, g87, vf9, hua, mx5, kh9, qb4, r4a, v63, mh6, b4a, i6a, ml2 {
    public static aj9 c;
    public Object a;
    public static final Object b = new Object();
    public static final k3f d = new k3f(1);

    public aj9(byte b2) {
        y9f y9fVar;
        switch (b2) {
            case 3:
                if (Build.VERSION.SDK_INT < 26) {
                    this.a = new w4(this);
                    break;
                } else {
                    this.a = new x4(this);
                    break;
                }
            case 22:
                this.a = new c09(ez4.l, (byte) 5);
                break;
            default:
                try {
                    y9fVar = (y9f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    y9fVar = d;
                }
                y9f[] y9fVarArr = {k3f.b, y9fVar};
                p8f p8fVar = new p8f();
                p8fVar.a = y9fVarArr;
                Charset charset = a4f.a;
                this.a = p8fVar;
                break;
        }
    }

    public static aj9 O() {
        aj9 aj9Var;
        synchronized (b) {
            aj9Var = c;
            if (aj9Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                Looper looper = handlerThread.getLooper();
                aj9 aj9Var2 = new aj9();
                di9 di9Var = new di9(looper);
                Looper.getMainLooper();
                aj9Var2.a = di9Var;
                c = aj9Var2;
                aj9Var = aj9Var2;
            }
        }
        return aj9Var;
    }

    public static float[] P(ArrayList arrayList) {
        float f;
        int i;
        int i2;
        float f2;
        double d2;
        double d3;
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
        double d4 = 1.0d;
        if (size2 <= 0 || size2 == 1) {
            i = 0;
            i2 = 1;
            f2 = 255.0f;
            d2 = 1.0d;
            d3 = 6.0d;
            dArr = null;
        } else {
            char c2 = 2;
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size2, 3);
            double[] dArr3 = new double[size2];
            double[] dArr4 = dArr2[0];
            dArr4[1] = 1.0d;
            double d5 = 0.0d;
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
                double d6 = d4;
                PointF pointF4 = (PointF) arrayList.get(i8);
                double[] dArr5 = dArr2[i7];
                char c3 = c2;
                float f4 = pointF3.x;
                double d7 = d5;
                int i9 = i4;
                int i10 = i6;
                double d8 = f4 - pointF2.x;
                dArr5[i9] = d8 / 6.0d;
                float f5 = pointF4.x;
                float f6 = f;
                dArr5[i10] = (f5 - r14) / 3.0d;
                double d9 = f5 - f4;
                dArr5[c3] = d9 / 6.0d;
                float f7 = pointF4.y;
                float f8 = pointF3.y;
                dArr3[i7] = ((f7 - f8) / d9) - ((f8 - pointF2.y) / d8);
                i7 = i8;
                c2 = c3;
                d4 = d6;
                d5 = d7;
                i4 = i9;
                i6 = i10;
                f = f6;
            }
            i = i4;
            i2 = i6;
            f2 = f;
            d2 = d4;
            char c4 = c2;
            double d10 = d5;
            d3 = 6.0d;
            dArr3[i] = d10;
            dArr3[i3] = d10;
            double[] dArr6 = dArr2[i3];
            dArr6[i2] = d2;
            dArr6[i] = d10;
            dArr6[c4] = d10;
            for (int i11 = i2; i11 < size2; i11++) {
                double[] dArr7 = dArr2[i11];
                double d11 = dArr7[i];
                int i12 = i11 - 1;
                double[] dArr8 = dArr2[i12];
                double d12 = d11 / dArr8[i2];
                dArr7[i2] = dArr7[i2] - (dArr8[c4] * d12);
                dArr7[i] = d10;
                dArr3[i11] = dArr3[i11] - (d12 * dArr3[i12]);
            }
            for (int i13 = size2 - 2; i13 >= 0; i13--) {
                double[] dArr9 = dArr2[i13];
                double d13 = dArr9[c4];
                int i14 = i13 + 1;
                double[] dArr10 = dArr2[i14];
                double d14 = d13 / dArr10[i2];
                dArr9[i2] = dArr9[i2] - (dArr10[i] * d14);
                dArr9[c4] = d10;
                dArr3[i13] = dArr3[i13] - (d14 * dArr3[i14]);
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
                        double d15 = f9 - pointF5.x;
                        double d16 = (f10 - r12) / d15;
                        double d17 = d2 - d16;
                        int i19 = length;
                        double[] dArr11 = dArr;
                        float f11 = (float) (((((((d16 * d16) * d16) - d16) * dArr11[i17]) + ((((d17 * d17) * d17) - d17) * dArr11[i16])) * ((d15 * d15) / d3)) + (pointF6.y * d16) + (pointF7.y * d17));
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
            arrayList2.add((PointF) o40.h(1, arrayList));
        }
        int i20 = i;
        float f12 = ((PointF) arrayList2.get(i20)).x;
        if (f12 > f3) {
            for (int i21 = (int) f12; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f13 = ((PointF) o40.h(1, arrayList2)).x;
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

    public static Task T(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        n4c.c(1, new p1e(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    @Override // hua
    public final float B() {
        return o40.d(9.66f, oh0.h(((vk1) this.a).U0), 0);
    }

    @Override // qd6
    public final void C() {
        ((ud0) this.a).a.invalidate();
    }

    @Override // hua
    public final int D() {
        vk1 vk1Var = (vk1) this.a;
        return vk1Var.V0 + vk1Var.W0;
    }

    @Override // qb4
    public final void E(float f, int i) {
        ra2 ra2Var = (ra2) this.a;
        ra2Var.c.setLayerType(0, null);
        if (f == 0.0f && !ra2Var.P) {
            ra2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ra2Var.F.setFocusableInTouchMode(false);
            }
        }
        uv7.e().k(uv7.m1, 512);
    }

    public v4 H(int i) {
        return null;
    }

    @Override // yb1
    public final void I(String str) {
        zw0 zw0Var = (zw0) this.a;
        try {
            zw0Var.Q = System.currentTimeMillis();
            zw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e) {
            cg4.g(e, true);
        }
    }

    @Override // g87
    public final void J(int i, int i2, CharSequence charSequence, boolean z) {
        xc1 xc1Var = ((dd1) this.a).f;
        if (xc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                ry3.l(spannableStringBuilder, xc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            xc1Var.setText(spannableStringBuilder);
            xc1Var.setSelection(i + charSequence.length());
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw js4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qc3 K(wl4 wl4Var) {
        in7 in7Var;
        r74 r74Var;
        int i;
        int f;
        int f2;
        koc D = wl4Var.D();
        r74 r74Var2 = wl4Var.B().a;
        ks4 B = wl4Var.B();
        koc D2 = wl4Var.D();
        int i2 = ft8.G(8)[B.b];
        bl0 bl0Var = (bl0) wl4Var.b;
        int i3 = bl0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (zu2.a(i2, i5, i6)) {
                    bl0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = D2.a << 2;
        int i9 = i8 + 17;
        int i10 = D2.d;
        bl0 bl0Var2 = new bl0(i9, i9);
        bl0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        bl0Var2.d(i11, 0, 8, 9);
        bl0Var2.d(0, i11, 9, 8);
        int[] iArr = D2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    bl0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        bl0Var2.d(6, 9, 1, i8);
        bl0Var2.d(9, 6, i8, 1);
        if (D2.a > 6) {
            int i19 = i8 + 6;
            bl0Var2.d(i19, 0, 3, 6);
            bl0Var2.d(0, i19, 6, 3);
        }
        byte[] bArr = new byte[i10];
        int i20 = i3 - 1;
        int i21 = i20;
        boolean z = true;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (i21 > 0) {
            if (i21 == i17) {
                i21--;
            }
            int i25 = 0;
            while (i25 < i3) {
                int i26 = z ? i20 - i25 : i25;
                int i27 = i18;
                int i28 = 0;
                for (int i29 = i16; i28 < i29; i29 = 2) {
                    int i30 = i21 - i28;
                    if (!bl0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (bl0Var.b(i30, i26)) {
                            i24 |= 1;
                        }
                        if (i23 == 8) {
                            bArr[i22] = (byte) i24;
                            i22++;
                            i23 = 0;
                            i24 = 0;
                        }
                    }
                    i28++;
                }
                i25++;
                i18 = i27;
                i16 = 2;
            }
            z = !z;
            i21 -= 2;
            i16 = 2;
            i17 = 6;
        }
        int i31 = i18;
        if (i22 != i10) {
            throw js4.a();
        }
        if (i10 != D.d) {
            ld8.h();
            return null;
        }
        oj0 oj0Var = D.c[r74Var2.ordinal()];
        joc[] jocVarArr = (joc[]) oj0Var.b;
        byte b2 = oj0Var.a;
        int i32 = 0;
        for (joc jocVar : jocVarArr) {
            i32 += jocVar.a;
        }
        oj0[] oj0VarArr = new oj0[i32];
        int i33 = 0;
        for (joc jocVar2 : jocVarArr) {
            int i34 = 0;
            while (i34 < jocVar2.a) {
                byte b3 = jocVar2.b;
                oj0VarArr[i33] = new oj0(b3, new byte[b2 + b3]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) oj0VarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) oj0VarArr[i35].b).length != length2) {
            i35--;
        }
        int i36 = i35 + 1;
        int i37 = length2 - b2;
        int i38 = 0;
        int i39 = 0;
        while (i38 < i37) {
            int i40 = i39;
            int i41 = 0;
            while (i41 < i33) {
                ((byte[]) oj0VarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) oj0VarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) oj0VarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) oj0VarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += oj0VarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            oj0 oj0Var2 = oj0VarArr[i48];
            byte[] bArr3 = (byte[]) oj0Var2.b;
            byte b4 = oj0Var2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int e = ((c09) this.a).e(iArr2, bArr3.length - b4);
                for (int i51 = 0; i51 < b4; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += e;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b4) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (nh9 unused) {
                fj2 fj2Var = fj2.c;
                if (fe9.a) {
                    throw new fj2();
                }
                throw fj2.c;
            }
        }
        cl0 cl0Var = new cl0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        vl1 vl1Var = null;
        while (true) {
            try {
                int d2 = cl0Var.d();
                in7 in7Var2 = in7.c;
                if (d2 < 4 || (f2 = cl0Var.f(4)) == 0) {
                    in7Var = in7Var2;
                } else if (f2 == 1) {
                    in7Var = in7.d;
                } else if (f2 == 2) {
                    in7Var = in7.e;
                } else if (f2 == 3) {
                    in7Var = in7.f;
                } else if (f2 == 4) {
                    in7Var = in7.h;
                } else if (f2 == 5) {
                    in7Var = in7.s;
                } else if (f2 == 7) {
                    in7Var = in7.n;
                } else if (f2 == 8) {
                    in7Var = in7.r;
                } else if (f2 == 9) {
                    in7Var = in7.w;
                } else {
                    if (f2 != 13) {
                        throw new IllegalArgumentException();
                    }
                    in7Var = in7.x;
                }
                int ordinal = in7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        r74Var = r74Var2;
                        i = 1;
                        if (cl0Var.d() < 16) {
                            throw js4.a();
                        }
                        i54 = cl0Var.f(8);
                        i55 = cl0Var.f(8);
                    } else if (ordinal == 5) {
                        r74Var = r74Var2;
                        i = 1;
                        int f3 = cl0Var.f(8);
                        if ((f3 & 128) == 0) {
                            f = f3 & uv7.K1;
                        } else if ((f3 & uv7.V2) == 128) {
                            f = ((f3 & 63) << 8) | cl0Var.f(8);
                        } else {
                            if ((f3 & uv7.A3) != 192) {
                                throw js4.a();
                            }
                            f = ((f3 & 31) << 16) | cl0Var.f(16);
                        }
                        HashMap hashMap = vl1.c;
                        if (f < 0 || f >= 900) {
                            break;
                        }
                        vl1Var = (vl1) vl1.c.get(Integer.valueOf(f));
                        if (vl1Var == null) {
                            throw js4.a();
                        }
                    } else if (ordinal == 7) {
                        r74Var = r74Var2;
                        i = 1;
                        z3 = true;
                        z2 = true;
                    } else if (ordinal == 8) {
                        r74Var = r74Var2;
                        i = 1;
                        z3 = true;
                        z4 = true;
                    } else if (ordinal != 9) {
                        int f4 = cl0Var.f(in7Var.a(D));
                        int ordinal2 = in7Var.ordinal();
                        r74Var = r74Var2;
                        if (ordinal2 == 1) {
                            hv7.e(cl0Var, sb, f4);
                        } else if (ordinal2 == 2) {
                            hv7.a(cl0Var, sb, f4, z3);
                        } else if (ordinal2 == 4) {
                            hv7.b(cl0Var, sb, f4, vl1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw js4.a();
                            }
                            hv7.d(cl0Var, sb, f4);
                        }
                    } else {
                        r74Var = r74Var2;
                        int f5 = cl0Var.f(4);
                        int f6 = cl0Var.f(in7Var.a(D));
                        i = 1;
                        if (f5 == 1) {
                            hv7.c(cl0Var, sb, f6);
                        }
                    }
                    if (in7Var != in7Var2) {
                        qc3 qc3Var = new qc3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, r74Var.toString(), i54, i55, vl1Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        qc3Var.d = Integer.valueOf(i47);
                        return qc3Var;
                    }
                    r74Var2 = r74Var;
                } else {
                    r74Var = r74Var2;
                }
                i = 1;
                if (in7Var != in7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw js4.a();
            }
        }
    }

    @Override // ml2
    public final boolean K0(float f, float f2) {
        return ((hm3) this.a).f0.isInPreviewMode();
    }

    @Override // ml2
    public final void M(float f, float f2) {
        ir5 ir5Var;
        ir5Var = ((e) ((hm3) this.a).f0).parentLayout;
        ((ActionBarLayout) ir5Var).o();
    }

    public v4 N(int i) {
        return null;
    }

    @Override // v63
    public final void O0() {
        ((g63) this.a).d.invalidate();
    }

    public boolean Q(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject R() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(up2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        up2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    up2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            up2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            up2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override // kh9
    public final void S(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.a).W && (view instanceof wg8)) {
            wg8 wg8Var = (wg8) view;
            wg8Var.y.d(wg8Var);
        }
    }

    @Override // r4a
    public final wo6 S0() {
        return null;
    }

    @Override // ml2
    public final boolean T0(View view, float f, float f2) {
        return false;
    }

    @Override // r4a
    public final boolean T1(int i) {
        return true;
    }

    public final void U(int i, Object obj, f3a f3aVar) {
        jn2 jn2Var = (jn2) this.a;
        jn2Var.A(i, 3);
        f3aVar.i((p3) obj, jn2Var.a);
        jn2Var.A(i, 4);
    }

    @Override // b4a
    public final void a(float f) {
        xi3 xi3Var = (xi3) this.a;
        wi3[] wi3VarArr = xi3Var.f;
        if (f != 1.0f || wi3VarArr[1].getVisibility() == 0) {
            if (xi3Var.r) {
                wi3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                wi3VarArr[1].setTranslationX(wi3VarArr[0].getMeasuredWidth() - (f * wi3VarArr[0].getMeasuredWidth()));
            } else {
                wi3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                wi3VarArr[1].setTranslationX((f * wi3VarArr[0].getMeasuredWidth()) - wi3VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                wi3 wi3Var = wi3VarArr[0];
                wi3VarArr[0] = wi3VarArr[1];
                wi3VarArr[1] = wi3Var;
                wi3Var.setVisibility(8);
            }
        }
    }

    @Override // mh6
    public final void b() {
        d93 d93Var = (d93) this.a;
        d93Var.F.b();
        IOException iOException = d93Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // b4a
    public final void c(int i, boolean z) {
        xi3 xi3Var = (xi3) this.a;
        wi3[] wi3VarArr = xi3Var.f;
        if (wi3VarArr[0].f == i) {
            return;
        }
        xi3Var.x = i == xi3Var.e.getFirstTabId();
        wi3 wi3Var = wi3VarArr[1];
        wi3Var.f = i;
        wi3Var.setVisibility(0);
        xi3Var.s0(true);
        xi3Var.r = z;
    }

    @Override // kh9
    public final boolean c0(int i) {
        wu6 N = ((ChatAttachAlertPhotoLayout) this.a).S.N(i);
        return N != null && ChatAttachAlertPhotoLayout.Y1.containsKey(Integer.valueOf(N.C));
    }

    @Override // yb1
    public final String c1() {
        return ((zw0) this.a).j0;
    }

    @Override // i6a
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((om3) this.a).finishPreviewFragment();
        }
    }

    @Override // vf9
    public final void g(float f, float f2, int i, View view) {
        db7 messageObject;
        ih1 ih1Var = (ih1) this.a;
        HashSet hashSet = ih1Var.r0;
        if ((view instanceof lm1) && (messageObject = ((lm1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                ih1Var.b1(true);
                ih1Var.P0();
                ih1Var.F.f();
                return;
            }
        }
        ih1Var.N0(view, f, f2);
    }

    @Override // u7a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // ml2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // i6a
    public final void h(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((om3) this.a).movePreviewFragment(f);
        }
    }

    @Override // yb1
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    @Override // ml2
    public final boolean i0() {
        return true;
    }

    @Override // qd6
    public final boolean j() {
        return false;
    }

    @Override // u7a
    public final void k(boolean z, float f) {
        tyb tybVar = (tyb) ((l01) this.a);
        int i = (int) (gyb.q * 100.0f);
        int i2 = (int) (f * 100.0f);
        gyb.q = f;
        if (i != i2) {
            ThemeActivity themeActivity = tybVar.f.e;
            qf9 qf9Var = (qf9) themeActivity.b.M(themeActivity.g0);
            if (qf9Var != null) {
                ((qvb) qf9Var.a).setText(ki6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (gyb.q * 100.0f))));
            }
            gyb.B(true);
        }
    }

    @Override // kh9
    public final void m(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        chatAttachAlertPhotoLayout.a0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.Q.i1(true);
    }

    @Override // ml2
    public final boolean m2() {
        return false;
    }

    @Override // b4a
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override // yb1
    public final void onDismiss() {
        zw0 zw0Var = (zw0) this.a;
        zw0Var.v("scan_qr_popup_closed", null);
        zw0Var.i0 = false;
    }

    @Override // qd6
    public final boolean p(float f) {
        return false;
    }

    @Override // u7a
    public final int p0() {
        return 0;
    }

    @Override // hua
    public final void q(boolean z) {
        Runnable runnable = ((vk1) this.a).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        boolean z;
        int b2;
        int c2;
        boolean z2;
        int d2 = rddVar.d();
        bq bqVar = (bq) this.a;
        Context context = bqVar.e;
        int d3 = rddVar.d();
        ActionBarContextView actionBarContextView = bqVar.E;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bqVar.E.getLayoutParams();
            if (bqVar.E.isShown()) {
                if (bqVar.m0 == null) {
                    bqVar.m0 = new Rect();
                    bqVar.n0 = new Rect();
                }
                Rect rect = bqVar.m0;
                Rect rect2 = bqVar.n0;
                rect.set(rddVar.b(), rddVar.d(), rddVar.c(), rddVar.a());
                ViewGroup viewGroup = bqVar.K;
                Method method = rtc.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = bqVar.K;
                WeakHashMap weakHashMap = vrc.a;
                rdd a = orc.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b2 = 0;
                } else {
                    b2 = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || bqVar.M != null) {
                    View view2 = bqVar.M;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != b2 || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = b2;
                            marginLayoutParams2.rightMargin = c2;
                            bqVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    bqVar.M = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b2;
                    layoutParams.rightMargin = c2;
                    bqVar.K.addView(bqVar.M, -1, layoutParams);
                }
                View view4 = bqVar.M;
                r7 = view4 != null;
                if (r7 && view4.getVisibility() != 0) {
                    View view5 = bqVar.M;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & TLObject.FLAG_13) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!bqVar.R && r7) {
                    d3 = 0;
                }
                z = r7;
                r7 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                r7 = false;
            }
            if (r7) {
                bqVar.E.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = bqVar.M;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return vrc.i(view, d2 != d3 ? rddVar.f(rddVar.b(), d3, rddVar.c(), rddVar.a()) : rddVar);
    }

    @Override // r4a
    public final void s(int i) {
        bm.f3(new pe2(this, (byte) 5));
    }

    @Override // kh9
    public final boolean t(int i) {
        return ((ChatAttachAlertPhotoLayout) this.a).S.d(i) == 0;
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        ((ra2) this.a).k0(f);
    }

    @Override // r4a
    public final wo6 u1() {
        return null;
    }

    @Override // i6a
    public final void w(ki3 ki3Var) {
        ((om3) this.a).d5(ki3Var);
    }

    @Override // g87
    public final Paint.FontMetricsInt x() {
        return ((dd1) this.a).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    @Override // u7a
    public final void A() {
    }

    @Override // b4a
    public final void d() {
    }

    @Override // qd6
    public final void e() {
    }

    @Override // ml2
    public final void m0() {
    }

    @Override // qd6
    public final void r() {
    }

    @Override // ml2
    public final void r0() {
    }

    @Override // v63
    public final void r2() {
    }

    @Override // qr
    public void G(int i) {
    }

    @Override // g87
    public final void L(String str) {
    }

    @Override // yb1
    public final void P1(uo7 uo7Var) {
    }

    @Override // v63
    public final void g2(boolean z) {
    }

    @Override // qd6
    public final void i(boolean z) {
    }

    @Override // r4a
    public final void l2(ArrayList arrayList) {
    }

    @Override // v63
    public final void q1(boolean z) {
    }

    @Override // qr
    public void y(int i) {
    }

    @Override // ml2
    public final void o(float f, float f2) {
    }

    @Override // g87
    public final void F(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // g87
    public final void f(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }

    @Override // ml2
    public final void n(View view, float f, float f2) {
    }

    @Override // ml2
    public final void v(View view, float f, float f2) {
    }

    @Override // ml2
    public final void v1(View view, float f, float f2) {
    }

    public /* synthetic */ aj9(Object obj) {
        this.a = obj;
    }
}
