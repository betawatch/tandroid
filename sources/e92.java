// default package

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class e92 extends lp9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public e92(eed eedVar) {
        this.a = (byte) 1;
        this.c = eedVar;
        this.b = false;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        byte b;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b2) {
            case 0:
                if (i == 0) {
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                    gi5 gi5Var = chatAttachAlertPhotoLayout.d1;
                    if (gi5Var == null || (gi5Var.e == 0 && (b = gi5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.T0();
                        break;
                    }
                }
                break;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((eed) obj).g();
                    break;
                }
                break;
            default:
                rtb rtbVar = (rtb) obj;
                uo9 uo9Var = rtbVar.f;
                if (i == 1) {
                    wtb wtbVar = rtbVar.d0;
                    int i2 = wtb.W1;
                    if (wtbVar.d && rtbVar.y != null) {
                        wtbVar.B0();
                    }
                }
                if (i == 0) {
                    rtbVar.W = !uo9Var.canScrollVertically(-1);
                    uo9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                rtbVar.Q = z;
                break;
        }
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                a52 a52Var = chatAttachAlertPhotoLayout.d;
                x82 x82Var = chatAttachAlertPhotoLayout.T;
                if (x82Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.C0()) {
                    a52Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (chatAttachAlertPhotoLayout.V.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = a52Var.V0;
                        if (z != z2) {
                            this.b = z2;
                            chatAttachAlertPhotoLayout.f0(z2 ? 1.0f : 0.0f);
                        }
                    } else {
                        ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.J1;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        x82Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.l0();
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
                rtb rtbVar = (rtb) obj;
                wtb wtbVar = rtbVar.d0;
                uo9 uo9Var = rtbVar.f;
                boolean canScrollVertically = uo9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    rtbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                rtbVar.e.invalidate();
                int i3 = wtb.W1;
                wtbVar.b.invalidate();
                if (rtbVar.a == 6 && uo9Var.getChildCount() > 0 && RecyclerView.U(uo9Var.getChildAt(0)) >= pq7.v1(wtbVar.a).R1().L.size()) {
                    pq7.v1(wtbVar.a).R1().R();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e92(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
