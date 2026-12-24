// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cb extends yi2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(dy4 dy4Var, Context context, n83 n83Var) {
        super(24, n83Var, context);
        this.d = (byte) 2;
        this.e = dy4Var;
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
                ((ii3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((dy4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb(ViewGroup viewGroup, Context context, k0c k0cVar, byte b) {
        super(21, k0cVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
