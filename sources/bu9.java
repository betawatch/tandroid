// default package

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.TextView;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bu9 implements vj, n77, tw0, w5a, dsa, p81, byb, sj1, n67, wa4, t2a, d63, hf6, d2a, m4a, wk2, qx7, vq4 {
    public static bu9 c;
    public static final cu9 d = new cu9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile bu9 f;
    public final /* synthetic */ byte a;
    public Object b;

    public bu9(byte b) {
        this.a = b;
        switch (b) {
            case 20:
                this.b = new he9(jy4.l, (byte) 1);
                break;
            default:
                this.b = new fj2[dk.values().length];
                break;
        }
    }

    public static synchronized bu9 m() {
        bu9 bu9Var;
        synchronized (bu9.class) {
            bu9Var = c;
            if (bu9Var == null) {
                bu9Var = new bu9((byte) 0, false);
                c = bu9Var;
            }
        }
        return bu9Var;
    }

    public static bu9 t(Context context) {
        bu9 bu9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                bu9 bu9Var2 = new bu9((byte) 1, false);
                xp4 xp4Var = new xp4((byte) 9);
                xp4Var.b = applicationContext;
                xp4Var.c = applicationContext.getContentResolver();
                bu9Var2.b = xp4Var;
                f = bu9Var2;
            }
            bu9Var = f;
        }
        return bu9Var;
    }

    @Override // sj1
    public final void A(RectF rectF) {
        rectF.set(((vvc) this.b).T);
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                b1 b1Var = (b1) this.b;
                b1Var.h1(i, i2, z);
                b1Var.dismiss();
                break;
            default:
                ul.f3(new ne((Object) this, i, (byte) 6), 50L);
                break;
        }
    }

    @Override // t2a
    public final qm6 C0() {
        return null;
    }

    public final void E(int i, Object obj, h1a h1aVar) {
        sm2 sm2Var = (sm2) this.b;
        sm2Var.A(i, 3);
        h1aVar.g((p3) obj, sm2Var.a);
        sm2Var.A(i, 4);
    }

    @Override // n67
    public final void G0(int i, int i2, CharSequence charSequence, boolean z) {
        b32 b32Var = (b32) this.b;
        if (b32Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b32Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                yx3.l(spannableStringBuilder, b32Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            b32Var.j0().setText(spannableStringBuilder);
            b32Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override // sj1
    public final View H() {
        return (vvc) this.b;
    }

    @Override // wk2
    public final void I(float f2, float f3) {
        fp5 fp5Var;
        fp5Var = ((e) ((ql3) this.b).e0).parentLayout;
        ((ActionBarLayout) fp5Var).p();
    }

    @Override // n77
    public final boolean I0(u67 u67Var) {
        switch (this.a) {
            case 3:
                d9 d9Var = (d9) this.b;
                if (u67Var != d9Var.c) {
                    y67 y67Var = ((rlb) u67Var).A;
                    n77 n77Var = d9Var.e;
                    if (n77Var != null) {
                        return n77Var.I0(u67Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((tp) this.b).f.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(yt7.s1, u67Var);
                return true;
        }
    }

    @Override // wa4
    public final void J(float f2, int i) {
        ma2 ma2Var = (ma2) this.b;
        ma2Var.c.setLayerType(0, null);
        if (f2 == 0.0f && !ma2Var.P) {
            ma2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ma2Var.F.setFocusableInTouchMode(false);
            }
        }
        yt7.e().k(yt7.m1, 512);
    }

    @Override // wk2
    public final boolean Q0(float f2, float f3) {
        return ((ql3) this.b).e0.isInPreviewMode();
    }

    @Override // wk2
    public final boolean T0(View view, float f2, float f3) {
        return false;
    }

    @Override // d2a
    public final boolean U(int i, View view) {
        return false;
    }

    @Override // t2a
    public final qm6 V0() {
        return null;
    }

    @Override // qx7
    public final void W(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        gl4 gl4Var = (gl4) this.b;
        Handler handler = gl4Var.B0;
        lw3 lw3Var = gl4Var.C0;
        handler.removeCallbacks(lw3Var);
        TextView textView = gl4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(lw3Var, 2000L);
    }

    @Override // d63
    public final void X() {
        ((o53) this.b).d.invalidate();
    }

    @Override // wk2
    public final boolean X1() {
        return false;
    }

    @Override // d2a
    public final void a(float f2) {
        fi3 fi3Var = (fi3) this.b;
        ei3[] ei3VarArr = fi3Var.f;
        if (f2 != 1.0f || ei3VarArr[1].getVisibility() == 0) {
            if (fi3Var.r) {
                ei3VarArr[0].setTranslationX((-f2) * r6.getMeasuredWidth());
                ei3VarArr[1].setTranslationX(ei3VarArr[0].getMeasuredWidth() - (f2 * ei3VarArr[0].getMeasuredWidth()));
            } else {
                ei3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f2);
                ei3VarArr[1].setTranslationX((f2 * ei3VarArr[0].getMeasuredWidth()) - ei3VarArr[0].getMeasuredWidth());
            }
            if (f2 == 1.0f) {
                ei3 ei3Var = ei3VarArr[0];
                ei3VarArr[0] = ei3VarArr[1];
                ei3VarArr[1] = ei3Var;
                ei3Var.setVisibility(8);
            }
        }
    }

    @Override // byb
    public final boolean b() {
        nvb nvbVar;
        nvb nvbVar2;
        dj1 dj1Var = (dj1) this.b;
        nvbVar = ((e) dj1Var).resourceProvider;
        if (nvbVar == null) {
            return svb.I.o();
        }
        nvbVar2 = ((e) dj1Var).resourceProvider;
        return nvbVar2.b();
    }

    @Override // d2a
    public final void c(int i, boolean z) {
        fi3 fi3Var = (fi3) this.b;
        ei3[] ei3VarArr = fi3Var.f;
        if (ei3VarArr[0].f == i) {
            return;
        }
        fi3Var.x = i == fi3Var.e.getFirstTabId();
        ei3 ei3Var = ei3VarArr[1];
        ei3Var.f = i;
        ei3Var.setVisibility(0);
        fi3Var.r0(true);
        fi3Var.r = z;
    }

    @Override // p81
    public final void clear() {
        ((d81) this.b).i0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vq4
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

    @Override // wk2
    public final boolean d0() {
        return true;
    }

    @Override // n77
    public final void e(u67 u67Var, boolean z) {
        switch (this.a) {
            case 3:
                if (u67Var instanceof rlb) {
                    ((rlb) u67Var).z.k().c(false);
                }
                n77 n77Var = ((d9) this.b).e;
                if (n77Var != null) {
                    n77Var.e(u67Var, z);
                    break;
                }
                break;
            default:
                ((tp) this.b).g(u67Var);
                break;
        }
    }

    @Override // hf6
    public final void f() {
        m83 m83Var = (m83) this.b;
        m83Var.F.f();
        IOException iOException = m83Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // m4a
    public final void finish() {
        Point point = ul.q;
        if (point.x > point.y) {
            ((xl3) this.b).finishPreviewFragment();
        }
    }

    @Override // p81
    public final void g(x71 x71Var, g81 g81Var, boolean z) {
        HashSet hashSet;
        int i;
        d81 d81Var = (d81) this.b;
        if (x71Var == null) {
            if (g81Var != null) {
                d81Var.e0.i(g81Var);
                d81Var.N.e();
                d81Var.x0();
                return;
            }
            return;
        }
        if (d81Var.e0.j.size() > 0 || z) {
            h81 h81Var = d81Var.e0;
            HashSet hashSet2 = h81Var.j;
            HashSet hashSet3 = h81Var.l;
            long j = x71Var.a;
            SparseArray sparseArray = x71Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((y71) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        g81 g81Var2 = (g81) obj;
                        if (hashSet2.remove(g81Var2)) {
                            h81Var.k -= g81Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((y71) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        g81 g81Var3 = (g81) obj2;
                        if (hashSet2.add(g81Var3)) {
                            h81Var.k += g81Var3.c;
                        }
                    }
                }
            }
            h81Var.c();
            d81Var.N.e();
            d81Var.x0();
            return;
        }
        if (d81Var.H <= 0 || d81Var.getParentActivity() == null) {
            return;
        }
        x71Var.getClass();
        h81 h81Var2 = new h81(true);
        SparseArray sparseArray2 = x71Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = h81Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((y71) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((y71) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = h81Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((y71) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = h81Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((y71) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = h81Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((y71) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = h81Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((g81) arrayList3.get(i6));
            if (((g81) arrayList3.get(i6)).d == 0) {
                h81Var2.r += ((g81) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                h81Var2.s += ((g81) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((g81) arrayList4.get(i7));
            h81Var2.t += ((g81) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((g81) arrayList5.get(i8));
            h81Var2.u += ((g81) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((g81) arrayList6.get(i9));
            h81Var2.v += ((g81) arrayList6.get(i9)).c;
        }
        h81Var2.m = true;
        h81Var2.n = true;
        h81Var2.o = true;
        h81Var2.p = true;
        h81Var2.q = true;
        byte b = 14;
        Collections.sort(arrayList3, new va(b));
        Collections.sort(arrayList4, new va(b));
        Collections.sort(arrayList5, new va(b));
        Collections.sort(arrayList6, new va(b));
        Collections.sort(h81Var2.h, new va(b));
        hh3 hh3Var = new hh3(d81Var, x71Var, h81Var2, new e27(d81Var, x71Var, (byte) 10));
        d81Var.a0 = hh3Var;
        d81Var.showDialog(hh3Var);
    }

    @Override // n67
    public final Paint.FontMetricsInt g0() {
        return ((b32) this.b).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // w5a
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 7:
                l30 l30Var = (l30) this.b;
                return fg6.a0("AccDescrPlayerDuration", null, 2131754801, fg6.G(l30Var.s2 / 60, "Minutes", new Object[0]) + ' ' + fg6.G(l30Var.s2 % 60, "Seconds", new Object[0]), fg6.G(l30Var.t2 / 60, "Minutes", new Object[0]) + ' ' + fg6.G(l30Var.t2 % 60, "Seconds", new Object[0]));
            default:
                no4 no4Var = (no4) this.b;
                float f2 = no4Var.b;
                return String.valueOf(Math.round((no4Var.a.getProgress() * (no4Var.c - f2)) + f2));
        }
    }

    @Override // wk2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // byb
    public final boolean h() {
        return false;
    }

    @Override // w5a
    public final int h0() {
        byte b = this.a;
        return 0;
    }

    @Override // byb
    public final void j(boolean z) {
        nvb nvbVar;
        nvb nvbVar2;
        dj1 dj1Var = (dj1) this.b;
        nvbVar = ((e) dj1Var).resourceProvider;
        if (nvbVar instanceof cj1) {
            nvbVar2 = ((e) dj1Var).resourceProvider;
            dj1 dj1Var2 = ((cj1) nvbVar2).a;
            dj1Var2.K = !dj1Var2.K;
            dj1Var2.k1();
            dj1Var2.g1(false);
        }
        dj1Var.b1(b(), false);
        dj1Var.g1(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw pr4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zb3 k(dl4 dl4Var) {
        ml7 ml7Var;
        x64 x64Var;
        int i;
        int f2;
        int f3;
        ulc D = dl4Var.D();
        x64 x64Var2 = dl4Var.C().a;
        qr4 C = dl4Var.C();
        ulc D2 = dl4Var.D();
        int i2 = er8.G(8)[C.b];
        vk0 vk0Var = (vk0) dl4Var.b;
        int i3 = vk0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (gu2.a(i2, i5, i6)) {
                    vk0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = D2.a << 2;
        int i9 = i8 + 17;
        int i10 = D2.d;
        vk0 vk0Var2 = new vk0(i9, i9);
        vk0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        vk0Var2.d(i11, 0, 8, 9);
        vk0Var2.d(0, i11, 9, 8);
        int[] iArr = D2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    vk0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        vk0Var2.d(6, 9, 1, i8);
        vk0Var2.d(9, 6, i8, 1);
        if (D2.a > 6) {
            int i19 = i8 + 6;
            vk0Var2.d(i19, 0, 3, 6);
            vk0Var2.d(0, i19, 6, 3);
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
                    if (!vk0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (vk0Var.b(i30, i26)) {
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
            throw pr4.a();
        }
        if (i10 != D.d) {
            hb8.i();
            return null;
        }
        ij0 ij0Var = D.c[x64Var2.ordinal()];
        tlc[] tlcVarArr = (tlc[]) ij0Var.b;
        byte b = ij0Var.a;
        int i32 = 0;
        for (tlc tlcVar : tlcVarArr) {
            i32 += tlcVar.a;
        }
        ij0[] ij0VarArr = new ij0[i32];
        int i33 = 0;
        for (tlc tlcVar2 : tlcVarArr) {
            int i34 = 0;
            while (i34 < tlcVar2.a) {
                byte b2 = tlcVar2.b;
                ij0VarArr[i33] = new ij0(b2, new byte[b + b2]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) ij0VarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) ij0VarArr[i35].b).length != length2) {
            i35--;
        }
        int i36 = i35 + 1;
        int i37 = length2 - b;
        int i38 = 0;
        int i39 = 0;
        while (i38 < i37) {
            int i40 = i39;
            int i41 = 0;
            while (i41 < i33) {
                ((byte[]) ij0VarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) ij0VarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) ij0VarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) ij0VarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += ij0VarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            ij0 ij0Var2 = ij0VarArr[i48];
            byte[] bArr3 = (byte[]) ij0Var2.b;
            byte b3 = ij0Var2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int m2 = ((he9) this.b).m2(iArr2, bArr3.length - b3);
                for (int i51 = 0; i51 < b3; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += m2;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b3) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (kf9 unused) {
                pi2 pi2Var = pi2.c;
                if (bc9.a) {
                    throw new pi2();
                }
                throw pi2.c;
            }
        }
        wk0 wk0Var = new wk0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        ql1 ql1Var = null;
        while (true) {
            try {
                int d2 = wk0Var.d();
                ml7 ml7Var2 = ml7.c;
                if (d2 < 4 || (f3 = wk0Var.f(4)) == 0) {
                    ml7Var = ml7Var2;
                } else if (f3 == 1) {
                    ml7Var = ml7.d;
                } else if (f3 == 2) {
                    ml7Var = ml7.e;
                } else if (f3 == 3) {
                    ml7Var = ml7.f;
                } else if (f3 == 4) {
                    ml7Var = ml7.h;
                } else if (f3 == 5) {
                    ml7Var = ml7.s;
                } else if (f3 == 7) {
                    ml7Var = ml7.n;
                } else if (f3 == 8) {
                    ml7Var = ml7.r;
                } else if (f3 == 9) {
                    ml7Var = ml7.w;
                } else {
                    if (f3 != 13) {
                        throw new IllegalArgumentException();
                    }
                    ml7Var = ml7.x;
                }
                int ordinal = ml7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        x64Var = x64Var2;
                        i = 1;
                        if (wk0Var.d() < 16) {
                            throw pr4.a();
                        }
                        i54 = wk0Var.f(8);
                        i55 = wk0Var.f(8);
                    } else if (ordinal == 5) {
                        x64Var = x64Var2;
                        i = 1;
                        int f4 = wk0Var.f(8);
                        if ((f4 & 128) == 0) {
                            f2 = f4 & yt7.K1;
                        } else if ((f4 & yt7.V2) == 128) {
                            f2 = ((f4 & 63) << 8) | wk0Var.f(8);
                        } else {
                            if ((f4 & yt7.A3) != 192) {
                                throw pr4.a();
                            }
                            f2 = ((f4 & 31) << 16) | wk0Var.f(16);
                        }
                        HashMap hashMap = ql1.c;
                        if (f2 < 0 || f2 >= 900) {
                            break;
                        }
                        ql1Var = (ql1) ql1.c.get(Integer.valueOf(f2));
                        if (ql1Var == null) {
                            throw pr4.a();
                        }
                    } else if (ordinal == 7) {
                        x64Var = x64Var2;
                        i = 1;
                        z3 = true;
                        z2 = true;
                    } else if (ordinal == 8) {
                        x64Var = x64Var2;
                        i = 1;
                        z3 = true;
                        z4 = true;
                    } else if (ordinal != 9) {
                        int f5 = wk0Var.f(ml7Var.a(D));
                        int ordinal2 = ml7Var.ordinal();
                        x64Var = x64Var2;
                        if (ordinal2 == 1) {
                            lt7.e(wk0Var, sb, f5);
                        } else if (ordinal2 == 2) {
                            lt7.a(wk0Var, sb, f5, z3);
                        } else if (ordinal2 == 4) {
                            lt7.b(wk0Var, sb, f5, ql1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw pr4.a();
                            }
                            lt7.d(wk0Var, sb, f5);
                        }
                    } else {
                        x64Var = x64Var2;
                        int f6 = wk0Var.f(4);
                        int f7 = wk0Var.f(ml7Var.a(D));
                        i = 1;
                        if (f6 == 1) {
                            lt7.c(wk0Var, sb, f7);
                        }
                    }
                    if (ml7Var != ml7Var2) {
                        zb3 zb3Var = new zb3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, x64Var.toString(), i54, i55, ql1Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        zb3Var.d = Integer.valueOf(i47);
                        return zb3Var;
                    }
                    x64Var2 = x64Var;
                } else {
                    x64Var = x64Var2;
                }
                i = 1;
                if (ml7Var != ml7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw pr4.a();
            }
        }
    }

    @Override // dsa
    public final float l0() {
        uu5 uu5Var;
        uu5Var = ((e) ((eu0) this.b)).mSystemInsets;
        return f10.d(9.66f, hh0.h(uu5Var.b), 0);
    }

    @Override // w5a
    public final void n(boolean z, float f2) {
        switch (this.a) {
            case 7:
                if (z) {
                    MediaController.z().k0(MediaController.z().v0, f2);
                }
                k97 k97Var = MediaController.z().v0;
                if (k97Var != null && k97Var.J3()) {
                    ((l30) this.b).R0(k97Var, false);
                    break;
                }
                break;
            default:
                no4 no4Var = (no4) this.b;
                float f3 = no4Var.b;
                float A = xg4.A(no4Var.c, f3, f2, f3);
                no4Var.d = A;
                if (z) {
                    ko koVar = no4Var.e;
                    koVar.getClass();
                    koVar.b(null, A);
                }
                no4Var.invalidate();
                break;
        }
    }

    @Override // m4a
    public final void o(float f2) {
        Point point = ul.q;
        if (point.x > point.y) {
            ((xl3) this.b).movePreviewFragment(f2);
        }
    }

    @Override // t2a
    public final void p(int i) {
        ul.e3(new ge2(this, (byte) 5));
    }

    @Override // dsa
    public final int p0() {
        uu5 uu5Var;
        uu5Var = ((e) ((eu0) this.b)).mSystemInsets;
        return uu5Var.d;
    }

    @Override // wa4
    public final void q(int i, float f2, float f3, xa4 xa4Var) {
        ((ma2) this.b).j0(f2);
    }

    @Override // p81
    public final void s() {
        d81 d81Var = (d81) this.b;
        h81 h81Var = d81Var.e0;
        if (h81Var == null || h81Var.j.size() <= 0) {
            return;
        }
        d81Var.e0.d();
        p71 p71Var = d81Var.N;
        if (p71Var != null) {
            p71Var.f(false);
            d81Var.N.e();
        }
    }

    @Override // t2a
    public final boolean s1(int i) {
        return true;
    }

    @Override // sj1
    public final void u(boolean z) {
        ((vvc) this.b).setLanguagePillHidden(z);
    }

    public final boolean v(f37 f37Var) {
        xp4 xp4Var = (xp4) this.b;
        i37 i37Var = f37Var.a;
        xp4Var.getClass();
        int i = i37Var.c;
        String str = i37Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 23 && str.equals("android.media.session.MediaController")) {
                return true;
            }
            ApplicationInfo applicationInfo = ((Context) xp4Var.b).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (i2 < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || xp4Var.y(i37Var, "android.permission.STATUS_BAR_SERVICE") || xp4Var.y(i37Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) xp4Var.c, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                        if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            vnd.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override // m4a
    public final void w(sh3 sh3Var) {
        ((xl3) this.b).c5(sh3Var);
    }

    @Override // w5a
    public final void x() {
        byte b = this.a;
    }

    @Override // dsa
    public final void y(boolean z) {
        in0 in0Var = ((eu0) this.b).s;
        if (in0Var != null) {
            in0Var.a(z, true);
        }
    }

    @Override // vq4
    public final Cursor z(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e2) {
            Log.w("FontsProvider", "Unable to query the content provider", e2);
            return null;
        }
    }

    private final void C() {
    }

    private final void D() {
    }

    @Override // d63
    public final void F0() {
    }

    @Override // d2a
    public final void d() {
    }

    @Override // p81
    public final void dismiss() {
    }

    @Override // wk2
    public final void o0() {
    }

    @Override // wk2
    public final void w0() {
    }

    @Override // n67
    public final void M0(String str) {
    }

    @Override // t2a
    public final void W1(ArrayList arrayList) {
    }

    @Override // d63
    public final void j0(boolean z) {
    }

    @Override // d63
    public final void z0(boolean z) {
    }

    public /* synthetic */ bu9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public bu9(sm2 sm2Var) {
        this.a = (byte) 17;
        Charset charset = yv5.a;
        this.b = sm2Var;
        sm2Var.a = this;
    }

    public bu9(TextView textView) {
        this.a = (byte) 26;
        this.b = new h14(textView);
    }

    public /* synthetic */ bu9(byte b, boolean z) {
        this.a = b;
    }

    @Override // wk2
    public final void l(float f2, float f3) {
    }

    public bu9(Context context, Uri uri) {
        this.a = (byte) 29;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override // n67
    public final void G(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // wk2
    public final void i(View view, float f2, float f3) {
    }

    @Override // wk2
    public final void r(View view, float f2, float f3) {
    }

    @Override // n67
    public final void u0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // wk2
    public final void z1(View view, float f2, float f3) {
    }
}
