// default package

import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.List;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h39 implements fu5, m63, bp9, ds9, vp9, j1a, p5a, zba, d79, an0, kh6, kqe, v8a, t18, h7a, vk2, WebMessageListenerBoundaryInterface, pj9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public h39() {
        this.a = (byte) 5;
        this.b = new ArrayList();
    }

    @Override // bp9
    public final void A0(CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                zr9 zr9Var = ((so9) obj).S;
                if (zr9Var != null && charSequence != null && charSequence.length() > 0) {
                    zr9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
            default:
                yr9 yr9Var = ((ct9) obj).R;
                if (yr9Var != null && charSequence != null && charSequence.length() > 0) {
                    yr9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // h7a
    public final void B(yi3 yi3Var) {
        xxe xxeVar = ((txe) this.b).z0;
        HashSet hashSet = xxe.v1;
        xxeVar.Y0(yi3Var);
    }

    public final void B0(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int P = recyclerView.e.P();
        for (int i3 = 0; i3 < P; i3++) {
            ci9 X = RecyclerView.X(recyclerView.e.O(i3));
            if (X != null && !X.r() && X.c >= i) {
                X.n(i2, false);
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ci9 ci9Var = (ci9) arrayList.get(i4);
            if (ci9Var != null && ci9Var.c >= i) {
                ci9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override // m63
    public final fv5 C(long j) {
        int x0 = x0(j);
        if (x0 == 0) {
            yr4 yr4Var = fv5.b;
            return gj9.e;
        }
        n63 n63Var = (n63) ((ArrayList) this.b).get(x0 - 1);
        long j2 = n63Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return n63Var.a;
        }
        yr4 yr4Var2 = fv5.b;
        return gj9.e;
    }

    public final void C0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int P = recyclerView.e.P();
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
        for (int i11 = 0; i11 < P; i11++) {
            ci9 X = RecyclerView.X(recyclerView.e.O(i11));
            if (X != null && (i9 = X.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    X.n(i2 - i, false);
                } else {
                    X.n(i5, false);
                }
                recyclerView.y0.f = true;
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
            ci9 ci9Var = (ci9) arrayList.get(i12);
            if (ci9Var != null && (i8 = ci9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    ci9Var.n(i2 - i, false);
                } else {
                    ci9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override // vp9
    public final void D(wp9 wp9Var, int i, int i2) {
        nr9 nr9Var;
        yje textSelectionHelper;
        ov9 ov9Var = (ov9) this.b;
        if (ov9Var.K || i == i2 || (nr9Var = ov9Var.I) == null || (textSelectionHelper = nr9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == ov9Var) {
            return;
        }
        ov9Var.post(new z01((Object) this, (Object) wp9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // an0
    public final int D0() {
        an0 s0 = s0();
        an0 u0 = u0();
        int D0 = s0 != null ? s0.D0() : 0;
        if (u0 != null) {
            return so2.f(((pva) this.b).a, u0.D0(), D0);
        }
        return D0;
    }

    @Override // kh6
    public final void E(nh6 nh6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 15:
                g83 g83Var = (g83) this.b;
                synchronized (jjg.b) {
                    z = jjg.c;
                }
                if (z) {
                    g83Var.a();
                    return;
                } else {
                    g83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                w88 w88Var = (w88) nh6Var;
                if (((xd1) this.b).b) {
                    ccb ccbVar = (ccb) w88Var.f;
                    ccbVar.getClass();
                    xd1 xd1Var = (xd1) this.b;
                    xd1Var.h = ccbVar;
                    ((krb) xd1Var.d).f(new o1b((Object) this, (Object) ccbVar, (byte) 20));
                    xd1 xd1Var2 = (xd1) this.b;
                    Uri uri = (Uri) xd1Var2.e;
                    uri.getClass();
                    Uri uri2 = ccbVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || b5i.a(uri3)[0] == -1) ? b5i.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    xd1Var2.e = uri;
                    long j3 = ccbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    krb krbVar = (krb) ((xd1) this.b).i;
                    krbVar.getClass();
                    krbVar.g(new dcb((xd1) this.b, b), j3);
                    ih6 a = xd1.a(w88Var, j, j2);
                    wq wqVar = (wq) ((xd1) this.b).g;
                    wqVar.getClass();
                    wqVar.q(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // bp9
    public final xje E0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                return (so9) obj;
            default:
                return (ct9) obj;
        }
    }

    @Override // vk2
    public final boolean F0(float f, float f2) {
        int M = nm.M(9.0f);
        RectF rectF = ((c9f) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override // vp9
    public final boolean F1(boolean z) {
        return false;
    }

    @Override // ds9
    public final void G() {
        qq9 qq9Var = (qq9) this.b;
        qq9Var.M0 = qq9Var.O0;
        qq9Var.H0(false, false);
        qq9Var.K0(2, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(int i) {
        v2c c;
        fa9 fa9Var = ((ba9) this.b).e;
        if (fa9Var == null || fa9Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (fa9Var.c.d && i == 2) {
            b = 1;
        }
        fa9Var.d = b;
        fa9Var.f().edit().putBoolean("qrNoPaidPermanent", fa9Var.d == 2).apply();
        byte b2 = fa9Var.d;
        if (b2 == 0) {
            if (fa9Var.n != 0) {
                ConnectionsManager.getInstance(fa9Var.a).cancelRequest(fa9Var.n, true);
                fa9Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = fa9Var.c()) != null) {
            fa9Var.f = c;
            fa9Var.b.setFreeLink(fa9Var.d(c));
        }
        fa9Var.n(false, fa9Var.d == 1);
    }

    @Override // vk2
    public final void I(float f, float f2) {
        Runnable runnable = ((c9f) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // vp9
    public final void I0(CharSequence charSequence) {
        nr9 nr9Var = ((ov9) this.b).I;
        if (nr9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        nr9Var.a.D4(charSequence.toString());
    }

    @Override // vk2
    public final boolean I1() {
        return false;
    }

    @Override // vk2
    public final boolean J0(View view, float f, float f2) {
        return false;
    }

    @Override // bp9
    public final nm0 L0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                return ((so9) obj).a;
            default:
                return ((ct9) obj).a;
        }
    }

    @Override // vp9
    public final boolean M(wp9 wp9Var) {
        return false;
    }

    @Override // an0
    public final int N1() {
        an0 s0 = s0();
        an0 u0 = u0();
        int N1 = s0 != null ? s0.N1() : 0;
        if (u0 != null) {
            return so2.f(((pva) this.b).a, u0.N1(), N1);
        }
        return N1;
    }

    @Override // an0
    public final int O0() {
        pva pvaVar = (pva) this.b;
        an0 s0 = s0();
        int O0 = (s0 == null || !pvaVar.d.h()) ? 0 : s0.O0();
        an0 u0 = u0();
        if (u0 != null) {
            return so2.f(pvaVar.a, u0.O0(), O0);
        }
        return O0;
    }

    @Override // ds9
    public final void P(nm0 nm0Var) {
        qq9 qq9Var = (qq9) this.b;
        if (nm0Var != null && (nm0Var.b instanceof TL_iv.pageBlockMap) && nm.L1(qq9Var)) {
            w22 w22Var = new w22(qq9Var.getParentActivity(), qq9Var, false, false, false, qq9Var.getResourceProvider());
            w22Var.g3 = new fm5((byte) 26);
            w22Var.T0 = true;
            w22Var.E2.setVisibility(8);
            w22Var.y4 = new ue8((Object) qq9Var, (Object) nm0Var, (Object) w22Var, (byte) 6);
            w22Var.v0();
            w22Var.show();
        }
    }

    @Override // an0
    public final float Q0() {
        pva pvaVar = (pva) this.b;
        an0 s0 = s0();
        an0 u0 = u0();
        float Q0 = s0 != null ? s0.Q0() : -1.0f;
        float Q02 = u0 != null ? u0.Q0() : Q0;
        return (Q02 < 0.0f || Q0 < 0.0f) ? pvaVar.a < 0.5f ? Q02 : Q0 : nm.V1(Q02, Q0, pvaVar.a);
    }

    @Override // kh6
    public final void R(nh6 nh6Var, long j, long j2, int i) {
        switch (this.a) {
            case 15:
                break;
            default:
                w88 w88Var = (w88) nh6Var;
                xd1 xd1Var = (xd1) this.b;
                if (xd1Var.b) {
                    ih6 a = xd1.a(w88Var, j, j2);
                    wq wqVar = (wq) xd1Var.g;
                    wqVar.getClass();
                    wqVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // an0
    public final float R0() {
        pva pvaVar = (pva) this.b;
        an0 s0 = s0();
        an0 u0 = u0();
        float R0 = s0 != null ? s0.R0() : -1.0f;
        float R02 = u0 != null ? u0.R0() : R0;
        return (R02 < 0.0f || R0 < 0.0f) ? pvaVar.a < 0.5f ? R02 : R0 : nm.V1(R02, R0, pvaVar.a);
    }

    @Override // m63
    public final long T(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty() || j < ((n63) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((n63) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                n63 n63Var = (n63) arrayList.get(i - 1);
                long j3 = n63Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? n63Var.b : j3;
            }
        }
        n63 n63Var2 = (n63) gth.c(arrayList);
        long j4 = n63Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? n63Var2.b : j4;
    }

    @Override // vk2
    public final boolean U() {
        return true;
    }

    @Override // bp9
    public final void U1() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                zr9 zr9Var = ((so9) obj).S;
                if (zr9Var != null) {
                    zr9Var.a.f4();
                    break;
                }
                break;
            default:
                yr9 yr9Var = ((ct9) obj).R;
                if (yr9Var != null) {
                    yr9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // ds9
    public final void V(es9 es9Var, View view) {
        qq9 qq9Var = (qq9) this.b;
        h16 K = h16.K(qq9Var, view);
        K.h0 = true;
        qq9Var.getParentActivity();
        qq9Var.getResourceProvider();
        qq9Var.B0 = ss9.b(K, qq9Var, es9Var, false);
    }

    @Override // p5a
    public final sp6 X0() {
        return null;
    }

    @Override // bp9
    public final boolean Z0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                zr9 zr9Var = ((so9) obj).S;
                if (zr9Var != null && zr9Var.a.e5()) {
                    break;
                }
                break;
            default:
                yr9 yr9Var = ((ct9) obj).R;
                if (yr9Var != null && yr9Var.a.e5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // bp9, vp9
    public final void a(wp9 wp9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                zr9 zr9Var = ((so9) obj).S;
                if (zr9Var != null) {
                    fs9 fs9Var = zr9Var.a;
                    fs9Var.r4(wp9Var);
                    fs9Var.s3.L(wp9Var, true);
                    break;
                }
                break;
            case 7:
            default:
                nr9 nr9Var = ((ov9) obj).I;
                if (nr9Var != null) {
                    fs9 fs9Var2 = nr9Var.a;
                    fs9Var2.r4(wp9Var);
                    fs9Var2.s3.L(wp9Var, true);
                    break;
                }
                break;
            case 8:
                yr9 yr9Var = ((ct9) obj).R;
                if (yr9Var != null) {
                    fs9 fs9Var3 = yr9Var.a;
                    fs9Var3.r4(wp9Var);
                    fs9Var3.s3.L(wp9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // ds9
    public final void a0() {
        qq9 qq9Var = (qq9) this.b;
        qq9Var.H0(false, true);
        int i = qq9Var.M0;
        qq9Var.K0(i != 2 ? i : 0, true);
    }

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 1;
        Object obj3 = this.b;
        switch (b) {
            case 26:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                e9g e9gVar = (e9g) ((n9g) obj).k();
                Parcel c = e9gVar.c();
                i8g.b(c, (die) obj3);
                try {
                    e9gVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 27:
                v9g v9gVar = new v9g((TaskCompletionSource) obj2);
                rag ragVar = (rag) ((x9g) obj).k();
                String str = ((w9g) obj3).l;
                Parcel e = ragVar.e();
                int i = cag.a;
                e.writeStrongBinder(v9gVar);
                e.writeString(str);
                ragVar.f(e, 2);
                return;
            case 28:
                p06 p06Var = (p06) obj3;
                acg acgVar = (acg) obj;
                acgVar.getClass();
                qbg qbgVar = new qbg((TaskCompletionSource) obj2, b2);
                try {
                    qii qiiVar = (qii) acgVar.k();
                    Bundle B = acgVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = ang.a;
                    obtain.writeInt(1);
                    p06Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(qbgVar);
                    try {
                        qiiVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    o3i.a(Status.h, Boolean.FALSE, qbgVar.c);
                    return;
                }
            default:
                fni fniVar = (fni) obj;
                adg adgVar = (adg) fniVar.k();
                skg skgVar = ((alg) obj3).l;
                Parcel R = adgVar.R();
                jmg.d(R, skgVar);
                adgVar.W(R, 18);
                adg adgVar2 = (adg) fniVar.k();
                adgVar2.W(adgVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override // ds9
    public final boolean b(float f) {
        qq9 qq9Var = (qq9) this.b;
        FrameLayout frameLayout = qq9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        qq9Var.H0(z, true);
        return z;
    }

    @Override // ds9
    public final h16 b0(View view) {
        return h16.K((qq9) this.b, view);
    }

    @Override // ds9
    public final void c(bw9 bw9Var, String str) {
        qq9 qq9Var = (qq9) this.b;
        sve sveVar = qq9Var.D0;
        if (sveVar == null) {
            sveVar = new sve(new o79((Object) this, (byte) 10), qq9Var.getResourceProvider());
            qq9Var.D0 = sveVar;
        }
        sveVar.k(bw9Var, str);
    }

    @Override // ds9
    public final void c0() {
        qq9 qq9Var = (qq9) this.b;
        qq9Var.M0();
        ml3 ml3Var = qq9Var.C0;
        if (ml3Var == null) {
            return;
        }
        ml3Var.setLocked(qq9Var.r0());
    }

    @Override // m63
    public final void clear() {
        ((ArrayList) this.b).clear();
    }

    @Override // h7a
    public final void e(float f) {
        Point point = nm.q;
        if (point.x > point.y) {
            ((txe) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override // m63
    public final long f(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((n63) arrayList.get(0)).b) {
            return ((n63) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((n63) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((n63) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((n63) gth.c(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    @Override // v8a
    public final int f0() {
        return ((jme) this.b).b;
    }

    @Override // h7a
    public final void finish() {
        Point point = nm.q;
        if (point.x > point.y) {
            ((txe) this.b).z0.finishPreviewFragment();
        }
    }

    @Override // e79
    public final Object get() {
        return new pja((zja) ((d79) this.b).get());
    }

    @Override // v8a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((jme) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // vk2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // vp9
    public final boolean h() {
        ov9 ov9Var = (ov9) this.b;
        nr9 nr9Var = ov9Var.I;
        if (nr9Var == null || ov9Var.a == null) {
            return false;
        }
        return nr9Var.a.e5();
    }

    @Override // ds9
    public final void h0(cs9 cs9Var, View view) {
        qq9 qq9Var = (qq9) this.b;
        h16 K = h16.K(qq9Var, view);
        K.h0 = true;
        qq9Var.B0 = ss9.c(K, qq9Var, qq9Var.getParentActivity(), qq9Var.getResourceProvider(), cs9Var, false);
    }

    @Override // bp9
    public final void h1(int i, int i2) {
        uq9 uq9Var;
        uq9 uq9Var2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                zr9 zr9Var = ((so9) obj).S;
                if (zr9Var != null && (uq9Var = zr9Var.a.U3) != null) {
                    uq9Var.f(i, i2);
                    break;
                }
                break;
            default:
                yr9 yr9Var = ((ct9) obj).R;
                if (yr9Var != null && (uq9Var2 = yr9Var.a.U3) != null) {
                    uq9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // kh6
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 15:
                break;
            default:
                w88 w88Var = (w88) nh6Var;
                xd1 xd1Var = (xd1) this.b;
                if (xd1Var.b) {
                    ih6 a = xd1.a(w88Var, j, j2);
                    wq wqVar = (wq) xd1Var.g;
                    wqVar.getClass();
                    wqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // vk2
    public final void i0() {
        ((c9f) this.b).h.c(true);
    }

    @Override // vp9
    public final void i1(Editable editable) {
        ov9 ov9Var = (ov9) this.b;
        nm0 nm0Var = ov9Var.a;
        if (nm0Var != null) {
            nm0Var.s = true;
            nm0Var.r = ov9Var.r.u2;
        }
        ov9Var.w();
        nr9 nr9Var = ov9Var.I;
        if (nr9Var == null || ov9Var.a == null) {
            return;
        }
        nr9Var.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    @Override // m63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(n63 n63Var, long j) {
        boolean z;
        int size;
        ArrayList arrayList = (ArrayList) this.b;
        long j2 = n63Var.b;
        wyh.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = n63Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (j2 >= ((n63) arrayList.get(size)).b) {
                        arrayList.add(size + 1, n63Var);
                        return z;
                    }
                    if (((n63) arrayList.get(size)).b <= j) {
                        z = false;
                    }
                }
                arrayList.add(0, n63Var);
                return z;
            }
        }
        z = false;
        while (size >= 0) {
        }
        arrayList.add(0, n63Var);
        return z;
    }

    @Override // an0
    public final int k0() {
        pva pvaVar = (pva) this.b;
        an0 s0 = s0();
        int k0 = (s0 == null || !pvaVar.d.h()) ? 0 : s0.k0();
        an0 u0 = u0();
        if (u0 != null) {
            return so2.f(pvaVar.a, u0.k0(), k0);
        }
        return k0;
    }

    @Override // an0
    public final int l() {
        y97 y97Var;
        pva pvaVar = (pva) this.b;
        an0 s0 = s0();
        int l = s0 != null ? s0.l() : 0;
        return (pvaVar.a >= 1.0f || (y97Var = pvaVar.d) == null) ? l : so2.f(pvaVar.a, y97Var.getButtonsGlassBackgroundColor(), l);
    }

    @Override // bp9
    public final void l1() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                zr9 zr9Var = ((so9) obj).S;
                if (zr9Var != null) {
                    fs9 fs9Var = zr9Var.a;
                    uq9 uq9Var = fs9Var.U3;
                    if (uq9Var != null) {
                        uq9Var.g();
                    }
                    fs9Var.s3.onContentChanged();
                    break;
                }
                break;
            default:
                yr9 yr9Var = ((ct9) obj).R;
                if (yr9Var != null) {
                    fs9 fs9Var2 = yr9Var.a;
                    uq9 uq9Var2 = fs9Var2.U3;
                    if (uq9Var2 != null) {
                        uq9Var2.g();
                    }
                    fs9Var2.s3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // m63
    public final void m0(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        int x0 = x0(j);
        if (x0 == 0) {
            return;
        }
        long j2 = ((n63) arrayList.get(x0 - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            x0--;
        }
        arrayList.subList(0, x0).clear();
    }

    @Override // vk2
    public final void n0() {
        ((c9f) this.b).h.c(false);
    }

    @Override // v8a
    public final void o(boolean z, float f) {
        ((jme) this.b).e.L0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // kh6
    public final lh6 o0(nh6 nh6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((g83) obj).a.y(iOException);
                return d57.y;
            default:
                w88 w88Var = (w88) nh6Var;
                lh6 lh6Var = d57.y;
                xd1 xd1Var = (xd1) obj;
                if (xd1Var.b) {
                    int i2 = iOException instanceof cp5 ? ((cp5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        d57 d57Var = (d57) xd1Var.j;
                        d57Var.getClass();
                        d57Var.Y(null);
                        krb krbVar = (krb) xd1Var.i;
                        krbVar.getClass();
                        krbVar.h();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) w88Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    tgg.g("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            ccb ccbVar = (ccb) xd1Var.h;
                            if (ccbVar != null) {
                                long j4 = ccbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b2 = 1;
                    if (j3 != -9223372036854775807L) {
                        krb krbVar2 = (krb) xd1Var.i;
                        krbVar2.getClass();
                        krbVar2.g(new dcb(xd1Var, b2), j3);
                    } else {
                        z = true;
                    }
                    ((krb) xd1Var.d).f(new f18(this, iOException, z));
                    ih6 a = xd1.a(w88Var, j, j2);
                    wq wqVar = (wq) xd1Var.g;
                    wqVar.getClass();
                    wqVar.t(a, 8, iOException, z);
                }
                return lh6Var;
        }
    }

    @Override // ds9
    public final void onContentChanged() {
        qq9 qq9Var = (qq9) this.b;
        if (qq9Var.C0 != null) {
            boolean r3 = qq9Var.T.r3();
            qq9Var.P0 = r3;
            qq9Var.C0.h(r3);
            qq9Var.C0.invalidate();
        }
        ml3 ml3Var = qq9Var.C0;
        if (ml3Var != null) {
            ml3Var.setLocked(qq9Var.r0());
        }
        Runnable runnable = qq9Var.Q0;
        nm.r(runnable);
        nm.i3(runnable, 1000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        cz czVar;
        cz czVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) f01.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        ovf[] ovfVarArr = new ovf[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            ovf ovfVar = new ovf((byte) 1);
            ovfVar.b = (WebMessagePortBoundaryInterface) f01.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            ovfVarArr[i] = ovfVar;
        }
        if (p0g.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) f01.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                czVar = new cz(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    czVar2 = null;
                    if (czVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) f01.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((l0g) this.b).d(webView, czVar2, uri, z, (g26) jsReplyProxyBoundaryInterface.getOrCreatePeer(new sl(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                czVar = new cz(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            czVar = new cz(webMessageBoundaryInterface.getData());
        }
        czVar2 = czVar;
        if (czVar2 == null) {
        }
    }

    @Override // j1a
    public final void onRejoinRequested() {
        nm.h3(new um9(this, (byte) 18));
    }

    @Override // j1a
    public final void onStreamChannels(ArrayList arrayList) {
        nm.h3(new po9(this, arrayList, (byte) 21));
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
        e39 e39Var = ((i39) this.b).h.K0;
        if (e39Var != null) {
            e39Var.d();
        }
    }

    @Override // vp9
    public final boolean p0(wp9 wp9Var) {
        return false;
    }

    @Override // p5a
    public final void q(int i) {
        hw2 hw2Var = (hw2) this.b;
        hw2Var.f();
        if (i != 0) {
            hw2Var.F();
        }
    }

    @Override // p5a
    public final boolean q1(int i) {
        return true;
    }

    @Override // bp9
    public final void s() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                so9 so9Var = (so9) obj;
                zr9 zr9Var = so9Var.S;
                if (zr9Var != null) {
                    zr9Var.a.c4(so9Var.a);
                    break;
                }
                break;
            default:
                ct9 ct9Var = (ct9) obj;
                yr9 yr9Var = ct9Var.R;
                if (yr9Var != null) {
                    yr9Var.a.c4(ct9Var.a);
                    break;
                }
                break;
        }
    }

    public final an0 s0() {
        y97 y97Var = ((pva) this.b).d;
        if (y97Var != null) {
            return y97Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // ds9
    public final void t(int i) {
        ((qq9) this.b).y0(74, i);
    }

    @Override // p5a
    public final sp6 t0() {
        return null;
    }

    public final an0 u0() {
        y97 y97Var;
        pva pvaVar = (pva) this.b;
        if (pvaVar.a >= 1.0f || (y97Var = pvaVar.d) == null) {
            return null;
        }
        return y97Var.getButtonsGlassColorProvider();
    }

    @Override // an0
    public final float u1() {
        an0 s0 = s0();
        an0 u0 = u0();
        float u1 = s0 != null ? s0.u1() : 0.0f;
        return u0 != null ? nm.V1(u0.u1(), u1, ((pva) this.b).a) : u1;
    }

    public final int v0(int[] iArr, int i) {
        int[] iArr2;
        int b;
        f05 f05Var;
        int b2;
        short s;
        int[] iArr3;
        int i2;
        int length = iArr.length;
        e05 e05Var = (e05) this.b;
        short s2 = e05Var.e;
        f05 f05Var2 = e05Var.c;
        boolean z = e05Var.g;
        short s3 = e05Var.e;
        if (length >= s2) {
            throw new ii9("Received data length exceeds field maximum");
        }
        if (i < 0 || i > iArr.length) {
            throw new ii9("Invalid number of error correction codewords");
        }
        int i3 = 0;
        for (int i4 : iArr) {
            if (i4 < 0 || i4 >= s3) {
                throw new ii9("Invalid codeword value");
            }
        }
        int i5 = s3 - 1;
        int i6 = (z ? 1 : 0) % i5;
        if (i6 < 0) {
            i6 += i5;
        }
        int[] iArr4 = null;
        for (int i7 = 0; i7 < i; i7++) {
            int b3 = e05Var.b(iArr, i6);
            if (b3 != 0) {
                if (iArr4 == null) {
                    iArr4 = new int[i];
                }
                iArr4[(i - 1) - i7] = b3;
            }
            i6++;
            if (i6 == i5) {
                i6 = 0;
            }
        }
        if (iArr4 == null) {
            return 0;
        }
        f05 f05Var3 = new f05(e05Var, iArr4);
        int i8 = 1;
        f05 a = e05Var.a(i, 1);
        if (a.c() < f05Var3.c()) {
            s98.d();
            return 0;
        }
        f05 f05Var4 = e05Var.d;
        f05 f05Var5 = f05Var2;
        while (!f05Var3.d() && (f05Var3.c() << i8) >= i) {
            if (f05Var3.d()) {
                throw new ii9("r_{i-1} was zero");
            }
            int c = e05Var.c(f05Var3.b(f05Var3.c()));
            f05 f05Var6 = f05Var2;
            while (a.c() >= f05Var3.c() && !a.d()) {
                int c2 = a.c() - f05Var3.c();
                int e = e05Var.e(a.b(a.c()), c);
                f05Var6 = f05Var6.a(e05Var.a(c2, e));
                a = a.a(f05Var3.g(c2, e));
                i8 = i8;
            }
            int i9 = i8;
            f05 a2 = f05Var6.f(f05Var4).a(f05Var5);
            if (!a.d() && a.c() >= f05Var3.c()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + a + ", rLast: " + f05Var3);
            }
            f05 f05Var7 = a;
            a = f05Var3;
            f05Var3 = f05Var7;
            f05Var5 = f05Var4;
            f05Var4 = a2;
            i8 = i9;
        }
        int i10 = i8;
        int b4 = f05Var4.b(0);
        if (b4 == 0) {
            throw new ii9("sigmaTilde(0) was zero");
        }
        int c3 = e05Var.c(b4);
        f05 e2 = f05Var4.e(c3);
        f05 e3 = f05Var3.e(c3);
        if (e3.d() || e3.c() >= e2.c()) {
            throw new ii9("Error evaluator degree is not less than error locator degree");
        }
        f05[] f05VarArr = new f05[2];
        f05VarArr[0] = e2;
        f05VarArr[i10] = e3;
        f05 f05Var8 = f05VarArr[0];
        f05 f05Var9 = f05VarArr[i10];
        int c4 = f05Var8.c();
        if (c4 == i10) {
            iArr2 = new int[]{f05Var8.b(i10)};
        } else {
            int[] iArr5 = new int[c4];
            int i11 = 0;
            for (int i12 = 1; i12 < s3 && i11 < c4; i12++) {
                if (i12 == 0) {
                    b = f05Var8.b(0);
                } else {
                    e05 e05Var2 = f05Var8.a;
                    b = e05Var2.b(f05Var8.b, e05Var2.d(i12));
                }
                if (b == 0) {
                    iArr5[i11] = e05Var.c(i12);
                    i11++;
                }
            }
            if (i11 != c4) {
                throw new ii9("Error locator degree does not match number of roots");
            }
            iArr2 = iArr5;
        }
        int length2 = iArr2.length;
        int[] iArr6 = new int[length2];
        for (int i13 = 0; i13 < iArr2.length; i13++) {
            int length3 = (iArr.length - 1) - e05Var.d(iArr2[i13]);
            if (length3 < 0) {
                throw new ii9("Bad error location");
            }
            iArr6[i13] = length3;
        }
        int length4 = iArr2.length;
        int[] iArr7 = new int[length4];
        int i14 = s3 - 1;
        int i15 = (z ? 1 : 0) % i14;
        if (i15 < 0) {
            i15 += i14;
        }
        int i16 = 0;
        while (i16 < length4) {
            int c5 = e05Var.c(iArr2[i16]);
            int d = e05Var.d(c5);
            int i17 = 1;
            while (i3 < length4) {
                if (i16 != i3) {
                    i17 = e05Var.e(i17, e05Var.f(iArr2[i3], d) ^ 1);
                }
                i3++;
            }
            if (c5 == 0) {
                b2 = f05Var9.b(0);
                f05Var = f05Var9;
            } else {
                e05 e05Var3 = f05Var9.a;
                f05Var = f05Var9;
                b2 = e05Var3.b(f05Var9.b, e05Var3.d(c5));
            }
            int e4 = e05Var.e(b2, e05Var.c(i17));
            iArr7[i16] = e4;
            if (i15 != 0) {
                if (i15 == 1) {
                    s = s3;
                    iArr3 = iArr6;
                } else {
                    s = s3;
                    iArr3 = iArr6;
                    int i18 = (int) ((d * i15) % i14);
                    int[] iArr8 = e05Var.a;
                    if (i18 < 0 || i18 >= iArr8.length) {
                        int i19 = s - 1;
                        int i20 = i18 % i19;
                        if (i20 < 0) {
                            i20 += i19;
                        }
                        i2 = iArr8[i20];
                    } else {
                        i2 = iArr8[i18];
                    }
                    c5 = i2;
                }
                iArr7[i16] = e05Var.e(e4, c5);
            } else {
                s = s3;
                iArr3 = iArr6;
            }
            i16++;
            s3 = s;
            iArr6 = iArr3;
            i3 = 0;
            f05Var9 = f05Var;
        }
        int[] iArr9 = iArr6;
        for (int i21 = 0; i21 < length2; i21++) {
            int i22 = iArr9[i21];
            iArr[i22] = iArr[i22] ^ iArr7[i21];
        }
        return iArr2.length;
    }

    @Override // an0
    public final int v1() {
        an0 s0 = s0();
        an0 u0 = u0();
        int v1 = s0 != null ? s0.v1() : 0;
        if (u0 != null) {
            return so2.f(((pva) this.b).a, u0.v1(), v1);
        }
        return v1;
    }

    @Override // ds9
    public final void w() {
        qq9 qq9Var = (qq9) this.b;
        tr9 tr9Var = qq9Var.T.y3;
        qq9Var.K0((tr9Var != null && tr9Var.w() && qq9Var.T.N4()) ? 1 : 0, true);
        qq9Var.L0();
        qq9Var.J0();
    }

    public final void w0(ia iaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = iaVar.a;
        if (b == 1) {
            recyclerView.y.U(recyclerView, iaVar.b, iaVar.d);
            return;
        }
        if (b == 2) {
            recyclerView.y.X(recyclerView, iaVar.b, iaVar.d);
        } else if (b == 4) {
            recyclerView.y.Z(recyclerView, iaVar.b, iaVar.d, iaVar.c);
        } else {
            if (b != 8) {
                return;
            }
            recyclerView.y.W(recyclerView, iaVar.b, iaVar.d);
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        pre preVar = (pre) this.b;
        ex5 g = b4gVar.a.g(519);
        preVar.n = g;
        preVar.c.setPadding(g.a, g.b, g.c, g.d);
        preVar.b.requestLayout();
        return b4g.b;
    }

    @Override // vp9
    public final void x(int i, int i2) {
        uq9 uq9Var;
        ov9 ov9Var = (ov9) this.b;
        nr9 nr9Var = ov9Var.I;
        if (nr9Var == null || ov9Var.a == null || (uq9Var = nr9Var.a.U3) == null) {
            return;
        }
        uq9Var.f(i, i2);
    }

    public final int x0(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            if (j < ((n63) arrayList.get(i)).b) {
                return i;
            }
        }
        return arrayList.size();
    }

    public final void y0(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int P = recyclerView.e.P();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < P; i6++) {
            View O = recyclerView.e.O(i6);
            ci9 X = RecyclerView.X(O);
            if (X != null && !X.r() && (i4 = X.c) >= i && i4 < i5) {
                X.a(2);
                if (obj == null) {
                    X.a(1024);
                } else if ((X.l & 1024) == 0) {
                    if (X.m == null) {
                        ArrayList arrayList = new ArrayList();
                        X.m = arrayList;
                        X.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    X.m.add(obj);
                }
                ((oh9) O.getLayoutParams()).c = true;
            }
        }
        jj2 jj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) jj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ci9 ci9Var = (ci9) arrayList2.get(size);
            if (ci9Var != null && (i3 = ci9Var.c) >= i && i3 < i5) {
                ci9Var.a(2);
                jj2Var.g(size);
            }
        }
        recyclerView.C0 = true;
    }

    @Override // kqe
    public final void z(boolean z, float f) {
        ((h9b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // bp9
    public final yje z0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                zr9 zr9Var = ((so9) obj).S;
                if (zr9Var != null) {
                    return zr9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                yr9 yr9Var = ((ct9) obj).R;
                if (yr9Var != null) {
                    return yr9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    public /* synthetic */ h39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ h39(xa8 xa8Var) {
        this.a = (byte) 2;
        this.b = (elg) xa8Var.b;
    }

    @Override // ds9
    public final void N() {
    }

    @Override // kqe
    public final void g0() {
    }

    @Override // vp9
    public final void q0() {
    }

    @Override // kqe
    public final void u() {
    }

    @Override // v8a
    public final void y() {
    }

    @Override // vp9
    public final void C1(wp9 wp9Var) {
    }

    @Override // kqe
    public final void F(float f) {
    }

    @Override // kqe
    public final void H(boolean z) {
    }

    @Override // p5a
    public final void H1(ArrayList arrayList) {
    }

    @Override // kqe
    public final void O(float f) {
    }

    @Override // ds9
    public final void Q(int i) {
    }

    @Override // kqe
    public final void S(long j) {
    }

    @Override // kqe
    public final void W(boolean z) {
    }

    @Override // kqe
    public final void Y(float f) {
    }

    @Override // kqe
    public final void Z(float f) {
    }

    @Override // kqe
    public final void d(int i) {
    }

    @Override // kqe
    public final void e0(float f) {
    }

    @Override // kqe
    public final void g(float f) {
    }

    @Override // kqe
    public final void j0(float f) {
    }

    @Override // kqe
    public final void n(float f) {
    }

    @Override // kqe
    public final void r0(long j) {
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }

    @Override // kqe
    public final void K(float f, int i) {
    }

    @Override // ds9
    public final void L(wp9 wp9Var, boolean z) {
    }

    @Override // kqe
    public final void X(float f, int i) {
    }

    @Override // kqe
    public final void d0(float f, int i) {
    }

    @Override // kqe
    public final void l0(int i, long j) {
    }

    @Override // vk2
    public final void m(float f, float f2) {
    }

    @Override // kqe
    public final void r(long j, boolean z) {
    }

    @Override // vk2
    public final void k(View view, float f, float f2) {
    }

    @Override // vk2
    public final void r1(View view, float f, float f2) {
    }

    @Override // vk2
    public final void v(View view, float f, float f2) {
    }

    private final void H0(nh6 nh6Var, long j, long j2, boolean z) {
    }

    private final void K0(nh6 nh6Var, long j, long j2, int i) {
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
