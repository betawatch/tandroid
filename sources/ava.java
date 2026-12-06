// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ava implements pk7 {
    public final ArrayList a;

    public ava(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((zua) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((zua) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((zua) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        u4f.f(!z);
    }

    @Override // pk7
    public final or4 a() {
        return null;
    }

    @Override // pk7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ava.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ava) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // pk7
    public final void b(zx6 zx6Var) {
    }
}
