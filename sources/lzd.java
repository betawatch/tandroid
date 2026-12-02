// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class lzd {
    public final i3f a;
    public final Boolean b;
    public final t7f c;

    public /* synthetic */ lzd(nxd nxdVar) {
        this.a = (i3f) nxdVar.b;
        this.b = (Boolean) nxdVar.c;
        this.c = (t7f) nxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lzd)) {
            return false;
        }
        lzd lzdVar = (lzd) obj;
        return s0f.a(this.a, lzdVar.a) && s0f.a(this.b, lzdVar.b) && s0f.a(null, null) && s0f.a(this.c, lzdVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
