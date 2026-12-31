// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c4i {
    public final s3i a;
    public final Integer b;

    public /* synthetic */ c4i(rpg rpgVar) {
        this.a = (s3i) rpgVar.b;
        this.b = (Integer) rpgVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c4i)) {
            return false;
        }
        c4i c4iVar = (c4i) obj;
        return t5i.a(this.a, c4iVar.a) && t5i.a(this.b, c4iVar.b) && t5i.a(null, null) && t5i.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
