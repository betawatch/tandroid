// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k34 extends mb6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k34(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // mb6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // mb6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // mb6
    public final int p() {
        return -1;
    }
}
