// default package

import android.util.SparseIntArray;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qxb extends z97 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qxb(boolean z, SparseIntArray sparseIntArray, byte b) {
        super(2, z, false, null);
        this.U = b;
        this.V = sparseIntArray;
    }

    @Override // z97
    public final int h(int i) {
        byte b = this.U;
        Object obj = this.V;
        switch (b) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) obj;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey > 0 ? sparseIntArray.valueAt(indexOfKey) : cyb.Zl[i];
            case 1:
                return ((SparseIntArray) obj).get(i);
            default:
                return super.h(i);
        }
    }

    @Override // z97
    public final int j(int i) {
        byte b = this.U;
        Object obj = this.V;
        switch (b) {
            case 0:
                return ((SparseIntArray) obj).get(i);
            case 1:
                return ((SparseIntArray) obj).get(i);
            default:
                return super.j(i);
        }
    }

    @Override // z97
    public final void p(int i, int i2, int i3) {
        switch (this.U) {
            case 2:
                if (!((w0c) this.V).f2) {
                    super.p(i, i2, i3);
                    break;
                }
                break;
            default:
                super.p(i, i2, i3);
                break;
        }
    }

    @Override // z97
    public final void q(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        switch (this.U) {
            case 2:
                if (!((w0c) this.V).f2) {
                    super.q(i, i2, i3, i4, i5, i6, z, z2);
                    break;
                }
                break;
            default:
                super.q(i, i2, i3, i4, i5, i6, z, z2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxb(w0c w0cVar, int i, boolean z) {
        super(i, true, z, null);
        this.U = (byte) 2;
        this.V = w0cVar;
    }
}
