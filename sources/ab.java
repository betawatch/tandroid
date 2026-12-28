// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ab extends ji2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(yy4 yy4Var, Context context, x73 x73Var) {
        super(24, x73Var, context);
        this.d = (byte) 2;
        this.e = yy4Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.d;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                super.invalidate();
                ((db) viewGroup).invalidate();
                break;
            case 1:
                super.invalidate();
                ((xi3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((yy4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ab(ViewGroup viewGroup, Context context, wie wieVar, byte b) {
        super(21, wieVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
