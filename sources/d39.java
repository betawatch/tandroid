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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d39 implements yi9, lj2, on4, i09, tc6, bwb, l2a, zb2, j47, iz9, t3d, vad, ebd, hd9, nid, fa6 {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ d39(h44 h44Var) {
        this.a = (byte) 1;
        this.b = (kod) h44Var.b;
    }

    @Override // zb2
    public final boolean A1(hm hmVar) {
        return false;
    }

    @Override // j47
    public final boolean B(l47 l47Var, MenuItem menuItem) {
        return false;
    }

    @Override // yi9
    public final void B1() {
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var != null) {
            em9 em9Var = zl9Var.a;
            rk9 rk9Var = em9Var.R3;
            if (rk9Var != null) {
                rk9Var.g();
            }
            em9Var.p3.onContentChanged();
        }
    }

    @Override // iz9
    public final boolean C1(int i) {
        return true;
    }

    @Override // iz9
    public final ik6 D0() {
        return null;
    }

    @Override // lj2
    public final void D1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // zb2
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // yi9
    public final ypb E0() {
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var == null) {
            return null;
        }
        return zl9Var.a.getTextSelectionHelper();
    }

    @Override // zb2
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // zb2
    public final void H(fc2 fc2Var, int i, float f, float f2, boolean z) {
        qub qubVar = (qub) this.b;
        qbb qbbVar = qubVar.E;
        if (qubVar.a()) {
            qubVar.y = 0;
            fc2Var.invalidate();
            hl.r(qbbVar);
            hl.e3(qbbVar, 5000L);
        }
    }

    @Override // vad
    public final void H1() {
        xad xadVar = (xad) this.b;
        Iterator it = ((js) xadVar.f.values()).iterator();
        while (it.hasNext()) {
            ((v15) it.next()).c();
        }
        xadVar.o.G = Collections.EMPTY_SET;
    }

    @Override // lj2
    public final void I(float f, float f2) {
        wo9 wo9Var;
        zb2 zb2Var;
        switch (this.a) {
            case 6:
                un9 un9Var = (un9) this.b;
                tn9 tn9Var = un9Var.d0;
                if (tn9Var != null && (zb2Var = (wo9Var = un9Var.a).F) != null) {
                    zb2Var.I0(wo9Var.E, tn9Var.c);
                    break;
                }
                break;
            default:
                Runnable runnable = ((dec) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // zb2
    public final nh8 J1() {
        return null;
    }

    @Override // zb2
    public final boolean K() {
        return false;
    }

    @Override // yi9
    public final void L0(CharSequence charSequence) {
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        zl9Var.a.x4(charSequence.toString());
    }

    @Override // zb2
    public final boolean L1(long j) {
        return false;
    }

    @Override // zb2
    public final boolean M() {
        return false;
    }

    @Override // zb2
    public final String M0(fc2 fc2Var) {
        return null;
    }

    @Override // zb2
    public final int N() {
        return 0;
    }

    @Override // t3d
    public final String[] O0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // zb2
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override // zb2
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // j47
    public final void Q1(l47 l47Var) {
        Toolbar toolbar = (Toolbar) this.b;
        b9 b9Var = toolbar.a.K;
        if (b9Var == null || !b9Var.g()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((fr4) it.next()).a.t();
            }
        }
    }

    @Override // fa6
    public final void R(Object obj) {
        ea6 ea6Var;
        qx qxVar = ((kvd) this.b).b;
        synchronized (qxVar) {
            qxVar.b = false;
            ea6Var = ((ga6) qxVar.c).b;
        }
        if (ea6Var != null) {
            ((sb4) qxVar.d).c(ea6Var, 2441);
        }
    }

    @Override // tc6
    public final void R0(wc6 wc6Var, long j, long j2, int i) {
        switch (this.a) {
            case 12:
                break;
            default:
                n18 n18Var = (n18) wc6Var;
                f6b f6bVar = (f6b) this.b;
                if (f6bVar.j) {
                    rc6 a = f6b.a(n18Var, j, j2);
                    kp kpVar = f6bVar.f;
                    kpVar.getClass();
                    kpVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // zb2
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override // zb2
    public final lv1 S() {
        return null;
    }

    @Override // yi9
    public final xpb S0() {
        return (nj9) this.b;
    }

    @Override // lj2
    public final boolean T0(float f, float f2) {
        switch (this.a) {
            case 6:
                un9 un9Var = (un9) this.b;
                tn9 j0 = un9Var.j0(f, f2);
                if (j0 == null || j0.b) {
                    j0 = null;
                }
                un9Var.d0 = j0;
                return j0 != null;
            default:
                int M = hl.M(9.0f);
                RectF rectF = ((dec) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override // zb2
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        return false;
    }

    @Override // lj2
    public final boolean W0(View view, float f, float f2) {
        switch (this.a) {
            case 6:
                un9 un9Var = (un9) this.b;
                if (un9Var.d0 != null) {
                    tn9 j0 = un9Var.j0(f, f2);
                    tn9 tn9Var = un9Var.d0;
                    if (j0 == tn9Var) {
                        wo9 wo9Var = un9Var.a;
                        zb2 zb2Var = wo9Var.F;
                        if (zb2Var != null) {
                            zb2Var.l0(wo9Var.E, tn9Var.c);
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    @Override // zb2
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    @Override // bwb
    public final void X(boolean z, float f) {
        ((b8b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // yi9
    public final mk0 X0() {
        return ((nj9) this.b).a;
    }

    @Override // lj2
    public final boolean Y1() {
        switch (this.a) {
            case 6:
                return true;
            default:
                return false;
        }
    }

    @Override // zb2
    public final boolean Z() {
        return false;
    }

    @Override // iz9
    public final ik6 Z0() {
        return null;
    }

    @Override // vad
    public final void a() {
        xad xadVar = (xad) this.b;
        ReentrantLock reentrantLock = xadVar.a;
        reentrantLock.lock();
        try {
            xadVar.m = new pad(xadVar, xadVar.j, xadVar.k, xadVar.d, xadVar.l, reentrantLock, xadVar.c);
            xadVar.m.H1();
            xadVar.b.signalAll();
        } finally {
            xadVar.a.unlock();
        }
    }

    @Override // zb2
    public final CharacterStyle a0(fc2 fc2Var) {
        return null;
    }

    @Override // hd9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 26:
                a58 a58Var = (a58) obj3;
                cfd cfdVar = (cfd) obj;
                Bundle B = cfdVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                ted tedVar = new ted((TaskCompletionSource) obj2, b2);
                try {
                    bmf bmfVar = (bmf) cfdVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = gqd.a;
                    obtain.writeInt(1);
                    a58Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(tedVar);
                    try {
                        bmfVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    tedVar.R(Status.h, null);
                    return;
                }
            default:
                fcf fcfVar = (fcf) ((xwd) obj).k();
                ntd ntdVar = new ntd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = fcfVar.R();
                int i2 = xpd.a;
                R.writeInt(1);
                ((wf6) obj3).writeToParcel(R, 0);
                xpd.c(R, ntdVar);
                R.writeString(null);
                fcfVar.V(R, 63);
                return;
        }
    }

    @Override // zb2
    public final boolean b() {
        return ((qub) this.b).a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // nid
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(String str, long j, int i, zhd zhdVar, long j2, long j3) {
        int i2;
        Iterator it;
        umd umdVar = (umd) this.b;
        try {
            i2 = i;
            try {
                umdVar.a(new dmd(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                rg6 rg6Var = kd9.k;
                Log.e(rg6Var.a, rg6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = umdVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = umdVar.q.i.iterator();
        while (it.hasNext()) {
            ((jd9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // vad
    public final jg0 c(jg0 jg0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // zb2
    public final boolean c0() {
        return ((qub) this.b).a();
    }

    @Override // tc6
    public final uc6 c2(wc6 wc6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 12:
                ((r63) this.b).a.y(iOException);
                return wz6.y;
            default:
                n18 n18Var = (n18) wc6Var;
                uc6 uc6Var = wz6.y;
                f6b f6bVar = (f6b) this.b;
                if (f6bVar.j) {
                    int i2 = iOException instanceof qk5 ? ((qk5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        wz6 wz6Var = f6bVar.i;
                        wz6Var.getClass();
                        wz6Var.c0(null);
                        ukb ukbVar = f6bVar.h;
                        ukbVar.getClass();
                        ukbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) n18Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    xjd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            d6b d6bVar = f6bVar.g;
                            if (d6bVar != null) {
                                long j4 = d6bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        ukb ukbVar2 = f6bVar.h;
                        ukbVar2.getClass();
                        ukbVar2.a.postDelayed(new e6b(f6bVar, b), j3);
                    } else {
                        z = true;
                    }
                    f6bVar.c.e(new x68(this, iOException, z));
                    rc6 a = f6b.a(n18Var, j, j2);
                    kp kpVar = f6bVar.f;
                    kpVar.getClass();
                    kpVar.s(a, 8, iOException, z);
                }
                return uc6Var;
        }
    }

    @Override // t3d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) qy0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // yi9
    public final boolean d1() {
        zl9 zl9Var = ((nj9) this.b).T;
        return zl9Var != null && zl9Var.a.Y4();
    }

    @Override // yi9
    public final void e(tj9 tj9Var) {
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var != null) {
            em9 em9Var = zl9Var.a;
            em9Var.l4(tj9Var);
            em9Var.p3.u(tj9Var, true);
        }
    }

    @Override // lj2
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override // tc6
    public final void f0(wc6 wc6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 12:
                r63 r63Var = (r63) this.b;
                synchronized (lmd.b) {
                    z = lmd.c;
                }
                if (z) {
                    r63Var.a();
                    return;
                } else {
                    r63Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                n18 n18Var = (n18) wc6Var;
                if (((f6b) this.b).j) {
                    d6b d6bVar = (d6b) n18Var.f;
                    d6bVar.getClass();
                    f6b f6bVar = (f6b) this.b;
                    f6bVar.g = d6bVar;
                    f6bVar.c.e(new u0b(this, d6bVar, (byte) 3));
                    f6b f6bVar2 = (f6b) this.b;
                    Uri uri = f6bVar2.d;
                    uri.getClass();
                    Uri uri2 = d6bVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || w6f.a(uri3)[0] == -1) ? w6f.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    f6bVar2.d = uri;
                    long j3 = d6bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    ukb ukbVar = ((f6b) this.b).h;
                    ukbVar.getClass();
                    ukbVar.a.postDelayed(new e6b((f6b) this.b, b), j3);
                    rc6 a = f6b.a(n18Var, j, j2);
                    kp kpVar = ((f6b) this.b).f;
                    kpVar.getClass();
                    kpVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // yi9
    public final void f2() {
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var != null) {
            zl9Var.a.Z3();
        }
    }

    @Override // lj2
    public final void g(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // ebd
    public final void g1(Bundle bundle) {
        qcd qcdVar = (qcd) this.b;
        ReentrantLock reentrantLock = qcdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = qcdVar.k;
            if (bundle2 == null) {
                qcdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            qcdVar.l = gt2.f;
            qcdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // j09
    public final Object get() {
        return new ida((sda) ((i09) this.b).get());
    }

    @Override // l2a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((isb) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // lj2
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // t3d
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) qy0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // zb2
    public final boolean h() {
        return true;
    }

    @Override // l2a
    public final int i0() {
        return ((isb) this.b).b;
    }

    @Override // zb2
    public final boolean i1() {
        return false;
    }

    @Override // zb2
    public final boolean i2(int i) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // on4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(pn4 pn4Var, kx2 kx2Var) {
        g2 g2Var;
        int i;
        xv9 xv9Var;
        if (kx2Var instanceof g2) {
            g2Var = (g2) kx2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                edc edcVar = edc.a;
                if (i != 0) {
                    e2f.b(obj);
                    xv9 xv9Var2 = new xv9(pn4Var, g2Var.getContext());
                    try {
                        g2Var.a = xv9Var2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((kt4) this.b).invoke(xv9Var2, g2Var);
                            gy2 gy2Var = gy2.a;
                            if (invoke != gy2Var) {
                                invoke = edcVar;
                            }
                            if (invoke == gy2Var) {
                                return gy2Var;
                            }
                            xv9Var = xv9Var2;
                        } catch (Throwable th) {
                            th = th;
                            xv9Var = xv9Var2;
                            xv9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xv9Var = g2Var.a;
                    try {
                        e2f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        xv9Var.releaseIntercepted();
                        throw th;
                    }
                }
                xv9Var.releaseIntercepted();
                return edcVar;
            }
        }
        g2Var = new g2(this, kx2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        edc edcVar2 = edc.a;
        if (i != 0) {
        }
        xv9Var.releaseIntercepted();
        return edcVar2;
    }

    @Override // zb2
    public final /* synthetic */ boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override // zb2
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        return false;
    }

    @Override // zb2
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override // zb2
    public final boolean k1(fc2 fc2Var, int i) {
        return i == ((qub) this.b).y;
    }

    @Override // lj2
    public final void l(float f, float f2) {
        switch (this.a) {
            case 6:
                un9 un9Var = (un9) this.b;
                tn9 j0 = un9Var.j0(f, f2);
                tn9 tn9Var = un9Var.d0;
                if (j0 != tn9Var) {
                    tn9Var = null;
                }
                un9Var.m0(tn9Var);
                break;
        }
    }

    @Override // zb2
    public final zpb l2() {
        return null;
    }

    @Override // vad
    public final boolean m1() {
        return true;
    }

    @Override // yi9
    public final void n() {
        nj9 nj9Var = (nj9) this.b;
        zl9 zl9Var = nj9Var.T;
        if (zl9Var != null) {
            zl9Var.a.W3(nj9Var.a);
        }
    }

    public final int n2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        dw4 dw4Var = (dw4) this.b;
        if (iArr.length == 0) {
            vd8.d();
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
                throw new ac9("r_{i-1} was zero");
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
            throw new ac9("sigmaTilde(0) was zero");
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
                throw new ac9("Error locator degree does not match number of roots");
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
                vd8.d();
                return 0;
            }
            int i17 = length4 - dw4Var.b[i16];
            if (i17 < 0) {
                throw new ac9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    @Override // l2a
    public final void o(boolean z, float f) {
        ((isb) this.b).e.B0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // zb2
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // yi9
    public final void o1(int i, int i2) {
        rk9 rk9Var;
        zl9 zl9Var = ((nj9) this.b).T;
        if (zl9Var == null || (rk9Var = zl9Var.a.R3) == null) {
            return;
        }
        rk9Var.f(i, i2);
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

    @Override // iz9
    public final void p(int i) {
        syc sycVar = (syc) this.b;
        if (sycVar.r || i != sycVar.K) {
            return;
        }
        sycVar.i0(sycVar.O.getText().toString().trim());
    }

    @Override // lj2
    public final void p0() {
        switch (this.a) {
            case 6:
                un9 un9Var = (un9) this.b;
                un9Var.m0(un9Var.d0);
                break;
            default:
                ((dec) this.b).h.c(true);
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
            ub9 V = RecyclerView.V(R);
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
                ((gb9) R.getLayoutParams()).c = true;
            }
        }
        xh2 xh2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) xh2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ub9 ub9Var = (ub9) arrayList2.get(size);
            if (ub9Var != null && (i3 = ub9Var.c) >= i && i3 < i5) {
                ub9Var.a(2);
                xh2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override // zb2
    public final void q1(fc2 fc2Var, int i) {
        qub qubVar = (qub) this.b;
        qbb qbbVar = qubVar.E;
        if (qubVar.a()) {
            qubVar.y = 2;
            fc2Var.invalidate();
            hl.r(qbbVar);
            hl.e3(qbbVar, 5000L);
        }
    }

    public final void q2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        for (int i3 = 0; i3 < S; i3++) {
            ub9 V = RecyclerView.V(recyclerView.e.R(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ub9 ub9Var = (ub9) arrayList.get(i4);
            if (ub9Var != null && ub9Var.c >= i) {
                ub9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // lj2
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
            ub9 V = RecyclerView.V(recyclerView.e.R(i11));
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
            ub9 ub9Var = (ub9) arrayList.get(i12);
            if (ub9Var != null && (i8 = ub9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    ub9Var.n(i2 - i, false);
                } else {
                    ub9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // zb2
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // zb2
    public final String t(long j) {
        return null;
    }

    @Override // nid
    public final void t0(String str, long j, long j2, long j3) {
        umd umdVar = (umd) this.b;
        try {
            umdVar.a(new dmd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            rg6 rg6Var = kd9.k;
            Log.e(rg6Var.a, rg6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = umdVar.q.i.iterator();
        while (it.hasNext()) {
            ((jd9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // zb2
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
        qub qubVar = (qub) this.b;
        qbb qbbVar = qubVar.E;
        if (qubVar.a()) {
            qubVar.y = 2;
            hl.r(qbbVar);
            hl.e3(qbbVar, 5000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t2(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        l39 l39Var = ((h39) this.b).e;
        if (l39Var == null || l39Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (l39Var.c.d && i == 2) {
            b = 1;
        }
        l39Var.d = b;
        l39Var.f().edit().putBoolean("qrNoPaidPermanent", l39Var.d == 2).apply();
        byte b2 = l39Var.d;
        if (b2 == 0) {
            if (l39Var.n != 0) {
                ConnectionsManager.getInstance(l39Var.a).cancelRequest(l39Var.n, true);
                l39Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = l39Var.c()) != null) {
            l39Var.f = c;
            l39Var.b.setFreeLink(l39Var.d(c));
        }
        l39Var.n(false, l39Var.d == 1);
    }

    @Override // zb2
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    @Override // ebd
    public final void v(gt2 gt2Var) {
        qcd qcdVar = (qcd) this.b;
        ReentrantLock reentrantLock = qcdVar.o;
        reentrantLock.lock();
        try {
            qcdVar.l = gt2Var;
            qcdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // tc6
    public final void w(wc6 wc6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 12:
                break;
            default:
                n18 n18Var = (n18) wc6Var;
                f6b f6bVar = (f6b) this.b;
                if (f6bVar.j) {
                    rc6 a = f6b.a(n18Var, j, j2);
                    kp kpVar = f6bVar.f;
                    kpVar.getClass();
                    kpVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // zb2
    public final boolean w0(fc2 fc2Var) {
        return false;
    }

    @Override // zb2
    public final boolean w1() {
        return false;
    }

    @Override // lj2
    public final void x0() {
        switch (this.a) {
            case 6:
                un9 un9Var = (un9) this.b;
                un9Var.m0(null);
                un9Var.d0 = null;
                break;
            default:
                ((dec) this.b).h.c(false);
                break;
        }
    }

    @Override // zb2
    public final boolean y0(long j) {
        return false;
    }

    @Override // ebd
    public final void z0(int i) {
        gt2 gt2Var;
        qcd qcdVar = (qcd) this.b;
        ReentrantLock reentrantLock = qcdVar.o;
        reentrantLock.lock();
        try {
            if (qcdVar.n || (gt2Var = qcdVar.m) == null || !gt2Var.c()) {
                qcdVar.n = false;
                qcdVar.b.z0(i);
                qcdVar.m = null;
                qcdVar.l = null;
            } else {
                qcdVar.n = true;
                qcdVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public /* synthetic */ d39(byte b) {
        this.a = b;
    }

    public /* synthetic */ d39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zb2
    public final void Q0() {
    }

    @Override // bwb
    public final void S1() {
    }

    @Override // bwb
    public final void V() {
    }

    @Override // zb2
    public final void d() {
    }

    @Override // zb2
    public final void d2() {
    }

    @Override // zb2
    public final void i() {
    }

    @Override // zb2
    public final void k2() {
    }

    @Override // zb2
    public final void q() {
    }

    @Override // zb2
    public final void r0() {
    }

    @Override // l2a
    public final void x() {
    }

    @Override // zb2
    public final void z1() {
    }

    @Override // zb2
    public final void A(fc2 fc2Var) {
    }

    @Override // zb2
    public final void C0(fc2 fc2Var) {
    }

    @Override // bwb
    public final void E1(float f) {
    }

    @Override // vad
    public final void F0(int i) {
    }

    @Override // zb2
    public final void G(fc2 fc2Var) {
    }

    @Override // zb2
    public final void G1(fc2 fc2Var) {
    }

    @Override // bwb
    public final void H0(float f) {
    }

    @Override // zb2
    public final void I1(fc2 fc2Var) {
    }

    @Override // vad
    public final void J(Bundle bundle) {
    }

    @Override // zb2
    public final void J0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void N0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void N1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void O(fc2 fc2Var) {
    }

    @Override // bwb
    public final void P1(float f) {
    }

    @Override // zb2
    public final void Q(fc2 fc2Var) {
    }

    @Override // zb2
    public final void T(a77 a77Var) {
    }

    @Override // zb2
    public final void U0(fc2 fc2Var) {
    }

    @Override // iz9
    public final void X1(ArrayList arrayList) {
    }

    @Override // zb2
    public final void Y(int i) {
    }

    @Override // zb2
    public final void Y0(fc2 fc2Var) {
    }

    @Override // bwb
    public final void Z1(float f) {
    }

    @Override // zb2
    public final void a1(fc2 fc2Var) {
    }

    @Override // bwb
    public final void b1(long j) {
    }

    @Override // zb2
    public final void d0(a77 a77Var) {
    }

    @Override // bwb
    public final void e1(boolean z) {
    }

    @Override // zb2
    public final void e2(fc2 fc2Var) {
    }

    @Override // bwb
    public final void f(int i) {
    }

    @Override // zb2
    public final void g0(String str) {
    }

    @Override // bwb
    public final void g2(long j) {
    }

    @Override // zb2
    public final void h1(fc2 fc2Var) {
    }

    @Override // zb2
    public final void j0(fc2 fc2Var) {
    }

    @Override // zb2
    public final void k(fc2 fc2Var) {
    }

    @Override // bwb
    public final void m0(float f) {
    }

    @Override // zb2
    public final void m2(fc2 fc2Var) {
    }

    @Override // zb2
    public final void n1(x67 x67Var) {
    }

    @Override // bwb
    public final void s(float f) {
    }

    @Override // bwb
    public final void s1(float f) {
    }

    @Override // bwb
    public final void v0(boolean z) {
    }

    @Override // zb2
    public final void v1(fc2 fc2Var) {
    }

    @Override // bwb
    public final void y(float f) {
    }

    private final void s2(float f, float f2) {
    }

    @Override // zb2
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override // bwb
    public final void B0(float f, int i) {
    }

    @Override // bwb
    public final void C(long j, boolean z) {
    }

    @Override // zb2
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // zb2
    public final void K1(String str, String str2) {
    }

    @Override // zb2
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override // bwb
    public final void O1(float f, int i) {
    }

    @Override // zb2
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // zb2
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // bwb
    public final void b2(int i, long j) {
    }

    @Override // zb2
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override // zb2
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // zb2
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override // bwb
    public final void p1(float f, int i) {
    }

    @Override // zb2
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override // zb2
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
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

    @Override // zb2
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // zb2
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override // zb2
    public final void K0(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // zb2
    public final void a2(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void f1(fc2 fc2Var, float f, float f2) {
    }

    @Override // zb2
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override // zb2
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override // zb2
    public final void u(fc2 fc2Var, float f, float f2) {
    }

    @Override // vad
    public final void x1(gt2 gt2Var, zn znVar, boolean z) {
    }

    private final void u2(wc6 wc6Var, long j, long j2, boolean z) {
    }

    private final void v2(wc6 wc6Var, long j, long j2, int i) {
    }

    @Override // zb2
    public final void W(fc2 fc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // zb2
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // zb2
    public final void q0(fc2 fc2Var, float f, float f2, boolean z) {
    }

    @Override // zb2
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // zb2
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // zb2
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // zb2
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
