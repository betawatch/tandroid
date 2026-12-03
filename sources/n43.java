// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class n43 implements ku4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ku4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((mu4) obj2).invoke(((zd9) obj).a);
                return gfcVar;
            case 1:
                ((mu4) obj2).invoke(((zd9) obj).a);
                return gfcVar;
            default:
                bea beaVar = (bea) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                xld.a((m06) obj, beaVar);
                int f = beaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = beaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof v06) {
                            arrayList.add(obj3);
                        }
                    }
                    v06 v06Var = (v06) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (v06Var != null && (names = v06Var.names()) != null) {
                        for (String str : names) {
                            String str2 = pv5.a(beaVar.e(), dea.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new u06("The suggested name '" + str + "' for " + str2 + ' ' + beaVar.g(i) + " is already one of the names for " + str2 + ' ' + beaVar.g(((Number) uo6.a(linkedHashMap, str)).intValue()) + " in " + beaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? b54.a : linkedHashMap;
        }
    }
}
