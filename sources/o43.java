// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class o43 implements tu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // tu4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        vgc vgcVar = vgc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((vu4) obj2).invoke(((ef9) obj).a);
                return vgcVar;
            case 1:
                ((vu4) obj2).invoke(((ef9) obj).a);
                return vgcVar;
            default:
                ifa ifaVar = (ifa) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                mnd.a((w06) obj, ifaVar);
                int f = ifaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = ifaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof f16) {
                            arrayList.add(obj3);
                        }
                    }
                    f16 f16Var = (f16) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (f16Var != null && (names = f16Var.names()) != null) {
                        for (String str : names) {
                            String str2 = yv5.a(ifaVar.e(), kfa.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new e16("The suggested name '" + str + "' for " + str2 + ' ' + ifaVar.g(i) + " is already one of the names for " + str2 + ' ' + ifaVar.g(((Number) fp6.a(linkedHashMap, str)).intValue()) + " in " + ifaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? c54.a : linkedHashMap;
        }
    }
}
