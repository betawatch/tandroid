// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e24 extends m86 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e24(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // m86
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // m86
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // m86
    public final int p() {
        return -1;
    }
}
