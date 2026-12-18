// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u9a extends na {
    public final w9a c;
    public final String d;

    public u9a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        w9a w9aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || u9a.class != obj.getClass()) {
            return false;
        }
        u9a u9aVar = (u9a) obj;
        if (this.a != u9aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, u9aVar.d);
        }
        w9a w9aVar2 = this.c;
        return w9aVar2 == null || (w9aVar = u9aVar.c) == null || w9aVar2.d == w9aVar.d;
    }

    public u9a(w9a w9aVar) {
        super(2, false);
        this.c = w9aVar;
    }

    public u9a(int i) {
        super(i, false);
        this.c = null;
    }
}
