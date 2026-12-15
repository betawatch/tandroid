// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g2a extends na {
    public final i2a c;
    public final String d;

    public g2a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        i2a i2aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || g2a.class != obj.getClass()) {
            return false;
        }
        g2a g2aVar = (g2a) obj;
        if (this.a != g2aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, g2aVar.d);
        }
        i2a i2aVar2 = this.c;
        return i2aVar2 == null || (i2aVar = g2aVar.c) == null || i2aVar2.d == i2aVar.d;
    }

    public g2a(i2a i2aVar) {
        super(2, false);
        this.c = i2aVar;
    }

    public g2a(int i) {
        super(i, false);
        this.c = null;
    }
}
