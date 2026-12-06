// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u24 extends m96 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u24(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // m96
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // m96
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // m96
    public final int p() {
        return -1;
    }
}
