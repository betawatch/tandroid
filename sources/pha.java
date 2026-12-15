// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pha implements oha, k91 {
    public final oha a;
    public final String b;
    public final Set c;

    public pha(oha ohaVar) {
        Set set;
        ohaVar.getClass();
        this.a = ohaVar;
        this.b = ohaVar.a() + '?';
        if (ohaVar instanceof k91) {
            set = ((k91) ohaVar).b();
        } else {
            HashSet hashSet = new HashSet(ohaVar.f());
            int f = ohaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(ohaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // oha
    public final String a() {
        return this.b;
    }

    @Override // k91
    public final Set b() {
        return this.c;
    }

    @Override // oha
    public final boolean c() {
        return true;
    }

    @Override // oha
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // oha
    public final x9f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pha) {
            return dy5.a(this.a, ((pha) obj).a);
        }
        return false;
    }

    @Override // oha
    public final int f() {
        return this.a.f();
    }

    @Override // oha
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // oha
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // oha
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // oha
    public final oha i(int i) {
        return this.a.i(i);
    }

    @Override // oha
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
