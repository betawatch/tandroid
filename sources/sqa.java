// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sqa implements gj7 {
    public final ArrayList a;

    public sqa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((rqa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((rqa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((rqa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        a7i.f(!z);
    }

    @Override // gj7
    public final qq4 a() {
        return null;
    }

    @Override // gj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sqa.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((sqa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // gj7
    public final void b(cx6 cx6Var) {
    }
}
