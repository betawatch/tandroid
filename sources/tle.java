// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tle implements si9, doe, skd {
    public Object a;

    public /* synthetic */ tle(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + c());
    }

    @Override // si9
    public final void accept(Object obj, Object obj2) {
        l84 l84Var = (l84) this.a;
        k2f k2fVar = new k2f((TaskCompletionSource) obj2, (byte) 0);
        iee ieeVar = (iee) ((rff) obj).k();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = rwd.a;
        obtain.writeStrongBinder(k2fVar);
        obtain.writeInt(1);
        l84Var.writeToParcel(obtain, 0);
        ieeVar.a(obtain, 2);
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
            StringBuilder o = dt8.o(j, "expected non-string scope or scope ", " but found ");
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

    public final void d(int i, Object obj, lwf lwfVar) {
        ztf ztfVar = (ztf) this.a;
        ztfVar.i(i, 3);
        lwfVar.g((btf) obj, ztfVar.a);
        ztfVar.i(i, 4);
    }

    public final void e(int i, Object obj, lwf lwfVar) {
        btf btfVar = (btf) obj;
        ztf ztfVar = (ztf) this.a;
        ztfVar.j((i << 3) | 2);
        ztfVar.j(btfVar.a(lwfVar));
        lwfVar.g(btfVar, ztfVar.a);
    }

    @Override // skd
    public final void f(Bitmap bitmap) {
        ((cwf) this.a).e(3, bitmap);
    }

    @Override // doe
    public final nqe zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            doe doeVar = ((doe[]) this.a)[i];
            if (doeVar.zzc(cls)) {
                return doeVar.zzb(cls);
            }
        }
        pfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // doe
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((doe[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
