// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class j52 extends kf8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public j52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // kf8, qf8
    public final int D(int i, bmf bmfVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        a52 a52Var = chatAttachAlertPhotoLayout.N;
        a52 a52Var2 = chatAttachAlertPhotoLayout.T;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        if (f12Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < f12Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            vp6 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null && !chatAttachAlertPhotoLayout.o0(x0)) {
                if (ChatAttachAlertPhotoLayout.V1.size() + 1 <= chatAttachAlertPhotoLayout.E0()) {
                    int e0 = chatAttachAlertPhotoLayout.e0(x0, -1);
                    if (e0 == -1) {
                        e0 = ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
                        z = true;
                    } else {
                        x0.s = null;
                        z = false;
                    }
                    x0.s = bmfVar;
                    int childCount = a52Var2.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = a52Var2.getChildAt(i2);
                        if (!(childAt instanceof qa8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((f12Var.n1 instanceof ku1) && f12Var.a3) {
                            ((qa8) childAt).e(e0, z, false);
                        } else {
                            ((qa8) childAt).e(-1, z, false);
                        }
                    }
                    int childCount2 = a52Var.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = a52Var.getChildAt(i3);
                        if (!(childAt2 instanceof qa8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((f12Var.n1 instanceof ku1) && f12Var.a3) {
                            ((qa8) childAt2).e(e0, z, false);
                        } else {
                            ((qa8) childAt2).e(-1, z, false);
                        }
                    }
                    f12Var.m1(z ? 1 : 2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override // kf8, qf8
    public final int G() {
        return ChatAttachAlertPhotoLayout.V1.size();
    }

    @Override // kf8, qf8
    public final boolean O() {
        f12 f12Var = this.a.d;
        return f12Var != null && f12Var.r1;
    }

    @Override // kf8, qf8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        vp6 x0 = this.a.x0(i);
        if (x0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
    }

    @Override // kf8, qf8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.W1;
    }

    @Override // kf8, qf8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.a.X0();
    }

    @Override // kf8, qf8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.V1;
    }

    @Override // kf8, qf8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        vp6 x0 = this.a.x0(i);
        return x0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(x0.C));
    }
}
