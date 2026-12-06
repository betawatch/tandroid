// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ufa implements tfa, b91 {
    public final tfa a;
    public final String b;
    public final Set c;

    public ufa(tfa tfaVar) {
        Set set;
        tfaVar.getClass();
        this.a = tfaVar;
        this.b = tfaVar.a() + '?';
        if (tfaVar instanceof b91) {
            set = ((b91) tfaVar).b();
        } else {
            HashSet hashSet = new HashSet(tfaVar.f());
            int f = tfaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(tfaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // tfa
    public final String a() {
        return this.b;
    }

    @Override // b91
    public final Set b() {
        return this.c;
    }

    @Override // tfa
    public final boolean c() {
        return true;
    }

    @Override // tfa
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // tfa
    public final g7f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ufa) {
            return dw5.a(this.a, ((ufa) obj).a);
        }
        return false;
    }

    @Override // tfa
    public final int f() {
        return this.a.f();
    }

    @Override // tfa
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // tfa
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // tfa
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // tfa
    public final tfa i(int i) {
        return this.a.i(i);
    }

    @Override // tfa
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
