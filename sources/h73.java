// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class h73 implements t05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h73(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // t05
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        fce fceVar = fce.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((v05) obj2).invoke(((ap9) obj).a);
                return fceVar;
            case 1:
                ((v05) obj2).invoke(((ap9) obj).a);
                return fceVar;
            default:
                ypa ypaVar = (ypa) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                clf.a((h96) obj, ypaVar);
                int f = ypaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = ypaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof q96) {
                            arrayList.add(obj3);
                        }
                    }
                    q96 q96Var = (q96) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (q96Var != null && (names = q96Var.names()) != null) {
                        for (String str : names) {
                            String str2 = g46.a(ypaVar.e(), aqa.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new p96("The suggested name '" + str + "' for " + str2 + ' ' + ypaVar.g(i) + " is already one of the names for " + str2 + ' ' + ypaVar.g(((Number) zx6.a(linkedHashMap, str)).intValue()) + " in " + ypaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? s94.a : linkedHashMap;
        }
    }
}
