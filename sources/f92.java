// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class f92 extends ws8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public f92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // ws8, ct8
    public final int D(int i, bzc bzcVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        v82 v82Var = chatAttachAlertPhotoLayout.N;
        v82 v82Var2 = chatAttachAlertPhotoLayout.T;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        if (y42Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < y42Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            l17 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null && !chatAttachAlertPhotoLayout.n0(x0)) {
                if (ChatAttachAlertPhotoLayout.V1.size() + 1 <= chatAttachAlertPhotoLayout.E0()) {
                    int e0 = chatAttachAlertPhotoLayout.e0(x0, -1);
                    if (e0 == -1) {
                        e0 = ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
                        z = true;
                    } else {
                        x0.s = null;
                        z = false;
                    }
                    x0.s = bzcVar;
                    int childCount = v82Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = v82Var2.getChildAt(i2);
                        if (!(childAt instanceof yn8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((y42Var.n1 instanceof wx1) && y42Var.a3) {
                            ((yn8) childAt).e(e0, z, false);
                        } else {
                            ((yn8) childAt).e(-1, z, false);
                        }
                    }
                    int childCount2 = v82Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = v82Var.getChildAt(i3);
                        if (!(childAt2 instanceof yn8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((y42Var.n1 instanceof wx1) && y42Var.a3) {
                            ((yn8) childAt2).e(e0, z, false);
                        } else {
                            ((yn8) childAt2).e(-1, z, false);
                        }
                    }
                    y42Var.m1(z ? 1 : 2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override // ws8, ct8
    public final int G() {
        return ChatAttachAlertPhotoLayout.V1.size();
    }

    @Override // ws8, ct8
    public final boolean O() {
        y42 y42Var = this.a.d;
        return y42Var != null && y42Var.r1;
    }

    @Override // ws8, ct8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        l17 x0 = this.a.x0(i);
        if (x0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
    }

    @Override // ws8, ct8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.W1;
    }

    @Override // ws8, ct8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.a.X0();
    }

    @Override // ws8, ct8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.V1;
    }

    @Override // ws8, ct8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        l17 x0 = this.a.x0(i);
        return x0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(x0.C));
    }
}
