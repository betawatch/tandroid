// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gma extends fc2 {
    public final /* synthetic */ byte Md = 1;

    public /* synthetic */ gma(Context context, int i) {
        super(context, i);
    }

    @Override // fc2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Md) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = hl.M(24.0f);
                } else {
                    i = hl.q.x;
                    M = hl.M(24.0f);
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

    public /* synthetic */ gma(Context context, int i, boolean z, wz6 wz6Var, trb trbVar) {
        super(context, i, z, wz6Var, trbVar);
    }
}
