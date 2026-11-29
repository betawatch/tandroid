// default package

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ptd implements x96, r9, kc9, vca {
    public final /* synthetic */ byte a;
    public Object b;

    public ptd(lre lreVar) {
        this.a = (byte) 4;
        Charset charset = gwe.a;
        this.b = lreVar;
        lreVar.a = this;
    }

    @Override // x96
    public final void R(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        jl5 jl5Var = ((j25) obj).a;
        List list = locationResult.a;
        int size = list.size();
        jl5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // vca
    public final void a(oba obaVar, int i) {
        ah8 ah8Var = new ah8(9);
        ah8Var.b = Integer.valueOf(i);
        hn2 hn2Var = (hn2) this.b;
        ah8Var.c = Boolean.valueOf(((red) hn2Var.c).c == 2);
        hn2.K(hn2Var, new wpf(ah8Var));
        hn2Var.M();
    }

    @Override // kc9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 2:
                g23 g23Var = (g23) this.b;
                nt5 nt5Var = new nt5((TaskCompletionSource) obj2, (byte) 0);
                gl5 gl5Var = (gl5) ((wn5) obj).k();
                ip ipVar = new ip(new ir2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i = qod.a;
                obtain.writeStrongBinder(nt5Var);
                qod.b(obtain, g23Var);
                qod.b(obtain, ipVar);
                ((el5) gl5Var).a(obtain, 6);
                break;
            default:
                c0f c0fVar = new c0f((TaskCompletionSource) obj2, (byte) 2);
                pfd pfdVar = (pfd) ((edf) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = pfdVar.R();
                jod.d(R, c0fVar);
                R.writeStringArray(strArr);
                pfdVar.W(R, 7);
                break;
        }
    }

    @Override // vca
    public final void b(oba obaVar) {
        ne1 ne1Var = (ne1) obaVar;
        ah8 ah8Var = new ah8(2);
        hn2 hn2Var = (hn2) this.b;
        ah8Var.c = Boolean.valueOf(((red) hn2Var.c).c == 2);
        hn2.K(hn2Var, new wpf(ah8Var));
        lpf lpfVar = (lpf) hn2Var.e;
        hze.h(lpfVar);
        lpfVar.a(ne1Var);
        ne1Var.l = (u6e) hn2Var.f;
    }

    @Override // r9
    public final void c(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = q9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            xod.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = xod.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            xod.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            xod.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // vca
    public final void d(oba obaVar, int i) {
        ah8 ah8Var = new ah8(6);
        ah8Var.b = Integer.valueOf(i);
        wpf wpfVar = new wpf(ah8Var);
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        lpf lpfVar = (lpf) hn2Var.e;
        hze.h(lpfVar);
        lpfVar.a((ne1) obaVar);
    }

    @Override // vca
    public final /* bridge */ /* synthetic */ void e(oba obaVar) {
    }

    @Override // vca
    public final /* bridge */ /* synthetic */ void f(oba obaVar, boolean z) {
        wpf wpfVar = new wpf(new ah8(4));
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        lpf lpfVar = (lpf) hn2Var.e;
        hze.h(lpfVar);
        lpfVar.a((ne1) obaVar);
    }

    public final void g(int i, Object obj, x4f x4fVar) {
        lre lreVar = (lre) this.b;
        qle qleVar = (qle) obj;
        lreVar.c(i, 2);
        int c = qleVar.c();
        if (c == -1) {
            c = x4fVar.zzb(qleVar);
            qleVar.b(c);
        }
        lreVar.g(c);
        x4fVar.d(qleVar, lreVar.a);
    }

    public final void h(int i, sqe sqeVar) {
        lre lreVar = (lre) this.b;
        lreVar.c(i, 2);
        lreVar.g(sqeVar.i());
        lreVar.k(sqeVar.b, sqeVar.m(), sqeVar.i());
    }

    public final void i(int i, Object obj, x4f x4fVar) {
        lre lreVar = (lre) this.b;
        lreVar.c(i, 3);
        x4fVar.d((qle) obj, lreVar.a);
        lreVar.c(i, 4);
    }

    @Override // vca
    public final void j(oba obaVar, int i) {
        ah8 ah8Var = new ah8(8);
        ah8Var.b = Integer.valueOf(i);
        wpf wpfVar = new wpf(ah8Var);
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        hn2Var.M();
    }

    @Override // vca
    public final void k(oba obaVar, int i) {
        ah8 ah8Var = new ah8(5);
        ah8Var.b = Integer.valueOf(i);
        wpf wpfVar = new wpf(ah8Var);
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        hn2Var.M();
    }

    @Override // vca
    public final void p(oba obaVar, String str) {
        wpf wpfVar = new wpf(new ah8(7));
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        lpf lpfVar = (lpf) hn2Var.e;
        hze.h(lpfVar);
        lpfVar.a((ne1) obaVar);
        lpf lpfVar2 = (lpf) hn2Var.e;
        hze.h(lpfVar2);
        String str2 = lpfVar2.k;
        if (str2 == null) {
            lpfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            lpfVar2.b(4);
        }
    }

    @Override // vca
    public final void q(oba obaVar, String str) {
        wpf wpfVar = new wpf(new ah8(4));
        hn2 hn2Var = (hn2) this.b;
        hn2.K(hn2Var, wpfVar);
        lpf lpfVar = (lpf) hn2Var.e;
        hze.h(lpfVar);
        lpfVar.a((ne1) obaVar);
        lpf lpfVar2 = (lpf) hn2Var.e;
        hze.h(lpfVar2);
        String str2 = lpfVar2.k;
        if (str2 == null) {
            lpfVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            lpfVar2.b(4);
        }
    }

    public /* synthetic */ ptd(tb4 tb4Var, String[] strArr) {
        this.a = (byte) 3;
        this.b = strArr;
    }

    public /* synthetic */ ptd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ ptd() {
        this.a = (byte) 5;
    }
}
