// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ab extends ki2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(zy4 zy4Var, Context context, y73 y73Var) {
        super(24, y73Var, context);
        this.d = (byte) 2;
        this.e = zy4Var;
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
                ((yi3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((zy4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ab(ViewGroup viewGroup, Context context, ule uleVar, byte b) {
        super(21, uleVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
