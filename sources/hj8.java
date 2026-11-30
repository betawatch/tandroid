// default package

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hj8 {
    public static final ic q = new ic(2);
    public final Context a;
    public final fj8 b;
    public final SparseArray c;
    public final boolean d;
    public final be3 e;
    public final skb f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final uic i;
    public iq j = new iq();
    public ukb k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public hj8(en3 en3Var) {
        this.a = (Context) en3Var.d;
        fj8 fj8Var = (fj8) en3Var.f;
        fj8Var.getClass();
        this.b = fj8Var;
        this.c = new SparseArray();
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        this.d = en3Var.a;
        skb skbVar = (skb) en3Var.g;
        this.f = skbVar;
        long j = en3Var.c;
        this.h = j != -9223372036854775807L ? -j : -9223372036854775807L;
        uic uicVar = (uic) en3Var.h;
        this.i = uicVar;
        this.e = new be3((tic) en3Var.e, uicVar, skbVar);
        this.g = new CopyOnWriteArraySet();
        new np4(new mp4());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
