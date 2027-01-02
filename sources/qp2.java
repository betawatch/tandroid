// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qp2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final eq2 f;
    public final Set g;

    /* JADX WARN: Multi-variable type inference failed */
    public qp2(String str, Set set, Set set2, int i, int i2, eq2 eq2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = eq2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static pp2 a(y19 y19Var) {
        return new pp2(y19Var, new y19[0]);
    }

    public static pp2 b(Class cls) {
        return new pp2(cls, new Class[0]);
    }

    public static qp2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(y19.a(cls));
        for (Class cls2 : clsArr) {
            g7i.a(cls2, "Null interface");
            hashSet.add(y19.a(cls2));
        }
        return new qp2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new op2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
