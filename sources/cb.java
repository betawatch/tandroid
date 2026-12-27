// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class cb extends vk2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(x25 x25Var, Context context, ta3 ta3Var) {
        super(24, ta3Var, context);
        this.d = (byte) 2;
        this.e = x25Var;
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
                ((ul3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((x25) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb(ViewGroup viewGroup, Context context, bqd bqdVar, byte b) {
        super(21, bqdVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
