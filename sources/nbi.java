// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class nbi {
    public static ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gfc gfcVar = (gfc) obj;
            mfc mfcVar = gfcVar instanceof hfc ? ((hfc) gfcVar).media : null;
            if (mfcVar != null) {
                arrayList2.add(mfcVar);
            }
        }
        return arrayList2;
    }

    public static ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hfc hfcVar = new hfc();
            hfcVar.media = (mfc) obj;
            arrayList2.add(hfcVar);
        }
        return arrayList2;
    }
}
