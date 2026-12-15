// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class a2a extends na {
    public final c2a c;
    public final String d;

    public a2a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        c2a c2aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || a2a.class != obj.getClass()) {
            return false;
        }
        a2a a2aVar = (a2a) obj;
        if (this.a != a2aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, a2aVar.d);
        }
        c2a c2aVar2 = this.c;
        return c2aVar2 == null || (c2aVar = a2aVar.c) == null || c2aVar2.d == c2aVar.d;
    }

    public a2a(c2a c2aVar) {
        super(2, false);
        this.c = c2aVar;
    }

    public a2a(int i) {
        super(i, false);
        this.c = null;
    }
}
