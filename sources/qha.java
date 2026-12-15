// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qha implements pha, k91 {
    public final pha a;
    public final String b;
    public final Set c;

    public qha(pha phaVar) {
        Set set;
        phaVar.getClass();
        this.a = phaVar;
        this.b = phaVar.a() + '?';
        if (phaVar instanceof k91) {
            set = ((k91) phaVar).b();
        } else {
            HashSet hashSet = new HashSet(phaVar.f());
            int f = phaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(phaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // pha
    public final String a() {
        return this.b;
    }

    @Override // k91
    public final Set b() {
        return this.c;
    }

    @Override // pha
    public final boolean c() {
        return true;
    }

    @Override // pha
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // pha
    public final z9f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qha) {
            return ey5.a(this.a, ((qha) obj).a);
        }
        return false;
    }

    @Override // pha
    public final int f() {
        return this.a.f();
    }

    @Override // pha
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // pha
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // pha
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // pha
    public final pha i(int i) {
        return this.a.i(i);
    }

    @Override // pha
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
