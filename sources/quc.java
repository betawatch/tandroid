// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class quc extends ax8 {
    public final /* synthetic */ wuc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public quc(wuc wucVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = wucVar;
    }

    @Override // ax8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        wuc wucVar = this.W;
        wucVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], wucVar.Z.getMeasuredWidth()};
    }
}
