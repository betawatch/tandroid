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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class n19 implements bt5, dn9, al2, wp4, baa, e59, gg6, s0c, q6a, pd2, w77, o3a, m8d, lfd, ufd, vh9, end {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ n19(wl8 wl8Var) {
        this.a = (byte) 2;
        this.b = (btd) wl8Var.b;
    }

    @Override // w77
    public final boolean A(y77 y77Var, MenuItem menuItem) {
        return false;
    }

    @Override // ufd
    public final void A0(int i) {
        bv2 bv2Var;
        hhd hhdVar = (hhd) this.b;
        ReentrantLock reentrantLock = hhdVar.o;
        reentrantLock.lock();
        try {
            if (hhdVar.n || (bv2Var = hhdVar.m) == null || !bv2Var.c()) {
                hhdVar.n = false;
                hhdVar.b.A0(i);
                hhdVar.m = null;
                hhdVar.l = null;
            } else {
                hhdVar.n = true;
                hhdVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // pd2
    public final boolean C1(bn bnVar) {
        return false;
    }

    @Override // pd2
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // o3a
    public final boolean D1(int i) {
        return true;
    }

    @Override // o3a
    public final wn6 E0() {
        return null;
    }

    @Override // al2
    public final void E1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // dn9
    public final pub F0() {
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var == null) {
            return null;
        }
        return eq9Var.a.getTextSelectionHelper();
    }

    @Override // pd2
    public final void G(vd2 vd2Var, int i, float f, float f2, boolean z) {
        gzb gzbVar = (gzb) this.b;
        psb psbVar = gzbVar.E;
        if (gzbVar.a()) {
            gzbVar.y = 0;
            vd2Var.invalidate();
            bm.r(psbVar);
            bm.g3(psbVar, 5000L);
        }
    }

    @Override // al2
    public final void H(float f, float f2) {
        bt9 bt9Var;
        pd2 pd2Var;
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                yr9 yr9Var = zr9Var.d0;
                if (yr9Var != null && (pd2Var = (bt9Var = zr9Var.a).F) != null) {
                    pd2Var.J0(bt9Var.E, yr9Var.c);
                    break;
                }
                break;
            default:
                Runnable runnable = ((vic) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // pd2
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // lfd
    public final void I1() {
        nfd nfdVar = (nfd) this.b;
        Iterator it = ((ht) nfdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((h55) it.next()).c();
        }
        nfdVar.o.G = Collections.EMPTY_SET;
    }

    @Override // pd2
    public final boolean J() {
        return false;
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
        k19 k19Var = ((o19) this.b).h.H0;
        if (k19Var != null) {
            k19Var.d();
        }
    }

    @Override // pd2
    public final em8 K1() {
        return null;
    }

    @Override // dn9
    public final void L0(CharSequence charSequence) {
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        eq9Var.a.B4(charSequence.toString());
    }

    @Override // pd2
    public final boolean M() {
        return false;
    }

    @Override // pd2
    public final boolean M1(long j) {
        return false;
    }

    @Override // pd2
    public final int N() {
        return 0;
    }

    @Override // pd2
    public final String N0(vd2 vd2Var) {
        return null;
    }

    @Override // pd2
    public final int P(vd2 vd2Var) {
        return 0;
    }

    @Override // m8d
    public final String[] P0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // gg6
    public final void Q0(jg6 jg6Var, long j, long j2, int i) {
        switch (this.a) {
            case 14:
                break;
            default:
                e68 e68Var = (e68) jg6Var;
                vab vabVar = (vab) this.b;
                if (vabVar.j) {
                    eg6 a = vab.a(e68Var, j, j2);
                    jq jqVar = vabVar.f;
                    jqVar.getClass();
                    jqVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // pd2
    public final tw1 R() {
        return null;
    }

    @Override // pd2
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // w77
    public final void R1(y77 y77Var) {
        Toolbar toolbar = (Toolbar) this.b;
        d9 d9Var = toolbar.a.K;
        if (d9Var == null || !d9Var.g()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((nt4) it.next()).a.t();
            }
        }
    }

    @Override // pd2
    public final boolean S1(pa7 pa7Var) {
        return true;
    }

    @Override // dn9
    public final oub T0() {
        return (sn9) this.b;
    }

    @Override // al2
    public final boolean U0(float f, float f2) {
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                yr9 j0 = zr9Var.j0(f, f2);
                if (j0 == null || j0.b) {
                    j0 = null;
                }
                zr9Var.d0 = j0;
                return j0 != null;
            default:
                int M = bm.M(9.0f);
                RectF rectF = ((vic) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override // al2
    public final boolean V0(View view, float f, float f2) {
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                if (zr9Var.d0 != null) {
                    yr9 j0 = zr9Var.j0(f, f2);
                    yr9 yr9Var = zr9Var.d0;
                    if (j0 == yr9Var) {
                        bt9 bt9Var = zr9Var.a;
                        pd2 pd2Var = bt9Var.F;
                        if (pd2Var != null) {
                            pd2Var.l0(bt9Var.E, yr9Var.c);
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    @Override // s0c
    public final void W(boolean z, float f) {
        ((u7b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // pd2
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        return false;
    }

    @Override // pd2
    public final boolean X1(vd2 vd2Var) {
        return false;
    }

    @Override // pd2
    public final boolean Y() {
        return false;
    }

    @Override // dn9
    public final vl0 Y0() {
        return ((sn9) this.b).a;
    }

    @Override // pd2
    public final CharacterStyle Z(vd2 vd2Var) {
        return null;
    }

    @Override // o3a
    public final wn6 Z0() {
        return null;
    }

    @Override // al2
    public final boolean Z1() {
        switch (this.a) {
            case 7:
                return true;
            default:
                return false;
        }
    }

    @Override // lfd
    public final void a() {
        nfd nfdVar = (nfd) this.b;
        ReentrantLock reentrantLock = nfdVar.a;
        reentrantLock.lock();
        try {
            nfdVar.m = new ffd(nfdVar, nfdVar.j, nfdVar.k, nfdVar.d, nfdVar.l, reentrantLock, nfdVar.c);
            nfdVar.m.I1();
            nfdVar.b.signalAll();
        } finally {
            nfdVar.a.unlock();
        }
    }

    @Override // vh9
    public final void accept(Object obj, Object obj2) {
        q98 q98Var = (q98) this.b;
        sjd sjdVar = (sjd) obj;
        Bundle B = sjdVar.B();
        B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
        jjd jjdVar = new jjd((TaskCompletionSource) obj2, (byte) 0);
        try {
            rqf rqfVar = (rqf) sjdVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
            int i = wud.a;
            obtain.writeInt(1);
            q98Var.writeToParcel(obtain, 0);
            obtain.writeInt(1);
            B.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(jjdVar);
            try {
                rqfVar.a.transact(19, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("WalletClientImpl", "RemoteException getting payment data", e);
            Bundle bundle = Bundle.EMPTY;
            jjdVar.R(Status.h, null);
        }
    }

    @Override // pd2
    public final boolean b() {
        return ((gzb) this.b).a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // end
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(String str, long j, int i, pmd pmdVar, long j2, long j3) {
        int i2;
        Iterator it;
        lrd lrdVar = (lrd) this.b;
        try {
            i2 = i;
            try {
                lrdVar.a(new uqd(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                ek6 ek6Var = yh9.k;
                Log.e(ek6Var.a, ek6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = lrdVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = lrdVar.q.i.iterator();
        while (it.hasNext()) {
            ((xh9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // lfd
    public final sh0 c(sh0 sh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // pd2
    public final boolean c0() {
        return ((gzb) this.b).a();
    }

    @Override // m8d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) yz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // dn9
    public final void d(yn9 yn9Var) {
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var != null) {
            jq9 jq9Var = eq9Var.a;
            jq9Var.p4(yn9Var);
            jq9Var.q3.m(yn9Var, true);
        }
    }

    @Override // dn9
    public final boolean d1() {
        eq9 eq9Var = ((sn9) this.b).T;
        return eq9Var != null && eq9Var.a.c5();
    }

    @Override // gg6
    public final hg6 d2(jg6 jg6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 14:
                ((o83) this.b).a.y(iOException);
                return j37.y;
            default:
                e68 e68Var = (e68) jg6Var;
                hg6 hg6Var = j37.y;
                vab vabVar = (vab) this.b;
                if (vabVar.j) {
                    int i2 = iOException instanceof ao5 ? ((ao5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        j37 j37Var = vabVar.i;
                        j37Var.getClass();
                        j37Var.h0(null);
                        kpb kpbVar = vabVar.h;
                        kpbVar.getClass();
                        kpbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) e68Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    ood.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            tab tabVar = vabVar.g;
                            if (tabVar != null) {
                                long j4 = tabVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        kpb kpbVar2 = vabVar.h;
                        kpbVar2.getClass();
                        kpbVar2.a.postDelayed(new uab(vabVar, b), j3);
                    } else {
                        z = true;
                    }
                    vabVar.c.e(new lb8(this, iOException, z));
                    eg6 a = vab.a(e68Var, j, j2);
                    jq jqVar = vabVar.f;
                    jqVar.getClass();
                    jqVar.t(a, 8, iOException, z);
                }
                return hg6Var;
        }
    }

    @Override // al2
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override // pd2
    public final boolean f() {
        return true;
    }

    @Override // gg6
    public final void f0(jg6 jg6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 14:
                o83 o83Var = (o83) this.b;
                synchronized (crd.b) {
                    z = crd.c;
                }
                if (z) {
                    o83Var.a();
                    return;
                } else {
                    o83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                e68 e68Var = (e68) jg6Var;
                if (((vab) this.b).j) {
                    tab tabVar = (tab) e68Var.f;
                    tabVar.getClass();
                    vab vabVar = (vab) this.b;
                    vabVar.g = tabVar;
                    vabVar.c.e(new fqa((Object) this, (Object) tabVar, (byte) 25));
                    vab vabVar2 = (vab) this.b;
                    Uri uri = vabVar2.d;
                    uri.getClass();
                    Uri uri2 = tabVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || tbf.a(uri3)[0] == -1) ? tbf.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    vabVar2.d = uri;
                    long j3 = tabVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    kpb kpbVar = ((vab) this.b).h;
                    kpbVar.getClass();
                    kpbVar.a.postDelayed(new uab((vab) this.b, b), j3);
                    eg6 a = vab.a(e68Var, j, j2);
                    jq jqVar = ((vab) this.b).f;
                    jqVar.getClass();
                    jqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // ufd
    public final void g1(Bundle bundle) {
        hhd hhdVar = (hhd) this.b;
        ReentrantLock reentrantLock = hhdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = hhdVar.k;
            if (bundle2 == null) {
                hhdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            hhdVar.l = bv2.f;
            hhdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // dn9
    public final void g2() {
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var != null) {
            eq9Var.a.d4();
        }
    }

    @Override // f59
    public final Object get() {
        return new pha((zha) ((e59) this.b).get());
    }

    @Override // q6a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((ywb) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // al2
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // m8d
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) yz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // gg6
    public final void h(jg6 jg6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 14:
                break;
            default:
                e68 e68Var = (e68) jg6Var;
                vab vabVar = (vab) this.b;
                if (vabVar.j) {
                    eg6 a = vab.a(e68Var, j, j2);
                    jq jqVar = vabVar.f;
                    jqVar.getClass();
                    jqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // lfd
    public final boolean h1() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // wp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(xp4 xp4Var, gz2 gz2Var) {
        g2 g2Var;
        int i;
        d0a d0aVar;
        if (gz2Var instanceof g2) {
            g2Var = (g2) gz2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                whc whcVar = whc.a;
                if (i != 0) {
                    f7f.b(obj);
                    d0a d0aVar2 = new d0a(xp4Var, g2Var.getContext());
                    try {
                        g2Var.a = d0aVar2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((tv4) this.b).invoke(d0aVar2, g2Var);
                            c03 c03Var = c03.a;
                            if (invoke != c03Var) {
                                invoke = whcVar;
                            }
                            if (invoke == c03Var) {
                                return c03Var;
                            }
                            d0aVar = d0aVar2;
                        } catch (Throwable th) {
                            th = th;
                            d0aVar = d0aVar2;
                            d0aVar.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d0aVar = g2Var.a;
                    try {
                        f7f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        d0aVar.releaseIntercepted();
                        throw th;
                    }
                }
                d0aVar.releaseIntercepted();
                return whcVar;
            }
        }
        g2Var = new g2(this, gz2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        whc whcVar2 = whc.a;
        if (i != 0) {
        }
        d0aVar.releaseIntercepted();
        return whcVar2;
    }

    @Override // q6a
    public final int i0() {
        return ((ywb) this.b).b;
    }

    @Override // al2
    public final void j(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // pd2
    public final boolean j2(int i) {
        return false;
    }

    @Override // pd2
    public final boolean k0(vd2 vd2Var, boolean z) {
        return false;
    }

    @Override // dn9
    public final void k1(int i, int i2) {
        wo9 wo9Var;
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var == null || (wo9Var = eq9Var.a.S3) == null) {
            return;
        }
        wo9Var.f(i, i2);
    }

    @Override // pd2
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        return false;
    }

    @Override // al2
    public final void l(float f, float f2) {
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                yr9 j0 = zr9Var.j0(f, f2);
                yr9 yr9Var = zr9Var.d0;
                if (j0 != yr9Var) {
                    yr9Var = null;
                }
                zr9Var.m0(yr9Var);
                break;
        }
    }

    @Override // pd2
    public final boolean l1() {
        return false;
    }

    @Override // pd2
    public final /* synthetic */ boolean m1(pa7 pa7Var) {
        return nq1.a(pa7Var);
    }

    @Override // pd2
    public final qub m2() {
        return null;
    }

    @Override // q6a
    public final void n(boolean z, float f) {
        ((ywb) this.b).e.C0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // pd2
    public final boolean n1(vd2 vd2Var, int i) {
        return i == ((gzb) this.b).y;
    }

    @Override // dn9
    public final void o() {
        sn9 sn9Var = (sn9) this.b;
        eq9 eq9Var = sn9Var.T;
        if (eq9Var != null) {
            eq9Var.a.a4(sn9Var.a);
        }
    }

    @Override // pd2
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        return false;
    }

    public final int o2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        ny4 ny4Var = (ny4) this.b;
        if (iArr.length == 0) {
            mc8.i();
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
            int i7 = ny4Var.a[(ny4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        ny4 ny4Var2 = ny4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = ny4Var.c(i7, i2) ^ iArr2[i9];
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
        oy4 oy4Var = new oy4(ny4Var, iArr5);
        oy4 a = ny4Var.a(i, 1);
        oy4 oy4Var2 = ny4Var.c;
        if (a.d() >= oy4Var.d()) {
            a = oy4Var;
            oy4Var = a;
        }
        oy4 oy4Var3 = ny4Var.d;
        oy4 oy4Var4 = a;
        oy4 oy4Var5 = oy4Var;
        oy4 oy4Var6 = oy4Var4;
        oy4 oy4Var7 = oy4Var2;
        while ((oy4Var6.d() << 1) >= i) {
            if (oy4Var6.e()) {
                throw new og9("r_{i-1} was zero");
            }
            int b = ny4Var.b(oy4Var6.c(oy4Var6.d()));
            oy4 oy4Var8 = oy4Var2;
            while (oy4Var5.d() >= oy4Var6.d() && !oy4Var5.e()) {
                int d = oy4Var5.d() - oy4Var6.d();
                int c = ny4Var.c(oy4Var5.c(oy4Var5.d()), b);
                oy4Var8 = oy4Var8.a(ny4Var.a(d, c));
                oy4Var5 = oy4Var5.a(oy4Var6.h(d, c));
            }
            oy4 a2 = oy4Var8.g(oy4Var3).a(oy4Var7);
            if (oy4Var5.d() >= oy4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + oy4Var5 + ", rLast: " + oy4Var6);
            }
            oy4 oy4Var9 = oy4Var5;
            oy4Var5 = oy4Var6;
            oy4Var6 = oy4Var9;
            oy4Var7 = oy4Var3;
            oy4Var3 = a2;
        }
        int c2 = oy4Var3.c(0);
        if (c2 == 0) {
            throw new og9("sigmaTilde(0) was zero");
        }
        int b2 = ny4Var.b(c2);
        oy4[] oy4VarArr = {oy4Var3.f(b2), oy4Var6.f(b2)};
        oy4 oy4Var10 = oy4VarArr[0];
        oy4 oy4Var11 = oy4VarArr[1];
        int d2 = oy4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{oy4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < ny4Var.e && i10 < d2; i11++) {
                if (oy4Var10.b(i11) == 0) {
                    iArr6[i10] = ny4Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new og9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = ny4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = ny4Var.c(iArr3[i14], b3);
                    i13 = ny4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = ny4Var.c(oy4Var11.b(b3), ny4Var.b(i13));
            iArr7[i12] = c4;
            if (ny4Var.g) {
                iArr7[i12] = ny4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                mc8.i();
                return 0;
            }
            int i17 = length4 - ny4Var.b[i16];
            if (i17 < 0) {
                throw new og9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    @Override // o3a
    public final void p(int i) {
        i3d i3dVar = (i3d) this.b;
        if (i3dVar.r || i != i3dVar.K) {
            return;
        }
        i3dVar.j0(i3dVar.O.getText().toString().trim());
    }

    @Override // al2
    public final void p0() {
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                zr9Var.m0(zr9Var.d0);
                break;
            default:
                ((vic) this.b).h.c(true);
                break;
        }
    }

    public final void p2(ja jaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = jaVar.a;
        if (b == 1) {
            recyclerView.y.U(recyclerView, jaVar.b, jaVar.d);
            return;
        }
        if (b == 2) {
            recyclerView.y.X(recyclerView, jaVar.b, jaVar.d);
        } else if (b == 4) {
            recyclerView.y.Z(recyclerView, jaVar.b, jaVar.d, jaVar.c);
        } else {
            if (b != 8) {
                return;
            }
            recyclerView.y.W(recyclerView, jaVar.b, jaVar.d);
        }
    }

    public final void q2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < W; i6++) {
            View V = recyclerView.e.V(i6);
            ig9 V2 = RecyclerView.V(V);
            if (V2 != null && !V2.r() && (i4 = V2.c) >= i && i4 < i5) {
                V2.a(2);
                if (obj == null) {
                    V2.a(1024);
                } else if ((V2.l & 1024) == 0) {
                    if (V2.m == null) {
                        ArrayList arrayList = new ArrayList();
                        V2.m = arrayList;
                        V2.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    V2.m.add(obj);
                }
                ((uf9) V.getLayoutParams()).c = true;
            }
        }
        mj2 mj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) mj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ig9 ig9Var = (ig9) arrayList2.get(size);
            if (ig9Var != null && (i3 = ig9Var.c) >= i && i3 < i5) {
                ig9Var.a(2);
                mj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override // al2
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    public final void r2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
        for (int i3 = 0; i3 < W; i3++) {
            ig9 V = RecyclerView.V(recyclerView.e.V(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ig9 ig9Var = (ig9) arrayList.get(i4);
            if (ig9Var != null && ig9Var.c >= i) {
                ig9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // pd2
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void s2(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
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
        for (int i11 = 0; i11 < W; i11++) {
            ig9 V = RecyclerView.V(recyclerView.e.V(i11));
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
            ig9 ig9Var = (ig9) arrayList.get(i12);
            if (ig9Var != null && (i8 = ig9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    ig9Var.n(i2 - i, false);
                } else {
                    ig9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // pd2
    public final String t(long j) {
        return null;
    }

    @Override // end
    public final void t0(String str, long j, long j2, long j3) {
        lrd lrdVar = (lrd) this.b;
        try {
            lrdVar.a(new uqd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ek6 ek6Var = yh9.k;
            Log.e(ek6Var.a, ek6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = lrdVar.q.i.iterator();
        while (it.hasNext()) {
            ((xh9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // pd2
    public final void t1(vd2 vd2Var, int i) {
        gzb gzbVar = (gzb) this.b;
        psb psbVar = gzbVar.E;
        if (gzbVar.a()) {
            gzbVar.y = 2;
            vd2Var.invalidate();
            bm.r(psbVar);
            bm.g3(psbVar, 5000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u2(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        e89 e89Var = ((a89) this.b).e;
        if (e89Var == null || e89Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (e89Var.c.d && i == 2) {
            b = 1;
        }
        e89Var.d = b;
        e89Var.f().edit().putBoolean("qrNoPaidPermanent", e89Var.d == 2).apply();
        byte b2 = e89Var.d;
        if (b2 == 0) {
            if (e89Var.n != 0) {
                ConnectionsManager.getInstance(e89Var.a).cancelRequest(e89Var.n, true);
                e89Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = e89Var.c()) != null) {
            e89Var.f = c;
            e89Var.b.setFreeLink(e89Var.d(c));
        }
        e89Var.n(false, e89Var.d == 1);
    }

    @Override // ufd
    public final void v(bv2 bv2Var) {
        hhd hhdVar = (hhd) this.b;
        ReentrantLock reentrantLock = hhdVar.o;
        reentrantLock.lock();
        try {
            hhdVar.l = bv2Var;
            hhdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // pd2
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        gzb gzbVar = (gzb) this.b;
        psb psbVar = gzbVar.E;
        if (gzbVar.a()) {
            gzbVar.y = 2;
            bm.r(psbVar);
            bm.g3(psbVar, 5000L);
        }
    }

    @Override // pd2
    public final boolean w0(vd2 vd2Var) {
        return false;
    }

    @Override // pd2
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(vd2Var.getContext(), str);
    }

    @Override // al2
    public final void x0() {
        switch (this.a) {
            case 7:
                zr9 zr9Var = (zr9) this.b;
                zr9Var.m0(null);
                zr9Var.d0 = null;
                break;
            default:
                ((vic) this.b).h.c(false);
                break;
        }
    }

    @Override // pd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // pd2
    public final boolean y1() {
        return false;
    }

    @Override // dn9
    public final void z1() {
        eq9 eq9Var = ((sn9) this.b).T;
        if (eq9Var != null) {
            jq9 jq9Var = eq9Var.a;
            wo9 wo9Var = jq9Var.S3;
            if (wo9Var != null) {
                wo9Var.g();
            }
            jq9Var.q3.onContentChanged();
        }
    }

    public /* synthetic */ n19(byte b) {
        this.a = b;
    }

    public /* synthetic */ n19(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pd2
    public final void B1() {
    }

    @Override // pd2
    public final void S0() {
    }

    @Override // s0c
    public final void T1() {
    }

    @Override // s0c
    public final void U() {
    }

    @Override // pd2
    public final void e2() {
    }

    @Override // pd2
    public final void g() {
    }

    @Override // pd2
    public final void l2() {
    }

    @Override // pd2
    public final void q() {
    }

    @Override // pd2
    public final void r0() {
    }

    @Override // q6a
    public final void w() {
    }

    @Override // pd2
    public final void D0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void F(vd2 vd2Var) {
    }

    @Override // s0c
    public final void F1(float f) {
    }

    @Override // lfd
    public final void G0(int i) {
    }

    @Override // pd2
    public final void H1(vd2 vd2Var) {
    }

    @Override // lfd
    public final void I(Bundle bundle) {
    }

    @Override // s0c
    public final void I0(float f) {
    }

    @Override // pd2
    public final void J1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void K0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void Q(vd2 vd2Var) {
    }

    @Override // s0c
    public final void Q1(float f) {
    }

    @Override // pd2
    public final void S(pa7 pa7Var) {
    }

    @Override // pd2
    public final void W0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void X(int i) {
    }

    @Override // o3a
    public final void Y1(ArrayList arrayList) {
    }

    @Override // pd2
    public final void a1(vd2 vd2Var) {
    }

    @Override // s0c
    public final void a2(float f) {
    }

    @Override // s0c
    public final void b1(long j) {
    }

    @Override // pd2
    public final void c1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void d0(pa7 pa7Var) {
    }

    @Override // s0c
    public final void e(int i) {
    }

    @Override // s0c
    public final void f1(boolean z) {
    }

    @Override // pd2
    public final void f2(vd2 vd2Var) {
    }

    @Override // pd2
    public final void g0(String str) {
    }

    @Override // s0c
    public final void h2(long j) {
    }

    @Override // pd2
    public final void j0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void j1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void k(vd2 vd2Var) {
    }

    @Override // s0c
    public final void m0(float f) {
    }

    @Override // pd2
    public final void n2(vd2 vd2Var) {
    }

    @Override // pd2
    public final void p1(ma7 ma7Var) {
    }

    @Override // s0c
    public final void r1(float f) {
    }

    @Override // s0c
    public final void s(float f) {
    }

    @Override // s0c
    public final void v0(boolean z) {
    }

    @Override // s0c
    public final void x(float f) {
    }

    @Override // pd2
    public final void x1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void z(vd2 vd2Var) {
    }

    private final void t2(float f, float f2) {
    }

    @Override // pd2
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
    }

    @Override // s0c
    public final void B(long j, boolean z) {
    }

    @Override // pd2
    public final void B0(vd2 vd2Var, boolean z) {
    }

    @Override // s0c
    public final void C0(float f, int i) {
    }

    @Override // pd2
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pd2
    public final void L1(String str, String str2) {
    }

    @Override // pd2
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
    }

    @Override // s0c
    public final void P1(float f, int i) {
    }

    @Override // pd2
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // pd2
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // s0c
    public final void c2(int i, long j) {
    }

    @Override // pd2
    public final void h0(vd2 vd2Var, int i) {
    }

    @Override // pd2
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pd2
    public final void o1(vd2 vd2Var, boolean z) {
    }

    @Override // s0c
    public final void q1(float f, int i) {
    }

    @Override // pd2
    public final void u0(vd2 vd2Var, long j) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }

    private final void A2(View view, float f, float f2) {
    }

    private final void B2(View view, float f, float f2) {
    }

    private final void C2(View view, float f, float f2) {
    }

    private final void x2(View view, float f, float f2) {
    }

    private final void y2(View view, float f, float f2) {
    }

    private final void z2(View view, float f, float f2) {
    }

    @Override // pd2
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // pd2
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    @Override // pd2
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // pd2
    public final void M0(vd2 vd2Var, float f, float f2) {
    }

    @Override // pd2
    public final void b2(vd2 vd2Var, float f, float f2) {
    }

    @Override // pd2
    public final void i1(vd2 vd2Var, float f, float f2) {
    }

    @Override // pd2
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override // pd2
    public final void n0(vd2 vd2Var, int i, int i2) {
    }

    @Override // lfd
    public final void s1(bv2 bv2Var, zo zoVar, boolean z) {
    }

    @Override // pd2
    public final void u(vd2 vd2Var, float f, float f2) {
    }

    @Override // pd2
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void v2(jg6 jg6Var, long j, long j2, boolean z) {
    }

    private final void w2(jg6 jg6Var, long j, long j2, int i) {
    }

    @Override // pd2
    public final void V(vd2 vd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override // pd2
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // pd2
    public final void q0(vd2 vd2Var, float f, float f2, boolean z) {
    }

    @Override // pd2
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // pd2
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // pd2
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // pd2
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
