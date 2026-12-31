// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class qbi {
    public static ylc a(urc urcVar) {
        ylc ylcVar = new ylc();
        ylcVar.text = urcVar;
        ylcVar.credit = new isc();
        return ylcVar;
    }

    public static ArrayList b(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) instanceof ukc) {
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                c(arrayList, arrayList2);
                return arrayList2;
            }
        }
        return arrayList;
    }

    public static void c(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                wjc wjcVar = (wjc) arrayList.get(i);
                if (wjcVar instanceof ukc) {
                    c(((ukc) wjcVar).blocks, arrayList2);
                } else if (wjcVar != null) {
                    arrayList2.add(wjcVar);
                }
            }
        }
    }
}
