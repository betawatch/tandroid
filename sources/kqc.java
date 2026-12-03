// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kqc extends nt8 {
    public final /* synthetic */ qqc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kqc(qqc qqcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = qqcVar;
    }

    @Override // nt8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        qqc qqcVar = this.W;
        qqcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], qqcVar.Z.getMeasuredWidth()};
    }
}
