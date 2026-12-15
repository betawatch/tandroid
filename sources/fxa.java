// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fxa implements lm7 {
    public final ArrayList a;

    public fxa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((exa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((exa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((exa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        o7f.f(!z);
    }

    @Override // lm7
    public final is4 a() {
        return null;
    }

    @Override // lm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fxa.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((fxa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // lm7
    public final void b(tz6 tz6Var) {
    }
}
