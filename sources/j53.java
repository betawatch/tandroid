// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class j53 implements qv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j53(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // qv4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        mjc mjcVar = mjc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((sv4) obj2).invoke(((oh9) obj).a);
                return mjcVar;
            case 1:
                ((sv4) obj2).invoke(((oh9) obj).a);
                return mjcVar;
            default:
                oha ohaVar = (oha) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                fqd.a((c36) obj, ohaVar);
                int f = ohaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = ohaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof l36) {
                            arrayList.add(obj3);
                        }
                    }
                    l36 l36Var = (l36) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (l36Var != null && (names = l36Var.names()) != null) {
                        for (String str : names) {
                            String str2 = dy5.a(ohaVar.e(), qha.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new k36("The suggested name '" + str + "' for " + str2 + ' ' + ohaVar.g(i) + " is already one of the names for " + str2 + ' ' + ohaVar.g(((Number) nr6.a(linkedHashMap, str)).intValue()) + " in " + ohaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? y54.a : linkedHashMap;
        }
    }
}
