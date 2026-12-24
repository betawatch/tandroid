// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dwf {
    public final awf a;
    public final Integer b;

    public /* synthetic */ dwf(s8b s8bVar) {
        this.a = (awf) s8bVar.b;
        this.b = (Integer) s8bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dwf)) {
            return false;
        }
        dwf dwfVar = (dwf) obj;
        return tjf.a(this.a, dwfVar.a) && tjf.a(this.b, dwfVar.b) && tjf.a(null, null) && tjf.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
