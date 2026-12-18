// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c5d extends w39 {
    public final /* synthetic */ i5d c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5d(i5d i5dVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = i5dVar;
    }

    @Override // w39
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        i5d i5dVar = this.c0;
        i5dVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], i5dVar.c0.getMeasuredWidth()};
    }
}
