// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class r6b implements kt7 {
    public final ArrayList a;

    public r6b(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((q6b) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((q6b) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((q6b) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        i4h.f(!z);
    }

    @Override // kt7
    public final cx4 a() {
        return null;
    }

    @Override // kt7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r6b.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((r6b) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // kt7
    public final void b(r67 r67Var) {
    }
}
