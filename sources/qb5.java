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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qb5 implements of7, jg7, cha, ao0, p3b, pa1, pyb, zac, ql1, jf7, s0d, wp4, SuccessContinuation, iv4, b78 {
    public static volatile qb5 b;
    public static volatile qb5 d;
    public Object a;
    public static final Object c = new Object();
    public static final awd e = new awd(3);

    public qb5(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                break;
            case 2:
                x2f x2fVar = x2f.c;
                vld vldVar = new vld((Object) new z0f[]{bs5.e, e}, (byte) 10);
                Charset charset = xve.a;
                this.a = vldVar;
                break;
            case 19:
                this.a = new LinkedHashMap();
                break;
            case 28:
                this.a = new mv6();
                break;
            case 29:
                this.a = new HashMap();
                break;
            default:
                this.a = new HashSet();
                break;
        }
    }

    public static qb5 y() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new qb5((byte) 1);
                }
            }
        }
        qb5 qb5Var = d;
        zkf.h(qb5Var);
        return qb5Var;
    }

    @Override // pa1
    public final void A() {
        da1 da1Var = (da1) this.a;
        ha1 ha1Var = da1Var.h0;
        if (ha1Var == null || ha1Var.j.size() <= 0) {
            return;
        }
        da1Var.h0.d();
        o91 o91Var = da1Var.Q;
        if (o91Var != null) {
            o91Var.f(false);
            da1Var.Q.e();
        }
    }

    public final Set B() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    @Override // ao0
    public final int B1() {
        ie0 ie0Var = (ie0) this.a;
        no0 no0Var = ie0Var.e0;
        return l8c.q1(ie0Var.f0, no0Var.a(no0Var.b));
    }

    public final im2 C() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (im2 im2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(im2Var.b);
            arrayList2.add(im2Var.c);
            arrayList3.add(im2Var.d);
            arrayList4.add(im2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        alf.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new im2(iArr3, ghf.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), ghf.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), ghf.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // ql1
    public final void D(boolean z) {
        ((hbd) this.a).setLanguagePillHidden(z);
    }

    @Override // jf7
    public final Paint.FontMetricsInt E() {
        return ((a52) this.a).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    public final void F(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if ((serviceConnection instanceof vxf) || !concurrentHashMap.containsKey(serviceConnection)) {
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

    @Override // ao0
    public final int F0() {
        ie0 ie0Var = (ie0) this.a;
        no0 no0Var = ie0Var.e0;
        return or2.f(ie0Var.f0, 352321535, no0Var.a(no0Var.d));
    }

    public final boolean G(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((lrd.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & TLObject.FLAG_21) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof vxf) {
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

    @Override // ql1
    public final void H(RectF rectF) {
        rectF.set(((hbd) this.a).W);
    }

    @Override // ao0
    public final float J0() {
        return -1.0f;
    }

    @Override // ao0
    public final float K0() {
        return -1.0f;
    }

    @Override // p3b
    public final float N() {
        b36 b36Var;
        b36Var = ((e) ((wv0) this.a)).mSystemInsets;
        return y50.d(9.66f, zi0.h(b36Var.b), 0);
    }

    @Override // ql1
    public final View O() {
        return (hbd) this.a;
    }

    @Override // jg7
    public final boolean P(qf7 qf7Var) {
        Window.Callback callback;
        cr crVar = (cr) this.a;
        if (qf7Var != qf7Var.k() || !crVar.S || (callback = crVar.f.getCallback()) == null || crVar.d0) {
            return true;
        }
        callback.onMenuOpened(j38.s1, qf7Var);
        return true;
    }

    @Override // of7
    public final void P1(qf7 qf7Var) {
        dw8 dw8Var = ((ActionMenuView) this.a).O;
        if (dw8Var != null) {
            dw8Var.P1(qf7Var);
        }
    }

    @Override // p3b
    public final int R() {
        b36 b36Var;
        b36Var = ((e) ((wv0) this.a)).mSystemInsets;
        return b36Var.d;
    }

    @Override // jf7
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        a52 a52Var = (a52) this.a;
        if (a52Var.i0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a52Var.i0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                u24.l(spannableStringBuilder, a52Var.i0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            a52Var.i0().setText(spannableStringBuilder);
            a52Var.i0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override // zac
    public final boolean a() {
        h8c h8cVar;
        h8c h8cVar2;
        al1 al1Var = (al1) this.a;
        h8cVar = ((e) al1Var).resourceProvider;
        if (h8cVar == null) {
            return l8c.I.o();
        }
        h8cVar2 = ((e) al1Var).resourceProvider;
        return h8cVar2.a();
    }

    @Override // wp4
    public final boolean b(op4 op4Var) {
        return false;
    }

    @Override // pa1
    public final void clear() {
        ((da1) this.a).p0();
    }

    @Override // pyb
    public final int d(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // iv4
    public final Object e(jv4 jv4Var, x13 x13Var) {
        Object e2 = ((aj4) this.a).e(new ed3(jv4Var, (byte) 0), x13Var);
        return e2 == t23.a ? e2 : nuc.a;
    }

    @Override // jg7
    public final void f(qf7 qf7Var, boolean z) {
        br brVar;
        cr crVar = (cr) this.a;
        qf7 k = qf7Var.k();
        int i = 0;
        boolean z2 = k != qf7Var;
        if (z2) {
            qf7Var = k;
        }
        br[] brVarArr = crVar.Y;
        int length = brVarArr != null ? brVarArr.length : 0;
        while (true) {
            if (i < length) {
                brVar = brVarArr[i];
                if (brVar != null && brVar.h == qf7Var) {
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

    @Override // cha
    public final int f0() {
        bz bzVar = (bz) this.a;
        return bzVar.c - bzVar.b;
    }

    @Override // cha
    public final CharSequence getContentDescription() {
        bz bzVar = (bz) this.a;
        return String.valueOf(Math.round((bzVar.a.getProgress() * (bzVar.c - r0)) + bzVar.b));
    }

    @Override // pa1
    public final void h(w91 w91Var, ga1 ga1Var, boolean z) {
        HashSet hashSet;
        int i;
        da1 da1Var = (da1) this.a;
        if (w91Var == null) {
            if (ga1Var != null) {
                da1Var.h0.i(ga1Var);
                da1Var.Q.e();
                da1Var.F0();
                return;
            }
            return;
        }
        boolean z2 = false;
        if (da1Var.h0.j.size() > 0 || z) {
            ha1 ha1Var = da1Var.h0;
            HashSet hashSet2 = ha1Var.j;
            HashSet hashSet3 = ha1Var.l;
            long j = w91Var.a;
            SparseArray sparseArray = w91Var.d;
            if (hashSet3.contains(Long.valueOf(j))) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ArrayList arrayList = ((x91) sparseArray.valueAt(i2)).b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ga1 ga1Var2 = (ga1) obj;
                        if (hashSet2.remove(ga1Var2)) {
                            ha1Var.k -= ga1Var2.c;
                        }
                    }
                }
            } else {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ArrayList arrayList2 = ((x91) sparseArray.valueAt(i4)).b;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        ga1 ga1Var3 = (ga1) obj2;
                        if (hashSet2.add(ga1Var3)) {
                            ha1Var.k += ga1Var3.c;
                        }
                    }
                }
            }
            ha1Var.c();
            da1Var.Q.e();
            da1Var.F0();
            return;
        }
        if (da1Var.K <= 0 || da1Var.getParentActivity() == null) {
            return;
        }
        w91Var.getClass();
        ha1 ha1Var2 = new ha1(true);
        SparseArray sparseArray2 = w91Var.d;
        Object obj3 = sparseArray2.get(0);
        ArrayList arrayList3 = ha1Var2.d;
        if (obj3 != null) {
            arrayList3.addAll(((x91) sparseArray2.get(0)).b);
        }
        if (sparseArray2.get(1) != null) {
            arrayList3.addAll(((x91) sparseArray2.get(1)).b);
        }
        Object obj4 = sparseArray2.get(2);
        ArrayList arrayList4 = ha1Var2.e;
        if (obj4 != null) {
            arrayList4.addAll(((x91) sparseArray2.get(2)).b);
        }
        Object obj5 = sparseArray2.get(3);
        ArrayList arrayList5 = ha1Var2.f;
        if (obj5 != null) {
            arrayList5.addAll(((x91) sparseArray2.get(3)).b);
        }
        Object obj6 = sparseArray2.get(4);
        ArrayList arrayList6 = ha1Var2.g;
        if (obj6 != null) {
            arrayList6.addAll(((x91) sparseArray2.get(4)).b);
        }
        int i6 = 0;
        while (true) {
            int size3 = arrayList3.size();
            hashSet = ha1Var2.j;
            if (i6 >= size3) {
                break;
            }
            hashSet.add((ga1) arrayList3.get(i6));
            if (((ga1) arrayList3.get(i6)).d == 0) {
                ha1Var2.r += ((ga1) arrayList3.get(i6)).c;
                i = i6;
            } else {
                i = i6;
                ha1Var2.s += ((ga1) arrayList3.get(i)).c;
            }
            i6 = i + 1;
        }
        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
            hashSet.add((ga1) arrayList4.get(i7));
            ha1Var2.t += ((ga1) arrayList4.get(i7)).c;
        }
        for (int i8 = 0; i8 < arrayList5.size(); i8++) {
            hashSet.add((ga1) arrayList5.get(i8));
            ha1Var2.u += ((ga1) arrayList5.get(i8)).c;
        }
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            hashSet.add((ga1) arrayList6.get(i9));
            ha1Var2.v += ((ga1) arrayList6.get(i9)).c;
        }
        ha1Var2.m = true;
        ha1Var2.n = true;
        ha1Var2.o = true;
        ha1Var2.p = true;
        ha1Var2.q = true;
        byte b2 = 14;
        Collections.sort(arrayList3, new wa(b2));
        Collections.sort(arrayList4, new wa(b2));
        Collections.sort(arrayList5, new wa(b2));
        Collections.sort(arrayList6, new wa(b2));
        Collections.sort(ha1Var2.h, new wa(b2));
        rl3 rl3Var = new rl3(da1Var, w91Var, ha1Var2, new ab7(da1Var, w91Var, z2, (byte) 11));
        da1Var.d0 = rl3Var;
        da1Var.showDialog(rl3Var);
    }

    @Override // ao0
    public final int i() {
        ie0 ie0Var = (ie0) this.a;
        no0 no0Var = ie0Var.e0;
        return l8c.q1(ie0Var.f0, no0Var.a(no0Var.e));
    }

    @Override // s0d
    public final void invalidate() {
        ((eg2) ((vf2) this.a).b).invalidate();
    }

    @Override // pyb
    public final long j(int i) {
        alf.f(i == 0);
        return 0L;
    }

    @Override // wp4
    public final void k(fi7 fi7Var) {
        qt2 qt2Var = (qt2) this.a;
        qt2Var.s1.presentFragment(sfa.M(qt2Var.a, fi7Var));
        qt2Var.dismiss();
    }

    @Override // ao0
    public final int k0() {
        ie0 ie0Var = (ie0) this.a;
        no0 no0Var = ie0Var.e0;
        return or2.f(ie0Var.f0, 553648127, no0Var.a(no0Var.c));
    }

    @Override // b78
    public final void k1(Object obj) {
        ng6 ng6Var = (ng6) obj;
        hm3 hm3Var = (hm3) this.a;
        if (ng6Var == null || !hm3Var.v0) {
            return;
        }
        jr4.f(hm3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
    }

    @Override // ao0
    public final float l1() {
        return 0.0f;
    }

    @Override // of7
    public final boolean m(qf7 qf7Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).T;
        if (h9Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((zp8) h9Var).b).d0.c).iterator();
        while (it.hasNext()) {
            if (((az4) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // ao0
    public final int m1() {
        return 0;
    }

    @Override // cha
    public final void n(boolean z, float f) {
        bz bzVar = (bz) this.a;
        int round = Math.round(((bzVar.c - r6) * f) + bzVar.b);
        if (round != yxa.V0) {
            yxa.V0 = round;
            SharedPreferences.Editor edit = pq7.f1().edit();
            edit.putInt("iv_font_size", yxa.V0);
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

    @Override // zac
    public final boolean o() {
        return false;
    }

    @Override // pyb
    public final List p(long j) {
        return j >= 0 ? (List) this.a : Collections.EMPTY_LIST;
    }

    @Override // pyb
    public final int q() {
        return 1;
    }

    @Override // wp4
    public final boolean r() {
        return false;
    }

    @Override // p3b
    public final void s(boolean z) {
        fp0 fp0Var = ((wv0) this.a).s;
        if (fp0Var != null) {
            fp0Var.a(z, true);
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        eua euaVar = (eua) obj;
        v33 v33Var = ((t33) this.a).e;
        if (euaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        q33 q33Var = v33.r;
        return Tasks.whenAll((Task<?>[]) new Task[]{v33Var.h(), v33Var.m.h((g53) v33Var.e.b, null)});
    }

    @Override // zac
    public final void u(boolean z) {
        h8c h8cVar;
        h8c h8cVar2;
        al1 al1Var = (al1) this.a;
        h8cVar = ((e) al1Var).resourceProvider;
        if (h8cVar instanceof zk1) {
            h8cVar2 = ((e) al1Var).resourceProvider;
            al1 al1Var2 = ((zk1) h8cVar2).a;
            al1Var2.N = !al1Var2.N;
            al1Var2.s1();
            al1Var2.o1(false);
        }
        al1Var.j1(a(), false);
        al1Var.o1(false);
    }

    public final void v(im2 im2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = im2Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(im2Var.e[0]), im2Var);
    }

    public final SparseIntArray x(long j) {
        return (SparseIntArray) ((mv6) this.a).f(j);
    }

    @Override // ao0
    public final int y0() {
        return 0;
    }

    public final StringBuilder z() {
        x1 x1Var = (x1) this.a;
        if (!(x1Var instanceof ve8)) {
            return null;
        }
        StringBuilder sb = ((ve8) x1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    @Override // wp4
    public final void c() {
    }

    @Override // pa1
    public final void dismiss() {
    }

    @Override // cha
    public final void w() {
    }

    @Override // jf7
    public final void X(String str) {
    }

    @Override // jf7
    public final void J(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // wp4
    public final void g(fi7 fi7Var, View view, int i) {
    }

    @Override // jf7
    public final void t(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public /* synthetic */ qb5(Object obj) {
        this.a = obj;
    }
}
