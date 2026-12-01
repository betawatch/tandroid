// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ mj3(nj3 nj3Var, View view, byte b) {
        this.a = b;
        this.b = nj3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        nj3 nj3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof th3) {
                    nj3Var.P0.F0.i((th3) view, false);
                    if (z) {
                        gl.e3(new jc((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof th3) {
                    nj3Var.P0.F0.i((th3) view, false);
                    if (z) {
                        gl.e3(new jc((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
