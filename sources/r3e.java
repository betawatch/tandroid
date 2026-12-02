// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class r3e {
    public final vgf a;
    public final Boolean b;
    public final wnf c;

    public /* synthetic */ r3e(nyd nydVar) {
        this.a = (vgf) nydVar.b;
        this.b = (Boolean) nydVar.c;
        this.c = (wnf) nydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r3e)) {
            return false;
        }
        r3e r3eVar = (r3e) obj;
        return q1f.a(this.a, r3eVar.a) && q1f.a(this.b, r3eVar.b) && q1f.a(null, null) && q1f.a(this.c, r3eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
