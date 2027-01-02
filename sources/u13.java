// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class u13 implements ls4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u13(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ls4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        egf egfVar = egf.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ns4) obj2).invoke(((j99) obj).a);
                return egfVar;
            case 1:
                ((ns4) obj2).invoke(((j99) obj).a);
                return egfVar;
            default:
                u7a u7aVar = (u7a) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                cog.a((ay5) obj, u7aVar);
                int f = u7aVar.f();
                for (int i = 0; i < f; i++) {
                    List h = u7aVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof jy5) {
                            arrayList.add(obj3);
                        }
                    }
                    jy5 jy5Var = (jy5) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (jy5Var != null && (names = jy5Var.names()) != null) {
                        for (String str : names) {
                            String str2 = mt5.a(u7aVar.e(), w7a.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new iy5("The suggested name '" + str + "' for " + str2 + ' ' + u7aVar.g(i) + " is already one of the names for " + str2 + ' ' + u7aVar.g(((Number) vm6.a(linkedHashMap, str)).intValue()) + " in " + u7aVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? n24.a : linkedHashMap;
        }
    }
}
