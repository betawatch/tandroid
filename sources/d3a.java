// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d3a extends la {
    public final f3a c;
    public final String d;

    public d3a(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        f3a f3aVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || d3a.class != obj.getClass()) {
            return false;
        }
        d3a d3aVar = (d3a) obj;
        if (this.a != d3aVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, d3aVar.d);
        }
        f3a f3aVar2 = this.c;
        return f3aVar2 == null || (f3aVar = d3aVar.c) == null || f3aVar2.d == f3aVar.d;
    }

    public d3a(f3a f3aVar) {
        super(2, false);
        this.c = f3aVar;
    }

    public d3a(int i) {
        super(i, false);
        this.c = null;
    }
}
