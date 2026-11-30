// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ltd implements r9, ac9, yfe, ncd {
    public Object a;

    public /* synthetic */ ltd(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + d());
    }

    @Override // ac9
    public final void accept(Object obj, Object obj2) {
        v54 v54Var = (v54) this.a;
        gue gueVar = new gue((TaskCompletionSource) obj2, (byte) 0);
        c6e c6eVar = (c6e) ((n7f) obj).k();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = mod.a;
        obtain.writeStrongBinder(gueVar);
        obtain.writeInt(1);
        v54Var.writeToParcel(obtain, 0);
        c6eVar.a(obtain, 2);
    }

    @Override // ncd
    public final void b(Bitmap bitmap) {
        ((xnf) this.a).e(3, bitmap);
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
            StringBuilder o = km8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(d);
            throw new IOException(o.toString());
        }
    }

    public final long d() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void e(int i, Object obj, gof gofVar) {
        ulf ulfVar = (ulf) this.a;
        ulfVar.i(i, 3);
        gofVar.g((wkf) obj, ulfVar.a);
        ulfVar.i(i, 4);
    }

    public final void f(int i, Object obj, oie oieVar) {
        p3e p3eVar = (p3e) this.a;
        p3eVar.m(i, 3);
        oieVar.f((ezd) obj, p3eVar.a);
        p3eVar.m(i, 4);
    }

    public final void g(int i, Object obj, gof gofVar) {
        wkf wkfVar = (wkf) obj;
        ulf ulfVar = (ulf) this.a;
        ulfVar.j((i << 3) | 2);
        ulfVar.j(wkfVar.a(gofVar));
        gofVar.g(wkfVar, ulfVar.a);
    }

    public final void h(int i, Object obj, oie oieVar) {
        ezd ezdVar = (ezd) obj;
        p3e p3eVar = (p3e) this.a;
        p3eVar.o((i << 3) | 2);
        p3eVar.o(ezdVar.b(oieVar));
        oieVar.f(ezdVar, p3eVar.a);
    }

    @Override // r9
    public final void k(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = lod.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            lod.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // yfe
    public final iie zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            yfe yfeVar = ((yfe[]) this.a)[i];
            if (yfeVar.zzc(cls)) {
                return yfeVar.zzb(cls);
            }
        }
        n1d.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // yfe
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((yfe[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
