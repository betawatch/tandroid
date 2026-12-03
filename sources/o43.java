// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class o43 implements lu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lu4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((nu4) obj2).invoke(((zd9) obj).a);
                return gfcVar;
            case 1:
                ((nu4) obj2).invoke(((zd9) obj).a);
                return gfcVar;
            default:
                bea beaVar = (bea) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                wld.a((n06) obj, beaVar);
                int f = beaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = beaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof w06) {
                            arrayList.add(obj3);
                        }
                    }
                    w06 w06Var = (w06) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (w06Var != null && (names = w06Var.names()) != null) {
                        for (String str : names) {
                            String str2 = qv5.a(beaVar.e(), dea.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new v06("The suggested name '" + str + "' for " + str2 + ' ' + beaVar.g(i) + " is already one of the names for " + str2 + ' ' + beaVar.g(((Number) vo6.a(linkedHashMap, str)).intValue()) + " in " + beaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? c54.a : linkedHashMap;
        }
    }
}
