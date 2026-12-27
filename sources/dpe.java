// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dpe extends g49 {
    public final /* synthetic */ jpe c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpe(jpe jpeVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = jpeVar;
    }

    @Override // g49
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        jpe jpeVar = this.c0;
        jpeVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], jpeVar.c0.getMeasuredWidth()};
    }
}
