// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class boa extends md2 {
    public final /* synthetic */ byte Pd = 1;

    public /* synthetic */ boa(Context context, int i) {
        super(context, i);
    }

    @Override // md2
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

    public /* synthetic */ boa(Context context, int i, boolean z, p17 p17Var, stb stbVar) {
        super(context, i, z, p17Var, stbVar);
    }
}
