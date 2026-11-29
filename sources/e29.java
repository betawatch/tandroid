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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e29 implements zh9, jk2, pn4, iz8, kc6, gvb, m1a, vc2, b47, jy9, m2d, p9d, y9d, kc9, hhd, x96 {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ e29(a54 a54Var) {
        this.a = (byte) 1;
        this.b = (end) a54Var.b;
    }

    @Override // vc2
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override // b47
    public final boolean B(d47 d47Var, MenuItem menuItem) {
        return false;
    }

    @Override // zh9
    public final void B1() {
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var != null) {
            hl9 hl9Var = cl9Var.a;
            uj9 uj9Var = hl9Var.R3;
            if (uj9Var != null) {
                uj9Var.g();
            }
            hl9Var.p3.onContentChanged();
        }
    }

    @Override // jy9
    public final boolean C1(int i) {
        return true;
    }

    @Override // jy9
    public final zj6 D0() {
        return null;
    }

    @Override // jk2
    public final void D1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // vc2
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // zh9
    public final cpb E0() {
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var == null) {
            return null;
        }
        return cl9Var.a.getTextSelectionHelper();
    }

    @Override // vc2
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // vc2
    public final void H(bd2 bd2Var, int i, float f, float f2, boolean z) {
        vtb vtbVar = (vtb) this.b;
        bab babVar = vtbVar.E;
        if (vtbVar.a()) {
            vtbVar.y = 0;
            bd2Var.invalidate();
            hm.r(babVar);
            hm.d3(babVar, 5000L);
        }
    }

    @Override // p9d
    public final void H1() {
        r9d r9dVar = (r9d) this.b;
        Iterator it = ((kt) r9dVar.f.values()).iterator();
        while (it.hasNext()) {
            ((w15) it.next()).c();
        }
        r9dVar.o.G = Collections.EMPTY_SET;
    }

    @Override // jk2
    public final void I(float f, float f2) {
        zn9 zn9Var;
        vc2 vc2Var;
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                wm9 wm9Var = xm9Var.b0;
                if (wm9Var != null && (vc2Var = (zn9Var = xm9Var.a).F) != null) {
                    vc2Var.I0(zn9Var.E, wm9Var.c);
                    break;
                }
                break;
            default:
                Runnable runnable = ((hdc) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // vc2
    public final og8 J1() {
        return null;
    }

    @Override // vc2
    public final boolean K() {
        return false;
    }

    @Override // zh9
    public final void L0(CharSequence charSequence) {
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        cl9Var.a.w4(charSequence.toString());
    }

    @Override // vc2
    public final boolean L1(long j) {
        return false;
    }

    @Override // vc2
    public final boolean M() {
        return false;
    }

    @Override // vc2
    public final String M0(bd2 bd2Var) {
        return null;
    }

    @Override // vc2
    public final int N() {
        return 0;
    }

    @Override // m2d
    public final String[] O0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // vc2
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override // vc2
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // b47
    public final void Q1(d47 d47Var) {
        Toolbar toolbar = (Toolbar) this.b;
        b9 b9Var = toolbar.a.K;
        if (b9Var == null || !b9Var.g()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((fr4) it.next()).a.t();
            }
        }
    }

    @Override // x96
    public final void R(Object obj) {
        w96 w96Var;
        ry ryVar = ((dud) this.b).b;
        synchronized (ryVar) {
            ryVar.b = false;
            w96Var = ((y96) ryVar.c).b;
        }
        if (w96Var != null) {
            ((tb4) ryVar.d).c(w96Var, 2441);
        }
    }

    @Override // kc6
    public final void R0(nc6 nc6Var, long j, long j2, int i) {
        switch (this.a) {
            case 12:
                break;
            default:
                s08 s08Var = (s08) nc6Var;
                g5b g5bVar = (g5b) this.b;
                if (g5bVar.j) {
                    ic6 a = g5b.a(s08Var, j, j2);
                    kq kqVar = g5bVar.f;
                    kqVar.getClass();
                    kqVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // vc2
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override // vc2
    public final iw1 S() {
        return null;
    }

    @Override // zh9
    public final bpb S0() {
        return (pi9) this.b;
    }

    @Override // jk2
    public final boolean V0(float f, float f2) {
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                wm9 h0 = xm9Var.h0(f, f2);
                if (h0 == null || h0.b) {
                    h0 = null;
                }
                xm9Var.b0 = h0;
                return h0 != null;
            default:
                int L = hm.L(9.0f);
                RectF rectF = ((hdc) this.b).g;
                float f3 = -L;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = L;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override // vc2
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        return false;
    }

    @Override // jk2
    public final boolean W0(View view, float f, float f2) {
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                if (xm9Var.b0 != null) {
                    wm9 h0 = xm9Var.h0(f, f2);
                    wm9 wm9Var = xm9Var.b0;
                    if (h0 == wm9Var) {
                        zn9 zn9Var = xm9Var.a;
                        vc2 vc2Var = zn9Var.F;
                        if (vc2Var != null) {
                            vc2Var.l0(zn9Var.E, wm9Var.c);
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    @Override // vc2
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override // gvb
    public final void X(boolean z, float f) {
        ((jbb) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // zh9
    public final ml0 Y0() {
        return ((pi9) this.b).a;
    }

    @Override // jk2
    public final boolean Y1() {
        switch (this.a) {
            case 6:
                return true;
            default:
                return false;
        }
    }

    @Override // vc2
    public final boolean Z() {
        return false;
    }

    @Override // p9d
    public final void a() {
        r9d r9dVar = (r9d) this.b;
        ReentrantLock reentrantLock = r9dVar.a;
        reentrantLock.lock();
        try {
            r9dVar.m = new j9d(r9dVar, r9dVar.j, r9dVar.k, r9dVar.d, r9dVar.l, reentrantLock, r9dVar.c);
            r9dVar.m.H1();
            r9dVar.b.signalAll();
        } finally {
            r9dVar.a.unlock();
        }
    }

    @Override // vc2
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    @Override // jy9
    public final zj6 a1() {
        return null;
    }

    @Override // kc9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 26:
                d48 d48Var = (d48) obj3;
                wdd wddVar = (wdd) obj;
                Bundle B = wddVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                ndd nddVar = new ndd((TaskCompletionSource) obj2, b2);
                try {
                    vkf vkfVar = (vkf) wddVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = apd.a;
                    obtain.writeInt(1);
                    d48Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(nddVar);
                    try {
                        vkfVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    nddVar.R(Status.h, null);
                    return;
                }
            default:
                zaf zafVar = (zaf) ((rvd) obj).k();
                hsd hsdVar = new hsd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = zafVar.R();
                int i2 = rod.a;
                R.writeInt(1);
                ((mf6) obj3).writeToParcel(R, 0);
                rod.c(R, hsdVar);
                R.writeString(null);
                zafVar.V(R, 63);
                return;
        }
    }

    @Override // vc2
    public final boolean b() {
        return ((vtb) this.b).a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // hhd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(String str, long j, int i, tgd tgdVar, long j2, long j3) {
        int i2;
        Iterator it;
        old oldVar = (old) this.b;
        try {
            i2 = i;
            try {
                oldVar.a(new xkd(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                hg6 hg6Var = nc9.k;
                Log.e(hg6Var.a, hg6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = oldVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = oldVar.q.i.iterator();
        while (it.hasNext()) {
            ((mc9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // p9d
    public final kh0 c(kh0 kh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // vc2
    public final boolean c0() {
        return ((vtb) this.b).a();
    }

    @Override // kc6
    public final lc6 c2(nc6 nc6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 12:
                ((n73) this.b).a.y(iOException);
                return oz6.y;
            default:
                s08 s08Var = (s08) nc6Var;
                lc6 lc6Var = oz6.y;
                g5b g5bVar = (g5b) this.b;
                if (g5bVar.j) {
                    int i2 = iOException instanceof hk5 ? ((hk5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        oz6 oz6Var = g5bVar.i;
                        oz6Var.getClass();
                        oz6Var.c0(null);
                        xjb xjbVar = g5bVar.h;
                        xjbVar.getClass();
                        xjbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) s08Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    rid.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            d5b d5bVar = g5bVar.g;
                            if (d5bVar != null) {
                                long j4 = d5bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        xjb xjbVar2 = g5bVar.h;
                        xjbVar2.getClass();
                        xjbVar2.a.postDelayed(new f5b(g5bVar, b), j3);
                    } else {
                        z = true;
                    }
                    g5bVar.c.e(new z58(this, iOException, z));
                    ic6 a = g5b.a(s08Var, j, j2);
                    kq kqVar = g5bVar.f;
                    kqVar.getClass();
                    kqVar.s(a, 8, iOException, z);
                }
                return lc6Var;
        }
    }

    @Override // m2d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) pz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // zh9
    public final boolean d1() {
        cl9 cl9Var = ((pi9) this.b).T;
        return cl9Var != null && cl9Var.a.X4();
    }

    @Override // zh9, ui9
    public final void e(vi9 vi9Var) {
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var != null) {
            hl9 hl9Var = cl9Var.a;
            hl9Var.k4(vi9Var);
            hl9Var.p3.k(vi9Var, true);
        }
    }

    @Override // jk2
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override // kc6
    public final void f0(nc6 nc6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 12:
                n73 n73Var = (n73) this.b;
                synchronized (bld.b) {
                    z = bld.c;
                }
                if (z) {
                    n73Var.a();
                    return;
                } else {
                    n73Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                s08 s08Var = (s08) nc6Var;
                if (((g5b) this.b).j) {
                    d5b d5bVar = (d5b) s08Var.f;
                    d5bVar.getClass();
                    g5b g5bVar = (g5b) this.b;
                    g5bVar.g = d5bVar;
                    byte b = 0;
                    g5bVar.c.e(new e5b(this, d5bVar, b));
                    g5b g5bVar2 = (g5b) this.b;
                    Uri uri = g5bVar2.d;
                    uri.getClass();
                    Uri uri2 = d5bVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || n5f.a(uri3)[0] == -1) ? n5f.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    g5bVar2.d = uri;
                    long j3 = d5bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    xjb xjbVar = ((g5b) this.b).h;
                    xjbVar.getClass();
                    xjbVar.a.postDelayed(new f5b((g5b) this.b, b), j3);
                    ic6 a = g5b.a(s08Var, j, j2);
                    kq kqVar = ((g5b) this.b).f;
                    kqVar.getClass();
                    kqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // zh9
    public final void f2() {
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var != null) {
            cl9Var.a.Y3();
        }
    }

    @Override // jk2
    public final void g(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // y9d
    public final void g1(Bundle bundle) {
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = kbdVar.k;
            if (bundle2 == null) {
                kbdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            kbdVar.l = cu2.f;
            kbdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // jz8
    public final Object get() {
        return new ica((sca) ((iz8) this.b).get());
    }

    @Override // m1a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((nrb) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // jk2
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // m2d
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) pz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // vc2
    public final boolean h() {
        return true;
    }

    @Override // m1a
    public final int i0() {
        return ((nrb) this.b).b;
    }

    @Override // vc2
    public final boolean i1() {
        return false;
    }

    @Override // vc2
    public final boolean i2(int i) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // pn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(qn4 qn4Var, fy2 fy2Var) {
        g2 g2Var;
        int i;
        zu9 zu9Var;
        if (fy2Var instanceof g2) {
            g2Var = (g2) fy2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                icc iccVar = icc.a;
                if (i != 0) {
                    w0f.b(obj);
                    zu9 zu9Var2 = new zu9(qn4Var, g2Var.getContext());
                    try {
                        g2Var.a = zu9Var2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((kt4) this.b).invoke(zu9Var2, g2Var);
                            bz2 bz2Var = bz2.a;
                            if (invoke != bz2Var) {
                                invoke = iccVar;
                            }
                            if (invoke == bz2Var) {
                                return bz2Var;
                            }
                            zu9Var = zu9Var2;
                        } catch (Throwable th) {
                            th = th;
                            zu9Var = zu9Var2;
                            zu9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zu9Var = g2Var.a;
                    try {
                        w0f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        zu9Var.releaseIntercepted();
                        throw th;
                    }
                }
                zu9Var.releaseIntercepted();
                return iccVar;
            }
        }
        g2Var = new g2(this, fy2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        icc iccVar2 = icc.a;
        if (i != 0) {
        }
        zu9Var.releaseIntercepted();
        return iccVar2;
    }

    @Override // vc2
    public final /* synthetic */ boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override // vc2
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        return false;
    }

    @Override // vc2
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override // vc2
    public final boolean k1(bd2 bd2Var, int i) {
        return i == ((vtb) this.b).y;
    }

    @Override // jk2
    public final void l(float f, float f2) {
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                wm9 h0 = xm9Var.h0(f, f2);
                wm9 wm9Var = xm9Var.b0;
                if (h0 != wm9Var) {
                    wm9Var = null;
                }
                xm9Var.k0(wm9Var);
                break;
        }
    }

    @Override // vc2
    public final dpb l2() {
        return null;
    }

    @Override // p9d
    public final boolean m1() {
        return true;
    }

    @Override // zh9
    public final void n() {
        pi9 pi9Var = (pi9) this.b;
        cl9 cl9Var = pi9Var.T;
        if (cl9Var != null) {
            cl9Var.a.V3(pi9Var.a);
        }
    }

    public final int n2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        dw4 dw4Var = (dw4) this.b;
        if (iArr.length == 0) {
            vr8.c();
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
            int i7 = dw4Var.a[(dw4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        dw4 dw4Var2 = dw4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = dw4Var.c(i7, i2) ^ iArr2[i9];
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
        ew4 ew4Var = new ew4(dw4Var, iArr5);
        ew4 a = dw4Var.a(i, 1);
        ew4 ew4Var2 = dw4Var.c;
        if (a.d() >= ew4Var.d()) {
            a = ew4Var;
            ew4Var = a;
        }
        ew4 ew4Var3 = dw4Var.d;
        ew4 ew4Var4 = a;
        ew4 ew4Var5 = ew4Var;
        ew4 ew4Var6 = ew4Var4;
        ew4 ew4Var7 = ew4Var2;
        while ((ew4Var6.d() << 1) >= i) {
            if (ew4Var6.e()) {
                throw new db9("r_{i-1} was zero");
            }
            int b = dw4Var.b(ew4Var6.c(ew4Var6.d()));
            ew4 ew4Var8 = ew4Var2;
            while (ew4Var5.d() >= ew4Var6.d() && !ew4Var5.e()) {
                int d = ew4Var5.d() - ew4Var6.d();
                int c = dw4Var.c(ew4Var5.c(ew4Var5.d()), b);
                ew4Var8 = ew4Var8.a(dw4Var.a(d, c));
                ew4Var5 = ew4Var5.a(ew4Var6.h(d, c));
            }
            ew4 a2 = ew4Var8.g(ew4Var3).a(ew4Var7);
            if (ew4Var5.d() >= ew4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + ew4Var5 + ", rLast: " + ew4Var6);
            }
            ew4 ew4Var9 = ew4Var5;
            ew4Var5 = ew4Var6;
            ew4Var6 = ew4Var9;
            ew4Var7 = ew4Var3;
            ew4Var3 = a2;
        }
        int c2 = ew4Var3.c(0);
        if (c2 == 0) {
            throw new db9("sigmaTilde(0) was zero");
        }
        int b2 = dw4Var.b(c2);
        ew4[] ew4VarArr = {ew4Var3.f(b2), ew4Var6.f(b2)};
        ew4 ew4Var10 = ew4VarArr[0];
        ew4 ew4Var11 = ew4VarArr[1];
        int d2 = ew4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{ew4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < dw4Var.e && i10 < d2; i11++) {
                if (ew4Var10.b(i11) == 0) {
                    iArr6[i10] = dw4Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new db9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = dw4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = dw4Var.c(iArr3[i14], b3);
                    i13 = dw4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = dw4Var.c(ew4Var11.b(b3), dw4Var.b(i13));
            iArr7[i12] = c4;
            if (dw4Var.g) {
                iArr7[i12] = dw4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                vr8.c();
                return 0;
            }
            int i17 = length4 - dw4Var.b[i16];
            if (i17 < 0) {
                throw new db9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    @Override // m1a
    public final void o(boolean z, float f) {
        ((nrb) this.b).e.C0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // vc2
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // zh9
    public final void o1(int i, int i2) {
        uj9 uj9Var;
        cl9 cl9Var = ((pi9) this.b).T;
        if (cl9Var == null || (uj9Var = cl9Var.a.R3) == null) {
            return;
        }
        uj9Var.f(i, i2);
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

    @Override // jy9
    public final void p(int i) {
        rxc rxcVar = (rxc) this.b;
        if (rxcVar.r || i != rxcVar.K) {
            return;
        }
        rxcVar.j0(rxcVar.O.getText().toString().trim());
    }

    @Override // jk2
    public final void p0() {
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                xm9Var.k0(xm9Var.b0);
                break;
            default:
                ((hdc) this.b).h.c(true);
                break;
        }
    }

    public final void p2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < S; i6++) {
            View R = recyclerView.e.R(i6);
            xa9 V = RecyclerView.V(R);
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
                ((ja9) R.getLayoutParams()).c = true;
            }
        }
        vi2 vi2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) vi2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            xa9 xa9Var = (xa9) arrayList2.get(size);
            if (xa9Var != null && (i3 = xa9Var.c) >= i && i3 < i5) {
                xa9Var.a(2);
                vi2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override // vc2
    public final void q1(bd2 bd2Var, int i) {
        vtb vtbVar = (vtb) this.b;
        bab babVar = vtbVar.E;
        if (vtbVar.a()) {
            vtbVar.y = 2;
            bd2Var.invalidate();
            hm.r(babVar);
            hm.d3(babVar, 5000L);
        }
    }

    public final void q2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        for (int i3 = 0; i3 < S; i3++) {
            xa9 V = RecyclerView.V(recyclerView.e.R(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            xa9 xa9Var = (xa9) arrayList.get(i4);
            if (xa9Var != null && xa9Var.c >= i) {
                xa9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // jk2
    public final void r(View view, float f, float f2) {
        byte b = this.a;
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
        int S = recyclerView.e.S();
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
        for (int i11 = 0; i11 < S; i11++) {
            xa9 V = RecyclerView.V(recyclerView.e.R(i11));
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
            xa9 xa9Var = (xa9) arrayList.get(i12);
            if (xa9Var != null && (i8 = xa9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    xa9Var.n(i2 - i, false);
                } else {
                    xa9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // vc2
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // vc2
    public final String t(long j) {
        return null;
    }

    @Override // hhd
    public final void t0(String str, long j, long j2, long j3) {
        old oldVar = (old) this.b;
        try {
            oldVar.a(new xkd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            hg6 hg6Var = nc9.k;
            Log.e(hg6Var.a, hg6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = oldVar.q.i.iterator();
        while (it.hasNext()) {
            ((mc9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // vc2
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
        vtb vtbVar = (vtb) this.b;
        bab babVar = vtbVar.E;
        if (vtbVar.a()) {
            vtbVar.y = 2;
            hm.r(babVar);
            hm.d3(babVar, 5000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t2(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        m29 m29Var = ((i29) this.b).e;
        if (m29Var == null || m29Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (m29Var.c.d && i == 2) {
            b = 1;
        }
        m29Var.d = b;
        m29Var.f().edit().putBoolean("qrNoPaidPermanent", m29Var.d == 2).apply();
        byte b2 = m29Var.d;
        if (b2 == 0) {
            if (m29Var.n != 0) {
                ConnectionsManager.getInstance(m29Var.a).cancelRequest(m29Var.n, true);
                m29Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = m29Var.c()) != null) {
            m29Var.f = c;
            m29Var.b.setFreeLink(m29Var.d(c));
        }
        m29Var.n(false, m29Var.d == 1);
    }

    @Override // vc2
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    @Override // y9d
    public final void v(cu2 cu2Var) {
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            kbdVar.l = cu2Var;
            kbdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kc6
    public final void w(nc6 nc6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 12:
                break;
            default:
                s08 s08Var = (s08) nc6Var;
                g5b g5bVar = (g5b) this.b;
                if (g5bVar.j) {
                    ic6 a = g5b.a(s08Var, j, j2);
                    kq kqVar = g5bVar.f;
                    kqVar.getClass();
                    kqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // vc2
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean w1() {
        return false;
    }

    @Override // jk2
    public final void x0() {
        switch (this.a) {
            case 6:
                xm9 xm9Var = (xm9) this.b;
                xm9Var.k0(null);
                xm9Var.b0 = null;
                break;
            default:
                ((hdc) this.b).h.c(false);
                break;
        }
    }

    @Override // vc2
    public final boolean y0(long j) {
        return false;
    }

    @Override // y9d
    public final void z0(int i) {
        cu2 cu2Var;
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            if (kbdVar.n || (cu2Var = kbdVar.m) == null || !cu2Var.c()) {
                kbdVar.n = false;
                kbdVar.b.z0(i);
                kbdVar.m = null;
                kbdVar.l = null;
            } else {
                kbdVar.n = true;
                kbdVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public /* synthetic */ e29(byte b) {
        this.a = b;
    }

    public /* synthetic */ e29(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vc2
    public final void Q0() {
    }

    @Override // gvb
    public final void S1() {
    }

    @Override // gvb
    public final void V() {
    }

    @Override // vc2
    public final void d() {
    }

    @Override // vc2
    public final void d2() {
    }

    @Override // vc2
    public final void i() {
    }

    @Override // vc2
    public final void k2() {
    }

    @Override // vc2
    public final void q() {
    }

    @Override // vc2
    public final void r0() {
    }

    @Override // m1a
    public final void x() {
    }

    @Override // vc2
    public final void z1() {
    }

    @Override // vc2
    public final void A(bd2 bd2Var) {
    }

    @Override // vc2
    public final void C0(bd2 bd2Var) {
    }

    @Override // gvb
    public final void E1(float f) {
    }

    @Override // p9d
    public final void F0(int i) {
    }

    @Override // vc2
    public final void G(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G1(bd2 bd2Var) {
    }

    @Override // gvb
    public final void H0(float f) {
    }

    @Override // vc2
    public final void I1(bd2 bd2Var) {
    }

    @Override // p9d
    public final void J(Bundle bundle) {
    }

    @Override // vc2
    public final void J0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void O(bd2 bd2Var) {
    }

    @Override // gvb
    public final void P1(float f) {
    }

    @Override // vc2
    public final void Q(bd2 bd2Var) {
    }

    @Override // vc2
    public final void T(s67 s67Var) {
    }

    @Override // vc2
    public final void T0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void X0(bd2 bd2Var) {
    }

    @Override // jy9
    public final void X1(ArrayList arrayList) {
    }

    @Override // vc2
    public final void Y(int i) {
    }

    @Override // vc2
    public final void Z0(bd2 bd2Var) {
    }

    @Override // gvb
    public final void Z1(float f) {
    }

    @Override // gvb
    public final void c1(long j) {
    }

    @Override // vc2
    public final void d0(s67 s67Var) {
    }

    @Override // gvb
    public final void e1(boolean z) {
    }

    @Override // vc2
    public final void e2(bd2 bd2Var) {
    }

    @Override // gvb
    public final void f(int i) {
    }

    @Override // vc2
    public final void g0(String str) {
    }

    @Override // gvb
    public final void g2(long j) {
    }

    @Override // vc2
    public final void h1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void j0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void k(bd2 bd2Var) {
    }

    @Override // gvb
    public final void m0(float f) {
    }

    @Override // vc2
    public final void m2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void n1(p67 p67Var) {
    }

    @Override // gvb
    public final void s(float f) {
    }

    @Override // gvb
    public final void s1(float f) {
    }

    @Override // gvb
    public final void v0(boolean z) {
    }

    @Override // vc2
    public final void v1(bd2 bd2Var) {
    }

    @Override // gvb
    public final void y(float f) {
    }

    private final void s2(float f, float f2) {
    }

    @Override // vc2
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override // gvb
    public final void B0(float f, int i) {
    }

    @Override // gvb
    public final void C(long j, boolean z) {
    }

    @Override // vc2
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void K1(String str, String str2) {
    }

    @Override // vc2
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override // gvb
    public final void O1(float f, int i) {
    }

    @Override // vc2
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // vc2
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // gvb
    public final void b2(int i, long j) {
    }

    @Override // vc2
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override // gvb
    public final void p1(float f, int i) {
    }

    @Override // vc2
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override // vc2
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    private final void A2(View view, float f, float f2) {
    }

    private final void B2(View view, float f, float f2) {
    }

    private final void w2(View view, float f, float f2) {
    }

    private final void x2(View view, float f, float f2) {
    }

    private final void y2(View view, float f, float f2) {
    }

    private final void z2(View view, float f, float f2) {
    }

    @Override // vc2
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // vc2
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override // vc2
    public final void K0(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // vc2
    public final void a2(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void f1(bd2 bd2Var, float f, float f2) {
    }

    @Override // vc2
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override // vc2
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void u(bd2 bd2Var, float f, float f2) {
    }

    @Override // p9d
    public final void x1(cu2 cu2Var, ap apVar, boolean z) {
    }

    private final void u2(nc6 nc6Var, long j, long j2, boolean z) {
    }

    private final void v2(nc6 nc6Var, long j, long j2, int i) {
    }

    @Override // vc2
    public final void W(bd2 bd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // vc2
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // vc2
    public final void q0(bd2 bd2Var, float f, float f2, boolean z) {
    }

    @Override // vc2
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // vc2
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // vc2
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // vc2
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
