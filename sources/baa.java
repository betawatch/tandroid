// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class baa extends na {
    public final daa c;
    public final String d;

    public baa(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        daa daaVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || baa.class != obj.getClass()) {
            return false;
        }
        baa baaVar = (baa) obj;
        if (this.a != baaVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, baaVar.d);
        }
        daa daaVar2 = this.c;
        return daaVar2 == null || (daaVar = baaVar.c) == null || daaVar2.d == daaVar.d;
    }

    public baa(daa daaVar) {
        super(2, false);
        this.c = daaVar;
    }

    public baa(int i) {
        super(i, false);
        this.c = null;
    }
}
