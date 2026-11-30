// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hoc extends tr8 {
    public final /* synthetic */ noc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hoc(noc nocVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = nocVar;
    }

    @Override // tr8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        noc nocVar = this.W;
        nocVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], nocVar.Z.getMeasuredWidth()};
    }
}
