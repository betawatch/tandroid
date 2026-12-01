// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class msa implements ej7 {
    public final ArrayList a;

    public msa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((lsa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((lsa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((lsa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        x1f.f(!z);
    }

    @Override // ej7
    public final kq4 a() {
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
        if (obj == null || msa.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((msa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // ej7
    public final void b(pw6 pw6Var) {
    }
}
