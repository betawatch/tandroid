// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class a92 extends st8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public a92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // st8, yt8
    public final int D(int i, sje sjeVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        q82 q82Var = chatAttachAlertPhotoLayout.N;
        q82 q82Var2 = chatAttachAlertPhotoLayout.T;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (t42Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < t42Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            t17 x0 = chatAttachAlertPhotoLayout.x0(i);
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
                    x0.s = sjeVar;
                    int childCount = q82Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = q82Var2.getChildAt(i2);
                        if (!(childAt instanceof uo8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((t42Var.n1 instanceof rx1) && t42Var.a3) {
                            ((uo8) childAt).e(f0, z, false);
                        } else {
                            ((uo8) childAt).e(-1, z, false);
                        }
                    }
                    int childCount2 = q82Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = q82Var.getChildAt(i3);
                        if (!(childAt2 instanceof uo8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((t42Var.n1 instanceof rx1) && t42Var.a3) {
                            ((uo8) childAt2).e(f0, z, false);
                        } else {
                            ((uo8) childAt2).e(-1, z, false);
                        }
                    }
                    t42Var.m1(z ? 1 : 2);
                    return f0;
                }
            }
        }
        return -1;
    }

    @Override // st8, yt8
    public final int G() {
        return ChatAttachAlertPhotoLayout.V1.size();
    }

    @Override // st8, yt8
    public final boolean O() {
        t42 t42Var = this.a.d;
        return t42Var != null && t42Var.r1;
    }

    @Override // st8, yt8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        t17 x0 = this.a.x0(i);
        if (x0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
    }

    @Override // st8, yt8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.W1;
    }

    @Override // st8, yt8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.a.X0();
    }

    @Override // st8, yt8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.V1;
    }

    @Override // st8, yt8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        t17 x0 = this.a.x0(i);
        return x0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(x0.C));
    }
}
