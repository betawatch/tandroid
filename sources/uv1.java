// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uv1 extends ys0 {
    public final /* synthetic */ zv1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv1(zv1 zv1Var, Context context, int i, krd krdVar) {
        super(i, krdVar, context);
        this.R = zv1Var;
    }

    @Override // ys0
    public final int getSideMenuWidth() {
        rx1 rx1Var = this.R.U;
        int i = rx1.Yd;
        return rx1Var.x7();
    }
}
