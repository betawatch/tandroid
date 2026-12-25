// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jge {
    public final dkf a;
    public final Boolean b;
    public final oof c;

    public /* synthetic */ jge(x3e x3eVar) {
        this.a = (dkf) x3eVar.b;
        this.b = (Boolean) x3eVar.c;
        this.c = (oof) x3eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jge)) {
            return false;
        }
        jge jgeVar = (jge) obj;
        return lif.a(this.a, jgeVar.a) && lif.a(this.b, jgeVar.b) && lif.a(null, null) && lif.a(this.c, jgeVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
