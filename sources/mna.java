// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class mna extends yc2 {
    public final /* synthetic */ byte Md = 1;

    public /* synthetic */ mna(Context context, int i) {
        super(context, i);
    }

    @Override // yc2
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

    public /* synthetic */ mna(Context context, int i, boolean z, u07 u07Var, atb atbVar) {
        super(context, i, z, u07Var, atbVar);
    }
}
