// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class eza implements nn7 {
    public final ArrayList a;

    public eza(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((dza) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((dza) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((dza) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        vaf.f(!z);
    }

    @Override // nn7
    public final is4 a() {
        return null;
    }

    @Override // nn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eza.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((eza) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // nn7
    public final void b(v07 v07Var) {
    }
}
