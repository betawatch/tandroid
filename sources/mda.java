// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mda implements lda, j81 {
    public final lda a;
    public final String b;
    public final Set c;

    public mda(lda ldaVar) {
        Set set;
        ldaVar.getClass();
        this.a = ldaVar;
        this.b = ldaVar.a() + '?';
        if (ldaVar instanceof j81) {
            set = ((j81) ldaVar).b();
        } else {
            HashSet hashSet = new HashSet(ldaVar.f());
            int f = ldaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(ldaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // lda
    public final String a() {
        return this.b;
    }

    @Override // j81
    public final Set b() {
        return this.c;
    }

    @Override // lda
    public final boolean c() {
        return true;
    }

    @Override // lda
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // lda
    public final j4f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mda) {
            return vu5.a(this.a, ((mda) obj).a);
        }
        return false;
    }

    @Override // lda
    public final int f() {
        return this.a.f();
    }

    @Override // lda
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // lda
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // lda
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // lda
    public final lda i(int i) {
        return this.a.i(i);
    }

    @Override // lda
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
