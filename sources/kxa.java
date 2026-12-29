// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kxa implements mn7 {
    public final ArrayList a;

    public kxa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((jxa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((jxa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((jxa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        wyh.f(!z);
    }

    @Override // mn7
    public final et4 a() {
        return null;
    }

    @Override // mn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kxa.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((kxa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // mn7
    public final void b(a17 a17Var) {
    }
}
