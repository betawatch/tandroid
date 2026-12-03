// default package

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dl8 {
    public static final pc q = new pc(2);
    public final Context a;
    public final bl8 b;
    public final SparseArray c;
    public final boolean d;
    public final pf3 e;
    public final rmb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final xkc i;
    public uq j = new uq();
    public tmb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public dl8(ro3 ro3Var) {
        this.a = (Context) ro3Var.d;
        bl8 bl8Var = (bl8) ro3Var.f;
        bl8Var.getClass();
        this.b = bl8Var;
        this.c = new SparseArray();
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        this.d = ro3Var.a;
        rmb rmbVar = (rmb) ro3Var.g;
        this.f = rmbVar;
        long j = ro3Var.c;
        this.h = j != -9223372036854775807L ? -j : -9223372036854775807L;
        xkc xkcVar = (xkc) ro3Var.h;
        this.i = xkcVar;
        this.e = new pf3((wkc) ro3Var.e, xkcVar, rmbVar);
        this.g = new CopyOnWriteArraySet();
        new dr4(new cr4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
