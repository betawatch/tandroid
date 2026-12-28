// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class a72 extends hl8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public a72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // hl8, nl8
    public final int D(int i, daf dafVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        q62 q62Var = chatAttachAlertPhotoLayout.N;
        q62 q62Var2 = chatAttachAlertPhotoLayout.T;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        if (v22Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < v22Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            uu6 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null && !chatAttachAlertPhotoLayout.o0(x0)) {
                if (ChatAttachAlertPhotoLayout.V1.size() + 1 <= chatAttachAlertPhotoLayout.E0()) {
                    int f0 = chatAttachAlertPhotoLayout.f0(x0, -1);
                    if (f0 == -1) {
                        f0 = ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
                        z = true;
                    } else {
                        x0.s = null;
                        z = false;
                    }
                    x0.s = dafVar;
                    int childCount = q62Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = q62Var2.getChildAt(i2);
                        if (!(childAt instanceof lg8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((v22Var.n1 instanceof yv1) && v22Var.a3) {
                            ((lg8) childAt).e(f0, z, false);
                        } else {
                            ((lg8) childAt).e(-1, z, false);
                        }
                    }
                    int childCount2 = q62Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = q62Var.getChildAt(i3);
                        if (!(childAt2 instanceof lg8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((v22Var.n1 instanceof yv1) && v22Var.a3) {
                            ((lg8) childAt2).e(f0, z, false);
                        } else {
                            ((lg8) childAt2).e(-1, z, false);
                        }
                    }
                    v22Var.m1(z ? 1 : 2);
                    return f0;
                }
            }
        }
        return -1;
    }

    @Override // hl8, nl8
    public final int G() {
        return ChatAttachAlertPhotoLayout.V1.size();
    }

    @Override // hl8, nl8
    public final boolean O() {
        v22 v22Var = this.a.d;
        return v22Var != null && v22Var.r1;
    }

    @Override // hl8, nl8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        uu6 x0 = this.a.x0(i);
        if (x0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
    }

    @Override // hl8, nl8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.W1;
    }

    @Override // hl8, nl8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.a.X0();
    }

    @Override // hl8, nl8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.V1;
    }

    @Override // hl8, nl8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        uu6 x0 = this.a.x0(i);
        return x0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(x0.C));
    }
}
