// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rk1 extends z51 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk1(hz8 hz8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = hz8Var;
    }

    @Override // z51
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((qd2) obj).q2();
                break;
            case 1:
                ((qd2) obj).q2();
                break;
            default:
                ((hz8) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rk1(qd2 qd2Var, qd2 qd2Var2, byte b) {
        super(qd2Var);
        this.k = b;
        this.l = qd2Var2;
    }
}
