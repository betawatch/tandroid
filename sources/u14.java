// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class u14 extends b86 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u14(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // b86
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // b86
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // b86
    public final int p() {
        return -1;
    }
}
