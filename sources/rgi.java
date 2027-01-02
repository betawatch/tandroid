// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rgi {
    public final ogi a;
    public final Integer b;

    public /* synthetic */ rgi(slg slgVar) {
        this.a = (ogi) slgVar.a;
        this.b = (Integer) slgVar.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rgi)) {
            return false;
        }
        rgi rgiVar = (rgi) obj;
        return y5i.a(this.a, rgiVar.a) && y5i.a(this.b, rgiVar.b) && y5i.a(null, null) && y5i.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
