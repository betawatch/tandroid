// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class suc extends bx8 {
    public final /* synthetic */ yuc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public suc(yuc yucVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = yucVar;
    }

    @Override // bx8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        yuc yucVar = this.W;
        yucVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], yucVar.Z.getMeasuredWidth()};
    }
}
