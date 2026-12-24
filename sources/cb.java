// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cb extends fl2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(e35 e35Var, Context context, cb3 cb3Var) {
        super(24, cb3Var, context);
        this.d = (byte) 2;
        this.e = e35Var;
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
                ((cm3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((e35) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb(ViewGroup viewGroup, Context context, h8c h8cVar, byte b) {
        super(21, h8cVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
