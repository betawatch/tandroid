// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class edd implements wn {
    public static final edd c;
    public final boolean a;
    public final String b;

    static {
        ylc ylcVar = new ylc((byte) 7, false);
        ylcVar.b = Boolean.FALSE;
        c = new edd(ylcVar);
    }

    public edd(ylc ylcVar) {
        this.a = ((Boolean) ylcVar.b).booleanValue();
        this.b = (String) ylcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof edd)) {
            return false;
        }
        edd eddVar = (edd) obj;
        return nze.a(null, null) && this.a == eddVar.a && nze.a(this.b, eddVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
