// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class psc extends yv8 {
    public final /* synthetic */ vsc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public psc(vsc vscVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = vscVar;
    }

    @Override // yv8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        vsc vscVar = this.W;
        vscVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], vscVar.Z.getMeasuredWidth()};
    }
}
