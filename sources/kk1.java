// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kk1 extends v51 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk1(vu8 vu8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = vu8Var;
    }

    @Override // v51
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((bd2) obj).r2();
                break;
            case 1:
                ((bd2) obj).r2();
                break;
            default:
                ((vu8) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kk1(bd2 bd2Var, bd2 bd2Var2, byte b) {
        super(bd2Var);
        this.k = b;
        this.l = bd2Var2;
    }
}
