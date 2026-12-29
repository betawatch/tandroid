// default package

import android.util.SparseIntArray;
import java.util.Comparator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg7 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;

    public /* synthetic */ fg7(mk7 mk7Var, byte b) {
        this.a = b;
        this.b = mk7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if ((r13 instanceof s0c) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0062, code lost:
    
        if ((r13 instanceof s0c) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c3, code lost:
    
        if ((r13 instanceof s0c) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c8, code lost:
    
        if ((r13 instanceof s0c) == false) goto L57;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        g0c g0cVar;
        int i;
        int i2;
        byte b = this.a;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                g0c g0cVar2 = (g0c) obj;
                g0c g0cVar3 = (g0c) obj2;
                sj7 sj7Var = mk7Var.x4;
                int i3 = sj7Var == null ? Integer.MIN_VALUE : sj7Var.j.get(g0cVar2.id, TLObject.FLAG_31);
                sj7 sj7Var2 = mk7Var.x4;
                int i4 = sj7Var2 == null ? Integer.MIN_VALUE : sj7Var2.j.get(g0cVar3.id, TLObject.FLAG_31);
                if (!(g0cVar2 instanceof s0c)) {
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
                    zz6 mediaDataController = mk7Var.getMediaDataController();
                    long i5 = gj3.i(g0cVar2, mediaDataController.U(g0cVar2.id, 0L));
                    long i6 = gj3.i(g0cVar3, mediaDataController.U(g0cVar3.id, 0L));
                    if (i5 >= i6) {
                        if (i5 <= i6) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 1:
                g0c g0cVar4 = (g0c) obj;
                g0c g0cVar5 = (g0c) obj2;
                if (!(g0cVar4 instanceof s0c)) {
                    break;
                } else {
                    break;
                }
                if (g0cVar4.pinned) {
                    if (g0cVar5.pinned) {
                        int i7 = g0cVar4.pinnedNum;
                        int i8 = g0cVar5.pinnedNum;
                        if (i7 >= i8) {
                            if (i7 <= i8) {
                                return 0;
                            }
                        }
                        return 1;
                    }
                    return -1;
                }
                if (!g0cVar5.pinned) {
                    zz6 mediaDataController2 = mk7Var.getMediaDataController();
                    long i9 = gj3.i(g0cVar4, mediaDataController2.U(g0cVar4.id, 0L));
                    long i10 = gj3.i(g0cVar5, mediaDataController2.U(g0cVar5.id, 0L));
                    if (i9 >= i10) {
                        if (i9 <= i10) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 2:
                rj7 rj7Var = (rj7) obj2;
                g0c g0cVar6 = ((rj7) obj).d;
                if (g0cVar6 != null && (g0cVar = rj7Var.d) != null) {
                    return mk7Var.z4.compare(g0cVar6, g0cVar);
                }
                if (rj7Var.d != null) {
                    return 1;
                }
                return g0cVar6 != null ? -1 : 0;
            case 3:
                SparseIntArray sparseIntArray = mk7Var.K0;
                i = sparseIntArray.get(((zv8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray.get(((zv8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
            default:
                SparseIntArray sparseIntArray2 = mk7Var.J0;
                i = sparseIntArray2.get(((zv8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray2.get(((zv8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
        }
        return i - i2;
    }
}
