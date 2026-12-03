// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
