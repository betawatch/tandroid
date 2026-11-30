// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ica implements hca, y71 {
    public final hca a;
    public final String b;
    public final Set c;

    public ica(hca hcaVar) {
        Set set;
        hcaVar.getClass();
        this.a = hcaVar;
        this.b = hcaVar.a() + '?';
        if (hcaVar instanceof y71) {
            set = ((y71) hcaVar).b();
        } else {
            HashSet hashSet = new HashSet(hcaVar.f());
            int f = hcaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(hcaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // hca
    public final String a() {
        return this.b;
    }

    @Override // y71
    public final Set b() {
        return this.c;
    }

    @Override // hca
    public final boolean c() {
        return true;
    }

    @Override // hca
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // hca
    public final g3f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ica) {
            return xt5.a(this.a, ((ica) obj).a);
        }
        return false;
    }

    @Override // hca
    public final int f() {
        return this.a.f();
    }

    @Override // hca
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // hca
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // hca
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // hca
    public final hca i(int i) {
        return this.a.i(i);
    }

    @Override // hca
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
