// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class iuc extends xw8 {
    public final /* synthetic */ ouc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iuc(ouc oucVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = oucVar;
    }

    @Override // xw8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        ouc oucVar = this.W;
        oucVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], oucVar.Z.getMeasuredWidth()};
    }
}
