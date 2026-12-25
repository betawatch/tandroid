// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m74 extends ci6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m74(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // ci6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // ci6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // ci6
    public final int p() {
        return -1;
    }
}
