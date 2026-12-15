// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b8e {
    public final elf a;
    public final Boolean b;
    public final gsf c;

    public /* synthetic */ b8e(byd bydVar) {
        this.a = (elf) bydVar.b;
        this.b = (Boolean) bydVar.c;
        this.c = (gsf) bydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b8e)) {
            return false;
        }
        b8e b8eVar = (b8e) obj;
        return j6f.a(this.a, b8eVar.a) && j6f.a(this.b, b8eVar.b) && j6f.a(null, null) && j6f.a(this.c, b8eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
