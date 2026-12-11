// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class v43 implements bv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // bv4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        mhc mhcVar = mhc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((dv4) obj2).invoke(((jg9) obj).a);
                return mhcVar;
            case 1:
                ((dv4) obj2).invoke(((jg9) obj).a);
                return mhcVar;
            default:
                gga ggaVar = (gga) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                dod.a((e26) obj, ggaVar);
                int f = ggaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = ggaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof n26) {
                            arrayList.add(obj3);
                        }
                    }
                    n26 n26Var = (n26) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (n26Var != null && (names = n26Var.names()) != null) {
                        for (String str : names) {
                            String str2 = fx5.a(ggaVar.e(), iga.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new m26("The suggested name '" + str + "' for " + str2 + ' ' + ggaVar.g(i) + " is already one of the names for " + str2 + ' ' + ggaVar.g(((Number) rq6.a(linkedHashMap, str)).intValue()) + " in " + ggaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? i54.a : linkedHashMap;
        }
    }
}
