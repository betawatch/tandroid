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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class eff implements dq9, OnFailureListener, xk6, u9, rra {
    public final /* synthetic */ byte a;
    public Object b;

    public eff(qtg qtgVar) {
        this.a = (byte) 6;
        Charset charset = lyg.a;
        this.b = qtgVar;
        qtgVar.a = this;
    }

    @Override // rra
    public final void C(kqa kqaVar, String str) {
        bsh bshVar = new bsh(new ku8(7));
        iq2 iq2Var = (iq2) this.b;
        iq2.K(iq2Var, bshVar);
        qrh qrhVar = (qrh) iq2Var.e;
        t2h.h(qrhVar);
        qrhVar.a((kg1) kqaVar);
        qrh qrhVar2 = (qrh) iq2Var.e;
        t2h.h(qrhVar2);
        String str2 = qrhVar2.k;
        if (str2 == null) {
            qrhVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            qrhVar2.b(4);
        }
    }

    @Override // rra
    public final void D(kqa kqaVar, String str) {
        bsh bshVar = new bsh(new ku8(4));
        iq2 iq2Var = (iq2) this.b;
        iq2.K(iq2Var, bshVar);
        qrh qrhVar = (qrh) iq2Var.e;
        t2h.h(qrhVar);
        qrhVar.a((kg1) kqaVar);
        qrh qrhVar2 = (qrh) iq2Var.e;
        t2h.h(qrhVar2);
        String str2 = qrhVar2.k;
        if (str2 == null) {
            qrhVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            qrhVar2.b(4);
        }
    }

    public final void a(int i, Object obj, c7h c7hVar) {
        qtg qtgVar = (qtg) this.b;
        vng vngVar = (vng) obj;
        qtgVar.c(i, 2);
        int c = vngVar.c();
        if (c == -1) {
            c = c7hVar.zzb(vngVar);
            vngVar.b(c);
        }
        qtgVar.g(c);
        c7hVar.e(vngVar, qtgVar.a);
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                d9g d9gVar = new d9g((TaskCompletionSource) obj2, (byte) 0);
                tmh tmhVar = (tmh) ((thh) obj).k();
                ke9 ke9Var = (ke9) this.b;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(tmhVar.b);
                int i = wqf.a;
                obtain.writeStrongBinder(d9gVar);
                obtain.writeInt(1);
                ke9Var.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    tmhVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 4:
                r53 r53Var = (r53) this.b;
                e46 e46Var = new e46((TaskCompletionSource) obj2, (byte) 0);
                mv5 mv5Var = (mv5) ((cy5) obj).k();
                hq hqVar = new hq(new mu2(-1, -1, 0, true), false);
                hqVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = zqf.a;
                obtain3.writeStrongBinder(e46Var);
                zqf.b(obtain3, r53Var);
                zqf.b(obtain3, hqVar);
                ((kv5) mv5Var).a(obtain3, 6);
                return;
            default:
                h2h h2hVar = new h2h((TaskCompletionSource) obj2, (byte) 2);
                aif aifVar = (aif) ((jfh) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = aifVar.R();
                sqf.d(R, h2hVar);
                R.writeStringArray(strArr);
                aifVar.W(R, 7);
                return;
        }
    }

    public final void b(int i, xsg xsgVar) {
        qtg qtgVar = (qtg) this.b;
        qtgVar.c(i, 2);
        qtgVar.g(xsgVar.g());
        qtgVar.k(xsgVar.b, xsgVar.m(), xsgVar.g());
    }

    public final void c(int i, Object obj, c7h c7hVar) {
        qtg qtgVar = (qtg) this.b;
        qtgVar.c(i, 3);
        c7hVar.e((vng) obj, qtgVar.a);
        qtgVar.c(i, 4);
    }

    @Override // rra
    public final void d(kqa kqaVar, int i) {
        ku8 ku8Var = new ku8(9);
        ku8Var.b = Integer.valueOf(i);
        iq2 iq2Var = (iq2) this.b;
        ku8Var.c = Boolean.valueOf(((chf) iq2Var.c).c == 2);
        iq2.K(iq2Var, new bsh(ku8Var));
        iq2Var.M();
    }

    @Override // xk6
    public final void i(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        pv5 pv5Var = ((ec5) obj).a;
        List list = locationResult.a;
        int size = list.size();
        pv5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // u9
    public final void j(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = t9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            grf.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", q28.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = grf.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.S;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            grf.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            grf.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // rra
    public final void m(kqa kqaVar) {
        kg1 kg1Var = (kg1) kqaVar;
        ku8 ku8Var = new ku8(2);
        iq2 iq2Var = (iq2) this.b;
        ku8Var.c = Boolean.valueOf(((chf) iq2Var.c).c == 2);
        iq2.K(iq2Var, new bsh(ku8Var));
        qrh qrhVar = (qrh) iq2Var.e;
        t2h.h(qrhVar);
        qrhVar.a(kg1Var);
        kg1Var.l = (hde) iq2Var.f;
    }

    @Override // rra
    public final void n(kqa kqaVar, int i) {
        ku8 ku8Var = new ku8(6);
        ku8Var.b = Integer.valueOf(i);
        bsh bshVar = new bsh(ku8Var);
        iq2 iq2Var = (iq2) this.b;
        iq2.K(iq2Var, bshVar);
        qrh qrhVar = (qrh) iq2Var.e;
        t2h.h(qrhVar);
        qrhVar.a((kg1) kqaVar);
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void o(kqa kqaVar) {
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        hof hofVar = (hof) this.b;
        hofVar.getClass();
        jr6 jr6Var = hof.i;
        Log.w(jr6Var.a, jr6Var.d("Fail to store SessionState", new Object[0]), exc);
        hofVar.b(100);
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void r(kqa kqaVar, boolean z) {
        bsh bshVar = new bsh(new ku8(4));
        iq2 iq2Var = (iq2) this.b;
        iq2.K(iq2Var, bshVar);
        qrh qrhVar = (qrh) iq2Var.e;
        t2h.h(qrhVar);
        qrhVar.a((kg1) kqaVar);
    }

    @Override // rra
    public final void t(kqa kqaVar, int i) {
        ku8 ku8Var = new ku8(8);
        ku8Var.b = Integer.valueOf(i);
        bsh bshVar = new bsh(ku8Var);
        iq2 iq2Var = (iq2) this.b;
        iq2.K(iq2Var, bshVar);
        iq2Var.M();
    }

    @Override // rra
    public final void y(kqa kqaVar, int i) {
        ku8 ku8Var = new ku8(5);
        ku8Var.b = Integer.valueOf(i);
        bsh bshVar = new bsh(ku8Var);
        iq2 iq2Var = (iq2) this.b;
        iq2.K(iq2Var, bshVar);
        iq2Var.M();
    }

    public /* synthetic */ eff(ub5 ub5Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ eff(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ eff() {
        this.a = (byte) 7;
    }
}
