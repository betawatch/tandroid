// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class mci {
    public static ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zdc zdcVar = (zdc) obj;
            fec fecVar = zdcVar instanceof aec ? ((aec) zdcVar).media : null;
            if (fecVar != null) {
                arrayList2.add(fecVar);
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
            aec aecVar = new aec();
            aecVar.media = (fec) obj;
            arrayList2.add(aecVar);
        }
        return arrayList2;
    }
}
