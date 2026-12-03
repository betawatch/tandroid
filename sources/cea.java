// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class cea implements bea, w81 {
    public final bea a;
    public final String b;
    public final Set c;

    public cea(bea beaVar) {
        Set set;
        beaVar.getClass();
        this.a = beaVar;
        this.b = beaVar.a() + '?';
        if (beaVar instanceof w81) {
            set = ((w81) beaVar).b();
        } else {
            HashSet hashSet = new HashSet(beaVar.f());
            int f = beaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(beaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // bea
    public final String a() {
        return this.b;
    }

    @Override // w81
    public final Set b() {
        return this.c;
    }

    @Override // bea
    public final boolean c() {
        return true;
    }

    @Override // bea
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // bea
    public final h5f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cea) {
            return qv5.a(this.a, ((cea) obj).a);
        }
        return false;
    }

    @Override // bea
    public final int f() {
        return this.a.f();
    }

    @Override // bea
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // bea
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // bea
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // bea
    public final bea i(int i) {
        return this.a.i(i);
    }

    @Override // bea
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
