// default package

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lk8 {
    public static final hc q = new hc(2);
    public final Context a;
    public final jk8 b;
    public final SparseArray c;
    public final boolean d;
    public final we3 e;
    public final xlb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final zjc i;
    public hq j = new hq();
    public zlb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public lk8(xn3 xn3Var) {
        this.a = (Context) xn3Var.d;
        jk8 jk8Var = (jk8) xn3Var.f;
        jk8Var.getClass();
        this.b = jk8Var;
        this.c = new SparseArray();
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        this.d = xn3Var.a;
        xlb xlbVar = (xlb) xn3Var.g;
        this.f = xlbVar;
        long j = xn3Var.c;
        this.h = j != -9223372036854775807L ? -j : -9223372036854775807L;
        zjc zjcVar = (zjc) xn3Var.h;
        this.i = zjcVar;
        this.e = new we3((yjc) xn3Var.e, zjcVar, xlbVar);
        this.g = new CopyOnWriteArraySet();
        new kq4(new jq4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
