// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pia implements oia, r91 {
    public final oia a;
    public final String b;
    public final Set c;

    public pia(oia oiaVar) {
        Set set;
        oiaVar.getClass();
        this.a = oiaVar;
        this.b = oiaVar.a() + '?';
        if (oiaVar instanceof r91) {
            set = ((r91) oiaVar).b();
        } else {
            HashSet hashSet = new HashSet(oiaVar.f());
            int f = oiaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(oiaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // oia
    public final String a() {
        return this.b;
    }

    @Override // r91
    public final Set b() {
        return this.c;
    }

    @Override // oia
    public final boolean c() {
        return true;
    }

    @Override // oia
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // oia
    public final y0i e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pia) {
            return vy5.a(this.a, ((pia) obj).a);
        }
        return false;
    }

    @Override // oia
    public final int f() {
        return this.a.f();
    }

    @Override // oia
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // oia
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // oia
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // oia
    public final oia i(int i) {
        return this.a.i(i);
    }

    @Override // oia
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
