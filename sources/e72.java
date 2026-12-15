// default package

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class e72 extends rg9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public e72(v0d v0dVar) {
        this.a = (byte) 1;
        this.c = v0dVar;
        this.b = false;
    }

    @Override // rg9
    public final void a(RecyclerView recyclerView, int i) {
        byte b;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b2) {
            case 0:
                if (i == 0) {
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                    dc5 dc5Var = chatAttachAlertPhotoLayout.a1;
                    if (dc5Var == null || (dc5Var.e == 0 && (b = dc5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.U0();
                        break;
                    }
                }
                break;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((v0d) obj).g();
                    break;
                }
                break;
            default:
                ljb ljbVar = (ljb) obj;
                ag9 ag9Var = ljbVar.f;
                if (i == 1) {
                    rjb rjbVar = ljbVar.a0;
                    int i2 = rjb.T1;
                    if (rjbVar.d && ljbVar.y != null) {
                        rjbVar.A0();
                    }
                }
                if (i == 0) {
                    ljbVar.T = !ag9Var.canScrollVertically(-1);
                    ag9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                ljbVar.N = z;
                break;
        }
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                x20 x20Var = chatAttachAlertPhotoLayout.Q;
                if (x20Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.D0()) {
                    b32Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (chatAttachAlertPhotoLayout.S.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = b32Var.S0;
                        if (z != z2) {
                            this.b = z2;
                            chatAttachAlertPhotoLayout.g0(z2 ? 1.0f : 0.0f);
                        }
                    } else {
                        ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.M1;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        x20Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.m0();
                        break;
                    }
                }
                break;
            case 1:
                if (i != 0 || i2 != 0) {
                    this.b = true;
                    break;
                }
            default:
                ljb ljbVar = (ljb) obj;
                rjb rjbVar = ljbVar.a0;
                ag9 ag9Var = ljbVar.f;
                boolean canScrollVertically = ag9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    ljbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                ljbVar.e.invalidate();
                int i3 = rjb.T1;
                rjbVar.b.invalidate();
                if (ljbVar.a == 6 && ag9Var.getChildCount() > 0 && RecyclerView.T(ag9Var.getChildAt(0)) >= ij7.s1(rjbVar.a).O1().L.size()) {
                    ij7.s1(rjbVar.a).O1().R();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e72(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
