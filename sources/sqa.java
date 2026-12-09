// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sqa extends vd2 {
    public final /* synthetic */ byte Nd = 1;

    public /* synthetic */ sqa(Context context, int i) {
        super(context, i);
    }

    @Override // vd2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Nd) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = bm.M(24.0f);
                } else {
                    i = bm.q.x;
                    M = bm.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        byte b = this.Nd;
        return false;
    }

    public /* synthetic */ sqa(Context context, int i, boolean z, j37 j37Var, iwb iwbVar) {
        super(context, i, z, j37Var, iwbVar);
    }
}
