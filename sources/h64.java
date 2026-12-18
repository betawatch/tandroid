// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h64 extends vg6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h64(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // vg6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // vg6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // vg6
    public final int p() {
        return -1;
    }
}
