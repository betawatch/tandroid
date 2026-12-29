// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class flf extends iy8 {
    public final /* synthetic */ jlf c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public flf(jlf jlfVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = jlfVar;
    }

    @Override // iy8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        jlf jlfVar = this.c0;
        jlfVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], jlfVar.c0.getMeasuredWidth()};
    }
}
