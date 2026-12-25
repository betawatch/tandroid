// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gqa implements fqa, za1 {
    public final fqa a;
    public final String b;
    public final Set c;

    public gqa(fqa fqaVar) {
        Set set;
        fqaVar.getClass();
        this.a = fqaVar;
        this.b = fqaVar.a() + '?';
        if (fqaVar instanceof za1) {
            set = ((za1) fqaVar).b();
        } else {
            HashSet hashSet = new HashSet(fqaVar.f());
            int f = fqaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(fqaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // fqa
    public final String a() {
        return this.b;
    }

    @Override // za1
    public final Set b() {
        return this.c;
    }

    @Override // fqa
    public final boolean c() {
        return true;
    }

    @Override // fqa
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // fqa
    public final xlf e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gqa) {
            return n46.a(this.a, ((gqa) obj).a);
        }
        return false;
    }

    @Override // fqa
    public final int f() {
        return this.a.f();
    }

    @Override // fqa
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // fqa
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // fqa
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // fqa
    public final fqa i(int i) {
        return this.a.i(i);
    }

    @Override // fqa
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
