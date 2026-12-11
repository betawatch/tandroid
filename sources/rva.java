// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rva implements il7 {
    public final ArrayList a;

    public rva(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((qva) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((qva) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((qva) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        g5f.f(!z);
    }

    @Override // il7
    public final sr4 a() {
        return null;
    }

    @Override // il7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rva.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((rva) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // il7
    public final void b(sy6 sy6Var) {
    }
}
