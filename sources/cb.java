// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cb extends yi2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(ux4 ux4Var, Context context, s83 s83Var) {
        super(24, s83Var, context);
        this.d = (byte) 2;
        this.e = ux4Var;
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
                ((ji3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((ux4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb(ViewGroup viewGroup, Context context, rxb rxbVar, byte b) {
        super(21, rxbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
