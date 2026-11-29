// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hla extends bd2 {
    public final /* synthetic */ byte Md = 1;

    public /* synthetic */ hla(Context context, int i) {
        super(context, i);
    }

    @Override // bd2
    public final int getParentWidth() {
        int i;
        int L;
        switch (this.Md) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    L = hm.L(24.0f);
                } else {
                    i = hm.q.x;
                    L = hm.L(24.0f);
                }
                return i - L;
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        byte b = this.Md;
        return false;
    }

    public /* synthetic */ hla(Context context, int i, boolean z, oz6 oz6Var, wqb wqbVar) {
        super(context, i, z, oz6Var, wqbVar);
    }
}
