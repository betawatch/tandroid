// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class aqa implements ah7 {
    public final ArrayList a;

    public aqa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((zpa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((zpa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((zpa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        yye.f(!z);
    }

    @Override // ah7
    public final ip4 a() {
        return null;
    }

    @Override // ah7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aqa.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((aqa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // ah7
    public final void b(pu6 pu6Var) {
    }
}
