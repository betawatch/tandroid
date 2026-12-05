// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sua implements jk7 {
    public final ArrayList a;

    public sua(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((rua) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((rua) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((rua) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        q4f.f(!z);
    }

    @Override // jk7
    public final mr4 a() {
        return null;
    }

    @Override // jk7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sua.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((sua) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // jk7
    public final void b(tx6 tx6Var) {
    }
}
