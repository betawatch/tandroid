// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qm1 extends v71 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm1(r99 r99Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = r99Var;
    }

    @Override // v71
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((eg2) obj).y2();
                break;
            case 1:
                ((eg2) obj).y2();
                break;
            default:
                ((r99) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qm1(eg2 eg2Var, eg2 eg2Var2, byte b) {
        super(eg2Var);
        this.k = b;
        this.l = eg2Var2;
    }
}
