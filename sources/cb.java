// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cb extends yi2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(xx4 xx4Var, Context context, s83 s83Var) {
        super(24, s83Var, context);
        this.d = (byte) 2;
        this.e = xx4Var;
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
                ((ki3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((xx4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb(ViewGroup viewGroup, Context context, ayb aybVar, byte b) {
        super(21, aybVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
