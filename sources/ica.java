// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ica implements hca, f91 {
    public final hca a;
    public final String b;
    public final Set c;

    public ica(hca hcaVar) {
        Set set;
        hcaVar.getClass();
        this.a = hcaVar;
        this.b = hcaVar.a() + '?';
        if (hcaVar instanceof f91) {
            set = ((f91) hcaVar).b();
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

    @Override // f91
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
    public final z8i e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ica) {
            return lv5.a(this.a, ((ica) obj).a);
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
