// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class dci {
    public static fob a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return new hob();
        }
        iob iobVar = new iob();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            eqc eqcVar = new eqc();
            eqcVar.emoticon = (String) obj;
            iobVar.reactions.add(eqcVar);
        }
        return iobVar;
    }
}
