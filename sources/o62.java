// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class o62 extends kh8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public o62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // kh8, qh8
    public final int D(int i, sjc sjcVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        f62 f62Var = chatAttachAlertPhotoLayout.K;
        f62 f62Var2 = chatAttachAlertPhotoLayout.Q;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        if (j22Var.W2 < 0 || ChatAttachAlertPhotoLayout.L1.size() < j22Var.W2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.J1;
            sr6 t0 = chatAttachAlertPhotoLayout.t0(i);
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
                    t0.s = sjcVar;
                    int childCount = f62Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = f62Var2.getChildAt(i2);
                        if (!(childAt instanceof mc8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((j22Var.k1 instanceof ov1) && j22Var.X2) {
                            ((mc8) childAt).c(e0, z, false);
                        } else {
                            ((mc8) childAt).c(-1, z, false);
                        }
                    }
                    int childCount2 = f62Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = f62Var.getChildAt(i3);
                        if (!(childAt2 instanceof mc8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((j22Var.k1 instanceof ov1) && j22Var.X2) {
                            ((mc8) childAt2).c(e0, z, false);
                        } else {
                            ((mc8) childAt2).c(-1, z, false);
                        }
                    }
                    j22Var.m1(z ? 1 : 2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override // kh8, qh8
    public final int G() {
        return ChatAttachAlertPhotoLayout.L1.size();
    }

    @Override // kh8, qh8
    public final boolean O() {
        j22 j22Var = this.a.d;
        return j22Var != null && j22Var.o1;
    }

    @Override // kh8, qh8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        sr6 t0 = this.a.t0(i);
        if (t0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(t0.C));
    }

    @Override // kh8, qh8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.M1;
    }

    @Override // kh8, qh8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        this.a.O0();
    }

    @Override // kh8, qh8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.L1;
    }

    @Override // kh8, qh8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        sr6 t0 = this.a.t0(i);
        return t0 != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(t0.C));
    }
}
