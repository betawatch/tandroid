// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class p73 implements y05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p73(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // y05
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        etc etcVar = etc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((a15) obj2).invoke(((fp9) obj).a);
                return etcVar;
            case 1:
                ((a15) obj2).invoke(((fp9) obj).a);
                return etcVar;
            default:
                fqa fqaVar = (fqa) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                a2e.a((o96) obj, fqaVar);
                int f = fqaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = fqaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof x96) {
                            arrayList.add(obj3);
                        }
                    }
                    x96 x96Var = (x96) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (x96Var != null && (names = x96Var.names()) != null) {
                        for (String str : names) {
                            String str2 = n46.a(fqaVar.e(), hqa.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new w96("The suggested name '" + str + "' for " + str2 + ' ' + fqaVar.g(i) + " is already one of the names for " + str2 + ' ' + fqaVar.g(((Number) fy6.a(linkedHashMap, str)).intValue()) + " in " + fqaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? x94.a : linkedHashMap;
        }
    }
}
