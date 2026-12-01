// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class u33 implements rt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // rt4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        jec jecVar = jec.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((tt4) obj2).invoke(((id9) obj).a);
                return jecVar;
            case 1:
                ((tt4) obj2).invoke(((id9) obj).a);
                return jecVar;
            default:
                lda ldaVar = (lda) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                wkd.a((sz5) obj, ldaVar);
                int f = ldaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = ldaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof b06) {
                            arrayList.add(obj3);
                        }
                    }
                    b06 b06Var = (b06) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (b06Var != null && (names = b06Var.names()) != null) {
                        for (String str : names) {
                            String str2 = vu5.a(ldaVar.e(), nda.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new a06("The suggested name '" + str + "' for " + str2 + ' ' + ldaVar.g(i) + " is already one of the names for " + str2 + ' ' + ldaVar.g(((Number) bo6.a(linkedHashMap, str)).intValue()) + " in " + ldaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? h44.a : linkedHashMap;
        }
    }
}
