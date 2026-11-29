// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jnc extends sq8 {
    public final /* synthetic */ pnc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jnc(pnc pncVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = pncVar;
    }

    @Override // sq8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        pnc pncVar = this.W;
        pncVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], pncVar.Z.getMeasuredWidth()};
    }
}
