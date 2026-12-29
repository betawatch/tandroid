// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class m43 implements vw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // vw4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        a8f a8fVar = a8f.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((xw4) obj2).invoke(((mi9) obj).a);
                return a8fVar;
            case 1:
                ((xw4) obj2).invoke(((mi9) obj).a);
                return a8fVar;
            default:
                oia oiaVar = (oia) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                sgg.a((n36) obj, oiaVar);
                int f = oiaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = oiaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof w36) {
                            arrayList.add(obj3);
                        }
                    }
                    w36 w36Var = (w36) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (w36Var != null && (names = w36Var.names()) != null) {
                        for (String str : names) {
                            String str2 = vy5.a(oiaVar.e(), qia.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new v36("The suggested name '" + str + "' for " + str2 + ' ' + oiaVar.g(i) + " is already one of the names for " + str2 + ' ' + oiaVar.g(((Number) ws6.a(linkedHashMap, str)).intValue()) + " in " + oiaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? e64.a : linkedHashMap;
        }
    }
}
