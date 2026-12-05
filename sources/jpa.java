// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jpa extends ld2 {
    public final /* synthetic */ byte Pd = 1;

    public /* synthetic */ jpa(Context context, int i) {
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
                    M = pl.M(24.0f);
                } else {
                    i = pl.q.x;
                    M = pl.M(24.0f);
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

    public /* synthetic */ jpa(Context context, int i, boolean z, z17 z17Var, hvb hvbVar) {
        super(context, i, z, z17Var, hvbVar);
    }
}
