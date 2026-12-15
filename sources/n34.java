// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n34 extends rb6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n34(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // rb6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // rb6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // rb6
    public final int p() {
        return -1;
    }
}
