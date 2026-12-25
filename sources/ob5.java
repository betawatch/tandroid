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
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ob5 implements ze7, uf7, cga, zn0, p2b, na1, kxb, q9c, ol1, ue7, gzc, up4, SuccessContinuation, gv4, n68 {
    public static volatile ob5 b;
    public static volatile ob5 d;
    public Object a;
    public static final Object c = new Object();
    public static final rud e = new rud(3);

    public ob5(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                o1f o1fVar = o1f.c;
                mkd mkdVar = new mkd((Object) new qze[]{xr5.e, e}, (byte) 10);
                Charset charset = oue.a;
                this.a = mkdVar;
                break;
            case 19:
                this.a = new LinkedHashMap();
                break;
            case 28:
                this.a = new jv6();
                break;
            case 29:
                this.a = new HashMap();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static ob5 y() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new ob5((byte) 1);
                }
            }
        }
        ob5 ob5Var = d;
        rjf.h(ob5Var);
        return ob5Var;
    }

    @Override // na1
    public final void A() {
        ba1 ba1Var = (ba1) this.a;
        fa1 fa1Var = ba1Var.h0;
        if (fa1Var == null || fa1Var.j.size() <= 0) {
            return;
        }
        ba1Var.h0.d();
        m91 m91Var = ba1Var.Q;
        if (m91Var != null) {
            m91Var.f(false);
            ba1Var.Q.e();
        }
    }

    @Override // zn0
    public final int A1() {
        ie0 ie0Var = (ie0) this.a;
        mo0 mo0Var = ie0Var.e0;
        return d7c.q1(ie0Var.f0, mo0Var.a(mo0Var.b));
    }

    public final Set B() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final gm2 C() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (gm2 gm2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(gm2Var.b);
            arrayList2.add(gm2Var.c);
            arrayList3.add(gm2Var.d);
            arrayList4.add(gm2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        tjf.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new gm2(iArr3, bgf.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), bgf.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), bgf.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // ol1
    public final void D(boolean z) {
        ((x9d) this.a).setLanguagePillHidden(z);
    }

    @Override // ue7
    public final Paint.FontMetricsInt E() {
        return ((y42) this.a).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // zn0
    public final int E0() {
        ie0 ie0Var = (ie0) this.a;
        mo0 mo0Var = ie0Var.e0;
        return mr2.f(ie0Var.f0, 352321535, mo0Var.a(mo0Var.d));
    }

    public final void F(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof mwf) || !concurrentHashMap.containsKey(serviceConnection)) {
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

    public final boolean G(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((cqd.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof mwf) {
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

    @Override // ol1
    public final void H(RectF rectF) {
        rectF.set(((x9d) this.a).W);
    }

    @Override // zn0
    public final float I0() {
        return -1.0f;
    }

    @Override // zn0
    public final float J0() {
        return -1.0f;
    }

    @Override // p2b
    public final float N() {
        x26 x26Var;
        x26Var = ((e) ((vv0) this.a)).mSystemInsets;
        return y50.d(9.66f, zi0.h(x26Var.b), 0);
    }

    @Override // ol1
    public final View O() {
        return (x9d) this.a;
    }

    @Override // uf7
    public final boolean P(bf7 bf7Var) {
        Window.Callback callback;
        cr crVar = (cr) this.a;
        if (bf7Var != bf7Var.k() || !crVar.S || (callback = crVar.f.getCallback()) == null || crVar.d0) {
            return true;
        }
        callback.onMenuOpened(v28.s1, bf7Var);
        return true;
    }

    @Override // ze7
    public final void P1(bf7 bf7Var) {
        dv8 dv8Var = ((ActionMenuView) this.a).O;
        if (dv8Var != null) {
            dv8Var.P1(bf7Var);
        }
    }

    @Override // p2b
    public final int R() {
        x26 x26Var;
        x26Var = ((e) ((vv0) this.a)).mSystemInsets;
        return x26Var.d;
    }

    @Override // ue7
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        y42 y42Var = (y42) this.a;
        if (y42Var.i0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y42Var.i0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                s24.l(spannableStringBuilder, y42Var.i0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            y42Var.i0().setText(spannableStringBuilder);
            y42Var.i0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override // q9c
    public final boolean a() {
        z6c z6cVar;
        z6c z6cVar2;
        yk1 yk1Var = (yk1) this.a;
        z6cVar = ((e) yk1Var).resourceProvider;
        if (z6cVar == null) {
            return d7c.I.o();
        }
        z6cVar2 = ((e) yk1Var).resourceProvider;
        return z6cVar2.a();
    }

    @Override // up4
    public final boolean b(mp4 mp4Var) {
        return false;
    }

    @Override // na1
    public final void clear() {
        ((ba1) this.a).p0();
    }

    @Override // kxb
    public final int d(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // gv4
    public final Object e(hv4 hv4Var, v13 v13Var) {
        Object e2 = ((yi4) this.a).e(new cd3(hv4Var, (byte) 0), v13Var);
        return e2 == r23.a ? e2 : etc.a;
    }

    @Override // cga
    public final int e0() {
        bz bzVar = (bz) this.a;
        return bzVar.c - bzVar.b;
    }

    @Override // uf7
    public final void f(bf7 bf7Var, boolean z) {
        br brVar;
        cr crVar = (cr) this.a;
        bf7 k = bf7Var.k();
        int i = 0;
        boolean z2 = k != bf7Var;
        if (z2) {
            bf7Var = k;
        }
        br[] brVarArr = crVar.Y;
        int length = brVarArr != null ? brVarArr.length : 0;
        while (true) {
            if (i < length) {
                brVar = brVarArr[i];
                if (brVar != null && brVar.h == bf7Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                brVar = null;
                break;
            }
        }
        if (brVar != null) {
            if (!z2) {
                crVar.h(brVar, z);
            } else {
                crVar.f(brVar.a, brVar, k);
                crVar.h(brVar, true);
            }
        }
    }

    @Override // cga
    public final CharSequence getContentDescription() {
        bz bzVar = (bz) this.a;
        return String.valueOf(Math.round((bzVar.a.getProgress() * (bzVar.c - r0)) + bzVar.b));
    }

    @Override // na1
    public final void h(u91 u91Var, ea1 ea1Var, boolean z) {
        HashSet hashSet;
        int i;
        ba1 ba1Var = (ba1) this.a;
        if (u91Var == null) {
            if (ea1Var != null) {
                ba1Var.h0.i(ea1Var);
                ba1Var.Q.e();
                ba1Var.F0();
                return;
            }
            return;
        }
        boolean z2 = false;
        if (ba1Var.h0.j.size() > 0 || z) {
            fa1 fa1Var = ba1Var.h0;
            HashSet hashSet2 = fa1Var.j;
            HashSet hashSet3 = fa1Var.l;
            long j = u91Var.a;
            SparseArray sparseArray = u91Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((v91) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ea1 ea1Var2 = (ea1) obj;
                        if (hashSet2.remove(ea1Var2)) {
                            fa1Var.k -= ea1Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((v91) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        ea1 ea1Var3 = (ea1) obj2;
                        if (hashSet2.add(ea1Var3)) {
                            fa1Var.k += ea1Var3.c;
                        }
                    }
                }
            }
            fa1Var.c();
            ba1Var.Q.e();
            ba1Var.F0();
            return;
        }
        if (ba1Var.K <= 0 || ba1Var.getParentActivity() == null) {
            return;
        }
        u91Var.getClass();
        fa1 fa1Var2 = new fa1(true);
        SparseArray sparseArray2 = u91Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = fa1Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((v91) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((v91) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = fa1Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((v91) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = fa1Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((v91) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = fa1Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((v91) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = fa1Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((ea1) arrayList3.get(i6));
            if (((ea1) arrayList3.get(i6)).d == 0) {
                fa1Var2.r += ((ea1) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                fa1Var2.s += ((ea1) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((ea1) arrayList4.get(i7));
            fa1Var2.t += ((ea1) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((ea1) arrayList5.get(i8));
            fa1Var2.u += ((ea1) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((ea1) arrayList6.get(i9));
            fa1Var2.v += ((ea1) arrayList6.get(i9)).c;
        }
        fa1Var2.m = true;
        fa1Var2.n = true;
        fa1Var2.o = true;
        fa1Var2.p = true;
        fa1Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new wa(b2));
        Collections.sort(arrayList4, new wa(b2));
        Collections.sort(arrayList5, new wa(b2));
        Collections.sort(arrayList6, new wa(b2));
        Collections.sort(fa1Var2.h, new wa(b2));
        pl3 pl3Var = new pl3(ba1Var, u91Var, fa1Var2, new la7(ba1Var, u91Var, z2, (byte) 11));
        ba1Var.d0 = pl3Var;
        ba1Var.showDialog(pl3Var);
    }

    @Override // zn0
    public final int i() {
        ie0 ie0Var = (ie0) this.a;
        mo0 mo0Var = ie0Var.e0;
        return d7c.q1(ie0Var.f0, mo0Var.a(mo0Var.e));
    }

    @Override // gzc
    public final void invalidate() {
        ((dg2) ((uf2) this.a).b).invalidate();
    }

    @Override // kxb
    public final long j(int i) {
        tjf.f(i == 0);
        return 0L;
    }

    @Override // zn0
    public final int j0() {
        ie0 ie0Var = (ie0) this.a;
        mo0 mo0Var = ie0Var.e0;
        return mr2.f(ie0Var.f0, 553648127, mo0Var.a(mo0Var.c));
    }

    @Override // n68
    public final void j1(Object obj) {
        kg6 kg6Var = (kg6) obj;
        fm3 fm3Var = (fm3) this.a;
        if (kg6Var == null || !fm3Var.v0) {
            return;
        }
        hr4.e(fm3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
    }

    @Override // up4
    public final void k(qh7 qh7Var) {
        ot2 ot2Var = (ot2) this.a;
        ot2Var.s1.presentFragment(sea.M(ot2Var.a, qh7Var));
        ot2Var.dismiss();
    }

    @Override // zn0
    public final float k1() {
        return 0.0f;
    }

    @Override // zn0
    public final int l1() {
        return 0;
    }

    @Override // ze7
    public final boolean m(bf7 bf7Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).T;
        if (h9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((ap8) h9Var).b).d0.c).iterator();
        while (it.hasNext()) {
            if (((yy4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // cga
    public final void n(boolean z, float f) {
        bz bzVar = (bz) this.a;
        int round = Math.round(((bzVar.c - r6) * f) + bzVar.b);
        if (round != xwa.V0) {
            xwa.V0 = round;
            SharedPreferences.Editor edit = cq7.g1().edit();
            edit.putInt("iv_font_size", xwa.V0);
            edit.commit();
            bzVar.f.y0[0].getAdapter().H.clear();
            o oVar = bzVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.y0[i].c.f();
                dz dzVar = oVar.y0[i].c;
                ArrayList arrayList = dzVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(dzVar.P);
                Utilities.e.c(dzVar.P, 100L);
            }
            bzVar.invalidate();
        }
    }

    @Override // q9c
    public final boolean o() {
        return false;
    }

    @Override // kxb
    public final List p(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // kxb
    public final int q() {
        return 1;
    }

    @Override // up4
    public final boolean r() {
        return false;
    }

    @Override // p2b
    public final void s(boolean z) {
        ep0 ep0Var = ((vv0) this.a).s;
        if (ep0Var != null) {
            ep0Var.a(z, true);
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        eta etaVar = (eta) obj;
        t33 t33Var = ((r33) this.a).e;
        if (etaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        o33 o33Var = t33.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{t33Var.h(), t33Var.m.h((e53) t33Var.e.b, null)});
    }

    @Override // q9c
    public final void u(boolean z) {
        z6c z6cVar;
        z6c z6cVar2;
        yk1 yk1Var = (yk1) this.a;
        z6cVar = ((e) yk1Var).resourceProvider;
        if (z6cVar instanceof xk1) {
            z6cVar2 = ((e) yk1Var).resourceProvider;
            yk1 yk1Var2 = ((xk1) z6cVar2).a;
            yk1Var2.N = !yk1Var2.N;
            yk1Var2.s1();
            yk1Var2.o1(false);
        }
        yk1Var.j1(a(), false);
        yk1Var.o1(false);
    }

    public final void v(gm2 gm2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = gm2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(gm2Var.e[0]), gm2Var);
    }

    public final SparseIntArray x(long j) {
        return (SparseIntArray) ((jv6) this.a).f(j);
    }

    @Override // zn0
    public final int x0() {
        return 0;
    }

    public final StringBuilder z() {
        x1 x1Var = (x1) this.a;
        if (!(x1Var instanceof vd8)) {
            return null;
        }
        StringBuilder sb = ((vd8) x1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    @Override // up4
    public final void c() {
    }

    @Override // na1
    public final void dismiss() {
    }

    @Override // cga
    public final void w() {
    }

    @Override // ue7
    public final void X(String str) {
    }

    @Override // ue7
    public final void J(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // up4
    public final void g(qh7 qh7Var, View view, int i) {
    }

    @Override // ue7
    public final void t(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public /* synthetic */ ob5(Object obj) {
        this.a = obj;
    }
}
