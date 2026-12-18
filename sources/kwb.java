// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kwb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ kwb(b20 b20Var) {
        this.a = b20Var.a;
        this.b = b20Var.b;
        this.c = b20Var.c;
    }

    public final o2g a() {
        pp2 pp2Var = new pp2((byte) 24, false);
        Boolean bool = Boolean.FALSE;
        pp2Var.b = bool;
        pp2Var.c = Boolean.valueOf(this.a);
        pp2Var.d = Boolean.valueOf(this.b);
        pp2Var.e = bool;
        pp2Var.f = Boolean.valueOf(this.c);
        return new o2g(pp2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kwb)) {
            return false;
        }
        kwb kwbVar = (kwb) obj;
        return this.a == kwbVar.a && this.b == kwbVar.b && this.c == kwbVar.c && ghf.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
