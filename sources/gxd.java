// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class gxd implements r9, bf9, sje, hgd {
    public Object a;

    public /* synthetic */ gxd(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + c());
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        n74 n74Var = (n74) this.a;
        zxe zxeVar = new zxe((TaskCompletionSource) obj2, (byte) 0);
        x9e x9eVar = (x9e) ((hbf) obj).k();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = hsd.a;
        obtain.writeStrongBinder(zxeVar);
        obtain.writeInt(1);
        n74Var.writeToParcel(obtain, 0);
        x9eVar.a(obtain, 2);
    }

    public final void b(long j) {
        long c = c();
        if (c != j) {
            if (c != -1) {
                if (c != -2) {
                    return;
                } else {
                    c = -2;
                }
            }
            StringBuilder o = np8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(c);
            throw new IOException(o.toString());
        }
    }

    public final long c() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void d(int i, Object obj, asf asfVar) {
        opf opfVar = (opf) this.a;
        opfVar.i(i, 3);
        asfVar.g((qof) obj, opfVar.a);
        opfVar.i(i, 4);
    }

    public final void e(int i, Object obj, ime imeVar) {
        k7e k7eVar = (k7e) this.a;
        k7eVar.m(i, 3);
        imeVar.f((a3e) obj, k7eVar.a);
        k7eVar.m(i, 4);
    }

    public final void f(int i, Object obj, asf asfVar) {
        qof qofVar = (qof) obj;
        opf opfVar = (opf) this.a;
        opfVar.j((i << 3) | 2);
        opfVar.j(qofVar.a(asfVar));
        asfVar.g(qofVar, opfVar.a);
    }

    @Override // hgd
    public final void g(Bitmap bitmap) {
        ((rrf) this.a).e(3, bitmap);
    }

    @Override // r9
    public final void h(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = gsd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            gsd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public final void i(int i, Object obj, ime imeVar) {
        a3e a3eVar = (a3e) obj;
        k7e k7eVar = (k7e) this.a;
        k7eVar.o((i << 3) | 2);
        k7eVar.o(a3eVar.b(imeVar));
        imeVar.f(a3eVar, k7eVar.a);
    }

    @Override // sje
    public final cme zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            sje sjeVar = ((sje[]) this.a)[i];
            if (sjeVar.zzc(cls)) {
                return sjeVar.zzb(cls);
            }
        }
        qkc.e("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // sje
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((sje[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
