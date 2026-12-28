// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hab {
    public final String a;
    public final String b;
    public final iab c;

    public hab(String str, String str2, iab iabVar) {
        this.a = str;
        this.b = str2;
        this.c = iabVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hab)) {
            return false;
        }
        hab habVar = (hab) obj;
        return this.a.equals(habVar.a) && this.b.equals(habVar.b) && this.c.equals(habVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
