// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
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
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qu8 implements o7, oq5, bk9, ek2, mo4, l19, rd6, gxb, n3a, sc2, i57, k0a, w4d, ybd, hcd, le9, qjd {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ qu8(fo3 fo3Var) {
        this.a = (byte) 3;
        this.b = (opd) fo3Var.b;
    }

    @Override // sc2
    public final boolean A0(long j) {
        return false;
    }

    @Override // i57
    public final boolean B(k57 k57Var, MenuItem menuItem) {
        return false;
    }

    @Override // hcd
    public final void C0(int i) {
        zt2 zt2Var;
        tdd tddVar = (tdd) this.b;
        ReentrantLock reentrantLock = tddVar.o;
        reentrantLock.lock();
        try {
            if (tddVar.n || (zt2Var = tddVar.m) == null || !zt2Var.c()) {
                tddVar.n = false;
                tddVar.b.C0(i);
                tddVar.m = null;
                tddVar.l = null;
            } else {
                tddVar.n = true;
                tddVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // sc2
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override // sc2
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // bk9
    public final void E1() {
        cn9 cn9Var = ((qk9) this.b).T;
        if (cn9Var != null) {
            hn9 hn9Var = cn9Var.a;
            ul9 ul9Var = hn9Var.R3;
            if (ul9Var != null) {
                ul9Var.g();
            }
            hn9Var.p3.onContentChanged();
        }
    }

    @Override // k0a
    public final boolean F1(int i) {
        return true;
    }

    @Override // k0a
    public final gl6 G0() {
        return null;
    }

    @Override // ek2
    public final void G1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // sc2
    public final void H(yc2 yc2Var, int i, float f, float f2, boolean z) {
        vvb vvbVar = (vvb) this.b;
        ubb ubbVar = vvbVar.E;
        if (vvbVar.a()) {
            vvbVar.y = 0;
            yc2Var.invalidate();
            gl.r(ubbVar);
            gl.e3(ubbVar, 5000L);
        }
    }

    @Override // bk9
    public final erb H0() {
        cn9 cn9Var = ((qk9) this.b).T;
        if (cn9Var == null) {
            return null;
        }
        return cn9Var.a.getTextSelectionHelper();
    }

    @Override // ek2
    public final void I(float f, float f2) {
        zp9 zp9Var;
        sc2 sc2Var;
        switch (this.a) {
            case 8:
                xo9 xo9Var = (xo9) this.b;
                wo9 wo9Var = xo9Var.d0;
                if (wo9Var != null && (sc2Var = (zp9Var = xo9Var.a).F) != null) {
                    sc2Var.L0(zp9Var.E, wo9Var.c);
                    break;
                }
                break;
            default:
                Runnable runnable = ((ifc) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // sc2
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean K() {
        return false;
    }

    @Override // ybd
    public final void K1() {
        acd acdVar = (acd) this.b;
        Iterator it = ((is) acdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((t25) it.next()).c();
        }
        acdVar.o.G = Collections.EMPTY_SET;
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
        sx8 sx8Var = ((vx8) this.b).h.H0;
        if (sx8Var != null) {
            sx8Var.d();
        }
    }

    @Override // sc2
    public final ri8 M1() {
        return null;
    }

    @Override // sc2
    public final boolean N() {
        return false;
    }

    @Override // sc2
    public final int O() {
        return 0;
    }

    @Override // bk9
    public final void O0(CharSequence charSequence) {
        cn9 cn9Var = ((qk9) this.b).T;
        if (cn9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        cn9Var.a.A4(charSequence.toString());
    }

    @Override // sc2
    public final boolean O1(long j) {
        return false;
    }

    @Override // sc2
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override // sc2
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override // w4d
    public final String[] R0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // sc2
    public final xv1 S() {
        return null;
    }

    @Override // sc2
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // i57
    public final void T1(k57 k57Var) {
        Toolbar toolbar = (Toolbar) this.b;
        b9 b9Var = toolbar.a.K;
        if (b9Var == null || !b9Var.h()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((cs4) it.next()).a.t();
            }
        }
    }

    @Override // sc2
    public final boolean U1(a87 a87Var) {
        return true;
    }

    @Override // rd6
    public final void W0(ud6 ud6Var, long j, long j2, int i) {
        switch (this.a) {
            case 14:
                break;
            default:
                r28 r28Var = (r28) ud6Var;
                k7b k7bVar = (k7b) this.b;
                if (k7bVar.j) {
                    pd6 a = k7b.a(r28Var, j, j2);
                    jp jpVar = k7bVar.f;
                    jpVar.getClass();
                    jpVar.u(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // gxb
    public final void X(boolean z, float f) {
        ((g9b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // bk9
    public final drb Y0() {
        return (qk9) this.b;
    }

    @Override // sc2
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override // sc2
    public final boolean Z() {
        return false;
    }

    @Override // sc2
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override // ybd
    public final void a() {
        acd acdVar = (acd) this.b;
        ReentrantLock reentrantLock = acdVar.a;
        reentrantLock.lock();
        try {
            acdVar.m = new sbd(acdVar, acdVar.j, acdVar.k, acdVar.d, acdVar.l, reentrantLock, acdVar.c);
            acdVar.m.K1();
            acdVar.b.signalAll();
        } finally {
            acdVar.a.unlock();
        }
    }

    @Override // sc2
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    @Override // ek2
    public final boolean a1(float f, float f2) {
        switch (this.a) {
            case 8:
                xo9 xo9Var = (xo9) this.b;
                wo9 j0 = xo9Var.j0(f, f2);
                if (j0 == null || j0.b) {
                    j0 = null;
                }
                xo9Var.d0 = j0;
                return j0 != null;
            default:
                int M = gl.M(9.0f);
                RectF rectF = ((ifc) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override // le9
    public final void accept(Object obj, Object obj2) {
        d68 d68Var = (d68) this.b;
        fgd fgdVar = (fgd) obj;
        Bundle B = fgdVar.B();
        B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
        wfd wfdVar = new wfd((TaskCompletionSource) obj2, (byte) 0);
        try {
            dnf dnfVar = (dnf) fgdVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
            int i = jrd.a;
            obtain.writeInt(1);
            d68Var.writeToParcel(obtain, 0);
            obtain.writeInt(1);
            B.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(wfdVar);
            try {
                dnfVar.a.transact(19, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("WalletClientImpl", "RemoteException getting payment data", e);
            Bundle bundle = Bundle.EMPTY;
            wfdVar.R(Status.h, null);
        }
    }

    @Override // sc2
    public final boolean b() {
        return ((vvb) this.b).a();
    }

    @Override // ek2
    public final boolean b2() {
        switch (this.a) {
            case 8:
                return true;
            default:
                return false;
        }
    }

    @Override // ybd
    public final ug0 c(ug0 ug0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // qjd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0(String str, long j, int i, cjd cjdVar, long j2, long j3) {
        int i2;
        Iterator it;
        ynd yndVar = (ynd) this.b;
        try {
            i2 = i;
            try {
                yndVar.a(new hnd(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                ph6 ph6Var = oe9.k;
                Log.e(ph6Var.a, ph6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = yndVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = yndVar.q.i.iterator();
        while (it.hasNext()) {
            ((ne9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // ek2
    public final boolean c1(View view, float f, float f2) {
        switch (this.a) {
            case 8:
                xo9 xo9Var = (xo9) this.b;
                if (xo9Var.d0 != null) {
                    wo9 j0 = xo9Var.j0(f, f2);
                    wo9 wo9Var = xo9Var.d0;
                    if (j0 == wo9Var) {
                        zp9 zp9Var = xo9Var.a;
                        sc2 sc2Var = zp9Var.F;
                        if (sc2Var != null) {
                            sc2Var.m0(zp9Var.E, wo9Var.c);
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    @Override // w4d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) bz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // sc2
    public final boolean d0() {
        return ((vvb) this.b).a();
    }

    @Override // bk9
    public final xk0 d1() {
        return ((qk9) this.b).a;
    }

    @Override // bk9, vk9
    public final void e(wk9 wk9Var) {
        cn9 cn9Var = ((qk9) this.b).T;
        if (cn9Var != null) {
            hn9 hn9Var = cn9Var.a;
            hn9Var.o4(wk9Var);
            hn9Var.p3.g(wk9Var, true);
        }
    }

    @Override // k0a
    public final gl6 e1() {
        return null;
    }

    @Override // ek2
    public final boolean f0() {
        byte b = this.a;
        return true;
    }

    @Override // rd6
    public final sd6 f2(ud6 ud6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 14:
                ((l73) this.b).a.y(iOException);
                return v07.y;
            default:
                r28 r28Var = (r28) ud6Var;
                sd6 sd6Var = v07.y;
                k7b k7bVar = (k7b) this.b;
                if (k7bVar.j) {
                    int i2 = iOException instanceof ol5 ? ((ol5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        v07 v07Var = k7bVar.i;
                        v07Var.getClass();
                        v07Var.g0(null);
                        zlb zlbVar = k7bVar.h;
                        zlbVar.getClass();
                        zlbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) r28Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    ald.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            i7b i7bVar = k7bVar.g;
                            if (i7bVar != null) {
                                long j4 = i7bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        zlb zlbVar2 = k7bVar.h;
                        zlbVar2.getClass();
                        zlbVar2.a.postDelayed(new j7b(k7bVar, b), j3);
                    } else {
                        z = true;
                    }
                    k7bVar.c.e(new a88(this, iOException, z));
                    pd6 a = k7b.a(r28Var, j, j2);
                    jp jpVar = k7bVar.f;
                    jpVar.getClass();
                    jpVar.s(a, 8, iOException, z);
                }
                return sd6Var;
        }
    }

    @Override // sc2
    public final boolean g() {
        return true;
    }

    @Override // rd6
    public final void g0(ud6 ud6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 14:
                l73 l73Var = (l73) this.b;
                synchronized (pnd.b) {
                    z = pnd.c;
                }
                if (z) {
                    l73Var.a();
                    return;
                } else {
                    l73Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                r28 r28Var = (r28) ud6Var;
                if (((k7b) this.b).j) {
                    i7b i7bVar = (i7b) r28Var.f;
                    i7bVar.getClass();
                    k7b k7bVar = (k7b) this.b;
                    k7bVar.g = i7bVar;
                    k7bVar.c.e(new y1b(this, i7bVar, (byte) 3));
                    k7b k7bVar2 = (k7b) this.b;
                    Uri uri = k7bVar2.d;
                    uri.getClass();
                    Uri uri2 = i7bVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || z7f.a(uri3)[0] == -1) ? z7f.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    k7bVar2.d = uri;
                    long j3 = i7bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    zlb zlbVar = ((k7b) this.b).h;
                    zlbVar.getClass();
                    zlbVar.a.postDelayed(new j7b((k7b) this.b, b), j3);
                    pd6 a = k7b.a(r28Var, j, j2);
                    jp jpVar = ((k7b) this.b).f;
                    jpVar.getClass();
                    jpVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // bk9
    public final boolean g1() {
        cn9 cn9Var = ((qk9) this.b).T;
        return cn9Var != null && cn9Var.a.b5();
    }

    @Override // m19
    public final Object get() {
        return new mea((wea) ((l19) this.b).get());
    }

    @Override // n3a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((ntb) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // ek2
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // w4d
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) bz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // o7
    public final void h2() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.Z6;
        fz9.d(new bn8(profileActivity, (byte) 4));
    }

    @Override // ek2
    public final void i(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // ek2
    public final void j(float f, float f2) {
        switch (this.a) {
            case 8:
                xo9 xo9Var = (xo9) this.b;
                wo9 j0 = xo9Var.j0(f, f2);
                wo9 wo9Var = xo9Var.d0;
                if (j0 != wo9Var) {
                    wo9Var = null;
                }
                xo9Var.m0(wo9Var);
                break;
        }
    }

    @Override // n3a
    public final int j0() {
        return ((ntb) this.b).b;
    }

    @Override // hcd
    public final void j1(Bundle bundle) {
        tdd tddVar = (tdd) this.b;
        ReentrantLock reentrantLock = tddVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = tddVar.k;
            if (bundle2 == null) {
                tddVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            tddVar.l = zt2.f;
            tddVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // bk9
    public final void j2() {
        cn9 cn9Var = ((qk9) this.b).T;
        if (cn9Var != null) {
            cn9Var.a.c4();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // mo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(no4 no4Var, dy2 dy2Var) {
        g2 g2Var;
        int i;
        zw9 zw9Var;
        if (dy2Var instanceof g2) {
            g2Var = (g2) dy2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                jec jecVar = jec.a;
                if (i != 0) {
                    l3f.b(obj);
                    zw9 zw9Var2 = new zw9(no4Var, g2Var.getContext());
                    try {
                        g2Var.a = zw9Var2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((hu4) this.b).invoke(zw9Var2, g2Var);
                            zy2 zy2Var = zy2.a;
                            if (invoke != zy2Var) {
                                invoke = jecVar;
                            }
                            if (invoke == zy2Var) {
                                return zy2Var;
                            }
                            zw9Var = zw9Var2;
                        } catch (Throwable th) {
                            th = th;
                            zw9Var = zw9Var2;
                            zw9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zw9Var = g2Var.a;
                    try {
                        l3f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        zw9Var.releaseIntercepted();
                        throw th;
                    }
                }
                zw9Var.releaseIntercepted();
                return jecVar;
            }
        }
        g2Var = new g2(this, dy2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        jec jecVar2 = jec.a;
        if (i != 0) {
        }
        zw9Var.releaseIntercepted();
        return jecVar2;
    }

    @Override // sc2
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean l1() {
        return false;
    }

    @Override // sc2
    public final /* synthetic */ boolean m1(a87 a87Var) {
        return pp1.a(a87Var);
    }

    @Override // sc2
    public final boolean m2(int i) {
        return false;
    }

    @Override // n3a
    public final void n(boolean z, float f) {
        ((ntb) this.b).e.B0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // sc2
    public final boolean n1(yc2 yc2Var, int i) {
        return i == ((vvb) this.b).y;
    }

    @Override // sc2
    public final boolean n2(yc2 yc2Var, a87 a87Var) {
        return false;
    }

    @Override // k0a
    public final void o(int i) {
        vzc vzcVar = (vzc) this.b;
        if (vzcVar.r || i != vzcVar.K) {
            return;
        }
        vzcVar.i0(vzcVar.O.getText().toString().trim());
    }

    @Override // bk9
    public final void p() {
        qk9 qk9Var = (qk9) this.b;
        cn9 cn9Var = qk9Var.T;
        if (cn9Var != null) {
            cn9Var.a.Z3(qk9Var.a);
        }
    }

    @Override // sc2
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // ybd
    public final boolean p1() {
        return true;
    }

    @Override // sc2
    public final frb p2() {
        return null;
    }

    @Override // ek2
    public final void q0() {
        switch (this.a) {
            case 8:
                xo9 xo9Var = (xo9) this.b;
                xo9Var.m0(xo9Var.d0);
                break;
            default:
                ((ifc) this.b).h.c(true);
                break;
        }
    }

    @Override // ek2
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // bk9
    public final void r1(int i, int i2) {
        ul9 ul9Var;
        cn9 cn9Var = ((qk9) this.b).T;
        if (cn9Var == null || (ul9Var = cn9Var.a.R3) == null) {
            return;
        }
        ul9Var.f(i, i2);
    }

    public final int r2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        ax4 ax4Var = (ax4) this.b;
        if (iArr.length == 0) {
            ze8.d();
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
            int i7 = ax4Var.a[(ax4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        ax4 ax4Var2 = ax4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = ax4Var.c(i7, i2) ^ iArr2[i9];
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
        bx4 bx4Var = new bx4(ax4Var, iArr5);
        bx4 a = ax4Var.a(i, 1);
        bx4 bx4Var2 = ax4Var.c;
        if (a.d() >= bx4Var.d()) {
            a = bx4Var;
            bx4Var = a;
        }
        bx4 bx4Var3 = ax4Var.d;
        bx4 bx4Var4 = a;
        bx4 bx4Var5 = bx4Var;
        bx4 bx4Var6 = bx4Var4;
        bx4 bx4Var7 = bx4Var2;
        while ((bx4Var6.d() << 1) >= i) {
            if (bx4Var6.e()) {
                throw new ed9("r_{i-1} was zero");
            }
            int b = ax4Var.b(bx4Var6.c(bx4Var6.d()));
            bx4 bx4Var8 = bx4Var2;
            while (bx4Var5.d() >= bx4Var6.d() && !bx4Var5.e()) {
                int d = bx4Var5.d() - bx4Var6.d();
                int c = ax4Var.c(bx4Var5.c(bx4Var5.d()), b);
                bx4Var8 = bx4Var8.a(ax4Var.a(d, c));
                bx4Var5 = bx4Var5.a(bx4Var6.h(d, c));
            }
            bx4 a2 = bx4Var8.g(bx4Var3).a(bx4Var7);
            if (bx4Var5.d() >= bx4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + bx4Var5 + ", rLast: " + bx4Var6);
            }
            bx4 bx4Var9 = bx4Var5;
            bx4Var5 = bx4Var6;
            bx4Var6 = bx4Var9;
            bx4Var7 = bx4Var3;
            bx4Var3 = a2;
        }
        int c2 = bx4Var3.c(0);
        if (c2 == 0) {
            throw new ed9("sigmaTilde(0) was zero");
        }
        int b2 = ax4Var.b(c2);
        bx4[] bx4VarArr = {bx4Var3.f(b2), bx4Var6.f(b2)};
        bx4 bx4Var10 = bx4VarArr[0];
        bx4 bx4Var11 = bx4VarArr[1];
        int d2 = bx4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{bx4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < ax4Var.e && i10 < d2; i11++) {
                if (bx4Var10.b(i11) == 0) {
                    iArr6[i10] = ax4Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new ed9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = ax4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = ax4Var.c(iArr3[i14], b3);
                    i13 = ax4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = ax4Var.c(bx4Var11.b(b3), ax4Var.b(i13));
            iArr7[i12] = c4;
            if (ax4Var.g) {
                iArr7[i12] = ax4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                ze8.d();
                return 0;
            }
            int i17 = length4 - ax4Var.b[i16];
            if (i17 < 0) {
                throw new ed9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    public final void s2(ga gaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = gaVar.a;
        if (b == 1) {
            recyclerView.y.U(recyclerView, gaVar.b, gaVar.d);
            return;
        }
        if (b == 2) {
            recyclerView.y.X(recyclerView, gaVar.b, gaVar.d);
        } else if (b == 4) {
            recyclerView.y.Z(recyclerView, gaVar.b, gaVar.d, gaVar.c);
        } else {
            if (b != 8) {
                return;
            }
            recyclerView.y.W(recyclerView, gaVar.b, gaVar.d);
        }
    }

    @Override // sc2
    public final String t(long j) {
        return null;
    }

    @Override // sc2
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // sc2
    public final void t1(yc2 yc2Var, int i) {
        vvb vvbVar = (vvb) this.b;
        ubb ubbVar = vvbVar.E;
        if (vvbVar.a()) {
            vvbVar.y = 2;
            yc2Var.invalidate();
            gl.r(ubbVar);
            gl.e3(ubbVar, 5000L);
        }
    }

    public final void t2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < U; i6++) {
            View T = recyclerView.e.T(i6);
            yc9 V = RecyclerView.V(T);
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
                ((kc9) T.getLayoutParams()).c = true;
            }
        }
        qi2 qi2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) qi2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            yc9 yc9Var = (yc9) arrayList2.get(size);
            if (yc9Var != null && (i3 = yc9Var.c) >= i && i3 < i5) {
                yc9Var.a(2);
                qi2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override // qjd
    public final void u0(String str, long j, long j2, long j3) {
        ynd yndVar = (ynd) this.b;
        try {
            yndVar.a(new hnd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ph6 ph6Var = oe9.k;
            Log.e(ph6Var.a, ph6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = yndVar.q.i.iterator();
        while (it.hasNext()) {
            ((ne9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    public final void u2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        for (int i3 = 0; i3 < U; i3++) {
            yc9 V = RecyclerView.V(recyclerView.e.T(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            yc9 yc9Var = (yc9) arrayList.get(i4);
            if (yc9Var != null && yc9Var.c >= i) {
                yc9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // hcd
    public final void v(zt2 zt2Var) {
        tdd tddVar = (tdd) this.b;
        ReentrantLock reentrantLock = tddVar.o;
        reentrantLock.lock();
        try {
            tddVar.l = zt2Var;
            tddVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void v2(int i, int i2) {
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
            yc9 V = RecyclerView.V(recyclerView.e.T(i11));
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
            yc9 yc9Var = (yc9) arrayList.get(i12);
            if (yc9Var != null && (i8 = yc9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    yc9Var.n(i2 - i, false);
                } else {
                    yc9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // rd6
    public final void w(ud6 ud6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 14:
                break;
            default:
                r28 r28Var = (r28) ud6Var;
                k7b k7bVar = (k7b) this.b;
                if (k7bVar.j) {
                    pd6 a = k7b.a(r28Var, j, j2);
                    jp jpVar = k7bVar.f;
                    jpVar.getClass();
                    jpVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // sc2
    public final void w1(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
        vvb vvbVar = (vvb) this.b;
        ubb ubbVar = vvbVar.E;
        if (vvbVar.a()) {
            vvbVar.y = 2;
            gl.r(ubbVar);
            gl.e3(ubbVar, 5000L);
        }
    }

    @Override // sc2
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override // sc2
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x2(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        n49 n49Var = ((j49) this.b).e;
        if (n49Var == null || n49Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (n49Var.c.d && i == 2) {
            b = 1;
        }
        n49Var.d = b;
        n49Var.f().edit().putBoolean("qrNoPaidPermanent", n49Var.d == 2).apply();
        byte b2 = n49Var.d;
        if (b2 == 0) {
            if (n49Var.n != 0) {
                ConnectionsManager.getInstance(n49Var.a).cancelRequest(n49Var.n, true);
                n49Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = n49Var.c()) != null) {
            n49Var.f = c;
            n49Var.b.setFreeLink(n49Var.d(c));
        }
        n49Var.n(false, n49Var.d == 1);
    }

    @Override // ek2
    public final void y0() {
        switch (this.a) {
            case 8:
                xo9 xo9Var = (xo9) this.b;
                xo9Var.m0(null);
                xo9Var.d0 = null;
                break;
            default:
                ((ifc) this.b).h.c(false);
                break;
        }
    }

    @Override // sc2
    public final boolean z1() {
        return false;
    }

    public /* synthetic */ qu8(byte b) {
        this.a = b;
    }

    public /* synthetic */ qu8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sc2
    public final void C1() {
    }

    @Override // sc2
    public final void T0() {
    }

    @Override // gxb
    public final void V() {
    }

    @Override // gxb
    public final void V1() {
    }

    @Override // sc2
    public final void d() {
    }

    @Override // sc2
    public final void g2() {
    }

    @Override // sc2
    public final void h() {
    }

    @Override // sc2
    public final void o2() {
    }

    @Override // sc2
    public final void q() {
    }

    @Override // sc2
    public final void s0() {
    }

    @Override // n3a
    public final void x() {
    }

    @Override // o7
    public final void z0() {
    }

    @Override // sc2
    public final void A(yc2 yc2Var) {
    }

    @Override // sc2
    public final void F0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void G(yc2 yc2Var) {
    }

    @Override // gxb
    public final void H1(float f) {
    }

    @Override // ybd
    public final void I0(int i) {
    }

    @Override // ybd
    public final void J(Bundle bundle) {
    }

    @Override // sc2
    public final void J1(yc2 yc2Var) {
    }

    @Override // gxb
    public final void K0(float f) {
    }

    @Override // sc2
    public final void L1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void M0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void P(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void R(yc2 yc2Var) {
    }

    @Override // gxb
    public final void S1(float f) {
    }

    @Override // sc2
    public final void T(a87 a87Var) {
    }

    @Override // sc2
    public final void U0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void X0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Y(int i) {
    }

    @Override // sc2
    public final void Z0(yc2 yc2Var) {
    }

    @Override // k0a
    public final void a2(ArrayList arrayList) {
    }

    @Override // gxb
    public final void c2(float f) {
    }

    @Override // sc2
    public final void e0(a87 a87Var) {
    }

    @Override // gxb
    public final void f(int i) {
    }

    @Override // gxb
    public final void f1(long j) {
    }

    @Override // sc2
    public final void h0(String str) {
    }

    @Override // gxb
    public final void h1(boolean z) {
    }

    @Override // sc2
    public final void i2(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k1(yc2 yc2Var) {
    }

    @Override // gxb
    public final void k2(long j) {
    }

    @Override // sc2
    public final void l(yc2 yc2Var) {
    }

    @Override // gxb
    public final void n0(float f) {
    }

    @Override // sc2
    public final void q1(x77 x77Var) {
    }

    @Override // sc2
    public final void q2(yc2 yc2Var) {
    }

    @Override // gxb
    public final void s(float f) {
    }

    @Override // gxb
    public final void v1(float f) {
    }

    @Override // gxb
    public final void w0(boolean z) {
    }

    @Override // gxb
    public final void y(float f) {
    }

    @Override // sc2
    public final void y1(yc2 yc2Var) {
    }

    private final void w2(float f, float f2) {
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
    }

    @Override // sc2
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override // gxb
    public final void C(long j, boolean z) {
    }

    @Override // sc2
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override // gxb
    public final void E0(float f, int i) {
    }

    @Override // sc2
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void N1(String str, String str2) {
    }

    @Override // sc2
    public final void P1(yc2 yc2Var, a88 a88Var) {
    }

    @Override // gxb
    public final void R1(float f, int i) {
    }

    @Override // sc2
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sc2
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // gxb
    public final void e2(int i, long j) {
    }

    @Override // sc2
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override // gxb
    public final void s1(float f, int i) {
    }

    @Override // sc2
    public final void v0(yc2 yc2Var, long j) {
    }

    private final void A2(View view, float f, float f2) {
    }

    private final void B2(View view, float f, float f2) {
    }

    private final void C2(View view, float f, float f2) {
    }

    private final void D2(View view, float f, float f2) {
    }

    private final void E2(View view, float f, float f2) {
    }

    private final void F2(View view, float f, float f2) {
    }

    @Override // ybd
    public final void A1(zt2 zt2Var, yn ynVar, boolean z) {
    }

    @Override // sc2
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sc2
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override // sc2
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sc2
    public final void N0(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void d2(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void i1(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override // sc2
    public final void u(yc2 yc2Var, float f, float f2) {
    }

    @Override // sc2
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void y2(ud6 ud6Var, long j, long j2, boolean z) {
    }

    private final void z2(ud6 ud6Var, long j, long j2, int i) {
    }

    @Override // sc2
    public final void W(yc2 yc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override // sc2
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sc2
    public final void r0(yc2 yc2Var, float f, float f2, boolean z) {
    }

    @Override // sc2
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sc2
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // sc2
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // sc2
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
