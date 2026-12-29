// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ovf implements p5a, xg8, pj9, OnSuccessListener, s9, heh, dbg {
    public final /* synthetic */ byte a;
    public Object b;

    public ovf(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = new ArrayDeque(16);
                break;
        }
    }

    @Override // p5a
    public final sp6 X0() {
        return null;
    }

    @Override // dbg
    public final void a(Bitmap bitmap) {
        ((emi) this.b).e(3, bitmap);
    }

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        byte b = 0;
        switch (this.a) {
            case 5:
                u9g u9gVar = new u9g((TaskCompletionSource) obj2);
                rag ragVar = (rag) ((x9g) obj).k();
                hj0 hj0Var = (hj0) this.b;
                Parcel e = ragVar.e();
                int i = cag.a;
                e.writeStrongBinder(u9gVar);
                cag.c(e, hj0Var);
                ragVar.f(e, 1);
                break;
            case 10:
                t84 t84Var = (t84) this.b;
                nsh nshVar = new nsh((TaskCompletionSource) obj2, b);
                n4h n4hVar = (n4h) ((t5i) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = ymg.a;
                obtain.writeStrongBinder(nshVar);
                obtain.writeInt(1);
                t84Var.writeToParcel(obtain, 0);
                n4hVar.a(obtain, 2);
                break;
            default:
                GetCredentialRequest getCredentialRequest = (GetCredentialRequest) this.b;
                ty5 ty5Var = new ty5((TaskCompletionSource) obj2, (byte) 1);
                bq5 bq5Var = (bq5) ((rs5) obj).k();
                up upVar = new up(new zr2(-1, -1, 0, true), false);
                upVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i3 = qmg.a;
                obtain2.writeStrongBinder(ty5Var);
                qmg.b(obtain2, getCredentialRequest);
                qmg.b(obtain2, upVar);
                ((zp5) bq5Var).a(obtain2, 1);
                break;
        }
    }

    public final void b(sbg sbgVar) {
        us2 us2Var = (us2) this.b;
        us2Var.a = sbgVar;
        Iterator it = ((LinkedList) us2Var.b).iterator();
        while (it.hasNext()) {
            ((h8g) it.next()).b();
        }
        ((LinkedList) us2Var.b).clear();
    }

    public final void c() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + e());
    }

    public final void d(long j) {
        long e = e();
        if (e != j) {
            if (e != -1) {
                if (e != -2) {
                    return;
                } else {
                    e = -2;
                }
            }
            StringBuilder o = nu8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(e);
            throw new IOException(o.toString());
        }
    }

    public final long e() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    @Override // xg8
    public final Object f(do9 do9Var) {
        p2a p2aVar = (p2a) this.b;
        p2aVar.a = do9Var;
        return p2aVar;
    }

    public final void g(int i, Object obj, nmi nmiVar) {
        bki bkiVar = (bki) this.b;
        bkiVar.i(i, 3);
        nmiVar.d((dji) obj, bkiVar.a);
        bkiVar.i(i, 4);
    }

    public final void h(int i, Object obj, wgh wghVar) {
        a2h a2hVar = (a2h) this.b;
        a2hVar.m(i, 3);
        wghVar.a((qxg) obj, a2hVar.a);
        a2hVar.m(i, 4);
    }

    public final void i(int i, Object obj, nmi nmiVar) {
        dji djiVar = (dji) obj;
        bki bkiVar = (bki) this.b;
        bkiVar.j((i << 3) | 2);
        bkiVar.j(djiVar.a(nmiVar));
        nmiVar.d(djiVar, bkiVar.a);
    }

    public final void j(int i, Object obj, wgh wghVar) {
        qxg qxgVar = (qxg) obj;
        a2h a2hVar = (a2h) this.b;
        a2hVar.o((i << 3) | 2);
        a2hVar.o(qxgVar.b(wghVar));
        wghVar.a(qxgVar, a2hVar.a);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        xjg xjgVar = (xjg) this.b;
        xjgVar.h = (hka) obj;
        kb1 kb1Var = xjgVar.g;
        if (kb1Var != null) {
            kb1Var.a();
        }
    }

    @Override // p5a
    public final void q(int i) {
        pvf pvfVar = (pvf) this.b;
        if (pvfVar.r || i != pvfVar.N) {
            return;
        }
        pvfVar.r0(pvfVar.R.getText().toString().trim());
    }

    @Override // p5a
    public final boolean q1(int i) {
        return true;
    }

    @Override // p5a
    public final sp6 t0() {
        return null;
    }

    @Override // s9
    public final void v(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        r9 r9Var = (r9) obj;
        Intent intent = r9Var.b;
        int i = xmg.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.R;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = r9Var.a;
        if (i2 != -1 || i != 0) {
            xmg.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // heh
    public final qgh zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            heh hehVar = ((heh[]) this.b)[i];
            if (hehVar.zzc(cls)) {
                return hehVar.zzb(cls);
            }
        }
        xwf.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // heh
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((heh[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ ovf(w9g w9gVar, hj0 hj0Var) {
        this.a = (byte) 5;
        this.b = hj0Var;
    }

    public /* synthetic */ ovf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ovf(a2h a2hVar) {
        this.a = (byte) 9;
        Charset charset = f9h.a;
        this.b = a2hVar;
        a2hVar.a = this;
    }

    public ovf(bki bkiVar) {
        this.a = (byte) 15;
        Charset charset = yki.a;
        this.b = bkiVar;
        bkiVar.a = this;
    }

    @Override // p5a
    public final void H1(ArrayList arrayList) {
    }
}
