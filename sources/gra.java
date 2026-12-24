// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gra implements fra, bb1 {
    public final fra a;
    public final String b;
    public final Set c;

    public gra(fra fraVar) {
        Set set;
        fraVar.getClass();
        this.a = fraVar;
        this.b = fraVar.a() + '?';
        if (fraVar instanceof bb1) {
            set = ((bb1) fraVar).b();
        } else {
            HashSet hashSet = new HashSet(fraVar.f());
            int f = fraVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(fraVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // fra
    public final String a() {
        return this.b;
    }

    @Override // bb1
    public final Set b() {
        return this.c;
    }

    @Override // fra
    public final boolean c() {
        return true;
    }

    @Override // fra
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // fra
    public final fnf e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gra) {
            return q46.a(this.a, ((gra) obj).a);
        }
        return false;
    }

    @Override // fra
    public final int f() {
        return this.a.f();
    }

    @Override // fra
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // fra
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // fra
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // fra
    public final fra i(int i) {
        return this.a.i(i);
    }

    @Override // fra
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
