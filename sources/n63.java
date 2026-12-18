// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n63 implements vz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n63(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // vz4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        fsc fscVar = fsc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((xz4) obj2).invoke(((mo9) obj).a);
                return fscVar;
            case 1:
                ((xz4) obj2).invoke(((mo9) obj).a);
                return fscVar;
            default:
                opa opaVar = (opa) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                r0e.a((j86) obj, opaVar);
                int f = opaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = opaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof s86) {
                            arrayList.add(obj3);
                        }
                    }
                    s86 s86Var = (s86) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (s86Var != null && (names = s86Var.names()) != null) {
                        for (String str : names) {
                            String str2 = j36.a(opaVar.e(), qpa.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new r86("The suggested name '" + str + "' for " + str2 + ' ' + opaVar.g(i) + " is already one of the names for " + str2 + ' ' + opaVar.g(((Number) kx6.a(linkedHashMap, str)).intValue()) + " in " + opaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? s84.a : linkedHashMap;
        }
    }
}
