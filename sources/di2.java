// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class di2 implements td, kkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi2 b;

    public /* synthetic */ di2(gi2 gi2Var, byte b) {
        this.a = b;
        this.b = gi2Var;
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.e0((yfc) obj, (View) obj2);
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        gi2 gi2Var = this.b;
        switch (b) {
            case 0:
                gi2Var.f0();
                break;
            case 1:
                gi2Var.finishFragment();
                break;
            default:
                gi2Var.f0();
                break;
        }
    }
}
