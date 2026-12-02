// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.o;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class uu2 implements b67, w67, e4a, va6, kqa, j81, fwb, mj1, w57, ta4, b1a, z53, re6, l0a, v2a, rk2, aw7 {
    public static volatile uu2 c;
    public Object a;
    public static final Object b = new Object();
    public static final xmd d = new xmd(2);

    public uu2(byte b2) {
        byte b3 = 2;
        switch (b2) {
            case 1:
                rle rleVar = rle.c;
                hxd hxdVar = new hxd(new tje[]{kqf.h, d});
                Charset charset = qee.a;
                this.a = hxdVar;
                break;
            case 21:
                this.a = new v59(ux4.l, b3);
                break;
            default:
                this.a = new ConcurrentHashMap();
                break;
        }
    }

    public static uu2 H() {
        if (c == null) {
            synchronized (b) {
                if (c == null) {
                    c = new uu2((byte) 0);
                }
            }
        }
        uu2 uu2Var = c;
        v2f.h(uu2Var);
        return uu2Var;
    }

    public static float[] J(ArrayList arrayList) {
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
            arrayList2.add((PointF) z00.g(1, arrayList));
        }
        int i20 = i;
        float f12 = ((PointF) arrayList2.get(i20)).x;
        if (f12 > f3) {
            for (int i21 = (int) f12; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f13 = ((PointF) z00.g(1, arrayList2)).x;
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

    @Override // mj1
    public final View A() {
        return (ztc) this.a;
    }

    @Override // b67
    public final boolean B(d67 d67Var, MenuItem menuItem) {
        e9 e9Var = ((ActionMenuView) this.a).Q;
        if (e9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((gw8) e9Var).b).a0.c).iterator();
        while (it.hasNext()) {
            if (((vs4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // l0a
    public final boolean B0(int i, View view) {
        return false;
    }

    @Override // w67
    public final boolean C(d67 d67Var) {
        Window.Callback callback;
        np npVar = (np) this.a;
        if (d67Var != d67Var.k() || !npVar.P || (callback = npVar.f.getCallback()) == null || npVar.a0) {
            return true;
        }
        callback.onMenuOpened(es7.s1, d67Var);
        return true;
    }

    @Override // b1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        ((ha2) this.a).j0(f);
    }

    @Override // b1a
    public final am6 D0() {
        return null;
    }

    @Override // fwb
    public final void E(boolean z) {
        stb stbVar;
        stb stbVar2;
        xi1 xi1Var = (xi1) this.a;
        stbVar = ((e) xi1Var).resourceProvider;
        if (stbVar instanceof wi1) {
            stbVar2 = ((e) xi1Var).resourceProvider;
            xi1 xi1Var2 = ((wi1) stbVar2).a;
            xi1Var2.K = !xi1Var2.K;
            xi1Var2.k1();
            xi1Var2.g1(false);
        }
        xi1Var.b1(b(), false);
        xi1Var.g1(false);
    }

    @Override // aw7
    public final void E0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        uk4 uk4Var = (uk4) this.a;
        Handler handler = uk4Var.B0;
        fw3 fw3Var = uk4Var.C0;
        handler.removeCallbacks(fw3Var);
        TextView textView = uk4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(fw3Var, 2000L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw er4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ub3 F(qk4 qk4Var) {
        vk7 vk7Var;
        t64 t64Var;
        int i;
        int f;
        int f2;
        yjc D = qk4Var.D();
        t64 t64Var2 = qk4Var.C().a;
        fr4 C = qk4Var.C();
        yjc D2 = qk4Var.D();
        int i2 = op8.G(8)[C.b];
        pk0 pk0Var = (pk0) qk4Var.b;
        int i3 = pk0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (wt2.a(i2, i5, i6)) {
                    pk0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = D2.a << 2;
        int i9 = i8 + 17;
        int i10 = D2.d;
        pk0 pk0Var2 = new pk0(i9, i9);
        pk0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        pk0Var2.d(i11, 0, 8, 9);
        pk0Var2.d(0, i11, 9, 8);
        int[] iArr = D2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    pk0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        pk0Var2.d(6, 9, 1, i8);
        pk0Var2.d(9, 6, i8, 1);
        if (D2.a > 6) {
            int i19 = i8 + 6;
            pk0Var2.d(i19, 0, 3, 6);
            pk0Var2.d(0, i19, 6, 3);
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
                    if (!pk0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (pk0Var.b(i30, i26)) {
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
            throw er4.a();
        }
        if (i10 != D.d) {
            zf8.d();
            return null;
        }
        cj0 cj0Var = D.c[t64Var2.ordinal()];
        xjc[] xjcVarArr = (xjc[]) cj0Var.b;
        byte b2 = cj0Var.a;
        int i32 = 0;
        for (xjc xjcVar : xjcVarArr) {
            i32 += xjcVar.a;
        }
        cj0[] cj0VarArr = new cj0[i32];
        int i33 = 0;
        for (xjc xjcVar2 : xjcVarArr) {
            int i34 = 0;
            while (i34 < xjcVar2.a) {
                byte b3 = xjcVar2.b;
                cj0VarArr[i33] = new cj0(b3, new byte[b2 + b3]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) cj0VarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) cj0VarArr[i35].b).length != length2) {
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
                ((byte[]) cj0VarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) cj0VarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) cj0VarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) cj0VarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += cj0VarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            cj0 cj0Var2 = cj0VarArr[i48];
            byte[] bArr3 = (byte[]) cj0Var2.b;
            byte b4 = cj0Var2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int n2 = ((v59) this.a).n2(iArr2, bArr3.length - b4);
                for (int i51 = 0; i51 < b4; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += n2;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b4) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (vd9 unused) {
                ki2 ki2Var = ki2.c;
                if (ka9.a) {
                    throw new ki2();
                }
                throw ki2.c;
            }
        }
        qk0 qk0Var = new qk0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        kl1 kl1Var = null;
        while (true) {
            try {
                int d2 = qk0Var.d();
                vk7 vk7Var2 = vk7.c;
                if (d2 < 4 || (f2 = qk0Var.f(4)) == 0) {
                    vk7Var = vk7Var2;
                } else if (f2 == 1) {
                    vk7Var = vk7.d;
                } else if (f2 == 2) {
                    vk7Var = vk7.e;
                } else if (f2 == 3) {
                    vk7Var = vk7.f;
                } else if (f2 == 4) {
                    vk7Var = vk7.h;
                } else if (f2 == 5) {
                    vk7Var = vk7.s;
                } else if (f2 == 7) {
                    vk7Var = vk7.n;
                } else if (f2 == 8) {
                    vk7Var = vk7.r;
                } else if (f2 == 9) {
                    vk7Var = vk7.w;
                } else {
                    if (f2 != 13) {
                        throw new IllegalArgumentException();
                    }
                    vk7Var = vk7.x;
                }
                int ordinal = vk7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        t64Var = t64Var2;
                        i = 1;
                        if (qk0Var.d() < 16) {
                            throw er4.a();
                        }
                        i54 = qk0Var.f(8);
                        i55 = qk0Var.f(8);
                    } else if (ordinal == 5) {
                        t64Var = t64Var2;
                        i = 1;
                        int f3 = qk0Var.f(8);
                        if ((f3 & 128) == 0) {
                            f = f3 & es7.K1;
                        } else if ((f3 & es7.V2) == 128) {
                            f = ((f3 & 63) << 8) | qk0Var.f(8);
                        } else {
                            if ((f3 & es7.A3) != 192) {
                                throw er4.a();
                            }
                            f = ((f3 & 31) << 16) | qk0Var.f(16);
                        }
                        HashMap hashMap = kl1.c;
                        if (f < 0 || f >= 900) {
                            break;
                        }
                        kl1Var = (kl1) kl1.c.get(Integer.valueOf(f));
                        if (kl1Var == null) {
                            throw er4.a();
                        }
                    } else if (ordinal == 7) {
                        t64Var = t64Var2;
                        i = 1;
                        z3 = true;
                        z2 = true;
                    } else if (ordinal == 8) {
                        t64Var = t64Var2;
                        i = 1;
                        z3 = true;
                        z4 = true;
                    } else if (ordinal != 9) {
                        int f4 = qk0Var.f(vk7Var.a(D));
                        int ordinal2 = vk7Var.ordinal();
                        t64Var = t64Var2;
                        if (ordinal2 == 1) {
                            rr7.e(qk0Var, sb, f4);
                        } else if (ordinal2 == 2) {
                            rr7.a(qk0Var, sb, f4, z3);
                        } else if (ordinal2 == 4) {
                            rr7.b(qk0Var, sb, f4, kl1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw er4.a();
                            }
                            rr7.d(qk0Var, sb, f4);
                        }
                    } else {
                        t64Var = t64Var2;
                        int f5 = qk0Var.f(4);
                        int f6 = qk0Var.f(vk7Var.a(D));
                        i = 1;
                        if (f5 == 1) {
                            rr7.c(qk0Var, sb, f6);
                        }
                    }
                    if (vk7Var != vk7Var2) {
                        ub3 ub3Var = new ub3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, t64Var.toString(), i54, i55, kl1Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        ub3Var.d = Integer.valueOf(i47);
                        return ub3Var;
                    }
                    t64Var2 = t64Var;
                } else {
                    t64Var = t64Var2;
                }
                i = 1;
                if (vk7Var != vk7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw er4.a();
            }
        }
    }

    @Override // ta4
    public final void G(float f, int i) {
        ha2 ha2Var = (ha2) this.a;
        ha2Var.c.setLayerType(0, null);
        if (f == 0.0f && !ha2Var.P) {
            ha2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ha2Var.F.setFocusableInTouchMode(false);
            }
        }
        es7.e().k(es7.k1, 512);
    }

    @Override // rk2
    public final void I(float f, float f2) {
        ro5 ro5Var;
        ro5Var = ((e) ((kl3) this.a).y0).parentLayout;
        ((ActionBarLayout) ro5Var).p();
    }

    @Override // va6
    public final void K() {
        ((id0) this.a).a.invalidate();
    }

    public final void L(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof qgf) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    public final void M(int i, Object obj, pz9 pz9Var) {
        om2 om2Var = (om2) this.a;
        om2Var.A(i, 3);
        pz9Var.i((p3) obj, om2Var.a);
        om2Var.A(i, 4);
    }

    public final boolean N(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((aad.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof qgf) {
            return context.bindService(intent, serviceConnection, i);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean bindService = context.bindService(intent, serviceConnection, i);
            if (bindService) {
                return bindService;
            }
            return false;
        } finally {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
        }
    }

    @Override // z53
    public final void Q() {
        ((k53) this.a).d.invalidate();
    }

    @Override // b67
    public final void Q1(d67 d67Var) {
        v59 v59Var = ((ActionMenuView) this.a).L;
        if (v59Var != null) {
            v59Var.Q1(d67Var);
        }
    }

    @Override // rk2
    public final boolean V0(float f, float f2) {
        return ((kl3) this.a).y0.isInPreviewMode();
    }

    @Override // rk2
    public final boolean W0(View view, float f, float f2) {
        return false;
    }

    @Override // rk2
    public final boolean Y1() {
        return false;
    }

    @Override // w57
    public final Paint.FontMetricsInt Z() {
        return ((w22) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // l0a
    public final void a(float f) {
        zh3 zh3Var = (zh3) this.a;
        yh3[] yh3VarArr = zh3Var.f;
        if (f != 1.0f || yh3VarArr[1].getVisibility() == 0) {
            if (zh3Var.r) {
                yh3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                yh3VarArr[1].setTranslationX(yh3VarArr[0].getMeasuredWidth() - (f * yh3VarArr[0].getMeasuredWidth()));
            } else {
                yh3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                yh3VarArr[1].setTranslationX((f * yh3VarArr[0].getMeasuredWidth()) - yh3VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                yh3 yh3Var = yh3VarArr[0];
                yh3VarArr[0] = yh3VarArr[1];
                yh3VarArr[1] = yh3Var;
                yh3Var.setVisibility(8);
            }
        }
    }

    @Override // b1a
    public final am6 a1() {
        return null;
    }

    @Override // fwb
    public final boolean b() {
        stb stbVar;
        stb stbVar2;
        xi1 xi1Var = (xi1) this.a;
        stbVar = ((e) xi1Var).resourceProvider;
        if (stbVar == null) {
            return xtb.I.o();
        }
        stbVar2 = ((e) xi1Var).resourceProvider;
        return stbVar2.b();
    }

    @Override // l0a
    public final void c(int i, boolean z) {
        zh3 zh3Var = (zh3) this.a;
        yh3[] yh3VarArr = zh3Var.f;
        if (yh3VarArr[0].f == i) {
            return;
        }
        zh3Var.x = i == zh3Var.e.getFirstTabId();
        yh3 yh3Var = yh3VarArr[1];
        yh3Var.f = i;
        yh3Var.setVisibility(0);
        zh3Var.r0(true);
        zh3Var.r = z;
    }

    @Override // j81
    public final void clear() {
        ((x71) this.a).i0();
    }

    @Override // kqa
    public final float d0() {
        fu5 fu5Var;
        fu5Var = ((e) ((yt0) this.a)).mSystemInsets;
        return z00.d(9.66f, ch0.h(fu5Var.b), 0);
    }

    @Override // rk2
    public final boolean e0() {
        return true;
    }

    @Override // w67
    public final void f(d67 d67Var, boolean z) {
        mp mpVar;
        np npVar = (np) this.a;
        d67 k = d67Var.k();
        int i = 0;
        boolean z2 = k != d67Var;
        if (z2) {
            d67Var = k;
        }
        mp[] mpVarArr = npVar.V;
        int length = mpVarArr != null ? mpVarArr.length : 0;
        while (true) {
            if (i < length) {
                mpVar = mpVarArr[i];
                if (mpVar != null && mpVar.h == d67Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                mpVar = null;
                break;
            }
        }
        if (mpVar != null) {
            if (!z2) {
                npVar.h(mpVar, z);
            } else {
                npVar.f(mpVar.a, mpVar, k);
                npVar.h(mpVar, true);
            }
        }
    }

    @Override // v2a
    public final void finish() {
        Point point = ol.q;
        if (point.x > point.y) {
            ((rl3) this.a).finishPreviewFragment();
        }
    }

    @Override // re6
    public final void g() {
        h83 h83Var = (h83) this.a;
        h83Var.F.g();
        IOException iOException = h83Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // e4a
    public final CharSequence getContentDescription() {
        nx nxVar = (nx) this.a;
        return String.valueOf(Math.round((nxVar.a.getProgress() * (nxVar.c - r0)) + nxVar.b));
    }

    @Override // rk2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // j81
    public final void h(r71 r71Var, a81 a81Var, boolean z) {
        HashSet hashSet;
        int i;
        x71 x71Var = (x71) this.a;
        if (r71Var == null) {
            if (a81Var != null) {
                x71Var.e0.i(a81Var);
                x71Var.N.e();
                x71Var.x0();
                return;
            }
            return;
        }
        if (x71Var.e0.j.size() > 0 || z) {
            b81 b81Var = x71Var.e0;
            HashSet hashSet2 = b81Var.j;
            HashSet hashSet3 = b81Var.l;
            long j = r71Var.a;
            SparseArray sparseArray = r71Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((s71) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        a81 a81Var2 = (a81) obj;
                        if (hashSet2.remove(a81Var2)) {
                            b81Var.k -= a81Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((s71) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        a81 a81Var3 = (a81) obj2;
                        if (hashSet2.add(a81Var3)) {
                            b81Var.k += a81Var3.c;
                        }
                    }
                }
            }
            b81Var.c();
            x71Var.N.e();
            x71Var.x0();
            return;
        }
        if (x71Var.H <= 0 || x71Var.getParentActivity() == null) {
            return;
        }
        r71Var.getClass();
        b81 b81Var2 = new b81(true);
        SparseArray sparseArray2 = r71Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = b81Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((s71) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((s71) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = b81Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((s71) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = b81Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((s71) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = b81Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((s71) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = b81Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((a81) arrayList3.get(i6));
            if (((a81) arrayList3.get(i6)).d == 0) {
                b81Var2.r += ((a81) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                b81Var2.s += ((a81) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((a81) arrayList4.get(i7));
            b81Var2.t += ((a81) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((a81) arrayList5.get(i8));
            b81Var2.u += ((a81) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((a81) arrayList6.get(i9));
            b81Var2.v += ((a81) arrayList6.get(i9)).c;
        }
        b81Var2.m = true;
        b81Var2.n = true;
        b81Var2.o = true;
        b81Var2.p = true;
        b81Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new ta(b2));
        Collections.sort(arrayList4, new ta(b2));
        Collections.sort(arrayList5, new ta(b2));
        Collections.sort(arrayList6, new ta(b2));
        Collections.sort(b81Var2.h, new ta(b2));
        bh3 bh3Var = new bh3(x71Var, r71Var, b81Var2, new n17(x71Var, r71Var, (byte) 11));
        x71Var.a0 = bh3Var;
        x71Var.showDialog(bh3Var);
    }

    @Override // kqa
    public final int h0() {
        fu5 fu5Var;
        fu5Var = ((e) ((yt0) this.a)).mSystemInsets;
        return fu5Var.d;
    }

    @Override // e4a
    public final int i0() {
        nx nxVar = (nx) this.a;
        return nxVar.c - nxVar.b;
    }

    @Override // v2a
    public final void j(float f) {
        Point point = ol.q;
        if (point.x > point.y) {
            ((rl3) this.a).movePreviewFragment(f);
        }
    }

    @Override // v2a
    public final void k(mh3 mh3Var) {
        ((rl3) this.a).c5(mh3Var);
    }

    @Override // e4a
    public final void n(boolean z, float f) {
        nx nxVar = (nx) this.a;
        int round = Math.round(((nxVar.c - r6) * f) + nxVar.b);
        if (round != mka.U0) {
            mka.U0 = round;
            SharedPreferences.Editor edit = zg7.e1().edit();
            edit.putInt("iv_font_size", mka.U0);
            edit.commit();
            nxVar.f.v0[0].getAdapter().E.clear();
            o oVar = nxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                px pxVar = oVar.v0[i].c;
                ArrayList arrayList = pxVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(pxVar.M);
                Utilities.e.d(pxVar.M, 100L);
            }
            nxVar.invalidate();
        }
    }

    @Override // b1a
    public final void o(int i) {
        ol.d3(new be2(this, (byte) 5));
    }

    @Override // fwb
    public final boolean p() {
        return false;
    }

    @Override // va6
    public final boolean q() {
        return false;
    }

    @Override // va6
    public final boolean r(float f) {
        return false;
    }

    @Override // kqa
    public final void t(boolean z) {
        cn0 cn0Var = ((yt0) this.a).s;
        if (cn0Var != null) {
            cn0Var.a(z, true);
        }
    }

    @Override // mj1
    public final void v(boolean z) {
        ((ztc) this.a).setLanguagePillHidden(z);
    }

    @Override // j81
    public final void w() {
        x71 x71Var = (x71) this.a;
        b81 b81Var = x71Var.e0;
        if (b81Var == null || b81Var.j.size() <= 0) {
            return;
        }
        x71Var.e0.d();
        j71 j71Var = x71Var.N;
        if (j71Var != null) {
            j71Var.f(false);
            x71Var.N.e();
        }
    }

    @Override // mj1
    public final void z(RectF rectF) {
        rectF.set(((ztc) this.a).T);
    }

    @Override // w57
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        w22 w22Var = (w22) this.a;
        if (w22Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w22Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                sx3.l(spannableStringBuilder, w22Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            w22Var.j0().setText(spannableStringBuilder);
            w22Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // va6
    public final void d() {
    }

    @Override // j81
    public final void dismiss() {
    }

    @Override // l0a
    public final void e() {
    }

    @Override // rk2
    public final void p0() {
    }

    @Override // va6
    public final void u() {
    }

    @Override // e4a
    public final void x() {
    }

    @Override // rk2
    public final void x0() {
    }

    @Override // z53
    public final void y0() {
    }

    @Override // w57
    public final void F0(String str) {
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
    }

    @Override // z53
    public final void b0(boolean z) {
    }

    @Override // va6
    public final void l(boolean z) {
    }

    @Override // z53
    public final void r0(boolean z) {
    }

    @Override // rk2
    public final void m(float f, float f2) {
    }

    public /* synthetic */ uu2(Object obj) {
        this.a = obj;
    }

    public uu2(vo5 vo5Var) {
        v2f.h(vo5Var);
        this.a = vo5Var;
    }

    @Override // rk2
    public final void D1(View view, float f, float f2) {
    }

    @Override // rk2
    public final void i(View view, float f, float f2) {
    }

    @Override // w57
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // rk2
    public final void s(View view, float f, float f2) {
    }

    @Override // w57
    public final void y(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }
}
