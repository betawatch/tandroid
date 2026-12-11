// default package

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fu8 implements rnc, dqa, at5, um9, al2, up4, t9a, t49, fg6, n0c, k6a, nd2, k77, f3a, d8d, efd, nfd {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ fu8(tf8 tf8Var) {
        this.a = (byte) 4;
        this.b = (vsd) tf8Var.b;
    }

    @Override // k77
    public final boolean A(m77 m77Var, MenuItem menuItem) {
        return false;
    }

    @Override // f3a
    public final boolean A1(int i) {
        return true;
    }

    @Override // nd2
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // f3a
    public final vn6 D0() {
        return null;
    }

    @Override // nd2
    public final boolean D1(an anVar) {
        return false;
    }

    @Override // um9
    public final lub E0() {
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var == null) {
            return null;
        }
        return xp9Var.a.getTextSelectionHelper();
    }

    @Override // al2
    public final void E1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // efd
    public final void F1() {
        gfd gfdVar = (gfd) this.b;
        Iterator it = ((ht) gfdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((h55) it.next()).c();
        }
        gfdVar.o.G = Collections.EMPTY_SET;
    }

    @Override // nd2
    public final void G(td2 td2Var, int i, float f, float f2, boolean z) {
        czb czbVar = (czb) this.b;
        hub hubVar = czbVar.E;
        if (czbVar.a()) {
            czbVar.y = 0;
            td2Var.invalidate();
            am.r(hubVar);
            am.g3(hubVar, 5000L);
        }
    }

    @Override // nd2
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // al2
    public final void H(float f, float f2) {
        us9 us9Var;
        nd2 nd2Var;
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                rr9 rr9Var = sr9Var.d0;
                if (rr9Var != null && (nd2Var = (us9Var = sr9Var.a).F) != null) {
                    nd2Var.I0(us9Var.E, rr9Var.c);
                    break;
                }
                break;
            default:
                Runnable runnable = ((lic) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // nd2
    public final boolean J() {
        return false;
    }

    @Override // fg6
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
        switch (this.a) {
            case 16:
                break;
            default:
                t58 t58Var = (t58) ig6Var;
                rab rabVar = (rab) this.b;
                if (rabVar.j) {
                    dg6 a = rab.a(t58Var, j, j2);
                    jq jqVar = rabVar.f;
                    jqVar.getClass();
                    jqVar.u(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // nd2
    public final ul8 J1() {
        return null;
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
        a19 a19Var = ((d19) this.b).h.H0;
        if (a19Var != null) {
            a19Var.d();
        }
    }

    @Override // um9
    public final void L0(CharSequence charSequence) {
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        xp9Var.a.B4(charSequence.toString());
    }

    @Override // nd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // nd2
    public final boolean M() {
        return false;
    }

    @Override // um9
    public final kub M0() {
        return (jn9) this.b;
    }

    @Override // nd2
    public final int N() {
        return 0;
    }

    @Override // nd2
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override // nd2
    public final int P(td2 td2Var) {
        return 0;
    }

    @Override // d8d
    public final String[] Q0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // k77
    public final void Q1(m77 m77Var) {
        Toolbar toolbar = (Toolbar) this.b;
        d9 d9Var = toolbar.a.K;
        if (d9Var == null || !d9Var.f()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((lt4) it.next()).a.t();
            }
        }
    }

    @Override // nd2
    public final qw1 R() {
        return null;
    }

    @Override // al2
    public final boolean R0(float f, float f2) {
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                rr9 j0 = sr9Var.j0(f, f2);
                if (j0 == null || j0.b) {
                    j0 = null;
                }
                sr9Var.d0 = j0;
                return j0 != null;
            default:
                int M = am.M(9.0f);
                RectF rectF = ((lic) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override // nd2
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override // nd2
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // al2
    public final boolean U0(View view, float f, float f2) {
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                if (sr9Var.d0 != null) {
                    rr9 j0 = sr9Var.j0(f, f2);
                    rr9 rr9Var = sr9Var.d0;
                    if (j0 == rr9Var) {
                        us9 us9Var = sr9Var.a;
                        nd2 nd2Var = us9Var.F;
                        if (nd2Var != null) {
                            nd2Var.k0(us9Var.E, rr9Var.c);
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    @Override // um9
    public final wl0 V0() {
        return ((jn9) this.b).a;
    }

    @Override // nd2
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override // n0c
    public final void W(boolean z, float f) {
        ((p7b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // f3a
    public final vn6 W0() {
        return null;
    }

    @Override // nd2
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override // nd2
    public final boolean Y() {
        return false;
    }

    @Override // al2
    public final boolean Y1() {
        switch (this.a) {
            case 9:
                return true;
            default:
                return false;
        }
    }

    @Override // nd2
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    @Override // efd
    public final void a() {
        gfd gfdVar = (gfd) this.b;
        ReentrantLock reentrantLock = gfdVar.a;
        reentrantLock.lock();
        try {
            gfdVar.m = new yed(gfdVar, gfdVar.j, gfdVar.k, gfdVar.d, gfdVar.l, reentrantLock, gfdVar.c);
            gfdVar.m.F1();
            gfdVar.b.signalAll();
        } finally {
            gfdVar.a.unlock();
        }
    }

    @Override // um9
    public final boolean a1() {
        xp9 xp9Var = ((jn9) this.b).T;
        return xp9Var != null && xp9Var.a.c5();
    }

    @Override // nd2
    public final boolean b() {
        return ((czb) this.b).a();
    }

    @Override // nd2
    public final boolean b0() {
        return ((czb) this.b).a();
    }

    @Override // efd
    public final th0 c(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // fg6
    public final gg6 c2(ig6 ig6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 16:
                ((m83) this.b).a.y(iOException);
                return x27.y;
            default:
                t58 t58Var = (t58) ig6Var;
                gg6 gg6Var = x27.y;
                rab rabVar = (rab) this.b;
                if (rabVar.j) {
                    int i2 = iOException instanceof zn5 ? ((zn5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        x27 x27Var = rabVar.i;
                        x27Var.getClass();
                        x27Var.e0(null);
                        gpb gpbVar = rabVar.h;
                        gpbVar.getClass();
                        gpbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) t58Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    hod.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            pab pabVar = rabVar.g;
                            if (pabVar != null) {
                                long j4 = pabVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        gpb gpbVar2 = rabVar.h;
                        gpbVar2.getClass();
                        gpbVar2.a.postDelayed(new qab(rabVar, b), j3);
                    } else {
                        z = true;
                    }
                    rabVar.c.e(new cb8(this, iOException, z));
                    dg6 a = rab.a(t58Var, j, j2);
                    jq jqVar = rabVar.f;
                    jqVar.getClass();
                    jqVar.s(a, 8, iOException, z);
                }
                return gg6Var;
        }
    }

    @Override // d8d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) yz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // um9
    public final void d(pn9 pn9Var) {
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var != null) {
            cq9 cq9Var = xp9Var.a;
            cq9Var.p4(pn9Var);
            cq9Var.q3.j(pn9Var, true);
        }
    }

    @Override // al2
    public final boolean d0() {
        byte b = this.a;
        return true;
    }

    @Override // fg6
    public final void e0(ig6 ig6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 16:
                m83 m83Var = (m83) this.b;
                synchronized (vqd.b) {
                    z = vqd.c;
                }
                if (z) {
                    m83Var.a();
                    return;
                } else {
                    m83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                t58 t58Var = (t58) ig6Var;
                if (((rab) this.b).j) {
                    pab pabVar = (pab) t58Var.f;
                    pabVar.getClass();
                    rab rabVar = (rab) this.b;
                    rabVar.g = pabVar;
                    rabVar.c.e(new zpa((Object) this, (Object) pabVar, (byte) 25));
                    rab rabVar2 = (rab) this.b;
                    Uri uri = rabVar2.d;
                    uri.getClass();
                    Uri uri2 = pabVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || lbf.a(uri3)[0] == -1) ? lbf.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    rabVar2.d = uri;
                    long j3 = pabVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    gpb gpbVar = ((rab) this.b).h;
                    gpbVar.getClass();
                    gpbVar.a.postDelayed(new qab((rab) this.b, b), j3);
                    dg6 a = rab.a(t58Var, j, j2);
                    jq jqVar = ((rab) this.b).f;
                    jqVar.getClass();
                    jqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // nfd
    public final void e1(Bundle bundle) {
        zgd zgdVar = (zgd) this.b;
        ReentrantLock reentrantLock = zgdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = zgdVar.k;
            if (bundle2 == null) {
                zgdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            zgdVar.l = av2.f;
            zgdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // nd2, jm1
    public final boolean f() {
        return true;
    }

    @Override // um9
    public final void f2() {
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var != null) {
            xp9Var.a.d4();
        }
    }

    @Override // efd
    public final boolean g1() {
        return true;
    }

    @Override // u49
    public final Object get() {
        return new hha((rha) ((t49) this.b).get());
    }

    @Override // k6a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((uwb) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // al2
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // d8d
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) yz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // fg6
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 16:
                break;
            default:
                t58 t58Var = (t58) ig6Var;
                rab rabVar = (rab) this.b;
                if (rabVar.j) {
                    dg6 a = rab.a(t58Var, j, j2);
                    jq jqVar = rabVar.f;
                    jqVar.getClass();
                    jqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // k6a
    public final int h0() {
        return ((uwb) this.b).b;
    }

    @Override // um9
    public final void h1(int i, int i2) {
        oo9 oo9Var;
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var == null || (oo9Var = xp9Var.a.S3) == null) {
            return;
        }
        oo9Var.f(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // up4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(vp4 vp4Var, dz2 dz2Var) {
        g2 g2Var;
        int i;
        uz9 uz9Var;
        if (dz2Var instanceof g2) {
            g2Var = (g2) dz2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                mhc mhcVar = mhc.a;
                if (i != 0) {
                    w6f.b(obj);
                    uz9 uz9Var2 = new uz9(vp4Var, g2Var.getContext());
                    try {
                        g2Var.a = uz9Var2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((rv4) this.b).invoke(uz9Var2, g2Var);
                            zz2 zz2Var = zz2.a;
                            if (invoke != zz2Var) {
                                invoke = mhcVar;
                            }
                            if (invoke == zz2Var) {
                                return zz2Var;
                            }
                            uz9Var = uz9Var2;
                        } catch (Throwable th) {
                            th = th;
                            uz9Var = uz9Var2;
                            uz9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    uz9Var = g2Var.a;
                    try {
                        w6f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        uz9Var.releaseIntercepted();
                        throw th;
                    }
                }
                uz9Var.releaseIntercepted();
                return mhcVar;
            }
        }
        g2Var = new g2(this, dz2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        mhc mhcVar2 = mhc.a;
        if (i != 0) {
        }
        uz9Var.releaseIntercepted();
        return mhcVar2;
    }

    @Override // nd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // al2
    public final void j(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // nd2
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override // nd2
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override // al2
    public final void l(float f, float f2) {
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                rr9 j0 = sr9Var.j0(f, f2);
                rr9 rr9Var = sr9Var.d0;
                if (j0 != rr9Var) {
                    rr9Var = null;
                }
                sr9Var.m0(rr9Var);
                break;
        }
    }

    @Override // nd2
    public final mub l2() {
        return null;
    }

    @Override // k6a
    public final void m(boolean z, float f) {
        ((uwb) this.b).e.D0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // nd2
    public final boolean m1() {
        return false;
    }

    @Override // nd2
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // nd2
    public final /* synthetic */ boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    public final int n2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        ly4 ly4Var = (ly4) this.b;
        if (iArr.length == 0) {
            dc8.i();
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
            int i7 = ly4Var.a[(ly4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        ly4 ly4Var2 = ly4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = ly4Var.c(i7, i2) ^ iArr2[i9];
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
        my4 my4Var = new my4(ly4Var, iArr5);
        my4 a = ly4Var.a(i, 1);
        my4 my4Var2 = ly4Var.c;
        if (a.d() >= my4Var.d()) {
            a = my4Var;
            my4Var = a;
        }
        my4 my4Var3 = ly4Var.d;
        my4 my4Var4 = a;
        my4 my4Var5 = my4Var;
        my4 my4Var6 = my4Var4;
        my4 my4Var7 = my4Var2;
        while ((my4Var6.d() << 1) >= i) {
            if (my4Var6.e()) {
                throw new fg9("r_{i-1} was zero");
            }
            int b = ly4Var.b(my4Var6.c(my4Var6.d()));
            my4 my4Var8 = my4Var2;
            while (my4Var5.d() >= my4Var6.d() && !my4Var5.e()) {
                int d = my4Var5.d() - my4Var6.d();
                int c = ly4Var.c(my4Var5.c(my4Var5.d()), b);
                my4Var8 = my4Var8.a(ly4Var.a(d, c));
                my4Var5 = my4Var5.a(my4Var6.h(d, c));
            }
            my4 a2 = my4Var8.g(my4Var3).a(my4Var7);
            if (my4Var5.d() >= my4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + my4Var5 + ", rLast: " + my4Var6);
            }
            my4 my4Var9 = my4Var5;
            my4Var5 = my4Var6;
            my4Var6 = my4Var9;
            my4Var7 = my4Var3;
            my4Var3 = a2;
        }
        int c2 = my4Var3.c(0);
        if (c2 == 0) {
            throw new fg9("sigmaTilde(0) was zero");
        }
        int b2 = ly4Var.b(c2);
        my4[] my4VarArr = {my4Var3.f(b2), my4Var6.f(b2)};
        my4 my4Var10 = my4VarArr[0];
        my4 my4Var11 = my4VarArr[1];
        int d2 = my4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{my4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < ly4Var.e && i10 < d2; i11++) {
                if (my4Var10.b(i11) == 0) {
                    iArr6[i10] = ly4Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new fg9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = ly4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = ly4Var.c(iArr3[i14], b3);
                    i13 = ly4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = ly4Var.c(my4Var11.b(b3), ly4Var.b(i13));
            iArr7[i12] = c4;
            if (ly4Var.g) {
                iArr7[i12] = ly4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                dc8.i();
                return 0;
            }
            int i17 = length4 - ly4Var.b[i16];
            if (i17 < 0) {
                throw new fg9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    @Override // f3a
    public final void o(int i) {
        x2d x2dVar = (x2d) this.b;
        if (x2dVar.r || i != x2dVar.K) {
            return;
        }
        x2dVar.k0(x2dVar.O.getText().toString().trim());
    }

    @Override // al2
    public final void o0() {
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                sr9Var.m0(sr9Var.d0);
                break;
            default:
                ((lic) this.b).h.c(true);
                break;
        }
    }

    @Override // nd2
    public final boolean o1(td2 td2Var, int i) {
        return i == ((czb) this.b).y;
    }

    public final void o2(ja jaVar) {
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

    @Override // rnc
    public final void onStateChanged(boolean z, int i) {
        gu8 gu8Var = (gu8) this.b;
        eu8 eu8Var = gu8Var.M;
        am.r(eu8Var);
        tnc tncVar = gu8Var.E;
        if (tncVar == null || !tncVar.c0()) {
            return;
        }
        am.f3(eu8Var);
    }

    @Override // rnc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // rnc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((gu8) this.b).h();
    }

    @Override // um9
    public final void p() {
        jn9 jn9Var = (jn9) this.b;
        xp9 xp9Var = jn9Var.T;
        if (xp9Var != null) {
            xp9Var.a.a4(jn9Var.a);
        }
    }

    public final void p2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int T = recyclerView.e.T();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < T; i6++) {
            View S = recyclerView.e.S(i6);
            zf9 V = RecyclerView.V(S);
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
                ((lf9) S.getLayoutParams()).c = true;
            }
        }
        mj2 mj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) mj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            zf9 zf9Var = (zf9) arrayList2.get(size);
            if (zf9Var != null && (i3 = zf9Var.c) >= i && i3 < i5) {
                zf9Var.a(2);
                mj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    public final void q2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int T = recyclerView.e.T();
        for (int i3 = 0; i3 < T; i3++) {
            zf9 V = RecyclerView.V(recyclerView.e.S(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            zf9 zf9Var = (zf9) arrayList.get(i4);
            if (zf9Var != null && zf9Var.c >= i) {
                zf9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // al2
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // nd2
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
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
        int T = recyclerView.e.T();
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
        for (int i11 = 0; i11 < T; i11++) {
            zf9 V = RecyclerView.V(recyclerView.e.S(i11));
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
            zf9 zf9Var = (zf9) arrayList.get(i12);
            if (zf9Var != null && (i8 = zf9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    zf9Var.n(i2 - i, false);
                } else {
                    zf9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // nd2
    public final String t(long j) {
        return null;
    }

    @Override // um9
    public final void t1() {
        xp9 xp9Var = ((jn9) this.b).T;
        if (xp9Var != null) {
            cq9 cq9Var = xp9Var.a;
            oo9 oo9Var = cq9Var.S3;
            if (oo9Var != null) {
                oo9Var.g();
            }
            cq9Var.q3.onContentChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t2(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        v79 v79Var = ((r79) this.b).e;
        if (v79Var == null || v79Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (v79Var.c.d && i == 2) {
            b = 1;
        }
        v79Var.d = b;
        v79Var.f().edit().putBoolean("qrNoPaidPermanent", v79Var.d == 2).apply();
        byte b2 = v79Var.d;
        if (b2 == 0) {
            if (v79Var.n != 0) {
                ConnectionsManager.getInstance(v79Var.a).cancelRequest(v79Var.n, true);
                v79Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = v79Var.c()) != null) {
            v79Var.f = c;
            v79Var.b.setFreeLink(v79Var.d(c));
        }
        v79Var.n(false, v79Var.d == 1);
    }

    @Override // nd2
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override // nd2
    public final void u1(td2 td2Var, int i) {
        czb czbVar = (czb) this.b;
        hub hubVar = czbVar.E;
        if (czbVar.a()) {
            czbVar.y = 2;
            td2Var.invalidate();
            am.r(hubVar);
            am.g3(hubVar, 5000L);
        }
    }

    @Override // nfd
    public final void v(av2 av2Var) {
        zgd zgdVar = (zgd) this.b;
        ReentrantLock reentrantLock = zgdVar.o;
        reentrantLock.lock();
        try {
            zgdVar.l = av2Var;
            zgdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // nd2
    public final int v0() {
        return 0;
    }

    @Override // al2
    public final void w0() {
        switch (this.a) {
            case 9:
                sr9 sr9Var = (sr9) this.b;
                sr9Var.m0(null);
                sr9Var.d0 = null;
                break;
            default:
                ((lic) this.b).h.c(false);
                break;
        }
    }

    @Override // nd2
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
        czb czbVar = (czb) this.b;
        hub hubVar = czbVar.E;
        if (czbVar.a()) {
            czbVar.y = 2;
            am.r(hubVar);
            am.g3(hubVar, 5000L);
        }
    }

    @Override // nd2
    public final boolean x0(long j) {
        return false;
    }

    @Override // nd2
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override // nfd
    public final void z0(int i) {
        av2 av2Var;
        zgd zgdVar = (zgd) this.b;
        ReentrantLock reentrantLock = zgdVar.o;
        reentrantLock.lock();
        try {
            if (zgdVar.n || (av2Var = zgdVar.m) == null || !av2Var.c()) {
                zgdVar.n = false;
                zgdVar.b.z0(i);
                zgdVar.m = null;
                zgdVar.l = null;
            } else {
                zgdVar.n = true;
                zgdVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // nd2
    public final boolean z1() {
        return false;
    }

    @Override // rnc
    public final void onRenderedFirstFrame() {
    }

    public /* synthetic */ fu8(byte b) {
        this.a = b;
    }

    public /* synthetic */ fu8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nd2
    public final void C1() {
    }

    @Override // n0c
    public final void S1() {
    }

    @Override // nd2
    public final void T0() {
    }

    @Override // n0c
    public final void U() {
    }

    @Override // nd2
    public final void d2() {
    }

    @Override // nd2
    public final void g() {
    }

    @Override // nd2
    public final void k2() {
    }

    @Override // nd2
    public final void q() {
    }

    @Override // nd2
    public final void q0() {
    }

    @Override // k6a
    public final void w() {
    }

    @Override // nd2
    public final void C0(td2 td2Var) {
    }

    @Override // nd2
    public final void F(td2 td2Var) {
    }

    @Override // efd
    public final void F0(int i) {
    }

    @Override // n0c
    public final void H0(float f) {
    }

    @Override // nd2
    public final void H1(td2 td2Var) {
    }

    @Override // efd
    public final void I(Bundle bundle) {
    }

    @Override // nd2
    public final void I1(td2 td2Var) {
    }

    @Override // nd2
    public final void K0(td2 td2Var) {
    }

    @Override // nd2
    public final void N1(td2 td2Var) {
    }

    @Override // nd2
    public final void O(td2 td2Var) {
    }

    @Override // nd2
    public final void P0(td2 td2Var) {
    }

    @Override // n0c
    public final void P1(float f) {
    }

    @Override // nd2
    public final void Q(td2 td2Var) {
    }

    @Override // nd2
    public final void S(ca7 ca7Var) {
    }

    @Override // nd2
    public final void X(int i) {
    }

    @Override // nd2
    public final void X0(td2 td2Var) {
    }

    @Override // f3a
    public final void X1(ArrayList arrayList) {
    }

    @Override // n0c
    public final void Z0(long j) {
    }

    @Override // n0c
    public final void Z1(float f) {
    }

    @Override // nd2
    public final void b1(td2 td2Var) {
    }

    @Override // nd2
    public final void c0(ca7 ca7Var) {
    }

    @Override // n0c
    public final void c1(boolean z) {
    }

    @Override // nd2
    public final void d1(td2 td2Var) {
    }

    @Override // n0c
    public final void e(int i) {
    }

    @Override // nd2
    public final void e2(td2 td2Var) {
    }

    @Override // nd2
    public final void f0(String str) {
    }

    @Override // n0c
    public final void g2(long j) {
    }

    @Override // nd2
    public final void i0(td2 td2Var) {
    }

    @Override // nd2
    public final void k(td2 td2Var) {
    }

    @Override // nd2
    public final void k1(td2 td2Var) {
    }

    @Override // n0c
    public final void l0(float f) {
    }

    @Override // n0c
    public final void l1(float f) {
    }

    @Override // nd2
    public final void m2(td2 td2Var) {
    }

    @Override // rnc
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    @Override // rnc
    public final void onSeekFinished(nk nkVar) {
    }

    @Override // rnc
    public final void onSeekStarted(nk nkVar) {
    }

    @Override // nd2
    public final void q1(z97 z97Var) {
    }

    @Override // n0c
    public final void s(float f) {
    }

    @Override // n0c
    public final void s1(float f) {
    }

    @Override // n0c
    public final void t0(boolean z) {
    }

    @Override // n0c
    public final void x(float f) {
    }

    @Override // nd2
    public final void y1(td2 td2Var) {
    }

    @Override // nd2
    public final void z(td2 td2Var) {
    }

    private final void s2(float f, float f2) {
    }

    @Override // nd2
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override // n0c
    public final void B(long j, boolean z) {
    }

    @Override // n0c
    public final void B0(float f, int i) {
    }

    @Override // nd2
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override // nd2
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // nd2
    public final void K1(String str, String str2) {
    }

    @Override // nd2
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override // n0c
    public final void O1(float f, int i) {
    }

    @Override // nd2
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // nd2
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // n0c
    public final void b2(int i, long j) {
    }

    @Override // nd2
    public final void g0(td2 td2Var, int i) {
    }

    @Override // n0c
    public final void i1(float f, int i) {
    }

    @Override // nd2
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // rnc
    public final void onError(tnc tncVar, Exception exc) {
    }

    @Override // nd2
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override // nd2
    public final void s0(td2 td2Var, long j) {
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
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

    @Override // nd2
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // nd2
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override // nd2
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // nd2
    public final void N0(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void a2(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override // nd2
    public final void j1(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override // efd
    public final void r1(av2 av2Var, zo zoVar, boolean z) {
    }

    @Override // nd2
    public final void u(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    private final void u2(ig6 ig6Var, long j, long j2, boolean z) {
    }

    private final void v2(ig6 ig6Var, long j, long j2, int i) {
    }

    @Override // nd2
    public final void V(td2 td2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override // nd2
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // rnc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // nd2
    public final void p0(td2 td2Var, float f, float f2, boolean z) {
    }

    @Override // nd2
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // nd2
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // nd2
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // nd2
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
