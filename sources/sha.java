// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class sha implements rha, k91 {
    public final rha a;
    public final String b;
    public final Set c;

    public sha(rha rhaVar) {
        Set set;
        rhaVar.getClass();
        this.a = rhaVar;
        this.b = rhaVar.a() + '?';
        if (rhaVar instanceof k91) {
            set = ((k91) rhaVar).b();
        } else {
            HashSet hashSet = new HashSet(rhaVar.f());
            int f = rhaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(rhaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // rha
    public final String a() {
        return this.b;
    }

    @Override // k91
    public final Set b() {
        return this.c;
    }

    @Override // rha
    public final boolean c() {
        return true;
    }

    @Override // rha
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // rha
    public final baf e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sha) {
            return gy5.a(this.a, ((sha) obj).a);
        }
        return false;
    }

    @Override // rha
    public final int f() {
        return this.a.f();
    }

    @Override // rha
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // rha
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // rha
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // rha
    public final rha i(int i) {
        return this.a.i(i);
    }

    @Override // rha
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
