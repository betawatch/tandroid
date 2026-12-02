// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class u33 implements qt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // qt4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        lec lecVar = lec.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((st4) obj2).invoke(((jd9) obj).a);
                return lecVar;
            case 1:
                ((st4) obj2).invoke(((jd9) obj).a);
                return lecVar;
            default:
                mda mdaVar = (mda) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                xkd.a((rz5) obj, mdaVar);
                int f = mdaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = mdaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof a06) {
                            arrayList.add(obj3);
                        }
                    }
                    a06 a06Var = (a06) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (a06Var != null && (names = a06Var.names()) != null) {
                        for (String str : names) {
                            String str2 = uu5.a(mdaVar.e(), oda.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new zz5("The suggested name '" + str + "' for " + str2 + ' ' + mdaVar.g(i) + " is already one of the names for " + str2 + ' ' + mdaVar.g(((Number) ao6.a(linkedHashMap, str)).intValue()) + " in " + mdaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? g44.a : linkedHashMap;
        }
    }
}
