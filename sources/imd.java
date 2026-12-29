// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class imd {
    public static ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            whc whcVar = (whc) obj;
            TLRPC.MessageMedia messageMedia = whcVar instanceof xhc ? ((xhc) whcVar).media : null;
            if (messageMedia != null) {
                arrayList2.add(messageMedia);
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
            xhc xhcVar = new xhc();
            xhcVar.media = (TLRPC.MessageMedia) obj;
            arrayList2.add(xhcVar);
        }
        return arrayList2;
    }
}
