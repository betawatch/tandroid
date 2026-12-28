// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ um1(yv1 yv1Var, int i) {
        this.a = (byte) 3;
        this.b = yv1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        od2 od2Var;
        xa7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.e = yv1Var.getMessagesController().O0(Long.valueOf(yv1Var.e.id));
                if (yv1Var.h8()) {
                    tub tubVar = yv1Var.e;
                    if (tubVar.in_news || !pe2.r0(tubVar)) {
                        yv1Var.Eb = false;
                        if (z && !yv1Var.e.in_news) {
                            yv1Var.W4(true, false, true);
                            break;
                        } else {
                            yv1Var.nc(yv1Var.e.in_news ? 2131752458 : 2131752460);
                            if (z && yv1Var.e.in_news) {
                                gn1 gn1Var = yv1Var.Jb;
                                if (yv1Var.h8() && !yv1Var.isFinishing()) {
                                    yv1Var.Fb = true;
                                    nm.r(gn1Var);
                                    nm.i3(gn1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                yv1Var.fd(yv1Var.Fb);
                break;
            case 1:
                yv1Var.getNotificationsController().G(yv1Var.q6, 0L, !z);
                yv1Var.fd(false);
                yv1Var.nc(z ? 2131752269 : 2131752347);
                break;
            case 2:
                yv1Var.getMessagesController().b(!z ? 1 : 0, 0, yv1Var.q6);
                yv1Var.nc(z ? 2131752199 : 2131752395);
                break;
            case 3:
                cs1 cs1Var = yv1Var.E0;
                if (cs1Var != null) {
                    int childCount = cs1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = yv1Var.E0.getChildAt(i);
                        if ((childAt instanceof od2) && (messageObject = (od2Var = (od2) childAt).getMessageObject()) != null && messageObject.U(yv1Var.Z3)) {
                            od2Var.a4(z ? 1 : 0, true, true);
                        }
                    }
                }
                yv1Var.Z3 = null;
                break;
            default:
                yv1Var.zd(0, z);
                break;
        }
    }

    public /* synthetic */ um1(yv1 yv1Var, boolean z, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = z;
    }
}
