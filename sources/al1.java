// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class al1 extends m61 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al1(k29 k29Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = k29Var;
    }

    @Override // m61
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((pd2) obj).B2();
                break;
            case 1:
                ((pd2) obj).B2();
                break;
            default:
                ((k29) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ al1(pd2 pd2Var, pd2 pd2Var2, byte b) {
        super(pd2Var);
        this.k = b;
        this.l = pd2Var2;
    }
}
