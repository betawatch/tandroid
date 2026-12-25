// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class om1 extends t71 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om1(s89 s89Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = s89Var;
    }

    @Override // t71
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((dg2) obj).y2();
                break;
            case 1:
                ((dg2) obj).y2();
                break;
            default:
                ((s89) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ om1(dg2 dg2Var, dg2 dg2Var2, byte b) {
        super(dg2Var);
        this.k = b;
        this.l = dg2Var2;
    }
}
