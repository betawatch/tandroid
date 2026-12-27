// default package

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class q5e {
    public final int a;
    public final cx4 b;
    public boolean i;
    public byte[] j;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();
    public final HashMap h = new HashMap();
    public long k = -9223372036854775807L;

    public q5e(int i, cx4 cx4Var) {
        this.a = i;
        this.b = cx4Var;
    }

    public final int a() {
        cx4 cx4Var = this.b;
        if (!vt7.i(cx4Var.t)) {
            return 90000;
        }
        int i = cx4Var.P;
        if (i != -1) {
            return i;
        }
        return 48000;
    }
}
