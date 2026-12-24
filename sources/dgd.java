// default package

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dgd implements pk9, cld, OnFailureListener, ef6, u9, gla {
    public final /* synthetic */ byte a;
    public Object b;

    public dgd(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    @Override // gla
    public final void C(zja zjaVar, String str) {
        z0g z0gVar = new z0g(new cp8(7));
        ko2 ko2Var = (ko2) this.b;
        ko2.J(ko2Var, z0gVar);
        o0g o0gVar = (o0g) ko2Var.e;
        saf.h(o0gVar);
        o0gVar.a((we1) zjaVar);
        o0g o0gVar2 = (o0g) ko2Var.e;
        saf.h(o0gVar2);
        String str2 = o0gVar2.k;
        if (str2 == null) {
            o0gVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            o0gVar2.b(4);
        }
    }

    @Override // gla
    public final void D(zja zjaVar, String str) {
        z0g z0gVar = new z0g(new cp8(4));
        ko2 ko2Var = (ko2) this.b;
        ko2.J(ko2Var, z0gVar);
        o0g o0gVar = (o0g) ko2Var.e;
        saf.h(o0gVar);
        o0gVar.a((we1) zjaVar);
        o0g o0gVar2 = (o0g) ko2Var.e;
        saf.h(o0gVar2);
        String str2 = o0gVar2.k;
        if (str2 == null) {
            o0gVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            o0gVar2.b(4);
        }
    }

    public final boolean a() {
        dld dldVar = ((qkd) this.b).d;
        return dldVar != null && dldVar.g();
    }

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                cmd cmdVar = (cmd) ((skd) obj).k();
                rkd rkdVar = (rkd) this.b;
                Parcel c = cmdVar.c();
                ild.b(c, rkdVar);
                try {
                    cmdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 4:
                zhe zheVar = new zhe((TaskCompletionSource) obj2, (byte) 0);
                svf svfVar = (svf) ((sqf) obj).k();
                x89 x89Var = (x89) this.b;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(svfVar.b);
                int i = szd.a;
                obtain.writeStrongBinder(zheVar);
                obtain.writeInt(1);
                x89Var.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    svfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 9:
                p33 p33Var = (p33) this.b;
                py5 py5Var = new py5((TaskCompletionSource) obj2, (byte) 0);
                jq5 jq5Var = (jq5) ((zs5) obj).k();
                ip ipVar = new ip(new ls2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = vzd.a;
                obtain3.writeStrongBinder(py5Var);
                vzd.b(obtain3, p33Var);
                vzd.b(obtain3, ipVar);
                ((hq5) jq5Var).a(obtain3, 6);
                return;
            default:
                fbf fbfVar = new fbf((TaskCompletionSource) obj2, (byte) 2);
                sqd sqdVar = (sqd) ((hof) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = sqdVar.R();
                ozd.d(R, fbfVar);
                R.writeStringArray(strArr);
                sqdVar.W(R, 7);
                return;
        }
    }

    public final void b(int i, Object obj, agf agfVar) {
        n2f n2fVar = (n2f) this.b;
        swe sweVar = (swe) obj;
        n2fVar.c(i, 2);
        int c = sweVar.c();
        if (c == -1) {
            c = agfVar.zzb(sweVar);
            sweVar.b(c);
        }
        n2fVar.g(c);
        agfVar.g(sweVar, n2fVar.a);
    }

    @Override // cld
    public final void c(kv2 kv2Var) {
        omd omdVar = (omd) this.b;
        ReentrantLock reentrantLock = omdVar.o;
        reentrantLock.lock();
        try {
            omdVar.m = kv2Var;
            omdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(int i, u1f u1fVar) {
        n2f n2fVar = (n2f) this.b;
        n2fVar.c(i, 2);
        n2fVar.g(u1fVar.i());
        n2fVar.k(u1fVar.b, u1fVar.m(), u1fVar.i());
    }

    @Override // ef6
    public final void e(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        mq5 mq5Var = ((x65) obj).a;
        List list = locationResult.a;
        int size = list.size();
        mq5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // gla
    public final void f(zja zjaVar, int i) {
        cp8 cp8Var = new cp8(9);
        cp8Var.b = Integer.valueOf(i);
        ko2 ko2Var = (ko2) this.b;
        cp8Var.c = Boolean.valueOf(((upd) ko2Var.c).c == 2);
        ko2.J(ko2Var, new z0g(cp8Var));
        ko2Var.L();
    }

    public final void g(int i, Object obj, agf agfVar) {
        n2f n2fVar = (n2f) this.b;
        n2fVar.c(i, 3);
        agfVar.g((swe) obj, n2fVar.a);
        n2fVar.c(i, 4);
    }

    @Override // gla
    public final void h(zja zjaVar) {
        we1 we1Var = (we1) zjaVar;
        cp8 cp8Var = new cp8(2);
        ko2 ko2Var = (ko2) this.b;
        cp8Var.c = Boolean.valueOf(((upd) ko2Var.c).c == 2);
        ko2.J(ko2Var, new z0g(cp8Var));
        o0g o0gVar = (o0g) ko2Var.e;
        saf.h(o0gVar);
        o0gVar.a(we1Var);
        we1Var.l = (rdd) ko2Var.f;
    }

    @Override // u9
    public final void i(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = t9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            d0e.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", xw7.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = d0e.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            d0e.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            d0e.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // gla
    public final void j(zja zjaVar, int i) {
        cp8 cp8Var = new cp8(6);
        cp8Var.b = Integer.valueOf(i);
        z0g z0gVar = new z0g(cp8Var);
        ko2 ko2Var = (ko2) this.b;
        ko2.J(ko2Var, z0gVar);
        o0g o0gVar = (o0g) ko2Var.e;
        saf.h(o0gVar);
        o0gVar.a((we1) zjaVar);
    }

    @Override // gla
    public final /* bridge */ /* synthetic */ void k(zja zjaVar) {
    }

    public final void l(IBinder iBinder) {
        synchronized (((HashMap) this.b)) {
            if (iBinder != null) {
                iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
            }
            new i1f();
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

    @Override // gla
    public final /* bridge */ /* synthetic */ void m(zja zjaVar, boolean z) {
        z0g z0gVar = new z0g(new cp8(4));
        ko2 ko2Var = (ko2) this.b;
        ko2.J(ko2Var, z0gVar);
        o0g o0gVar = (o0g) ko2Var.e;
        saf.h(o0gVar);
        o0gVar.a((we1) zjaVar);
    }

    @Override // cld
    public final void n(int i) {
        omd omdVar = (omd) this.b;
        ReentrantLock reentrantLock = omdVar.o;
        reentrantLock.lock();
        try {
            if (omdVar.n) {
                omdVar.n = false;
                omdVar.b.n(i);
                omdVar.m = null;
                omdVar.l = null;
            } else {
                omdVar.n = true;
                omdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // cld
    public final void o(Bundle bundle) {
        omd omdVar = (omd) this.b;
        ReentrantLock reentrantLock = omdVar.o;
        reentrantLock.lock();
        try {
            omdVar.m = kv2.f;
            omdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        dxd dxdVar = (dxd) this.b;
        dxdVar.getClass();
        ql6 ql6Var = dxd.i;
        Log.w(ql6Var.a, ql6Var.d("Fail to store SessionState", new Object[0]), exc);
        dxdVar.b(100);
    }

    @Override // gla
    public final void v(zja zjaVar, int i) {
        cp8 cp8Var = new cp8(8);
        cp8Var.b = Integer.valueOf(i);
        z0g z0gVar = new z0g(cp8Var);
        ko2 ko2Var = (ko2) this.b;
        ko2.J(ko2Var, z0gVar);
        ko2Var.L();
    }

    @Override // gla
    public final void y(zja zjaVar, int i) {
        cp8 cp8Var = new cp8(5);
        cp8Var.b = Integer.valueOf(i);
        z0g z0gVar = new z0g(cp8Var);
        ko2 ko2Var = (ko2) this.b;
        ko2.J(ko2Var, z0gVar);
        ko2Var.L();
    }

    public /* synthetic */ dgd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ dgd(n65 n65Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public dgd(n2f n2fVar) {
        this.a = (byte) 11;
        Charset charset = j7f.a;
        this.b = n2fVar;
        n2fVar.a = this;
    }
}
