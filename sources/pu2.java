// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pu2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final dv2 f;
    public final Set g;

    /* JADX WARN: Multi-variable type inference failed */
    public pu2(String str, Set set, Set set2, int i, int i2, dv2 dv2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = dv2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static ou2 a(zg9 zg9Var) {
        return new ou2(zg9Var, new zg9[0]);
    }

    public static ou2 b(Class cls) {
        return new ou2(cls, new Class[0]);
    }

    public static pu2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(zg9.a(cls));
        for (Class cls2 : clsArr) {
            w2h.a(cls2, "Null interface");
            hashSet.add(zg9.a(cls2));
        }
        return new pu2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new nu2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
