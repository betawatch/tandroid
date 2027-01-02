// default package

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.Scroller;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class abb implements ky9, zv4, d37, qrf, ia8, f8g, ffg, ofg, ma9, smg, h96, OnCompleteListener, h9a {
    public final /* synthetic */ byte a;
    public Object b;

    public abb() {
        this.a = (byte) 3;
        this.b = new SparseArray();
    }

    @Override // ky9
    public final int G0() {
        return ((ove) this.b).b;
    }

    @Override // h9a
    public final void J0(g8a g8aVar, boolean z) {
        g5i.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        g5i g5iVar = (g5i) this.b;
        g5iVar.h = (ie1) g8aVar;
        g5iVar.c();
        c7i.h(g5iVar.g);
        ygi b = g5iVar.c.b(g5iVar.g);
        mgi m = ngi.m(b.d());
        m.c();
        ngi.p((ngi) m.b, z);
        b.c();
        ahi.p((ahi) b.b, (ngi) m.a());
        g5iVar.a.a((ahi) b.a(), jq7.D3);
        g5i.b(g5iVar);
        g5iVar.e();
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void R0(g8a g8aVar, int i) {
        g5i g5iVar = (g5i) this.b;
        g5iVar.h = (ie1) g8aVar;
        g5i.a(g5iVar, i);
    }

    @Override // h9a
    public final void S(g8a g8aVar, int i) {
        g5i.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        g5i g5iVar = (g5i) this.b;
        g5iVar.h = (ie1) g8aVar;
        g5iVar.c();
        c7i.h(g5iVar.g);
        g5iVar.a.a(g5iVar.c.a(g5iVar.g, i), jq7.B3);
        g5i.b(g5iVar);
        g5iVar.e.removeCallbacks(g5iVar.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // h9a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X1(g8a g8aVar, String str) {
        q9i q9iVar;
        dg6 dg6Var = g5i.j;
        boolean z = false;
        dg6Var.b("onSessionResuming with sessionId = %s", str);
        g5i g5iVar = (g5i) this.b;
        g5iVar.h = (ie1) g8aVar;
        SharedPreferences sharedPreferences = g5iVar.f;
        boolean g = g5iVar.g(str);
        bkg bkgVar = g5iVar.b;
        if (g) {
            dg6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            c7i.h(g5iVar.g);
        } else {
            if (sharedPreferences == null) {
                dg6 dg6Var2 = q9i.k;
            } else {
                q9iVar = new q9i(bkgVar);
                q9iVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    q9iVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        q9iVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            q9iVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                q9iVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    q9iVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    q9iVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    q9iVar.h = sharedPreferences.getString("device_model_name", "");
                                    q9iVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    g5iVar.g = q9iVar;
                                    if (g5iVar.g(str)) {
                                        dg6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        q9i q9iVar2 = new q9i(bkgVar);
                                        q9i.l++;
                                        g5iVar.g = q9iVar2;
                                        ie1 ie1Var = g5iVar.h;
                                        if (ie1Var != null && ie1Var.g.f) {
                                            z = true;
                                        }
                                        q9iVar2.i = z;
                                        dg6 dg6Var3 = ee1.l;
                                        c7i.e("Must be called from the main thread.");
                                        ee1 ee1Var = ee1.n;
                                        c7i.h(ee1Var);
                                        c7i.e("Must be called from the main thread.");
                                        q9iVar2.b = ee1Var.e.a;
                                        q9i q9iVar3 = g5iVar.g;
                                        c7i.h(q9iVar3);
                                        q9iVar3.f = str;
                                    } else {
                                        dg6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        c7i.h(g5iVar.g);
                                        q9i.l = g5iVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            q9iVar = null;
            g5iVar.g = q9iVar;
            if (g5iVar.g(str)) {
            }
        }
        c7i.h(g5iVar.g);
        ygi b = g5iVar.c.b(g5iVar.g);
        mgi m = ngi.m(b.d());
        m.c();
        ngi.r((ngi) m.b, 10);
        b.e((ngi) m.a());
        mgi m2 = ngi.m(b.d());
        m2.c();
        ngi.p((ngi) m2.b, true);
        b.c();
        ahi.p((ahi) b.b, (ngi) m2.a());
        g5iVar.a.a((ahi) b.a(), jq7.C3);
    }

    @Override // ffg
    public final void a() {
        hfg hfgVar = (hfg) this.b;
        ReentrantLock reentrantLock = hfgVar.a;
        reentrantLock.lock();
        try {
            hfgVar.m = new zeg(hfgVar, hfgVar.j, hfgVar.k, hfgVar.d, hfgVar.l, reentrantLock, hfgVar.c);
            hfgVar.m.y();
            hfgVar.b.signalAll();
        } finally {
            hfgVar.a.unlock();
        }
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 13:
                b58 b58Var = (b58) this.b;
                jjg jjgVar = (jjg) obj;
                Bundle B = jjgVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                ajg ajgVar = new ajg((TaskCompletionSource) obj2, b);
                try {
                    upi upiVar = (upi) jjgVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = iug.a;
                    obtain.writeInt(1);
                    b58Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(ajgVar);
                    try {
                        upiVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    ajgVar.R(Status.h, null);
                    return;
                }
            case 15:
                if6 if6Var = (if6) this.b;
                agi agiVar = (agi) ((x0h) obj).k();
                oxg oxgVar = new oxg((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = agiVar.R();
                int i2 = ztg.a;
                R.writeInt(1);
                if6Var.writeToParcel(R, 0);
                ztg.c(R, oxgVar);
                R.writeString(null);
                agiVar.V(R, 63);
                return;
            case 18:
                e5i e5iVar = new e5i((TaskCompletionSource) obj2, (byte) 0);
                zkg zkgVar = (zkg) ((gii) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = zkgVar.R();
                rtg.d(R2, e5iVar);
                R2.writeStringArray(strArr);
                zkgVar.W(R2, 5);
                return;
            default:
                zq5 zq5Var = (zq5) this.b;
                uzh uzhVar = new uzh((TaskCompletionSource) obj2, b2);
                ubh ubhVar = (ubh) ((bdi) obj).k();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i3 = gug.a;
                obtain2.writeStrongBinder(uzhVar);
                obtain2.writeInt(1);
                zq5Var.writeToParcel(obtain2, 0);
                ubhVar.a(obtain2, 1);
                return;
        }
    }

    @Override // ffg
    public final ci0 b(ci0 ci0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // qrf
    public final boolean c() {
        srf srfVar = (srf) this.b;
        return (srfVar.y || srfVar.L) ? false : true;
    }

    @Override // f8g
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) pz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // qrf
    public final void e(float f) {
        srf srfVar = (srf) this.b;
        View[] viewArr = srfVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                srfVar.G();
                srfVar.h.put(srfVar.f[1], viewArr[1]);
                srfVar.removeView(viewArr[1]);
                srfVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            srfVar.A(srfVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (srfVar.H) {
            srfVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            srfVar.F(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            srfVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            srfVar.F(viewArr[0], r0.getMeasuredWidth() * f);
        }
        srfVar.x(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // smg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(String str, long j, int i, rhf rhfVar, long j2, long j3) {
        int i2;
        Iterator it;
        wqg wqgVar = (wqg) this.b;
        try {
            i2 = i;
            try {
                wqgVar.a(new fqg(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                dg6 dg6Var = pa9.k;
                Log.e(dg6Var.a, dg6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = wqgVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = wqgVar.q.i.iterator();
        while (it.hasNext()) {
            ((oa9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // qrf
    public final void g(int i, boolean z) {
        srf srfVar = (srf) this.b;
        srfVar.H = z;
        srfVar.d = i;
        srfVar.K(1);
        srfVar.z(i, z);
        View[] viewArr = srfVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                srfVar.F(view2, measuredWidth);
            } else {
                srfVar.F(view2, -measuredWidth);
            }
        }
    }

    @Override // ky9
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((ove) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // f8g
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) pz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // ia8
    public final void h(ArrayList arrayList) {
        ll2 ll2Var = (ll2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            t6a t6aVar = (t6a) arrayList.get(0);
            if (t6aVar.c != null) {
                ll2Var.f = new File(sc4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = pm.f1();
                Bitmap H = uo5.H(t6aVar.c, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) ll2Var.f));
                ((w4g) ll2Var.e).g((File) ll2Var.f, H, true);
            }
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    @Override // h9a
    public final void h2(g8a g8aVar, String str) {
        g5i.j.b("onSessionStarted with sessionId = %s", str);
        g5i g5iVar = (g5i) this.b;
        g5iVar.h = (ie1) g8aVar;
        g5iVar.c();
        q9i q9iVar = g5iVar.g;
        q9iVar.f = str;
        g5iVar.a.a((ahi) g5iVar.c.b(q9iVar).a(), jq7.y3);
        g5i.b(g5iVar);
        g5iVar.e();
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void i(g8a g8aVar, int i) {
        g5i g5iVar = (g5i) this.b;
        g5iVar.h = (ie1) g8aVar;
        g5i.a(g5iVar, i);
    }

    @Override // d37
    public final boolean j(f37 f37Var, MenuItem menuItem) {
        return false;
    }

    @Override // ofg
    public final void k(ks2 ks2Var) {
        ahg ahgVar = (ahg) this.b;
        ReentrantLock reentrantLock = ahgVar.o;
        reentrantLock.lock();
        try {
            ahgVar.l = ks2Var;
            ahgVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ia8
    public final void k0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((ll2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // h96
    public final void l(Object obj) {
        g96 g96Var;
        xy xyVar = ((mzg) this.b).b;
        synchronized (xyVar) {
            xyVar.b = false;
            g96Var = ((i96) xyVar.c).b;
        }
        if (g96Var != null) {
            ((mb4) xyVar.d).c(g96Var, 2441);
        }
    }

    @Override // smg
    public final void m(String str, long j, long j2, long j3) {
        wqg wqgVar = (wqg) this.b;
        try {
            wqgVar.a(new fqg(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            dg6 dg6Var = pa9.k;
            Log.e(dg6Var.a, dg6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = wqgVar.q.i.iterator();
        while (it.hasNext()) {
            ((oa9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // ky9
    public final void n(boolean z, float f) {
        ((ove) this.b).e.L0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // qrf
    public final void o() {
        ((srf) this.b).q();
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void o1(g8a g8aVar, int i) {
        g5i g5iVar = (g5i) this.b;
        g5iVar.h = (ie1) g8aVar;
        g5i.a(g5iVar, i);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 17:
                ((CountDownLatch) this.b).countDown();
                break;
            default:
                ie1.h((ie1) ((gjg) this.b).c, "joinApplication", task);
                break;
        }
    }

    @Override // zv4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((oxe) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // zv4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        oxe oxeVar = (oxe) this.b;
        Scroller scroller = oxeVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        oxeVar.c.fling((int) oxeVar.c2, 0, Math.round(-f), Math.round(f2), 0, (int) oxeVar.b2, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        oxeVar.C0.postInvalidate();
        return true;
    }

    @Override // zv4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        oxe oxeVar = (oxe) this.b;
        Scroller scroller = oxeVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        oxeVar.c2 = Utilities.i(oxeVar.c2 + f, oxeVar.b2, 0.0f);
        oxeVar.f1();
        oxeVar.C0.invalidate();
        return true;
    }

    @Override // zv4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // ofg
    public final void p(int i) {
        ks2 ks2Var;
        ahg ahgVar = (ahg) this.b;
        ReentrantLock reentrantLock = ahgVar.o;
        reentrantLock.lock();
        try {
            if (ahgVar.n || (ks2Var = ahgVar.m) == null || !ks2Var.d()) {
                ahgVar.n = false;
                ahgVar.b.p(i);
                ahgVar.m = null;
                ahgVar.l = null;
            } else {
                ahgVar.n = true;
                ahgVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // qrf
    public final boolean r(int i) {
        krf krfVar = ((srf) this.b).P;
        if (krfVar == null) {
            return false;
        }
        return krfVar.c(i);
    }

    @Override // h9a
    public final /* synthetic */ void r0(g8a g8aVar) {
        ((g5i) this.b).h = (ie1) g8aVar;
    }

    @Override // ofg
    public final void s(Bundle bundle) {
        ahg ahgVar = (ahg) this.b;
        ReentrantLock reentrantLock = ahgVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = ahgVar.k;
            if (bundle2 == null) {
                ahgVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            ahgVar.l = ks2.f;
            ahgVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ffg
    public final boolean t() {
        return true;
    }

    @Override // qrf
    public final void u(ArrayList arrayList) {
        krf krfVar = ((srf) this.b).P;
        if (krfVar == null) {
            return;
        }
        krfVar.a(arrayList);
    }

    @Override // f8g
    public final String[] w() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // h9a
    public final void x(g8a g8aVar) {
        dg6 dg6Var = g5i.j;
        dg6Var.b("onSessionStarting", new Object[0]);
        g5i g5iVar = (g5i) this.b;
        g5iVar.h = (ie1) g8aVar;
        if (g5iVar.g != null) {
            Log.w(dg6Var.a, dg6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        g5iVar.d();
        gdi gdiVar = g5iVar.c;
        q9i q9iVar = g5iVar.g;
        ygi b = gdiVar.b(q9iVar);
        if (q9iVar.j == 1) {
            mgi m = ngi.m(b.d());
            m.c();
            ngi.r((ngi) m.b, 17);
            b.e((ngi) m.a());
        }
        g5iVar.a.a((ahi) b.a(), jq7.x3);
    }

    @Override // ffg
    public final void y() {
        hfg hfgVar = (hfg) this.b;
        Iterator it = ((vt) hfgVar.f.values()).iterator();
        while (it.hasNext()) {
            ((a35) it.next()).c();
        }
        hfgVar.o.J = Collections.EMPTY_SET;
    }

    @Override // d37
    public final void z(f37 f37Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.N;
        if (e9Var == null || !e9Var.j()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.d0.c).iterator();
            while (it.hasNext()) {
                ((nq4) it.next()).a.t();
            }
        }
    }

    public /* synthetic */ abb(mb4 mb4Var, String[] strArr) {
        this.a = (byte) 18;
        this.b = strArr;
    }

    public /* synthetic */ abb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ abb(byte b) {
        this.a = b;
    }

    @Override // zv4
    public final void B() {
    }

    @Override // qrf
    public final void C() {
    }

    @Override // ky9
    public final void M() {
    }

    @Override // ffg
    public final void d(Bundle bundle) {
    }

    @Override // zv4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // ffg
    public final void q(int i) {
    }

    @Override // ffg
    public final void v(ks2 ks2Var, op opVar, boolean z) {
    }
}
