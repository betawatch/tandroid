// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.o;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class d65 implements n97, ia7, p9a, im0, yva, v81, c3c, uj1, i97, isc, uk4, SuccessContinuation, jq4, eq3, mua {
    public static volatile d65 b;
    public static volatile d65 d;
    public Object a;
    public static final Object c = new Object();
    public static final rud e = new rud(2);

    public d65(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                lte lteVar = lte.c;
                yfe yfeVar = new yfe(new nre[]{eyf.h, e});
                Charset charset = lme.a;
                this.a = yfeVar;
                break;
            case 18:
                this.a = new LinkedHashMap();
                break;
            case 27:
                this.a = new kp6();
                break;
            case 28:
                this.a = new HashMap();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static d65 w() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new d65((byte) 1);
                }
            }
        }
        d65 d65Var = d;
        saf.h(d65Var);
        return d65Var;
    }

    public final float B(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        d65 d65Var;
        int i13;
        int i14 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i15 = 2;
        int i16 = (-abs) / 2;
        int i17 = i5 < i7 ? 1 : -1;
        int i18 = i6 < i8 ? 1 : -1;
        int i19 = i7 + i17;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i9 = i15;
                break;
            }
            if (z) {
                i11 = i20;
                i10 = i21;
            } else {
                i10 = i20;
                i11 = i21;
            }
            boolean z2 = z;
            if (i22 == i14) {
                i12 = i14;
                i13 = abs;
                d65Var = this;
            } else {
                i12 = 0;
                d65Var = this;
                i13 = abs;
            }
            if (i12 == ((al0) d65Var.a).b(i10, i11)) {
                if (i22 == 2) {
                    return t7f.b(i20, i21, i5, i6);
                }
                i22++;
            }
            i16 += abs2;
            if (i16 > 0) {
                if (i21 == i8) {
                    i9 = 2;
                    break;
                }
                i21 += i18;
                i16 -= i13;
            }
            i20 += i17;
            abs = i13;
            z = z2;
            i14 = 1;
            i15 = 2;
        }
        if (i22 == i9) {
            return t7f.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float C(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        al0 al0Var = (al0) this.a;
        float B = B(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = al0Var.a;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = al0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (B(i, i2, (int) (((i5 - i) * f2) + i), i6) + B) - 1.0f;
    }

    @Override // n97
    public final boolean D(p97 p97Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).Q;
        if (h9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((k59) h9Var).b).a0.d).iterator();
        while (it.hasNext()) {
            if (((au4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // i97
    public final void E(int i, int i2, CharSequence charSequence, boolean z) {
        u22 u22Var = (u22) this.a;
        if (u22Var.i0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u22Var.i0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                sy3.l(spannableStringBuilder, u22Var.i0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            u22Var.i0().setText(spannableStringBuilder);
            u22Var.i0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    public final void F(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof kof) || !concurrentHashMap.containsKey(serviceConnection)) {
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

    @Override // uj1
    public final void G(boolean z) {
        ((t1d) this.a).setLanguagePillHidden(z);
    }

    public final boolean H(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((vhd.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof kof) {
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

    @Override // im0
    public final int H0() {
        return 0;
    }

    @Override // yva
    public final float L() {
        hx5 hx5Var;
        hx5Var = ((e) ((fu0) this.a)).mSystemInsets;
        return o40.d(9.66f, oh0.h(hx5Var.b), 0);
    }

    @Override // uj1
    public final void M(RectF rectF) {
        rectF.set(((t1d) this.a).T);
    }

    @Override // yva
    public final int N() {
        hx5 hx5Var;
        hx5Var = ((e) ((fu0) this.a)).mSystemInsets;
        return hx5Var.d;
    }

    @Override // im0
    public final int P0() {
        xc0 xc0Var = (xc0) this.a;
        vm0 vm0Var = xc0Var.b0;
        return fp2.f(xc0Var.c0, 352321535, vm0Var.a(vm0Var.d));
    }

    @Override // im0
    public final int P1() {
        xc0 xc0Var = (xc0) this.a;
        vm0 vm0Var = xc0Var.b0;
        return p0c.p1(xc0Var.c0, vm0Var.a(vm0Var.b));
    }

    @Override // im0
    public final float S0() {
        return -1.0f;
    }

    @Override // im0
    public final float T0() {
        return -1.0f;
    }

    @Override // uj1
    public final View U() {
        return (t1d) this.a;
    }

    @Override // c3c
    public final boolean a() {
        k0c k0cVar;
        k0c k0cVar2;
        fj1 fj1Var = (fj1) this.a;
        k0cVar = ((e) fj1Var).resourceProvider;
        if (k0cVar == null) {
            return p0c.I.o();
        }
        k0cVar2 = ((e) fj1Var).resourceProvider;
        return k0cVar2.a();
    }

    @Override // uk4
    public final boolean b(nk4 nk4Var) {
        return false;
    }

    @Override // v81
    public final void clear() {
        ((i81) this.a).i0();
    }

    @Override // v81
    public final void d(c81 c81Var, l81 l81Var, boolean z) {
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
        boolean z2 = false;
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
        Collections.sort(arrayList3, new wa(b2));
        Collections.sort(arrayList4, new wa(b2));
        Collections.sort(arrayList5, new wa(b2));
        Collections.sort(arrayList6, new wa(b2));
        Collections.sort(m81Var2.h, new wa(b2));
        wh3 wh3Var = new wh3(i81Var, c81Var, m81Var2, new vj2(i81Var, c81Var, z2, (byte) 12));
        i81Var.a0 = wh3Var;
        i81Var.showDialog(wh3Var);
    }

    @Override // n97
    public final void d2(p97 p97Var) {
        hm8 hm8Var = ((ActionMenuView) this.a).L;
        if (hm8Var != null) {
            hm8Var.d2(p97Var);
        }
    }

    @Override // jq4
    public final Object e(kq4 kq4Var, nz2 nz2Var) {
        Object e2 = ((fn4) this.a).e(new pa3(kq4Var, (byte) 0), nz2Var);
        return e2 == j03.a ? e2 : emc.a;
    }

    @Override // ia7
    public final void g(p97 p97Var, boolean z) {
        aq aqVar;
        bq bqVar = (bq) this.a;
        p97 k = p97Var.k();
        int i = 0;
        boolean z2 = k != p97Var;
        if (z2) {
            p97Var = k;
        }
        aq[] aqVarArr = bqVar.V;
        int length = aqVarArr != null ? aqVarArr.length : 0;
        while (true) {
            if (i < length) {
                aqVar = aqVarArr[i];
                if (aqVar != null && aqVar.h == p97Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                aqVar = null;
                break;
            }
        }
        if (aqVar != null) {
            if (!z2) {
                bqVar.h(aqVar, z);
            } else {
                bqVar.f(aqVar.a, aqVar, k);
                bqVar.h(aqVar, true);
            }
        }
    }

    @Override // ia7
    public final boolean g0(p97 p97Var) {
        Window.Callback callback;
        bq bqVar = (bq) this.a;
        if (p97Var != p97Var.k() || !bqVar.P || (callback = bqVar.f.getCallback()) == null || bqVar.a0) {
            return true;
        }
        callback.onMenuOpened(xw7.s1, p97Var);
        return true;
    }

    @Override // p9a
    public final CharSequence getContentDescription() {
        yx yxVar = (yx) this.a;
        return String.valueOf(Math.round((yxVar.a.getProgress() * (yxVar.c - r0)) + yxVar.b));
    }

    @Override // uk4
    public final void h(fc7 fc7Var) {
        gr2 gr2Var = (gr2) this.a;
        gr2Var.p1.presentFragment(i8a.M(gr2Var.a, fc7Var));
        gr2Var.dismiss();
    }

    @Override // c3c
    public final boolean i() {
        return false;
    }

    @Override // isc
    public final void invalidate() {
        ((yd2) ((od2) this.a).b).invalidate();
    }

    @Override // im0
    public final int j() {
        xc0 xc0Var = (xc0) this.a;
        vm0 vm0Var = xc0Var.b0;
        return p0c.p1(xc0Var.c0, vm0Var.a(vm0Var.e));
    }

    @Override // p9a
    public final void l(boolean z, float f) {
        yx yxVar = (yx) this.a;
        int round = Math.round(((yxVar.c - r6) * f) + yxVar.b);
        if (round != hqa.W0) {
            hqa.W0 = round;
            SharedPreferences.Editor edit = pk7.e1().edit();
            edit.putInt("iv_font_size", hqa.W0);
            edit.commit();
            yxVar.f.v0[0].getAdapter().E.clear();
            o oVar = yxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                ay ayVar = oVar.v0[i].c;
                ArrayList arrayList = ayVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(ayVar.M);
                Utilities.e.c(ayVar.M, 100L);
            }
            yxVar.invalidate();
        }
    }

    @Override // uk4
    public final boolean m() {
        return false;
    }

    @Override // p9a
    public final int m0() {
        yx yxVar = (yx) this.a;
        return yxVar.c - yxVar.b;
    }

    @Override // c3c
    public final void n(boolean z) {
        k0c k0cVar;
        k0c k0cVar2;
        fj1 fj1Var = (fj1) this.a;
        k0cVar = ((e) fj1Var).resourceProvider;
        if (k0cVar instanceof ej1) {
            k0cVar2 = ((e) fj1Var).resourceProvider;
            fj1 fj1Var2 = ((ej1) k0cVar2).a;
            fj1Var2.K = !fj1Var2.K;
            fj1Var2.l1();
            fj1Var2.h1(false);
        }
        fj1Var.c1(a(), false);
        fj1Var.h1(false);
    }

    @Override // yva
    public final void o(boolean z) {
        mn0 mn0Var = ((fu0) this.a).s;
        if (mn0Var != null) {
            mn0Var.a(z, true);
        }
    }

    public final void p(ck2 ck2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = ck2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(ck2Var.e[0]), ck2Var);
    }

    @Override // i97
    public final Paint.FontMetricsInt r() {
        return ((u22) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // im0
    public final int r0() {
        xc0 xc0Var = (xc0) this.a;
        vm0 vm0Var = xc0Var.b0;
        return fp2.f(xc0Var.c0, 553648127, vm0Var.a(vm0Var.c));
    }

    @Override // v81
    public final void s() {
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

    public final float t(ql4 ql4Var, ql4 ql4Var2) {
        int i = (int) ql4Var.a;
        int i2 = (int) ql4Var.b;
        int i3 = (int) ql4Var2.a;
        int i4 = (int) ql4Var2.b;
        float C = C(i, i2, i3, i4);
        float C2 = C((int) ql4Var2.a, i4, (int) ql4Var.a, i2);
        return Float.isNaN(C) ? C2 / 7.0f : Float.isNaN(C2) ? C / 7.0f : (C + C2) / 14.0f;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        nma nmaVar = (nma) obj;
        l13 l13Var = ((j13) this.a).e;
        if (nmaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        g13 g13Var = l13.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{l13Var.h(), l13Var.m.h((w23) l13Var.e.b, null)});
    }

    public final fk u(float f, float f2, int i, int i2) {
        fk b2;
        fk b3;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        al0 al0Var = (al0) this.a;
        int min = Math.min(al0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw gw7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(al0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw gw7.a();
        }
        al0 al0Var2 = (al0) this.a;
        gk gkVar = new gk(al0Var2, max, max2, min, min2, f);
        int i4 = gkVar.e;
        int i5 = gkVar.c;
        int i6 = i4 + i5;
        int i7 = gkVar.f;
        int i8 = (i7 / 2) + gkVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !al0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!al0Var2.b(i11, i10)) {
                    if (i12 == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i12 != 2) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (gkVar.a(iArr) && (b3 = gkVar.b(i10, i11, iArr)) != null) {
                        return b3;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (gkVar.a(iArr) && (b2 = gkVar.b(i10, i6, iArr)) != null) {
                return b2;
            }
        }
        ArrayList arrayList = gkVar.b;
        if (arrayList.isEmpty()) {
            throw gw7.a();
        }
        return (fk) arrayList.get(0);
    }

    public final SparseIntArray v(long j) {
        return (SparseIntArray) ((kp6) this.a).f(j);
    }

    public final Set x() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    @Override // im0
    public final float x1() {
        return 0.0f;
    }

    public final ck2 y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ck2 ck2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(ck2Var.b);
            arrayList2.add(ck2Var.c);
            arrayList3.add(ck2Var.d);
            arrayList4.add(ck2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        vaf.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new ck2(iArr3, m7f.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), m7f.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), m7f.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // im0
    public final int y1() {
        return 0;
    }

    @Override // p9a
    public final void A() {
    }

    @Override // uk4
    public final void c() {
    }

    @Override // v81
    public final void dismiss() {
    }

    @Override // i97
    public final void I(String str) {
    }

    @Override // uk4
    public final void f(fc7 fc7Var, View view, int i) {
    }

    @Override // i97
    public final void k(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override // i97
    public final void z(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    public /* synthetic */ d65(Object obj) {
        this.a = obj;
    }
}
