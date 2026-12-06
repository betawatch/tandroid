// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class r43 implements yu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // yu4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        chc chcVar = chc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((av4) obj2).invoke(((of9) obj).a);
                return chcVar;
            case 1:
                ((av4) obj2).invoke(((of9) obj).a);
                return chcVar;
            default:
                tfa tfaVar = (tfa) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                rnd.a((b16) obj, tfaVar);
                int f = tfaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = tfaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof k16) {
                            arrayList.add(obj3);
                        }
                    }
                    k16 k16Var = (k16) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (k16Var != null && (names = k16Var.names()) != null) {
                        for (String str : names) {
                            String str2 = dw5.a(tfaVar.e(), vfa.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new j16("The suggested name '" + str + "' for " + str2 + ' ' + tfaVar.g(i) + " is already one of the names for " + str2 + ' ' + tfaVar.g(((Number) lp6.a(linkedHashMap, str)).intValue()) + " in " + tfaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? g54.a : linkedHashMap;
        }
    }
}
