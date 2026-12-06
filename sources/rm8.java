// default package

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rm8 {
    public static final sc q = new sc(2);
    public final Context a;
    public final pm8 b;
    public final SparseArray c;
    public final boolean d;
    public final vf3 e;
    public final mob f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final smc i;
    public ar j = new ar();
    public oob k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public rm8(yo3 yo3Var) {
        this.a = (Context) yo3Var.d;
        pm8 pm8Var = (pm8) yo3Var.f;
        pm8Var.getClass();
        this.b = pm8Var;
        this.c = new SparseArray();
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        this.d = yo3Var.a;
        mob mobVar = (mob) yo3Var.g;
        this.f = mobVar;
        long j = yo3Var.c;
        this.h = j != -9223372036854775807L ? -j : -9223372036854775807L;
        smc smcVar = (smc) yo3Var.h;
        this.i = smcVar;
        this.e = new vf3((rmc) yo3Var.e, smcVar, mobVar);
        this.g = new CopyOnWriteArraySet();
        new or4(new nr4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
