// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class nsa implements ej7 {
    public final ArrayList a;

    public nsa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((msa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((msa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((msa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        y1f.f(!z);
    }

    @Override // ej7
    public final jq4 a() {
        return null;
    }

    @Override // ej7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nsa.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((nsa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // ej7
    public final void b(ow6 ow6Var) {
    }
}
