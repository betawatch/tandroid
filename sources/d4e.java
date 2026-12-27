// default package

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d4e {
    public final int a;
    public final bx4 b;
    public boolean i;
    public byte[] j;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();
    public final HashMap h = new HashMap();
    public long k = -9223372036854775807L;

    public d4e(int i, bx4 bx4Var) {
        this.a = i;
        this.b = bx4Var;
    }

    public final int a() {
        bx4 bx4Var = this.b;
        if (!ht7.i(bx4Var.t)) {
            return 90000;
        }
        int i = bx4Var.P;
        if (i != -1) {
            return i;
        }
        return 48000;
    }
}
