// default package

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class e72 extends ug9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public e72(e1d e1dVar) {
        this.a = (byte) 1;
        this.c = e1dVar;
        this.b = false;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, int i) {
        byte b;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b2) {
            case 0:
                if (i == 0) {
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                    fc5 fc5Var = chatAttachAlertPhotoLayout.a1;
                    if (fc5Var == null || (fc5Var.e == 0 && (b = fc5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.U0();
                        break;
                    }
                }
                break;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((e1d) obj).g();
                    break;
                }
                break;
            default:
                sjb sjbVar = (sjb) obj;
                dg9 dg9Var = sjbVar.f;
                if (i == 1) {
                    yjb yjbVar = sjbVar.a0;
                    int i2 = yjb.T1;
                    if (yjbVar.d && sjbVar.y != null) {
                        yjbVar.A0();
                    }
                }
                if (i == 0) {
                    sjbVar.T = !dg9Var.canScrollVertically(-1);
                    dg9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                sjbVar.N = z;
                break;
        }
    }

    @Override // ug9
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
                sjb sjbVar = (sjb) obj;
                yjb yjbVar = sjbVar.a0;
                dg9 dg9Var = sjbVar.f;
                boolean canScrollVertically = dg9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    sjbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                sjbVar.e.invalidate();
                int i3 = yjb.T1;
                yjbVar.b.invalidate();
                if (sjbVar.a == 6 && dg9Var.getChildCount() > 0 && RecyclerView.T(dg9Var.getChildAt(0)) >= lj7.s1(yjbVar.a).O1().L.size()) {
                    lj7.s1(yjbVar.a).O1().R();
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
