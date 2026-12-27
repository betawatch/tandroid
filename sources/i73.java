// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class i73 implements u05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i73(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // u05
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        rde rdeVar = rde.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((w05) obj2).invoke(((zp9) obj).a);
                return rdeVar;
            case 1:
                ((w05) obj2).invoke(((zp9) obj).a);
                return rdeVar;
            default:
                xqa xqaVar = (xqa) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                qmf.a((j96) obj, xqaVar);
                int f = xqaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = xqaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof s96) {
                            arrayList.add(obj3);
                        }
                    }
                    s96 s96Var = (s96) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (s96Var != null && (names = s96Var.names()) != null) {
                        for (String str : names) {
                            String str2 = i46.a(xqaVar.e(), zqa.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new r96("The suggested name '" + str + "' for " + str2 + ' ' + xqaVar.g(i) + " is already one of the names for " + str2 + ' ' + xqaVar.g(((Number) ny6.a(linkedHashMap, str)).intValue()) + " in " + xqaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? t94.a : linkedHashMap;
        }
    }
}
