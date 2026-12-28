// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class l43 implements uw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // uw4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        j4f j4fVar = j4f.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ww4) obj2).invoke(((ug9) obj).a);
                return j4fVar;
            case 1:
                ((ww4) obj2).invoke(((ug9) obj).a);
                return j4fVar;
            default:
                uga ugaVar = (uga) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                zcg.a((m36) obj, ugaVar);
                int f = ugaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = ugaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof v36) {
                            arrayList.add(obj3);
                        }
                    }
                    v36 v36Var = (v36) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (v36Var != null && (names = v36Var.names()) != null) {
                        for (String str : names) {
                            String str2 = uy5.a(ugaVar.e(), wga.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new u36("The suggested name '" + str + "' for " + str2 + ' ' + ugaVar.g(i) + " is already one of the names for " + str2 + ' ' + ugaVar.g(((Number) pr6.a(linkedHashMap, str)).intValue()) + " in " + ugaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? d64.a : linkedHashMap;
        }
    }
}
