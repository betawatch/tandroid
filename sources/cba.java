// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cba implements bba, y71 {
    public final bba a;
    public final String b;
    public final Set c;

    public cba(bba bbaVar) {
        Set set;
        bbaVar.getClass();
        this.a = bbaVar;
        this.b = bbaVar.a() + '?';
        if (bbaVar instanceof y71) {
            set = ((y71) bbaVar).b();
        } else {
            HashSet hashSet = new HashSet(bbaVar.f());
            int f = bbaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(bbaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // bba
    public final String a() {
        return this.b;
    }

    @Override // y71
    public final Set b() {
        return this.c;
    }

    @Override // bba
    public final boolean c() {
        return true;
    }

    @Override // bba
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // bba
    public final m1f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cba) {
            return us5.a(this.a, ((cba) obj).a);
        }
        return false;
    }

    @Override // bba
    public final int f() {
        return this.a.f();
    }

    @Override // bba
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // bba
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // bba
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // bba
    public final bba i(int i) {
        return this.a.i(i);
    }

    @Override // bba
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
