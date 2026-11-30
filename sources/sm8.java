// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm8 implements fd, lgc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm8 b;

    public /* synthetic */ sm8(tm8 tm8Var, byte b) {
        this.a = b;
        this.b = tm8Var;
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((acc) obj).d == 1) {
            tob tobVar = (tob) view;
            boolean z = !tobVar.e.h;
            tm8 tm8Var = this.b;
            tm8Var.n = z;
            tobVar.setChecked(z);
            tm8Var.d.g3.O(true);
            tm8Var.Y(true);
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        tm8 tm8Var = this.b;
        switch (b) {
            case 0:
                tm8Var.c0();
                break;
            default:
                tm8Var.finishFragment();
                break;
        }
    }
}
