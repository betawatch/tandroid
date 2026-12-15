// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class rle implements ri9, boe, qkd {
    public Object a;

    public /* synthetic */ rle(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + c());
    }

    @Override // ri9
    public final void accept(Object obj, Object obj2) {
        k84 k84Var = (k84) this.a;
        i2f i2fVar = new i2f((TaskCompletionSource) obj2, (byte) 0);
        gee geeVar = (gee) ((pff) obj).k();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = pwd.a;
        obtain.writeStrongBinder(i2fVar);
        obtain.writeInt(1);
        k84Var.writeToParcel(obtain, 0);
        geeVar.a(obtain, 2);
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
            StringBuilder o = ct8.o(j, "expected non-string scope or scope ", " but found ");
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

    public final void d(int i, Object obj, jwf jwfVar) {
        xtf xtfVar = (xtf) this.a;
        xtfVar.i(i, 3);
        jwfVar.g((zsf) obj, xtfVar.a);
        xtfVar.i(i, 4);
    }

    public final void e(int i, Object obj, jwf jwfVar) {
        zsf zsfVar = (zsf) obj;
        xtf xtfVar = (xtf) this.a;
        xtfVar.j((i << 3) | 2);
        xtfVar.j(zsfVar.a(jwfVar));
        jwfVar.g(zsfVar, xtfVar.a);
    }

    @Override // qkd
    public final void f(Bitmap bitmap) {
        ((awf) this.a).e(3, bitmap);
    }

    @Override // boe
    public final lqe zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            boe boeVar = ((boe[]) this.a)[i];
            if (boeVar.zzc(cls)) {
                return boeVar.zzb(cls);
            }
        }
        nfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // boe
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((boe[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
