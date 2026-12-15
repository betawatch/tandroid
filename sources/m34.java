// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class m34 extends ob6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m34(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // ob6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // ob6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // ob6
    public final int p() {
        return -1;
    }
}
