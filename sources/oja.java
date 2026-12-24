// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class oja implements nja, h91 {
    public final nja a;
    public final String b;
    public final Set c;

    public oja(nja njaVar) {
        Set set;
        njaVar.getClass();
        this.a = njaVar;
        this.b = njaVar.a() + '?';
        if (njaVar instanceof h91) {
            set = ((h91) njaVar).b();
        } else {
            HashSet hashSet = new HashSet(njaVar.f());
            int f = njaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(njaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // nja
    public final String a() {
        return this.b;
    }

    @Override // h91
    public final Set b() {
        return this.c;
    }

    @Override // nja
    public final boolean c() {
        return true;
    }

    @Override // nja
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // nja
    public final gdf e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oja) {
            return ry5.a(this.a, ((oja) obj).a);
        }
        return false;
    }

    @Override // nja
    public final int f() {
        return this.a.f();
    }

    @Override // nja
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // nja
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // nja
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // nja
    public final nja i(int i) {
        return this.a.i(i);
    }

    @Override // nja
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
