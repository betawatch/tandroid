// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class m34 extends dc6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m34(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // dc6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // dc6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // dc6
    public final int p() {
        return -1;
    }
}
