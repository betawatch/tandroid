// default package

import android.graphics.RectF;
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
import java.io.File;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ct8 implements rzb, p7, qr5, yl9, rk2, op4, k39, we6, m5a, fd2, m67, i2a, l7d, med, ved {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ ct8(e59 e59Var) {
        this.a = (byte) 4;
        this.b = (esd) e59Var.b;
    }

    @Override // ved
    public final void A0(int i) {
        su2 su2Var;
        igd igdVar = (igd) this.b;
        ReentrantLock reentrantLock = igdVar.o;
        reentrantLock.lock();
        try {
            if (igdVar.n || (su2Var = igdVar.m) == null || !su2Var.c()) {
                igdVar.n = false;
                igdVar.b.A0(i);
                igdVar.m = null;
                igdVar.l = null;
            } else {
                igdVar.n = true;
                igdVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A2(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        p69 p69Var = ((l69) this.b).e;
        if (p69Var == null || p69Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (p69Var.c.d && i == 2) {
            b = 1;
        }
        p69Var.d = b;
        p69Var.f().edit().putBoolean("qrNoPaidPermanent", p69Var.d == 2).apply();
        byte b2 = p69Var.d;
        if (b2 == 0) {
            if (p69Var.n != 0) {
                ConnectionsManager.getInstance(p69Var.a).cancelRequest(p69Var.n, true);
                p69Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = p69Var.c()) != null) {
            p69Var.f = c;
            p69Var.b.setFreeLink(p69Var.d(c));
        }
        p69Var.n(false, p69Var.d == 1);
    }

    @Override // m67
    public final boolean B(o67 o67Var, MenuItem menuItem) {
        return false;
    }

    @Override // fd2
    public final boolean B1(pm pmVar) {
        return false;
    }

    @Override // rzb
    public final void C(long j, boolean z) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                if (!z) {
                    dt8Var.m(j);
                    break;
                } else {
                    bnc bncVar = dt8Var.e;
                    if (bncVar == null) {
                        if (!dt8Var.i()) {
                            bnc bncVar2 = dt8Var.E;
                            if (bncVar2 != null) {
                                bncVar2.p0(j, false);
                                break;
                            }
                        } else {
                            dt8Var.F.m(j, true);
                            break;
                        }
                    } else {
                        bncVar.p0(j, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // rzb
    public final void C0(float f, int i) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null && (arrayList = lfbVar.T) != null && i >= 0 && i < arrayList.size()) {
                    ((lfb) dt8Var.d.T.get(i)).P = f;
                    break;
                }
                break;
        }
    }

    @Override // yl9
    public final void C1() {
        yo9 yo9Var = ((nm9) this.b).T;
        if (yo9Var != null) {
            dp9 dp9Var = yo9Var.a;
            rn9 rn9Var = dp9Var.R3;
            if (rn9Var != null) {
                rn9Var.g();
            }
            dp9Var.p3.onContentChanged();
        }
    }

    @Override // i2a
    public final boolean D1(int i) {
        return true;
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // i2a
    public final lm6 E0() {
        return null;
    }

    @Override // rk2
    public final void E1(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // yl9
    public final mtb F0() {
        yo9 yo9Var = ((nm9) this.b).T;
        if (yo9Var == null) {
            return null;
        }
        return yo9Var.a.getTextSelectionHelper();
    }

    @Override // rzb
    public final void F1(float f) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null) {
                    lfbVar.E = f;
                    lfbVar.j = true;
                    dt8Var.w(true);
                    break;
                }
                break;
        }
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f, float f2, boolean z) {
        fyb fybVar = (fyb) this.b;
        pub pubVar = fybVar.E;
        if (fybVar.a()) {
            fybVar.y = 0;
            ld2Var.invalidate();
            pl.r(pubVar);
            pl.f3(pubVar, 5000L);
        }
    }

    @Override // fd2
    public final boolean H0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // rk2
    public final void I(float f, float f2) {
        vr9 vr9Var;
        fd2 fd2Var;
        switch (this.a) {
            case 9:
                tq9 tq9Var = (tq9) this.b;
                sq9 sq9Var = tq9Var.d0;
                if (sq9Var != null && (fd2Var = (vr9Var = tq9Var.a).F) != null) {
                    fd2Var.J0(vr9Var.E, sq9Var.c);
                    break;
                }
                break;
            default:
                Runnable runnable = ((uhc) this.b).j;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // rzb
    public final void I0(float f) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null) {
                    lfbVar.P = f;
                    dt8Var.b();
                    break;
                }
                break;
        }
    }

    @Override // med
    public final void I1() {
        oed oedVar = (oed) this.b;
        Iterator it = ((ws) oedVar.f.values()).iterator();
        while (it.hasNext()) {
            ((w35) it.next()).c();
        }
        oedVar.o.G = Collections.EMPTY_SET;
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // fd2
    public final qk8 K1() {
        return null;
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
        sz8 sz8Var = ((vz8) this.b).h.H0;
        if (sz8Var != null) {
            sz8Var.d();
        }
    }

    @Override // yl9
    public final void M0(CharSequence charSequence) {
        yo9 yo9Var = ((nm9) this.b).T;
        if (yo9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        yo9Var.a.A4(charSequence.toString());
    }

    @Override // fd2
    public final boolean M1(long j) {
        return false;
    }

    @Override // fd2
    public final boolean N() {
        return false;
    }

    @Override // fd2
    public final String N0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int O() {
        return 0;
    }

    @Override // l7d
    public final String[] P0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // rzb
    public final void P1(float f, int i) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null && (arrayList = lfbVar.T) != null && i >= 0 && i < arrayList.size()) {
                    ((lfb) dt8Var.d.T.get(i)).W = f;
                    break;
                }
                break;
        }
    }

    @Override // fd2
    public final int Q(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // rzb
    public final void Q1(float f) {
        switch (this.a) {
            case 0:
                lfb lfbVar = ((dt8) this.b).d;
                if (lfbVar != null) {
                    lfbVar.a0 = f;
                    lfbVar.j = true;
                    break;
                }
                break;
        }
    }

    @Override // m67
    public final void R1(o67 o67Var) {
        Toolbar toolbar = (Toolbar) this.b;
        c9 c9Var = toolbar.a.K;
        if (c9Var == null || !c9Var.g()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.a0.c).iterator();
            while (it.hasNext()) {
                ((et4) it.next()).a.t();
            }
        }
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    @Override // we6
    public final void S0(ze6 ze6Var, long j, long j2, int i) {
        switch (this.a) {
            case 15:
                break;
            default:
                q48 q48Var = (q48) ze6Var;
                r9b r9bVar = (r9b) this.b;
                if (r9bVar.j) {
                    ue6 a = r9b.a(q48Var, j, j2);
                    xp xpVar = r9bVar.f;
                    xpVar.getClass();
                    xpVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // fd2
    public final boolean S1(e97 e97Var) {
        return true;
    }

    @Override // rzb
    public final void T1() {
        switch (this.a) {
            case 0:
                ((dt8) this.b).p(null);
                break;
        }
    }

    @Override // rzb
    public final void V() {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                dt8Var.s(null, null, true);
                bjb bjbVar = ((qib) dt8Var).D0;
                qib qibVar = bjbVar.Y0;
                if (qibVar != null) {
                    qibVar.s(null, null, true);
                }
                fib fibVar = bjbVar.w1;
                if (fibVar != null) {
                    fibVar.p0();
                }
                rib ribVar = bjbVar.d1;
                if (ribVar != null) {
                    ribVar.setHasRoundVideo(false);
                }
                lfb lfbVar = bjbVar.L1;
                if (lfbVar != null) {
                    File file = lfbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        lfbVar = bjbVar.L1;
                        lfbVar.o0 = null;
                    }
                    if (lfbVar.p0 != null) {
                        try {
                            new File(bjbVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        bjbVar.L1.p0 = null;
                        break;
                    }
                }
                break;
        }
    }

    @Override // yl9
    public final ltb V0() {
        return (nm9) this.b;
    }

    @Override // rk2
    public final boolean W0(float f, float f2) {
        switch (this.a) {
            case 9:
                tq9 tq9Var = (tq9) this.b;
                sq9 j0 = tq9Var.j0(f, f2);
                if (j0 == null || j0.b) {
                    j0 = null;
                }
                tq9Var.d0 = j0;
                return j0 != null;
            default:
                int M = pl.M(9.0f);
                RectF rectF = ((uhc) this.b).g;
                float f3 = -M;
                rectF.inset(f3, f3);
                boolean contains = rectF.contains(f, f2);
                float f4 = M;
                rectF.inset(f4, f4);
                return contains;
        }
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override // rzb
    public final void X(boolean z, float f) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null) {
                    lfbVar.Z = f;
                    lfbVar.j = true;
                    bnc bncVar = dt8Var.e;
                    if (bncVar != null && bncVar.U() != -9223372036854775807L) {
                        dt8Var.m((long) (f * dt8Var.e.U()));
                        break;
                    }
                }
                break;
            default:
                ((o6b) this.b).a(Boolean.FALSE, Float.valueOf(f));
                break;
        }
    }

    @Override // fd2
    public final boolean X1(ld2 ld2Var) {
        return false;
    }

    @Override // rk2
    public final boolean Y0(View view, float f, float f2) {
        switch (this.a) {
            case 9:
                tq9 tq9Var = (tq9) this.b;
                if (tq9Var.d0 != null) {
                    sq9 j0 = tq9Var.j0(f, f2);
                    sq9 sq9Var = tq9Var.d0;
                    if (j0 == sq9Var) {
                        vr9 vr9Var = tq9Var.a;
                        fd2 fd2Var = vr9Var.F;
                        if (fd2Var != null) {
                            fd2Var.l0(vr9Var.E, sq9Var.c);
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    @Override // rk2
    public final boolean Z1() {
        switch (this.a) {
            case 9:
                return true;
            default:
                return false;
        }
    }

    @Override // med
    public final void a() {
        oed oedVar = (oed) this.b;
        ReentrantLock reentrantLock = oedVar.a;
        reentrantLock.lock();
        try {
            oedVar.m = new ged(oedVar, oedVar.j, oedVar.k, oedVar.d, oedVar.l, reentrantLock, oedVar.c);
            oedVar.m.I1();
            oedVar.b.signalAll();
        } finally {
            oedVar.a.unlock();
        }
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override // yl9
    public final kl0 a1() {
        return ((nm9) this.b).a;
    }

    @Override // rzb
    public final void a2(float f) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null) {
                    lfbVar.t0 = f;
                    lfbVar.j = true;
                    dt8Var.y(true);
                    break;
                }
                break;
        }
    }

    @Override // fd2
    public final boolean b() {
        return ((fyb) this.b).a();
    }

    @Override // med
    public final ih0 c(ih0 ih0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // fd2
    public final boolean c0() {
        return ((fyb) this.b).a();
    }

    @Override // i2a
    public final lm6 c1() {
        return null;
    }

    @Override // rzb
    public final void c2(int i, long j) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null && (arrayList = lfbVar.T) != null && i >= 0 && i < arrayList.size()) {
                    ((lfb) dt8Var.d.T.get(i)).X = j;
                    break;
                }
                break;
        }
    }

    @Override // l7d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) oz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // rzb
    public final void d1(long j) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null) {
                    lfbVar.r0 = j;
                    lfbVar.j = true;
                    dt8Var.y(true);
                    break;
                }
                break;
        }
    }

    @Override // we6
    public final xe6 d2(ze6 ze6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 15:
                ((e83) this.b).a.y(iOException);
                return z17.y;
            default:
                q48 q48Var = (q48) ze6Var;
                xe6 xe6Var = z17.y;
                r9b r9bVar = (r9b) this.b;
                if (r9bVar.j) {
                    int i2 = iOException instanceof qm5 ? ((qm5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        z17 z17Var = r9bVar.i;
                        z17Var.getClass();
                        z17Var.h0(null);
                        gob gobVar = r9bVar.h;
                        gobVar.getClass();
                        gobVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) q48Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    qnd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            p9b p9bVar = r9bVar.g;
                            if (p9bVar != null) {
                                long j4 = p9bVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        gob gobVar2 = r9bVar.h;
                        gobVar2.getClass();
                        gobVar2.a.postDelayed(new q9b(r9bVar, b), j3);
                    } else {
                        z = true;
                    }
                    r9bVar.c.e(new z98(this, iOException, z));
                    ue6 a = r9b.a(q48Var, j, j2);
                    xp xpVar = r9bVar.f;
                    xpVar.getClass();
                    xpVar.t(a, 8, iOException, z);
                }
                return xe6Var;
        }
    }

    @Override // yl9
    public final void e(tm9 tm9Var) {
        yo9 yo9Var = ((nm9) this.b).T;
        if (yo9Var != null) {
            dp9 dp9Var = yo9Var.a;
            dp9Var.o4(tm9Var);
            dp9Var.p3.g(tm9Var, true);
        }
    }

    @Override // rk2
    public final boolean e0() {
        byte b = this.a;
        return true;
    }

    @Override // yl9
    public final boolean e1() {
        yo9 yo9Var = ((nm9) this.b).T;
        return yo9Var != null && yo9Var.a.b5();
    }

    @Override // rzb
    public final void f(int i) {
        switch (this.a) {
            case 0:
                bn2 bn2Var = ((dt8) this.b).F;
                if (bn2Var != null) {
                    ArrayList arrayList = bn2Var.h;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        an2 an2Var = (an2) obj;
                        if (an2Var.a == i) {
                            an2Var.b.e(true, 1.0f);
                            bn2Var.invalidate();
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // we6
    public final void f0(ze6 ze6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 15:
                e83 e83Var = (e83) this.b;
                synchronized (fqd.b) {
                    z = fqd.c;
                }
                if (z) {
                    e83Var.a();
                    return;
                } else {
                    e83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                q48 q48Var = (q48) ze6Var;
                if (((r9b) this.b).j) {
                    p9b p9bVar = (p9b) q48Var.f;
                    p9bVar.getClass();
                    r9b r9bVar = (r9b) this.b;
                    r9bVar.g = p9bVar;
                    r9bVar.c.e(new pza((Object) this, (Object) p9bVar, (byte) 15));
                    r9b r9bVar2 = (r9b) this.b;
                    Uri uri = r9bVar2.d;
                    uri.getClass();
                    Uri uri2 = p9bVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || saf.a(uri3)[0] == -1) ? saf.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    r9bVar2.d = uri;
                    long j3 = p9bVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    gob gobVar = ((r9b) this.b).h;
                    gobVar.getClass();
                    gobVar.a.postDelayed(new q9b((r9b) this.b, b), j3);
                    ue6 a = r9b.a(q48Var, j, j2);
                    xp xpVar = ((r9b) this.b).f;
                    xpVar.getClass();
                    xpVar.q(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // rzb
    public final void f1(boolean z) {
        gw9 gw9Var;
        switch (this.a) {
            case 0:
                bjb bjbVar = ((qib) ((dt8) this.b)).D0;
                fib fibVar = bjbVar.w1;
                if (fibVar != null) {
                    gw9 gw9Var2 = null;
                    if (!z) {
                        if (fibVar.getSelectedEntity() instanceof gw9) {
                            bjbVar.w1.E0(null, true);
                            break;
                        }
                    } else if (!(fibVar.getSelectedEntity() instanceof gw9)) {
                        e38 e38Var = bjbVar.w1.L0;
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            if (i2 < e38Var.getChildCount()) {
                                View childAt = e38Var.getChildAt(i2);
                                if (childAt instanceof gw9) {
                                    gw9Var = (gw9) childAt;
                                } else {
                                    i2++;
                                }
                            } else {
                                gw9Var = null;
                            }
                        }
                        if (gw9Var != null) {
                            fib fibVar2 = bjbVar.w1;
                            e38 e38Var2 = fibVar2.L0;
                            while (true) {
                                if (i < e38Var2.getChildCount()) {
                                    View childAt2 = e38Var2.getChildAt(i);
                                    if (childAt2 instanceof gw9) {
                                        gw9Var2 = (gw9) childAt2;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                            fibVar2.E0(gw9Var2, true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // p7
    public final void f2() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.a7;
        d1a.d(new zo8(profileActivity, (byte) 5));
    }

    @Override // fd2
    public final boolean g() {
        return true;
    }

    @Override // l39
    public final Object get() {
        return new jga((tga) ((k39) this.b).get());
    }

    @Override // m5a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((wvb) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // rk2
    public final long getLongPressDuration() {
        byte b = this.a;
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // l7d
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) oz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // ved
    public final void h1(Bundle bundle) {
        igd igdVar = (igd) this.b;
        ReentrantLock reentrantLock = igdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = igdVar.k;
            if (bundle2 == null) {
                igdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            igdVar.l = su2.f;
            igdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // yl9
    public final void h2() {
        yo9 yo9Var = ((nm9) this.b).T;
        if (yo9Var != null) {
            yo9Var.a.c4();
        }
    }

    @Override // rzb
    public final void i(float f) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null) {
                    lfbVar.u0 = f;
                    lfbVar.j = true;
                    dt8Var.b();
                    break;
                }
                break;
        }
    }

    @Override // m5a
    public final int i0() {
        return ((wvb) this.b).b;
    }

    @Override // rzb
    public final void i2(long j) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null) {
                    lfbVar.D = j;
                    lfbVar.j = true;
                    dt8Var.w(true);
                    break;
                }
                break;
        }
    }

    @Override // rk2
    public final void j(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // fd2
    public final boolean j1() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // op4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(pp4 pp4Var, wy2 wy2Var) {
        g2 g2Var;
        int i;
        xy9 xy9Var;
        if (wy2Var instanceof g2) {
            g2Var = (g2) wy2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                vgc vgcVar = vgc.a;
                if (i != 0) {
                    e6f.b(obj);
                    xy9 xy9Var2 = new xy9(pp4Var, g2Var.getContext());
                    try {
                        g2Var.a = xy9Var2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((jv4) this.b).invoke(xy9Var2, g2Var);
                            sz2 sz2Var = sz2.a;
                            if (invoke != sz2Var) {
                                invoke = vgcVar;
                            }
                            if (invoke == sz2Var) {
                                return sz2Var;
                            }
                            xy9Var = xy9Var2;
                        } catch (Throwable th) {
                            th = th;
                            xy9Var = xy9Var2;
                            xy9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xy9Var = g2Var.a;
                    try {
                        e6f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        xy9Var.releaseIntercepted();
                        throw th;
                    }
                }
                xy9Var.releaseIntercepted();
                return vgcVar;
            }
        }
        g2Var = new g2(this, wy2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        vgc vgcVar2 = vgc.a;
        if (i != 0) {
        }
        xy9Var.releaseIntercepted();
        return vgcVar2;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final /* synthetic */ boolean k1(e97 e97Var) {
        return cq1.a(e97Var);
    }

    @Override // fd2
    public final boolean k2(int i) {
        return false;
    }

    @Override // fd2
    public final boolean l1(ld2 ld2Var, int i) {
        return i == ((fyb) this.b).y;
    }

    @Override // fd2
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        return false;
    }

    @Override // rk2
    public final void m(float f, float f2) {
        switch (this.a) {
            case 9:
                tq9 tq9Var = (tq9) this.b;
                sq9 j0 = tq9Var.j0(f, f2);
                sq9 sq9Var = tq9Var.d0;
                if (j0 != sq9Var) {
                    sq9Var = null;
                }
                tq9Var.m0(sq9Var);
                break;
        }
    }

    @Override // rzb
    public final void m0(float f) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null) {
                    lfbVar.s0 = f;
                    lfbVar.j = true;
                    dt8Var.y(true);
                    break;
                }
                break;
        }
    }

    @Override // m5a
    public final void n(boolean z, float f) {
        ((wvb) this.b).e.C0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // med
    public final boolean n1() {
        return true;
    }

    @Override // fd2
    public final ntb n2() {
        return null;
    }

    @Override // i2a
    public final void o(int i) {
        f2d f2dVar = (f2d) this.b;
        if (f2dVar.r || i != f2dVar.K) {
            return;
        }
        f2dVar.j0(f2dVar.O.getText().toString().trim());
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // rk2
    public final void p0() {
        switch (this.a) {
            case 9:
                tq9 tq9Var = (tq9) this.b;
                tq9Var.m0(tq9Var.d0);
                break;
            default:
                ((uhc) this.b).h.c(true);
                break;
        }
    }

    @Override // yl9
    public final void p1(int i, int i2) {
        rn9 rn9Var;
        yo9 yo9Var = ((nm9) this.b).T;
        if (yo9Var == null || (rn9Var = yo9Var.a.R3) == null) {
            return;
        }
        rn9Var.f(i, i2);
    }

    public final int p2(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        dy4 dy4Var = (dy4) this.b;
        if (iArr.length == 0) {
            ab8.i();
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
            int i7 = dy4Var.a[(dy4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        dy4 dy4Var2 = dy4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = dy4Var.c(i7, i2) ^ iArr2[i9];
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
        ey4 ey4Var = new ey4(dy4Var, iArr5);
        ey4 a = dy4Var.a(i, 1);
        ey4 ey4Var2 = dy4Var.c;
        if (a.d() >= ey4Var.d()) {
            a = ey4Var;
            ey4Var = a;
        }
        ey4 ey4Var3 = dy4Var.d;
        ey4 ey4Var4 = a;
        ey4 ey4Var5 = ey4Var;
        ey4 ey4Var6 = ey4Var4;
        ey4 ey4Var7 = ey4Var2;
        while ((ey4Var6.d() << 1) >= i) {
            if (ey4Var6.e()) {
                throw new af9("r_{i-1} was zero");
            }
            int b = dy4Var.b(ey4Var6.c(ey4Var6.d()));
            ey4 ey4Var8 = ey4Var2;
            while (ey4Var5.d() >= ey4Var6.d() && !ey4Var5.e()) {
                int d = ey4Var5.d() - ey4Var6.d();
                int c = dy4Var.c(ey4Var5.c(ey4Var5.d()), b);
                ey4Var8 = ey4Var8.a(dy4Var.a(d, c));
                ey4Var5 = ey4Var5.a(ey4Var6.h(d, c));
            }
            ey4 a2 = ey4Var8.g(ey4Var3).a(ey4Var7);
            if (ey4Var5.d() >= ey4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + ey4Var5 + ", rLast: " + ey4Var6);
            }
            ey4 ey4Var9 = ey4Var5;
            ey4Var5 = ey4Var6;
            ey4Var6 = ey4Var9;
            ey4Var7 = ey4Var3;
            ey4Var3 = a2;
        }
        int c2 = ey4Var3.c(0);
        if (c2 == 0) {
            throw new af9("sigmaTilde(0) was zero");
        }
        int b2 = dy4Var.b(c2);
        ey4[] ey4VarArr = {ey4Var3.f(b2), ey4Var6.f(b2)};
        ey4 ey4Var10 = ey4VarArr[0];
        ey4 ey4Var11 = ey4VarArr[1];
        int d2 = ey4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{ey4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < dy4Var.e && i10 < d2; i11++) {
                if (ey4Var10.b(i11) == 0) {
                    iArr6[i10] = dy4Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new af9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = dy4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = dy4Var.c(iArr3[i14], b3);
                    i13 = dy4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = dy4Var.c(ey4Var11.b(b3), dy4Var.b(i13));
            iArr7[i12] = c4;
            if (dy4Var.g) {
                iArr7[i12] = dy4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                ab8.i();
                return 0;
            }
            int i17 = length4 - dy4Var.b[i16];
            if (i17 < 0) {
                throw new af9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    @Override // yl9
    public final void q() {
        nm9 nm9Var = (nm9) this.b;
        yo9 yo9Var = nm9Var.T;
        if (yo9Var != null) {
            yo9Var.a.Z3(nm9Var.a);
        }
    }

    @Override // rzb
    public final void q1(float f, int i) {
        ArrayList arrayList;
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null && (arrayList = lfbVar.T) != null && i >= 0 && i < arrayList.size()) {
                    ((lfb) dt8Var.d.T.get(i)).V = f;
                    break;
                }
                break;
        }
    }

    public final void q2(ha haVar) {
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

    @Override // fd2
    public final void r1(ld2 ld2Var, int i) {
        fyb fybVar = (fyb) this.b;
        pub pubVar = fybVar.E;
        if (fybVar.a()) {
            fybVar.y = 2;
            ld2Var.invalidate();
            pl.r(pubVar);
            pl.f3(pubVar, 5000L);
        }
    }

    public final void r2(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < U; i6++) {
            View T = recyclerView.e.T(i6);
            ue9 V = RecyclerView.V(T);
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
                ((ge9) T.getLayoutParams()).c = true;
            }
        }
        dj2 dj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) dj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ue9 ue9Var = (ue9) arrayList2.get(size);
            if (ue9Var != null && (i3 = ue9Var.c) >= i && i3 < i5) {
                ue9Var.a(2);
                dj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override // rk2
    public final void s(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void s2(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int U = recyclerView.e.U();
        for (int i3 = 0; i3 < U; i3++) {
            ue9 V = RecyclerView.V(recyclerView.e.T(i3));
            if (V != null && !V.r() && V.c >= i) {
                V.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ue9 ue9Var = (ue9) arrayList.get(i4);
            if (ue9Var != null && ue9Var.c >= i) {
                ue9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // fd2
    public final String t(long j) {
        return null;
    }

    @Override // rzb
    public final void t1(float f) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null) {
                    lfbVar.F = f;
                    lfbVar.j = true;
                    dt8Var.w(true);
                    break;
                }
                break;
        }
    }

    public final void t2(int i, int i2) {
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
            ue9 V = RecyclerView.V(recyclerView.e.T(i11));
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
            ue9 ue9Var = (ue9) arrayList.get(i12);
            if (ue9Var != null && (i8 = ue9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    ue9Var.n(i2 - i, false);
                } else {
                    ue9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    public final String toString() {
        switch (this.a) {
            case 19:
                return "<" + ((String) this.b) + '>';
            default:
                return super.toString();
        }
    }

    @Override // rzb
    public final void u0(boolean z) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                if (dt8Var.i()) {
                    dt8Var.F.getClass();
                }
                dt8Var.x(-4, z);
                break;
        }
    }

    @Override // fd2
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
        fyb fybVar = (fyb) this.b;
        pub pubVar = fybVar.E;
        if (fybVar.a()) {
            fybVar.y = 2;
            pl.r(pubVar);
            pl.f3(pubVar, 5000L);
        }
    }

    @Override // we6
    public final void v(ze6 ze6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 15:
                break;
            default:
                q48 q48Var = (q48) ze6Var;
                r9b r9bVar = (r9b) this.b;
                if (r9bVar.j) {
                    ue6 a = r9b.a(q48Var, j, j2);
                    xp xpVar = r9bVar.f;
                    xpVar.getClass();
                    xpVar.p(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // fd2
    public final boolean v0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(ld2Var.getContext(), str);
    }

    @Override // ved
    public final void w(su2 su2Var) {
        igd igdVar = (igd) this.b;
        ReentrantLock reentrantLock = igdVar.o;
        reentrantLock.lock();
        try {
            igdVar.l = su2Var;
            igdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // rk2
    public final void w0() {
        switch (this.a) {
            case 9:
                tq9 tq9Var = (tq9) this.b;
                tq9Var.m0(null);
                tq9Var.d0 = null;
                break;
            default:
                ((uhc) this.b).h.c(false);
                break;
        }
    }

    @Override // fd2
    public final boolean x1() {
        return false;
    }

    @Override // rzb
    public final void y(float f) {
        switch (this.a) {
            case 0:
                dt8 dt8Var = (dt8) this.b;
                lfb lfbVar = dt8Var.d;
                if (lfbVar != null) {
                    lfbVar.G = f;
                    lfbVar.j = true;
                    dt8Var.b();
                    break;
                }
                break;
        }
    }

    @Override // fd2
    public final boolean y0(long j) {
        return false;
    }

    public /* synthetic */ ct8(byte b) {
        this.a = b;
    }

    public /* synthetic */ ct8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void N2() {
    }

    private final void w2() {
    }

    @Override // fd2
    public final void A1() {
    }

    @Override // fd2
    public final void R0() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // fd2
    public final void e2() {
    }

    @Override // fd2
    public final void h() {
    }

    @Override // fd2
    public final void m2() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // m5a
    public final void x() {
    }

    @Override // p7
    public final void x0() {
    }

    private final void K2(boolean z) {
    }

    private final void L2(float f) {
    }

    private final void M2(long j) {
    }

    private final void O2(float f) {
    }

    private final void P2(boolean z) {
    }

    private final void Q2(float f) {
    }

    private final void T2(float f) {
    }

    private final void V2(int i) {
    }

    private final void W2(float f) {
    }

    private final void u2(float f) {
    }

    private final void v2(long j) {
    }

    private final void x2(float f) {
    }

    private final void y2(float f) {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void D0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // med
    public final void G0(int i) {
    }

    @Override // fd2
    public final void H1(ld2 ld2Var) {
    }

    @Override // med
    public final void J(Bundle bundle) {
    }

    @Override // fd2
    public final void J1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void P(ld2 ld2Var) {
    }

    @Override // fd2
    public final void R(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(e97 e97Var) {
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Y(int i) {
    }

    @Override // i2a
    public final void Y1(ArrayList arrayList) {
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void d0(e97 e97Var) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // fd2
    public final void g2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void i1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // fd2
    public final void o1(b97 b97Var) {
    }

    @Override // fd2
    public final void o2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void w1(ld2 ld2Var) {
    }

    private final void J2(long j, boolean z) {
    }

    private final void R2(float f, int i) {
    }

    private final void S2(int i, long j) {
    }

    private final void U2(float f, int i) {
    }

    private final void X2(float f, int i) {
    }

    private final void z2(float f, float f2) {
    }

    @Override // fd2
    public final void B0(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void L1(String str, String str2) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var, z98 z98Var) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void m1(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void t0(ld2 ld2Var, long j) {
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }

    @Override // fd2
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
    }

    private final void D2(View view, float f, float f2) {
    }

    private final void E2(View view, float f, float f2) {
    }

    private final void F2(View view, float f, float f2) {
    }

    private final void G2(View view, float f, float f2) {
    }

    private final void H2(View view, float f, float f2) {
    }

    private final void I2(View view, float f, float f2) {
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void L0(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fd2
    public final void b2(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void g1(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void u(ld2 ld2Var, float f, float f2) {
    }

    @Override // med
    public final void y1(su2 su2Var, no noVar, boolean z) {
    }

    private final void B2(ze6 ze6Var, long j, long j2, boolean z) {
    }

    private final void C2(ze6 ze6Var, long j, long j2, int i) {
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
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
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
