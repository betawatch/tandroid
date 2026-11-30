// default package

import android.graphics.Bitmap;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fge implements rhe, fed {
    public Object a;

    public /* synthetic */ fge(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + d());
    }

    @Override // fed
    public final void b(Bitmap bitmap) {
        ((ppf) this.a).e(3, bitmap);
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
            StringBuilder o = tn8.o(j, "expected non-string scope or scope ", " but found ");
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

    public final void e(int i, Object obj, ypf ypfVar) {
        mnf mnfVar = (mnf) this.a;
        mnfVar.i(i, 3);
        ypfVar.e((omf) obj, mnfVar.a);
        mnfVar.i(i, 4);
    }

    public final void f(int i, Object obj, ypf ypfVar) {
        omf omfVar = (omf) obj;
        mnf mnfVar = (mnf) this.a;
        mnfVar.j((i << 3) | 2);
        mnfVar.j(omfVar.a(ypfVar));
        ypfVar.e(omfVar, mnfVar.a);
    }

    @Override // rhe
    public final bke zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            rhe rheVar = ((rhe[]) this.a)[i];
            if (rheVar.zzc(cls)) {
                return rheVar.zzb(cls);
            }
        }
        fhc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // rhe
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((rhe[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
