// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cxa implements im7 {
    public final ArrayList a;

    public cxa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((bxa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((bxa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((bxa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        k7f.f(!z);
    }

    @Override // im7
    public final hs4 a() {
        return null;
    }

    @Override // im7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cxa.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((cxa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // im7
    public final void b(qz6 qz6Var) {
    }
}
