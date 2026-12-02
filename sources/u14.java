// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
