// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class r6d implements de8, mh9, OnSuccessListener, t9, yle, nid {
    public final /* synthetic */ byte a;
    public Object b;

    public r6d() {
        this.a = (byte) 11;
        this.b = new ArrayDeque(16);
    }

    @Override // de8
    public final Object B(wl9 wl9Var) {
        h0a h0aVar = (h0a) this.b;
        h0aVar.a = wl9Var;
        return h0aVar;
    }

    public final void a(op9 op9Var) {
        x5c x5cVar = (x5c) this.b;
        x5cVar.b = op9Var;
        Iterator it = ((LinkedList) x5cVar.c).iterator();
        while (it.hasNext()) {
            ((sfd) it.next()).b();
        }
        ((LinkedList) x5cVar.c).clear();
    }

    @Override // mh9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 4:
                dhd dhdVar = new dhd((TaskCompletionSource) obj2);
                aid aidVar = (aid) ((ghd) obj).k();
                ri0 ri0Var = (ri0) this.b;
                Parcel e = aidVar.e();
                int i = lhd.a;
                e.writeStrongBinder(dhdVar);
                lhd.c(e, ri0Var);
                aidVar.f(e, 1);
                break;
            default:
                u74 u74Var = (u74) this.b;
                f0f f0fVar = new f0f((TaskCompletionSource) obj2, (byte) 0);
                ece eceVar = (ece) ((ndf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = oud.a;
                obtain.writeStrongBinder(f0fVar);
                obtain.writeInt(1);
                u74Var.writeToParcel(obtain, 0);
                eceVar.a(obtain, 2);
                break;
        }
    }

    public final void b() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + d());
    }

    public final void c(long j) {
        long d = d();
        if (d != j) {
            if (d != -1) {
                if (d != -2) {
                    return;
                } else {
                    d = -2;
                }
            }
            StringBuilder o = zr8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(d);
            throw new IOException(o.toString());
        }
    }

    public final long d() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void e(int i, Object obj, guf gufVar) {
        urf urfVar = (urf) this.b;
        urfVar.i(i, 3);
        gufVar.g((wqf) obj, urfVar.a);
        urfVar.i(i, 4);
    }

    @Override // nid
    public final void f(Bitmap bitmap) {
        ((xtf) this.b).e(3, bitmap);
    }

    public final void g(int i, Object obj, ooe ooeVar) {
        r9e r9eVar = (r9e) this.b;
        r9eVar.m(i, 3);
        ooeVar.a((h5e) obj, r9eVar.a);
        r9eVar.m(i, 4);
    }

    public final void h(int i, Object obj, guf gufVar) {
        wqf wqfVar = (wqf) obj;
        urf urfVar = (urf) this.b;
        urfVar.j((i << 3) | 2);
        urfVar.j(wqfVar.a(gufVar));
        gufVar.g(wqfVar, urfVar.a);
    }

    public final void i(int i, Object obj, ooe ooeVar) {
        h5e h5eVar = (h5e) obj;
        r9e r9eVar = (r9e) this.b;
        r9eVar.o((i << 3) | 2);
        r9eVar.o(h5eVar.b(ooeVar));
        ooeVar.a(h5eVar, r9eVar.a);
    }

    @Override // t9
    public final void n(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        s9 s9Var = (s9) obj;
        Intent intent = s9Var.b;
        int i = nud.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = s9Var.a;
        if (i2 != -1 || i != 0) {
            nud.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        prd prdVar = (prd) this.b;
        prdVar.h = (zha) obj;
        eb1 eb1Var = prdVar.g;
        if (eb1Var != null) {
            eb1Var.a();
        }
    }

    @Override // yle
    public final ioe zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            yle yleVar = ((yle[]) this.b)[i];
            if (yleVar.zzc(cls)) {
                return yleVar.zzb(cls);
            }
        }
        odc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // yle
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((yle[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ r6d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ r6d(fhd fhdVar, ri0 ri0Var) {
        this.a = (byte) 4;
        this.b = ri0Var;
    }

    public /* synthetic */ r6d(byte b) {
        this.a = b;
    }

    public r6d(r9e r9eVar) {
        this.a = (byte) 8;
        Charset charset = wge.a;
        this.b = r9eVar;
        r9eVar.a = this;
    }

    public r6d(urf urfVar) {
        this.a = (byte) 14;
        Charset charset = rsf.a;
        this.b = urfVar;
        urfVar.a = this;
    }
}
