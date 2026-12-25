// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lvd implements yp {
    public static final lvd c;
    public final boolean a;
    public final String b;

    static {
        t7b t7bVar = new t7b((byte) 14, false);
        t7bVar.b = Boolean.FALSE;
        c = new lvd(t7bVar);
    }

    public lvd(t7b t7bVar) {
        this.a = ((Boolean) t7bVar.b).booleanValue();
        this.b = (String) t7bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lvd)) {
            return false;
        }
        lvd lvdVar = (lvd) obj;
        return lif.a(null, null) && this.a == lvdVar.a && lif.a(this.b, lvdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
