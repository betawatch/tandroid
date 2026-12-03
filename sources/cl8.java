// default package

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cl8 {
    public static final pc q = new pc(2);
    public final Context a;
    public final al8 b;
    public final SparseArray c;
    public final boolean d;
    public final pf3 e;
    public final qmb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final wkc i;
    public uq j = new uq();
    public smb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public cl8(ro3 ro3Var) {
        this.a = (Context) ro3Var.d;
        al8 al8Var = (al8) ro3Var.f;
        al8Var.getClass();
        this.b = al8Var;
        this.c = new SparseArray();
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        this.d = ro3Var.a;
        qmb qmbVar = (qmb) ro3Var.g;
        this.f = qmbVar;
        long j = ro3Var.c;
        this.h = j != -9223372036854775807L ? -j : -9223372036854775807L;
        wkc wkcVar = (wkc) ro3Var.h;
        this.i = wkcVar;
        this.e = new pf3((vkc) ro3Var.e, wkcVar, qmbVar);
        this.g = new CopyOnWriteArraySet();
        new cr4(new br4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
