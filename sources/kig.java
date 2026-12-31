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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class kig implements fe9, OnFailureListener, kb6, u9, uda {
    public final /* synthetic */ byte a;
    public Object b;

    public kig(uwh uwhVar) {
        this.a = (byte) 6;
        Charset charset = p1i.a;
        this.b = uwhVar;
        uwhVar.a = this;
    }

    @Override // uda
    public final /* bridge */ /* synthetic */ void E(tca tcaVar, boolean z) {
        cvi cviVar = new cvi(new yj8(4));
        hm2 hm2Var = (hm2) this.b;
        hm2.Q(hm2Var, cviVar);
        rui ruiVar = (rui) hm2Var.e;
        z6i.h(ruiVar);
        ruiVar.a((oe1) tcaVar);
    }

    @Override // uda
    public final void V(tca tcaVar, int i) {
        yj8 yj8Var = new yj8(8);
        yj8Var.b = Integer.valueOf(i);
        cvi cviVar = new cvi(yj8Var);
        hm2 hm2Var = (hm2) this.b;
        hm2.Q(hm2Var, cviVar);
        hm2Var.S();
    }

    public final void a(int i, Object obj, gai gaiVar) {
        uwh uwhVar = (uwh) this.b;
        zqh zqhVar = (zqh) obj;
        uwhVar.c(i, 2);
        int c = zqhVar.c();
        if (c == -1) {
            c = gaiVar.zzb(zqhVar);
            zqhVar.b(c);
        }
        uwhVar.g(c);
        gaiVar.e(zqhVar, uwhVar.a);
    }

    @Override // fe9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                hch hchVar = new hch((TaskCompletionSource) obj2, (byte) 0);
                vpi vpiVar = (vpi) ((wki) obj).k();
                u29 u29Var = (u29) this.b;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(vpiVar.b);
                int i = cug.a;
                obtain.writeStrongBinder(hchVar);
                obtain.writeInt(1);
                u29Var.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    vpiVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 4:
                j13 j13Var = (j13) this.b;
                jv5 jv5Var = new jv5((TaskCompletionSource) obj2, (byte) 0);
                vm5 vm5Var = (vm5) ((kp5) obj).k();
                wp wpVar = new wp(new jq2(-1, -1, 0, true), false);
                wpVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = fug.a;
                obtain3.writeStrongBinder(jv5Var);
                fug.b(obtain3, j13Var);
                fug.b(obtain3, wpVar);
                ((tm5) vm5Var).a(obtain3, 6);
                return;
            default:
                l5i l5iVar = new l5i((TaskCompletionSource) obj2, (byte) 2);
                flg flgVar = (flg) ((mii) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = flgVar.R();
                ytg.d(R, l5iVar);
                R.writeStringArray(strArr);
                flgVar.W(R, 7);
                return;
        }
    }

    public final void b(int i, bwh bwhVar) {
        uwh uwhVar = (uwh) this.b;
        uwhVar.c(i, 2);
        uwhVar.g(bwhVar.g());
        uwhVar.k(bwhVar.b, bwhVar.m(), bwhVar.g());
    }

    public final void c(int i, Object obj, gai gaiVar) {
        uwh uwhVar = (uwh) this.b;
        uwhVar.c(i, 3);
        gaiVar.e((zqh) obj, uwhVar.a);
        uwhVar.c(i, 4);
    }

    @Override // uda
    public final void g0(tca tcaVar, int i) {
        yj8 yj8Var = new yj8(5);
        yj8Var.b = Integer.valueOf(i);
        cvi cviVar = new cvi(yj8Var);
        hm2 hm2Var = (hm2) this.b;
        hm2.Q(hm2Var, cviVar);
        hm2Var.S();
    }

    @Override // uda
    public final void h(tca tcaVar, int i) {
        yj8 yj8Var = new yj8(9);
        yj8Var.b = Integer.valueOf(i);
        hm2 hm2Var = (hm2) this.b;
        yj8Var.c = Boolean.valueOf(((hkg) hm2Var.c).c == 2);
        hm2.Q(hm2Var, new cvi(yj8Var));
        hm2Var.S();
    }

    @Override // kb6
    public final void n(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        ym5 ym5Var = ((j55) obj).a;
        List list = locationResult.a;
        int size = list.size();
        ym5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        nrg nrgVar = (nrg) this.b;
        nrgVar.getClass();
        ii6 ii6Var = nrg.i;
        Log.w(ii6Var.a, ii6Var.d("Fail to store SessionState", new Object[0]), exc);
        nrgVar.b(100);
    }

    @Override // uda
    public final void r(tca tcaVar) {
        oe1 oe1Var = (oe1) tcaVar;
        yj8 yj8Var = new yj8(2);
        hm2 hm2Var = (hm2) this.b;
        yj8Var.c = Boolean.valueOf(((hkg) hm2Var.c).c == 2);
        hm2.Q(hm2Var, new cvi(yj8Var));
        rui ruiVar = (rui) hm2Var.e;
        z6i.h(ruiVar);
        ruiVar.a(oe1Var);
        oe1Var.l = (ina) hm2Var.f;
    }

    @Override // u9
    public final void v(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = t9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            mug.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", ws7.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = mug.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.S;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            mug.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            mug.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // uda
    public final void x(tca tcaVar, int i) {
        yj8 yj8Var = new yj8(6);
        yj8Var.b = Integer.valueOf(i);
        cvi cviVar = new cvi(yj8Var);
        hm2 hm2Var = (hm2) this.b;
        hm2.Q(hm2Var, cviVar);
        rui ruiVar = (rui) hm2Var.e;
        z6i.h(ruiVar);
        ruiVar.a((oe1) tcaVar);
    }

    @Override // uda
    public final /* bridge */ /* synthetic */ void y(tca tcaVar) {
    }

    @Override // uda
    public final void y0(tca tcaVar, String str) {
        cvi cviVar = new cvi(new yj8(7));
        hm2 hm2Var = (hm2) this.b;
        hm2.Q(hm2Var, cviVar);
        rui ruiVar = (rui) hm2Var.e;
        z6i.h(ruiVar);
        ruiVar.a((oe1) tcaVar);
        rui ruiVar2 = (rui) hm2Var.e;
        z6i.h(ruiVar2);
        String str2 = ruiVar2.k;
        if (str2 == null) {
            ruiVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            ruiVar2.b(4);
        }
    }

    @Override // uda
    public final void z0(tca tcaVar, String str) {
        cvi cviVar = new cvi(new yj8(4));
        hm2 hm2Var = (hm2) this.b;
        hm2.Q(hm2Var, cviVar);
        rui ruiVar = (rui) hm2Var.e;
        z6i.h(ruiVar);
        ruiVar.a((oe1) tcaVar);
        rui ruiVar2 = (rui) hm2Var.e;
        z6i.h(ruiVar2);
        String str2 = ruiVar2.k;
        if (str2 == null) {
            ruiVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            ruiVar2.b(4);
        }
    }

    public /* synthetic */ kig(z45 z45Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ kig(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ kig() {
        this.a = (byte) 7;
    }
}
