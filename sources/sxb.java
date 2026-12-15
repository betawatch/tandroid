// default package

import android.util.SparseIntArray;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sxb extends aa7 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sxb(boolean z, SparseIntArray sparseIntArray, byte b) {
        super(2, z, false, null);
        this.U = b;
        this.V = sparseIntArray;
    }

    @Override // aa7
    public final int h(int i) {
        byte b = this.U;
        Object obj = this.V;
        switch (b) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) obj;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey > 0 ? sparseIntArray.valueAt(indexOfKey) : eyb.Zl[i];
            case 1:
                return ((SparseIntArray) obj).get(i);
            default:
                return super.h(i);
        }
    }

    @Override // aa7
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

    @Override // aa7
    public final void p(int i, int i2, int i3) {
        switch (this.U) {
            case 2:
                if (!((y0c) this.V).f2) {
                    super.p(i, i2, i3);
                    break;
                }
                break;
            default:
                super.p(i, i2, i3);
                break;
        }
    }

    @Override // aa7
    public final void q(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        switch (this.U) {
            case 2:
                if (!((y0c) this.V).f2) {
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
    public sxb(y0c y0cVar, int i, boolean z) {
        super(i, true, z, null);
        this.U = (byte) 2;
        this.V = y0cVar;
    }
}
