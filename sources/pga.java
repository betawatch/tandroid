// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pga implements oga, h91 {
    public final oga a;
    public final String b;
    public final Set c;

    public pga(oga ogaVar) {
        Set set;
        ogaVar.getClass();
        this.a = ogaVar;
        this.b = ogaVar.a() + '?';
        if (ogaVar instanceof h91) {
            set = ((h91) ogaVar).b();
        } else {
            HashSet hashSet = new HashSet(ogaVar.f());
            int f = ogaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(ogaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // oga
    public final String a() {
        return this.b;
    }

    @Override // h91
    public final Set b() {
        return this.c;
    }

    @Override // oga
    public final boolean c() {
        return true;
    }

    @Override // oga
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // oga
    public final b8f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pga) {
            return hx5.a(this.a, ((pga) obj).a);
        }
        return false;
    }

    @Override // oga
    public final int f() {
        return this.a.f();
    }

    @Override // oga
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // oga
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // oga
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // oga
    public final oga i(int i) {
        return this.a.i(i);
    }

    @Override // oga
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
