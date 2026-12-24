// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class c72 extends kn8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public c72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // kn8, qn8
    public final int D(int i, fsc fscVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        s62 s62Var = chatAttachAlertPhotoLayout.K;
        s62 s62Var2 = chatAttachAlertPhotoLayout.Q;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (u22Var.W2 < 0 || ChatAttachAlertPhotoLayout.S1.size() < u22Var.W2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.Q1;
            xv6 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null && !chatAttachAlertPhotoLayout.n0(x0)) {
                if (ChatAttachAlertPhotoLayout.S1.size() + 1 <= chatAttachAlertPhotoLayout.E0()) {
                    int e0 = chatAttachAlertPhotoLayout.e0(x0, -1);
                    if (e0 == -1) {
                        e0 = ChatAttachAlertPhotoLayout.T1.indexOf(Integer.valueOf(x0.C));
                        z = true;
                    } else {
                        x0.s = null;
                        z = false;
                    }
                    x0.s = fscVar;
                    int childCount = s62Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = s62Var2.getChildAt(i2);
                        if (!(childAt instanceof li8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((u22Var.k1 instanceof zv1) && u22Var.X2) {
                            ((li8) childAt).e(e0, z, false);
                        } else {
                            ((li8) childAt).e(-1, z, false);
                        }
                    }
                    int childCount2 = s62Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = s62Var.getChildAt(i3);
                        if (!(childAt2 instanceof li8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((u22Var.k1 instanceof zv1) && u22Var.X2) {
                            ((li8) childAt2).e(e0, z, false);
                        } else {
                            ((li8) childAt2).e(-1, z, false);
                        }
                    }
                    u22Var.m1(z ? 1 : 2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override // kn8, qn8
    public final int G() {
        return ChatAttachAlertPhotoLayout.S1.size();
    }

    @Override // kn8, qn8
    public final boolean O() {
        u22 u22Var = this.a.d;
        return u22Var != null && u22Var.o1;
    }

    @Override // kn8, qn8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        xv6 x0 = this.a.x0(i);
        if (x0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.T1.indexOf(Integer.valueOf(x0.C));
    }

    @Override // kn8, qn8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.T1;
    }

    @Override // kn8, qn8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        this.a.X0();
    }

    @Override // kn8, qn8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.S1;
    }

    @Override // kn8, qn8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        xv6 x0 = this.a.x0(i);
        return x0 != null && ChatAttachAlertPhotoLayout.S1.containsKey(Integer.valueOf(x0.C));
    }
}
