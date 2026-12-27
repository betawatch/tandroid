// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sqe extends f59 {
    public final /* synthetic */ yqe c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sqe(yqe yqeVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = yqeVar;
    }

    @Override // f59
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        yqe yqeVar = this.c0;
        yqeVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], yqeVar.c0.getMeasuredWidth()};
    }
}
