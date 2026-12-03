// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jqc extends mt8 {
    public final /* synthetic */ pqc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqc(pqc pqcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = pqcVar;
    }

    @Override // mt8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        pqc pqcVar = this.W;
        pqcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], pqcVar.Z.getMeasuredWidth()};
    }
}
