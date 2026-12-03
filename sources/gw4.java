// default package

import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class gw4 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ gw4(ArrayList arrayList, byte b) {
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
                bs6 bs6Var = (bs6) obj;
                bs6 bs6Var2 = (bs6) obj2;
                if (bs6Var.a != 0) {
                    break;
                } else {
                    break;
                }
                int indexOf = arrayList.indexOf(bs6Var);
                int indexOf2 = arrayList.indexOf(bs6Var2);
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
                dw6 dw6Var = (dw6) obj;
                dw6 dw6Var2 = (dw6) obj2;
                int indexOf5 = arrayList.indexOf(dw6Var.a);
                int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (indexOf5 < 0) {
                    indexOf5 = Integer.MAX_VALUE;
                }
                int indexOf6 = arrayList.indexOf(dw6Var2.a);
                if (indexOf6 >= 0) {
                    i = indexOf6;
                }
                if (indexOf5 >= i) {
                    if (indexOf5 <= i) {
                        int length = dw6Var.b.length();
                        int length2 = dw6Var2.b.length();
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
