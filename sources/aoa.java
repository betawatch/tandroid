// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class aoa extends ld2 {
    public final /* synthetic */ byte Pd = 1;

    public /* synthetic */ aoa(Context context, int i) {
        super(context, i);
    }

    @Override // ld2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Pd) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = ol.M(24.0f);
                } else {
                    i = ol.q.x;
                    M = ol.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        byte b = this.Pd;
        return false;
    }

    public /* synthetic */ aoa(Context context, int i, boolean z, n17 n17Var, rtb rtbVar) {
        super(context, i, z, n17Var, rtbVar);
    }
}
