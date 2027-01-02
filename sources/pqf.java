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
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pqf implements iv9, j98, ma9, OnSuccessListener, u9, olh, nig {
    public final /* synthetic */ byte a;
    public Object b;

    public pqf(byte b) {
        this.a = b;
        switch (b) {
            case 13:
                this.b = new ArrayDeque(16);
                break;
        }
    }

    @Override // u9
    public final void H(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = fug.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.R;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            fug.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // iv9
    public final xj6 J0() {
        return null;
    }

    @Override // iv9
    public final boolean X1(int i) {
        return true;
    }

    public final jqf a(Class cls) {
        String str;
        String a;
        xh2 a2 = m99.a(cls);
        mlf mlfVar = (mlf) this.b;
        Map map = xh2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = qmh.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = qmh.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return mlfVar.e(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        ld6.l("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        byte b = 0;
        switch (this.a) {
            case 6:
                ehg ehgVar = new ehg((TaskCompletionSource) obj2);
                big bigVar = (big) ((hhg) obj).k();
                aj0 aj0Var = (aj0) this.b;
                Parcel e = bigVar.e();
                int i = mhg.a;
                e.writeStrongBinder(ehgVar);
                mhg.c(e, aj0Var);
                bigVar.f(e, 1);
                break;
            case 11:
                a54 a54Var = (a54) this.b;
                uzh uzhVar = new uzh((TaskCompletionSource) obj2, b);
                ubh ubhVar = (ubh) ((bdi) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = gug.a;
                obtain.writeStrongBinder(uzhVar);
                obtain.writeInt(1);
                a54Var.writeToParcel(obtain, 0);
                ubhVar.a(obtain, 2);
                break;
            default:
                GetCredentialRequest getCredentialRequest = (GetCredentialRequest) this.b;
                kt5 kt5Var = new kt5((TaskCompletionSource) obj2, (byte) 1);
                xk5 xk5Var = (xk5) ((mn5) obj).k();
                wp wpVar = new wp(new np2(-1, -1, 0, true), false);
                wpVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i3 = ytg.a;
                obtain2.writeStrongBinder(kt5Var);
                ytg.b(obtain2, getCredentialRequest);
                ytg.b(obtain2, wpVar);
                ((vk5) xk5Var).a(obtain2, 1);
                break;
        }
    }

    public final void b(mlf mlfVar) {
        iq2 iq2Var = (iq2) this.b;
        iq2Var.a = mlfVar;
        Iterator it = ((LinkedList) iq2Var.b).iterator();
        while (it.hasNext()) {
            ((tfg) it.next()).b();
        }
        ((LinkedList) iq2Var.b).clear();
    }

    public final void c() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + g());
    }

    @Override // nig
    public final void d(Bitmap bitmap) {
        ((iti) this.b).e(3, bitmap);
    }

    @Override // j98
    public final Object e(ve9 ve9Var) {
        js9 js9Var = (js9) this.b;
        js9Var.a = ve9Var;
        return js9Var;
    }

    public final void f(long j) {
        long g = g();
        if (g != j) {
            if (g != -1) {
                if (g != -2) {
                    return;
                } else {
                    g = -2;
                }
            }
            StringBuilder o = qm8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(g);
            throw new IOException(o.toString());
        }
    }

    public final long g() {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void h(int i, Object obj, rti rtiVar) {
        fri friVar = (fri) this.b;
        friVar.i(i, 3);
        rtiVar.b((hqi) obj, friVar.a);
        friVar.i(i, 4);
    }

    public final void i(int i, Object obj, doh dohVar) {
        h9h h9hVar = (h9h) this.b;
        h9hVar.m(i, 3);
        dohVar.f((x4h) obj, h9hVar.a);
        h9hVar.m(i, 4);
    }

    public final void j(int i, Object obj, rti rtiVar) {
        hqi hqiVar = (hqi) obj;
        fri friVar = (fri) this.b;
        friVar.j((i << 3) | 2);
        friVar.j(hqiVar.a(rtiVar));
        rtiVar.b(hqiVar, friVar.a);
    }

    public final void k(int i, Object obj, doh dohVar) {
        x4h x4hVar = (x4h) obj;
        h9h h9hVar = (h9h) this.b;
        h9hVar.o((i << 3) | 2);
        h9hVar.o(x4hVar.b(dohVar));
        dohVar.f(x4hVar, h9hVar.a);
    }

    @Override // iv9
    public final xj6 o1() {
        return null;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        grg grgVar = (grg) this.b;
        grgVar.h = (m9a) obj;
        pa1 pa1Var = grgVar.g;
        if (pa1Var != null) {
            pa1Var.a();
        }
    }

    @Override // iv9
    public final void x(int i) {
        j3g j3gVar = (j3g) this.b;
        if (j3gVar.r || i != j3gVar.N) {
            return;
        }
        j3gVar.r0(j3gVar.R.getText().toString().trim());
    }

    @Override // olh
    public final xnh zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            olh olhVar = ((olh[]) this.b)[i];
            if (olhVar.zzc(cls)) {
                return olhVar.zzb(cls);
            }
        }
        o4g.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // olh
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((olh[]) this.b)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ pqf(ghg ghgVar, aj0 aj0Var) {
        this.a = (byte) 6;
        this.b = aj0Var;
    }

    public /* synthetic */ pqf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public pqf(h9h h9hVar) {
        this.a = (byte) 10;
        Charset charset = mgh.a;
        this.b = h9hVar;
        h9hVar.a = this;
    }

    public pqf(fri friVar) {
        this.a = (byte) 16;
        Charset charset = csi.a;
        this.b = friVar;
        friVar.a = this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pqf(qqf qqfVar, nqf nqfVar) {
        this(qqfVar, nqfVar, g13.b);
        this.a = (byte) 0;
        qqfVar.getClass();
    }

    @Override // iv9
    public final void L2(ArrayList arrayList) {
    }

    public pqf(qqf qqfVar, nqf nqfVar, i13 i13Var) {
        this.a = (byte) 0;
        qqfVar.getClass();
        nqfVar.getClass();
        i13Var.getClass();
        this.b = new mlf(qqfVar, nqfVar, i13Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pqf(vp4 vp4Var) {
        this(vp4Var.f(), vp4Var.c(), vp4Var.d());
        this.a = (byte) 0;
        vp4Var.getClass();
    }
}
