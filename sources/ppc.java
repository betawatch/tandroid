// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ppc extends ys8 {
    public final /* synthetic */ vpc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ppc(vpc vpcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = vpcVar;
    }

    @Override // ys8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        vpc vpcVar = this.W;
        vpcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], vpcVar.Z.getMeasuredWidth()};
    }
}
