// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d2a extends na {
    public final f2a c;
    public final String d;

    public d2a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        f2a f2aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || d2a.class != obj.getClass()) {
            return false;
        }
        d2a d2aVar = (d2a) obj;
        if (this.a != d2aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, d2aVar.d);
        }
        f2a f2aVar2 = this.c;
        return f2aVar2 == null || (f2aVar = d2aVar.c) == null || f2aVar2.d == f2aVar.d;
    }

    public d2a(f2a f2aVar) {
        super(2, false);
        this.c = f2aVar;
    }

    public d2a(int i) {
        super(i, false);
        this.c = null;
    }
}
