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
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class dk9 implements bk, bt5, f59, koc, e59, iqa, im0, cma, a58, hs6, q6a, g5a, pf8, vh9, ufd, OnFailureListener, sd6, t9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public dk9(byte b) {
        this.a = b;
        switch (b) {
            case 27:
                this.b = new HashMap();
                break;
            default:
                this.b = new SparseArray();
                break;
        }
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        ((so9) this.b).w0(i, i2, z);
    }

    @Override // ufd
    public final void A0(int i) {
        hhd hhdVar = (hhd) this.b;
        ReentrantLock reentrantLock = hhdVar.o;
        reentrantLock.lock();
        try {
            if (hhdVar.n) {
                hhdVar.n = false;
                hhdVar.b.A0(i);
                hhdVar.m = null;
                hhdVar.l = null;
            } else {
                hhdVar.n = true;
                hhdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // im0
    public final int C0() {
        gua guaVar = (gua) this.b;
        im0 e = e();
        int C0 = (e == null || !guaVar.d.g()) ? 0 : e.C0();
        im0 j = j();
        if (j != null) {
            return vo2.f(guaVar.a, j.C0(), C0);
        }
        return C0;
    }

    @Override // im0
    public final int E1() {
        im0 e = e();
        im0 j = j();
        int E1 = e != null ? e.E1() : 0;
        if (j != null) {
            return vo2.f(((gua) this.b).a, j.E1(), E1);
        }
        return E1;
    }

    @Override // cma
    public final boolean F() {
        e41 k = ((h3b) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override // im0
    public final float G0() {
        gua guaVar = (gua) this.b;
        im0 e = e();
        im0 j = j();
        float G0 = e != null ? e.G0() : -1.0f;
        float G02 = j != null ? j.G0() : G0;
        return (G02 < 0.0f || G0 < 0.0f) ? guaVar.a < 0.5f ? G02 : G0 : bm.U1(G02, G0, guaVar.a);
    }

    @Override // iqa
    public final void H() {
        ((kra) this.b).J.a(-1);
    }

    @Override // im0
    public final float I0() {
        gua guaVar = (gua) this.b;
        im0 e = e();
        im0 j = j();
        float I0 = e != null ? e.I0() : -1.0f;
        float I02 = j != null ? j.I0() : I0;
        return (I02 < 0.0f || I0 < 0.0f) ? guaVar.a < 0.5f ? I02 : I0 : bm.U1(I02, I0, guaVar.a);
    }

    @Override // iqa
    public final c8 J(String str) {
        eua euaVar = ((kra) this.b).J;
        return euaVar.d(0, 0, null, str, true, true, euaVar.n0);
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
        ((js9) this.b).u0(true);
    }

    @Override // pf8
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((ao2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // a58
    public final void Q(float f) {
        ((wbb) this.b).setOutlineWidth(f);
    }

    @Override // im0
    public final int U() {
        gua guaVar = (gua) this.b;
        im0 e = e();
        int U = (e == null || !guaVar.d.g()) ? 0 : e.U();
        im0 j = j();
        if (j != null) {
            return vo2.f(guaVar.a, j.U(), U);
        }
        return U;
    }

    @Override // iqa
    public final c8 Y(int i, Runnable runnable, String str, boolean z, boolean z2) {
        kra kraVar = (kra) this.b;
        c8 e = kraVar.J.e(0, i, str);
        if (z) {
            int i2 = nwb.p7;
            e.d(kraVar.e0(i2), kraVar.e0(i2));
        }
        e.setOnClickListener(new oy2(this, z2, runnable));
        return e;
    }

    @Override // im0
    public final int Z1() {
        h87 h87Var;
        gua guaVar = (gua) this.b;
        im0 e = e();
        int Z1 = e != null ? e.Z1() : 0;
        return (guaVar.a >= 1.0f || (h87Var = guaVar.d) == null) ? Z1 : vo2.f(guaVar.a, h87Var.getButtonsGlassBackgroundColor(), Z1);
    }

    @Override // hs6
    public final void a(int i, p63 p63Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, p63Var.i, j, i2);
    }

    @Override // vh9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 21:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                ugd ugdVar = (ugd) ((kfd) obj).k();
                Parcel c = ugdVar.c();
                agd.b(c, (jfd) obj3);
                try {
                    ugdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 23:
                rce rceVar = new rce((TaskCompletionSource) obj2, (byte) 0);
                lqf lqfVar = (lqf) ((llf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(lqfVar.b);
                int i = jud.a;
                obtain.writeStrongBinder(rceVar);
                obtain.writeInt(1);
                ((g69) obj3).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    lqfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 28:
                fx5 fx5Var = new fx5((TaskCompletionSource) obj2, (byte) 0);
                zo5 zo5Var = (zo5) ((pr5) obj).k();
                hp hpVar = new hp(new cs2(-1, -1, 0, true), false);
                hpVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = mud.a;
                obtain3.writeStrongBinder(fx5Var);
                mud.b(obtain3, (i33) obj3);
                mud.b(obtain3, hpVar);
                ((xo5) zo5Var).a(obtain3, 6);
                return;
            default:
                y5f y5fVar = new y5f((TaskCompletionSource) obj2, (byte) 2);
                lld lldVar = (lld) ((ajf) obj).k();
                Parcel R = lldVar.R();
                fud.d(R, y5fVar);
                R.writeStringArray((String[]) obj3);
                lldVar.W(R, 7);
                return;
        }
    }

    @Override // hs6
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // sd6
    public final void c(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        cp5 cp5Var = ((u55) obj).a;
        List list = locationResult.a;
        int size = list.size();
        cp5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    public final im0 e() {
        h87 h87Var = ((gua) this.b).d;
        if (h87Var != null) {
            return h87Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // koc
    public final void f(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        xj8 xj8Var = secretMediaViewer.E;
        if (xj8Var != null) {
            long U = xj8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override // g5a
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((b8c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override // koc
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        xj8 xj8Var = secretMediaViewer.E;
        if (xj8Var != null) {
            xj8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
        }
    }

    @Override // ufd
    public final void g1(Bundle bundle) {
        hhd hhdVar = (hhd) this.b;
        ReentrantLock reentrantLock = hhdVar.o;
        reentrantLock.lock();
        try {
            hhdVar.m = bv2.f;
            hhdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // f59
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                return new e2a(e2a.d, (Context) ((u9) obj).a, "com.google.android.datatransport.events");
            default:
                return new zia((dsa) ((e59) obj).get());
        }
    }

    @Override // q6a
    public final CharSequence getContentDescription() {
        exb exbVar = (exb) this.b;
        return String.valueOf(Math.round((exbVar.b.getProgress() * (exbVar.e - r0)) + exbVar.d));
    }

    @Override // g5a
    public final void h(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((b8c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override // pf8
    public final void i(ArrayList arrayList) {
        ao2 ao2Var = (ao2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            pfa pfaVar = (pfa) arrayList.get(0);
            if (pfaVar.c != null) {
                ao2Var.f = new File(hf4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = bm.e1();
                Bitmap H = vs5.H(pfaVar.c, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) ao2Var.f));
                ((y4d) ao2Var.e).b((File) ao2Var.f, H, true);
            }
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override // q6a
    public final int i0() {
        exb exbVar = (exb) this.b;
        return exbVar.e - exbVar.d;
    }

    public final im0 j() {
        h87 h87Var;
        gua guaVar = (gua) this.b;
        if (guaVar.a >= 1.0f || (h87Var = guaVar.d) == null) {
            return null;
        }
        return h87Var.getButtonsGlassColorProvider();
    }

    public final fqc k(Class cls) {
        String str;
        String a;
        ik2 a2 = vg9.a(cls);
        kv9 kv9Var = (kv9) this.b;
        Map map = ik2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = g5e.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = g5e.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return kv9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        jh6.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public void l() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public final boolean m() {
        vfd vfdVar = ((ifd) this.b).d;
        return vfdVar != null && vfdVar.g();
    }

    @Override // q6a
    public final void n(boolean z, float f) {
        exb exbVar = (exb) this.b;
        exbVar.r.D0(Math.round(((exbVar.e - r0) * f) + exbVar.d));
    }

    @Override // g5a
    public final void o(yh3 yh3Var) {
        f8c f8cVar = ((b8c) this.b).w0;
        HashSet hashSet = f8c.s1;
        f8cVar.Q0(yh3Var);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        vrd vrdVar = (vrd) this.b;
        vrdVar.getClass();
        ek6 ek6Var = vrd.i;
        Log.w(ek6Var.a, ek6Var.d("Fail to store SessionState", new Object[0]), exc);
        vrdVar.b(100);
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
            view.post(new gd(view, (byte) 6));
        }
    }

    @Override // im0
    public final int p0() {
        im0 e = e();
        im0 j = j();
        int p0 = e != null ? e.p0() : 0;
        if (j != null) {
            return vo2.f(((gua) this.b).a, j.p0(), p0);
        }
        return p0;
    }

    @Override // t9
    public final void q(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        s9 s9Var = (s9) obj;
        Intent intent = s9Var.b;
        int i = s9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            tud.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", dv7.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = tud.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            tud.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            tud.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // im0
    public final float q1() {
        im0 e = e();
        im0 j = j();
        float q1 = e != null ? e.q1() : 0.0f;
        return j != null ? bm.U1(j.q1(), q1, ((gua) this.b).a) : q1;
    }

    public final void r(IBinder iBinder) {
        synchronized (((HashMap) this.b)) {
            if (iBinder != null) {
                iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
            }
            new bwe();
            for (Map.Entry entry : ((HashMap) this.b).entrySet()) {
                if (entry.getValue() != null) {
                    throw new ClassCastException();
                }
                try {
                    throw null;
                } catch (RemoteException unused) {
                    Log.w("WearableClient", "onPostInitHandler: Didn't add: " + String.valueOf(entry.getKey()) + "/null");
                }
            }
        }
    }

    @Override // im0
    public final int r1() {
        im0 e = e();
        im0 j = j();
        int r1 = e != null ? e.r1() : 0;
        if (j != null) {
            return vo2.f(((gua) this.b).a, j.r1(), r1);
        }
        return r1;
    }

    @Override // hs6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // ufd
    public final void v(bv2 bv2Var) {
        hhd hhdVar = (hhd) this.b;
        ReentrantLock reentrantLock = hhdVar.o;
        reentrantLock.lock();
        try {
            hhdVar.m = bv2Var;
            hhdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hs6
    public final void d() {
    }

    @Override // hs6
    public final void flush() {
    }

    @Override // cma
    public final void s() {
    }

    @Override // hs6
    public final void shutdown() {
    }

    @Override // hs6
    public final void start() {
    }

    @Override // q6a
    public final void w() {
    }

    public /* synthetic */ dk9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ dk9(k55 k55Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dk9(jqc jqcVar, iqc iqcVar) {
        this(jqcVar, iqcVar, k43.b);
        this.a = (byte) 17;
        jqcVar.getClass();
    }

    public dk9(jqc jqcVar, iqc iqcVar, m43 m43Var) {
        this.a = (byte) 17;
        jqcVar.getClass();
        iqcVar.getClass();
        m43Var.getClass();
        this.b = new kv9(jqcVar, iqcVar, m43Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dk9(ts4 ts4Var) {
        this(ts4Var.f(), ts4Var.c(), ts4Var.d());
        this.a = (byte) 17;
        ts4Var.getClass();
    }

    @Override // a58
    public final float get() {
        return ((wbb) this.b).G;
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
