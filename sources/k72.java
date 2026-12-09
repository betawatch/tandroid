// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class k72 extends xk8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public k72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // xk8, dl8
    public final int D(int i, gnc gncVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        b72 b72Var = chatAttachAlertPhotoLayout.K;
        b72 b72Var2 = chatAttachAlertPhotoLayout.Q;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        if (f32Var.W2 < 0 || ChatAttachAlertPhotoLayout.L1.size() < f32Var.W2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.J1;
            hu6 t0 = chatAttachAlertPhotoLayout.t0(i);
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
                    t0.s = gncVar;
                    int childCount = b72Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = b72Var2.getChildAt(i2);
                        if (!(childAt instanceof xf8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((f32Var.k1 instanceof kw1) && f32Var.X2) {
                            ((xf8) childAt).c(e0, z, false);
                        } else {
                            ((xf8) childAt).c(-1, z, false);
                        }
                    }
                    int childCount2 = b72Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = b72Var.getChildAt(i3);
                        if (!(childAt2 instanceof xf8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((f32Var.k1 instanceof kw1) && f32Var.X2) {
                            ((xf8) childAt2).c(e0, z, false);
                        } else {
                            ((xf8) childAt2).c(-1, z, false);
                        }
                    }
                    f32Var.m1(z ? 1 : 2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override // xk8, dl8
    public final int G() {
        return ChatAttachAlertPhotoLayout.L1.size();
    }

    @Override // xk8, dl8
    public final boolean O() {
        f32 f32Var = this.a.d;
        return f32Var != null && f32Var.o1;
    }

    @Override // xk8, dl8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        hu6 t0 = this.a.t0(i);
        if (t0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(t0.C));
    }

    @Override // xk8, dl8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.M1;
    }

    @Override // xk8, dl8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        this.a.O0();
    }

    @Override // xk8, dl8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.L1;
    }

    @Override // xk8, dl8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        hu6 t0 = this.a.t0(i);
        return t0 != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(t0.C));
    }
}
