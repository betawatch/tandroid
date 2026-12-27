// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i74 extends yh6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i74(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // yh6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // yh6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // yh6
    public final int p() {
        return -1;
    }
}
