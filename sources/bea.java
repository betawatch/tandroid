// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bea implements aea, v81 {
    public final aea a;
    public final String b;
    public final Set c;

    public bea(aea aeaVar) {
        Set set;
        aeaVar.getClass();
        this.a = aeaVar;
        this.b = aeaVar.a() + '?';
        if (aeaVar instanceof v81) {
            set = ((v81) aeaVar).b();
        } else {
            HashSet hashSet = new HashSet(aeaVar.f());
            int f = aeaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(aeaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // aea
    public final String a() {
        return this.b;
    }

    @Override // v81
    public final Set b() {
        return this.c;
    }

    @Override // aea
    public final boolean c() {
        return true;
    }

    @Override // aea
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // aea
    public final h5f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bea) {
            return ov5.a(this.a, ((bea) obj).a);
        }
        return false;
    }

    @Override // aea
    public final int f() {
        return this.a.f();
    }

    @Override // aea
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // aea
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // aea
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // aea
    public final aea i(int i) {
        return this.a.i(i);
    }

    @Override // aea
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
