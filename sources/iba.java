// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class iba implements hba, y81 {
    public final hba a;
    public final String b;
    public final Set c;

    public iba(hba hbaVar) {
        Set set;
        hbaVar.getClass();
        this.a = hbaVar;
        this.b = hbaVar.a() + '?';
        if (hbaVar instanceof y81) {
            set = ((y81) hbaVar).b();
        } else {
            HashSet hashSet = new HashSet(hbaVar.f());
            int f = hbaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(hbaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // hba
    public final String a() {
        return this.b;
    }

    @Override // y81
    public final Set b() {
        return this.c;
    }

    @Override // hba
    public final boolean c() {
        return true;
    }

    @Override // hba
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // hba
    public final y1f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iba) {
            return pt5.a(this.a, ((iba) obj).a);
        }
        return false;
    }

    @Override // hba
    public final int f() {
        return this.a.f();
    }

    @Override // hba
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // hba
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // hba
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // hba
    public final hba i(int i) {
        return this.a.i(i);
    }

    @Override // hba
    public final boolean isInline() {
        return this.a.isInline();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
