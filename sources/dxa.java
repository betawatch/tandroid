// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dxa implements jm7 {
    public final ArrayList a;

    public dxa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((cxa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((cxa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((cxa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        m7f.f(!z);
    }

    @Override // jm7
    public final is4 a() {
        return null;
    }

    @Override // jm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dxa.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((dxa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // jm7
    public final void b(rz6 rz6Var) {
    }
}
