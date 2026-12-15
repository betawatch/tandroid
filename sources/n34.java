// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class n34 extends pb6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n34(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // pb6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // pb6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // pb6
    public final int p() {
        return -1;
    }
}
