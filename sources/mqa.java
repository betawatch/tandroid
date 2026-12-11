// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mqa extends td2 {
    public final /* synthetic */ byte Yd = 1;

    public /* synthetic */ mqa(Context context, int i) {
        super(context, i);
    }

    @Override // td2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Yd) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = am.M(24.0f);
                } else {
                    i = am.q.x;
                    M = am.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        byte b = this.Yd;
        return false;
    }

    public /* synthetic */ mqa(Context context, int i, boolean z, x27 x27Var, ewb ewbVar) {
        super(context, i, z, x27Var, ewbVar);
    }
}
