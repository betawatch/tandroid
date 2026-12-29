// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class b72 extends zm8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public b72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // zm8, fn8
    public final int D(int i, ydf ydfVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        r62 r62Var = chatAttachAlertPhotoLayout.N;
        r62 r62Var2 = chatAttachAlertPhotoLayout.T;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (w22Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < w22Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            bw6 x0 = chatAttachAlertPhotoLayout.x0(i);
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
                    x0.s = ydfVar;
                    int childCount = r62Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = r62Var2.getChildAt(i2);
                        if (!(childAt instanceof ei8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((w22Var.n1 instanceof yv1) && w22Var.a3) {
                            ((ei8) childAt).e(f0, z, false);
                        } else {
                            ((ei8) childAt).e(-1, z, false);
                        }
                    }
                    int childCount2 = r62Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = r62Var.getChildAt(i3);
                        if (!(childAt2 instanceof ei8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((w22Var.n1 instanceof yv1) && w22Var.a3) {
                            ((ei8) childAt2).e(f0, z, false);
                        } else {
                            ((ei8) childAt2).e(-1, z, false);
                        }
                    }
                    w22Var.m1(z ? 1 : 2);
                    return f0;
                }
            }
        }
        return -1;
    }

    @Override // zm8, fn8
    public final int G() {
        return ChatAttachAlertPhotoLayout.V1.size();
    }

    @Override // zm8, fn8
    public final boolean O() {
        w22 w22Var = this.a.d;
        return w22Var != null && w22Var.r1;
    }

    @Override // zm8, fn8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        bw6 x0 = this.a.x0(i);
        if (x0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
    }

    @Override // zm8, fn8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.W1;
    }

    @Override // zm8, fn8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.a.X0();
    }

    @Override // zm8, fn8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.V1;
    }

    @Override // zm8, fn8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        bw6 x0 = this.a.x0(i);
        return x0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(x0.C));
    }
}
