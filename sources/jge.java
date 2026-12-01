// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class jge implements le9, tie, ifd {
    public Object a;

    public /* synthetic */ jge(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + d());
    }

    @Override // le9
    public final void accept(Object obj, Object obj2) {
        t64 t64Var = (t64) this.a;
        bxe bxeVar = new bxe((TaskCompletionSource) obj2, (byte) 0);
        y8e y8eVar = (y8e) ((haf) obj).k();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = hrd.a;
        obtain.writeStrongBinder(bxeVar);
        obtain.writeInt(1);
        t64Var.writeToParcel(obtain, 0);
        y8eVar.a(obtain, 2);
    }

    public final void b(long j) {
        long d = d();
        if (d != j) {
            if (d != -1) {
                if (d != -2) {
                    return;
                } else {
                    d = -2;
                }
            }
            StringBuilder o = yo8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(d);
            throw new IOException(o.toString());
        }
    }

    @Override // ifd
    public final void c(Bitmap bitmap) {
        ((rqf) this.a).e(3, bitmap);
    }

    public final long d() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void e(int i, Object obj, arf arfVar) {
        oof oofVar = (oof) this.a;
        oofVar.i(i, 3);
        arfVar.g((qnf) obj, oofVar.a);
        oofVar.i(i, 4);
    }

    public final void f(int i, Object obj, arf arfVar) {
        qnf qnfVar = (qnf) obj;
        oof oofVar = (oof) this.a;
        oofVar.j((i << 3) | 2);
        oofVar.j(qnfVar.a(arfVar));
        arfVar.g(qnfVar, oofVar.a);
    }

    @Override // tie
    public final dle zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            tie tieVar = ((tie[]) this.a)[i];
            if (tieVar.zzc(cls)) {
                return tieVar.zzb(cls);
            }
        }
        kic.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // tie
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((tie[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
