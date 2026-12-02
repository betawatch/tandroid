// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class boa extends ld2 {
    public final /* synthetic */ byte Pd = 1;

    public /* synthetic */ boa(Context context, int i) {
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

    public /* synthetic */ boa(Context context, int i, boolean z, o17 o17Var, stb stbVar) {
        super(context, i, z, o17Var, stbVar);
    }
}
