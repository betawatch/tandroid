// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg2 implements fd, lgc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg2 b;

    public /* synthetic */ sg2(wg2 wg2Var, byte b) {
        this.a = b;
        this.b = wg2Var;
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.d0((acc) obj, (View) obj2);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        wg2 wg2Var = this.b;
        switch (b) {
            case 0:
                wg2Var.e0();
                break;
            case 1:
                wg2Var.finishFragment();
                break;
            default:
                wg2Var.e0();
                break;
        }
    }
}
