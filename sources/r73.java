// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class r73 implements a15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r73(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // a15
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        nuc nucVar = nuc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((c15) obj2).invoke(((fq9) obj).a);
                return nucVar;
            case 1:
                ((c15) obj2).invoke(((fq9) obj).a);
                return nucVar;
            default:
                fra fraVar = (fra) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                f3e.a((r96) obj, fraVar);
                int f = fraVar.f();
                for (int i = 0; i < f; i++) {
                    List h = fraVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof aa6) {
                            arrayList.add(obj3);
                        }
                    }
                    aa6 aa6Var = (aa6) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (aa6Var != null && (names = aa6Var.names()) != null) {
                        for (String str : names) {
                            String str2 = q46.a(fraVar.e(), hra.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new z96("The suggested name '" + str + "' for " + str2 + ' ' + fraVar.g(i) + " is already one of the names for " + str2 + ' ' + fraVar.g(((Number) uy6.a(linkedHashMap, str)).intValue()) + " in " + fraVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? z94.a : linkedHashMap;
        }
    }
}
