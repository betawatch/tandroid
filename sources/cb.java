// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class cb extends wk2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(y25 y25Var, Context context, ua3 ua3Var) {
        super(24, ua3Var, context);
        this.d = (byte) 2;
        this.e = y25Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.d;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                super.invalidate();
                ((fb) viewGroup).invalidate();
                break;
            case 1:
                super.invalidate();
                ((vl3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((y25) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb(ViewGroup viewGroup, Context context, krd krdVar, byte b) {
        super(21, krdVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
