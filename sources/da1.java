// default package

import android.animation.ObjectAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class da1 extends hc9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public da1(rzf rzfVar) {
        this.a = (byte) 3;
        this.c = rzfVar;
        this.b = false;
    }

    @Override // hc9
    public final void a(RecyclerView recyclerView, int i) {
        byte b;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b2) {
            case 1:
                if (i == 0) {
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                    bb5 bb5Var = chatAttachAlertPhotoLayout.d1;
                    if (bb5Var == null || (bb5Var.e == 0 && (b = bb5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.T0();
                        break;
                    }
                }
                break;
            case 3:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((rzf) obj).g();
                    break;
                }
                break;
            case 4:
                ncb ncbVar = (ncb) obj;
                rb9 rb9Var = ncbVar.f;
                if (i == 1) {
                    tcb tcbVar = ncbVar.d0;
                    int i2 = tcb.W1;
                    if (tcbVar.d && ncbVar.y != null) {
                        tcbVar.A0();
                    }
                }
                if (i == 0) {
                    ncbVar.W = !rb9Var.canScrollVertically(-1);
                    rb9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                ncbVar.Q = z;
                break;
        }
    }

    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                la1 la1Var = (la1) obj;
                ArrayList arrayList = la1Var.x;
                int K0 = la1Var.b.K0();
                int abs = K0 == -1 ? 0 : Math.abs(la1Var.b.M0() - K0) + 1;
                if (abs > 0) {
                    int size = la1Var.c.j3.H.size();
                    if (!la1Var.I && !la1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                        pm.h3(new p11(this, (ia1) c50.g(1, arrayList), (byte) 9));
                    }
                }
                if (i2 != 0 && this.b) {
                    la1Var.f.e(i2 < 0, true);
                }
                this.b = true;
                break;
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                s12 s12Var = chatAttachAlertPhotoLayout.d;
                n52 n52Var = chatAttachAlertPhotoLayout.T;
                if (n52Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.B0()) {
                    s12Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (chatAttachAlertPhotoLayout.V.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = s12Var.V0;
                        if (z != z2) {
                            this.b = z2;
                            chatAttachAlertPhotoLayout.f0(z2 ? 1.0f : 0.0f);
                        }
                    } else {
                        ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.J1;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        n52Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.l0();
                        break;
                    }
                }
                break;
            case 2:
                o98 o98Var = (o98) obj;
                o98Var.h();
                if (o98Var.O == null) {
                    boolean z3 = this.b;
                    w98 w98Var = o98Var.t0;
                    c0b c0bVar = z3 ? w98Var.c : w98Var.b;
                    if (c0bVar != null && o98Var.b()) {
                        c0bVar.a();
                        break;
                    }
                } else if (o98Var.N != null && o98Var.b()) {
                    o98Var.N.r(false);
                    break;
                }
                break;
            case 3:
                if (i != 0 || i2 != 0) {
                    this.b = true;
                    break;
                }
            default:
                ncb ncbVar = (ncb) obj;
                tcb tcbVar = ncbVar.d0;
                rb9 rb9Var = ncbVar.f;
                boolean canScrollVertically = rb9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    ncbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                ncbVar.e.invalidate();
                int i3 = tcb.W1;
                tcbVar.b.invalidate();
                if (ncbVar.a == 6 && rb9Var.getChildCount() > 0 && RecyclerView.U(rb9Var.getChildAt(0)) >= gg7.w1(tcbVar.a).S1().L.size()) {
                    gg7.w1(tcbVar.a).S1().R();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public da1(o98 o98Var, int i) {
        this.a = (byte) 2;
        this.c = o98Var;
        this.b = i;
    }

    public /* synthetic */ da1(ss7 ss7Var, byte b) {
        this.a = b;
        this.c = ss7Var;
    }
}
