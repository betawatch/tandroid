// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o74 extends ei6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o74(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // ei6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // ei6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // ei6
    public final int p() {
        return -1;
    }
}
