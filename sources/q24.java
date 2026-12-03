// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class q24 extends x86 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q24(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // x86
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // x86
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // x86
    public final int p() {
        return -1;
    }
}
