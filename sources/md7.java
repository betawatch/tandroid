// default package

import android.util.SparseIntArray;
import java.util.Comparator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class md7 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;

    public /* synthetic */ md7(zg7 zg7Var, byte b) {
        this.a = b;
        this.b = zg7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if ((r13 instanceof org.telegram.tgnet.TLRPC.TL_dialogFolder) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0062, code lost:
    
        if ((r13 instanceof org.telegram.tgnet.TLRPC.TL_dialogFolder) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c3, code lost:
    
        if ((r13 instanceof org.telegram.tgnet.TLRPC.TL_dialogFolder) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c8, code lost:
    
        if ((r13 instanceof org.telegram.tgnet.TLRPC.TL_dialogFolder) == false) goto L57;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        TLRPC.Dialog dialog;
        int i;
        int i2;
        byte b = this.a;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) obj;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) obj2;
                fg7 fg7Var = zg7Var.r4;
                int i3 = fg7Var == null ? Integer.MIN_VALUE : fg7Var.j.get(dialog2.id, TLObject.FLAG_31);
                fg7 fg7Var2 = zg7Var.r4;
                int i4 = fg7Var2 == null ? Integer.MIN_VALUE : fg7Var2.j.get(dialog3.id, TLObject.FLAG_31);
                if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                    break;
                } else {
                    break;
                }
                if (i3 != Integer.MIN_VALUE) {
                    if (i4 != Integer.MIN_VALUE) {
                        if (i3 <= i4) {
                            if (i3 >= i4) {
                                return 0;
                            }
                        }
                        return 1;
                    }
                    return -1;
                }
                if (i4 == Integer.MIN_VALUE) {
                    hw6 mediaDataController = zg7Var.getMediaDataController();
                    long i5 = uh3.i(dialog2, mediaDataController.T(dialog2.id, 0L));
                    long i6 = uh3.i(dialog3, mediaDataController.T(dialog3.id, 0L));
                    if (i5 >= i6) {
                        if (i5 <= i6) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 1:
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) obj;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) obj2;
                if (!(dialog4 instanceof TLRPC.TL_dialogFolder)) {
                    break;
                } else {
                    break;
                }
                if (dialog4.pinned) {
                    if (dialog5.pinned) {
                        int i7 = dialog4.pinnedNum;
                        int i8 = dialog5.pinnedNum;
                        if (i7 >= i8) {
                            if (i7 <= i8) {
                                return 0;
                            }
                        }
                        return 1;
                    }
                    return -1;
                }
                if (!dialog5.pinned) {
                    hw6 mediaDataController2 = zg7Var.getMediaDataController();
                    long i9 = uh3.i(dialog4, mediaDataController2.T(dialog4.id, 0L));
                    long i10 = uh3.i(dialog5, mediaDataController2.T(dialog5.id, 0L));
                    if (i9 >= i10) {
                        if (i9 <= i10) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 2:
                eg7 eg7Var = (eg7) obj2;
                TLRPC.Dialog dialog6 = ((eg7) obj).d;
                if (dialog6 != null && (dialog = eg7Var.d) != null) {
                    return zg7Var.t4.compare(dialog6, dialog);
                }
                if (eg7Var.d != null) {
                    return 1;
                }
                return dialog6 != null ? -1 : 0;
            case 3:
                SparseIntArray sparseIntArray = zg7Var.F0;
                i = sparseIntArray.get(((zq8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray.get(((zq8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
            default:
                SparseIntArray sparseIntArray2 = zg7Var.E0;
                i = sparseIntArray2.get(((zq8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray2.get(((zq8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
        }
        return i - i2;
    }
}
