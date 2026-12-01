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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ac9 implements xlc, bk9, fn9, vk9, n94, ikc, k0a, n3a, oq5, OnCompleteListener, fx4, e9, bb8, le9, OnSuccessListener, r9 {
    public final /* synthetic */ byte a;
    public Object b;

    public ac9(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    @Override // fn9
    public final ix5 A(View view) {
        return ix5.K((ql9) this.b, view);
    }

    @Override // n94
    public final void B() {
        ((n94) this.b).B();
    }

    @Override // xlc
    public final int D() {
        return ((jc9) this.b).F();
    }

    @Override // fn9
    public final void E() {
        ql9 ql9Var = (ql9) this.b;
        ql9Var.D0();
        ij3 ij3Var = ql9Var.z0;
        if (ij3Var == null) {
            return;
        }
        ij3Var.setLocked(ql9Var.i0());
    }

    @Override // bk9
    public final void E1() {
        switch (this.a) {
            case 3:
                bn9 bn9Var = ((sj9) this.b).P;
                if (bn9Var != null) {
                    hn9 hn9Var = bn9Var.a;
                    ul9 ul9Var = hn9Var.R3;
                    if (ul9Var != null) {
                        ul9Var.g();
                    }
                    hn9Var.p3.onContentChanged();
                    break;
                }
                break;
            default:
                an9 an9Var = ((eo9) this.b).O;
                if (an9Var != null) {
                    hn9 hn9Var2 = an9Var.a;
                    ul9 ul9Var2 = hn9Var2.R3;
                    if (ul9Var2 != null) {
                        ul9Var2.g();
                    }
                    hn9Var2.p3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // fn9
    public final void F(en9 en9Var, View view) {
        ql9 ql9Var = (ql9) this.b;
        ix5 K = ix5.K(ql9Var, view);
        K.b0 = true;
        ql9Var.y0 = un9.c(K, ql9Var, ql9Var.getParentActivity(), ql9Var.getResourceProvider(), en9Var, false);
    }

    @Override // k0a
    public final boolean F1(int i) {
        return i == ((fja) this.b).r;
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

    @Override // k0a
    public final gl6 G0() {
        return null;
    }

    @Override // vk9
    public final boolean H(wk9 wk9Var) {
        return false;
    }

    @Override // bk9
    public final erb H0() {
        switch (this.a) {
            case 3:
                bn9 bn9Var = ((sj9) this.b).P;
                if (bn9Var != null) {
                    return bn9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                an9 an9Var = ((eo9) this.b).O;
                if (an9Var != null) {
                    return an9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // bb8
    public final Object J(dj9 dj9Var) {
        mx9 mx9Var = (mx9) this.b;
        mx9Var.a = dj9Var;
        return mx9Var;
    }

    public final void K(int i, Object obj, jle jleVar) {
        l6e l6eVar = (l6e) this.b;
        l6eVar.m(i, 3);
        jleVar.c((a2e) obj, l6eVar.a);
        l6eVar.m(i, 4);
    }

    public final void M(int i, Object obj, jle jleVar) {
        a2e a2eVar = (a2e) obj;
        l6e l6eVar = (l6e) this.b;
        l6eVar.o((i << 3) | 2);
        l6eVar.o(a2eVar.b(jleVar));
        jleVar.c(a2eVar, l6eVar.a);
    }

    @Override // xlc
    public final int N() {
        jc9 jc9Var = (jc9) this.b;
        return jc9Var.n - jc9Var.B();
    }

    @Override // bk9
    public final void O0(CharSequence charSequence) {
        switch (this.a) {
            case 3:
                bn9 bn9Var = ((sj9) this.b).P;
                if (bn9Var != null && charSequence != null && charSequence.length() > 0) {
                    bn9Var.a.A4(charSequence.toString());
                    break;
                }
                break;
            default:
                an9 an9Var = ((eo9) this.b).O;
                if (an9Var != null && charSequence != null && charSequence.length() > 0) {
                    an9Var.a.A4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // vk9
    public final void P(CharSequence charSequence) {
        pm9 pm9Var = ((qq9) this.b).F;
        if (pm9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        pm9Var.a.A4(charSequence.toString());
    }

    @Override // vk9
    public final void T(Editable editable) {
        qq9 qq9Var = (qq9) this.b;
        xk0 xk0Var = qq9Var.a;
        if (xk0Var != null) {
            xk0Var.s = true;
            xk0Var.r = qq9Var.r.r2;
        }
        qq9Var.w();
        pm9 pm9Var = qq9Var.F;
        if (pm9Var == null || qq9Var.a == null) {
            return;
        }
        pm9Var.a();
    }

    @Override // xlc
    public final View X(int i) {
        return ((jc9) this.b).q(i);
    }

    @Override // vk9
    public final boolean Y(boolean z) {
        return false;
    }

    @Override // bk9
    public final drb Y0() {
        switch (this.a) {
            case 3:
                return (sj9) this.b;
            default:
                return (eo9) this.b;
        }
    }

    @Override // fn9
    public final boolean a(float f) {
        ql9 ql9Var = (ql9) this.b;
        FrameLayout frameLayout = ql9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        ql9Var.y0(z, true);
        return z;
    }

    @Override // xlc
    public final int a0(View view) {
        return jc9.v(view) + ((ViewGroup.MarginLayoutParams) ((kc9) view.getLayoutParams())).bottomMargin;
    }

    @Override // le9
    public final void accept(Object obj, Object obj2) {
        xdd xddVar = new xdd((TaskCompletionSource) obj2);
        ued uedVar = (ued) ((aed) obj).k();
        sh0 sh0Var = (sh0) this.b;
        Parcel e = uedVar.e();
        int i = fed.a;
        e.writeStrongBinder(xddVar);
        fed.c(e, sh0Var);
        uedVar.f(e, 1);
    }

    @Override // fn9
    public final void b(dr9 dr9Var, String str) {
        ql9 ql9Var = (ql9) this.b;
        t2c t2cVar = ql9Var.A0;
        if (t2cVar == null) {
            t2cVar = new t2c(new fg9(this, (byte) 3), ql9Var.getResourceProvider());
            ql9Var.A0 = t2cVar;
        }
        t2cVar.e(dr9Var, str);
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        r69 y;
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

    @Override // fn9
    public final void c(int i) {
        ((ql9) this.b).p0(74, i);
    }

    @Override // n94
    public final a7c c0(int i, int i2) {
        a7c c0 = ((n94) this.b).c0(i, i2);
        return i2 != 1 ? c0 : new gw9(c0);
    }

    @Override // fn9
    public final void d() {
        ql9 ql9Var = (ql9) this.b;
        vm9 vm9Var = ql9Var.Q.v3;
        ql9Var.B0((vm9Var != null && vm9Var.w() && ql9Var.Q.K4()) ? 1 : 0, true);
        ql9Var.C0();
        ql9Var.A0();
    }

    @Override // bk9
    public final xk0 d1() {
        switch (this.a) {
            case 3:
                return ((sj9) this.b).a;
            default:
                return ((eo9) this.b).a;
        }
    }

    @Override // bk9, vk9
    public final void e(wk9 wk9Var) {
        switch (this.a) {
            case 3:
                bn9 bn9Var = ((sj9) this.b).P;
                if (bn9Var != null) {
                    hn9 hn9Var = bn9Var.a;
                    hn9Var.o4(wk9Var);
                    hn9Var.p3.g(wk9Var, true);
                    break;
                }
                break;
            case 4:
            default:
                pm9 pm9Var = ((qq9) this.b).F;
                if (pm9Var != null) {
                    hn9 hn9Var2 = pm9Var.a;
                    hn9Var2.o4(wk9Var);
                    hn9Var2.p3.g(wk9Var, true);
                    break;
                }
                break;
            case 5:
                an9 an9Var = ((eo9) this.b).O;
                if (an9Var != null) {
                    hn9 hn9Var3 = an9Var.a;
                    hn9Var3.o4(wk9Var);
                    hn9Var3.p3.g(wk9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // k0a
    public final gl6 e1() {
        return null;
    }

    @Override // fn9
    public final void f() {
        ql9 ql9Var = (ql9) this.b;
        ql9Var.J0 = ql9Var.L0;
        ql9Var.y0(false, false);
        ql9Var.B0(2, true);
    }

    @Override // n94
    public final void f0(t3a t3aVar) {
        ((n94) this.b).f0(t3aVar);
    }

    @Override // bk9
    public final boolean g1() {
        switch (this.a) {
            case 3:
                bn9 bn9Var = ((sj9) this.b).P;
                if (bn9Var != null && bn9Var.a.b5()) {
                    break;
                }
                break;
            default:
                an9 an9Var = ((eo9) this.b).O;
                if (an9Var != null && an9Var.a.b5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // n3a
    public final CharSequence getContentDescription() {
        mhc mhcVar;
        asa asaVar = (asa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(asaVar.s)) {
                sb.append(asaVar.s);
            }
            zra zraVar = asaVar.r;
            if (zraVar != null && (mhcVar = zraVar.e) != null) {
                CharSequence charSequence = (CharSequence) mhcVar.g(0, Integer.valueOf(asaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) asaVar.r.e.g(-1, Integer.valueOf(asaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) asaVar.r.e.g(1, Integer.valueOf(asaVar.r.a()));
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
            ae4.g(th, true);
            return asaVar.s;
        }
    }

    @Override // vk9
    public final boolean h() {
        qq9 qq9Var = (qq9) this.b;
        pm9 pm9Var = qq9Var.F;
        if (pm9Var == null || qq9Var.a == null) {
            return false;
        }
        return pm9Var.a.b5();
    }

    public final void i(ce9 ce9Var) {
        for (int i = 0; i < ce9Var.d; i++) {
            ((HashSet) this.b).add(new eea(((Integer) ce9Var.get(i)).intValue()));
        }
    }

    @Override // n3a
    public final int j0() {
        zra zraVar = ((asa) this.b).r;
        if (zraVar == null) {
            return 0;
        }
        return zraVar.c != null ? (r0.length - 1) * zraVar.d : zraVar.a() - zraVar.b();
    }

    @Override // bk9
    public final void j2() {
        switch (this.a) {
            case 3:
                bn9 bn9Var = ((sj9) this.b).P;
                if (bn9Var != null) {
                    bn9Var.a.c4();
                    break;
                }
                break;
            default:
                an9 an9Var = ((eo9) this.b).O;
                if (an9Var != null) {
                    an9Var.a.c4();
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
        int i = grd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            grd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // fn9
    public final void l(xk0 xk0Var) {
        ql9 ql9Var = (ql9) this.b;
        if (xk0Var != null && (xk0Var.b instanceof TL_iv.pageBlockMap) && gl.I1(ql9Var)) {
            j22 j22Var = new j22(ql9Var.getParentActivity(), ql9Var, false, false, false, ql9Var.getResourceProvider());
            j22Var.d3 = new jpf((byte) 24);
            j22Var.Q0 = true;
            j22Var.B2.setVisibility(8);
            j22Var.v4 = new x88((Object) ql9Var, (Object) xk0Var, (Object) j22Var, (byte) 6);
            j22Var.v0();
            j22Var.show();
        }
    }

    @Override // vk9
    public final void m(int i, int i2) {
        ul9 ul9Var;
        qq9 qq9Var = (qq9) this.b;
        pm9 pm9Var = qq9Var.F;
        if (pm9Var == null || qq9Var.a == null || (ul9Var = pm9Var.a.R3) == null) {
            return;
        }
        ul9Var.f(i, i2);
    }

    @Override // n3a
    public final void n(boolean z, float f) {
        int round;
        asa asaVar = (asa) this.b;
        zra zraVar = asaVar.r;
        if (zraVar == null || asaVar.n == null) {
            return;
        }
        if (zraVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), asaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), asaVar.r.c.length - 1, 0);
            int[] iArr = asaVar.r.c;
            round = Math.round(gl.V1(Math.round(((float) (length - Math.floor(length))) * asaVar.r.d) / asaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((asaVar.r.a() - asaVar.r.b()) * f) + zraVar.b());
        }
        int i = asaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = asaVar.f;
        if (i2 != round) {
            if (asaVar.c(i2) != asaVar.c(round)) {
                gl.X3(asaVar.e);
            }
            asaVar.f = round;
            asaVar.e(round, true);
            shc shcVar = asaVar.n;
            if (shcVar != null) {
                shcVar.a(Integer.valueOf(asaVar.f));
            }
        }
    }

    @Override // k0a
    public final void o(int i) {
        fja fjaVar = (fja) this.b;
        ija ijaVar = fjaVar.L;
        fjaVar.s = i;
        if (fjaVar.w != i) {
            fjaVar.d.clear();
        }
        int i2 = fjaVar.K;
        if (fjaVar.b() != 0 || fjaVar.e.e() || fjaVar.J) {
            ijaVar.o2.b(i2);
        } else {
            ijaVar.H1.e(false, true);
        }
        fjaVar.f();
        int i3 = ija.P2;
        ijaVar.y0(true);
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

    @Override // fn9
    public final void onContentChanged() {
        ql9 ql9Var = (ql9) this.b;
        if (ql9Var.z0 != null) {
            boolean o3 = ql9Var.Q.o3();
            ql9Var.M0 = o3;
            ql9Var.z0.h(o3);
            ql9Var.z0.invalidate();
        }
        ij3 ij3Var = ql9Var.z0;
        if (ij3Var != null) {
            ij3Var.setLocked(ql9Var.i0());
        }
        Runnable runnable = ql9Var.N0;
        gl.r(runnable);
        gl.e3(runnable, 1000L);
    }

    @Override // fx4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((svb) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // fx4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        svb svbVar = (svb) this.b;
        Scroller scroller = svbVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        svbVar.c.fling((int) svbVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) svbVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        svbVar.z0.postInvalidate();
        return true;
    }

    @Override // fx4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        svb svbVar = (svb) this.b;
        Scroller scroller = svbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        svbVar.Z1 = Utilities.i(svbVar.Z1 + f, svbVar.Y1, 0.0f);
        svbVar.W0();
        svbVar.z0.invalidate();
        return true;
    }

    @Override // fx4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        iod iodVar = (iod) this.b;
        iodVar.h = (efa) obj;
        ha1 ha1Var = iodVar.g;
        if (ha1Var != null) {
            ha1Var.a();
        }
    }

    @Override // bk9
    public final void p() {
        switch (this.a) {
            case 3:
                sj9 sj9Var = (sj9) this.b;
                bn9 bn9Var = sj9Var.P;
                if (bn9Var != null) {
                    bn9Var.a.Z3(sj9Var.a);
                    break;
                }
                break;
            default:
                eo9 eo9Var = (eo9) this.b;
                an9 an9Var = eo9Var.O;
                if (an9Var != null) {
                    an9Var.a.Z3(eo9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // ikc
    public final boolean r() {
        return ((e3a) this.b).W.i != null;
    }

    @Override // bk9
    public final void r1(int i, int i2) {
        ul9 ul9Var;
        ul9 ul9Var2;
        switch (this.a) {
            case 3:
                bn9 bn9Var = ((sj9) this.b).P;
                if (bn9Var != null && (ul9Var = bn9Var.a.R3) != null) {
                    ul9Var.f(i, i2);
                    break;
                }
                break;
            default:
                an9 an9Var = ((eo9) this.b).O;
                if (an9Var != null && (ul9Var2 = an9Var.a.R3) != null) {
                    ul9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // ikc
    public final void s(boolean z, float[] fArr) {
        ((e3a) this.b).W.d(z, fArr);
    }

    @Override // xlc
    public final int t(View view) {
        return jc9.y(view) - ((ViewGroup.MarginLayoutParams) ((kc9) view.getLayoutParams())).topMargin;
    }

    @Override // vk9
    public final void u(wk9 wk9Var, int i, int i2) {
        pm9 pm9Var;
        erb textSelectionHelper;
        qq9 qq9Var = (qq9) this.b;
        if (qq9Var.H || i == i2 || (pm9Var = qq9Var.F) == null || (textSelectionHelper = pm9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == qq9Var) {
            return;
        }
        qq9Var.post(new tz0((Object) this, (Object) wk9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // fn9
    public final void v(gn9 gn9Var, View view) {
        ql9 ql9Var = (ql9) this.b;
        ix5 K = ix5.K(ql9Var, view);
        K.b0 = true;
        ql9Var.getParentActivity();
        ql9Var.getResourceProvider();
        ql9Var.y0 = un9.b(K, ql9Var, gn9Var, false);
    }

    @Override // fn9
    public final void w() {
        ql9 ql9Var = (ql9) this.b;
        ql9Var.y0(false, true);
        int i = ql9Var.J0;
        ql9Var.B0(i != 2 ? i : 0, true);
    }

    public final void y(gs9 gs9Var) {
        t2c t2cVar = (t2c) this.b;
        t2cVar.b = gs9Var;
        Iterator it = ((LinkedList) t2cVar.c).iterator();
        while (it.hasNext()) {
            ((mcd) it.next()).b();
        }
        ((LinkedList) t2cVar.c).clear();
    }

    @Override // vk9
    public final boolean z(wk9 wk9Var) {
        return false;
    }

    public /* synthetic */ ac9(zdd zddVar, sh0 sh0Var) {
        this.a = (byte) 25;
        this.b = sh0Var;
    }

    @Override // fx4
    public final void C() {
    }

    @Override // vk9
    public final void I() {
    }

    @Override // fn9
    public final void j() {
    }

    @Override // n3a
    public final void x() {
    }

    public ac9(l6e l6eVar) {
        this.a = (byte) 29;
        Charset charset = qde.a;
        this.b = l6eVar;
        l6eVar.a = this;
    }

    public /* synthetic */ ac9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ac9(ArrayList arrayList) {
        this.a = (byte) 14;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // vk9
    public final void W(wk9 wk9Var) {
    }

    @Override // k0a
    public final void a2(ArrayList arrayList) {
    }

    @Override // fx4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // fn9
    public final void q(int i) {
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
    }

    @Override // fn9
    public final void g(wk9 wk9Var, boolean z) {
    }
}
