// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b6d extends l49 {
    public final /* synthetic */ h6d c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6d(h6d h6dVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = h6dVar;
    }

    @Override // l49
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        h6d h6dVar = this.c0;
        h6dVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], h6dVar.c0.getMeasuredWidth()};
    }
}
