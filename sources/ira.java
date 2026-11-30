// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ira implements di7 {
    public final ArrayList a;

    public ira(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((hra) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((hra) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((hra) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        u0f.f(!z);
    }

    @Override // di7
    public final np4 a() {
        return null;
    }

    @Override // di7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ira.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ira) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // di7
    public final void b(rv6 rv6Var) {
    }
}
