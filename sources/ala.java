// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ala extends ec2 {
    public final /* synthetic */ byte Md = 1;

    public /* synthetic */ ala(Context context, int i) {
        super(context, i);
    }

    @Override // ec2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Md) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = gl.M(24.0f);
                } else {
                    i = gl.q.x;
                    M = gl.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        byte b = this.Md;
        return false;
    }

    public /* synthetic */ ala(Context context, int i, boolean z, vy6 vy6Var, kqb kqbVar) {
        super(context, i, z, vy6Var, kqbVar);
    }
}
