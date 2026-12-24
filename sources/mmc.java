// default package

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mmc {
    public final int a;
    public final ix4 b;
    public boolean i;
    public byte[] j;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();
    public final HashMap h = new HashMap();
    public long k = -9223372036854775807L;

    public mmc(int i, ix4 ix4Var) {
        this.a = i;
        this.b = ix4Var;
    }

    public final int a() {
        ix4 ix4Var = this.b;
        if (!zt7.i(ix4Var.t)) {
            return 90000;
        }
        int i = ix4Var.P;
        if (i != -1) {
            return i;
        }
        return 48000;
    }
}
