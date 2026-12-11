// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bb extends mi2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(gx4 gx4Var, Context context, e83 e83Var) {
        super(24, e83Var, context);
        this.d = (byte) 2;
        this.e = gx4Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.d;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                super.invalidate();
                ((eb) viewGroup).invalidate();
                break;
            case 1:
                super.invalidate();
                ((xh3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((gx4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bb(ViewGroup viewGroup, Context context, ewb ewbVar, byte b) {
        super(21, ewbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
