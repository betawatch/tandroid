// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class f53 implements yv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f53(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // yv4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        emc emcVar = emc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((aw4) obj2).invoke(((mj9) obj).a);
                return emcVar;
            case 1:
                ((aw4) obj2).invoke(((mj9) obj).a);
                return emcVar;
            default:
                nja njaVar = (nja) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                qtd.a((q36) obj, njaVar);
                int f = njaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = njaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof z36) {
                            arrayList.add(obj3);
                        }
                    }
                    z36 z36Var = (z36) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (z36Var != null && (names = z36Var.names()) != null) {
                        for (String str : names) {
                            String str2 = ry5.a(njaVar.e(), pja.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new y36("The suggested name '" + str + "' for " + str2 + ' ' + njaVar.g(i) + " is already one of the names for " + str2 + ' ' + njaVar.g(((Number) ss6.a(linkedHashMap, str)).intValue()) + " in " + njaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? x54.a : linkedHashMap;
        }
    }
}
