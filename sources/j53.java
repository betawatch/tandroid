// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class j53 implements tv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j53(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // tv4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        qjc qjcVar = qjc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((vv4) obj2).invoke(((rh9) obj).a);
                return qjcVar;
            case 1:
                ((vv4) obj2).invoke(((rh9) obj).a);
                return qjcVar;
            default:
                rha rhaVar = (rha) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                jqd.a((f36) obj, rhaVar);
                int f = rhaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = rhaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof o36) {
                            arrayList.add(obj3);
                        }
                    }
                    o36 o36Var = (o36) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (o36Var != null && (names = o36Var.names()) != null) {
                        for (String str : names) {
                            String str2 = gy5.a(rhaVar.e(), tha.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new n36("The suggested name '" + str + "' for " + str2 + ' ' + rhaVar.g(i) + " is already one of the names for " + str2 + ' ' + rhaVar.g(((Number) qr6.a(linkedHashMap, str)).intValue()) + " in " + rhaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? z54.a : linkedHashMap;
        }
    }
}
