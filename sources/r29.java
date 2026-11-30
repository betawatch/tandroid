// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class r29 implements ljc, rh9, vk9, li9, p84, vhc, by9, e1a, no5, OnCompleteListener, nv4, e9, q88, ac9, OnSuccessListener {
    public final /* synthetic */ byte a;
    public Object b;

    public r29(Context context) {
        boolean isEmpty;
        this.a = (byte) 17;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                n();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // ljc
    public final int A() {
        y99 y99Var = (y99) this.b;
        return y99Var.n - y99Var.B();
    }

    @Override // ljc
    public final View B(int i) {
        return ((y99) this.b).q(i);
    }

    @Override // rh9
    public final void B1() {
        switch (this.a) {
            case 4:
                rk9 rk9Var = ((ih9) this.b).P;
                if (rk9Var != null) {
                    xk9 xk9Var = rk9Var.a;
                    kj9 kj9Var = xk9Var.R3;
                    if (kj9Var != null) {
                        kj9Var.g();
                    }
                    xk9Var.p3.onContentChanged();
                    break;
                }
                break;
            default:
                qk9 qk9Var = ((ul9) this.b).O;
                if (qk9Var != null) {
                    xk9 xk9Var2 = qk9Var.a;
                    kj9 kj9Var2 = xk9Var2.R3;
                    if (kj9Var2 != null) {
                        kj9Var2.g();
                    }
                    xk9Var2.p3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // ljc
    public final int C(View view) {
        return y99.v(view) + ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).bottomMargin;
    }

    @Override // by9
    public final boolean C1(int i) {
        return i == ((uga) this.b).r;
    }

    @Override // p84
    public final void D() {
        ((p84) this.b).D();
    }

    @Override // by9
    public final ej6 D0() {
        return null;
    }

    @Override // rh9
    public final qob E0() {
        switch (this.a) {
            case 4:
                rk9 rk9Var = ((ih9) this.b).P;
                if (rk9Var != null) {
                    return rk9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                qk9 qk9Var = ((ul9) this.b).O;
                if (qk9Var != null) {
                    return qk9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // li9
    public final boolean F(mi9 mi9Var) {
        return false;
    }

    public final void I(uq9 uq9Var) {
        gr2 gr2Var = (gr2) this.b;
        gr2Var.a = uq9Var;
        Iterator it = ((LinkedList) gr2Var.b).iterator();
        while (it.hasNext()) {
            ((r9d) it.next()).b();
        }
        ((LinkedList) gr2Var.b).clear();
    }

    @Override // q88
    public final Object J(sg9 sg9Var) {
        cv9 cv9Var = (cv9) this.b;
        cv9Var.a = sg9Var;
        return cv9Var;
    }

    @Override // vk9
    public final void K(wk9 wk9Var, View view) {
        gj9 gj9Var = (gj9) this.b;
        gv5 K = gv5.K(gj9Var, view);
        K.b0 = true;
        gj9Var.getParentActivity();
        gj9Var.getResourceProvider();
        gj9Var.y0 = kl9.b(K, gj9Var, wk9Var, false);
    }

    @Override // vk9
    public final void L() {
        gj9 gj9Var = (gj9) this.b;
        gj9Var.y0(false, true);
        int i = gj9Var.J0;
        gj9Var.B0(i != 2 ? i : 0, true);
    }

    @Override // rh9
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 4:
                rk9 rk9Var = ((ih9) this.b).P;
                if (rk9Var != null && charSequence != null && charSequence.length() > 0) {
                    rk9Var.a.x4(charSequence.toString());
                    break;
                }
                break;
            default:
                qk9 qk9Var = ((ul9) this.b).O;
                if (qk9Var != null && charSequence != null && charSequence.length() > 0) {
                    qk9Var.a.x4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // li9
    public final void M(CharSequence charSequence) {
        fk9 fk9Var = ((fo9) this.b).F;
        if (fk9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        fk9Var.a.x4(charSequence.toString());
    }

    public final void N(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // vk9
    public final gv5 O(View view) {
        return gv5.K((gj9) this.b, view);
    }

    @Override // li9
    public final void Q(Editable editable) {
        fo9 fo9Var = (fo9) this.b;
        mk0 mk0Var = fo9Var.a;
        if (mk0Var != null) {
            mk0Var.s = true;
            mk0Var.r = fo9Var.r.r2;
        }
        fo9Var.w();
        fk9 fk9Var = fo9Var.F;
        if (fk9Var == null || fo9Var.a == null) {
            return;
        }
        fk9Var.a();
    }

    @Override // vk9
    public final void R() {
        gj9 gj9Var = (gj9) this.b;
        gj9Var.D0();
        mi3 mi3Var = gj9Var.z0;
        if (mi3Var == null) {
            return;
        }
        mi3Var.setLocked(gj9Var.h0());
    }

    @Override // vk9
    public final void S(uk9 uk9Var, View view) {
        gj9 gj9Var = (gj9) this.b;
        gv5 K = gv5.K(gj9Var, view);
        K.b0 = true;
        gj9Var.y0 = kl9.c(K, gj9Var, gj9Var.getParentActivity(), gj9Var.getResourceProvider(), uk9Var, false);
    }

    @Override // rh9
    public final pob S0() {
        switch (this.a) {
            case 4:
                return (ih9) this.b;
            default:
                return (ul9) this.b;
        }
    }

    @Override // li9
    public final boolean W(boolean z) {
        return false;
    }

    @Override // rh9
    public final mk0 X0() {
        switch (this.a) {
            case 4:
                return ((ih9) this.b).a;
            default:
                return ((ul9) this.b).a;
        }
    }

    @Override // by9
    public final ej6 Z0() {
        return null;
    }

    @Override // vk9
    public final boolean a(float f) {
        gj9 gj9Var = (gj9) this.b;
        FrameLayout frameLayout = gj9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        gj9Var.y0(z, true);
        return z;
    }

    @Override // ac9
    public final void accept(Object obj, Object obj2) {
        cbd cbdVar = new cbd((TaskCompletionSource) obj2);
        zbd zbdVar = (zbd) ((fbd) obj).k();
        ih0 ih0Var = (ih0) this.b;
        Parcel e = zbdVar.e();
        int i = kbd.a;
        e.writeStrongBinder(cbdVar);
        kbd.c(e, ih0Var);
        zbdVar.f(e, 1);
    }

    @Override // vk9
    public final void b(so9 so9Var, String str) {
        gj9 gj9Var = (gj9) this.b;
        gr2 gr2Var = gj9Var.A0;
        if (gr2Var == null) {
            gr2Var = new gr2(new ud9(this, (byte) 3), gj9Var.getResourceProvider());
            gj9Var.A0 = gr2Var;
        }
        gr2Var.z(so9Var, str);
    }

    @Override // ljc
    public final int c(View view) {
        return y99.y(view) - ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).topMargin;
    }

    @Override // vk9
    public final void d(int i) {
        ((gj9) this.b).o0(74, i);
    }

    @Override // rh9
    public final boolean d1() {
        switch (this.a) {
            case 4:
                rk9 rk9Var = ((ih9) this.b).P;
                if (rk9Var != null && rk9Var.a.Y4()) {
                    break;
                }
                break;
            default:
                qk9 qk9Var = ((ul9) this.b).O;
                if (qk9Var != null && qk9Var.a.Y4()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // rh9, li9
    public final void e(mi9 mi9Var) {
        switch (this.a) {
            case 4:
                rk9 rk9Var = ((ih9) this.b).P;
                if (rk9Var != null) {
                    xk9 xk9Var = rk9Var.a;
                    xk9Var.l4(mi9Var);
                    xk9Var.p3.j(mi9Var, true);
                    break;
                }
                break;
            case 5:
            default:
                fk9 fk9Var = ((fo9) this.b).F;
                if (fk9Var != null) {
                    xk9 xk9Var2 = fk9Var.a;
                    xk9Var2.l4(mi9Var);
                    xk9Var2.p3.j(mi9Var, true);
                    break;
                }
                break;
            case 6:
                qk9 qk9Var = ((ul9) this.b).O;
                if (qk9Var != null) {
                    xk9 xk9Var3 = qk9Var.a;
                    xk9Var3.l4(mi9Var);
                    xk9Var3.p3.j(mi9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // p84
    public final o4c e0(int i, int i2) {
        o4c e0 = ((p84) this.b).e0(i, i2);
        return i2 != 1 ? e0 : new vt9(e0);
    }

    @Override // vk9
    public final void f() {
        gj9 gj9Var = (gj9) this.b;
        lk9 lk9Var = gj9Var.Q.v3;
        gj9Var.B0((lk9Var != null && lk9Var.w() && gj9Var.Q.H4()) ? 1 : 0, true);
        gj9Var.C0();
        gj9Var.A0();
    }

    @Override // rh9
    public final void f2() {
        switch (this.a) {
            case 4:
                rk9 rk9Var = ((ih9) this.b).P;
                if (rk9Var != null) {
                    rk9Var.a.Z3();
                    break;
                }
                break;
            default:
                qk9 qk9Var = ((ul9) this.b).O;
                if (qk9Var != null) {
                    qk9Var.a.Z3();
                    break;
                }
                break;
        }
    }

    public final void g(rb9 rb9Var) {
        for (int i = 0; i < rb9Var.d; i++) {
            ((HashSet) this.b).add(new uba(((Integer) rb9Var.get(i)).intValue()));
        }
    }

    @Override // e1a
    public final CharSequence getContentDescription() {
        afc afcVar;
        opa opaVar = (opa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(opaVar.s)) {
                sb.append(opaVar.s);
            }
            npa npaVar = opaVar.r;
            if (npaVar != null && (afcVar = npaVar.e) != null) {
                CharSequence charSequence = (CharSequence) afcVar.h(0, Integer.valueOf(opaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) opaVar.r.e.h(-1, Integer.valueOf(opaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) opaVar.r.e.h(1, Integer.valueOf(opaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            yc4.g(th, true);
            return opaVar.s;
        }
    }

    @Override // vk9
    public final void h() {
        gj9 gj9Var = (gj9) this.b;
        gj9Var.J0 = gj9Var.L0;
        gj9Var.y0(false, false);
        gj9Var.B0(2, true);
    }

    @Override // li9
    public final boolean i() {
        fo9 fo9Var = (fo9) this.b;
        fk9 fk9Var = fo9Var.F;
        if (fk9Var == null || fo9Var.a == null) {
            return false;
        }
        return fk9Var.a.Y4();
    }

    @Override // e1a
    public final int i0() {
        npa npaVar = ((opa) this.b).r;
        if (npaVar == null) {
            return 0;
        }
        return npaVar.c != null ? (r0.length - 1) * npaVar.d : npaVar.a() - npaVar.b();
    }

    @Override // vhc
    public final boolean k() {
        return ((v0a) this.b).W.i != null;
    }

    @Override // li9
    public final void l(int i, int i2) {
        kj9 kj9Var;
        fo9 fo9Var = (fo9) this.b;
        fk9 fk9Var = fo9Var.F;
        if (fk9Var == null || fo9Var.a == null || (kj9Var = fk9Var.a.R3) == null) {
            return;
        }
        kj9Var.f(i, i2);
    }

    @Override // ljc
    public final int m() {
        return ((y99) this.b).F();
    }

    @Override // p84
    public final void m0(k1a k1aVar) {
        ((p84) this.b).m0(k1aVar);
    }

    public final synchronized void n() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // e1a
    public final void o(boolean z, float f) {
        int round;
        opa opaVar = (opa) this.b;
        npa npaVar = opaVar.r;
        if (npaVar == null || opaVar.n == null) {
            return;
        }
        if (npaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), opaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), opaVar.r.c.length - 1, 0);
            int[] iArr = opaVar.r.c;
            round = Math.round(gl.V1(Math.round(((float) (length - Math.floor(length))) * opaVar.r.d) / opaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((opaVar.r.a() - opaVar.r.b()) * f) + npaVar.b());
        }
        int i = opaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = opaVar.f;
        if (i2 != round) {
            if (opaVar.c(i2) != opaVar.c(round)) {
                gl.X3(opaVar.e);
            }
            opaVar.f = round;
            opaVar.e(round, true);
            gfc gfcVar = opaVar.n;
            if (gfcVar != null) {
                gfcVar.a(Integer.valueOf(opaVar.f));
            }
        }
    }

    @Override // rh9
    public final void o1(int i, int i2) {
        kj9 kj9Var;
        kj9 kj9Var2;
        switch (this.a) {
            case 4:
                rk9 rk9Var = ((ih9) this.b).P;
                if (rk9Var != null && (kj9Var = rk9Var.a.R3) != null) {
                    kj9Var.f(i, i2);
                    break;
                }
                break;
            default:
                qk9 qk9Var = ((ul9) this.b).O;
                if (qk9Var != null && (kj9Var2 = qk9Var.a.R3) != null) {
                    kj9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        xa1 xa1Var = (xa1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            xa1Var.resumeWith(new qg9(exception));
        } else if (task.isCanceled()) {
            xa1Var.m(null);
        } else {
            xa1Var.resumeWith(task.getResult());
        }
    }

    @Override // vk9
    public final void onContentChanged() {
        gj9 gj9Var = (gj9) this.b;
        if (gj9Var.z0 != null) {
            boolean l3 = gj9Var.Q.l3();
            gj9Var.M0 = l3;
            gj9Var.z0.h(l3);
            gj9Var.z0.invalidate();
        }
        mi3 mi3Var = gj9Var.z0;
        if (mi3Var != null) {
            mi3Var.setLocked(gj9Var.h0());
        }
        Runnable runnable = gj9Var.N0;
        gl.r(runnable);
        gl.e3(runnable, 1000L);
    }

    @Override // nv4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((ftb) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // nv4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ftb ftbVar = (ftb) this.b;
        Scroller scroller = ftbVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        ftbVar.c.fling((int) ftbVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) ftbVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ftbVar.z0.postInvalidate();
        return true;
    }

    @Override // nv4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ftb ftbVar = (ftb) this.b;
        Scroller scroller = ftbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        ftbVar.Z1 = Utilities.i(ftbVar.Z1 + f, ftbVar.Y1, 0.0f);
        ftbVar.W0();
        ftbVar.z0.invalidate();
        return true;
    }

    @Override // nv4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        mld mldVar = (mld) this.b;
        mldVar.h = (uca) obj;
        v91 v91Var = mldVar.g;
        if (v91Var != null) {
            v91Var.a();
        }
    }

    @Override // by9
    public final void p(int i) {
        uga ugaVar = (uga) this.b;
        xga xgaVar = ugaVar.L;
        ugaVar.s = i;
        if (ugaVar.w != i) {
            ugaVar.d.clear();
        }
        int i2 = ugaVar.K;
        if (ugaVar.b() != 0 || ugaVar.e.e() || ugaVar.J) {
            xgaVar.s2.b(i2);
        } else {
            xgaVar.L1.e(false, true);
        }
        ugaVar.f();
        int i3 = xga.T2;
        xgaVar.E0(true);
    }

    @Override // rh9
    public final void q() {
        switch (this.a) {
            case 4:
                ih9 ih9Var = (ih9) this.b;
                rk9 rk9Var = ih9Var.P;
                if (rk9Var != null) {
                    rk9Var.a.W3(ih9Var.a);
                    break;
                }
                break;
            default:
                ul9 ul9Var = (ul9) this.b;
                qk9 qk9Var = ul9Var.O;
                if (qk9Var != null) {
                    qk9Var.a.W3(ul9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // li9
    public final void s(mi9 mi9Var, int i, int i2) {
        fk9 fk9Var;
        qob textSelectionHelper;
        fo9 fo9Var = (fo9) this.b;
        if (fo9Var.H || i == i2 || (fk9Var = fo9Var.F) == null || (textSelectionHelper = fk9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == fo9Var) {
            return;
        }
        fo9Var.post(new iz0((Object) this, (Object) mi9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // vhc
    public final void t(boolean z, float[] fArr) {
        ((v0a) this.b).W.d(z, fArr);
    }

    @Override // no5
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        j49 y;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (y = imageReceiver.y()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        y.I(0, false, false);
        gl.d3(new bl1(y, b));
        zArr[0] = true;
    }

    @Override // li9
    public final boolean w(mi9 mi9Var) {
        return false;
    }

    @Override // vk9
    public final void y(mk0 mk0Var) {
        gj9 gj9Var = (gj9) this.b;
        if (mk0Var != null && (mk0Var.b instanceof TL_iv.pageBlockMap) && gl.I1(gj9Var)) {
            s12 s12Var = new s12(gj9Var.getParentActivity(), gj9Var, false, false, false, gj9Var.getResourceProvider());
            s12Var.W3 = new pmf((byte) 24);
            s12Var.J1 = true;
            s12Var.u3.setVisibility(8);
            s12Var.t4 = new n68((Object) gj9Var, (Object) mk0Var, (Object) s12Var, (byte) 6);
            s12Var.a1();
            s12Var.show();
        }
    }

    @Override // li9
    public final void G() {
    }

    @Override // nv4
    public final void H() {
    }

    @Override // vk9
    public final void u() {
    }

    @Override // e1a
    public final void x() {
    }

    @Override // vk9
    public final void E(int i) {
    }

    @Override // li9
    public final void U(mi9 mi9Var) {
    }

    @Override // by9
    public final void X1(ArrayList arrayList) {
    }

    @Override // nv4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // no5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // vk9
    public final void j(mi9 mi9Var, boolean z) {
    }

    @Override // no5
    public final void z(int i, Drawable drawable) {
    }

    public /* synthetic */ r29(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ r29(ebd ebdVar, ih0 ih0Var) {
        this.a = (byte) 27;
        this.b = ih0Var;
    }

    public r29() {
        this.a = (byte) 11;
        this.b = new HashSet();
    }

    public /* synthetic */ r29(byte b) {
        this.a = b;
    }

    public r29(ArrayList arrayList) {
        this.a = (byte) 15;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }
}
