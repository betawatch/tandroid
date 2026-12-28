// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hhf extends rw8 {
    public final /* synthetic */ lhf c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hhf(lhf lhfVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = lhfVar;
    }

    @Override // rw8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        lhf lhfVar = this.c0;
        lhfVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], lhfVar.c0.getMeasuredWidth()};
    }
}
