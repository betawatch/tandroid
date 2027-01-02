// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n04 extends i66 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n04(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // i66
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // i66
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // i66
    public final int p() {
        return -1;
    }
}
