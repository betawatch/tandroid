// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a55 implements k77, f87, k6a, jm0, ssa, v81, rmb, ryb, uj1, f77, za4, f3a, h63, lg6, p2a, y4a, al2 {
    public static volatile a55 b;
    public static volatile a55 d;
    public Object a;
    public static final Object c = new Object();
    public static final dpd e = new dpd(2);

    public a55(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                wne wneVar = wne.c;
                r6d r6dVar = new r6d((Object) new yle[]{psf.h, e}, (byte) 10);
                Charset charset = wge.a;
                this.a = r6dVar;
                break;
            case 23:
                this.a = new fu8(ly4.l, (byte) 6);
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static a55 F() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new a55((byte) 1);
                }
            }
        }
        a55 a55Var = d;
        f5f.h(a55Var);
        return a55Var;
    }

    @Override // k77
    public final boolean A(m77 m77Var, MenuItem menuItem) {
        g9 g9Var = ((ActionMenuView) this.a).Q;
        if (g9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((tf8) g9Var).b).a0.c).iterator();
        while (it.hasNext()) {
            if (((lt4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // f3a
    public final boolean A1(int i) {
        return true;
    }

    public final b83 B() {
        Context context = (Context) this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        b83 b83Var = new b83();
        b83Var.a = zr3.a(zmd.a);
        w64 w64Var = new w64((Object) context, (byte) 13);
        b83Var.b = w64Var;
        b83Var.c = zr3.a(new it4((Object) w64Var, (Object) new h43(w64Var, (byte) 0), (byte) 10));
        w64 w64Var2 = b83Var.b;
        b83Var.d = new uj9((Object) w64Var2, (byte) 4);
        u49 a = zr3.a(new it4((Object) b83Var.d, (Object) zr3.a(new h43(w64Var2, (byte) 1)), (byte) 26));
        b83Var.e = a;
        wff wffVar = new wff((byte) 25);
        w64 w64Var3 = b83Var.b;
        op9 op9Var = new op9(w64Var3, a, wffVar, false, (byte) 4);
        u49 u49Var = b83Var.a;
        u49 u49Var2 = b83Var.c;
        b83Var.f = zr3.a(new op9(new ao2(u49Var, u49Var2, op9Var, a, a, (byte) 4), new x5c(w64Var3, u49Var2, a, op9Var, u49Var, a, a), new mga(u49Var, a, op9Var, a, false, (byte) 20), false, (byte) 11));
        return b83Var;
    }

    @Override // uj1
    public final View C() {
        return (gwc) this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw tr4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cc3 D(hl4 hl4Var) {
        fm7 fm7Var;
        a74 a74Var;
        int i;
        int f;
        int f2;
        fmc D = hl4Var.D();
        a74 a74Var2 = hl4Var.C().a;
        ur4 C = hl4Var.C();
        fmc D2 = hl4Var.D();
        int i2 = zr8.G(8)[C.b];
        bl0 bl0Var = (bl0) hl4Var.b;
        int i3 = bl0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (ku2.a(i2, i5, i6)) {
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
            throw tr4.a();
        }
        if (i10 != D.d) {
            dc8.i();
            return null;
        }
        oj0 oj0Var = D.c[a74Var2.ordinal()];
        emc[] emcVarArr = (emc[]) oj0Var.b;
        byte b2 = oj0Var.a;
        int i32 = 0;
        for (emc emcVar : emcVarArr) {
            i32 += emcVar.a;
        }
        oj0[] oj0VarArr = new oj0[i32];
        int i33 = 0;
        for (emc emcVar2 : emcVarArr) {
            int i34 = 0;
            while (i34 < emcVar2.a) {
                byte b3 = emcVar2.b;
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
                int n2 = ((fu8) this.a).n2(iArr2, bArr3.length - b4);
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
            } catch (fg9 unused) {
                ti2 ti2Var = ti2.c;
                if (xc9.a) {
                    throw new ti2();
                }
                throw ti2.c;
            }
        }
        cl0 cl0Var = new cl0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        sl1 sl1Var = null;
        while (true) {
            try {
                int d2 = cl0Var.d();
                fm7 fm7Var2 = fm7.c;
                if (d2 < 4 || (f2 = cl0Var.f(4)) == 0) {
                    fm7Var = fm7Var2;
                } else if (f2 == 1) {
                    fm7Var = fm7.d;
                } else if (f2 == 2) {
                    fm7Var = fm7.e;
                } else if (f2 == 3) {
                    fm7Var = fm7.f;
                } else if (f2 == 4) {
                    fm7Var = fm7.h;
                } else if (f2 == 5) {
                    fm7Var = fm7.s;
                } else if (f2 == 7) {
                    fm7Var = fm7.n;
                } else if (f2 == 8) {
                    fm7Var = fm7.r;
                } else if (f2 == 9) {
                    fm7Var = fm7.w;
                } else {
                    if (f2 != 13) {
                        throw new IllegalArgumentException();
                    }
                    fm7Var = fm7.x;
                }
                int ordinal = fm7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        a74Var = a74Var2;
                        i = 1;
                        if (cl0Var.d() < 16) {
                            throw tr4.a();
                        }
                        i54 = cl0Var.f(8);
                        i55 = cl0Var.f(8);
                    } else if (ordinal == 5) {
                        a74Var = a74Var2;
                        i = 1;
                        int f3 = cl0Var.f(8);
                        if ((f3 & 128) == 0) {
                            f = f3 & ru7.K1;
                        } else if ((f3 & ru7.V2) == 128) {
                            f = ((f3 & 63) << 8) | cl0Var.f(8);
                        } else {
                            if ((f3 & ru7.A3) != 192) {
                                throw tr4.a();
                            }
                            f = ((f3 & 31) << 16) | cl0Var.f(16);
                        }
                        HashMap hashMap = sl1.c;
                        if (f < 0 || f >= 900) {
                            break;
                        }
                        sl1Var = (sl1) sl1.c.get(Integer.valueOf(f));
                        if (sl1Var == null) {
                            throw tr4.a();
                        }
                    } else if (ordinal == 7) {
                        a74Var = a74Var2;
                        i = 1;
                        z3 = true;
                        z2 = true;
                    } else if (ordinal == 8) {
                        a74Var = a74Var2;
                        i = 1;
                        z3 = true;
                        z4 = true;
                    } else if (ordinal != 9) {
                        int f4 = cl0Var.f(fm7Var.a(D));
                        int ordinal2 = fm7Var.ordinal();
                        a74Var = a74Var2;
                        if (ordinal2 == 1) {
                            eu7.e(cl0Var, sb, f4);
                        } else if (ordinal2 == 2) {
                            eu7.a(cl0Var, sb, f4, z3);
                        } else if (ordinal2 == 4) {
                            eu7.b(cl0Var, sb, f4, sl1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw tr4.a();
                            }
                            eu7.d(cl0Var, sb, f4);
                        }
                    } else {
                        a74Var = a74Var2;
                        int f5 = cl0Var.f(4);
                        int f6 = cl0Var.f(fm7Var.a(D));
                        i = 1;
                        if (f5 == 1) {
                            eu7.c(cl0Var, sb, f6);
                        }
                    }
                    if (fm7Var != fm7Var2) {
                        cc3 cc3Var = new cc3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, a74Var.toString(), i54, i55, sl1Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        cc3Var.d = Integer.valueOf(i47);
                        return cc3Var;
                    }
                    a74Var2 = a74Var;
                } else {
                    a74Var = a74Var2;
                }
                i = 1;
                if (fm7Var != fm7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw tr4.a();
            }
        }
    }

    @Override // f3a
    public final vn6 D0() {
        return null;
    }

    @Override // jm0
    public final int F0() {
        wc0 wc0Var = (wc0) this.a;
        xm0 xm0Var = wc0Var.b0;
        return vo2.f(wc0Var.c0, 352321535, xm0Var.a(xm0Var.d));
    }

    @Override // jm0
    public final int F1() {
        wc0 wc0Var = (wc0) this.a;
        xm0 xm0Var = wc0Var.b0;
        return jwb.r1(wc0Var.c0, xm0Var.a(xm0Var.b));
    }

    public final Set G() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    @Override // al2
    public final void H(float f, float f2) {
        iq5 iq5Var;
        iq5Var = ((e) ((tl3) this.a).e0).parentLayout;
        ((ActionBarLayout) iq5Var).o();
    }

    @Override // jm0
    public final float H0() {
        return -1.0f;
    }

    @Override // za4
    public final void I(float f, int i) {
        oa2 oa2Var = (oa2) this.a;
        oa2Var.c.setLayerType(0, null);
        if (f == 0.0f && !oa2Var.P) {
            oa2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                oa2Var.F.setFocusableInTouchMode(false);
            }
        }
        ru7.e().k(ru7.m1, 512);
    }

    @Override // f77
    public final void I0(int i, int i2, CharSequence charSequence, boolean z) {
        b32 b32Var = (b32) this.a;
        if (b32Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b32Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                ay3.l(spannableStringBuilder, b32Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            b32Var.j0().setText(spannableStringBuilder);
            b32Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    public final void J(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof vif) || !concurrentHashMap.containsKey(serviceConnection)) {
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

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // f87
    public final boolean K(m77 m77Var) {
        Window.Callback callback;
        aq aqVar = (aq) this.a;
        if (m77Var != m77Var.k() || !aqVar.P || (callback = aqVar.f.getCallback()) == null || aqVar.a0) {
            return true;
        }
        callback.onMenuOpened(ru7.s1, m77Var);
        return true;
    }

    public final void L(int i, Object obj, t1a t1aVar) {
        xm2 xm2Var = (xm2) this.a;
        xm2Var.A(i, 3);
        t1aVar.i((p3) obj, xm2Var.a);
        xm2Var.A(i, 4);
    }

    @Override // p2a
    public final boolean L0(int i, View view) {
        return false;
    }

    public final boolean M(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((fcd.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof vif) {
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

    @Override // k77
    public final void Q1(m77 m77Var) {
        fu8 fu8Var = ((ActionMenuView) this.a).L;
        if (fu8Var != null) {
            fu8Var.Q1(m77Var);
        }
    }

    @Override // al2
    public final boolean R0(float f, float f2) {
        return ((tl3) this.a).e0.isInPreviewMode();
    }

    @Override // jm0
    public final int U() {
        wc0 wc0Var = (wc0) this.a;
        xm0 xm0Var = wc0Var.b0;
        return vo2.f(wc0Var.c0, 553648127, xm0Var.a(xm0Var.c));
    }

    @Override // al2
    public final boolean U0(View view, float f, float f2) {
        return false;
    }

    @Override // h63
    public final void V() {
        ((s53) this.a).d.invalidate();
    }

    @Override // f3a
    public final vn6 W0() {
        return null;
    }

    @Override // al2
    public final boolean Y1() {
        return false;
    }

    @Override // p2a
    public final void a(float f) {
        ki3 ki3Var = (ki3) this.a;
        ji3[] ji3VarArr = ki3Var.f;
        if (f != 1.0f || ji3VarArr[1].getVisibility() == 0) {
            if (ki3Var.r) {
                ji3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                ji3VarArr[1].setTranslationX(ji3VarArr[0].getMeasuredWidth() - (f * ji3VarArr[0].getMeasuredWidth()));
            } else {
                ji3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                ji3VarArr[1].setTranslationX((f * ji3VarArr[0].getMeasuredWidth()) - ji3VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                ji3 ji3Var = ji3VarArr[0];
                ji3VarArr[0] = ji3VarArr[1];
                ji3VarArr[1] = ji3Var;
                ji3Var.setVisibility(8);
            }
        }
    }

    @Override // ryb
    public final boolean b() {
        ewb ewbVar;
        ewb ewbVar2;
        fj1 fj1Var = (fj1) this.a;
        ewbVar = ((e) fj1Var).resourceProvider;
        if (ewbVar == null) {
            return jwb.I.o();
        }
        ewbVar2 = ((e) fj1Var).resourceProvider;
        return ewbVar2.b();
    }

    @Override // jm0
    public final int b2() {
        wc0 wc0Var = (wc0) this.a;
        xm0 xm0Var = wc0Var.b0;
        return jwb.r1(wc0Var.c0, xm0Var.a(xm0Var.e));
    }

    @Override // p2a
    public final void c(int i, boolean z) {
        ki3 ki3Var = (ki3) this.a;
        ji3[] ji3VarArr = ki3Var.f;
        if (ji3VarArr[0].f == i) {
            return;
        }
        ki3Var.x = i == ki3Var.e.getFirstTabId();
        ji3 ji3Var = ji3VarArr[1];
        ji3Var.f = i;
        ji3Var.setVisibility(0);
        ki3Var.s0(true);
        ki3Var.r = z;
    }

    @Override // v81
    public final void clear() {
        ((i81) this.a).j0();
    }

    @Override // al2
    public final boolean d0() {
        return true;
    }

    @Override // f87
    public final void e(m77 m77Var, boolean z) {
        zp zpVar;
        aq aqVar = (aq) this.a;
        m77 k = m77Var.k();
        int i = 0;
        boolean z2 = k != m77Var;
        if (z2) {
            m77Var = k;
        }
        zp[] zpVarArr = aqVar.V;
        int length = zpVarArr != null ? zpVarArr.length : 0;
        while (true) {
            if (i < length) {
                zpVar = zpVarArr[i];
                if (zpVar != null && zpVar.h == m77Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                zpVar = null;
                break;
            }
        }
        if (zpVar != null) {
            if (!z2) {
                aqVar.h(zpVar, z);
            } else {
                aqVar.f(zpVar.a, zpVar, k);
                aqVar.h(zpVar, true);
            }
        }
    }

    @Override // lg6
    public final void f() {
        p83 p83Var = (p83) this.a;
        p83Var.F.f();
        IOException iOException = p83Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // f77
    public final Paint.FontMetricsInt f0() {
        return ((b32) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // y4a
    public final void finish() {
        Point point = am.q;
        if (point.x > point.y) {
            ((am3) this.a).finishPreviewFragment();
        }
    }

    @Override // rmb
    public final int g(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // k6a
    public final CharSequence getContentDescription() {
        xx xxVar = (xx) this.a;
        return String.valueOf(Math.round((xxVar.a.getProgress() * (xxVar.c - r0)) + xxVar.b));
    }

    @Override // al2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // y4a
    public final void h(float f) {
        Point point = am.q;
        if (point.x > point.y) {
            ((am3) this.a).movePreviewFragment(f);
        }
    }

    @Override // k6a
    public final int h0() {
        xx xxVar = (xx) this.a;
        return xxVar.c - xxVar.b;
    }

    @Override // rmb
    public final long i(int i) {
        g5f.f(i == 0);
        return 0L;
    }

    @Override // v81
    public final void k(c81 c81Var, l81 l81Var, boolean z) {
        HashSet hashSet;
        int i;
        i81 i81Var = (i81) this.a;
        if (c81Var == null) {
            if (l81Var != null) {
                i81Var.e0.i(l81Var);
                i81Var.N.e();
                i81Var.y0();
                return;
            }
            return;
        }
        if (i81Var.e0.j.size() > 0 || z) {
            m81 m81Var = i81Var.e0;
            HashSet hashSet2 = m81Var.j;
            HashSet hashSet3 = m81Var.l;
            long j = c81Var.a;
            SparseArray sparseArray = c81Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((d81) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        l81 l81Var2 = (l81) obj;
                        if (hashSet2.remove(l81Var2)) {
                            m81Var.k -= l81Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((d81) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        l81 l81Var3 = (l81) obj2;
                        if (hashSet2.add(l81Var3)) {
                            m81Var.k += l81Var3.c;
                        }
                    }
                }
            }
            m81Var.c();
            i81Var.N.e();
            i81Var.y0();
            return;
        }
        if (i81Var.H <= 0 || i81Var.getParentActivity() == null) {
            return;
        }
        c81Var.getClass();
        m81 m81Var2 = new m81(true);
        SparseArray sparseArray2 = c81Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = m81Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((d81) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((d81) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = m81Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((d81) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = m81Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((d81) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = m81Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((d81) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = m81Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((l81) arrayList3.get(i6));
            if (((l81) arrayList3.get(i6)).d == 0) {
                m81Var2.r += ((l81) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                m81Var2.s += ((l81) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((l81) arrayList4.get(i7));
            m81Var2.t += ((l81) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((l81) arrayList5.get(i8));
            m81Var2.u += ((l81) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((l81) arrayList6.get(i9));
            m81Var2.v += ((l81) arrayList6.get(i9)).c;
        }
        m81Var2.m = true;
        m81Var2.n = true;
        m81Var2.o = true;
        m81Var2.p = true;
        m81Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new va(b2));
        Collections.sort(arrayList4, new va(b2));
        Collections.sort(arrayList5, new va(b2));
        Collections.sort(arrayList6, new va(b2));
        Collections.sort(m81Var2.h, new va(b2));
        mh3 mh3Var = new mh3(i81Var, c81Var, m81Var2, new w27(i81Var, c81Var, (byte) 10));
        i81Var.a0 = mh3Var;
        i81Var.showDialog(mh3Var);
    }

    @Override // ssa
    public final float k0() {
        xv5 xv5Var;
        xv5Var = ((e) ((ju0) this.a)).mSystemInsets;
        return j10.d(9.66f, oh0.h(xv5Var.b), 0);
    }

    @Override // k6a
    public final void m(boolean z, float f) {
        xx xxVar = (xx) this.a;
        int round = Math.round(((xxVar.c - r6) * f) + xxVar.b);
        if (round != uma.U0) {
            uma.U0 = round;
            SharedPreferences.Editor edit = li7.e1().edit();
            edit.putInt("iv_font_size", uma.U0);
            edit.commit();
            xxVar.f.v0[0].getAdapter().E.clear();
            o oVar = xxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                zx zxVar = oVar.v0[i].c;
                ArrayList arrayList = zxVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(zxVar.M);
                Utilities.e.c(zxVar.M, 100L);
            }
            xxVar.invalidate();
        }
    }

    @Override // rmb
    public final List n(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // ssa
    public final int n0() {
        xv5 xv5Var;
        xv5Var = ((e) ((ju0) this.a)).mSystemInsets;
        return xv5Var.d;
    }

    @Override // f3a
    public final void o(int i) {
        am.f3(new je2(this, (byte) 5));
    }

    @Override // y4a
    public final void p(xh3 xh3Var) {
        ((am3) this.a).d5(xh3Var);
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        ((oa2) this.a).k0(f);
    }

    @Override // jm0
    public final float r1() {
        return 0.0f;
    }

    @Override // rmb
    public final int s() {
        return 1;
    }

    @Override // jm0
    public final int s1() {
        return 0;
    }

    @Override // ryb
    public final boolean t() {
        return false;
    }

    @Override // jm0
    public final int t0() {
        return 0;
    }

    @Override // uj1
    public final void u(boolean z) {
        ((gwc) this.a).setLanguagePillHidden(z);
    }

    @Override // ssa
    public final void v(boolean z) {
        on0 on0Var = ((ju0) this.a).s;
        if (on0Var != null) {
            on0Var.a(z, true);
        }
    }

    @Override // uj1
    public final void x(RectF rectF) {
        rectF.set(((gwc) this.a).T);
    }

    @Override // ryb
    public final void y(boolean z) {
        ewb ewbVar;
        ewb ewbVar2;
        fj1 fj1Var = (fj1) this.a;
        ewbVar = ((e) fj1Var).resourceProvider;
        if (ewbVar instanceof ej1) {
            ewbVar2 = ((e) fj1Var).resourceProvider;
            fj1 fj1Var2 = ((ej1) ewbVar2).a;
            fj1Var2.K = !fj1Var2.K;
            fj1Var2.l1();
            fj1Var2.h1(false);
        }
        fj1Var.c1(b(), false);
        fj1Var.h1(false);
    }

    @Override // v81
    public final void z() {
        i81 i81Var = (i81) this.a;
        m81 m81Var = i81Var.e0;
        if (m81Var == null || m81Var.j.size() <= 0) {
            return;
        }
        i81Var.e0.d();
        u71 u71Var = i81Var.N;
        if (u71Var != null) {
            u71Var.f(false);
            i81Var.N.e();
        }
    }

    @Override // h63
    public final void G0() {
    }

    @Override // p2a
    public final void d() {
    }

    @Override // v81
    public final void dismiss() {
    }

    @Override // al2
    public final void o0() {
    }

    @Override // k6a
    public final void w() {
    }

    @Override // al2
    public final void w0() {
    }

    @Override // f77
    public final void M0(String str) {
    }

    @Override // f3a
    public final void X1(ArrayList arrayList) {
    }

    @Override // h63
    public final void i0(boolean z) {
    }

    @Override // h63
    public final void z0(boolean z) {
    }

    @Override // al2
    public final void l(float f, float f2) {
    }

    @Override // f77
    public final void E(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // al2
    public final void E1(View view, float f, float f2) {
    }

    @Override // al2
    public final void j(View view, float f, float f2) {
    }

    @Override // al2
    public final void r(View view, float f, float f2) {
    }

    @Override // f77
    public final void u0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    public /* synthetic */ a55(Object obj) {
        this.a = obj;
    }
}
