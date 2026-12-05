// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lk1 extends u51 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk1(yy8 yy8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = yy8Var;
    }

    @Override // u51
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((ld2) obj).r2();
                break;
            case 1:
                ((ld2) obj).r2();
                break;
            default:
                ((yy8) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lk1(ld2 ld2Var, ld2 ld2Var2, byte b) {
        super(ld2Var);
        this.k = b;
        this.l = ld2Var2;
    }
}
