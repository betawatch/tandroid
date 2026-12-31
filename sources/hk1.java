// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hk1 extends a61 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk1(hx8 hx8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = hx8Var;
    }

    @Override // a61
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((hc2) obj).B2();
                break;
            case 1:
                ((hc2) obj).B2();
                break;
            default:
                ((hx8) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hk1(hc2 hc2Var, hc2 hc2Var2, byte b) {
        super(hc2Var);
        this.k = b;
        this.l = hc2Var2;
    }
}
