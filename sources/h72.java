// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class h72 extends sl8 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public h72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // sl8, yl8
    public final int D(int i, zoc zocVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        cv cvVar = chatAttachAlertPhotoLayout.K;
        x20 x20Var = chatAttachAlertPhotoLayout.Q;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (b32Var.W2 < 0 || ChatAttachAlertPhotoLayout.Y1.size() < b32Var.W2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.W1;
            uu6 y0 = chatAttachAlertPhotoLayout.y0(i);
            if (y0 != null && !chatAttachAlertPhotoLayout.o0(y0)) {
                if (ChatAttachAlertPhotoLayout.Y1.size() + 1 <= chatAttachAlertPhotoLayout.F0()) {
                    int f0 = chatAttachAlertPhotoLayout.f0(y0, -1);
                    if (f0 == -1) {
                        f0 = ChatAttachAlertPhotoLayout.Z1.indexOf(Integer.valueOf(y0.C));
                        z = true;
                    } else {
                        y0.s = null;
                        z = false;
                    }
                    y0.s = zocVar;
                    int childCount = x20Var.getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            break;
                        }
                        View childAt = x20Var.getChildAt(i2);
                        if (!(childAt instanceof ug8) || ((Integer) childAt.getTag()).intValue() != i) {
                            i2++;
                        } else if ((b32Var.k1 instanceof gw1) && b32Var.X2) {
                            ((ug8) childAt).d(f0, z, false);
                        } else {
                            ((ug8) childAt).d(-1, z, false);
                        }
                    }
                    int childCount2 = cvVar.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            break;
                        }
                        View childAt2 = cvVar.getChildAt(i3);
                        if (!(childAt2 instanceof ug8) || ((Integer) childAt2.getTag()).intValue() != i) {
                            i3++;
                        } else if ((b32Var.k1 instanceof gw1) && b32Var.X2) {
                            ((ug8) childAt2).d(f0, z, false);
                        } else {
                            ((ug8) childAt2).d(-1, z, false);
                        }
                    }
                    b32Var.m1(z ? 1 : 2);
                    return f0;
                }
            }
        }
        return -1;
    }

    @Override // sl8, yl8
    public final int G() {
        return ChatAttachAlertPhotoLayout.Y1.size();
    }

    @Override // sl8, yl8
    public final boolean O() {
        b32 b32Var = this.a.d;
        return b32Var != null && b32Var.o1;
    }

    @Override // sl8, yl8
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        uu6 y0 = this.a.y0(i);
        if (y0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.Z1.indexOf(Integer.valueOf(y0.C));
    }

    @Override // sl8, yl8
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.Z1;
    }

    @Override // sl8, yl8
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        this.a.Y0();
    }

    @Override // sl8, yl8
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.Y1;
    }

    @Override // sl8, yl8
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        uu6 y0 = this.a.y0(i);
        return y0 != null && ChatAttachAlertPhotoLayout.Y1.containsKey(Integer.valueOf(y0.C));
    }
}
