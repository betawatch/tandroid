// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ina implements e45, xq5, OnCompleteListener, qm2, ac2, h9, srf, zc8, l8g, jfg, sfg, fe9, xmg, kb6, uda {
    public final /* synthetic */ byte a;
    public Object b;

    public ina(Context context) {
        boolean isEmpty;
        this.a = (byte) 4;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                G0();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // ac2
    public final boolean B0(long j) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // xmg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(String str, long j, int i, shf shfVar, long j2, long j3) {
        int i2;
        Iterator it;
        drg drgVar = (drg) this.b;
        try {
            i2 = i;
            try {
                drgVar.a(new lqg(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                ii6 ii6Var = ie9.k;
                Log.e(ii6Var.a, ii6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = drgVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = drgVar.q.i.iterator();
        while (it.hasNext()) {
            ((he9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // jfg
    public final void C0() {
        lfg lfgVar = (lfg) this.b;
        Iterator it = ((vt) lfgVar.f.values()).iterator();
        while (it.hasNext()) {
            ((w45) it.next()).c();
        }
        lfgVar.o.J = Collections.EMPTY_SET;
    }

    @Override // uda
    public final void E(tca tcaVar, boolean z) {
        n5i.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5iVar.c();
        z6i.h(n5iVar.g);
        ehi b = n5iVar.c.b(n5iVar.g);
        sgi m = tgi.m(b.d());
        m.c();
        tgi.p((tgi) m.b, z);
        b.c();
        ghi.p((ghi) b.b, (tgi) m.a());
        n5iVar.a.a((ghi) b.a(), ws7.D3);
        n5i.b(n5iVar);
        n5iVar.e();
    }

    @Override // xmg
    public final void F(String str, long j, long j2, long j3) {
        drg drgVar = (drg) this.b;
        try {
            drgVar.a(new lqg(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ii6 ii6Var = ie9.k;
            Log.e(ii6Var.a, ii6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = drgVar.q.i.iterator();
        while (it.hasNext()) {
            ((he9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // ac2
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override // ac2
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
        pxe pxeVar = (pxe) this.b;
        ocb ocbVar = pxeVar.I;
        if (pxeVar.a()) {
            pxeVar.H = 0;
            hc2Var.invalidate();
            pm.r(ocbVar);
            pm.i3(ocbVar, 5000L);
        }
    }

    public final synchronized void G0() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // ac2
    public final boolean H() {
        return false;
    }

    @Override // ac2
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override // ac2
    public final boolean K() {
        return false;
    }

    @Override // e45
    public final void L(int i, int i2, float f, float f2, Matrix matrix) {
        vk7 vk7Var = (vk7) this.b;
        if (!(vk7Var.t != null)) {
            vk7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = vk7Var.getIntrinsicWidth();
        float intrinsicHeight = vk7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((vk7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // ac2
    public final mj8 L1() {
        return null;
    }

    @Override // ac2
    public final int M() {
        return 0;
    }

    @Override // ac2
    public final boolean N1(long j) {
        return false;
    }

    @Override // ac2
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override // srf
    public final boolean Q(int i) {
        mrf mrfVar = ((urf) this.b).P;
        if (mrfVar == null) {
            return false;
        }
        return mrfVar.c(i);
    }

    @Override // ac2
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override // ac2
    public final fv1 R() {
        return null;
    }

    @Override // ac2
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override // ac2
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        a79 x;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (x = imageReceiver.x()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        x.J(0, false, false);
        pm.h3(new sy4(x, b));
        zArr[0] = true;
    }

    @Override // ac2
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override // ac2
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override // uda
    public final /* bridge */ /* synthetic */ void V(tca tcaVar, int i) {
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5i.a(n5iVar, i);
    }

    @Override // ac2
    public final boolean X() {
        return false;
    }

    @Override // ac2
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override // sfg
    public final void Z(int i) {
        gt2 gt2Var;
        fhg fhgVar = (fhg) this.b;
        ReentrantLock reentrantLock = fhgVar.o;
        reentrantLock.lock();
        try {
            if (fhgVar.n || (gt2Var = fhgVar.m) == null || !gt2Var.d()) {
                fhgVar.n = false;
                fhgVar.b.Z(i);
                fhgVar.m = null;
                fhgVar.l = null;
            } else {
                fhgVar.n = true;
                fhgVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // srf
    public final void a(float f) {
        urf urfVar = (urf) this.b;
        View[] viewArr = urfVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                urfVar.E();
                urfVar.h.put(urfVar.f[1], viewArr[1]);
                urfVar.removeView(viewArr[1]);
                urfVar.D(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            urfVar.y(urfVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (urfVar.H) {
            urfVar.D(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            urfVar.D(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            urfVar.D(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            urfVar.D(viewArr[0], r0.getMeasuredWidth() * f);
        }
        urfVar.v(false);
    }

    @Override // fe9
    public final void accept(Object obj, Object obj2) {
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 17:
                q78 q78Var = (q78) this.b;
                pjg pjgVar = (pjg) obj;
                Bundle B = pjgVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                gjg gjgVar = new gjg((TaskCompletionSource) obj2, b);
                try {
                    bqi bqiVar = (bqi) pjgVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = pug.a;
                    obtain.writeInt(1);
                    q78Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(gjgVar);
                    try {
                        bqiVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    gjgVar.R(Status.h, null);
                    return;
                }
            case 19:
                nh6 nh6Var = (nh6) this.b;
                hgi hgiVar = (hgi) ((e1h) obj).k();
                vxg vxgVar = new vxg((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = hgiVar.R();
                int i2 = gug.a;
                R.writeInt(1);
                nh6Var.writeToParcel(R, 0);
                gug.c(R, vxgVar);
                R.writeString(null);
                hgiVar.V(R, 63);
                return;
            case 22:
                l5i l5iVar = new l5i((TaskCompletionSource) obj2, b);
                flg flgVar = (flg) ((mii) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = flgVar.R();
                ytg.d(R2, l5iVar);
                R2.writeStringArray(strArr);
                flgVar.W(R2, 5);
                return;
            default:
                xs5 xs5Var = (xs5) this.b;
                b0i b0iVar = new b0i((TaskCompletionSource) obj2, b2);
                bch bchVar = (bch) ((hdi) obj).k();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i3 = nug.a;
                obtain2.writeStrongBinder(b0iVar);
                obtain2.writeInt(1);
                xs5Var.writeToParcel(obtain2, 0);
                bchVar.a(obtain2, 1);
                return;
        }
    }

    @Override // srf
    public final void b(int i, boolean z) {
        urf urfVar = (urf) this.b;
        urfVar.H = z;
        urfVar.d = i;
        urfVar.J(1);
        urfVar.x(i, z);
        View[] viewArr = urfVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                urfVar.D(view2, measuredWidth);
            } else {
                urfVar.D(view2, -measuredWidth);
            }
        }
    }

    @Override // ac2
    public final boolean b0() {
        return ((pxe) this.b).a();
    }

    @Override // ac2
    public final boolean c() {
        switch (this.a) {
            case 7:
                return ((pxe) this.b).a();
            default:
                urf urfVar = (urf) this.b;
                return (urfVar.y || urfVar.L) ? false : true;
        }
    }

    @Override // l8g
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) uz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // jfg
    public final void d() {
        lfg lfgVar = (lfg) this.b;
        ReentrantLock reentrantLock = lfgVar.a;
        reentrantLock.lock();
        try {
            lfgVar.m = new dfg(lfgVar, lfgVar.j, lfgVar.k, lfgVar.d, lfgVar.l, reentrantLock, lfgVar.c);
            lfgVar.m.C0();
            lfgVar.b.signalAll();
        } finally {
            lfgVar.a.unlock();
        }
    }

    @Override // ac2
    public final boolean d2(int i) {
        return false;
    }

    @Override // jfg
    public final di0 e(di0 di0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // qm2
    public final void f(boolean z) {
        int i;
        int i2;
        kxe kxeVar = (kxe) this.b;
        yue yueVar = kxeVar.w;
        if (!z) {
            sk.T(kxeVar, 1, null, null);
            return;
        }
        if (yueVar.r == null) {
            kxeVar.finishFragment();
            i2 = ((e) kxeVar).currentAccount;
            gg7.w1(i2).O4(yueVar.b, yueVar);
            ws7.e().k(ws7.B4, yueVar.b, yueVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) kxeVar).currentAccount;
        sb.append(gg7.w1(i).S2);
        sb.append("/addtheme/");
        sb.append(yueVar.r.slug);
        String sb2 = sb.toString();
        kxeVar.showDialog(new bia(kxeVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // qm2
    public final void g() {
        kxe kxeVar = (kxe) this.b;
        if (kxeVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kxeVar.getParentActivity());
            String M0 = rf6.M0(2131751407, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131751408, null);
            alertDialog$Builder.j(rf6.M0(2131751521, null), new i9b((Object) this, (byte) 8));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            kxeVar.showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, kxeVar.a);
            }
        }
    }

    @Override // uda
    public final /* bridge */ /* synthetic */ void g0(tca tcaVar, int i) {
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5i.a(n5iVar, i);
    }

    @Override // ac2
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override // l8g
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) uz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // uda
    public final /* bridge */ /* synthetic */ void h(tca tcaVar, int i) {
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5i.a(n5iVar, i);
    }

    @Override // qm2
    public final int h0(int i) {
        yue yueVar;
        kxe kxeVar = (kxe) this.b;
        if (kxeVar.n != 3) {
            return 0;
        }
        zue zueVar = kxeVar.j0;
        if (zueVar.W && i == 0 && (yueVar = (yue) zueVar.e0.get(ave.n)) != null) {
            return yueVar.e;
        }
        return 0;
    }

    @Override // ac2
    public final boolean h1() {
        return false;
    }

    @Override // ac2, tl1
    public final boolean i() {
        return true;
    }

    @Override // ac2
    public final /* synthetic */ boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override // sfg
    public final void j(gt2 gt2Var) {
        fhg fhgVar = (fhg) this.b;
        ReentrantLock reentrantLock = fhgVar.o;
        reentrantLock.lock();
        try {
            fhgVar.l = gt2Var;
            fhgVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ac2
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean j1(hc2 hc2Var, int i) {
        return i == ((pxe) this.b).H;
    }

    @Override // ac2
    public final bte j2() {
        return null;
    }

    @Override // zc8
    public final void l(ArrayList arrayList) {
        hm2 hm2Var = (hm2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            gba gbaVar = (gba) arrayList.get(0);
            if (gbaVar.c != null) {
                hm2Var.f = new File(le4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = pm.f1();
                Bitmap H = sq5.H(gbaVar.c, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) hm2Var.f));
                ((y4g) hm2Var.e).h((File) hm2Var.f, H, true);
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override // l8g
    public final String[] l0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // kb6
    public final void n(Object obj) {
        jb6 jb6Var;
        yy yyVar = ((tzg) this.b).b;
        synchronized (yyVar) {
            yyVar.b = false;
            jb6Var = ((lb6) yyVar.c).b;
        }
        if (jb6Var != null) {
            ((fd4) yyVar.d).c(jb6Var, 2441);
        }
    }

    @Override // srf
    public final void n0(ArrayList arrayList) {
        mrf mrfVar = ((urf) this.b).P;
        if (mrfVar == null) {
            return;
        }
        mrfVar.a(arrayList);
    }

    @Override // jfg
    public final boolean o0() {
        return true;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 5:
                xb1 xb1Var = (xb1) this.b;
                Exception exception = task.getException();
                if (exception != null) {
                    xb1Var.resumeWith(new oi9(exception));
                    break;
                } else if (!task.isCanceled()) {
                    xb1Var.resumeWith(task.getResult());
                    break;
                } else {
                    xb1Var.m(null);
                    break;
                }
            case 21:
                ((CountDownLatch) this.b).countDown();
                break;
            default:
                oe1.h((oe1) ((mjg) this.b).c, "joinApplication", task);
                break;
        }
    }

    @Override // srf
    public final void p() {
        ((urf) this.b).p();
    }

    @Override // sfg
    public final void p0(Bundle bundle) {
        fhg fhgVar = (fhg) this.b;
        ReentrantLock reentrantLock = fhgVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = fhgVar.k;
            if (bundle2 == null) {
                fhgVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            fhgVar.l = gt2.f;
            fhgVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ac2
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override // ac2
    public final void q1(hc2 hc2Var, int i) {
        pxe pxeVar = (pxe) this.b;
        ocb ocbVar = pxeVar.I;
        if (pxeVar.a()) {
            pxeVar.H = 2;
            hc2Var.invalidate();
            pm.r(ocbVar);
            pm.i3(ocbVar, 5000L);
        }
    }

    @Override // uda
    public final void r(tca tcaVar) {
        ii6 ii6Var = n5i.j;
        ii6Var.b("onSessionStarting", new Object[0]);
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        if (n5iVar.g != null) {
            Log.w(ii6Var.a, ii6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        n5iVar.d();
        mdi mdiVar = n5iVar.c;
        w9i w9iVar = n5iVar.g;
        ehi b = mdiVar.b(w9iVar);
        if (w9iVar.j == 1) {
            sgi m = tgi.m(b.d());
            m.c();
            tgi.r((tgi) m.b, 17);
            b.e((tgi) m.a());
        }
        n5iVar.a.a((ghi) b.a(), ws7.x3);
    }

    @Override // ac2
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override // ac2
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override // ac2
    public final String u(long j) {
        return null;
    }

    @Override // ac2
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        pxe pxeVar = (pxe) this.b;
        ocb ocbVar = pxeVar.I;
        if (pxeVar.a()) {
            pxeVar.H = 2;
            pm.r(ocbVar);
            pm.i3(ocbVar, 5000L);
        }
    }

    @Override // qm2
    public final void v(int i, int i2, boolean z) {
        kxe kxeVar = (kxe) this.b;
        if (kxeVar.b == 2) {
            kxeVar.n1(i, i2, true);
            return;
        }
        Runnable runnable = kxeVar.d0;
        yue yueVar = kxeVar.w;
        if (i2 != -1) {
            int i3 = kxeVar.c0;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            kxeVar.b0 = i;
            kxeVar.c0 = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (kxeVar.e0) {
                    return;
                }
                kxeVar.e0 = true;
                kxeVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = kxeVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = kxeVar.N;
            if (j != 0) {
                yueVar.j = j;
            } else {
                yueVar.j = 0L;
            }
            long j2 = kxeVar.O;
            if (j2 != 0) {
                yueVar.k = j2;
            } else {
                yueVar.k = 0L;
            }
            long j3 = kxeVar.P;
            if (j3 != 0) {
                yueVar.l = j3;
            } else {
                yueVar.l = 0L;
            }
            long j4 = kxeVar.Q;
            if (j4 != 0) {
                yueVar.m = j4;
            } else {
                yueVar.m = 0L;
            }
            yueVar.n = kxeVar.T;
            if (i4 == 2) {
                int C0 = ave.C0(ave.ye);
                int C02 = ave.C0(ave.ze);
                int C03 = ave.C0(ave.Ae);
                int C04 = ave.C0(ave.Be);
                int i5 = (int) yueVar.k;
                int i6 = (int) yueVar.l;
                int i7 = (int) yueVar.m;
                int i8 = (int) yueVar.j;
                q qVar = kxeVar.a0;
                if (i7 != 0) {
                    C04 = i7;
                }
                qVar.e(C04, 3);
                q qVar2 = kxeVar.a0;
                if (i6 != 0) {
                    C03 = i6;
                }
                qVar2.e(C03, 2);
                q qVar3 = kxeVar.a0;
                if (i5 != 0) {
                    C02 = i5;
                }
                qVar3.e(C02, 1);
                q qVar4 = kxeVar.a0;
                if (i8 != 0) {
                    C0 = i8;
                }
                qVar4.e(C0, 0);
            }
        }
        int i9 = kxeVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = kxeVar.I;
            if (i10 != 0) {
                yueVar.e = i10;
            } else {
                yueVar.e = 0;
            }
            int i11 = kxeVar.J;
            if (i11 != 0) {
                yueVar.f = i11;
            } else {
                yueVar.f = 0;
            }
            int i12 = kxeVar.K;
            if (i12 != 0) {
                yueVar.g = i12;
            } else {
                yueVar.g = 0;
            }
            int i13 = kxeVar.L;
            if (i13 != 0) {
                yueVar.h = i13;
            } else {
                yueVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                kxeVar.a0.e(i13, 3);
                kxeVar.a0.e(yueVar.g, 2);
                kxeVar.a0.e(yueVar.f, 1);
                q qVar5 = kxeVar.a0;
                int i14 = yueVar.e;
                if (i14 == 0) {
                    i14 = yueVar.c;
                }
                qVar5.e(i14, 0);
            }
        }
        ave.s1(false, false);
        kxeVar.z0.n1();
    }

    @Override // ac2
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override // uda
    public final void x(tca tcaVar, int i) {
        n5i.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5iVar.c();
        z6i.h(n5iVar.g);
        n5iVar.a.a(n5iVar.c.a(n5iVar.g, i), ws7.B3);
        n5i.b(n5iVar);
        n5iVar.e.removeCallbacks(n5iVar.d);
    }

    @Override // ac2
    public final int x0() {
        return 0;
    }

    @Override // uda
    public final /* synthetic */ void y(tca tcaVar) {
        ((n5i) this.b).h = (oe1) tcaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // uda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(tca tcaVar, String str) {
        w9i w9iVar;
        ii6 ii6Var = n5i.j;
        boolean z = false;
        ii6Var.b("onSessionResuming with sessionId = %s", str);
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        SharedPreferences sharedPreferences = n5iVar.f;
        boolean g = n5iVar.g(str);
        hkg hkgVar = n5iVar.b;
        if (g) {
            ii6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            z6i.h(n5iVar.g);
        } else {
            if (sharedPreferences == null) {
                ii6 ii6Var2 = w9i.k;
            } else {
                w9iVar = new w9i(hkgVar);
                w9iVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    w9iVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        w9iVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            w9iVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                w9iVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    w9iVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    w9iVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    w9iVar.h = sharedPreferences.getString("device_model_name", "");
                                    w9iVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    n5iVar.g = w9iVar;
                                    if (n5iVar.g(str)) {
                                        ii6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        w9i w9iVar2 = new w9i(hkgVar);
                                        w9i.l++;
                                        n5iVar.g = w9iVar2;
                                        oe1 oe1Var = n5iVar.h;
                                        if (oe1Var != null && oe1Var.g.f) {
                                            z = true;
                                        }
                                        w9iVar2.i = z;
                                        ii6 ii6Var3 = ke1.l;
                                        z6i.e("Must be called from the main thread.");
                                        ke1 ke1Var = ke1.n;
                                        z6i.h(ke1Var);
                                        z6i.e("Must be called from the main thread.");
                                        w9iVar2.b = ke1Var.e.a;
                                        w9i w9iVar3 = n5iVar.g;
                                        z6i.h(w9iVar3);
                                        w9iVar3.f = str;
                                    } else {
                                        ii6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        z6i.h(n5iVar.g);
                                        w9i.l = n5iVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            w9iVar = null;
            n5iVar.g = w9iVar;
            if (n5iVar.g(str)) {
            }
        }
        z6i.h(n5iVar.g);
        ehi b = n5iVar.c.b(n5iVar.g);
        sgi m = tgi.m(b.d());
        m.c();
        tgi.r((tgi) m.b, 10);
        b.e((tgi) m.a());
        sgi m2 = tgi.m(b.d());
        m2.c();
        tgi.p((tgi) m2.b, true);
        b.c();
        ghi.p((ghi) b.b, (tgi) m2.a());
        n5iVar.a.a((ghi) b.a(), ws7.C3);
    }

    @Override // ac2
    public final boolean y1() {
        return false;
    }

    @Override // e45
    public final long z() {
        return ((vk7) this.b).i0;
    }

    @Override // uda
    public final void z0(tca tcaVar, String str) {
        n5i.j.b("onSessionStarted with sessionId = %s", str);
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5iVar.c();
        w9i w9iVar = n5iVar.g;
        w9iVar.f = str;
        n5iVar.a.a((ghi) n5iVar.c.b(w9iVar).a(), ws7.y3);
        n5i.b(n5iVar);
        n5iVar.e();
    }

    @Override // zc8
    public final void z1() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((hm2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // srf
    public final void D0() {
    }

    @Override // ac2
    public final void E1() {
    }

    @Override // ac2
    public final void W0() {
    }

    @Override // ac2
    public final void Z1() {
    }

    @Override // ac2
    public final void i2() {
    }

    @Override // ac2
    public final void m() {
    }

    @Override // ac2
    public final void s() {
    }

    @Override // ac2
    public final void s0() {
    }

    @Override // ac2
    public final void A(hc2 hc2Var) {
    }

    @Override // ac2
    public final void D(hc2 hc2Var) {
    }

    @Override // ac2
    public final void F0(hc2 hc2Var) {
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // ac2
    public final void J1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void K1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void S(z77 z77Var) {
    }

    @Override // ac2
    public final void U0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void W(int i) {
    }

    @Override // ac2
    public final void X0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Y0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Z0(hc2 hc2Var) {
    }

    @Override // jfg
    public final void a0(int i) {
    }

    @Override // ac2
    public final void a2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void d0(z77 z77Var) {
    }

    @Override // ac2
    public final void e0(String str) {
    }

    @Override // ac2
    public final void e1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void i0(hc2 hc2Var) {
    }

    @Override // jfg
    public final void k(Bundle bundle) {
    }

    @Override // ac2
    public final void k2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void n1(w77 w77Var) {
    }

    @Override // ac2
    public final void q(hc2 hc2Var) {
    }

    @Override // ac2
    public final void w1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override // ac2
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void M1(String str, String str2) {
    }

    @Override // ac2
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ac2
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }

    @Override // ac2
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override // ac2
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override // jfg
    public final void A0(gt2 gt2Var, op opVar, boolean z) {
    }

    @Override // ac2
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // ac2
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override // ac2
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // ac2
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void X1(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override // ac2
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void w(hc2 hc2Var, float f, float f2) {
    }

    public /* synthetic */ ina(fd4 fd4Var, String[] strArr) {
        this.a = (byte) 22;
        this.b = strArr;
    }

    public /* synthetic */ ina(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ina(View view) {
        this.a = (byte) 2;
        if (Build.VERSION.SDK_INT >= 30) {
            gra graVar = new gra(view, (byte) 28);
            graVar.c = view;
            this.b = graVar;
            return;
        }
        this.b = new g88(view, (byte) 28);
    }

    public /* synthetic */ ina(byte b) {
        this.a = b;
    }

    @Override // ac2
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override // ac2
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
    }

    @Override // ac2
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override // ac2
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
    }

    @Override // ac2
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // ac2
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }

    @Override // ac2
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
    }
}
