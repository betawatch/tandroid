// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ qi3(ri3 ri3Var, View view, byte b) {
        this.a = b;
        this.b = ri3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        ri3 ri3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof xg3) {
                    ri3Var.P0.F0.i((xg3) view, false);
                    if (z) {
                        gl.e3(new jc((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof xg3) {
                    ri3Var.P0.F0.i((xg3) view, false);
                    if (z) {
                        gl.e3(new jc((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
