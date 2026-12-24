// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mi3 extends r1f {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ et4 b;

    public mi3(ni3 ni3Var, mi3 mi3Var) {
        this.b = ni3Var;
    }

    @Override // r1f
    public final View b(int i) {
        byte b = this.a;
        et4 et4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((ni3) et4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + et4Var + " does not have a view");
        }
    }

    @Override // r1f
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((ni3) this.b).A0;
            default:
                return false;
        }
    }

    public mi3(et4 et4Var) {
        this.b = et4Var;
    }
}
