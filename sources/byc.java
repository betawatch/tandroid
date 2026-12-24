// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class byc extends sy8 {
    public final /* synthetic */ hyc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public byc(hyc hycVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = hycVar;
    }

    @Override // sy8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        hyc hycVar = this.W;
        hycVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], hycVar.Z.getMeasuredWidth()};
    }
}
