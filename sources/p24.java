// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
