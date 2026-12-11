// default package

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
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
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class uj9 implements ak, at5, u49, aoc, t49, cqa, jm0, vla, o48, gs6, k6a, y4a, gf8, mh9, nfd, OnFailureListener, rd6, t9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public uj9(zpc zpcVar, ypc ypcVar, k43 k43Var) {
        this.a = (byte) 17;
        zpcVar.getClass();
        ypcVar.getClass();
        k43Var.getClass();
        this.b = new op9(zpcVar, ypcVar, k43Var);
    }

    @Override // cqa
    public final void B() {
        ((era) this.b).J.a(-1);
    }

    @Override // vla
    public final boolean C() {
        e41 k = ((d3b) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override // cqa
    public final c8 E(String str) {
        xta xtaVar = ((era) this.b).J;
        return xtaVar.d(0, 0, null, str, true, true, xtaVar.n0);
    }

    @Override // gf8
    public final void F() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((ao2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // jm0
    public final int F0() {
        zta ztaVar = (zta) this.b;
        jm0 e = e();
        int F0 = (e == null || !ztaVar.d.g()) ? 0 : e.F0();
        jm0 j = j();
        if (j != null) {
            return vo2.f(ztaVar.a, j.F0(), F0);
        }
        return F0;
    }

    @Override // jm0
    public final int F1() {
        jm0 e = e();
        jm0 j = j();
        int F1 = e != null ? e.F1() : 0;
        if (j != null) {
            return vo2.f(((zta) this.b).a, j.F1(), F1);
        }
        return F1;
    }

    @Override // jm0
    public final float H0() {
        zta ztaVar = (zta) this.b;
        jm0 e = e();
        jm0 j = j();
        float H0 = e != null ? e.H0() : -1.0f;
        float H02 = j != null ? j.H0() : H0;
        return (H02 < 0.0f || H0 < 0.0f) ? ztaVar.a < 0.5f ? H02 : H0 : am.U1(H02, H0, ztaVar.a);
    }

    @Override // jm0
    public final float J0() {
        zta ztaVar = (zta) this.b;
        jm0 e = e();
        jm0 j = j();
        float J0 = e != null ? e.J0() : -1.0f;
        float J02 = j != null ? j.J0() : J0;
        return (J02 < 0.0f || J0 < 0.0f) ? ztaVar.a < 0.5f ? J02 : J0 : am.U1(J02, J0, ztaVar.a);
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
        ((cs9) this.b).u0(true);
    }

    @Override // o48
    public final void O(float f) {
        ((sbb) this.b).setOutlineWidth(f);
    }

    @Override // cqa
    public final c8 T(int i, Runnable runnable, String str, boolean z, boolean z2) {
        era eraVar = (era) this.b;
        c8 e = eraVar.J.e(0, i, str);
        if (z) {
            int i2 = jwb.p7;
            e.d(eraVar.e0(i2), eraVar.e0(i2));
        }
        e.setOnClickListener(new ly2(this, z2, runnable));
        return e;
    }

    @Override // jm0
    public final int U() {
        zta ztaVar = (zta) this.b;
        jm0 e = e();
        int U = (e == null || !ztaVar.d.g()) ? 0 : e.U();
        jm0 j = j();
        if (j != null) {
            return vo2.f(ztaVar.a, j.U(), U);
        }
        return U;
    }

    @Override // gs6
    public final void a(int i, n63 n63Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, n63Var.i, j, i2);
    }

    @Override // mh9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 21:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                ngd ngdVar = (ngd) ((dfd) obj).k();
                Parcel c = ngdVar.c();
                tfd.b(c, (cfd) obj3);
                try {
                    ngdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 23:
                kce kceVar = new kce((TaskCompletionSource) obj2, (byte) 0);
                dqf dqfVar = (dqf) ((dlf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(dqfVar.b);
                int i = dud.a;
                obtain.writeStrongBinder(kceVar);
                obtain.writeInt(1);
                ((w59) obj3).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    dqfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 27:
                dx5 dx5Var = new dx5((TaskCompletionSource) obj2, (byte) 0);
                yo5 yo5Var = (yo5) ((or5) obj).k();
                hp hpVar = new hp(new bs2(-1, -1, 0, true), false);
                hpVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = gud.a;
                obtain3.writeStrongBinder(dx5Var);
                gud.b(obtain3, (g33) obj3);
                gud.b(obtain3, hpVar);
                ((wo5) yo5Var).a(obtain3, 6);
                return;
            default:
                p5f p5fVar = new p5f((TaskCompletionSource) obj2, (byte) 2);
                eld eldVar = (eld) ((sif) obj).k();
                Parcel R = eldVar.R();
                ztd.d(R, p5fVar);
                R.writeStringArray((String[]) obj3);
                eldVar.W(R, 7);
                return;
        }
    }

    @Override // gs6
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // jm0
    public final int b2() {
        v77 v77Var;
        zta ztaVar = (zta) this.b;
        jm0 e = e();
        int b2 = e != null ? e.b2() : 0;
        return (ztaVar.a >= 1.0f || (v77Var = ztaVar.d) == null) ? b2 : vo2.f(ztaVar.a, v77Var.getButtonsGlassBackgroundColor(), b2);
    }

    @Override // rd6
    public final void c(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        bp5 bp5Var = ((u55) obj).a;
        List list = locationResult.a;
        int size = list.size();
        bp5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    public final jm0 e() {
        v77 v77Var = ((zta) this.b).d;
        if (v77Var != null) {
            return v77Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // nfd
    public final void e1(Bundle bundle) {
        zgd zgdVar = (zgd) this.b;
        ReentrantLock reentrantLock = zgdVar.o;
        reentrantLock.lock();
        try {
            zgdVar.m = av2.f;
            zgdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // aoc
    public final void f(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        oj8 oj8Var = secretMediaViewer.E;
        if (oj8Var != null) {
            long U = oj8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override // y4a
    public final void finish() {
        Point point = am.q;
        if (point.x > point.y) {
            ((v7c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override // aoc
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        oj8 oj8Var = secretMediaViewer.E;
        if (oj8Var != null) {
            oj8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
        }
    }

    @Override // u49
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                return new v1a(v1a.d, (Context) ((w64) obj).b, "com.google.android.datatransport.events");
            default:
                return new sia((wra) ((t49) obj).get());
        }
    }

    @Override // k6a
    public final CharSequence getContentDescription() {
        axb axbVar = (axb) this.b;
        return String.valueOf(Math.round((axbVar.b.getProgress() * (axbVar.e - r0)) + axbVar.d));
    }

    @Override // y4a
    public final void h(float f) {
        Point point = am.q;
        if (point.x > point.y) {
            ((v7c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override // k6a
    public final int h0() {
        axb axbVar = (axb) this.b;
        return axbVar.e - axbVar.d;
    }

    @Override // gf8
    public final void i(ArrayList arrayList) {
        ao2 ao2Var = (ao2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            hfa hfaVar = (hfa) arrayList.get(0);
            if (hfaVar.c != null) {
                ao2Var.f = new File(gf4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = am.e1();
                Bitmap H = us5.H(hfaVar.c, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) ao2Var.f));
                ((o4d) ao2Var.e).b((File) ao2Var.f, H, true);
            }
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    public final jm0 j() {
        v77 v77Var;
        zta ztaVar = (zta) this.b;
        if (ztaVar.a >= 1.0f || (v77Var = ztaVar.d) == null) {
            return null;
        }
        return v77Var.getButtonsGlassColorProvider();
    }

    public final vpc k(Class cls) {
        String str;
        String a;
        ik2 a2 = mg9.a(cls);
        op9 op9Var = (op9) this.b;
        Map map = ik2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = z4e.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = z4e.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return op9Var.r(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        ih6.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public void l() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // k6a
    public final void m(boolean z, float f) {
        axb axbVar = (axb) this.b;
        axbVar.r.E0(Math.round(((axbVar.e - r0) * f) + axbVar.d));
    }

    @Override // t9
    public final void n(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        s9 s9Var = (s9) obj;
        Intent intent = s9Var.b;
        int i = s9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            nud.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", ru7.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = nud.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            nud.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            nud.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public final boolean o() {
        ofd ofdVar = ((bfd) this.b).d;
        return ofdVar != null && ofdVar.g();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        prd prdVar = (prd) this.b;
        prdVar.getClass();
        dk6 dk6Var = prd.i;
        Log.w(dk6Var.a, dk6Var.d("Fail to store SessionState", new Object[0]), exc);
        prdVar.b(100);
    }

    @Override // y4a
    public final void p(xh3 xh3Var) {
        z7c z7cVar = ((v7c) this.b).w0;
        HashSet hashSet = z7c.s1;
        z7cVar.R0(xh3Var);
    }

    public void q() {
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
            view.post(new fd(view, (byte) 6));
        }
    }

    public final void r(int i, Object obj, kaf kafVar) {
        ywe yweVar = (ywe) this.b;
        dre dreVar = (dre) obj;
        yweVar.c(i, 2);
        int c = dreVar.c();
        if (c == -1) {
            c = kafVar.zzb(dreVar);
            dreVar.b(c);
        }
        yweVar.g(c);
        kafVar.d(dreVar, yweVar.a);
    }

    @Override // jm0
    public final float r1() {
        jm0 e = e();
        jm0 j = j();
        float r1 = e != null ? e.r1() : 0.0f;
        return j != null ? am.U1(j.r1(), r1, ((zta) this.b).a) : r1;
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        ((ko9) this.b).x0(i, i2, z);
    }

    @Override // jm0
    public final int s1() {
        jm0 e = e();
        jm0 j = j();
        int s1 = e != null ? e.s1() : 0;
        if (j != null) {
            return vo2.f(((zta) this.b).a, j.s1(), s1);
        }
        return s1;
    }

    @Override // gs6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    public final void t(int i, fwe fweVar) {
        ywe yweVar = (ywe) this.b;
        yweVar.c(i, 2);
        yweVar.g(fweVar.i());
        yweVar.k(fweVar.b, fweVar.m(), fweVar.i());
    }

    @Override // jm0
    public final int t0() {
        jm0 e = e();
        jm0 j = j();
        int t0 = e != null ? e.t0() : 0;
        if (j != null) {
            return vo2.f(((zta) this.b).a, j.t0(), t0);
        }
        return t0;
    }

    public final void u(int i, Object obj, kaf kafVar) {
        ywe yweVar = (ywe) this.b;
        yweVar.c(i, 3);
        kafVar.d((dre) obj, yweVar.a);
        yweVar.c(i, 4);
    }

    @Override // nfd
    public final void v(av2 av2Var) {
        zgd zgdVar = (zgd) this.b;
        ReentrantLock reentrantLock = zgdVar.o;
        reentrantLock.lock();
        try {
            zgdVar.m = av2Var;
            zgdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // nfd
    public final void z0(int i) {
        zgd zgdVar = (zgd) this.b;
        ReentrantLock reentrantLock = zgdVar.o;
        reentrantLock.lock();
        try {
            if (zgdVar.n) {
                zgdVar.n = false;
                zgdVar.b.z0(i);
                zgdVar.m = null;
                zgdVar.l = null;
            } else {
                zgdVar.n = true;
                zgdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // gs6
    public final void d() {
    }

    @Override // gs6
    public final void flush() {
    }

    @Override // gs6
    public final void shutdown() {
    }

    @Override // gs6
    public final void start() {
    }

    @Override // k6a
    public final void w() {
    }

    @Override // vla
    public final void y() {
    }

    public /* synthetic */ uj9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public uj9(ywe yweVar) {
        this.a = (byte) 29;
        Charset charset = t1f.a;
        this.b = yweVar;
        yweVar.a = this;
    }

    public uj9() {
        this.a = (byte) 15;
        this.b = new SparseArray();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public uj9(zpc zpcVar, ypc ypcVar) {
        this(zpcVar, ypcVar, i43.b);
        this.a = (byte) 17;
        zpcVar.getClass();
    }

    public /* synthetic */ uj9(k55 k55Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public uj9(rs4 rs4Var) {
        this(rs4Var.f(), rs4Var.c(), rs4Var.d());
        this.a = (byte) 17;
        rs4Var.getClass();
    }

    @Override // o48
    public final float get() {
        return ((sbb) this.b).G;
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
