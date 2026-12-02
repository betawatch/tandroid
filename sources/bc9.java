// default package

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class bc9 implements bmc, ck9, gn9, wk9, m94, lkc, l0a, o3a, nq5, OnCompleteListener, ex4, e9, cb8, me9, OnSuccessListener, r9 {
    public final /* synthetic */ byte a;
    public Object b;

    public bc9(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    @Override // gn9
    public final hx5 A(View view) {
        return hx5.K((rl9) this.b, view);
    }

    @Override // m94
    public final void B() {
        ((m94) this.b).B();
    }

    @Override // bmc
    public final int D() {
        return ((kc9) this.b).F();
    }

    @Override // gn9
    public final void E() {
        rl9 rl9Var = (rl9) this.b;
        rl9Var.E0();
        ij3 ij3Var = rl9Var.z0;
        if (ij3Var == null) {
            return;
        }
        ij3Var.setLocked(rl9Var.j0());
    }

    @Override // ck9
    public final void E1() {
        switch (this.a) {
            case 3:
                cn9 cn9Var = ((sj9) this.b).P;
                if (cn9Var != null) {
                    in9 in9Var = cn9Var.a;
                    vl9 vl9Var = in9Var.R3;
                    if (vl9Var != null) {
                        vl9Var.g();
                    }
                    in9Var.p3.onContentChanged();
                    break;
                }
                break;
            default:
                bn9 bn9Var = ((fo9) this.b).O;
                if (bn9Var != null) {
                    in9 in9Var2 = bn9Var.a;
                    vl9 vl9Var2 = in9Var2.R3;
                    if (vl9Var2 != null) {
                        vl9Var2.g();
                    }
                    in9Var2.p3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // gn9
    public final void F(fn9 fn9Var, View view) {
        rl9 rl9Var = (rl9) this.b;
        hx5 K = hx5.K(rl9Var, view);
        K.b0 = true;
        rl9Var.y0 = vn9.c(K, rl9Var, rl9Var.getParentActivity(), rl9Var.getResourceProvider(), fn9Var, false);
    }

    @Override // l0a
    public final boolean F1(int i) {
        return i == ((gja) this.b).r;
    }

    public final void G(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // l0a
    public final fl6 G0() {
        return null;
    }

    @Override // wk9
    public final boolean H(xk9 xk9Var) {
        return false;
    }

    @Override // ck9
    public final grb H0() {
        switch (this.a) {
            case 3:
                cn9 cn9Var = ((sj9) this.b).P;
                if (cn9Var != null) {
                    return cn9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                bn9 bn9Var = ((fo9) this.b).O;
                if (bn9Var != null) {
                    return bn9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // cb8
    public final Object J(dj9 dj9Var) {
        nx9 nx9Var = (nx9) this.b;
        nx9Var.a = dj9Var;
        return nx9Var;
    }

    public final void K(int i, Object obj, kle kleVar) {
        m6e m6eVar = (m6e) this.b;
        m6eVar.m(i, 3);
        kleVar.c((b2e) obj, m6eVar.a);
        m6eVar.m(i, 4);
    }

    public final void M(int i, Object obj, kle kleVar) {
        b2e b2eVar = (b2e) obj;
        m6e m6eVar = (m6e) this.b;
        m6eVar.o((i << 3) | 2);
        m6eVar.o(b2eVar.b(kleVar));
        kleVar.c(b2eVar, m6eVar.a);
    }

    @Override // bmc
    public final int N() {
        kc9 kc9Var = (kc9) this.b;
        return kc9Var.n - kc9Var.B();
    }

    @Override // ck9
    public final void O0(CharSequence charSequence) {
        switch (this.a) {
            case 3:
                cn9 cn9Var = ((sj9) this.b).P;
                if (cn9Var != null && charSequence != null && charSequence.length() > 0) {
                    cn9Var.a.A4(charSequence.toString());
                    break;
                }
                break;
            default:
                bn9 bn9Var = ((fo9) this.b).O;
                if (bn9Var != null && charSequence != null && charSequence.length() > 0) {
                    bn9Var.a.A4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // wk9
    public final void P(CharSequence charSequence) {
        qm9 qm9Var = ((rq9) this.b).F;
        if (qm9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        qm9Var.a.A4(charSequence.toString());
    }

    @Override // wk9
    public final void T(Editable editable) {
        rq9 rq9Var = (rq9) this.b;
        xk0 xk0Var = rq9Var.a;
        if (xk0Var != null) {
            xk0Var.s = true;
            xk0Var.r = rq9Var.r.r2;
        }
        rq9Var.w();
        qm9 qm9Var = rq9Var.F;
        if (qm9Var == null || rq9Var.a == null) {
            return;
        }
        qm9Var.a();
    }

    @Override // bmc
    public final View X(int i) {
        return ((kc9) this.b).q(i);
    }

    @Override // wk9
    public final boolean Y(boolean z) {
        return false;
    }

    @Override // ck9
    public final frb Y0() {
        switch (this.a) {
            case 3:
                return (sj9) this.b;
            default:
                return (fo9) this.b;
        }
    }

    @Override // gn9
    public final boolean a(float f) {
        rl9 rl9Var = (rl9) this.b;
        FrameLayout frameLayout = rl9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        rl9Var.z0(z, true);
        return z;
    }

    @Override // bmc
    public final int a0(View view) {
        return kc9.v(view) + ((ViewGroup.MarginLayoutParams) ((lc9) view.getLayoutParams())).bottomMargin;
    }

    @Override // me9
    public final void accept(Object obj, Object obj2) {
        ydd yddVar = new ydd((TaskCompletionSource) obj2);
        ved vedVar = (ved) ((bed) obj).k();
        sh0 sh0Var = (sh0) this.b;
        Parcel e = vedVar.e();
        int i = ged.a;
        e.writeStrongBinder(yddVar);
        ged.c(e, sh0Var);
        vedVar.f(e, 1);
    }

    @Override // gn9
    public final void b(er9 er9Var, String str) {
        rl9 rl9Var = (rl9) this.b;
        v2c v2cVar = rl9Var.A0;
        if (v2cVar == null) {
            v2cVar = new v2c(new tj9(this, (byte) 2), rl9Var.getResourceProvider());
            rl9Var.A0 = v2cVar;
        }
        v2cVar.e(er9Var, str);
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        t69 y;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (y = imageReceiver.y()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        y.I(0, false, false);
        gl.d3(new nl1(y, b));
        zArr[0] = true;
    }

    @Override // gn9
    public final void c(int i) {
        ((rl9) this.b).q0(74, i);
    }

    @Override // m94
    public final c7c c0(int i, int i2) {
        c7c c0 = ((m94) this.b).c0(i, i2);
        return i2 != 1 ? c0 : new hw9(c0);
    }

    @Override // gn9
    public final void d() {
        rl9 rl9Var = (rl9) this.b;
        wm9 wm9Var = rl9Var.Q.v3;
        rl9Var.C0((wm9Var != null && wm9Var.w() && rl9Var.Q.K4()) ? 1 : 0, true);
        rl9Var.D0();
        rl9Var.B0();
    }

    @Override // ck9
    public final xk0 d1() {
        switch (this.a) {
            case 3:
                return ((sj9) this.b).a;
            default:
                return ((fo9) this.b).a;
        }
    }

    @Override // ck9, wk9
    public final void e(xk9 xk9Var) {
        switch (this.a) {
            case 3:
                cn9 cn9Var = ((sj9) this.b).P;
                if (cn9Var != null) {
                    in9 in9Var = cn9Var.a;
                    in9Var.o4(xk9Var);
                    in9Var.p3.g(xk9Var, true);
                    break;
                }
                break;
            case 4:
            default:
                qm9 qm9Var = ((rq9) this.b).F;
                if (qm9Var != null) {
                    in9 in9Var2 = qm9Var.a;
                    in9Var2.o4(xk9Var);
                    in9Var2.p3.g(xk9Var, true);
                    break;
                }
                break;
            case 5:
                bn9 bn9Var = ((fo9) this.b).O;
                if (bn9Var != null) {
                    in9 in9Var3 = bn9Var.a;
                    in9Var3.o4(xk9Var);
                    in9Var3.p3.g(xk9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // l0a
    public final fl6 e1() {
        return null;
    }

    @Override // gn9
    public final void f() {
        rl9 rl9Var = (rl9) this.b;
        rl9Var.J0 = rl9Var.L0;
        rl9Var.z0(false, false);
        rl9Var.C0(2, true);
    }

    @Override // m94
    public final void f0(u3a u3aVar) {
        ((m94) this.b).f0(u3aVar);
    }

    @Override // ck9
    public final boolean g1() {
        switch (this.a) {
            case 3:
                cn9 cn9Var = ((sj9) this.b).P;
                if (cn9Var != null && cn9Var.a.b5()) {
                    break;
                }
                break;
            default:
                bn9 bn9Var = ((fo9) this.b).O;
                if (bn9Var != null && bn9Var.a.b5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // o3a
    public final CharSequence getContentDescription() {
        phc phcVar;
        bsa bsaVar = (bsa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(bsaVar.s)) {
                sb.append(bsaVar.s);
            }
            asa asaVar = bsaVar.r;
            if (asaVar != null && (phcVar = asaVar.e) != null) {
                CharSequence charSequence = (CharSequence) phcVar.g(0, Integer.valueOf(bsaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) bsaVar.r.e.g(-1, Integer.valueOf(bsaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) bsaVar.r.e.g(1, Integer.valueOf(bsaVar.r.a()));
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
            zd4.g(th, true);
            return bsaVar.s;
        }
    }

    @Override // wk9
    public final boolean h() {
        rq9 rq9Var = (rq9) this.b;
        qm9 qm9Var = rq9Var.F;
        if (qm9Var == null || rq9Var.a == null) {
            return false;
        }
        return qm9Var.a.b5();
    }

    public final void i(de9 de9Var) {
        for (int i = 0; i < de9Var.d; i++) {
            ((HashSet) this.b).add(new fea(((Integer) de9Var.get(i)).intValue()));
        }
    }

    @Override // o3a
    public final int j0() {
        asa asaVar = ((bsa) this.b).r;
        if (asaVar == null) {
            return 0;
        }
        return asaVar.c != null ? (r0.length - 1) * asaVar.d : asaVar.a() - asaVar.b();
    }

    @Override // ck9
    public final void j2() {
        switch (this.a) {
            case 3:
                cn9 cn9Var = ((sj9) this.b).P;
                if (cn9Var != null) {
                    cn9Var.a.c4();
                    break;
                }
                break;
            default:
                bn9 bn9Var = ((fo9) this.b).O;
                if (bn9Var != null) {
                    bn9Var.a.c4();
                    break;
                }
                break;
        }
    }

    @Override // r9
    public final void k(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = hrd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            hrd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // gn9
    public final void l(xk0 xk0Var) {
        rl9 rl9Var = (rl9) this.b;
        if (xk0Var != null && (xk0Var.b instanceof TL_iv.pageBlockMap) && gl.I1(rl9Var)) {
            j22 j22Var = new j22(rl9Var.getParentActivity(), rl9Var, false, false, false, rl9Var.getResourceProvider());
            j22Var.d3 = new kpf((byte) 24);
            j22Var.Q0 = true;
            j22Var.B2.setVisibility(8);
            j22Var.v4 = new y88((Object) rl9Var, (Object) xk0Var, (Object) j22Var, (byte) 6);
            j22Var.v0();
            j22Var.show();
        }
    }

    @Override // wk9
    public final void m(int i, int i2) {
        vl9 vl9Var;
        rq9 rq9Var = (rq9) this.b;
        qm9 qm9Var = rq9Var.F;
        if (qm9Var == null || rq9Var.a == null || (vl9Var = qm9Var.a.R3) == null) {
            return;
        }
        vl9Var.f(i, i2);
    }

    @Override // o3a
    public final void n(boolean z, float f) {
        int round;
        bsa bsaVar = (bsa) this.b;
        asa asaVar = bsaVar.r;
        if (asaVar == null || bsaVar.n == null) {
            return;
        }
        if (asaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), bsaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), bsaVar.r.c.length - 1, 0);
            int[] iArr = bsaVar.r.c;
            round = Math.round(gl.V1(Math.round(((float) (length - Math.floor(length))) * bsaVar.r.d) / bsaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((bsaVar.r.a() - bsaVar.r.b()) * f) + asaVar.b());
        }
        int i = bsaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = bsaVar.f;
        if (i2 != round) {
            if (bsaVar.c(i2) != bsaVar.c(round)) {
                gl.X3(bsaVar.e);
            }
            bsaVar.f = round;
            bsaVar.e(round, true);
            vhc vhcVar = bsaVar.n;
            if (vhcVar != null) {
                vhcVar.a(Integer.valueOf(bsaVar.f));
            }
        }
    }

    @Override // l0a
    public final void o(int i) {
        gja gjaVar = (gja) this.b;
        jja jjaVar = gjaVar.L;
        gjaVar.s = i;
        if (gjaVar.w != i) {
            gjaVar.d.clear();
        }
        int i2 = gjaVar.K;
        if (gjaVar.b() != 0 || gjaVar.e.e() || gjaVar.J) {
            jjaVar.o2.b(i2);
        } else {
            jjaVar.H1.e(false, true);
        }
        gjaVar.f();
        int i3 = jja.P2;
        jjaVar.y0(true);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        jb1 jb1Var = (jb1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            jb1Var.resumeWith(new bj9(exception));
        } else if (task.isCanceled()) {
            jb1Var.m(null);
        } else {
            jb1Var.resumeWith(task.getResult());
        }
    }

    @Override // gn9
    public final void onContentChanged() {
        rl9 rl9Var = (rl9) this.b;
        if (rl9Var.z0 != null) {
            boolean o3 = rl9Var.Q.o3();
            rl9Var.M0 = o3;
            rl9Var.z0.h(o3);
            rl9Var.z0.invalidate();
        }
        ij3 ij3Var = rl9Var.z0;
        if (ij3Var != null) {
            ij3Var.setLocked(rl9Var.j0());
        }
        Runnable runnable = rl9Var.N0;
        gl.r(runnable);
        gl.e3(runnable, 1000L);
    }

    @Override // ex4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((uvb) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // ex4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        uvb uvbVar = (uvb) this.b;
        Scroller scroller = uvbVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        uvbVar.c.fling((int) uvbVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) uvbVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        uvbVar.z0.postInvalidate();
        return true;
    }

    @Override // ex4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        uvb uvbVar = (uvb) this.b;
        Scroller scroller = uvbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        uvbVar.Z1 = Utilities.i(uvbVar.Z1 + f, uvbVar.Y1, 0.0f);
        uvbVar.X0();
        uvbVar.z0.invalidate();
        return true;
    }

    @Override // ex4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        jod jodVar = (jod) this.b;
        jodVar.h = (ffa) obj;
        ha1 ha1Var = jodVar.g;
        if (ha1Var != null) {
            ha1Var.a();
        }
    }

    @Override // ck9
    public final void p() {
        switch (this.a) {
            case 3:
                sj9 sj9Var = (sj9) this.b;
                cn9 cn9Var = sj9Var.P;
                if (cn9Var != null) {
                    cn9Var.a.Z3(sj9Var.a);
                    break;
                }
                break;
            default:
                fo9 fo9Var = (fo9) this.b;
                bn9 bn9Var = fo9Var.O;
                if (bn9Var != null) {
                    bn9Var.a.Z3(fo9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // lkc
    public final boolean r() {
        return ((f3a) this.b).W.i != null;
    }

    @Override // ck9
    public final void r1(int i, int i2) {
        vl9 vl9Var;
        vl9 vl9Var2;
        switch (this.a) {
            case 3:
                cn9 cn9Var = ((sj9) this.b).P;
                if (cn9Var != null && (vl9Var = cn9Var.a.R3) != null) {
                    vl9Var.f(i, i2);
                    break;
                }
                break;
            default:
                bn9 bn9Var = ((fo9) this.b).O;
                if (bn9Var != null && (vl9Var2 = bn9Var.a.R3) != null) {
                    vl9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // lkc
    public final void s(boolean z, float[] fArr) {
        ((f3a) this.b).W.d(z, fArr);
    }

    @Override // bmc
    public final int t(View view) {
        return kc9.y(view) - ((ViewGroup.MarginLayoutParams) ((lc9) view.getLayoutParams())).topMargin;
    }

    @Override // wk9
    public final void u(xk9 xk9Var, int i, int i2) {
        qm9 qm9Var;
        grb textSelectionHelper;
        rq9 rq9Var = (rq9) this.b;
        if (rq9Var.H || i == i2 || (qm9Var = rq9Var.F) == null || (textSelectionHelper = qm9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == rq9Var) {
            return;
        }
        rq9Var.post(new tz0((Object) this, (Object) xk9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // gn9
    public final void v(hn9 hn9Var, View view) {
        rl9 rl9Var = (rl9) this.b;
        hx5 K = hx5.K(rl9Var, view);
        K.b0 = true;
        rl9Var.getParentActivity();
        rl9Var.getResourceProvider();
        rl9Var.y0 = vn9.b(K, rl9Var, hn9Var, false);
    }

    @Override // gn9
    public final void w() {
        rl9 rl9Var = (rl9) this.b;
        rl9Var.z0(false, true);
        int i = rl9Var.J0;
        rl9Var.C0(i != 2 ? i : 0, true);
    }

    public final void y(is9 is9Var) {
        v2c v2cVar = (v2c) this.b;
        v2cVar.b = is9Var;
        Iterator it = ((LinkedList) v2cVar.c).iterator();
        while (it.hasNext()) {
            ((ncd) it.next()).b();
        }
        ((LinkedList) v2cVar.c).clear();
    }

    @Override // wk9
    public final boolean z(xk9 xk9Var) {
        return false;
    }

    public /* synthetic */ bc9(aed aedVar, sh0 sh0Var) {
        this.a = (byte) 25;
        this.b = sh0Var;
    }

    @Override // ex4
    public final void C() {
    }

    @Override // wk9
    public final void I() {
    }

    @Override // gn9
    public final void j() {
    }

    @Override // o3a
    public final void x() {
    }

    public bc9(m6e m6eVar) {
        this.a = (byte) 29;
        Charset charset = rde.a;
        this.b = m6eVar;
        m6eVar.a = this;
    }

    public /* synthetic */ bc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public bc9(ArrayList arrayList) {
        this.a = (byte) 14;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // wk9
    public final void W(xk9 xk9Var) {
    }

    @Override // l0a
    public final void a2(ArrayList arrayList) {
    }

    @Override // ex4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // gn9
    public final void q(int i) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }

    @Override // gn9
    public final void g(xk9 xk9Var, boolean z) {
    }
}
