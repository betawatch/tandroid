// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mpc extends xs8 {
    public final /* synthetic */ spc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpc(spc spcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = spcVar;
    }

    @Override // xs8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        spc spcVar = this.W;
        spcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], spcVar.Z.getMeasuredWidth()};
    }
}
