// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class p24 extends w86 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p24(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // w86
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // w86
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // w86
    public final int p() {
        return -1;
    }
}
