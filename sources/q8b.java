// default package

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class q8b implements cua, doa, yob, v8a, id2, f9, ojf, vh8, s0g, t7g, c8g, pj9, ifg, ye6, OnCompleteListener, cka {
    public final /* synthetic */ byte a;
    public Object b;

    public q8b() {
        this.a = (byte) 2;
        this.b = new yji((byte) 18);
    }

    @Override // id2
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override // cka
    public final /* synthetic */ void B(aja ajaVar) {
        ((zxh) this.b).h = (df1) ajaVar;
    }

    @Override // id2
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        toe toeVar = (toe) this.b;
        vib vibVar = toeVar.I;
        if (toeVar.a()) {
            toeVar.H = 2;
            nm.r(vibVar);
            nm.i3(vibVar, 5000L);
        }
    }

    @Override // cka
    public final void C(aja ajaVar, boolean z) {
        zxh.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        zxh zxhVar = (zxh) this.b;
        zxhVar.h = (df1) ajaVar;
        zxhVar.c();
        ryh.h(zxhVar.g);
        s9i b = zxhVar.c.b(zxhVar.g);
        g9i m = h9i.m(b.d());
        m.c();
        h9i.p((h9i) m.b, z);
        b.c();
        u9i.p((u9i) b.b, (h9i) m.a());
        zxhVar.a.a((u9i) b.a(), ex7.D3);
        zxh.b(zxhVar);
        zxhVar.e();
    }

    @Override // id2
    public final boolean C0(long j) {
        return false;
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void D(aja ajaVar, int i) {
        zxh zxhVar = (zxh) this.b;
        zxhVar.h = (df1) ajaVar;
        zxh.a(zxhVar, i);
    }

    @Override // cua
    public final float E0() {
        int h;
        switch (this.a) {
            case 0:
                h = di0.h(((l9b) this.b).f0);
                break;
            default:
                h = di0.h(((wfe) this.b).f0);
                break;
        }
        return h50.d(9.66f, h, 0);
    }

    @Override // id2
    public final boolean E1() {
        return false;
    }

    @Override // doa
    public final void G() {
        ((StickersActivity) this.b).m0();
    }

    @Override // id2
    public final void H(pd2 pd2Var, int i, float f, float f2, boolean z) {
        toe toeVar = (toe) this.b;
        vib vibVar = toeVar.I;
        if (toeVar.a()) {
            toeVar.H = 0;
            pd2Var.invalidate();
            nm.r(vibVar);
            nm.i3(vibVar, 5000L);
        }
    }

    @Override // c8g
    public final void I(int i) {
        wu2 wu2Var;
        q9g q9gVar = (q9g) this.b;
        ReentrantLock reentrantLock = q9gVar.o;
        reentrantLock.lock();
        try {
            if (q9gVar.n || (wu2Var = q9gVar.m) == null || !wu2Var.d()) {
                q9gVar.n = false;
                q9gVar.b.I(i);
                q9gVar.m = null;
                q9gVar.l = null;
            } else {
                q9gVar.n = true;
                q9gVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // cua
    public final int I0() {
        switch (this.a) {
            case 0:
                return ((l9b) this.b).g0;
            default:
                return ((wfe) this.b).g0;
        }
    }

    @Override // id2
    public final boolean J() {
        return false;
    }

    @Override // id2
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override // id2
    public final boolean L() {
        return false;
    }

    @Override // id2
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override // id2
    public final int N() {
        return 0;
    }

    @Override // id2
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override // id2
    public final hw1 R() {
        return null;
    }

    @Override // id2
    public final go8 R1() {
        return null;
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void T(aja ajaVar, int i) {
        zxh zxhVar = (zxh) this.b;
        zxhVar.h = (df1) ajaVar;
        zxh.a(zxhVar, i);
    }

    @Override // id2
    public final boolean T1(long j) {
        return false;
    }

    @Override // s0g
    public final String[] U() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // id2
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    @Override // c8g
    public final void V(Bundle bundle) {
        q9g q9gVar = (q9g) this.b;
        ReentrantLock reentrantLock = q9gVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = q9gVar.k;
            if (bundle2 == null) {
                q9gVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            q9gVar.l = wu2.f;
            q9gVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // id2
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override // id2
    public final boolean X() {
        return false;
    }

    @Override // id2
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override // id2
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override // ojf
    public final void Z(ArrayList arrayList) {
        ijf ijfVar = ((qjf) this.b).P;
        if (ijfVar == null) {
            return;
        }
        ijfVar.a(arrayList);
    }

    @Override // id2
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override // ojf
    public final void a(float f) {
        qjf qjfVar = (qjf) this.b;
        View[] viewArr = qjfVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                qjfVar.G();
                qjfVar.h.put(qjfVar.f[1], viewArr[1]);
                qjfVar.removeView(viewArr[1]);
                qjfVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            qjfVar.A(qjfVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (qjfVar.H) {
            qjfVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            qjfVar.F(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            qjfVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            qjfVar.F(viewArr[0], r0.getMeasuredWidth() * f);
        }
        qjfVar.x(false);
    }

    @Override // id2
    public final boolean a0() {
        return ((toe) this.b).a();
    }

    @Override // id2
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 15:
                gc8 gc8Var = (gc8) this.b;
                acg acgVar = (acg) obj;
                Bundle B = acgVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                qbg qbgVar = new qbg((TaskCompletionSource) obj2, b);
                try {
                    qii qiiVar = (qii) acgVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = ang.a;
                    obtain.writeInt(1);
                    gc8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(qbgVar);
                    try {
                        qiiVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    qbgVar.R(Status.h, null);
                    return;
                }
            case 17:
                el6 el6Var = (el6) this.b;
                u8i u8iVar = (u8i) ((qtg) obj).k();
                hqg hqgVar = new hqg((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = u8iVar.R();
                int i2 = rmg.a;
                R.writeInt(1);
                el6Var.writeToParcel(R, 0);
                rmg.c(R, hqgVar);
                R.writeString(null);
                u8iVar.V(R, 63);
                return;
            case 20:
                xxh xxhVar = new xxh((TaskCompletionSource) obj2, b);
                qdg qdgVar = (qdg) ((zai) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = qdgVar.R();
                jmg.d(R2, xxhVar);
                R2.writeStringArray(strArr);
                qdgVar.W(R2, 5);
                return;
            default:
                hw5 hw5Var = (hw5) this.b;
                nsh nshVar = new nsh((TaskCompletionSource) obj2, b2);
                n4h n4hVar = (n4h) ((t5i) obj).k();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i3 = ymg.a;
                obtain2.writeStrongBinder(nshVar);
                obtain2.writeInt(1);
                hw5Var.writeToParcel(obtain2, 0);
                n4hVar.a(obtain2, 1);
                return;
        }
    }

    @Override // ojf
    public final void b(int i, boolean z) {
        qjf qjfVar = (qjf) this.b;
        qjfVar.H = z;
        qjfVar.d = i;
        qjfVar.K(1);
        qjfVar.z(i, z);
        View[] viewArr = qjfVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                qjfVar.F(view2, measuredWidth);
            } else {
                qjfVar.F(view2, -measuredWidth);
            }
        }
    }

    @Override // id2
    public final boolean c() {
        switch (this.a) {
            case 5:
                return ((toe) this.b).a();
            default:
                qjf qjfVar = (qjf) this.b;
                return (qjfVar.y || qjfVar.L) ? false : true;
        }
    }

    @Override // s0g
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) f01.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // t7g
    public final void d() {
        v7g v7gVar = (v7g) this.b;
        ReentrantLock reentrantLock = v7gVar.a;
        reentrantLock.lock();
        try {
            v7gVar.m = new n7g(v7gVar, v7gVar.j, v7gVar.k, v7gVar.d, v7gVar.l, reentrantLock, v7gVar.c);
            v7gVar.m.q0();
            v7gVar.b.signalAll();
        } finally {
            v7gVar.a.unlock();
        }
    }

    @Override // t7g
    public final ji0 e(ji0 ji0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // ojf
    public final void f() {
        ((qjf) this.b).r();
    }

    @Override // v8a
    public final int f0() {
        return 0;
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void g(aja ajaVar, int i) {
        zxh zxhVar = (zxh) this.b;
        zxhVar.h = (df1) ajaVar;
        zxh.a(zxhVar, i);
    }

    @Override // id2
    public final boolean g2(int i) {
        return false;
    }

    @Override // v8a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // s0g
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) f01.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // c8g
    public final void h(wu2 wu2Var) {
        q9g q9gVar = (q9g) this.b;
        ReentrantLock reentrantLock = q9gVar.o;
        reentrantLock.lock();
        try {
            q9gVar.l = wu2Var;
            q9gVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // id2
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    @Override // id2
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // ifg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0(String str, long j, int i, w2g w2gVar, long j2, long j3) {
        int i2;
        Iterator it;
        mjg mjgVar = (mjg) this.b;
        try {
            i2 = i;
            try {
                mjgVar.a(new vig(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                zl6 zl6Var = sj9.k;
                Log.e(zl6Var.a, zl6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = mjgVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = mjgVar.q.i.iterator();
        while (it.hasNext()) {
            ((rj9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // id2
    public final boolean j() {
        return true;
    }

    @Override // cka
    public final void k(aja ajaVar) {
        zl6 zl6Var = zxh.j;
        zl6Var.b("onSessionStarting", new Object[0]);
        zxh zxhVar = (zxh) this.b;
        zxhVar.h = (df1) ajaVar;
        if (zxhVar.g != null) {
            Log.w(zl6Var.a, zl6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        zxhVar.d();
        y5i y5iVar = zxhVar.c;
        h2i h2iVar = zxhVar.g;
        s9i b = y5iVar.b(h2iVar);
        if (h2iVar.j == 1) {
            g9i m = h9i.m(b.d());
            m.c();
            h9i.r((h9i) m.b, 17);
            b.e((h9i) m.a());
        }
        zxhVar.a.a((u9i) b.a(), ex7.x3);
    }

    @Override // t7g
    public final boolean k0() {
        return true;
    }

    @Override // id2
    public final zje k2() {
        return null;
    }

    @Override // ojf
    public final boolean l(int i) {
        ijf ijfVar = ((qjf) this.b).P;
        if (ijfVar == null) {
            return false;
        }
        return ijfVar.c(i);
    }

    @Override // vh8
    public final void m(ArrayList arrayList) {
        vn2 vn2Var = (vn2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            nha nhaVar = (nha) arrayList.get(0);
            if (nhaVar.c != null) {
                vn2Var.f = new File(pg4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = nm.f1();
                Bitmap H = zt5.H(nhaVar.c, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) vn2Var.f));
                ((fxf) vn2Var.e).b((File) vn2Var.f, H, true);
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    @Override // doa
    public final boolean m0() {
        ((StickersActivity) this.b).m0();
        return true;
    }

    @Override // id2
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // cka
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0(aja ajaVar, String str) {
        h2i h2iVar;
        zl6 zl6Var = zxh.j;
        boolean z = false;
        zl6Var.b("onSessionResuming with sessionId = %s", str);
        zxh zxhVar = (zxh) this.b;
        zxhVar.h = (df1) ajaVar;
        SharedPreferences sharedPreferences = zxhVar.f;
        boolean g = zxhVar.g(str);
        scg scgVar = zxhVar.b;
        if (g) {
            zl6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            ryh.h(zxhVar.g);
        } else {
            if (sharedPreferences == null) {
                zl6 zl6Var2 = h2i.k;
            } else {
                h2iVar = new h2i(scgVar);
                h2iVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    h2iVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        h2iVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            h2iVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                h2iVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    h2iVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    h2iVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    h2iVar.h = sharedPreferences.getString("device_model_name", "");
                                    h2iVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    zxhVar.g = h2iVar;
                                    if (zxhVar.g(str)) {
                                        zl6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        h2i h2iVar2 = new h2i(scgVar);
                                        h2i.l++;
                                        zxhVar.g = h2iVar2;
                                        df1 df1Var = zxhVar.h;
                                        if (df1Var != null && df1Var.g.f) {
                                            z = true;
                                        }
                                        h2iVar2.i = z;
                                        zl6 zl6Var3 = ze1.l;
                                        ryh.e("Must be called from the main thread.");
                                        ze1 ze1Var = ze1.n;
                                        ryh.h(ze1Var);
                                        ryh.e("Must be called from the main thread.");
                                        h2iVar2.b = ze1Var.e.a;
                                        h2i h2iVar3 = zxhVar.g;
                                        ryh.h(h2iVar3);
                                        h2iVar3.f = str;
                                    } else {
                                        zl6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        ryh.h(zxhVar.g);
                                        h2i.l = zxhVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            h2iVar = null;
            zxhVar.g = h2iVar;
            if (zxhVar.g(str)) {
            }
        }
        ryh.h(zxhVar.g);
        s9i b = zxhVar.c.b(zxhVar.g);
        g9i m = h9i.m(b.d());
        m.c();
        h9i.r((h9i) m.b, 10);
        b.e((h9i) m.a());
        g9i m2 = h9i.m(b.d());
        m2.c();
        h9i.p((h9i) m2.b, true);
        b.c();
        u9i.p((u9i) b.b, (h9i) m2.a());
        zxhVar.a.a((u9i) b.a(), ex7.C3);
    }

    @Override // id2
    public final boolean n1() {
        return false;
    }

    @Override // v8a
    public final void o(boolean z, float f) {
        ooe ooeVar = (ooe) this.b;
        ooeVar.q1 = f;
        ooeVar.y1();
    }

    @Override // cka
    public final void o0(aja ajaVar, String str) {
        zxh.j.b("onSessionStarted with sessionId = %s", str);
        zxh zxhVar = (zxh) this.b;
        zxhVar.h = (df1) ajaVar;
        zxhVar.c();
        h2i h2iVar = zxhVar.g;
        h2iVar.f = str;
        zxhVar.a.a((u9i) zxhVar.c.b(h2iVar).a(), ex7.y3);
        zxh.b(zxhVar);
        zxhVar.e();
    }

    @Override // id2
    public final /* synthetic */ boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 19:
                ((CountDownLatch) this.b).countDown();
                break;
            default:
                df1.h((df1) ((xbg) this.b).c, "joinApplication", task);
                break;
        }
    }

    @Override // id2
    public final boolean p1(pd2 pd2Var, int i) {
        return i == ((toe) this.b).H;
    }

    @Override // ye6
    public final void q(Object obj) {
        xe6 xe6Var;
        cz czVar = ((esg) this.b).b;
        synchronized (czVar) {
            czVar.b = false;
            xe6Var = ((ze6) czVar.c).b;
        }
        if (xe6Var != null) {
            ((if4) czVar.d).c(xe6Var, 2441);
        }
    }

    @Override // t7g
    public final void q0() {
        v7g v7gVar = (v7g) this.b;
        Iterator it = ((ut) v7gVar.f.values()).iterator();
        while (it.hasNext()) {
            ((q75) it.next()).c();
        }
        v7gVar.o.J = Collections.EMPTY_SET;
    }

    @Override // cka
    public final void s(aja ajaVar, int i) {
        zxh.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        zxh zxhVar = (zxh) this.b;
        zxhVar.h = (df1) ajaVar;
        zxhVar.c();
        ryh.h(zxhVar.g);
        zxhVar.a.a(zxhVar.c.a(zxhVar.g, i), ex7.B3);
        zxh.b(zxhVar);
        zxhVar.e.removeCallbacks(zxhVar.d);
    }

    @Override // vh8
    public final void t0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((vn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // ifg
    public final void v(String str, long j, long j2, long j3) {
        mjg mjgVar = (mjg) this.b;
        try {
            mjgVar.a(new vig(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            zl6 zl6Var = sj9.k;
            Log.e(zl6Var.a, zl6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = mjgVar.q.i.iterator();
        while (it.hasNext()) {
            ((rj9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override // id2
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // id2
    public final String w(long j) {
        return null;
    }

    @Override // cua
    public final void x(boolean z) {
        switch (this.a) {
            case 0:
                l9b l9bVar = (l9b) this.b;
                fo0 fo0Var = l9bVar.c0;
                if (fo0Var != null) {
                    fo0Var.a(z, true);
                }
                y85 y85Var = l9bVar.s;
                if (y85Var != null) {
                    y85Var.invalidate();
                    break;
                }
                break;
            default:
                wfe wfeVar = (wfe) this.b;
                fo0 fo0Var2 = wfeVar.c0;
                if (fo0Var2 != null) {
                    fo0Var2.a(z, true);
                }
                y85 y85Var2 = wfeVar.s;
                if (y85Var2 != null) {
                    y85Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // id2
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override // id2
    public final void x1(pd2 pd2Var, int i) {
        toe toeVar = (toe) this.b;
        vib vibVar = toeVar.I;
        if (toeVar.a()) {
            toeVar.H = 2;
            pd2Var.invalidate();
            nm.r(vibVar);
            nm.i3(vibVar, 5000L);
        }
    }

    @Override // id2
    public final int y0() {
        return 0;
    }

    @Override // id2
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    public /* synthetic */ q8b(if4 if4Var, String[] strArr) {
        this.a = (byte) 20;
        this.b = strArr;
    }

    public /* synthetic */ q8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ q8b(byte b) {
        this.a = b;
    }

    @Override // id2
    public final void J1() {
    }

    @Override // id2
    public final void b1() {
    }

    @Override // id2
    public final void d2() {
    }

    @Override // id2
    public final void i2() {
    }

    @Override // id2
    public final void n() {
    }

    @Override // id2
    public final void s0() {
    }

    @Override // id2
    public final void t() {
    }

    @Override // v8a
    public final void y() {
    }

    @Override // ojf
    public final void z0() {
    }

    @Override // id2
    public final void A(pd2 pd2Var) {
    }

    @Override // id2
    public final void D1(pd2 pd2Var) {
    }

    @Override // id2
    public final void F(pd2 pd2Var) {
    }

    @Override // id2
    public final void H0(pd2 pd2Var) {
    }

    @Override // t7g
    public final void M(int i) {
    }

    @Override // id2
    public final void O(pd2 pd2Var) {
    }

    @Override // id2
    public final void P1(pd2 pd2Var) {
    }

    @Override // id2
    public final void Q(pd2 pd2Var) {
    }

    @Override // id2
    public final void Q1(pd2 pd2Var) {
    }

    @Override // id2
    public final void S(dc7 dc7Var) {
    }

    @Override // id2
    public final void S0(pd2 pd2Var) {
    }

    @Override // id2
    public final void V1(pd2 pd2Var) {
    }

    @Override // id2
    public final void W(int i) {
    }

    @Override // id2
    public final void Y0(pd2 pd2Var) {
    }

    @Override // id2
    public final void c0(dc7 dc7Var) {
    }

    @Override // id2
    public final void c1(pd2 pd2Var) {
    }

    @Override // id2
    public final void d0(String str) {
    }

    @Override // id2
    public final void e1(pd2 pd2Var) {
    }

    @Override // id2
    public final void e2(pd2 pd2Var) {
    }

    @Override // id2
    public final void f1(pd2 pd2Var) {
    }

    @Override // id2
    public final void g0(pd2 pd2Var) {
    }

    @Override // t7g
    public final void i(Bundle bundle) {
    }

    @Override // id2
    public final void k1(pd2 pd2Var) {
    }

    @Override // id2
    public final void l2(pd2 pd2Var) {
    }

    @Override // id2
    public final void p(pd2 pd2Var) {
    }

    @Override // id2
    public final void t1(zb7 zb7Var) {
    }

    @Override // id2
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override // id2
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // id2
    public final void S1(String str, String str2) {
    }

    @Override // id2
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // id2
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override // id2
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // id2
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override // id2
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override // id2
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override // id2
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // id2
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // id2
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override // id2
    public final void T0(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void b2(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void j1(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override // t7g
    public final void p0(wu2 wu2Var, mp mpVar, boolean z) {
    }

    @Override // id2
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void z(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override // id2
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
    }

    @Override // id2
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // id2
    public final void r0(pd2 pd2Var, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // id2
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // id2
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
    }
}
