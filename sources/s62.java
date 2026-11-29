// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class s62 extends if8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public s62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // if8, of8
    public final int D(int i, qhc qhcVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        j62 j62Var = chatAttachAlertPhotoLayout.r;
        j62 j62Var2 = chatAttachAlertPhotoLayout.F;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        if (o22Var.P3 < 0 || ChatAttachAlertPhotoLayout.z1.size() < o22Var.P3 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.x1;
            lq6 e0 = chatAttachAlertPhotoLayout.e0(i);
            if (e0 != null && !chatAttachAlertPhotoLayout.Z(e0)) {
                if (ChatAttachAlertPhotoLayout.z1.size() + 1 <= chatAttachAlertPhotoLayout.j0()) {
                    int Q = chatAttachAlertPhotoLayout.Q(e0, -1);
                    if (Q == -1) {
                        Q = ChatAttachAlertPhotoLayout.A1.indexOf(Integer.valueOf(e0.C));
                        z = true;
                    } else {
                        e0.s = null;
                        z = false;
                    }
                    e0.s = qhcVar;
                    int childCount = j62Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = j62Var2.getChildAt(i2);
                        if (!(childAt instanceof ma8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((o22Var.Z1 instanceof zv1) && o22Var.Q3) {
                            ((ma8) childAt).b(Q, z, false);
                        } else {
                            ((ma8) childAt).b(-1, z, false);
                        }
                    }
                    int childCount2 = j62Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = j62Var.getChildAt(i3);
                        if (!(childAt2 instanceof ma8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((o22Var.Z1 instanceof zv1) && o22Var.Q3) {
                            ((ma8) childAt2).b(Q, z, false);
                        } else {
                            ((ma8) childAt2).b(-1, z, false);
                        }
                    }
                    o22Var.G1(z ? 1 : 2);
                    return Q;
                }
            }
        }
        return -1;
    }

    @Override // if8, of8
    public final int G() {
        return ChatAttachAlertPhotoLayout.z1.size();
    }

    @Override // if8, of8
    public final boolean O() {
        o22 o22Var = this.a.b;
        return o22Var != null && o22Var.c2;
    }

    @Override // if8, of8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        lq6 e0 = this.a.e0(i);
        if (e0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.A1.indexOf(Integer.valueOf(e0.C));
    }

    @Override // if8, of8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.A1;
    }

    @Override // if8, of8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        this.a.z0();
    }

    @Override // if8, of8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.z1;
    }

    @Override // if8, of8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        lq6 e0 = this.a.e0(i);
        return e0 != null && ChatAttachAlertPhotoLayout.z1.containsKey(Integer.valueOf(e0.C));
    }
}
