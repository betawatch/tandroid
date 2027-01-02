// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v3i {
    public final l3i a;
    public final Integer b;

    public /* synthetic */ v3i(ubg ubgVar) {
        this.a = (l3i) ubgVar.b;
        this.b = (Integer) ubgVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v3i)) {
            return false;
        }
        v3i v3iVar = (v3i) obj;
        return y5i.a(this.a, v3iVar.a) && y5i.a(this.b, v3iVar.b) && y5i.a(null, null) && y5i.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
