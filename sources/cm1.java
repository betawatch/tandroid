// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cm1(wu1 wu1Var, int i) {
        this.a = (byte) 3;
        this.b = wu1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hc2 hc2Var;
        z77 messageObject;
        byte b = this.a;
        boolean z = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.e = wu1Var.getMessagesController().O0(Long.valueOf(wu1Var.e.id));
                if (wu1Var.h8()) {
                    iqb iqbVar = wu1Var.e;
                    if (iqbVar.in_news || !gd2.r0(iqbVar)) {
                        wu1Var.Eb = false;
                        if (z && !wu1Var.e.in_news) {
                            wu1Var.W4(true, false, true);
                            break;
                        } else {
                            wu1Var.pc(wu1Var.e.in_news ? 2131752458 : 2131752460);
                            if (z && wu1Var.e.in_news) {
                                om1 om1Var = wu1Var.Jb;
                                if (wu1Var.h8() && !wu1Var.isFinishing()) {
                                    wu1Var.Fb = true;
                                    pm.r(om1Var);
                                    pm.i3(om1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                wu1Var.hd(wu1Var.Fb);
                break;
            case 1:
                wu1Var.getNotificationsController().J(wu1Var.q6, 0L, !z);
                wu1Var.hd(false);
                wu1Var.pc(z ? 2131752269 : 2131752347);
                break;
            case 2:
                wu1Var.getMessagesController().b(!z ? 1 : 0, 0, wu1Var.q6);
                wu1Var.pc(z ? 2131752199 : 2131752395);
                break;
            case 3:
                jr1 jr1Var = wu1Var.E0;
                if (jr1Var != null) {
                    int childCount = jr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = wu1Var.E0.getChildAt(i);
                        if ((childAt instanceof hc2) && (messageObject = (hc2Var = (hc2) childAt).getMessageObject()) != null && messageObject.U(wu1Var.Z3)) {
                            hc2Var.d4(z ? 1 : 0, true, true);
                        }
                    }
                }
                wu1Var.Z3 = null;
                break;
            default:
                wu1Var.Bd(0, z);
                break;
        }
    }

    public /* synthetic */ cm1(wu1 wu1Var, boolean z, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = z;
    }
}
