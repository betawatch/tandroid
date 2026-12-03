// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class gta implements yj7 {
    public final ArrayList a;

    public gta(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((fta) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((fta) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((fta) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        v2f.f(!z);
    }

    @Override // yj7
    public final er4 a() {
        return null;
    }

    @Override // yj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gta.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((gta) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // yj7
    public final void b(jx6 jx6Var) {
    }
}
