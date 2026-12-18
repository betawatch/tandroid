// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cb extends ck2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(a25 a25Var, Context context, y93 y93Var) {
        super(24, y93Var, context);
        this.d = (byte) 2;
        this.e = a25Var;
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
                ((yk3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((a25) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb(ViewGroup viewGroup, Context context, f6c f6cVar, byte b) {
        super(21, f6cVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
