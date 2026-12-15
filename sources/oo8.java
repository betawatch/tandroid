// default package

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class oo8 {
    public static final tc q = new tc(2);
    public final Context a;
    public final mo8 b;
    public final SparseArray c;
    public final boolean d;
    public final lg3 e;
    public final pqb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final xoc i;
    public ir j = new ir();
    public rqb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public oo8(np3 np3Var) {
        this.a = (Context) np3Var.d;
        mo8 mo8Var = (mo8) np3Var.f;
        mo8Var.getClass();
        this.b = mo8Var;
        this.c = new SparseArray();
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        this.d = np3Var.a;
        pqb pqbVar = (pqb) np3Var.g;
        this.f = pqbVar;
        long j = np3Var.c;
        this.h = j != -9223372036854775807L ? -j : -9223372036854775807L;
        xoc xocVar = (xoc) np3Var.h;
        this.i = xocVar;
        this.e = new lg3((woc) np3Var.e, xocVar, pqbVar);
        this.g = new CopyOnWriteArraySet();
        new fs4(new es4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
