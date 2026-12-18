// default package

import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s15 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ s15(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
    
        if (r8.a != 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006e, code lost:
    
        if (r8.a != 0) goto L31;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                f07 f07Var = (f07) obj;
                f07 f07Var2 = (f07) obj2;
                if (f07Var.a != 0) {
                    break;
                } else {
                    break;
                }
                int indexOf = arrayList.indexOf(f07Var);
                int indexOf2 = arrayList.indexOf(f07Var2);
                if (indexOf <= indexOf2) {
                    if (indexOf >= indexOf2) {
                        return 0;
                    }
                    return -1;
                }
                return 1;
            case 1:
                int indexOf3 = arrayList.indexOf(Long.valueOf(((TLRPC.TL_messages_stickerSet) obj).set.id));
                int indexOf4 = arrayList.indexOf(Long.valueOf(((TLRPC.TL_messages_stickerSet) obj2).set.id));
                if (indexOf3 > indexOf4) {
                    return 1;
                }
                return indexOf3 < indexOf4 ? -1 : 0;
            default:
                h47 h47Var = (h47) obj;
                h47 h47Var2 = (h47) obj2;
                int indexOf5 = arrayList.indexOf(h47Var.a);
                int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (indexOf5 < 0) {
                    indexOf5 = Integer.MAX_VALUE;
                }
                int indexOf6 = arrayList.indexOf(h47Var2.a);
                if (indexOf6 >= 0) {
                    i = indexOf6;
                }
                if (indexOf5 >= i) {
                    if (indexOf5 <= i) {
                        int length = h47Var.b.length();
                        int length2 = h47Var2.b.length();
                        if (length >= length2) {
                            if (length <= length2) {
                                return 0;
                            }
                        }
                    }
                    return 1;
                }
                return -1;
        }
    }
}
