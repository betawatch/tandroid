// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v14 extends c86 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v14(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // c86
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // c86
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // c86
    public final int p() {
        return -1;
    }
}
