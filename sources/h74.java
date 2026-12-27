// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h74 extends wh6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h74(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // wh6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // wh6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // wh6
    public final int p() {
        return -1;
    }
}
