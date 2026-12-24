// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l7d extends k59 {
    public final /* synthetic */ r7d c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7d(r7d r7dVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = r7dVar;
    }

    @Override // k59
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        r7d r7dVar = this.c0;
        r7dVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], r7dVar.c0.getMeasuredWidth()};
    }
}
