// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class iq {
    public final int a;
    public final bq b;
    public final yp c;
    public final String d;

    public iq(bq bqVar, yp ypVar, String str) {
        this.b = bqVar;
        this.c = ypVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{bqVar, ypVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iq)) {
            return false;
        }
        iq iqVar = (iq) obj;
        return tjf.a(this.b, iqVar.b) && tjf.a(this.c, iqVar.c) && tjf.a(this.d, iqVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
