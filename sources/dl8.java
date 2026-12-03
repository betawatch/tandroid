// default package

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class dl8 {
    public static final qc q = new qc(2);
    public final Context a;
    public final bl8 b;
    public final SparseArray c;
    public final boolean d;
    public final qf3 e;
    public final rmb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final xkc i;
    public vq j = new vq();
    public tmb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public dl8(so3 so3Var) {
        this.a = (Context) so3Var.d;
        bl8 bl8Var = (bl8) so3Var.f;
        bl8Var.getClass();
        this.b = bl8Var;
        this.c = new SparseArray();
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        this.d = so3Var.a;
        rmb rmbVar = (rmb) so3Var.g;
        this.f = rmbVar;
        long j = so3Var.c;
        this.h = j != -9223372036854775807L ? -j : -9223372036854775807L;
        xkc xkcVar = (xkc) so3Var.h;
        this.i = xkcVar;
        this.e = new qf3((wkc) so3Var.e, xkcVar, rmbVar);
        this.g = new CopyOnWriteArraySet();
        new er4(new dr4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
