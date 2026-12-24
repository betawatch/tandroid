// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class os2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final ct2 f;
    public final Set g;

    /* JADX WARN: Multi-variable type inference failed */
    public os2(String str, Set set, Set set2, int i, int i2, ct2 ct2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = ct2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static ns2 a(kb9 kb9Var) {
        return new ns2(kb9Var, new kb9[0]);
    }

    public static ns2 b(Class cls) {
        return new ns2(cls, new Class[0]);
    }

    public static os2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(kb9.a(cls));
        for (Class cls2 : clsArr) {
            vaf.a(cls2, "Null interface");
            hashSet.add(kb9.a(cls2));
        }
        return new os2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new ms2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
