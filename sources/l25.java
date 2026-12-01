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
import android.widget.TextView;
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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class l25 implements h57, c67, o3a, ba6, upa, x71, ljb, mvb, zi1, c57, y94, l0a, g53, wd6, vz9, f2a, ek2 {
    public static volatile l25 b;
    public static volatile l25 d;
    public final Object a;
    public static final Object c = new Object();
    public static final xld e = new xld(2);

    public l25(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                ske skeVar = ske.c;
                kge kgeVar = new kge(new uie[]{kpf.h, e});
                Charset charset = rde.a;
                this.a = kgeVar;
                break;
            case 23:
                this.a = new ru8(zw4.l, (byte) 5);
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static l25 N() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new l25((byte) 1);
                }
            }
        }
        l25 l25Var = d;
        x1f.h(l25Var);
        return l25Var;
    }

    @Override // mvb
    public final boolean A() {
        return false;
    }

    @Override // h57
    public final boolean B(j57 j57Var, MenuItem menuItem) {
        e9 e9Var = ((ActionMenuView) this.a).Q;
        if (e9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((bc9) e9Var).b).a0.c).iterator();
        while (it.hasNext()) {
            if (((bs4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // f2a
    public final void C(tg3 tg3Var) {
        ((yk3) this.a).c5(tg3Var);
    }

    @Override // y94
    public final void D(float f, int i) {
        u92 u92Var = (u92) this.a;
        u92Var.c.setLayerType(0, null);
        if (f == 0.0f && !u92Var.P) {
            u92Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                u92Var.F.setFocusableInTouchMode(false);
            }
        }
        or7.e().k(or7.k1, 512);
    }

    @Override // zi1
    public final void E(boolean z) {
        ((etc) this.a).setLanguagePillHidden(z);
    }

    @Override // ba6
    public final void F() {
        ((vc0) this.a).a.invalidate();
    }

    @Override // l0a
    public final boolean F1(int i) {
        return true;
    }

    @Override // zi1
    public final void G(RectF rectF) {
        rectF.set(((etc) this.a).R);
    }

    @Override // l0a
    public final fl6 G0() {
        return null;
    }

    @Override // x71
    public final void H() {
        l71 l71Var = (l71) this.a;
        p71 p71Var = l71Var.e0;
        if (p71Var == null || p71Var.j.size() <= 0) {
            return;
        }
        l71Var.e0.d();
        x61 x61Var = l71Var.N;
        if (x61Var != null) {
            x61Var.f(false);
            l71Var.N.e();
        }
    }

    @Override // ek2
    public final void I(float f, float f2) {
        wn5 wn5Var;
        wn5Var = ((e) ((rk3) this.a).u0).parentLayout;
        ((ActionBarLayout) wn5Var).p();
    }

    @Override // zi1
    public final View J() {
        return (etc) this.a;
    }

    @Override // mvb
    public final void K(boolean z) {
        atb atbVar;
        atb atbVar2;
        ki1 ki1Var = (ki1) this.a;
        atbVar = ((e) ki1Var).resourceProvider;
        if (atbVar instanceof ji1) {
            atbVar2 = ((e) ki1Var).resourceProvider;
            ki1 ki1Var2 = ((ji1) atbVar2).a;
            ki1Var2.K = !ki1Var2.K;
            ki1Var2.k1();
            ki1Var2.g1(false);
        }
        ki1Var.b1(b(), false);
        ki1Var.g1(false);
    }

    @Override // c67
    public final boolean L(j57 j57Var) {
        Window.Callback callback;
        ap apVar = (ap) this.a;
        if (j57Var != j57Var.k() || !apVar.P || (callback = apVar.f.getCallback()) == null || apVar.a0) {
            return true;
        }
        callback.onMenuOpened(or7.s1, j57Var);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw kq4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bb3 M(wj4 wj4Var) {
        bk7 bk7Var;
        y54 y54Var;
        int i;
        int f;
        int f2;
        ejc D = wj4Var.D();
        y54 y54Var2 = wj4Var.C().a;
        lq4 C = wj4Var.C();
        ejc D2 = wj4Var.D();
        int i2 = zo8.G(8)[C.b];
        ck0 ck0Var = (ck0) wj4Var.b;
        int i3 = ck0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (et2.a(i2, i5, i6)) {
                    ck0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = D2.a << 2;
        int i9 = i8 + 17;
        int i10 = D2.d;
        ck0 ck0Var2 = new ck0(i9, i9);
        ck0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        ck0Var2.d(i11, 0, 8, 9);
        ck0Var2.d(0, i11, 9, 8);
        int[] iArr = D2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    ck0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        ck0Var2.d(6, 9, 1, i8);
        ck0Var2.d(9, 6, i8, 1);
        if (D2.a > 6) {
            int i19 = i8 + 6;
            ck0Var2.d(i19, 0, 3, 6);
            ck0Var2.d(0, i19, 6, 3);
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
                    if (!ck0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (ck0Var.b(i30, i26)) {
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
            throw kq4.a();
        }
        if (i10 != D.d) {
            af8.d();
            return null;
        }
        pi0 pi0Var = D.c[y54Var2.ordinal()];
        djc[] djcVarArr = (djc[]) pi0Var.b;
        byte b2 = pi0Var.a;
        int i32 = 0;
        for (djc djcVar : djcVarArr) {
            i32 += djcVar.a;
        }
        pi0[] pi0VarArr = new pi0[i32];
        int i33 = 0;
        for (djc djcVar2 : djcVarArr) {
            int i34 = 0;
            while (i34 < djcVar2.a) {
                byte b3 = djcVar2.b;
                pi0VarArr[i33] = new pi0(b3, new byte[b2 + b3]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) pi0VarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) pi0VarArr[i35].b).length != length2) {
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
                ((byte[]) pi0VarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) pi0VarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) pi0VarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) pi0VarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += pi0VarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            pi0 pi0Var2 = pi0VarArr[i48];
            byte[] bArr3 = (byte[]) pi0Var2.b;
            byte b4 = pi0Var2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int r2 = ((ru8) this.a).r2(iArr2, bArr3.length - b4);
                for (int i51 = 0; i51 < b4; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += r2;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b4) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (fd9 unused) {
                xh2 xh2Var = xh2.c;
                if (t99.a) {
                    throw new xh2();
                }
                throw xh2.c;
            }
        }
        dk0 dk0Var = new dk0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        xk1 xk1Var = null;
        while (true) {
            try {
                int d2 = dk0Var.d();
                bk7 bk7Var2 = bk7.c;
                if (d2 < 4 || (f2 = dk0Var.f(4)) == 0) {
                    bk7Var = bk7Var2;
                } else if (f2 == 1) {
                    bk7Var = bk7.d;
                } else if (f2 == 2) {
                    bk7Var = bk7.e;
                } else if (f2 == 3) {
                    bk7Var = bk7.f;
                } else if (f2 == 4) {
                    bk7Var = bk7.h;
                } else if (f2 == 5) {
                    bk7Var = bk7.s;
                } else if (f2 == 7) {
                    bk7Var = bk7.n;
                } else if (f2 == 8) {
                    bk7Var = bk7.r;
                } else if (f2 == 9) {
                    bk7Var = bk7.w;
                } else {
                    if (f2 != 13) {
                        throw new IllegalArgumentException();
                    }
                    bk7Var = bk7.x;
                }
                int ordinal = bk7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        y54Var = y54Var2;
                        i = 1;
                        if (dk0Var.d() < 16) {
                            throw kq4.a();
                        }
                        i54 = dk0Var.f(8);
                        i55 = dk0Var.f(8);
                    } else if (ordinal == 5) {
                        y54Var = y54Var2;
                        i = 1;
                        int f3 = dk0Var.f(8);
                        if ((f3 & 128) == 0) {
                            f = f3 & or7.K1;
                        } else if ((f3 & or7.V2) == 128) {
                            f = ((f3 & 63) << 8) | dk0Var.f(8);
                        } else {
                            if ((f3 & or7.A3) != 192) {
                                throw kq4.a();
                            }
                            f = ((f3 & 31) << 16) | dk0Var.f(16);
                        }
                        HashMap hashMap = xk1.c;
                        if (f < 0 || f >= 900) {
                            break;
                        }
                        xk1Var = (xk1) xk1.c.get(Integer.valueOf(f));
                        if (xk1Var == null) {
                            throw kq4.a();
                        }
                    } else if (ordinal == 7) {
                        y54Var = y54Var2;
                        i = 1;
                        z3 = true;
                        z2 = true;
                    } else if (ordinal == 8) {
                        y54Var = y54Var2;
                        i = 1;
                        z3 = true;
                        z4 = true;
                    } else if (ordinal != 9) {
                        int f4 = dk0Var.f(bk7Var.a(D));
                        int ordinal2 = bk7Var.ordinal();
                        y54Var = y54Var2;
                        if (ordinal2 == 1) {
                            br7.e(dk0Var, sb, f4);
                        } else if (ordinal2 == 2) {
                            br7.a(dk0Var, sb, f4, z3);
                        } else if (ordinal2 == 4) {
                            br7.b(dk0Var, sb, f4, xk1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw kq4.a();
                            }
                            br7.d(dk0Var, sb, f4);
                        }
                    } else {
                        y54Var = y54Var2;
                        int f5 = dk0Var.f(4);
                        int f6 = dk0Var.f(bk7Var.a(D));
                        i = 1;
                        if (f5 == 1) {
                            br7.c(dk0Var, sb, f6);
                        }
                    }
                    if (bk7Var != bk7Var2) {
                        bb3 bb3Var = new bb3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, y54Var.toString(), i54, i55, xk1Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        bb3Var.d = Integer.valueOf(i47);
                        return bb3Var;
                    }
                    y54Var2 = y54Var;
                } else {
                    y54Var = y54Var2;
                }
                i = 1;
                if (bk7Var != bk7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw kq4.a();
            }
        }
    }

    public final Set O() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    @Override // g53
    public final void P() {
        ((r43) this.a).d.invalidate();
    }

    public final void Q(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof qff) || !concurrentHashMap.containsKey(serviceConnection)) {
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

    public final void R(int i, Object obj, zy9 zy9Var) {
        am2 am2Var = (am2) this.a;
        am2Var.A(i, 3);
        zy9Var.i((p3) obj, am2Var.a);
        am2Var.A(i, 4);
    }

    public final boolean S(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((b9d.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof qff) {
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

    @Override // h57
    public final void T1(j57 j57Var) {
        ru8 ru8Var = ((ActionMenuView) this.a).L;
        if (ru8Var != null) {
            ru8Var.T1(j57Var);
        }
    }

    @Override // c57
    public final Paint.FontMetricsInt X() {
        return ((j22) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // vz9
    public final void a(float f) {
        gh3 gh3Var = (gh3) this.a;
        fh3[] fh3VarArr = gh3Var.f;
        if (f != 1.0f || fh3VarArr[1].getVisibility() == 0) {
            if (gh3Var.r) {
                fh3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                fh3VarArr[1].setTranslationX(fh3VarArr[0].getMeasuredWidth() - (f * fh3VarArr[0].getMeasuredWidth()));
            } else {
                fh3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                fh3VarArr[1].setTranslationX((f * fh3VarArr[0].getMeasuredWidth()) - fh3VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                fh3 fh3Var = fh3VarArr[0];
                fh3VarArr[0] = fh3VarArr[1];
                fh3VarArr[1] = fh3Var;
                fh3Var.setVisibility(8);
            }
        }
    }

    @Override // ek2
    public final boolean a1(float f, float f2) {
        return ((rk3) this.a).u0.isInPreviewMode();
    }

    @Override // mvb
    public final boolean b() {
        atb atbVar;
        atb atbVar2;
        ki1 ki1Var = (ki1) this.a;
        atbVar = ((e) ki1Var).resourceProvider;
        if (atbVar == null) {
            return etb.I.o();
        }
        atbVar2 = ((e) ki1Var).resourceProvider;
        return atbVar2.b();
    }

    @Override // ek2
    public final boolean b2() {
        return false;
    }

    @Override // vz9
    public final void c(int i, boolean z) {
        gh3 gh3Var = (gh3) this.a;
        fh3[] fh3VarArr = gh3Var.f;
        if (fh3VarArr[0].f == i) {
            return;
        }
        gh3Var.x = i == gh3Var.e.getFirstTabId();
        fh3 fh3Var = fh3VarArr[1];
        fh3Var.f = i;
        fh3Var.setVisibility(0);
        gh3Var.r0(true);
        gh3Var.r = z;
    }

    @Override // upa
    public final float c0() {
        kt5 kt5Var;
        kt5Var = ((e) ((mt0) this.a)).mSystemInsets;
        return m00.d(9.66f, pg0.h(kt5Var.b), 0);
    }

    @Override // ek2
    public final boolean c1(View view, float f, float f2) {
        return false;
    }

    @Override // x71
    public final void clear() {
        ((l71) this.a).i0();
    }

    @Override // l0a
    public final fl6 e1() {
        return null;
    }

    @Override // c67
    public final void f(j57 j57Var, boolean z) {
        zo zoVar;
        ap apVar = (ap) this.a;
        j57 k = j57Var.k();
        int i = 0;
        boolean z2 = k != j57Var;
        if (z2) {
            j57Var = k;
        }
        zo[] zoVarArr = apVar.V;
        int length = zoVarArr != null ? zoVarArr.length : 0;
        while (true) {
            if (i < length) {
                zoVar = zoVarArr[i];
                if (zoVar != null && zoVar.h == j57Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                zoVar = null;
                break;
            }
        }
        if (zoVar != null) {
            if (!z2) {
                apVar.h(zoVar, z);
            } else {
                apVar.f(zoVar.a, zoVar, k);
                apVar.h(zoVar, true);
            }
        }
    }

    @Override // ek2
    public final boolean f0() {
        return true;
    }

    @Override // f2a
    public final void finish() {
        Point point = gl.q;
        if (point.x > point.y) {
            ((yk3) this.a).finishPreviewFragment();
        }
    }

    @Override // wd6
    public final void g() {
        o73 o73Var = (o73) this.a;
        o73Var.F.g();
        IOException iOException = o73Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // o3a
    public final CharSequence getContentDescription() {
        ax axVar = (ax) this.a;
        return String.valueOf(Math.round((axVar.a.getProgress() * (axVar.c - r0)) + axVar.b));
    }

    @Override // ek2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // ljb
    public final int h(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // upa
    public final int h0() {
        kt5 kt5Var;
        kt5Var = ((e) ((mt0) this.a)).mSystemInsets;
        return kt5Var.d;
    }

    @Override // o3a
    public final int j0() {
        ax axVar = (ax) this.a;
        return axVar.c - axVar.b;
    }

    @Override // f2a
    public final void k(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            ((yk3) this.a).movePreviewFragment(f);
        }
    }

    @Override // x71
    public final void m(f71 f71Var, o71 o71Var, boolean z) {
        HashSet hashSet;
        int i;
        l71 l71Var = (l71) this.a;
        if (f71Var == null) {
            if (o71Var != null) {
                l71Var.e0.i(o71Var);
                l71Var.N.e();
                l71Var.x0();
                return;
            }
            return;
        }
        if (l71Var.e0.j.size() > 0 || z) {
            p71 p71Var = l71Var.e0;
            HashSet hashSet2 = p71Var.j;
            HashSet hashSet3 = p71Var.l;
            long j = f71Var.a;
            SparseArray sparseArray = f71Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((g71) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        o71 o71Var2 = (o71) obj;
                        if (hashSet2.remove(o71Var2)) {
                            p71Var.k -= o71Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((g71) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        o71 o71Var3 = (o71) obj2;
                        if (hashSet2.add(o71Var3)) {
                            p71Var.k += o71Var3.c;
                        }
                    }
                }
            }
            p71Var.c();
            l71Var.N.e();
            l71Var.x0();
            return;
        }
        if (l71Var.H <= 0 || l71Var.getParentActivity() == null) {
            return;
        }
        f71Var.getClass();
        p71 p71Var2 = new p71(true);
        SparseArray sparseArray2 = f71Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = p71Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((g71) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((g71) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = p71Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((g71) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = p71Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((g71) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = p71Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((g71) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = p71Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((o71) arrayList3.get(i6));
            if (((o71) arrayList3.get(i6)).d == 0) {
                p71Var2.r += ((o71) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                p71Var2.s += ((o71) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((o71) arrayList4.get(i7));
            p71Var2.t += ((o71) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((o71) arrayList5.get(i8));
            p71Var2.u += ((o71) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((o71) arrayList6.get(i9));
            p71Var2.v += ((o71) arrayList6.get(i9)).c;
        }
        p71Var2.m = true;
        p71Var2.n = true;
        p71Var2.o = true;
        p71Var2.p = true;
        p71Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new sa(b2));
        Collections.sort(arrayList4, new sa(b2));
        Collections.sort(arrayList5, new sa(b2));
        Collections.sort(arrayList6, new sa(b2));
        Collections.sort(p71Var2.h, new sa(b2));
        ig3 ig3Var = new ig3(l71Var, f71Var, p71Var2, new t07(l71Var, f71Var, (byte) 11));
        l71Var.a0 = ig3Var;
        l71Var.showDialog(ig3Var);
    }

    @Override // o3a
    public final void n(boolean z, float f) {
        ax axVar = (ax) this.a;
        int round = Math.round(((axVar.c - r6) * f) + axVar.b);
        if (round != wja.V0) {
            wja.V0 = round;
            SharedPreferences.Editor edit = fg7.e1().edit();
            edit.putInt("iv_font_size", wja.V0);
            edit.commit();
            axVar.f.v0[0].getAdapter().E.clear();
            o oVar = axVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                cx cxVar = oVar.v0[i].c;
                ArrayList arrayList = cxVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(cxVar.M);
                Utilities.e.d(cxVar.M, 100L);
            }
            axVar.invalidate();
        }
    }

    @Override // l0a
    public final void o(int i) {
        gl.d3(new od2(this, (byte) 5));
    }

    @Override // ba6
    public final boolean p() {
        return false;
    }

    @Override // ba6
    public final boolean q(float f) {
        return false;
    }

    @Override // upa
    public final void s(boolean z) {
        qm0 qm0Var = ((mt0) this.a).s;
        if (qm0Var != null) {
            qm0Var.a(z, true);
        }
    }

    @Override // ljb
    public final long u(int i) {
        y1f.f(i == 0);
        return 0L;
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        ((u92) this.a).j0(f);
    }

    @Override // ljb
    public final List w(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // vz9
    public final boolean w0(int i, View view) {
        return false;
    }

    @Override // ljb
    public final int y() {
        return 1;
    }

    @Override // c57
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        j22 j22Var = (j22) this.a;
        if (j22Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j22Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                yw3.l(spannableStringBuilder, j22Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            j22Var.j0().setText(spannableStringBuilder);
            j22Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override // ba6
    public final void d() {
    }

    @Override // x71
    public final void dismiss() {
    }

    @Override // vz9
    public final void e() {
    }

    @Override // ek2
    public final void q0() {
    }

    @Override // ba6
    public final void t() {
    }

    @Override // o3a
    public final void x() {
    }

    @Override // g53
    public final void x0() {
    }

    @Override // ek2
    public final void y0() {
    }

    @Override // c57
    public final void E0(String str) {
    }

    @Override // g53
    public final void a0(boolean z) {
    }

    @Override // l0a
    public final void a2(ArrayList arrayList) {
    }

    @Override // ba6
    public final void l(boolean z) {
    }

    @Override // g53
    public final void r0(boolean z) {
    }

    @Override // ek2
    public final void j(float f, float f2) {
    }

    public l25(ao5 ao5Var) {
        x1f.h(ao5Var);
        this.a = ao5Var;
    }

    public l25(am2 am2Var) {
        Charset charset = pu5.a;
        this.a = am2Var;
        am2Var.a = this;
    }

    @Override // ek2
    public final void G1(View view, float f, float f2) {
    }

    @Override // ek2
    public final void i(View view, float f, float f2) {
    }

    @Override // c57
    public final void l0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // ek2
    public final void r(View view, float f, float f2) {
    }

    @Override // c57
    public final void z(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public /* synthetic */ l25(Object obj) {
        this.a = obj;
    }

    public l25(TextView textView) {
        this.a = new h04(textView);
    }
}
