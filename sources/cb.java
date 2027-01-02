// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class cb extends cg2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(pu4 pu4Var, Context context, e53 e53Var) {
        super(24, e53Var, context);
        this.d = (byte) 2;
        this.e = pu4Var;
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
                ((fg3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((pu4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb(ViewGroup viewGroup, Context context, ave aveVar, byte b) {
        super(21, aveVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
