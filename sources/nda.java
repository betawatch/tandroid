// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class nda implements mda, j81 {
    public final mda a;
    public final String b;
    public final Set c;

    public nda(mda mdaVar) {
        Set set;
        mdaVar.getClass();
        this.a = mdaVar;
        this.b = mdaVar.a() + '?';
        if (mdaVar instanceof j81) {
            set = ((j81) mdaVar).b();
        } else {
            HashSet hashSet = new HashSet(mdaVar.f());
            int f = mdaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(mdaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // mda
    public final String a() {
        return this.b;
    }

    @Override // j81
    public final Set b() {
        return this.c;
    }

    @Override // mda
    public final boolean c() {
        return true;
    }

    @Override // mda
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // mda
    public final k4f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nda) {
            return uu5.a(this.a, ((nda) obj).a);
        }
        return false;
    }

    @Override // mda
    public final int f() {
        return this.a.f();
    }

    @Override // mda
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // mda
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // mda
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // mda
    public final mda i(int i) {
        return this.a.i(i);
    }

    @Override // mda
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
