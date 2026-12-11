// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hga implements gga, h91 {
    public final gga a;
    public final String b;
    public final Set c;

    public hga(gga ggaVar) {
        Set set;
        ggaVar.getClass();
        this.a = ggaVar;
        this.b = ggaVar.a() + '?';
        if (ggaVar instanceof h91) {
            set = ((h91) ggaVar).b();
        } else {
            HashSet hashSet = new HashSet(ggaVar.f());
            int f = ggaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(ggaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // gga
    public final String a() {
        return this.b;
    }

    @Override // h91
    public final Set b() {
        return this.c;
    }

    @Override // gga
    public final boolean c() {
        return true;
    }

    @Override // gga
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // gga
    public final s7f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hga) {
            return fx5.a(this.a, ((hga) obj).a);
        }
        return false;
    }

    @Override // gga
    public final int f() {
        return this.a.f();
    }

    @Override // gga
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // gga
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // gga
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // gga
    public final gga i(int i) {
        return this.a.i(i);
    }

    @Override // gga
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
