// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uuc extends dx8 {
    public final /* synthetic */ avc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uuc(avc avcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = avcVar;
    }

    @Override // dx8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        avc avcVar = this.W;
        avcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], avcVar.Z.getMeasuredWidth()};
    }
}
