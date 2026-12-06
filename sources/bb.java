// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bb extends ii2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(dx4 dx4Var, Context context, b83 b83Var) {
        super(24, b83Var, context);
        this.d = (byte) 2;
        this.e = dx4Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.d;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                super.invalidate();
                ((eb) viewGroup).invalidate();
                break;
            case 1:
                super.invalidate();
                ((sh3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((dx4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bb(ViewGroup viewGroup, Context context, nvb nvbVar, byte b) {
        super(21, nvbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
