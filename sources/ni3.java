// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ni3 extends cye {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bt4 b;

    public ni3(oi3 oi3Var, ni3 ni3Var) {
        this.b = oi3Var;
    }

    @Override // cye
    public final View b(int i) {
        byte b = this.a;
        bt4 bt4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((oi3) bt4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + bt4Var + " does not have a view");
        }
    }

    @Override // cye
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((oi3) this.b).A0;
            default:
                return false;
        }
    }

    public ni3(bt4 bt4Var) {
        this.b = bt4Var;
    }
}
