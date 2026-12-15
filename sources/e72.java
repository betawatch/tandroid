// default package

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class e72 extends xg9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public e72(i1d i1dVar) {
        this.a = (byte) 1;
        this.c = i1dVar;
        this.b = false;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        byte b;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b2) {
            case 0:
                if (i == 0) {
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                    ic5 ic5Var = chatAttachAlertPhotoLayout.a1;
                    if (ic5Var == null || (ic5Var.e == 0 && (b = ic5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.U0();
                        break;
                    }
                }
                break;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((i1d) obj).g();
                    break;
                }
                break;
            default:
                xjb xjbVar = (xjb) obj;
                gg9 gg9Var = xjbVar.f;
                if (i == 1) {
                    dkb dkbVar = xjbVar.a0;
                    int i2 = dkb.T1;
                    if (dkbVar.d && xjbVar.y != null) {
                        dkbVar.A0();
                    }
                }
                if (i == 0) {
                    xjbVar.T = !gg9Var.canScrollVertically(-1);
                    gg9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                xjbVar.N = z;
                break;
        }
    }

    @Override // xg9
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
                xjb xjbVar = (xjb) obj;
                dkb dkbVar = xjbVar.a0;
                gg9 gg9Var = xjbVar.f;
                boolean canScrollVertically = gg9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    xjbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                xjbVar.e.invalidate();
                int i3 = dkb.T1;
                dkbVar.b.invalidate();
                if (xjbVar.a == 6 && gg9Var.getChildCount() > 0 && RecyclerView.T(gg9Var.getChildAt(0)) >= oj7.s1(dkbVar.a).O1().L.size()) {
                    oj7.s1(dkbVar.a).O1().R();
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
