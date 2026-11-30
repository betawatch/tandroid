// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a33 implements us4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // us4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        edc edcVar = edc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ws4) obj2).invoke(((ec9) obj).a);
                return edcVar;
            case 1:
                ((ws4) obj2).invoke(((ec9) obj).a);
                return edcVar;
            default:
                hca hcaVar = (hca) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                tjd.a((uy5) obj, hcaVar);
                int f = hcaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = hcaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof dz5) {
                            arrayList.add(obj3);
                        }
                    }
                    dz5 dz5Var = (dz5) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (dz5Var != null && (names = dz5Var.names()) != null) {
                        for (String str : names) {
                            String str2 = xt5.a(hcaVar.e(), jca.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new cz5("The suggested name '" + str + "' for " + str2 + ' ' + hcaVar.g(i) + " is already one of the names for " + str2 + ' ' + hcaVar.g(((Number) dn6.a(linkedHashMap, str)).intValue()) + " in " + hcaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? k34.a : linkedHashMap;
        }
    }
}
