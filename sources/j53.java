// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class j53 implements ov4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j53(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ov4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        fjc fjcVar = fjc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((qv4) obj2).invoke(((lh9) obj).a);
                return fjcVar;
            case 1:
                ((qv4) obj2).invoke(((lh9) obj).a);
                return fjcVar;
            default:
                lha lhaVar = (lha) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                vpd.a((a36) obj, lhaVar);
                int f = lhaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = lhaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof j36) {
                            arrayList.add(obj3);
                        }
                    }
                    j36 j36Var = (j36) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (j36Var != null && (names = j36Var.names()) != null) {
                        for (String str : names) {
                            String str2 = by5.a(lhaVar.e(), nha.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new i36("The suggested name '" + str + "' for " + str2 + ' ' + lhaVar.g(i) + " is already one of the names for " + str2 + ' ' + lhaVar.g(((Number) lr6.a(linkedHashMap, str)).intValue()) + " in " + lhaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? w54.a : linkedHashMap;
        }
    }
}
