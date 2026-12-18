// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hud implements yo {
    public static final hud c;
    public final boolean a;
    public final String b;

    static {
        iga igaVar = new iga((byte) 17, false);
        igaVar.b = Boolean.FALSE;
        c = new hud(igaVar);
    }

    public hud(iga igaVar) {
        this.a = ((Boolean) igaVar.b).booleanValue();
        this.b = (String) igaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hud)) {
            return false;
        }
        hud hudVar = (hud) obj;
        return ghf.a(null, null) && this.a == hudVar.a && ghf.a(this.b, hudVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
