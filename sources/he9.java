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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class he9 implements jm9, wk2, qp4, g9a, t39, bf6, yzb, w5a, kd2, s67, t2a, s7d, sed, bfd, rg9, lmd, nc6, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ he9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // s67
    public final boolean B(u67 u67Var, MenuItem menuItem) {
        return false;
    }

    @Override // t2a
    public final qm6 C0() {
        return null;
    }

    @Override // kd2
    public final boolean C1(um umVar) {
        return false;
    }

    @Override // jm9
    public final ttb D0() {
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var == null) {
            return null;
        }
        return jp9Var.a.getTextSelectionHelper();
    }

    @Override // kd2
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // kd2
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sed
    public final void G1() {
        ued uedVar = (ued) this.b;
        Iterator it = ((bt) uedVar.f.values()).iterator();
        while (it.hasNext()) {
            ((c45) it.next()).c();
        }
        uedVar.o.G = Collections.EMPTY_SET;
    }

    @Override // kd2
    public final void H(qd2 qd2Var, int i, float f, float f2, boolean z) {
        myb mybVar = (myb) this.b;
        wub wubVar = mybVar.E;
        if (mybVar.a()) {
            mybVar.y = 0;
            qd2Var.invalidate();
            ul.r(wubVar);
            ul.f3(wubVar, 5000L);
        }
    }

    @Override // wk2
    public final void I(float f, float f2) {
        gs9 gs9Var;
        kd2 kd2Var;
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                dr9 dr9Var = er9Var.d0;
                if (dr9Var != null && (kd2Var = (gs9Var = er9Var.a).F) != null) {
                    kd2Var.H0(gs9Var.E, dr9Var.c);
                    break;
                }
                break;
            default:
                Runnable runnable = ((bic) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // jm9
    public final void I0(CharSequence charSequence) {
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        jp9Var.a.B4(charSequence.toString());
    }

    @Override // kd2
    public final xk8 I1() {
        return null;
    }

    @Override // kd2
    public final boolean J() {
        return false;
    }

    @Override // bf6
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        switch (this.a) {
            case 11:
                break;
            default:
                w48 w48Var = (w48) ef6Var;
                aab aabVar = (aab) this.b;
                if (aabVar.j) {
                    ze6 a = aab.a(w48Var, j, j2);
                    cq cqVar = aabVar.f;
                    cqVar.getClass();
                    cqVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // kd2
    public final boolean K1(long j) {
        return false;
    }

    @Override // kd2
    public final boolean L() {
        return false;
    }

    @Override // jm9
    public final stb L0() {
        return (ym9) this.b;
    }

    @Override // kd2
    public final int M() {
        return 0;
    }

    @Override // kd2
    public final String N0(qd2 qd2Var) {
        return null;
    }

    @Override // kd2
    public final int O(qd2 qd2Var) {
        return 0;
    }

    @Override // s7d
    public final String[] P0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // s67
    public final void P1(u67 u67Var) {
        Toolbar toolbar = (Toolbar) this.b;
        d9 d9Var = toolbar.a.K;
        if (d9Var == null || !d9Var.g()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((ht4) it.next()).a.t();
            }
        }
    }

    @Override // nc6
    public final void Q(Object obj) {
        mc6 mc6Var;
        jy jyVar = ((hzd) this.b).b;
        synchronized (jyVar) {
            jyVar.b = false;
            mc6Var = ((oc6) jyVar.c).b;
        }
        if (mc6Var != null) {
            ((wd4) jyVar.d).c(mc6Var, 2441);
        }
    }

    @Override // wk2
    public final boolean Q0(float f, float f2) {
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                dr9 j0 = er9Var.j0(f, f2);
                if (j0 == null || j0.b) {
                    j0 = null;
                }
                er9Var.d0 = j0;
                return j0 != null;
            default:
                int M = ul.M(9.0f);
                RectF rectF = ((bic) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override // kd2
    public final boolean Q1(k97 k97Var) {
        return true;
    }

    @Override // kd2
    public final pw1 R() {
        return null;
    }

    @Override // kd2
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // wk2
    public final boolean T0(View view, float f, float f2) {
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                if (er9Var.d0 != null) {
                    dr9 j0 = er9Var.j0(f, f2);
                    dr9 dr9Var = er9Var.d0;
                    if (j0 == dr9Var) {
                        gs9 gs9Var = er9Var.a;
                        kd2 kd2Var = gs9Var.F;
                        if (kd2Var != null) {
                            kd2Var.k0(gs9Var.E, dr9Var.c);
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    @Override // jm9
    public final ql0 U0() {
        return ((ym9) this.b).a;
    }

    @Override // kd2
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        return false;
    }

    @Override // t2a
    public final qm6 V0() {
        return null;
    }

    @Override // kd2
    public final boolean V1(qd2 qd2Var) {
        return false;
    }

    @Override // yzb
    public final void W(boolean z, float f) {
        ((x6b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // wk2
    public final boolean X1() {
        switch (this.a) {
            case 4:
                return true;
            default:
                return false;
        }
    }

    @Override // kd2
    public final boolean Y() {
        return false;
    }

    @Override // kd2
    public final CharacterStyle Z(qd2 qd2Var) {
        return null;
    }

    @Override // jm9
    public final boolean Z0() {
        jp9 jp9Var = ((ym9) this.b).T;
        return jp9Var != null && jp9Var.a.c5();
    }

    @Override // sed
    public final void a() {
        ued uedVar = (ued) this.b;
        ReentrantLock reentrantLock = uedVar.a;
        reentrantLock.lock();
        try {
            uedVar.m = new med(uedVar, uedVar.j, uedVar.k, uedVar.d, uedVar.l, reentrantLock, uedVar.c);
            uedVar.m.G1();
            uedVar.b.signalAll();
        } finally {
            uedVar.a.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // lmd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(String str, long j, int i, wld wldVar, long j2, long j3) {
        int i2;
        Iterator it;
        sqd sqdVar = (sqd) this.b;
        try {
            i2 = i;
            try {
                sqdVar.a(new bqd(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                zi6 zi6Var = vg9.k;
                Log.e(zi6Var.a, zi6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = sqdVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = sqdVar.q.i.iterator();
        while (it.hasNext()) {
            ((ug9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // rg9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 25:
                l88 l88Var = (l88) obj3;
                zid zidVar = (zid) obj;
                Bundle B = zidVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                qid qidVar = new qid((TaskCompletionSource) obj2, b2);
                try {
                    ypf ypfVar = (ypf) zidVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = eud.a;
                    obtain.writeInt(1);
                    l88Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(qidVar);
                    try {
                        ypfVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    qidVar.R(Status.h, null);
                    return;
                }
            default:
                cgf cgfVar = (cgf) ((u0e) obj).k();
                lxd lxdVar = new lxd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = cgfVar.R();
                int i2 = vtd.a;
                R.writeInt(1);
                ((ei6) obj3).writeToParcel(R, 0);
                vtd.c(R, lxdVar);
                R.writeString(null);
                cgfVar.V(R, 63);
                return;
        }
    }

    @Override // kd2
    public final boolean b() {
        return ((myb) this.b).a();
    }

    @Override // kd2
    public final boolean b0() {
        return ((myb) this.b).a();
    }

    @Override // bf6
    public final cf6 b2(ef6 ef6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 11:
                ((j83) this.b).a.y(iOException);
                return f27.y;
            default:
                w48 w48Var = (w48) ef6Var;
                cf6 cf6Var = f27.y;
                aab aabVar = (aab) this.b;
                if (aabVar.j) {
                    int i2 = iOException instanceof wm5 ? ((wm5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        f27 f27Var = aabVar.i;
                        f27Var.getClass();
                        f27Var.f0(null);
                        oob oobVar = aabVar.h;
                        oobVar.getClass();
                        oobVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) w48Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    vnd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            y9b y9bVar = aabVar.g;
                            if (y9bVar != null) {
                                long j4 = y9bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        oob oobVar2 = aabVar.h;
                        oobVar2.getClass();
                        oobVar2.a.postDelayed(new z9b(aabVar, b), j3);
                    } else {
                        z = true;
                    }
                    aabVar.c.e(new ga8(this, iOException, z));
                    ze6 a = aab.a(w48Var, j, j2);
                    cq cqVar = aabVar.f;
                    cqVar.getClass();
                    cqVar.t(a, 8, iOException, z);
                }
                return cf6Var;
        }
    }

    @Override // sed
    public final mh0 c(mh0 mh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // s7d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) tz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // jm9, dn9
    public final void d(en9 en9Var) {
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var != null) {
            op9 op9Var = jp9Var.a;
            op9Var.p4(en9Var);
            op9Var.q3.k(en9Var, true);
        }
    }

    @Override // wk2
    public final boolean d0() {
        byte b = this.a;
        return true;
    }

    @Override // bfd
    public final void d1(Bundle bundle) {
        ngd ngdVar = (ngd) this.b;
        ReentrantLock reentrantLock = ngdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = ngdVar.k;
            if (bundle2 == null) {
                ngdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            ngdVar.l = wu2.f;
            ngdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // bf6
    public final void e0(ef6 ef6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 11:
                j83 j83Var = (j83) this.b;
                synchronized (jqd.b) {
                    z = jqd.c;
                }
                if (z) {
                    j83Var.a();
                    return;
                } else {
                    j83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                w48 w48Var = (w48) ef6Var;
                if (((aab) this.b).j) {
                    y9b y9bVar = (y9b) w48Var.f;
                    y9bVar.getClass();
                    aab aabVar = (aab) this.b;
                    aabVar.g = y9bVar;
                    aabVar.c.e(new yza((Object) this, (Object) y9bVar, (byte) 15));
                    aab aabVar2 = (aab) this.b;
                    Uri uri = aabVar2.d;
                    uri.getClass();
                    Uri uri2 = y9bVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || yaf.a(uri3)[0] == -1) ? yaf.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    aabVar2.d = uri;
                    long j3 = y9bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    oob oobVar = ((aab) this.b).h;
                    oobVar.getClass();
                    oobVar.a.postDelayed(new z9b((aab) this.b, b), j3);
                    ze6 a = aab.a(w48Var, j, j2);
                    cq cqVar = ((aab) this.b).f;
                    cqVar.getClass();
                    cqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // jm9
    public final void e2() {
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var != null) {
            jp9Var.a.d4();
        }
    }

    @Override // kd2
    public final boolean f() {
        return true;
    }

    @Override // sed
    public final boolean f1() {
        return true;
    }

    @Override // jm9
    public final void g1(int i, int i2) {
        co9 co9Var;
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var == null || (co9Var = jp9Var.a.S3) == null) {
            return;
        }
        co9Var.f(i, i2);
    }

    @Override // u39
    public final Object get() {
        return new uga((eha) ((t39) this.b).get());
    }

    @Override // w5a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((dwb) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // wk2
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // s7d
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) tz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // w5a
    public final int h0() {
        return ((dwb) this.b).b;
    }

    @Override // kd2
    public final boolean h2(int i) {
        return false;
    }

    @Override // wk2
    public final void i(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // kd2
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // qp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(rp4 rp4Var, bz2 bz2Var) {
        g2 g2Var;
        int i;
        iz9 iz9Var;
        if (bz2Var instanceof g2) {
            g2Var = (g2) bz2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                chc chcVar = chc.a;
                if (i != 0) {
                    i6f.b(obj);
                    iz9 iz9Var2 = new iz9(rp4Var, g2Var.getContext());
                    try {
                        g2Var.a = iz9Var2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((ov4) this.b).invoke(iz9Var2, g2Var);
                            xz2 xz2Var = xz2.a;
                            if (invoke != xz2Var) {
                                invoke = chcVar;
                            }
                            if (invoke == xz2Var) {
                                return xz2Var;
                            }
                            iz9Var = iz9Var2;
                        } catch (Throwable th) {
                            th = th;
                            iz9Var = iz9Var2;
                            iz9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iz9Var = g2Var.a;
                    try {
                        i6f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        iz9Var.releaseIntercepted();
                        throw th;
                    }
                }
                iz9Var.releaseIntercepted();
                return chcVar;
            }
        }
        g2Var = new g2(this, bz2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        chc chcVar2 = chc.a;
        if (i != 0) {
        }
        iz9Var.releaseIntercepted();
        return chcVar2;
    }

    @Override // kd2
    public final boolean j0(qd2 qd2Var, boolean z) {
        return false;
    }

    @Override // kd2
    public final utb k2() {
        return null;
    }

    @Override // wk2
    public final void l(float f, float f2) {
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                dr9 j0 = er9Var.j0(f, f2);
                dr9 dr9Var = er9Var.d0;
                if (j0 != dr9Var) {
                    dr9Var = null;
                }
                er9Var.m0(dr9Var);
                break;
        }
    }

    @Override // kd2
    public final boolean l1() {
        return false;
    }

    @Override // kd2
    public final /* synthetic */ boolean m1(k97 k97Var) {
        return iq1.a(k97Var);
    }

    public final int m2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        jy4 jy4Var = (jy4) this.b;
        if (iArr.length == 0) {
            hb8.i();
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
            int i7 = jy4Var.a[(jy4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        jy4 jy4Var2 = jy4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = jy4Var.c(i7, i2) ^ iArr2[i9];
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
        ky4 ky4Var = new ky4(jy4Var, iArr5);
        ky4 a = jy4Var.a(i, 1);
        ky4 ky4Var2 = jy4Var.c;
        if (a.d() >= ky4Var.d()) {
            a = ky4Var;
            ky4Var = a;
        }
        ky4 ky4Var3 = jy4Var.d;
        ky4 ky4Var4 = a;
        ky4 ky4Var5 = ky4Var;
        ky4 ky4Var6 = ky4Var4;
        ky4 ky4Var7 = ky4Var2;
        while ((ky4Var6.d() << 1) >= i) {
            if (ky4Var6.e()) {
                throw new kf9("r_{i-1} was zero");
            }
            int b = jy4Var.b(ky4Var6.c(ky4Var6.d()));
            ky4 ky4Var8 = ky4Var2;
            while (ky4Var5.d() >= ky4Var6.d() && !ky4Var5.e()) {
                int d = ky4Var5.d() - ky4Var6.d();
                int c = jy4Var.c(ky4Var5.c(ky4Var5.d()), b);
                ky4Var8 = ky4Var8.a(jy4Var.a(d, c));
                ky4Var5 = ky4Var5.a(ky4Var6.h(d, c));
            }
            ky4 a2 = ky4Var8.g(ky4Var3).a(ky4Var7);
            if (ky4Var5.d() >= ky4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + ky4Var5 + ", rLast: " + ky4Var6);
            }
            ky4 ky4Var9 = ky4Var5;
            ky4Var5 = ky4Var6;
            ky4Var6 = ky4Var9;
            ky4Var7 = ky4Var3;
            ky4Var3 = a2;
        }
        int c2 = ky4Var3.c(0);
        if (c2 == 0) {
            throw new kf9("sigmaTilde(0) was zero");
        }
        int b2 = jy4Var.b(c2);
        ky4[] ky4VarArr = {ky4Var3.f(b2), ky4Var6.f(b2)};
        ky4 ky4Var10 = ky4VarArr[0];
        ky4 ky4Var11 = ky4VarArr[1];
        int d2 = ky4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{ky4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < jy4Var.e && i10 < d2; i11++) {
                if (ky4Var10.b(i11) == 0) {
                    iArr6[i10] = jy4Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new kf9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = jy4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = jy4Var.c(iArr3[i14], b3);
                    i13 = jy4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = jy4Var.c(ky4Var11.b(b3), jy4Var.b(i13));
            iArr7[i12] = c4;
            if (jy4Var.g) {
                iArr7[i12] = jy4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                hb8.i();
                return 0;
            }
            int i17 = length4 - jy4Var.b[i16];
            if (i17 < 0) {
                throw new kf9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    @Override // w5a
    public final void n(boolean z, float f) {
        ((dwb) this.b).e.C0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // kd2
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // kd2
    public final boolean n1(qd2 qd2Var, int i) {
        return i == ((myb) this.b).y;
    }

    public final void n2(ja jaVar) {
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

    @Override // jm9
    public final void o() {
        ym9 ym9Var = (ym9) this.b;
        jp9 jp9Var = ym9Var.T;
        if (jp9Var != null) {
            jp9Var.a.a4(ym9Var.a);
        }
    }

    @Override // wk2
    public final void o0() {
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                er9Var.m0(er9Var.d0);
                break;
            default:
                ((bic) this.b).h.c(true);
                break;
        }
    }

    public final void o2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < U; i6++) {
            View T = recyclerView.e.T(i6);
            ef9 V = RecyclerView.V(T);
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
                ((qe9) T.getLayoutParams()).c = true;
            }
        }
        ij2 ij2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) ij2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ef9 ef9Var = (ef9) arrayList2.get(size);
            if (ef9Var != null && (i3 = ef9Var.c) >= i && i3 < i5) {
                ef9Var.a(2);
                ij2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final /* synthetic */ void onComplete(Task task) {
        ((CountDownLatch) this.b).countDown();
    }

    @Override // t2a
    public final void p(int i) {
        m2d m2dVar = (m2d) this.b;
        if (m2dVar.r || i != m2dVar.K) {
            return;
        }
        m2dVar.j0(m2dVar.O.getText().toString().trim());
    }

    public final void p2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        for (int i3 = 0; i3 < U; i3++) {
            ef9 V = RecyclerView.V(recyclerView.e.T(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ef9 ef9Var = (ef9) arrayList.get(i4);
            if (ef9Var != null && ef9Var.c >= i) {
                ef9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    public final void q2(int i, int i2) {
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
            ef9 V = RecyclerView.V(recyclerView.e.T(i11));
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
            ef9 ef9Var = (ef9) arrayList.get(i12);
            if (ef9Var != null && (i8 = ef9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    ef9Var.n(i2 - i, false);
                } else {
                    ef9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // wk2
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // kd2
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // jm9
    public final void r1() {
        jp9 jp9Var = ((ym9) this.b).T;
        if (jp9Var != null) {
            op9 op9Var = jp9Var.a;
            co9 co9Var = op9Var.S3;
            if (co9Var != null) {
                co9Var.g();
            }
            op9Var.q3.onContentChanged();
        }
    }

    @Override // lmd
    public final void s0(String str, long j, long j2, long j3) {
        sqd sqdVar = (sqd) this.b;
        try {
            sqdVar.a(new bqd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            zi6 zi6Var = vg9.k;
            Log.e(zi6Var.a, zi6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = sqdVar.q.i.iterator();
        while (it.hasNext()) {
            ((ug9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // t2a
    public final boolean s1(int i) {
        return true;
    }

    @Override // kd2
    public final String t(long j) {
        return null;
    }

    @Override // kd2
    public final void t1(qd2 qd2Var, int i) {
        myb mybVar = (myb) this.b;
        wub wubVar = mybVar.E;
        if (mybVar.a()) {
            mybVar.y = 2;
            qd2Var.invalidate();
            ul.r(wubVar);
            ul.f3(wubVar, 5000L);
        }
    }

    @Override // bfd
    public final void v(wu2 wu2Var) {
        ngd ngdVar = (ngd) this.b;
        ReentrantLock reentrantLock = ngdVar.o;
        reentrantLock.lock();
        try {
            ngdVar.l = wu2Var;
            ngdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kd2
    public final boolean v0(qd2 qd2Var) {
        return false;
    }

    @Override // kd2
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
        myb mybVar = (myb) this.b;
        wub wubVar = mybVar.E;
        if (mybVar.a()) {
            mybVar.y = 2;
            ul.r(wubVar);
            ul.f3(wubVar, 5000L);
        }
    }

    @Override // bf6
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 11:
                break;
            default:
                w48 w48Var = (w48) ef6Var;
                aab aabVar = (aab) this.b;
                if (aabVar.j) {
                    ze6 a = aab.a(w48Var, j, j2);
                    cq cqVar = aabVar.f;
                    cqVar.getClass();
                    cqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // wk2
    public final void w0() {
        switch (this.a) {
            case 4:
                er9 er9Var = (er9) this.b;
                er9Var.m0(null);
                er9Var.d0 = null;
                break;
            default:
                ((bic) this.b).h.c(false);
                break;
        }
    }

    @Override // kd2
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        q11.u(qd2Var.getContext(), str);
    }

    @Override // kd2
    public final boolean x0(long j) {
        return false;
    }

    @Override // bfd
    public final void y0(int i) {
        wu2 wu2Var;
        ngd ngdVar = (ngd) this.b;
        ReentrantLock reentrantLock = ngdVar.o;
        reentrantLock.lock();
        try {
            if (ngdVar.n || (wu2Var = ngdVar.m) == null || !wu2Var.c()) {
                ngdVar.n = false;
                ngdVar.b.y0(i);
                ngdVar.m = null;
                ngdVar.l = null;
            } else {
                ngdVar.n = true;
                ngdVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kd2
    public final boolean y1() {
        return false;
    }

    @Override // wk2
    public final void z1(View view, float f, float f2) {
        byte b = this.a;
    }

    public /* synthetic */ he9(byte b) {
        this.a = b;
    }

    @Override // kd2
    public final void B1() {
    }

    @Override // yzb
    public final void R1() {
    }

    @Override // kd2
    public final void S0() {
    }

    @Override // yzb
    public final void U() {
    }

    @Override // kd2
    public final void c2() {
    }

    @Override // kd2
    public final void g() {
    }

    @Override // kd2
    public final void j2() {
    }

    @Override // kd2
    public final void q() {
    }

    @Override // kd2
    public final void q0() {
    }

    @Override // w5a
    public final void x() {
    }

    @Override // kd2
    public final void A(qd2 qd2Var) {
    }

    @Override // kd2
    public final void B0(qd2 qd2Var) {
    }

    @Override // yzb
    public final void D1(float f) {
    }

    @Override // sed
    public final void E0(int i) {
    }

    @Override // kd2
    public final void F1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void G(qd2 qd2Var) {
    }

    @Override // yzb
    public final void G0(float f) {
    }

    @Override // kd2
    public final void H1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void J0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void M1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void N(qd2 qd2Var) {
    }

    @Override // kd2
    public final void O0(qd2 qd2Var) {
    }

    @Override // yzb
    public final void O1(float f) {
    }

    @Override // kd2
    public final void P(qd2 qd2Var) {
    }

    @Override // kd2
    public final void S(k97 k97Var) {
    }

    @Override // kd2
    public final void W0(qd2 qd2Var) {
    }

    @Override // t2a
    public final void W1(ArrayList arrayList) {
    }

    @Override // kd2
    public final void X(int i) {
    }

    @Override // yzb
    public final void Y0(long j) {
    }

    @Override // yzb
    public final void Y1(float f) {
    }

    @Override // kd2
    public final void a1(qd2 qd2Var) {
    }

    @Override // yzb
    public final void b1(boolean z) {
    }

    @Override // kd2
    public final void c0(k97 k97Var) {
    }

    @Override // kd2
    public final void c1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void d2(qd2 qd2Var) {
    }

    @Override // yzb
    public final void e(int i) {
    }

    @Override // kd2
    public final void f0(String str) {
    }

    @Override // yzb
    public final void f2(long j) {
    }

    @Override // sed
    public final void h(Bundle bundle) {
    }

    @Override // kd2
    public final void i0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void j1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void k(qd2 qd2Var) {
    }

    @Override // yzb
    public final void k1(float f) {
    }

    @Override // yzb
    public final void l0(float f) {
    }

    @Override // kd2
    public final void l2(qd2 qd2Var) {
    }

    @Override // kd2
    public final void p1(h97 h97Var) {
    }

    @Override // yzb
    public final void s(float f) {
    }

    @Override // yzb
    public final void u0(boolean z) {
    }

    @Override // kd2
    public final void x1(qd2 qd2Var) {
    }

    @Override // yzb
    public final void y(float f) {
    }

    private final void r2(float f, float f2) {
    }

    @Override // yzb
    public final void A0(float f, int i) {
    }

    @Override // kd2
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
    }

    @Override // yzb
    public final void C(long j, boolean z) {
    }

    @Override // kd2
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void J1(String str, String str2) {
    }

    @Override // kd2
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override // yzb
    public final void N1(float f, int i) {
    }

    @Override // kd2
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // kd2
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // yzb
    public final void a2(int i, long j) {
    }

    @Override // kd2
    public final void g0(qd2 qd2Var, int i) {
    }

    @Override // yzb
    public final void h1(float f, int i) {
    }

    @Override // kd2
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void o1(qd2 qd2Var, boolean z) {
    }

    @Override // kd2
    public final void t0(qd2 qd2Var, long j) {
    }

    @Override // kd2
    public final void z0(qd2 qd2Var, boolean z) {
    }

    private final void u2(View view, float f, float f2) {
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

    @Override // kd2
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    @Override // kd2
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // kd2
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // kd2
    public final void M0(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void Z1(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void i1(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void m0(qd2 qd2Var, int i, int i2) {
    }

    @Override // sed
    public final void q1(wu2 wu2Var, so soVar, boolean z) {
    }

    @Override // kd2
    public final void u(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void s2(ef6 ef6Var, long j, long j2, boolean z) {
    }

    private final void t2(ef6 ef6Var, long j, long j2, int i) {
    }

    @Override // kd2
    public final void V(qd2 qd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // kd2
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // kd2
    public final void p0(qd2 qd2Var, float f, float f2, boolean z) {
    }

    @Override // kd2
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // kd2
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // kd2
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // kd2
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
