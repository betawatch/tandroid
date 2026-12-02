// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class l0e {
    public final g4f a;
    public final Boolean b;
    public final t8f c;

    public /* synthetic */ l0e(nyd nydVar) {
        this.a = (g4f) nydVar.b;
        this.b = (Boolean) nydVar.c;
        this.c = (t8f) nydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l0e)) {
            return false;
        }
        l0e l0eVar = (l0e) obj;
        return q1f.a(this.a, l0eVar.a) && q1f.a(this.b, l0eVar.b) && q1f.a(null, null) && q1f.a(this.c, l0eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
