// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bsa extends yd2 {
    public final /* synthetic */ byte je = 1;

    public /* synthetic */ bsa(Context context, int i) {
        super(context, i);
    }

    @Override // yd2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.je) {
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
        byte b = this.je;
        return false;
    }

    public /* synthetic */ bsa(Context context, int i, boolean z, y37 y37Var, cyb cybVar) {
        super(context, i, z, y37Var, cybVar);
    }
}
