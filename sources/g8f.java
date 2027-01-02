// default package

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g8f {
    public final int a;
    public final wo4 b;
    public boolean i;
    public byte[] j;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();
    public final HashMap h = new HashMap();
    public long k = -9223372036854775807L;

    public g8f(int i, wo4 wo4Var) {
        this.a = i;
        this.b = wo4Var;
    }

    public final int a() {
        wo4 wo4Var = this.b;
        if (!ch7.i(wo4Var.t)) {
            return 90000;
        }
        int i = wo4Var.P;
        if (i != -1) {
            return i;
        }
        return 48000;
    }
}
