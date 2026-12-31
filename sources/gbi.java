// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class gbi {
    public static zsb a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return new btb();
        }
        ctb ctbVar = new ctb();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vqc vqcVar = new vqc();
            vqcVar.emoticon = (String) obj;
            ctbVar.reactions.add(vqcVar);
        }
        return ctbVar;
    }
}
