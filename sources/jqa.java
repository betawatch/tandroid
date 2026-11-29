// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jqa implements wh7 {
    public final ArrayList a;

    public jqa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((iqa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((iqa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((iqa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        kze.f(!z);
    }

    @Override // wh7
    public final np4 a() {
        return null;
    }

    @Override // wh7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jqa.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((jqa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // wh7
    public final void b(jv6 jv6Var) {
    }
}
