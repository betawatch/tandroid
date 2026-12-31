// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class itf extends it8 {
    public final /* synthetic */ mtf c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public itf(mtf mtfVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = mtfVar;
    }

    @Override // it8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        mtf mtfVar = this.c0;
        mtfVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], mtfVar.c0.getMeasuredWidth()};
    }
}
