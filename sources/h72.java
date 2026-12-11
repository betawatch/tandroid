// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class h72 extends nk8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public h72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // nk8, uk8
    public final int D(int i, wmc wmcVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        y62 y62Var = chatAttachAlertPhotoLayout.K;
        y62 y62Var2 = chatAttachAlertPhotoLayout.Q;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (b32Var.W2 < 0 || ChatAttachAlertPhotoLayout.L1.size() < b32Var.W2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.J1;
            vt6 t0 = chatAttachAlertPhotoLayout.t0(i);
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
                    t0.s = wmcVar;
                    int childCount = y62Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = y62Var2.getChildAt(i2);
                        if (!(childAt instanceof of8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((b32Var.k1 instanceof hw1) && b32Var.X2) {
                            ((of8) childAt).c(e0, z, false);
                        } else {
                            ((of8) childAt).c(-1, z, false);
                        }
                    }
                    int childCount2 = y62Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = y62Var.getChildAt(i3);
                        if (!(childAt2 instanceof of8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((b32Var.k1 instanceof hw1) && b32Var.X2) {
                            ((of8) childAt2).c(e0, z, false);
                        } else {
                            ((of8) childAt2).c(-1, z, false);
                        }
                    }
                    b32Var.m1(z ? 1 : 2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override // nk8, uk8
    public final int G() {
        return ChatAttachAlertPhotoLayout.L1.size();
    }

    @Override // nk8, uk8
    public final boolean O() {
        b32 b32Var = this.a.d;
        return b32Var != null && b32Var.o1;
    }

    @Override // nk8, uk8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        vt6 t0 = this.a.t0(i);
        if (t0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(t0.C));
    }

    @Override // nk8, uk8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.M1;
    }

    @Override // nk8, uk8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        this.a.O0();
    }

    @Override // nk8, uk8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.L1;
    }

    @Override // nk8, uk8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        vt6 t0 = this.a.t0(i);
        return t0 != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(t0.C));
    }
}
