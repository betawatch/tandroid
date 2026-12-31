// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cb extends xg2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(jw4 jw4Var, Context context, j63 j63Var) {
        super(24, j63Var, context);
        this.d = (byte) 2;
        this.e = jw4Var;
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
                ((hh3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((jw4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb(ViewGroup viewGroup, Context context, wue wueVar, byte b) {
        super(21, wueVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
