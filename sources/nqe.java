// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class nqe {
    protected int zza;

    public static void a(List list, List list2) {
        Charset charset = e1f.a;
        list.getClass();
        if (list instanceof c4f) {
            List zzd = ((c4f) list).zzd();
            c4f c4fVar = (c4f) list2;
            int size = list2.size();
            for (Object obj : zzd) {
                if (obj == null) {
                    int size2 = c4fVar.size() - size;
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(size2);
                    sb.append(" is null.");
                    String sb2 = sb.toString();
                    for (int size3 = c4fVar.size() - 1; size3 >= size; size3--) {
                        c4fVar.remove(size3);
                    }
                    b8d.i(sb2);
                    return;
                }
                if (obj instanceof pve) {
                    c4fVar.e((pve) obj);
                } else {
                    c4fVar.add((String) obj);
                }
            }
            return;
        }
        if (list instanceof v8f) {
            list2.addAll(list);
            return;
        }
        if ((list2 instanceof ArrayList) && (list instanceof Collection)) {
            ((ArrayList) list2).ensureCapacity(list.size() + list2.size());
        }
        int size4 = list2.size();
        for (Object obj2 : list) {
            if (obj2 == null) {
                int size5 = list2.size() - size4;
                StringBuilder sb3 = new StringBuilder(37);
                sb3.append("Element at index ");
                sb3.append(size5);
                sb3.append(" is null.");
                String sb4 = sb3.toString();
                for (int size6 = list2.size() - 1; size6 >= size4; size6--) {
                    list2.remove(size6);
                }
                b8d.i(sb4);
                return;
            }
            list2.add(obj2);
        }
    }

    public abstract void b(int i);

    public abstract int c();
}
