// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cb extends dl2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(c35 c35Var, Context context, ab3 ab3Var) {
        super(24, ab3Var, context);
        this.d = (byte) 2;
        this.e = c35Var;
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
                ((am3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((c35) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb(ViewGroup viewGroup, Context context, z6c z6cVar, byte b) {
        super(21, z6cVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
