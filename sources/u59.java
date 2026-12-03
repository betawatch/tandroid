// default package

import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class u59 implements rk9, rk2, ep4, c29, ke6, ayb, d4a, fd2, a67, a1a, v5d, xcd, gdd, bf9, qkd, wb6, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ u59(fw8 fw8Var) {
        this.a = (byte) 0;
        this.b = (oqd) fw8Var.b;
    }

    @Override // fd2
    public final boolean A1(om omVar) {
        return false;
    }

    @Override // a67
    public final boolean B(c67 c67Var, MenuItem menuItem) {
        return false;
    }

    @Override // rk9
    public final void B1() {
        sn9 sn9Var = ((gl9) this.b).T;
        if (sn9Var != null) {
            xn9 xn9Var = sn9Var.a;
            km9 km9Var = xn9Var.R3;
            if (km9Var != null) {
                km9Var.g();
            }
            xn9Var.p3.onContentChanged();
        }
    }

    @Override // a1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // a1a
    public final zl6 D0() {
        return null;
    }

    @Override // rk2
    public final void D1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // rk9
    public final yrb E0() {
        sn9 sn9Var = ((gl9) this.b).T;
        if (sn9Var == null) {
            return null;
        }
        return sn9Var.a.getTextSelectionHelper();
    }

    @Override // fd2
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f, float f2, boolean z) {
        pwb pwbVar = (pwb) this.b;
        ncb ncbVar = pwbVar.E;
        if (pwbVar.a()) {
            pwbVar.y = 0;
            ld2Var.invalidate();
            ol.r(ncbVar);
            ol.e3(ncbVar, 5000L);
        }
    }

    @Override // xcd
    public final void H1() {
        zcd zcdVar = (zcd) this.b;
        Iterator it = ((vs) zcdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((m35) it.next()).c();
        }
        zcdVar.o.G = Collections.EMPTY_SET;
    }

    @Override // rk2
    public final void I(float f, float f2) {
        qq9 qq9Var;
        fd2 fd2Var;
        switch (this.a) {
            case 5:
                op9 op9Var = (op9) this.b;
                np9 np9Var = op9Var.d0;
                if (np9Var != null && (fd2Var = (qq9Var = op9Var.a).F) != null) {
                    fd2Var.I0(qq9Var.E, np9Var.c);
                    break;
                }
                break;
            default:
                Runnable runnable = ((egc) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // fd2
    public final hj8 J1() {
        return null;
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // rk9
    public final void L0(CharSequence charSequence) {
        sn9 sn9Var = ((gl9) this.b).T;
        if (sn9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        sn9Var.a.B4(charSequence.toString());
    }

    @Override // fd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // fd2
    public final boolean M() {
        return false;
    }

    @Override // fd2
    public final String M0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int N() {
        return 0;
    }

    @Override // v5d
    public final String[] O0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // fd2
    public final int P(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // a67
    public final void Q1(c67 c67Var) {
        Toolbar toolbar = (Toolbar) this.b;
        b9 b9Var = toolbar.a.K;
        if (b9Var == null || !b9Var.h()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((us4) it.next()).a.t();
            }
        }
    }

    @Override // wb6
    public final void R(Object obj) {
        vb6 vb6Var;
        dy dyVar = ((nxd) this.b).b;
        synchronized (dyVar) {
            dyVar.b = false;
            vb6Var = ((xb6) dyVar.c).b;
        }
        if (vb6Var != null) {
            ((id4) dyVar.d).c(vb6Var, 2441);
        }
    }

    @Override // ke6
    public final void R0(ne6 ne6Var, long j, long j2, int i) {
        switch (this.a) {
            case 11:
                break;
            default:
                h38 h38Var = (h38) ne6Var;
                d8b d8bVar = (d8b) this.b;
                if (d8bVar.j) {
                    ie6 a = d8b.a(h38Var, j, j2);
                    wp wpVar = d8bVar.f;
                    wpVar.getClass();
                    wpVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // fd2
    public final boolean R1(s87 s87Var) {
        return true;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    @Override // rk9
    public final xrb S0() {
        return (gl9) this.b;
    }

    @Override // rk2
    public final boolean V0(float f, float f2) {
        switch (this.a) {
            case 5:
                op9 op9Var = (op9) this.b;
                np9 j0 = op9Var.j0(f, f2);
                if (j0 == null || j0.b) {
                    j0 = null;
                }
                op9Var.d0 = j0;
                return j0 != null;
            default:
                int M = ol.M(9.0f);
                RectF rectF = ((egc) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override // fd2
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override // rk2
    public final boolean W0(View view, float f, float f2) {
        switch (this.a) {
            case 5:
                op9 op9Var = (op9) this.b;
                if (op9Var.d0 != null) {
                    np9 j0 = op9Var.j0(f, f2);
                    np9 np9Var = op9Var.d0;
                    if (j0 == np9Var) {
                        qq9 qq9Var = op9Var.a;
                        fd2 fd2Var = qq9Var.F;
                        if (fd2Var != null) {
                            fd2Var.l0(qq9Var.E, np9Var.c);
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var) {
        return false;
    }

    @Override // ayb
    public final void X(boolean z, float f) {
        ((z9b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // rk9
    public final jl0 Y0() {
        return ((gl9) this.b).a;
    }

    @Override // rk2
    public final boolean Y1() {
        switch (this.a) {
            case 5:
                return true;
            default:
                return false;
        }
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    @Override // xcd
    public final void a() {
        zcd zcdVar = (zcd) this.b;
        ReentrantLock reentrantLock = zcdVar.a;
        reentrantLock.lock();
        try {
            zcdVar.m = new rcd(zcdVar, zcdVar.j, zcdVar.k, zcdVar.d, zcdVar.l, reentrantLock, zcdVar.c);
            zcdVar.m.H1();
            zcdVar.b.signalAll();
        } finally {
            zcdVar.a.unlock();
        }
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override // a1a
    public final zl6 a1() {
        return null;
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 25:
                u68 u68Var = (u68) obj3;
                ehd ehdVar = (ehd) obj;
                Bundle B = ehdVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                vgd vgdVar = new vgd((TaskCompletionSource) obj2, b2);
                try {
                    dof dofVar = (dof) ehdVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = jsd.a;
                    obtain.writeInt(1);
                    u68Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(vgdVar);
                    try {
                        dofVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    vgdVar.R(Status.h, null);
                    return;
                }
            default:
                hef hefVar = (hef) ((azd) obj).k();
                qvd qvdVar = new qvd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = hefVar.R();
                int i2 = asd.a;
                R.writeInt(1);
                ((nh6) obj3).writeToParcel(R, 0);
                asd.c(R, qvdVar);
                R.writeString(null);
                hefVar.V(R, 63);
                return;
        }
    }

    @Override // fd2
    public final boolean b() {
        return ((pwb) this.b).a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // qkd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(String str, long j, int i, bkd bkdVar, long j2, long j3) {
        int i2;
        Iterator it;
        yod yodVar = (yod) this.b;
        try {
            i2 = i;
            try {
                yodVar.a(new hod(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                ii6 ii6Var = ef9.k;
                Log.e(ii6Var.a, ii6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = yodVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = yodVar.q.i.iterator();
        while (it.hasNext()) {
            ((df9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // xcd
    public final hh0 c(hh0 hh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // fd2
    public final boolean c0() {
        return ((pwb) this.b).a();
    }

    @Override // ke6
    public final le6 c2(ne6 ne6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 11:
                ((e83) this.b).a.y(iOException);
                return n17.y;
            default:
                h38 h38Var = (h38) ne6Var;
                le6 le6Var = n17.y;
                d8b d8bVar = (d8b) this.b;
                if (d8bVar.j) {
                    int i2 = iOException instanceof hm5 ? ((hm5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        n17 n17Var = d8bVar.i;
                        n17Var.getClass();
                        n17Var.h0(null);
                        smb smbVar = d8bVar.h;
                        smbVar.getClass();
                        smbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) h38Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    amd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            b8b b8bVar = d8bVar.g;
                            if (b8bVar != null) {
                                long j4 = b8bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        smb smbVar2 = d8bVar.h;
                        smbVar2.getClass();
                        smbVar2.a.postDelayed(new c8b(d8bVar, b), j3);
                    } else {
                        z = true;
                    }
                    d8bVar.c.e(new q88(this, iOException, z));
                    ie6 a = d8b.a(h38Var, j, j2);
                    wp wpVar = d8bVar.f;
                    wpVar.getClass();
                    wpVar.s(a, 8, iOException, z);
                }
                return le6Var;
        }
    }

    @Override // v5d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) nz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // rk9
    public final boolean d1() {
        sn9 sn9Var = ((gl9) this.b).T;
        return sn9Var != null && sn9Var.a.c5();
    }

    @Override // rk9, ll9
    public final void e(ml9 ml9Var) {
        sn9 sn9Var = ((gl9) this.b).T;
        if (sn9Var != null) {
            xn9 xn9Var = sn9Var.a;
            xn9Var.p4(ml9Var);
            xn9Var.p3.g(ml9Var, true);
        }
    }

    @Override // rk2
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override // gdd
    public final void f(ru2 ru2Var) {
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            sedVar.l = ru2Var;
            sedVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ke6
    public final void f0(ne6 ne6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 11:
                e83 e83Var = (e83) this.b;
                synchronized (pod.b) {
                    z = pod.c;
                }
                if (z) {
                    e83Var.a();
                    return;
                } else {
                    e83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                h38 h38Var = (h38) ne6Var;
                if (((d8b) this.b).j) {
                    b8b b8bVar = (b8b) h38Var.f;
                    b8bVar.getClass();
                    d8b d8bVar = (d8b) this.b;
                    d8bVar.g = b8bVar;
                    d8bVar.c.e(new o2b((Object) this, (Object) b8bVar, (byte) 4));
                    d8b d8bVar2 = (d8b) this.b;
                    Uri uri = d8bVar2.d;
                    uri.getClass();
                    Uri uri2 = b8bVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || z8f.a(uri3)[0] == -1) ? z8f.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    d8bVar2.d = uri;
                    long j3 = b8bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    smb smbVar = ((d8b) this.b).h;
                    smbVar.getClass();
                    smbVar.a.postDelayed(new c8b((d8b) this.b, b), j3);
                    ie6 a = d8b.a(h38Var, j, j2);
                    wp wpVar = ((d8b) this.b).f;
                    wpVar.getClass();
                    wpVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // rk9
    public final void f2() {
        sn9 sn9Var = ((gl9) this.b).T;
        if (sn9Var != null) {
            sn9Var.a.d4();
        }
    }

    @Override // fd2
    public final boolean g() {
        return true;
    }

    @Override // gdd
    public final void g1(Bundle bundle) {
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = sedVar.k;
            if (bundle2 == null) {
                sedVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            sedVar.l = ru2.f;
            sedVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // d29
    public final Object get() {
        return new bfa((lfa) ((c29) this.b).get());
    }

    @Override // d4a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((hub) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // rk2
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // v5d
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) nz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // rk2
    public final void i(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // d4a
    public final int i0() {
        return ((hub) this.b).b;
    }

    @Override // fd2
    public final boolean i1() {
        return false;
    }

    @Override // fd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // fd2
    public final /* synthetic */ boolean j1(s87 s87Var) {
        return cq1.a(s87Var);
    }

    @Override // fd2
    public final boolean j2(ld2 ld2Var, s87 s87Var) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // ep4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fp4 fp4Var, wy2 wy2Var) {
        g2 g2Var;
        int i;
        px9 px9Var;
        if (wy2Var instanceof g2) {
            g2Var = (g2) wy2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                ffc ffcVar = ffc.a;
                if (i != 0) {
                    j4f.b(obj);
                    px9 px9Var2 = new px9(fp4Var, g2Var.getContext());
                    try {
                        g2Var.a = px9Var2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((zu4) this.b).invoke(px9Var2, g2Var);
                            sz2 sz2Var = sz2.a;
                            if (invoke != sz2Var) {
                                invoke = ffcVar;
                            }
                            if (invoke == sz2Var) {
                                return sz2Var;
                            }
                            px9Var = px9Var2;
                        } catch (Throwable th) {
                            th = th;
                            px9Var = px9Var2;
                            px9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    px9Var = g2Var.a;
                    try {
                        j4f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        px9Var.releaseIntercepted();
                        throw th;
                    }
                }
                px9Var.releaseIntercepted();
                return ffcVar;
            }
        }
        g2Var = new g2(this, wy2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        ffc ffcVar2 = ffc.a;
        if (i != 0) {
        }
        px9Var.releaseIntercepted();
        return ffcVar2;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final boolean k1(ld2 ld2Var, int i) {
        return i == ((pwb) this.b).y;
    }

    @Override // fd2
    public final zrb l2() {
        return null;
    }

    @Override // rk2
    public final void m(float f, float f2) {
        switch (this.a) {
            case 5:
                op9 op9Var = (op9) this.b;
                np9 j0 = op9Var.j0(f, f2);
                np9 np9Var = op9Var.d0;
                if (j0 != np9Var) {
                    np9Var = null;
                }
                op9Var.m0(np9Var);
                break;
        }
    }

    @Override // xcd
    public final boolean m1() {
        return true;
    }

    @Override // d4a
    public final void n(boolean z, float f) {
        ((hub) this.b).e.C0(Math.round((r0.b * f) + 0.0f), false);
    }

    public final int n2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        tx4 tx4Var = (tx4) this.b;
        if (iArr.length == 0) {
            yf8.d();
            return 0;
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i4 = 1;
            while (i4 < length && iArr[i4] == 0) {
                i4++;
            }
            if (i4 == length) {
                iArr2 = new int[]{0};
            } else {
                int i5 = length - i4;
                int[] iArr4 = new int[i5];
                System.arraycopy(iArr, i4, iArr4, 0, i5);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i];
        int i6 = 0;
        boolean z = true;
        while (i6 < i) {
            int i7 = tx4Var.a[(tx4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        tx4 tx4Var2 = tx4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = tx4Var.c(i7, i2) ^ iArr2[i9];
                    }
                }
                i3 = i2;
            }
            iArr5[(i - 1) - i6] = i3;
            if (i3 != 0) {
                z = false;
            }
            i6++;
            z = z;
        }
        if (z) {
            return 0;
        }
        ux4 ux4Var = new ux4(tx4Var, iArr5);
        ux4 a = tx4Var.a(i, 1);
        ux4 ux4Var2 = tx4Var.c;
        if (a.d() >= ux4Var.d()) {
            a = ux4Var;
            ux4Var = a;
        }
        ux4 ux4Var3 = tx4Var.d;
        ux4 ux4Var4 = a;
        ux4 ux4Var5 = ux4Var;
        ux4 ux4Var6 = ux4Var4;
        ux4 ux4Var7 = ux4Var2;
        while ((ux4Var6.d() << 1) >= i) {
            if (ux4Var6.e()) {
                throw new ud9("r_{i-1} was zero");
            }
            int b = tx4Var.b(ux4Var6.c(ux4Var6.d()));
            ux4 ux4Var8 = ux4Var2;
            while (ux4Var5.d() >= ux4Var6.d() && !ux4Var5.e()) {
                int d = ux4Var5.d() - ux4Var6.d();
                int c = tx4Var.c(ux4Var5.c(ux4Var5.d()), b);
                ux4Var8 = ux4Var8.a(tx4Var.a(d, c));
                ux4Var5 = ux4Var5.a(ux4Var6.h(d, c));
            }
            ux4 a2 = ux4Var8.g(ux4Var3).a(ux4Var7);
            if (ux4Var5.d() >= ux4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + ux4Var5 + ", rLast: " + ux4Var6);
            }
            ux4 ux4Var9 = ux4Var5;
            ux4Var5 = ux4Var6;
            ux4Var6 = ux4Var9;
            ux4Var7 = ux4Var3;
            ux4Var3 = a2;
        }
        int c2 = ux4Var3.c(0);
        if (c2 == 0) {
            throw new ud9("sigmaTilde(0) was zero");
        }
        int b2 = tx4Var.b(c2);
        ux4[] ux4VarArr = {ux4Var3.f(b2), ux4Var6.f(b2)};
        ux4 ux4Var10 = ux4VarArr[0];
        ux4 ux4Var11 = ux4VarArr[1];
        int d2 = ux4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{ux4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < tx4Var.e && i10 < d2; i11++) {
                if (ux4Var10.b(i11) == 0) {
                    iArr6[i10] = tx4Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new ud9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = tx4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = tx4Var.c(iArr3[i14], b3);
                    i13 = tx4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = tx4Var.c(ux4Var11.b(b3), tx4Var.b(i13));
            iArr7[i12] = c4;
            if (tx4Var.g) {
                iArr7[i12] = tx4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                yf8.d();
                return 0;
            }
            int i17 = length4 - tx4Var.b[i16];
            if (i17 < 0) {
                throw new ud9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    @Override // a1a
    public final void o(int i) {
        r0d r0dVar = (r0d) this.b;
        if (r0dVar.r || i != r0dVar.K) {
            return;
        }
        r0dVar.j0(r0dVar.O.getText().toString().trim());
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // rk9
    public final void o1(int i, int i2) {
        km9 km9Var;
        sn9 sn9Var = ((gl9) this.b).T;
        if (sn9Var == null || (km9Var = sn9Var.a.R3) == null) {
            return;
        }
        km9Var.f(i, i2);
    }

    public final void o2(ha haVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = haVar.a;
        if (b == 1) {
            recyclerView.y.U(recyclerView, haVar.b, haVar.d);
            return;
        }
        if (b == 2) {
            recyclerView.y.X(recyclerView, haVar.b, haVar.d);
        } else if (b == 4) {
            recyclerView.y.Z(recyclerView, haVar.b, haVar.d, haVar.c);
        } else {
            if (b != 8) {
                return;
            }
            recyclerView.y.W(recyclerView, haVar.b, haVar.d);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final /* synthetic */ void onComplete(Task task) {
        ((CountDownLatch) this.b).countDown();
    }

    @Override // rk2
    public final void p0() {
        switch (this.a) {
            case 5:
                op9 op9Var = (op9) this.b;
                op9Var.m0(op9Var.d0);
                break;
            default:
                ((egc) this.b).h.c(true);
                break;
        }
    }

    public final void p2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < U; i6++) {
            View T = recyclerView.e.T(i6);
            od9 V = RecyclerView.V(T);
            if (V != null && !V.r() && (i4 = V.c) >= i && i4 < i5) {
                V.a(2);
                if (obj == null) {
                    V.a(1024);
                } else if ((V.l & 1024) == 0) {
                    if (V.m == null) {
                        ArrayList arrayList = new ArrayList();
                        V.m = arrayList;
                        V.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    V.m.add(obj);
                }
                ((ad9) T.getLayoutParams()).c = true;
            }
        }
        dj2 dj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) dj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            od9 od9Var = (od9) arrayList2.get(size);
            if (od9Var != null && (i3 = od9Var.c) >= i && i3 < i5) {
                od9Var.a(2);
                dj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override // rk9
    public final void q() {
        gl9 gl9Var = (gl9) this.b;
        sn9 sn9Var = gl9Var.T;
        if (sn9Var != null) {
            sn9Var.a.a4(gl9Var.a);
        }
    }

    @Override // fd2
    public final void q1(ld2 ld2Var, int i) {
        pwb pwbVar = (pwb) this.b;
        ncb ncbVar = pwbVar.E;
        if (pwbVar.a()) {
            pwbVar.y = 2;
            ld2Var.invalidate();
            ol.r(ncbVar);
            ol.e3(ncbVar, 5000L);
        }
    }

    public final void q2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        for (int i3 = 0; i3 < U; i3++) {
            od9 V = RecyclerView.V(recyclerView.e.T(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            od9 od9Var = (od9) arrayList.get(i4);
            if (od9Var != null && od9Var.c >= i) {
                od9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    public final void r2(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < U; i11++) {
            od9 V = RecyclerView.V(recyclerView.e.T(i11));
            if (V != null && (i9 = V.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    V.n(i2 - i, false);
                } else {
                    V.n(i5, false);
                }
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            od9 od9Var = (od9) arrayList.get(i12);
            if (od9Var != null && (i8 = od9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    od9Var.n(i2 - i, false);
                } else {
                    od9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // rk2
    public final void s(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // qkd
    public final void t0(String str, long j, long j2, long j3) {
        yod yodVar = (yod) this.b;
        try {
            yodVar.a(new hod(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ii6 ii6Var = ef9.k;
            Log.e(ii6Var.a, ii6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = yodVar.q.i.iterator();
        while (it.hasNext()) {
            ((df9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // fd2
    public final void t1(s87 s87Var, String str, String str2, String str3, String str4, int i, int i2) {
        pwb pwbVar = (pwb) this.b;
        ncb ncbVar = pwbVar.E;
        if (pwbVar.a()) {
            pwbVar.y = 2;
            ol.r(ncbVar);
            ol.e3(ncbVar, 5000L);
        }
    }

    @Override // fd2
    public final String u(long j) {
        return null;
    }

    @Override // fd2
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k11.u(ld2Var.getContext(), str);
    }

    @Override // ke6
    public final void w(ne6 ne6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 11:
                break;
            default:
                h38 h38Var = (h38) ne6Var;
                d8b d8bVar = (d8b) this.b;
                if (d8bVar.j) {
                    ie6 a = d8b.a(h38Var, j, j2);
                    wp wpVar = d8bVar.f;
                    wpVar.getClass();
                    wpVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // fd2
    public final boolean w0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean w1() {
        return false;
    }

    @Override // rk2
    public final void x0() {
        switch (this.a) {
            case 5:
                op9 op9Var = (op9) this.b;
                op9Var.m0(null);
                op9Var.d0 = null;
                break;
            default:
                ((egc) this.b).h.c(false);
                break;
        }
    }

    @Override // fd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // gdd
    public final void z0(int i) {
        ru2 ru2Var;
        sed sedVar = (sed) this.b;
        ReentrantLock reentrantLock = sedVar.o;
        reentrantLock.lock();
        try {
            if (sedVar.n || (ru2Var = sedVar.m) == null || !ru2Var.c()) {
                sedVar.n = false;
                sedVar.b.z0(i);
                sedVar.m = null;
                sedVar.l = null;
            } else {
                sedVar.n = true;
                sedVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public /* synthetic */ u59(byte b) {
        this.a = b;
    }

    public /* synthetic */ u59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fd2
    public final void Q0() {
    }

    @Override // ayb
    public final void S1() {
    }

    @Override // ayb
    public final void V() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // fd2
    public final void d2() {
    }

    @Override // fd2
    public final void h() {
    }

    @Override // fd2
    public final void k2() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // d4a
    public final void x() {
    }

    @Override // fd2
    public final void z1() {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void C0(ld2 ld2Var) {
    }

    @Override // ayb
    public final void E1(float f) {
    }

    @Override // xcd
    public final void F0(int i) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var) {
    }

    @Override // ayb
    public final void H0(float f) {
    }

    @Override // fd2
    public final void I1(ld2 ld2Var) {
    }

    @Override // xcd
    public final void J(Bundle bundle) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O(ld2 ld2Var) {
    }

    @Override // ayb
    public final void P1(float f) {
    }

    @Override // fd2
    public final void Q(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(s87 s87Var) {
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
    }

    @Override // a1a
    public final void X1(ArrayList arrayList) {
    }

    @Override // fd2
    public final void Y(int i) {
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
    }

    @Override // ayb
    public final void Z1(float f) {
    }

    @Override // ayb
    public final void c1(long j) {
    }

    @Override // fd2
    public final void d0(s87 s87Var) {
    }

    @Override // ayb
    public final void e1(boolean z) {
    }

    @Override // fd2
    public final void e2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // ayb
    public final void g2(long j) {
    }

    @Override // fd2
    public final void h1(ld2 ld2Var) {
    }

    @Override // ayb
    public final void j(int i) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // ayb
    public final void m0(float f) {
    }

    @Override // fd2
    public final void m2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void n1(p87 p87Var) {
    }

    @Override // ayb
    public final void s1(float f) {
    }

    @Override // ayb
    public final void t(float f) {
    }

    @Override // ayb
    public final void v0(boolean z) {
    }

    @Override // fd2
    public final void v1(ld2 ld2Var) {
    }

    @Override // ayb
    public final void y(float f) {
    }

    private final void s2(float f, float f2) {
    }

    @Override // fd2
    public final void A0(ld2 ld2Var, boolean z) {
    }

    @Override // ayb
    public final void B0(float f, int i) {
    }

    @Override // ayb
    public final void C(long j, boolean z) {
    }

    @Override // fd2
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void K1(String str, String str2) {
    }

    @Override // fd2
    public final void M1(ld2 ld2Var, q88 q88Var) {
    }

    @Override // ayb
    public final void O1(float f, int i) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ayb
    public final void b2(int i, long j) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void l1(ld2 ld2Var, boolean z) {
    }

    @Override // ayb
    public final void p1(float f, int i) {
    }

    @Override // fd2
    public final void u0(ld2 ld2Var, long j) {
    }

    @Override // fd2
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
    }

    private final void A2(View view, float f, float f2) {
    }

    private final void v2(View view, float f, float f2) {
    }

    private final void w2(View view, float f, float f2) {
    }

    private final void x2(View view, float f, float f2) {
    }

    private final void y2(View view, float f, float f2) {
    }

    private final void z2(View view, float f, float f2) {
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fd2
    public final void a2(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void f1(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void v(ld2 ld2Var, float f, float f2) {
    }

    @Override // xcd
    public final void x1(ru2 ru2Var, mo moVar, boolean z) {
    }

    private final void t2(ne6 ne6Var, long j, long j2, boolean z) {
    }

    private final void u2(ne6 ne6Var, long j, long j2, int i) {
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // fd2
    public final void q0(ld2 ld2Var, float f, float f2, boolean z) {
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // fd2
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
