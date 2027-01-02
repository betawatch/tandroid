// default package

import android.util.SparseIntArray;
import java.util.Comparator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n97 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;

    public /* synthetic */ n97(rd7 rd7Var, byte b) {
        this.a = b;
        this.b = rd7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if ((r13 instanceof asb) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0062, code lost:
    
        if ((r13 instanceof asb) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c3, code lost:
    
        if ((r13 instanceof asb) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c8, code lost:
    
        if ((r13 instanceof asb) == false) goto L57;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        krb krbVar;
        int i;
        int i2;
        byte b = this.a;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                krb krbVar2 = (krb) obj;
                krb krbVar3 = (krb) obj2;
                xc7 xc7Var = rd7Var.x4;
                int i3 = xc7Var == null ? Integer.MIN_VALUE : xc7Var.j.get(krbVar2.id, TLObject.FLAG_31);
                xc7 xc7Var2 = rd7Var.x4;
                int i4 = xc7Var2 == null ? Integer.MIN_VALUE : xc7Var2.j.get(krbVar3.id, TLObject.FLAG_31);
                if (!(krbVar2 instanceof asb)) {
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
                    ut6 mediaDataController = rd7Var.getMediaDataController();
                    long i5 = pth.i(krbVar2, mediaDataController.U(krbVar2.id, 0L));
                    long i6 = pth.i(krbVar3, mediaDataController.U(krbVar3.id, 0L));
                    if (i5 >= i6) {
                        if (i5 <= i6) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 1:
                krb krbVar4 = (krb) obj;
                krb krbVar5 = (krb) obj2;
                if (!(krbVar4 instanceof asb)) {
                    break;
                } else {
                    break;
                }
                if (krbVar4.pinned) {
                    if (krbVar5.pinned) {
                        int i7 = krbVar4.pinnedNum;
                        int i8 = krbVar5.pinnedNum;
                        if (i7 >= i8) {
                            if (i7 <= i8) {
                                return 0;
                            }
                        }
                        return 1;
                    }
                    return -1;
                }
                if (!krbVar5.pinned) {
                    ut6 mediaDataController2 = rd7Var.getMediaDataController();
                    long i9 = pth.i(krbVar4, mediaDataController2.U(krbVar4.id, 0L));
                    long i10 = pth.i(krbVar5, mediaDataController2.U(krbVar5.id, 0L));
                    if (i9 >= i10) {
                        if (i9 <= i10) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 2:
                wc7 wc7Var = (wc7) obj2;
                krb krbVar6 = ((wc7) obj).d;
                if (krbVar6 != null && (krbVar = wc7Var.d) != null) {
                    return rd7Var.z4.compare(krbVar6, krbVar);
                }
                if (wc7Var.d != null) {
                    return 1;
                }
                return krbVar6 != null ? -1 : 0;
            case 3:
                SparseIntArray sparseIntArray = rd7Var.K0;
                i = sparseIntArray.get(((zn8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray.get(((zn8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
            default:
                SparseIntArray sparseIntArray2 = rd7Var.J0;
                i = sparseIntArray2.get(((zn8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray2.get(((zn8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
        }
        return i - i2;
    }
}
