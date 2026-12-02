// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class b2f {
    public final r1f a;
    public final Integer b;

    public /* synthetic */ b2f(jpb jpbVar) {
        this.a = (r1f) jpbVar.b;
        this.b = (Integer) jpbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b2f)) {
            return false;
        }
        b2f b2fVar = (b2f) obj;
        return q1f.a(this.a, b2fVar.a) && q1f.a(this.b, b2fVar.b) && q1f.a(null, null) && q1f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
