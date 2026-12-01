// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r78 implements uv7, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q88 b;

    public /* synthetic */ r78(q88 q88Var, byte b) {
        this.a = b;
        this.b = q88Var;
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        lt5 I0 = gl.I0(e8dVar, false);
        q88 q88Var = this.b;
        q88Var.c0 = I0;
        z78 z78Var = q88Var.h.b;
        int i = I0.a;
        int paddingTop = z78Var.getPaddingTop();
        lt5 lt5Var = q88Var.c0;
        z78Var.setPadding(i, paddingTop, lt5Var.c, gl.M(72.0f) + lt5Var.d);
        z78 z78Var2 = q88Var.n.b;
        int i2 = q88Var.c0.a;
        int paddingTop2 = z78Var2.getPaddingTop();
        lt5 lt5Var2 = q88Var.c0;
        z78Var2.setPadding(i2, paddingTop2, lt5Var2.c, gl.M(72.0f) + lt5Var2.d);
        FrameLayout frameLayout = q88Var.Q;
        lt5 lt5Var3 = q88Var.c0;
        frameLayout.setPadding(lt5Var3.a, 0, lt5Var3.c, lt5Var3.d);
        return e8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        q88 q88Var = this.b;
        switch (b) {
            case 1:
                q88Var.finishFragment();
                break;
            default:
                q88Var.A0();
                break;
        }
    }
}
