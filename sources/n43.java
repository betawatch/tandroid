// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class n43 implements ju4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ju4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        ffc ffcVar = ffc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((lu4) obj2).invoke(((yd9) obj).a);
                return ffcVar;
            case 1:
                ((lu4) obj2).invoke(((yd9) obj).a);
                return ffcVar;
            default:
                aea aeaVar = (aea) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                wld.a((l06) obj, aeaVar);
                int f = aeaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = aeaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof u06) {
                            arrayList.add(obj3);
                        }
                    }
                    u06 u06Var = (u06) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (u06Var != null && (names = u06Var.names()) != null) {
                        for (String str : names) {
                            String str2 = ov5.a(aeaVar.e(), cea.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new t06("The suggested name '" + str + "' for " + str2 + ' ' + aeaVar.g(i) + " is already one of the names for " + str2 + ' ' + aeaVar.g(((Number) to6.a(linkedHashMap, str)).intValue()) + " in " + aeaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? b54.a : linkedHashMap;
        }
    }
}
