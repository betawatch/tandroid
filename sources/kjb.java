// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kjb implements kn9, fg4 {
    public final /* synthetic */ mkb a;

    public /* synthetic */ kjb(mkb mkbVar) {
        this.a = mkbVar;
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        final mkb mkbVar = this.a;
        ef[] efVarArr = mkbVar.k0;
        sjb sjbVar = mkbVar.a0;
        int i2 = sjbVar.M;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > sjbVar.N) {
            int i3 = sjbVar.Y;
            if (i >= i3 && i <= sjbVar.Z) {
                ((gkb) mkbVar.U.get(i - i3)).c(mkbVar.a, mkbVar, efVarArr, true);
                return true;
            }
            int i4 = sjbVar.V;
            if (i >= i4 && i <= sjbVar.W) {
                ((gkb) mkbVar.S.get(i - i4)).c(mkbVar.a, mkbVar, efVarArr, true);
                return true;
            }
            int i5 = sjbVar.b0;
            if (i >= i5 && i <= sjbVar.c0) {
                ((gkb) mkbVar.T.get(i - i5)).c(mkbVar.a, mkbVar, efVarArr, true);
                return true;
            }
        } else {
            final qh7 qh7Var = ((kkb) mkbVar.C0.get(i - i2)).b;
            if (!qh7Var.I4()) {
                d76 K = d76.K(mkbVar, view);
                K.b(R.drawable.msg_stats, uo6.M0(2131742995, null), new Runnable() { // from class: jjb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        qh7 qh7Var2 = qh7Var;
                        mkb mkbVar2 = mkbVar;
                        switch (b3) {
                            case 0:
                                mkbVar2.presentFragment(new bk7(qh7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", mkbVar2.b);
                                bundle.putInt("message_id", qh7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                mkbVar2.presentFragment(new wx1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, uo6.M0(2131742996, null), new Runnable() { // from class: jjb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        qh7 qh7Var2 = qh7Var;
                        mkb mkbVar2 = mkbVar;
                        switch (b3) {
                            case 0:
                                mkbVar2.presentFragment(new bk7(qh7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", mkbVar2.b);
                                bundle.putInt("message_id", qh7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                mkbVar2.presentFragment(new wx1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(mkbVar.W.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        this.a.B0();
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
