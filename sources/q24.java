// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q24 extends h96 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q24(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // h96
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // h96
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // h96
    public final int p() {
        return -1;
    }
}
