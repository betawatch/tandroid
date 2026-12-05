// default package

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class mc9 implements zmc, pj, qr5, l39, inc, k39, apa, zl0, vka, l38, wq6, m5a, c4a, de8, hg9, ved, OnFailureListener, ic6, s9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public mc9(ipc ipcVar, hpc hpcVar, b43 b43Var) {
        this.a = (byte) 19;
        ipcVar.getClass();
        hpcVar.getClass();
        b43Var.getClass();
        this.b = new du9(ipcVar, hpcVar, b43Var);
    }

    @Override // ved
    public final void A0(int i) {
        igd igdVar = (igd) this.b;
        ReentrantLock reentrantLock = igdVar.o;
        reentrantLock.lock();
        try {
            if (igdVar.n) {
                igdVar.n = false;
                igdVar.b.A0(i);
                igdVar.m = null;
                igdVar.l = null;
            } else {
                igdVar.n = true;
                igdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // c4a
    public final void C(mh3 mh3Var) {
        f7c f7cVar = ((b7c) this.b).w0;
        HashSet hashSet = f7c.s1;
        f7cVar.Q0(mh3Var);
    }

    @Override // zl0
    public final float C0() {
        wsa wsaVar = (wsa) this.b;
        zl0 e = e();
        zl0 f = f();
        float C0 = e != null ? e.C0() : -1.0f;
        float C02 = f != null ? f.C0() : C0;
        return (C02 < 0.0f || C0 < 0.0f) ? wsaVar.a < 0.5f ? C02 : C0 : pl.T1(C02, C0, wsaVar.a);
    }

    @Override // apa
    public final void D() {
        ((bqa) this.b).J.a(-1);
    }

    @Override // vka
    public final boolean E() {
        u31 k = ((d2b) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override // de8
    public final void G() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((rn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // apa
    public final b8 H(String str) {
        usa usaVar = ((bqa) this.b).J;
        return usaVar.d(0, 0, null, str, true, true, usaVar.n0);
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
        ((dr9) this.b).u0(true);
    }

    @Override // l38
    public final void N(float f) {
        ((sab) this.b).setOutlineWidth(f);
    }

    @Override // zl0
    public final int Q1() {
        x67 x67Var;
        wsa wsaVar = (wsa) this.b;
        zl0 e = e();
        int Q1 = e != null ? e.Q1() : 0;
        return (wsaVar.a >= 1.0f || (x67Var = wsaVar.d) == null) ? Q1 : mo2.f(wsaVar.a, x67Var.getButtonsGlassBackgroundColor(), Q1);
    }

    @Override // zl0
    public final int V() {
        wsa wsaVar = (wsa) this.b;
        zl0 e = e();
        int V = (e == null || !wsaVar.d.g()) ? 0 : e.V();
        zl0 f = f();
        if (f != null) {
            return mo2.f(wsaVar.a, f.V(), V);
        }
        return V;
    }

    @Override // apa
    public final b8 X(int i, Runnable runnable, String str, boolean z, boolean z2) {
        bqa bqaVar = (bqa) this.b;
        b8 e = bqaVar.J.e(0, i, str);
        if (z) {
            int i2 = lvb.p7;
            e.d(bqaVar.e0(i2), bqaVar.e0(i2));
        }
        e.setOnClickListener(new ey2(this, z2, runnable));
        return e;
    }

    @Override // wq6
    public final void a(int i, f63 f63Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, f63Var.i, j, i2);
    }

    @Override // hg9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 23:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                vfd vfdVar = (vfd) ((led) obj).k();
                Parcel c = vfdVar.c();
                bfd.b(c, (ked) obj3);
                try {
                    vfdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 24:
            default:
                wv5 wv5Var = new wv5((TaskCompletionSource) obj2, (byte) 0);
                pn5 pn5Var = (pn5) ((eq5) obj).k();
                vo voVar = new vo(new tr2(-1, -1, 0, true), false);
                voVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i = ptd.a;
                obtain.writeStrongBinder(wv5Var);
                ptd.b(obtain, (x23) obj3);
                ptd.b(obtain, voVar);
                ((nn5) pn5Var).a(obtain, 6);
                return;
            case 25:
                tbe tbeVar = new tbe((TaskCompletionSource) obj2, (byte) 0);
                mpf mpfVar = (mpf) ((mkf) obj).k();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(mpfVar.b);
                int i2 = mtd.a;
                obtain2.writeStrongBinder(tbeVar);
                obtain2.writeInt(1);
                ((o49) obj3).writeToParcel(obtain2, 0);
                Parcel obtain3 = Parcel.obtain();
                try {
                    mpfVar.a.transact(1, obtain2, obtain3, 0);
                    obtain3.readException();
                    return;
                } finally {
                    obtain2.recycle();
                    obtain3.recycle();
                }
        }
    }

    @Override // wq6
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // ic6
    public final void d(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        sn5 sn5Var = ((k45) obj).a;
        List list = locationResult.a;
        int size = list.size();
        sn5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    public final zl0 e() {
        x67 x67Var = ((wsa) this.b).d;
        if (x67Var != null) {
            return x67Var.getMenuGlassColorProvider();
        }
        return null;
    }

    public final zl0 f() {
        x67 x67Var;
        wsa wsaVar = (wsa) this.b;
        if (wsaVar.a >= 1.0f || (x67Var = wsaVar.d) == null) {
            return null;
        }
        return x67Var.getButtonsGlassColorProvider();
    }

    @Override // c4a
    public final void finish() {
        Point point = pl.q;
        if (point.x > point.y) {
            ((b7c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override // inc
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ki8 ki8Var = secretMediaViewer.E;
        if (ki8Var != null) {
            long U = ki8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override // l39
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                return new y0a(y0a.d, (Context) ((su5) obj).a, "com.google.android.datatransport.events");
            default:
                return new tha((uqa) ((k39) obj).get());
        }
    }

    @Override // m5a
    public final CharSequence getContentDescription() {
        cwb cwbVar = (cwb) this.b;
        return String.valueOf(Math.round((cwbVar.b.getProgress() * (cwbVar.e - r0)) + cwbVar.d));
    }

    @Override // inc
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ki8 ki8Var = secretMediaViewer.E;
        if (ki8Var != null) {
            ki8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
        }
    }

    @Override // ved
    public final void h1(Bundle bundle) {
        igd igdVar = (igd) this.b;
        ReentrantLock reentrantLock = igdVar.o;
        reentrantLock.lock();
        try {
            igdVar.m = su2.f;
            igdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // de8
    public final void i(ArrayList arrayList) {
        rn2 rn2Var = (rn2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            jea jeaVar = (jea) arrayList.get(0);
            if (jeaVar.c != null) {
                rn2Var.f = new File(ze4.A(4), Utilities.b.nextInt() + ".jpg");
                Point d1 = pl.d1();
                Bitmap H = kr5.H(jeaVar.c, null, (float) d1.x, (float) d1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) rn2Var.f));
                ((w3d) rn2Var.e).b((File) rn2Var.f, H, true);
            }
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    @Override // m5a
    public final int i0() {
        cwb cwbVar = (cwb) this.b;
        return cwbVar.e - cwbVar.d;
    }

    public final epc j(Class cls) {
        String str;
        String a;
        zj2 a2 = hf9.a(cls);
        du9 du9Var = (du9) this.b;
        Map map = zj2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = i4e.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = i4e.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return du9Var.s(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        zf6.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // s9
    public final void k(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        r9 r9Var = (r9) obj;
        Intent intent = r9Var.b;
        int i = r9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            wtd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", rt7.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = wtd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            wtd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            wtd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public void l() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public final boolean m() {
        wed wedVar = ((jed) this.b).d;
        return wedVar != null && wedVar.g();
    }

    @Override // zl0
    public final int m0() {
        zl0 e = e();
        zl0 f = f();
        int m0 = e != null ? e.m0() : 0;
        if (f != null) {
            return mo2.f(((wsa) this.b).a, f.m0(), m0);
        }
        return m0;
    }

    @Override // m5a
    public final void n(boolean z, float f) {
        cwb cwbVar = (cwb) this.b;
        cwbVar.r.D0(Math.round(((cwbVar.e - r0) * f) + cwbVar.d));
    }

    @Override // zl0
    public final float n1() {
        zl0 e = e();
        zl0 f = f();
        float n1 = e != null ? e.n1() : 0.0f;
        return f != null ? pl.T1(f.n1(), n1, ((wsa) this.b).a) : n1;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        yqd yqdVar = (yqd) this.b;
        yqdVar.getClass();
        ui6 ui6Var = yqd.i;
        Log.w(ui6Var.a, ui6Var.d("Fail to store SessionState", new Object[0]), exc);
        yqdVar.b(100);
    }

    @Override // zmc
    public final void onStateChanged(boolean z, int i) {
        oc9 oc9Var = (oc9) this.b;
        if (z && oc9Var.n.S() >= 0) {
            oc9Var.x = true;
        }
        zl8 zl8Var = oc9Var.f;
        l79 l79Var = oc9Var.y;
        zl8Var.a(z, true);
        pl.r(l79Var);
        if (z) {
            pl.f3(l79Var, 16L);
        }
    }

    @Override // zmc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public void p() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new dd(view, (byte) 7));
        }
    }

    @Override // zl0
    public final int q1() {
        zl0 e = e();
        zl0 f = f();
        int q1 = e != null ? e.q1() : 0;
        if (f != null) {
            return mo2.f(((wsa) this.b).a, f.q1(), q1);
        }
        return q1;
    }

    @Override // wq6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // zl0
    public final int t1() {
        zl0 e = e();
        zl0 f = f();
        int t1 = e != null ? e.t1() : 0;
        if (f != null) {
            return mo2.f(((wsa) this.b).a, f.t1(), t1);
        }
        return t1;
    }

    @Override // c4a
    public final void v(float f) {
        Point point = pl.q;
        if (point.x > point.y) {
            ((b7c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override // ved
    public final void w(su2 su2Var) {
        igd igdVar = (igd) this.b;
        ReentrantLock reentrantLock = igdVar.o;
        reentrantLock.lock();
        try {
            igdVar.m = su2Var;
            igdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // zl0
    public final int w0() {
        wsa wsaVar = (wsa) this.b;
        zl0 e = e();
        int w0 = (e == null || !wsaVar.d.g()) ? 0 : e.w0();
        zl0 f = f();
        if (f != null) {
            return mo2.f(wsaVar.a, f.w0(), w0);
        }
        return w0;
    }

    @Override // zl0
    public final float x0() {
        wsa wsaVar = (wsa) this.b;
        zl0 e = e();
        zl0 f = f();
        float x0 = e != null ? e.x0() : -1.0f;
        float x02 = f != null ? f.x0() : x0;
        return (x02 < 0.0f || x0 < 0.0f) ? wsaVar.a < 0.5f ? x02 : x0 : pl.T1(x02, x0, wsaVar.a);
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        ((nn9) this.b).w0(i, i2, z);
    }

    @Override // zmc
    public final void onRenderedFirstFrame() {
    }

    @Override // wq6
    public final void c() {
    }

    @Override // wq6
    public final void flush() {
    }

    @Override // vka
    public final void o() {
    }

    @Override // wq6
    public final void shutdown() {
    }

    @Override // wq6
    public final void start() {
    }

    @Override // m5a
    public final void x() {
    }

    public /* synthetic */ mc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mc9() {
        this.a = (byte) 17;
        this.b = new SparseArray();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mc9(ipc ipcVar, hpc hpcVar) {
        this(ipcVar, hpcVar, z33.b);
        this.a = (byte) 19;
        ipcVar.getClass();
    }

    @Override // zmc
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override // zmc
    public final void onSeekFinished(ck ckVar) {
    }

    @Override // zmc
    public final void onSeekStarted(ck ckVar) {
    }

    @Override // zmc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public /* synthetic */ mc9(sd4 sd4Var, o49 o49Var) {
        this.a = (byte) 25;
        this.b = o49Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mc9(ls4 ls4Var) {
        this(ls4Var.f(), ls4Var.c(), ls4Var.d());
        this.a = (byte) 19;
        ls4Var.getClass();
    }

    @Override // l38
    public final float get() {
        return ((sab) this.b).G;
    }

    @Override // zmc
    public final void onError(bnc bncVar, Exception exc) {
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override // zmc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
