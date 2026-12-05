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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p35 implements m67, h77, m5a, gb6, qra, k81, rlb, uxb, mj1, h67, sa4, i2a, z53, cf6, s1a, c4a, rk2 {
    public static volatile p35 b;
    public static volatile p35 d;
    public final Object a;
    public static final Object c = new Object();
    public static final mod e = new mod(2);

    public p35(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                fne fneVar = fne.c;
                wyd wydVar = new wyd(new hle[]{yrf.h, e});
                Charset charset = fge.a;
                this.a = wydVar;
                break;
            case 23:
                this.a = new ct8(dy4.l, (byte) 6);
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static p35 N() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new p35((byte) 1);
                }
            }
        }
        p35 p35Var = d;
        n4f.h(p35Var);
        return p35Var;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        ((ha2) this.a).j0(f);
    }

    @Override // m67
    public final boolean B(o67 o67Var, MenuItem menuItem) {
        f9 f9Var = ((ActionMenuView) this.a).Q;
        if (f9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((e59) f9Var).b).a0.c).iterator();
        while (it.hasNext()) {
            if (((et4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // c4a
    public final void C(mh3 mh3Var) {
        ((rl3) this.a).c5(mh3Var);
    }

    @Override // mj1
    public final void D(boolean z) {
        ((ovc) this.a).setLanguagePillHidden(z);
    }

    @Override // i2a
    public final boolean D1(int i) {
        return true;
    }

    @Override // gb6
    public final void E() {
        ((jd0) this.a).a.invalidate();
    }

    @Override // i2a
    public final lm6 E0() {
        return null;
    }

    @Override // mj1
    public final void F(RectF rectF) {
        rectF.set(((ovc) this.a).T);
    }

    @Override // k81
    public final void G() {
        y71 y71Var = (y71) this.a;
        c81 c81Var = y71Var.e0;
        if (c81Var == null || c81Var.j.size() <= 0) {
            return;
        }
        y71Var.e0.d();
        k71 k71Var = y71Var.N;
        if (k71Var != null) {
            k71Var.f(false);
            y71Var.N.e();
        }
    }

    @Override // mj1
    public final View H() {
        return (ovc) this.a;
    }

    @Override // rk2
    public final void I(float f, float f2) {
        zo5 zo5Var;
        zo5Var = ((e) ((kl3) this.a).y0).parentLayout;
        ((ActionBarLayout) zo5Var).p();
    }

    @Override // sa4
    public final void J(float f, int i) {
        ha2 ha2Var = (ha2) this.a;
        ha2Var.c.setLayerType(0, null);
        if (f == 0.0f && !ha2Var.P) {
            ha2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ha2Var.F.setFocusableInTouchMode(false);
            }
        }
        rt7.e().k(rt7.m1, 512);
    }

    @Override // uxb
    public final void K(boolean z) {
        hvb hvbVar;
        hvb hvbVar2;
        xi1 xi1Var = (xi1) this.a;
        hvbVar = ((e) xi1Var).resourceProvider;
        if (hvbVar instanceof wi1) {
            hvbVar2 = ((e) xi1Var).resourceProvider;
            xi1 xi1Var2 = ((wi1) hvbVar2).a;
            xi1Var2.K = !xi1Var2.K;
            xi1Var2.k1();
            xi1Var2.g1(false);
        }
        xi1Var.b1(b(), false);
        xi1Var.g1(false);
    }

    @Override // h77
    public final boolean L(o67 o67Var) {
        Window.Callback callback;
        op opVar = (op) this.a;
        if (o67Var != o67Var.k() || !opVar.P || (callback = opVar.f.getCallback()) == null || opVar.a0) {
            return true;
        }
        callback.onMenuOpened(rt7.s1, o67Var);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:
    
        throw nr4.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ub3 M(bl4 bl4Var) {
        gl7 gl7Var;
        t64 t64Var;
        int i;
        int f;
        int f2;
        nlc D = bl4Var.D();
        t64 t64Var2 = bl4Var.C().a;
        or4 C = bl4Var.C();
        nlc D2 = bl4Var.D();
        int i2 = xq8.G(8)[C.b];
        qk0 qk0Var = (qk0) bl4Var.b;
        int i3 = qk0Var.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (zt2.a(i2, i5, i6)) {
                    qk0Var.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = D2.a << 2;
        int i9 = i8 + 17;
        int i10 = D2.d;
        qk0 qk0Var2 = new qk0(i9, i9);
        qk0Var2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        qk0Var2.d(i11, 0, 8, 9);
        qk0Var2.d(0, i11, 9, 8);
        int[] iArr = D2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    qk0Var2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        qk0Var2.d(6, 9, 1, i8);
        qk0Var2.d(9, 6, i8, 1);
        if (D2.a > 6) {
            int i19 = i8 + 6;
            qk0Var2.d(i19, 0, 3, 6);
            qk0Var2.d(0, i19, 6, 3);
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
                    if (!qk0Var2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (qk0Var.b(i30, i26)) {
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
            throw nr4.a();
        }
        if (i10 != D.d) {
            ab8.i();
            return null;
        }
        dj0 dj0Var = D.c[t64Var2.ordinal()];
        mlc[] mlcVarArr = (mlc[]) dj0Var.b;
        byte b2 = dj0Var.a;
        int i32 = 0;
        for (mlc mlcVar : mlcVarArr) {
            i32 += mlcVar.a;
        }
        dj0[] dj0VarArr = new dj0[i32];
        int i33 = 0;
        for (mlc mlcVar2 : mlcVarArr) {
            int i34 = 0;
            while (i34 < mlcVar2.a) {
                byte b3 = mlcVar2.b;
                dj0VarArr[i33] = new dj0(b3, new byte[b2 + b3]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) dj0VarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) dj0VarArr[i35].b).length != length2) {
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
                ((byte[]) dj0VarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) dj0VarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) dj0VarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) dj0VarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += dj0VarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            dj0 dj0Var2 = dj0VarArr[i48];
            byte[] bArr3 = (byte[]) dj0Var2.b;
            byte b4 = dj0Var2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try {
                int p2 = ((ct8) this.a).p2(iArr2, bArr3.length - b4);
                for (int i51 = 0; i51 < b4; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += p2;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b4) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (af9 unused) {
                ki2 ki2Var = ki2.c;
                if (sb9.a) {
                    throw new ki2();
                }
                throw ki2.c;
            }
        }
        rk0 rk0Var = new rk0(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        kl1 kl1Var = null;
        while (true) {
            try {
                int d2 = rk0Var.d();
                gl7 gl7Var2 = gl7.c;
                if (d2 < 4 || (f2 = rk0Var.f(4)) == 0) {
                    gl7Var = gl7Var2;
                } else if (f2 == 1) {
                    gl7Var = gl7.d;
                } else if (f2 == 2) {
                    gl7Var = gl7.e;
                } else if (f2 == 3) {
                    gl7Var = gl7.f;
                } else if (f2 == 4) {
                    gl7Var = gl7.h;
                } else if (f2 == 5) {
                    gl7Var = gl7.s;
                } else if (f2 == 7) {
                    gl7Var = gl7.n;
                } else if (f2 == 8) {
                    gl7Var = gl7.r;
                } else if (f2 == 9) {
                    gl7Var = gl7.w;
                } else {
                    if (f2 != 13) {
                        throw new IllegalArgumentException();
                    }
                    gl7Var = gl7.x;
                }
                int ordinal = gl7Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        t64Var = t64Var2;
                        i = 1;
                        if (rk0Var.d() < 16) {
                            throw nr4.a();
                        }
                        i54 = rk0Var.f(8);
                        i55 = rk0Var.f(8);
                    } else if (ordinal == 5) {
                        t64Var = t64Var2;
                        i = 1;
                        int f3 = rk0Var.f(8);
                        if ((f3 & 128) == 0) {
                            f = f3 & rt7.K1;
                        } else if ((f3 & rt7.V2) == 128) {
                            f = ((f3 & 63) << 8) | rk0Var.f(8);
                        } else {
                            if ((f3 & rt7.A3) != 192) {
                                throw nr4.a();
                            }
                            f = ((f3 & 31) << 16) | rk0Var.f(16);
                        }
                        HashMap hashMap = kl1.c;
                        if (f < 0 || f >= 900) {
                            break;
                        }
                        kl1Var = (kl1) kl1.c.get(Integer.valueOf(f));
                        if (kl1Var == null) {
                            throw nr4.a();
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
                        int f4 = rk0Var.f(gl7Var.a(D));
                        int ordinal2 = gl7Var.ordinal();
                        t64Var = t64Var2;
                        if (ordinal2 == 1) {
                            et7.e(rk0Var, sb, f4);
                        } else if (ordinal2 == 2) {
                            et7.a(rk0Var, sb, f4, z3);
                        } else if (ordinal2 == 4) {
                            et7.b(rk0Var, sb, f4, kl1Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw nr4.a();
                            }
                            et7.d(rk0Var, sb, f4);
                        }
                    } else {
                        t64Var = t64Var2;
                        int f5 = rk0Var.f(4);
                        int f6 = rk0Var.f(gl7Var.a(D));
                        i = 1;
                        if (f5 == 1) {
                            et7.c(rk0Var, sb, f6);
                        }
                    }
                    if (gl7Var != gl7Var2) {
                        ub3 ub3Var = new ub3(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, t64Var.toString(), i54, i55, kl1Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        ub3Var.d = Integer.valueOf(i47);
                        return ub3Var;
                    }
                    t64Var2 = t64Var;
                } else {
                    t64Var = t64Var2;
                }
                i = 1;
                if (gl7Var != gl7Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw nr4.a();
            }
        }
    }

    @Override // z53
    public final void O() {
        ((k53) this.a).d.invalidate();
    }

    public final Set P() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final void Q(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof eif) || !concurrentHashMap.containsKey(serviceConnection)) {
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

    public final void R(int i, Object obj, w0a w0aVar) {
        om2 om2Var = (om2) this.a;
        om2Var.A(i, 3);
        w0aVar.i((p3) obj, om2Var.a);
        om2Var.A(i, 4);
    }

    @Override // m67
    public final void R1(o67 o67Var) {
        ct8 ct8Var = ((ActionMenuView) this.a).L;
        if (ct8Var != null) {
            ct8Var.R1(o67Var);
        }
    }

    public final boolean S(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((obd.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof eif) {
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

    @Override // rk2
    public final boolean W0(float f, float f2) {
        return ((kl3) this.a).y0.isInPreviewMode();
    }

    @Override // h67
    public final Paint.FontMetricsInt X() {
        return ((w22) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // rk2
    public final boolean Y0(View view, float f, float f2) {
        return false;
    }

    @Override // rk2
    public final boolean Z1() {
        return false;
    }

    @Override // s1a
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

    @Override // uxb
    public final boolean b() {
        hvb hvbVar;
        hvb hvbVar2;
        xi1 xi1Var = (xi1) this.a;
        hvbVar = ((e) xi1Var).resourceProvider;
        if (hvbVar == null) {
            return lvb.I.o();
        }
        hvbVar2 = ((e) xi1Var).resourceProvider;
        return hvbVar2.b();
    }

    @Override // qra
    public final float b0() {
        nu5 nu5Var;
        nu5Var = ((e) ((zt0) this.a)).mSystemInsets;
        return a10.d(9.66f, dh0.h(nu5Var.b), 0);
    }

    @Override // s1a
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

    @Override // i2a
    public final lm6 c1() {
        return null;
    }

    @Override // k81
    public final void clear() {
        ((y71) this.a).i0();
    }

    @Override // rk2
    public final boolean e0() {
        return true;
    }

    @Override // h77
    public final void f(o67 o67Var, boolean z) {
        np npVar;
        op opVar = (op) this.a;
        o67 k = o67Var.k();
        int i = 0;
        boolean z2 = k != o67Var;
        if (z2) {
            o67Var = k;
        }
        np[] npVarArr = opVar.V;
        int length = npVarArr != null ? npVarArr.length : 0;
        while (true) {
            if (i < length) {
                npVar = npVarArr[i];
                if (npVar != null && npVar.h == o67Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                npVar = null;
                break;
            }
        }
        if (npVar != null) {
            if (!z2) {
                opVar.h(npVar, z);
            } else {
                opVar.f(npVar.a, npVar, k);
                opVar.h(npVar, true);
            }
        }
    }

    @Override // c4a
    public final void finish() {
        Point point = pl.q;
        if (point.x > point.y) {
            ((rl3) this.a).finishPreviewFragment();
        }
    }

    @Override // cf6
    public final void g() {
        h83 h83Var = (h83) this.a;
        h83Var.F.g();
        IOException iOException = h83Var.H;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // qra
    public final int g0() {
        nu5 nu5Var;
        nu5Var = ((e) ((zt0) this.a)).mSystemInsets;
        return nu5Var.d;
    }

    @Override // m5a
    public final CharSequence getContentDescription() {
        ox oxVar = (ox) this.a;
        return String.valueOf(Math.round((oxVar.a.getProgress() * (oxVar.c - r0)) + oxVar.b));
    }

    @Override // rk2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // rlb
    public final int h(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // k81
    public final void i(s71 s71Var, b81 b81Var, boolean z) {
        HashSet hashSet;
        int i;
        y71 y71Var = (y71) this.a;
        if (s71Var == null) {
            if (b81Var != null) {
                y71Var.e0.i(b81Var);
                y71Var.N.e();
                y71Var.x0();
                return;
            }
            return;
        }
        if (y71Var.e0.j.size() > 0 || z) {
            c81 c81Var = y71Var.e0;
            HashSet hashSet2 = c81Var.j;
            HashSet hashSet3 = c81Var.l;
            long j = s71Var.a;
            SparseArray sparseArray = s71Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((t71) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        b81 b81Var2 = (b81) obj;
                        if (hashSet2.remove(b81Var2)) {
                            c81Var.k -= b81Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((t71) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        b81 b81Var3 = (b81) obj2;
                        if (hashSet2.add(b81Var3)) {
                            c81Var.k += b81Var3.c;
                        }
                    }
                }
            }
            c81Var.c();
            y71Var.N.e();
            y71Var.x0();
            return;
        }
        if (y71Var.H <= 0 || y71Var.getParentActivity() == null) {
            return;
        }
        s71Var.getClass();
        c81 c81Var2 = new c81(true);
        SparseArray sparseArray2 = s71Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = c81Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((t71) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((t71) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = c81Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((t71) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = c81Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((t71) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = c81Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((t71) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = c81Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((b81) arrayList3.get(i6));
            if (((b81) arrayList3.get(i6)).d == 0) {
                c81Var2.r += ((b81) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                c81Var2.s += ((b81) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((b81) arrayList4.get(i7));
            c81Var2.t += ((b81) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((b81) arrayList5.get(i8));
            c81Var2.u += ((b81) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((b81) arrayList6.get(i9));
            c81Var2.v += ((b81) arrayList6.get(i9)).c;
        }
        c81Var2.m = true;
        c81Var2.n = true;
        c81Var2.o = true;
        c81Var2.p = true;
        c81Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new ta(b2));
        Collections.sort(arrayList4, new ta(b2));
        Collections.sort(arrayList5, new ta(b2));
        Collections.sort(arrayList6, new ta(b2));
        Collections.sort(c81Var2.h, new ta(b2));
        bh3 bh3Var = new bh3(y71Var, s71Var, c81Var2, new y17(y71Var, s71Var, (byte) 11));
        y71Var.a0 = bh3Var;
        y71Var.showDialog(bh3Var);
    }

    @Override // m5a
    public final int i0() {
        ox oxVar = (ox) this.a;
        return oxVar.c - oxVar.b;
    }

    @Override // rlb
    public final long k(int i) {
        q4f.f(i == 0);
        return 0L;
    }

    @Override // m5a
    public final void n(boolean z, float f) {
        ox oxVar = (ox) this.a;
        int round = Math.round(((oxVar.c - r6) * f) + oxVar.b);
        if (round != tla.U0) {
            tla.U0 = round;
            SharedPreferences.Editor edit = kh7.e1().edit();
            edit.putInt("iv_font_size", tla.U0);
            edit.commit();
            oxVar.f.v0[0].getAdapter().E.clear();
            o oVar = oxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                qx qxVar = oVar.v0[i].c;
                ArrayList arrayList = qxVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(qxVar.M);
                Utilities.e.c(qxVar.M, 100L);
            }
            oxVar.invalidate();
        }
    }

    @Override // i2a
    public final void o(int i) {
        pl.e3(new be2(this, (byte) 5));
    }

    @Override // rlb
    public final List p(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // gb6
    public final boolean q() {
        return false;
    }

    @Override // gb6
    public final boolean r(float f) {
        return false;
    }

    @Override // qra
    public final void t(boolean z) {
        dn0 dn0Var = ((zt0) this.a).s;
        if (dn0Var != null) {
            dn0Var.a(z, true);
        }
    }

    @Override // c4a
    public final void v(float f) {
        Point point = pl.q;
        if (point.x > point.y) {
            ((rl3) this.a).movePreviewFragment(f);
        }
    }

    @Override // s1a
    public final boolean x0(int i, View view) {
        return false;
    }

    @Override // rlb
    public final int y() {
        return 1;
    }

    @Override // h67
    public final void y0(int i, int i2, CharSequence charSequence, boolean z) {
        w22 w22Var = (w22) this.a;
        if (w22Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w22Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                ux3.l(spannableStringBuilder, w22Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            w22Var.j0().setText(spannableStringBuilder);
            w22Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    @Override // uxb
    public final boolean z() {
        return false;
    }

    @Override // gb6
    public final void d() {
    }

    @Override // k81
    public final void dismiss() {
    }

    @Override // s1a
    public final void e() {
    }

    @Override // rk2
    public final void p0() {
    }

    @Override // gb6
    public final void u() {
    }

    @Override // z53
    public final void v0() {
    }

    @Override // rk2
    public final void w0() {
    }

    @Override // m5a
    public final void x() {
    }

    @Override // h67
    public final void F0(String str) {
    }

    @Override // i2a
    public final void Y1(ArrayList arrayList) {
    }

    @Override // z53
    public final void Z(boolean z) {
    }

    @Override // gb6
    public final void l(boolean z) {
    }

    @Override // z53
    public final void q0(boolean z) {
    }

    @Override // rk2
    public final void m(float f, float f2) {
    }

    public p35(dp5 dp5Var) {
        n4f.h(dp5Var);
        this.a = dp5Var;
    }

    public p35(om2 om2Var) {
        Charset charset = tv5.a;
        this.a = om2Var;
        om2Var.a = this;
    }

    @Override // rk2
    public final void E1(View view, float f, float f2) {
    }

    @Override // rk2
    public final void j(View view, float f, float f2) {
    }

    @Override // h67
    public final void k0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // rk2
    public final void s(View view, float f, float f2) {
    }

    @Override // h67
    public final void w(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public /* synthetic */ p35(Object obj) {
        this.a = obj;
    }

    public p35(TextView textView) {
        this.a = new d14(textView);
    }
}
