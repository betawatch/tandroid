// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fta implements xj7 {
    public final ArrayList a;

    public fta(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((eta) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((eta) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((eta) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        v2f.f(!z);
    }

    @Override // xj7
    public final cr4 a() {
        return null;
    }

    @Override // xj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fta.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((fta) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // xj7
    public final void b(hx6 hx6Var) {
    }
}
