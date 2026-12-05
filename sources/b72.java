// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class b72 extends ij8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public b72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // ij8, oj8
    public final int D(int i, emc emcVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        s62 s62Var = chatAttachAlertPhotoLayout.K;
        s62 s62Var2 = chatAttachAlertPhotoLayout.Q;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (w22Var.W2 < 0 || ChatAttachAlertPhotoLayout.L1.size() < w22Var.W2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.J1;
            ws6 t0 = chatAttachAlertPhotoLayout.t0(i);
            if (t0 != null && !chatAttachAlertPhotoLayout.m0(t0)) {
                if (ChatAttachAlertPhotoLayout.L1.size() + 1 <= chatAttachAlertPhotoLayout.y0()) {
                    int e0 = chatAttachAlertPhotoLayout.e0(t0, -1);
                    if (e0 == -1) {
                        e0 = ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(t0.C));
                        z = true;
                    } else {
                        t0.s = null;
                        z = false;
                    }
                    t0.s = emcVar;
                    int childCount = s62Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = s62Var2.getChildAt(i2);
                        if (!(childAt instanceof le8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((w22Var.k1 instanceof bw1) && w22Var.X2) {
                            ((le8) childAt).c(e0, z, false);
                        } else {
                            ((le8) childAt).c(-1, z, false);
                        }
                    }
                    int childCount2 = s62Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = s62Var.getChildAt(i3);
                        if (!(childAt2 instanceof le8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((w22Var.k1 instanceof bw1) && w22Var.X2) {
                            ((le8) childAt2).c(e0, z, false);
                        } else {
                            ((le8) childAt2).c(-1, z, false);
                        }
                    }
                    w22Var.m1(z ? 1 : 2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override // ij8, oj8
    public final int G() {
        return ChatAttachAlertPhotoLayout.L1.size();
    }

    @Override // ij8, oj8
    public final boolean O() {
        w22 w22Var = this.a.d;
        return w22Var != null && w22Var.o1;
    }

    @Override // ij8, oj8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ws6 t0 = this.a.t0(i);
        if (t0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(t0.C));
    }

    @Override // ij8, oj8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.M1;
    }

    @Override // ij8, oj8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        this.a.O0();
    }

    @Override // ij8, oj8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.L1;
    }

    @Override // ij8, oj8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ws6 t0 = this.a.t0(i);
        return t0 != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(t0.C));
    }
}
