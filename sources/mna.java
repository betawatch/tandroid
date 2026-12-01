// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
