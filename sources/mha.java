// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mha implements lha, k91 {
    public final lha a;
    public final String b;
    public final Set c;

    public mha(lha lhaVar) {
        Set set;
        lhaVar.getClass();
        this.a = lhaVar;
        this.b = lhaVar.a() + '?';
        if (lhaVar instanceof k91) {
            set = ((k91) lhaVar).b();
        } else {
            HashSet hashSet = new HashSet(lhaVar.f());
            int f = lhaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(lhaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // lha
    public final String a() {
        return this.b;
    }

    @Override // k91
    public final Set b() {
        return this.c;
    }

    @Override // lha
    public final boolean c() {
        return true;
    }

    @Override // lha
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // lha
    public final n9f e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mha) {
            return by5.a(this.a, ((mha) obj).a);
        }
        return false;
    }

    @Override // lha
    public final int f() {
        return this.a.f();
    }

    @Override // lha
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // lha
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // lha
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // lha
    public final lha i(int i) {
        return this.a.i(i);
    }

    @Override // lha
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
