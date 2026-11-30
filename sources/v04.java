// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v04 extends b66 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v04(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // b66
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // b66
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // b66
    public final int p() {
        return -1;
    }
}
