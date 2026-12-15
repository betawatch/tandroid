// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j53 implements rv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j53(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // rv4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        ojc ojcVar = ojc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((tv4) obj2).invoke(((ph9) obj).a);
                return ojcVar;
            case 1:
                ((tv4) obj2).invoke(((ph9) obj).a);
                return ojcVar;
            default:
                pha phaVar = (pha) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                hqd.a((d36) obj, phaVar);
                int f = phaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = phaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof m36) {
                            arrayList.add(obj3);
                        }
                    }
                    m36 m36Var = (m36) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (m36Var != null && (names = m36Var.names()) != null) {
                        for (String str : names) {
                            String str2 = ey5.a(phaVar.e(), rha.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new l36("The suggested name '" + str + "' for " + str2 + ' ' + phaVar.g(i) + " is already one of the names for " + str2 + ' ' + phaVar.g(((Number) or6.a(linkedHashMap, str)).intValue()) + " in " + phaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? z54.a : linkedHashMap;
        }
    }
}
