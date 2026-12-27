// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s5b implements ws7 {
    public final ArrayList a;

    public s5b(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((r5b) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((r5b) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((r5b) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        v2h.f(!z);
    }

    @Override // ws7
    public final bx4 a() {
        return null;
    }

    @Override // ws7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s5b.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((s5b) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // ws7
    public final void b(d67 d67Var) {
    }
}
