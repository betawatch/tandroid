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
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class e59 implements loc, yl9, bp9, sm9, ga4, vmc, i2a, m5a, qr5, iy4, f9, ad8, hg9, OnSuccessListener {
    public final /* synthetic */ byte a;
    public Object b;

    public e59(Context context) {
        boolean isEmpty;
        this.a = (byte) 18;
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
                K();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // loc
    public final int A() {
        return ((fe9) this.b).F();
    }

    @Override // ga4
    public final void B() {
        ((ga4) this.b).B();
    }

    @Override // bp9
    public final ny5 C(View view) {
        return ny5.K((nn9) this.b, view);
    }

    @Override // yl9
    public final void C1() {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null) {
                    dp9 dp9Var = xo9Var.a;
                    rn9 rn9Var = dp9Var.R3;
                    if (rn9Var != null) {
                        rn9Var.g();
                    }
                    dp9Var.p3.onContentChanged();
                    break;
                }
                break;
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null) {
                    dp9 dp9Var2 = wo9Var.a;
                    rn9 rn9Var2 = dp9Var2.R3;
                    if (rn9Var2 != null) {
                        rn9Var2.g();
                    }
                    dp9Var2.p3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // ad8
    public final Object D(zk9 zk9Var) {
        kz9 kz9Var = (kz9) this.b;
        kz9Var.a = zk9Var;
        return kz9Var;
    }

    @Override // i2a
    public final boolean D1(int i) {
        return i == ((cla) this.b).r;
    }

    @Override // bp9
    public final void E() {
        nn9 nn9Var = (nn9) this.b;
        nn9Var.E0();
        bk3 bk3Var = nn9Var.z0;
        if (bk3Var == null) {
            return;
        }
        bk3Var.setLocked(nn9Var.j0());
    }

    @Override // i2a
    public final lm6 E0() {
        return null;
    }

    @Override // sm9
    public final boolean F(tm9 tm9Var) {
        return false;
    }

    @Override // yl9
    public final mtb F0() {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null) {
                    return xo9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null) {
                    return wo9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // bp9
    public final void H(ap9 ap9Var, View view) {
        nn9 nn9Var = (nn9) this.b;
        ny5 K = ny5.K(nn9Var, view);
        K.g0 = true;
        nn9Var.y0 = qp9.c(K, nn9Var, nn9Var.getParentActivity(), nn9Var.getResourceProvider(), ap9Var, false);
    }

    @Override // loc
    public final int I() {
        fe9 fe9Var = (fe9) this.b;
        return fe9Var.n - fe9Var.B();
    }

    @Override // sm9
    public final void J(CharSequence charSequence) {
        lo9 lo9Var = ((ls9) this.b).F;
        if (lo9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        lo9Var.a.A4(charSequence.toString());
    }

    public final synchronized void K() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // sm9
    public final void M(Editable editable) {
        ls9 ls9Var = (ls9) this.b;
        kl0 kl0Var = ls9Var.a;
        if (kl0Var != null) {
            kl0Var.s = true;
            kl0Var.r = ls9Var.r.r2;
        }
        ls9Var.w();
        lo9 lo9Var = ls9Var.F;
        if (lo9Var == null || ls9Var.a == null) {
            return;
        }
        lo9Var.a();
    }

    @Override // yl9
    public final void M0(CharSequence charSequence) {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null && charSequence != null && charSequence.length() > 0) {
                    xo9Var.a.A4(charSequence.toString());
                    break;
                }
                break;
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null && charSequence != null && charSequence.length() > 0) {
                    wo9Var.a.A4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    public final void N(du9 du9Var) {
        c5c c5cVar = (c5c) this.b;
        c5cVar.b = du9Var;
        Iterator it = ((LinkedList) c5cVar.c).iterator();
        while (it.hasNext()) {
            ((afd) it.next()).b();
        }
        ((LinkedList) c5cVar.c).clear();
    }

    public final void O(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // loc
    public final View Q(int i) {
        return ((fe9) this.b).q(i);
    }

    @Override // sm9
    public final boolean R(boolean z) {
        return false;
    }

    @Override // loc
    public final int T(View view) {
        return fe9.v(view) + ((ViewGroup.MarginLayoutParams) ((ge9) view.getLayoutParams())).bottomMargin;
    }

    @Override // yl9
    public final ltb V0() {
        switch (this.a) {
            case 5:
                return (ol9) this.b;
            default:
                return (aq9) this.b;
        }
    }

    @Override // bp9
    public final boolean a(float f) {
        nn9 nn9Var = (nn9) this.b;
        FrameLayout frameLayout = nn9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        nn9Var.z0(z, true);
        return z;
    }

    @Override // yl9
    public final kl0 a1() {
        switch (this.a) {
            case 5:
                return ((ol9) this.b).a;
            default:
                return ((aq9) this.b).a;
        }
    }

    @Override // hg9
    public final void accept(Object obj, Object obj2) {
        mgd mgdVar = new mgd((TaskCompletionSource) obj2);
        jhd jhdVar = (jhd) ((pgd) obj).k();
        gi0 gi0Var = (gi0) this.b;
        Parcel e = jhdVar.e();
        int i = ugd.a;
        e.writeStrongBinder(mgdVar);
        ugd.c(e, gi0Var);
        jhdVar.f(e, 1);
    }

    @Override // bp9
    public final void b(zs9 zs9Var, String str) {
        nn9 nn9Var = (nn9) this.b;
        c5c c5cVar = nn9Var.A0;
        if (c5cVar == null) {
            c5cVar = new c5c(new pl9(this, (byte) 2), nn9Var.getResourceProvider());
            nn9Var.A0 = c5cVar;
        }
        c5cVar.e(zs9Var, str);
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        u89 y;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (y = imageReceiver.y()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        y.J(0, false, false);
        pl.e3(new am1(y, b));
        zArr[0] = true;
    }

    @Override // bp9
    public final void c(int i) {
        ((nn9) this.b).q0(74, i);
    }

    @Override // i2a
    public final lm6 c1() {
        return null;
    }

    @Override // bp9
    public final void d() {
        nn9 nn9Var = (nn9) this.b;
        ro9 ro9Var = nn9Var.Q.v3;
        nn9Var.C0((ro9Var != null && ro9Var.w() && nn9Var.Q.K4()) ? 1 : 0, true);
        nn9Var.D0();
        nn9Var.B0();
    }

    @Override // yl9
    public final void e(tm9 tm9Var) {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null) {
                    dp9 dp9Var = xo9Var.a;
                    dp9Var.o4(tm9Var);
                    dp9Var.p3.g(tm9Var, true);
                    break;
                }
                break;
            case 6:
            default:
                lo9 lo9Var = ((ls9) this.b).F;
                if (lo9Var != null) {
                    dp9 dp9Var2 = lo9Var.a;
                    dp9Var2.o4(tm9Var);
                    dp9Var2.p3.g(tm9Var, true);
                    break;
                }
                break;
            case 7:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null) {
                    dp9 dp9Var3 = wo9Var.a;
                    dp9Var3.o4(tm9Var);
                    dp9Var3.p3.g(tm9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // ga4
    public final j9c e0(int i, int i2) {
        j9c e0 = ((ga4) this.b).e0(i, i2);
        return i2 != 1 ? e0 : new ey9(e0);
    }

    @Override // yl9
    public final boolean e1() {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null && xo9Var.a.b5()) {
                    break;
                }
                break;
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null && wo9Var.a.b5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // bp9
    public final void f() {
        nn9 nn9Var = (nn9) this.b;
        nn9Var.J0 = nn9Var.L0;
        nn9Var.z0(false, false);
        nn9Var.C0(2, true);
    }

    @Override // m5a
    public final CharSequence getContentDescription() {
        zjc zjcVar;
        gua guaVar = (gua) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(guaVar.s)) {
                sb.append(guaVar.s);
            }
            fua fuaVar = guaVar.r;
            if (fuaVar != null && (zjcVar = fuaVar.e) != null) {
                CharSequence charSequence = (CharSequence) zjcVar.g(0, Integer.valueOf(guaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) guaVar.r.e.g(-1, Integer.valueOf(guaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) guaVar.r.e.g(1, Integer.valueOf(guaVar.r.a()));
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
            ef4.g(th, true);
            return guaVar.s;
        }
    }

    @Override // yl9
    public final void h2() {
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null) {
                    xo9Var.a.c4();
                    break;
                }
                break;
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null) {
                    wo9Var.a.c4();
                    break;
                }
                break;
        }
    }

    public final void i(yf9 yf9Var) {
        for (int i = 0; i < yf9Var.d; i++) {
            ((HashSet) this.b).add(new bga(((Integer) yf9Var.get(i)).intValue()));
        }
    }

    @Override // m5a
    public final int i0() {
        fua fuaVar = ((gua) this.b).r;
        if (fuaVar == null) {
            return 0;
        }
        return fuaVar.c != null ? (r0.length - 1) * fuaVar.d : fuaVar.a() - fuaVar.b();
    }

    @Override // sm9
    public final boolean j() {
        ls9 ls9Var = (ls9) this.b;
        lo9 lo9Var = ls9Var.F;
        if (lo9Var == null || ls9Var.a == null) {
            return false;
        }
        return lo9Var.a.b5();
    }

    @Override // vmc
    public final boolean k() {
        return ((d5a) this.b).W.i != null;
    }

    @Override // bp9
    public final void m(kl0 kl0Var) {
        nn9 nn9Var = (nn9) this.b;
        if (kl0Var != null && (kl0Var.b instanceof TL_iv.pageBlockMap) && pl.J1(nn9Var)) {
            w22 w22Var = new w22(nn9Var.getParentActivity(), nn9Var, false, false, false, nn9Var.getResourceProvider());
            w22Var.d3 = new yrf((byte) 24);
            w22Var.Q0 = true;
            w22Var.B2.setVisibility(8);
            w22Var.v4 = new wa8((Object) nn9Var, (Object) kl0Var, (Object) w22Var, (byte) 6);
            w22Var.v0();
            w22Var.show();
        }
    }

    @Override // ga4
    public final void m0(s5a s5aVar) {
        ((ga4) this.b).m0(s5aVar);
    }

    @Override // m5a
    public final void n(boolean z, float f) {
        int round;
        gua guaVar = (gua) this.b;
        fua fuaVar = guaVar.r;
        if (fuaVar == null || guaVar.n == null) {
            return;
        }
        if (fuaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), guaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), guaVar.r.c.length - 1, 0);
            int[] iArr = guaVar.r.c;
            round = Math.round(pl.W1(Math.round(((float) (length - Math.floor(length))) * guaVar.r.d) / guaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((guaVar.r.a() - guaVar.r.b()) * f) + fuaVar.b());
        }
        int i = guaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = guaVar.f;
        if (i2 != round) {
            if (guaVar.c(i2) != guaVar.c(round)) {
                pl.Y3(guaVar.e);
            }
            guaVar.f = round;
            guaVar.e(round, true);
            fkc fkcVar = guaVar.n;
            if (fkcVar != null) {
                fkcVar.a(Integer.valueOf(guaVar.f));
            }
        }
    }

    @Override // i2a
    public final void o(int i) {
        cla claVar = (cla) this.b;
        fla flaVar = claVar.L;
        claVar.s = i;
        if (claVar.w != i) {
            claVar.d.clear();
        }
        int i2 = claVar.K;
        if (claVar.b() != 0 || claVar.e.e() || claVar.J) {
            flaVar.o2.b(i2);
        } else {
            flaVar.H1.e(false, true);
        }
        claVar.f();
        int i3 = fla.P2;
        flaVar.y0(true);
    }

    @Override // bp9
    public final void onContentChanged() {
        nn9 nn9Var = (nn9) this.b;
        if (nn9Var.z0 != null) {
            boolean o3 = nn9Var.Q.o3();
            nn9Var.M0 = o3;
            nn9Var.z0.h(o3);
            nn9Var.z0.invalidate();
        }
        bk3 bk3Var = nn9Var.z0;
        if (bk3Var != null) {
            bk3Var.setLocked(nn9Var.j0());
        }
        Runnable runnable = nn9Var.N0;
        pl.r(runnable);
        pl.f3(runnable, 1000L);
    }

    @Override // iy4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((cyb) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // iy4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        cyb cybVar = (cyb) this.b;
        Scroller scroller = cybVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        cybVar.c.fling((int) cybVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) cybVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        cybVar.z0.postInvalidate();
        return true;
    }

    @Override // iy4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        cyb cybVar = (cyb) this.b;
        Scroller scroller = cybVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        cybVar.Z1 = Utilities.i(cybVar.Z1 + f, cybVar.Y1, 0.0f);
        cybVar.X0();
        cybVar.z0.invalidate();
        return true;
    }

    @Override // iy4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        yqd yqdVar = (yqd) this.b;
        yqdVar.h = (bha) obj;
        ua1 ua1Var = yqdVar.g;
        if (ua1Var != null) {
            ua1Var.a();
        }
    }

    @Override // sm9
    public final void p(int i, int i2) {
        rn9 rn9Var;
        ls9 ls9Var = (ls9) this.b;
        lo9 lo9Var = ls9Var.F;
        if (lo9Var == null || ls9Var.a == null || (rn9Var = lo9Var.a.R3) == null) {
            return;
        }
        rn9Var.f(i, i2);
    }

    @Override // yl9
    public final void p1(int i, int i2) {
        rn9 rn9Var;
        rn9 rn9Var2;
        switch (this.a) {
            case 5:
                xo9 xo9Var = ((ol9) this.b).P;
                if (xo9Var != null && (rn9Var = xo9Var.a.R3) != null) {
                    rn9Var.f(i, i2);
                    break;
                }
                break;
            default:
                wo9 wo9Var = ((aq9) this.b).O;
                if (wo9Var != null && (rn9Var2 = wo9Var.a.R3) != null) {
                    rn9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // yl9
    public final void q() {
        switch (this.a) {
            case 5:
                ol9 ol9Var = (ol9) this.b;
                xo9 xo9Var = ol9Var.P;
                if (xo9Var != null) {
                    xo9Var.a.Z3(ol9Var.a);
                    break;
                }
                break;
            default:
                aq9 aq9Var = (aq9) this.b;
                wo9 wo9Var = aq9Var.O;
                if (wo9Var != null) {
                    wo9Var.a.Z3(aq9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // loc
    public final int r(View view) {
        return fe9.y(view) - ((ViewGroup.MarginLayoutParams) ((ge9) view.getLayoutParams())).topMargin;
    }

    @Override // sm9
    public final void s(tm9 tm9Var, int i, int i2) {
        lo9 lo9Var;
        mtb textSelectionHelper;
        ls9 ls9Var = (ls9) this.b;
        if (ls9Var.H || i == i2 || (lo9Var = ls9Var.F) == null || (textSelectionHelper = lo9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == ls9Var) {
            return;
        }
        ls9Var.post(new g01((Object) this, (Object) tm9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // bp9
    public final void u(cp9 cp9Var, View view) {
        nn9 nn9Var = (nn9) this.b;
        ny5 K = ny5.K(nn9Var, view);
        K.g0 = true;
        nn9Var.getParentActivity();
        nn9Var.getResourceProvider();
        nn9Var.y0 = qp9.b(K, nn9Var, cp9Var, false);
    }

    @Override // vmc
    public final void v(boolean z, float[] fArr) {
        ((d5a) this.b).W.d(z, fArr);
    }

    @Override // sm9
    public final boolean w(tm9 tm9Var) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: ki2 | nr4 -> 0x0653, TryCatch #2 {ki2 | nr4 -> 0x0653, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oo3 y(aj2 aj2Var) {
        zk4 zk4Var;
        zk4 zk4Var2;
        zk4 zk4Var3;
        float f;
        float f2;
        tj tjVar;
        float f3;
        float f4;
        float f5;
        byte b;
        bl9[] bl9VarArr;
        ki2 ki2Var;
        qk0 qk0Var;
        int i;
        ub3 ub3Var;
        int i2;
        fcf fcfVar;
        oo3 oo3Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        p35 p35Var = (p35) this.b;
        qk0 qk0Var2 = (qk0) aj2Var.c;
        if (qk0Var2 == null) {
            qk0Var2 = ((z17) aj2Var.b).J();
            aj2Var.c = qk0Var2;
        }
        ghd ghdVar = new ghd(qk0Var2);
        int i7 = 0;
        bl4 bl4Var = new bl4(qk0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) bl4Var.c;
        int i8 = qk0Var2.b;
        int i9 = qk0Var2.a;
        int i10 = (i8 * 3) / 388;
        int i11 = 3;
        if (i10 < 3) {
            i10 = 3;
        }
        char c = 5;
        int[] iArr = new int[5];
        int i12 = i10 - 1;
        boolean z2 = false;
        while (true) {
            int i13 = 4;
            char c2 = c;
            int i14 = 1;
            if (i12 >= i8 || z2) {
                break;
            }
            Arrays.fill(iArr, i7);
            int i15 = i11;
            int i16 = i7;
            while (i16 < i9) {
                int i17 = i7 & 1;
                if (qk0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!bl4.s(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (bl4Var.w(i12, i16, iArr)) {
                        if (bl4Var.a) {
                            z2 = bl4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                zk4 zk4Var4 = null;
                                while (true) {
                                    if (i19 >= size) {
                                        i4 = i13;
                                        i5 = 2;
                                        i6 = 0;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i19);
                                    i19++;
                                    i4 = i13;
                                    zk4 zk4Var5 = (zk4) obj;
                                    int i20 = size;
                                    if (zk4Var5.d >= 2) {
                                        if (zk4Var4 != null) {
                                            bl4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(zk4Var4.a - zk4Var5.a) - Math.abs(zk4Var4.b - zk4Var5.b))) / 2;
                                            break;
                                        }
                                        zk4Var4 = zk4Var5;
                                    }
                                    i13 = i4;
                                    size = i20;
                                }
                            } else {
                                i4 = i13;
                                i6 = 0;
                                i5 = 2;
                            }
                            if (i6 > iArr[i5]) {
                                i12 += (i6 - r8) - 2;
                                i16 = i9 - 1;
                            }
                        }
                        i7 = 0;
                        Arrays.fill(iArr, 0);
                        i10 = i5;
                    } else {
                        i4 = i13;
                        iArr[0] = iArr[2];
                        iArr[1] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = 1;
                        iArr[i4] = 0;
                    }
                    i7 = i15;
                } else {
                    i4 = i13;
                    i7++;
                    iArr[i7] = iArr[i7] + 1;
                }
                i16++;
                i13 = i4;
                i14 = 1;
            }
            if (bl4.s(iArr) && bl4Var.w(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (bl4Var.a) {
                    z2 = bl4Var.x();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw bt7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((zk4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, bl4.e);
        zk4[] zk4VarArr = new zk4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            zk4 zk4Var6 = (zk4) arrayList2.get(i22);
            float f6 = zk4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                zk4 zk4Var7 = (zk4) arrayList2.get(i24);
                double K = bl4.K(zk4Var6, zk4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    zk4 zk4Var8 = (zk4) arrayList2.get(i25);
                    if (zk4Var8.c <= 1.4f * f6) {
                        double K2 = bl4.K(zk4Var7, zk4Var8);
                        double K3 = bl4.K(zk4Var6, zk4Var8);
                        if (K < K2) {
                            if (K2 <= K3) {
                                K3 = K2;
                                K2 = K3;
                            } else if (K >= K3) {
                                d = K3;
                                K3 = K;
                                abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                if (abs >= d2) {
                                    zk4VarArr[0] = zk4Var6;
                                    zk4VarArr[1] = zk4Var7;
                                    zk4VarArr[2] = zk4Var8;
                                    d2 = abs;
                                }
                            }
                            d = K;
                            abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (K2 < K3) {
                                d = K2;
                                if (K < K3) {
                                    K2 = K3;
                                    K3 = K;
                                    abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = K3;
                                K3 = K2;
                            }
                            K2 = K;
                            abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw bt7.a();
        }
        float a = bl9.a(zk4VarArr[0], zk4VarArr[1]);
        float a2 = bl9.a(zk4VarArr[1], zk4VarArr[2]);
        float a3 = bl9.a(zk4VarArr[0], zk4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            zk4Var = zk4VarArr[0];
            zk4Var2 = zk4VarArr[1];
            zk4Var3 = zk4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            zk4Var = zk4VarArr[2];
            zk4Var2 = zk4VarArr[0];
            zk4Var3 = zk4VarArr[1];
        } else {
            zk4Var = zk4VarArr[1];
            zk4Var2 = zk4VarArr[0];
            zk4Var3 = zk4VarArr[2];
        }
        float f7 = zk4Var.a;
        float f8 = zk4Var.b;
        if (wx6.B(zk4Var2.a, f7, zk4Var3.b - f8, (zk4Var2.b - f8) * (zk4Var3.a - f7)) < 0.0f) {
            zk4 zk4Var9 = zk4Var3;
            zk4Var3 = zk4Var2;
            zk4Var2 = zk4Var9;
        }
        zk4VarArr[0] = zk4Var2;
        zk4VarArr[1] = zk4Var;
        zk4VarArr[2] = zk4Var3;
        float G0 = ghdVar.G0(zk4Var, zk4Var3);
        float f9 = zk4Var.a;
        float f10 = zk4Var3.b;
        float f11 = zk4Var3.a;
        float G02 = ghdVar.G0(zk4Var, zk4Var2);
        float f12 = zk4Var2.b;
        float f13 = zk4Var2.a;
        float f14 = (G02 + G0) / 2.0f;
        if (f14 < 1.0f) {
            throw bt7.a();
        }
        float a4 = bl9.a(zk4Var, zk4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = bl9.a(zk4Var, zk4Var2) / f14;
        int i27 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i26) / 2;
        int i28 = i27 + 7;
        int i29 = i28 & 3;
        if (i29 == 0) {
            i28 = i27 + 8;
        } else if (i29 == 2) {
            i28 = i27 + 6;
        } else if (i29 == 3) {
            i28 = i27 + 5;
        }
        int i30 = i28;
        int[] iArr2 = nlc.e;
        if (i30 % 4 != 1) {
            throw nr4.a();
        }
        try {
            nlc c3 = nlc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int A = (int) tg4.A(f15, f9, f17, f9);
                int A2 = (int) tg4.A(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        tjVar = ghdVar.I0(f14, i32, A, A2);
                        break;
                    } catch (bt7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            tjVar = null;
            float f18 = i30 - 3.5f;
            if (tjVar != null) {
                f3 = tjVar.a;
                f4 = tjVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = zk4Var.a;
            float f21 = zk4Var.b;
            float f22 = zk4Var3.a;
            float f23 = zk4Var3.b;
            float f24 = zk4Var2.a;
            float f25 = zk4Var2.b;
            kd8 a6 = kd8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            tj tjVar2 = tjVar;
            float f26 = a6.e;
            float f27 = a6.i;
            float f28 = f26 * f27;
            float f29 = a6.f;
            float f30 = a6.h;
            float f31 = f28 - (f29 * f30);
            float f32 = a6.g;
            float f33 = f29 * f32;
            float f34 = a6.d;
            float f35 = f33 - (f34 * f27);
            float f36 = (f34 * f30) - (f26 * f32);
            float f37 = a6.c;
            float f38 = f37 * f30;
            float f39 = a6.b;
            float f40 = f38 - (f39 * f27);
            float f41 = a6.a;
            float f42 = (f27 * f41) - (f37 * f32);
            float f43 = (f32 * f39) - (f30 * f41);
            float f44 = (f39 * f29) - (f37 * f26);
            float f45 = (f37 * f34) - (f29 * f41);
            float f46 = (f41 * f26) - (f39 * f34);
            kd8 a7 = kd8.a(f20, f21, f22, f23, f3, f19, f24, f25);
            float f47 = a7.a;
            float f48 = a7.d;
            float f49 = a7.g;
            float f50 = (f49 * f44) + (f48 * f40) + (f47 * f31);
            float f51 = (f49 * f45) + (f48 * f42) + (f47 * f35);
            float f52 = (f49 * f46) + (f48 * f43) + (f47 * f36);
            float f53 = a7.b;
            float f54 = a7.e;
            float f55 = a7.h;
            float f56 = (f55 * f44) + (f54 * f40) + (f53 * f31);
            float f57 = (f55 * f45) + (f54 * f42) + (f53 * f35);
            float f58 = (f55 * f46) + (f54 * f43) + (f53 * f36);
            float f59 = a7.c;
            float f60 = a7.f;
            float f61 = a7.i;
            float f62 = (f44 * f61) + (f40 * f60) + (f31 * f59);
            float f63 = (f45 * f61) + (f42 * f60) + (f35 * f59);
            float f64 = (f61 * f46) + (f60 * f43) + (f59 * f36);
            if (i30 <= 0 || i30 <= 0) {
                throw bt7.a();
            }
            qk0 qk0Var3 = new qk0(i30, i30);
            int i33 = i30 << 1;
            zk4 zk4Var10 = zk4Var;
            float[] fArr = new float[i33];
            int i34 = 0;
            while (i34 < i30) {
                int i35 = i30;
                float f65 = i34 + 0.5f;
                int i36 = 0;
                while (i36 < i33) {
                    int i37 = i36;
                    fArr[i37] = (i37 / 2) + 0.5f;
                    fArr[i37 + 1] = f65;
                    i36 = i37 + 2;
                }
                int i38 = i33 - 1;
                zk4 zk4Var11 = zk4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    zk4 zk4Var12 = zk4Var3;
                    float h = zt2.h(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / h;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / h;
                    i39 = i41 + 2;
                    zk4Var3 = zk4Var12;
                }
                zk4 zk4Var13 = zk4Var3;
                int i42 = qk0Var2.b;
                float f68 = f63;
                int i43 = 0;
                boolean z3 = true;
                while (i43 < i38 && z3) {
                    int i44 = (int) fArr[i43];
                    int i45 = i43 + 1;
                    int i46 = i38;
                    int i47 = (int) fArr[i45];
                    int i48 = i43;
                    if (i44 < -1 || i44 > i9 || i47 < -1 || i47 > i42) {
                        throw bt7.a();
                    }
                    if (i44 == -1) {
                        fArr[i48] = 0.0f;
                    } else if (i44 == i9) {
                        fArr[i48] = i9 - 1;
                    } else {
                        z = false;
                        if (i47 != -1) {
                            fArr[i45] = 0.0f;
                        } else if (i47 == i42) {
                            fArr[i45] = i42 - 1;
                        } else {
                            z3 = z;
                            i43 = i48 + 2;
                            i38 = i46;
                        }
                        z3 = true;
                        i43 = i48 + 2;
                        i38 = i46;
                    }
                    z = true;
                    if (i47 != -1) {
                    }
                    z3 = true;
                    i43 = i48 + 2;
                    i38 = i46;
                }
                int i49 = i33 - 2;
                boolean z4 = true;
                while (i49 >= 0 && z4) {
                    int i50 = (int) fArr[i49];
                    int i51 = i49 + 1;
                    int i52 = i49;
                    int i53 = (int) fArr[i51];
                    if (i50 < -1 || i50 > i9 || i53 < -1 || i53 > i42) {
                        throw bt7.a();
                    }
                    if (i50 == -1) {
                        fArr[i52] = 0.0f;
                    } else if (i50 == i9) {
                        fArr[i52] = i9 - 1;
                    } else {
                        z4 = false;
                        if (i53 != -1) {
                            fArr[i51] = 0.0f;
                        } else if (i53 == i42) {
                            fArr[i51] = i42 - 1;
                        } else {
                            i49 = i52 - 2;
                        }
                        z4 = true;
                        i49 = i52 - 2;
                    }
                    z4 = true;
                    if (i53 != -1) {
                    }
                    z4 = true;
                    i49 = i52 - 2;
                }
                for (int i54 = 0; i54 < i33; i54 += 2) {
                    try {
                        if (qk0Var2.b((int) fArr[i54], (int) fArr[i54 + 1])) {
                            qk0Var3.c(i54 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw bt7.a();
                    }
                }
                i34++;
                i30 = i35;
                zk4Var2 = zk4Var11;
                f63 = f68;
                zk4Var3 = zk4Var13;
            }
            zk4 zk4Var14 = zk4Var2;
            zk4 zk4Var15 = zk4Var3;
            if (tjVar2 == null) {
                b = 3;
                bl9VarArr = new bl9[]{zk4Var14, zk4Var10, zk4Var15};
            } else {
                b = 3;
                bl9VarArr = new bl9[]{zk4Var14, zk4Var10, zk4Var15, tjVar2};
            }
            bl9[] bl9VarArr2 = bl9VarArr;
            bl4 bl4Var2 = new bl4(qk0Var3, b);
            try {
                ub3Var = p35Var.M(bl4Var2);
            } catch (ki2 e) {
                ki2Var = e;
                e = null;
                try {
                    bl4Var2.E();
                    bl4Var2.c = null;
                    bl4Var2.d = null;
                    bl4Var2.a = true;
                    bl4Var2.D();
                    bl4Var2.C();
                    qk0Var = (qk0) bl4Var2.b;
                    i = 0;
                    while (i < qk0Var.a) {
                        int i55 = i + 1;
                        for (int i56 = i55; i56 < qk0Var.b; i56++) {
                            if (qk0Var.b(i, i56) != qk0Var.b(i56, i)) {
                                qk0Var.a(i56, i);
                                qk0Var.a(i, i56);
                            }
                        }
                        i = i55;
                    }
                    ub3 M = p35Var.M(bl4Var2);
                    M.e = new fcf((byte) 24);
                    ub3Var = M;
                    i2 = ub3Var.f;
                    fcfVar = ub3Var.e;
                    if (fcfVar != null) {
                    }
                    oo3Var = new oo3(ub3Var.a, bl9VarArr2);
                    arrayList = ub3Var.b;
                    if (arrayList != null) {
                    }
                    str = ub3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        oo3Var.D(al9.d, Integer.valueOf(i3));
                        oo3Var.D(al9.e, Integer.valueOf(i2));
                    }
                    oo3Var.D(al9.c, ub3Var.d);
                    oo3Var.D(al9.f, "]Q" + ((int) ub3Var.h));
                    return oo3Var;
                } catch (ki2 | nr4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw ki2Var;
                }
            } catch (nr4 e2) {
                e = e2;
                ki2Var = null;
                bl4Var2.E();
                bl4Var2.c = null;
                bl4Var2.d = null;
                bl4Var2.a = true;
                bl4Var2.D();
                bl4Var2.C();
                qk0Var = (qk0) bl4Var2.b;
                i = 0;
                while (i < qk0Var.a) {
                }
                ub3 M2 = p35Var.M(bl4Var2);
                M2.e = new fcf((byte) 24);
                ub3Var = M2;
                i2 = ub3Var.f;
                fcfVar = ub3Var.e;
                if (fcfVar != null) {
                }
                oo3Var = new oo3(ub3Var.a, bl9VarArr2);
                arrayList = ub3Var.b;
                if (arrayList != null) {
                }
                str = ub3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                oo3Var.D(al9.c, ub3Var.d);
                oo3Var.D(al9.f, "]Q" + ((int) ub3Var.h));
                return oo3Var;
            }
            i2 = ub3Var.f;
            fcfVar = ub3Var.e;
            if (fcfVar != null) {
                fcfVar.getClass();
                if (bl9VarArr2.length >= 3) {
                    bl9 bl9Var = bl9VarArr2[0];
                    bl9VarArr2[0] = bl9VarArr2[2];
                    bl9VarArr2[2] = bl9Var;
                }
            }
            oo3Var = new oo3(ub3Var.a, bl9VarArr2);
            arrayList = ub3Var.b;
            if (arrayList != null) {
                oo3Var.D(al9.a, arrayList);
            }
            str = ub3Var.c;
            if (str != null) {
                oo3Var.D(al9.b, str);
            }
            if (i2 >= 0 && (i3 = ub3Var.g) >= 0) {
                oo3Var.D(al9.d, Integer.valueOf(i3));
                oo3Var.D(al9.e, Integer.valueOf(i2));
            }
            oo3Var.D(al9.c, ub3Var.d);
            oo3Var.D(al9.f, "]Q" + ((int) ub3Var.h));
            return oo3Var;
        } catch (IllegalArgumentException unused4) {
            throw nr4.a();
        }
    }

    @Override // bp9
    public final void z() {
        nn9 nn9Var = (nn9) this.b;
        nn9Var.z0(false, true);
        int i = nn9Var.J0;
        nn9Var.C0(i != 2 ? i : 0, true);
    }

    @Override // sm9
    public final void G() {
    }

    @Override // iy4
    public final void h() {
    }

    @Override // bp9
    public final void l() {
    }

    @Override // m5a
    public final void x() {
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // sm9
    public final void P(tm9 tm9Var) {
    }

    @Override // i2a
    public final void Y1(ArrayList arrayList) {
    }

    @Override // iy4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // bp9
    public final void t(int i) {
    }

    @Override // bp9
    public final void g(tm9 tm9Var, boolean z) {
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }

    public /* synthetic */ e59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ e59(ogd ogdVar, gi0 gi0Var) {
        this.a = (byte) 27;
        this.b = gi0Var;
    }

    public e59(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = new HashSet();
                break;
            default:
                this.b = new p35((byte) 23);
                break;
        }
    }

    public /* synthetic */ e59(byte b, boolean z) {
        this.a = b;
    }

    public e59(ArrayList arrayList) {
        this.a = (byte) 16;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }
}
