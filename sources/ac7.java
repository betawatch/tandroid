// default package

import android.util.SparseIntArray;
import java.util.Comparator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac7 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;

    public /* synthetic */ ac7(gg7 gg7Var, byte b) {
        this.a = b;
        this.b = gg7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if ((r13 instanceof gvb) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0062, code lost:
    
        if ((r13 instanceof gvb) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c3, code lost:
    
        if ((r13 instanceof gvb) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c8, code lost:
    
        if ((r13 instanceof gvb) == false) goto L57;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        qub qubVar;
        int i;
        int i2;
        byte b = this.a;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                qub qubVar2 = (qub) obj;
                qub qubVar3 = (qub) obj2;
                mf7 mf7Var = gg7Var.x4;
                int i3 = mf7Var == null ? Integer.MIN_VALUE : mf7Var.j.get(qubVar2.id, TLObject.FLAG_31);
                mf7 mf7Var2 = gg7Var.x4;
                int i4 = mf7Var2 == null ? Integer.MIN_VALUE : mf7Var2.j.get(qubVar3.id, TLObject.FLAG_31);
                if (!(qubVar2 instanceof gvb)) {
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
                    cw6 mediaDataController = gg7Var.getMediaDataController();
                    long i5 = nth.i(qubVar2, mediaDataController.U(qubVar2.id, 0L));
                    long i6 = nth.i(qubVar3, mediaDataController.U(qubVar3.id, 0L));
                    if (i5 >= i6) {
                        if (i5 <= i6) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 1:
                qub qubVar4 = (qub) obj;
                qub qubVar5 = (qub) obj2;
                if (!(qubVar4 instanceof gvb)) {
                    break;
                } else {
                    break;
                }
                if (qubVar4.pinned) {
                    if (qubVar5.pinned) {
                        int i7 = qubVar4.pinnedNum;
                        int i8 = qubVar5.pinnedNum;
                        if (i7 >= i8) {
                            if (i7 <= i8) {
                                return 0;
                            }
                        }
                        return 1;
                    }
                    return -1;
                }
                if (!qubVar5.pinned) {
                    cw6 mediaDataController2 = gg7Var.getMediaDataController();
                    long i9 = nth.i(qubVar4, mediaDataController2.U(qubVar4.id, 0L));
                    long i10 = nth.i(qubVar5, mediaDataController2.U(qubVar5.id, 0L));
                    if (i9 >= i10) {
                        if (i9 <= i10) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 2:
                lf7 lf7Var = (lf7) obj2;
                qub qubVar6 = ((lf7) obj).d;
                if (qubVar6 != null && (qubVar = lf7Var.d) != null) {
                    return gg7Var.z4.compare(qubVar6, qubVar);
                }
                if (lf7Var.d != null) {
                    return 1;
                }
                return qubVar6 != null ? -1 : 0;
            case 3:
                SparseIntArray sparseIntArray = gg7Var.K0;
                i = sparseIntArray.get(((ar8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray.get(((ar8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
            default:
                SparseIntArray sparseIntArray2 = gg7Var.J0;
                i = sparseIntArray2.get(((ar8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray2.get(((ar8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
        }
        return i - i2;
    }
}
