// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cb extends mi2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(ix4 ix4Var, Context context, g83 g83Var) {
        super(24, g83Var, context);
        this.d = (byte) 2;
        this.e = ix4Var;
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
                ((yh3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((ix4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb(ViewGroup viewGroup, Context context, iwb iwbVar, byte b) {
        super(21, iwbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
