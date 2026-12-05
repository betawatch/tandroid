// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jfa implements ifa, w81 {
    public final ifa a;
    public final String b;
    public final Set c;

    public jfa(ifa ifaVar) {
        Set set;
        ifaVar.getClass();
        this.a = ifaVar;
        this.b = ifaVar.a() + '?';
        if (ifaVar instanceof w81) {
            set = ((w81) ifaVar).b();
        } else {
            HashSet hashSet = new HashSet(ifaVar.f());
            int f = ifaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(ifaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // ifa
    public final String a() {
        return this.b;
    }

    @Override // w81
    public final Set b() {
        return this.c;
    }

    @Override // ifa
    public final boolean c() {
        return true;
    }

    @Override // ifa
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // ifa
    public final c7f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jfa) {
            return yv5.a(this.a, ((jfa) obj).a);
        }
        return false;
    }

    @Override // ifa
    public final int f() {
        return this.a.f();
    }

    @Override // ifa
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // ifa
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // ifa
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // ifa
    public final ifa i(int i) {
        return this.a.i(i);
    }

    @Override // ifa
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
