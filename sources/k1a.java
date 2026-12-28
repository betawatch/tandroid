// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k1a extends la {
    public final m1a c;
    public final String d;

    public k1a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        m1a m1aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || k1a.class != obj.getClass()) {
            return false;
        }
        k1a k1aVar = (k1a) obj;
        if (this.a != k1aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, k1aVar.d);
        }
        m1a m1aVar2 = this.c;
        return m1aVar2 == null || (m1aVar = k1aVar.c) == null || m1aVar2.d == m1aVar.d;
    }

    public k1a(m1a m1aVar) {
        super(2, false);
        this.c = m1aVar;
    }

    public k1a(int i) {
        super(i, false);
        this.c = null;
    }
}
