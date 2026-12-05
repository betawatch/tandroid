// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fr8 extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr8 b;

    public /* synthetic */ fr8(mr8 mr8Var, byte b) {
        this.a = b;
        this.b = mr8Var;
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        mr8 mr8Var = this.b;
        switch (b) {
            case 0:
                mr8Var.b.invalidate();
                mr8Var.y0();
                break;
            default:
                mr8Var.b.invalidate();
                mr8Var.y0();
                break;
        }
    }
}
