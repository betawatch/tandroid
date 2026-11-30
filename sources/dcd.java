// default package

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class dcd implements ac9, OnFailureListener, c96, r9, pca {
    public final /* synthetic */ byte a;
    public Object b;

    public dcd(zqe zqeVar) {
        this.a = (byte) 6;
        Charset charset = uve.a;
        this.b = zqeVar;
        zqeVar.a = this;
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void B(iba ibaVar) {
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void C(iba ibaVar, boolean z) {
        kpf kpfVar = new kpf(new rg8(4));
        jm2 jm2Var = (jm2) this.b;
        jm2.K(jm2Var, kpfVar);
        zof zofVar = (zof) jm2Var.e;
        vye.h(zofVar);
        zofVar.a((od1) ibaVar);
    }

    @Override // pca
    public final void D(iba ibaVar, int i) {
        rg8 rg8Var = new rg8(8);
        rg8Var.b = Integer.valueOf(i);
        kpf kpfVar = new kpf(rg8Var);
        jm2 jm2Var = (jm2) this.b;
        jm2.K(jm2Var, kpfVar);
        jm2Var.M();
    }

    @Override // pca
    public final void J(iba ibaVar, int i) {
        rg8 rg8Var = new rg8(5);
        rg8Var.b = Integer.valueOf(i);
        kpf kpfVar = new kpf(rg8Var);
        jm2 jm2Var = (jm2) this.b;
        jm2.K(jm2Var, kpfVar);
        jm2Var.M();
    }

    @Override // pca
    public final void N(iba ibaVar, String str) {
        kpf kpfVar = new kpf(new rg8(7));
        jm2 jm2Var = (jm2) this.b;
        jm2.K(jm2Var, kpfVar);
        zof zofVar = (zof) jm2Var.e;
        vye.h(zofVar);
        zofVar.a((od1) ibaVar);
        zof zofVar2 = (zof) jm2Var.e;
        vye.h(zofVar2);
        String str2 = zofVar2.k;
        if (str2 == null) {
            zofVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            zofVar2.b(4);
        }
    }

    @Override // pca
    public final void P(iba ibaVar, String str) {
        kpf kpfVar = new kpf(new rg8(4));
        jm2 jm2Var = (jm2) this.b;
        jm2.K(jm2Var, kpfVar);
        zof zofVar = (zof) jm2Var.e;
        vye.h(zofVar);
        zofVar.a((od1) ibaVar);
        zof zofVar2 = (zof) jm2Var.e;
        vye.h(zofVar2);
        String str2 = zofVar2.k;
        if (str2 == null) {
            zofVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            zofVar2.b(4);
        }
    }

    @Override // c96
    public final void R(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        ok5 ok5Var = ((o15) obj).a;
        List list = locationResult.a;
        int size = list.size();
        ok5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    public final void a(int i, Object obj, l4f l4fVar) {
        zqe zqeVar = (zqe) this.b;
        ele eleVar = (ele) obj;
        zqeVar.c(i, 2);
        int c = eleVar.c();
        if (c == -1) {
            c = l4fVar.zzb(eleVar);
            eleVar.b(c);
        }
        zqeVar.g(c);
        l4fVar.e(eleVar, zqeVar.a);
    }

    @Override // ac9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                i6e i6eVar = new i6e((TaskCompletionSource) obj2, (byte) 0);
                dkf dkfVar = (dkf) ((dff) obj).k();
                c09 c09Var = (c09) this.b;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(dkfVar.b);
                int i = bod.a;
                obtain.writeStrongBinder(i6eVar);
                obtain.writeInt(1);
                c09Var.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    dkfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 4:
                j13 j13Var = (j13) this.b;
                ss5 ss5Var = new ss5((TaskCompletionSource) obj2, (byte) 0);
                lk5 lk5Var = (lk5) ((bn5) obj).k();
                ho hoVar = new ho(new lq2(-1, -1, 0, true), false);
                hoVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = eod.a;
                obtain3.writeStrongBinder(ss5Var);
                eod.b(obtain3, j13Var);
                eod.b(obtain3, hoVar);
                ((jk5) lk5Var).a(obtain3, 6);
                return;
            default:
                qze qzeVar = new qze((TaskCompletionSource) obj2, (byte) 2);
                dfd dfdVar = (dfd) ((scf) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = dfdVar.R();
                xnd.d(R, qzeVar);
                R.writeStringArray(strArr);
                dfdVar.W(R, 7);
                return;
        }
    }

    public final void b(int i, gqe gqeVar) {
        zqe zqeVar = (zqe) this.b;
        zqeVar.c(i, 2);
        zqeVar.g(gqeVar.i());
        zqeVar.k(gqeVar.b, gqeVar.m(), gqeVar.i());
    }

    public final void c(int i, Object obj, l4f l4fVar) {
        zqe zqeVar = (zqe) this.b;
        zqeVar.c(i, 3);
        l4fVar.e((ele) obj, zqeVar.a);
        zqeVar.c(i, 4);
    }

    @Override // r9
    public final void k(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = q9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            lod.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = lod.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            lod.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            lod.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // pca
    public final void m(iba ibaVar, int i) {
        rg8 rg8Var = new rg8(9);
        rg8Var.b = Integer.valueOf(i);
        jm2 jm2Var = (jm2) this.b;
        rg8Var.c = Boolean.valueOf(((fed) jm2Var.c).c == 2);
        jm2.K(jm2Var, new kpf(rg8Var));
        jm2Var.M();
    }

    @Override // pca
    public final void n(iba ibaVar) {
        od1 od1Var = (od1) ibaVar;
        rg8 rg8Var = new rg8(2);
        jm2 jm2Var = (jm2) this.b;
        rg8Var.c = Boolean.valueOf(((fed) jm2Var.c).c == 2);
        jm2.K(jm2Var, new kpf(rg8Var));
        zof zofVar = (zof) jm2Var.e;
        vye.h(zofVar);
        zofVar.a(od1Var);
        od1Var.l = (rde) jm2Var.f;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        mld mldVar = (mld) this.b;
        mldVar.getClass();
        mf6 mf6Var = mld.i;
        Log.w(mf6Var.a, mf6Var.d("Fail to store SessionState", new Object[0]), exc);
        mldVar.b(100);
    }

    @Override // pca
    public final void p(iba ibaVar, int i) {
        rg8 rg8Var = new rg8(6);
        rg8Var.b = Integer.valueOf(i);
        kpf kpfVar = new kpf(rg8Var);
        jm2 jm2Var = (jm2) this.b;
        jm2.K(jm2Var, kpfVar);
        zof zofVar = (zof) jm2Var.e;
        vye.h(zofVar);
        zofVar.a((od1) ibaVar);
    }

    public /* synthetic */ dcd(e15 e15Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ dcd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ dcd() {
        this.a = (byte) 7;
    }
}
