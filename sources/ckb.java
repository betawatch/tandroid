// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ckb implements eo9, ag4 {
    public final /* synthetic */ elb a;

    public /* synthetic */ ckb(elb elbVar) {
        this.a = elbVar;
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        this.a.B0();
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        final elb elbVar = this.a;
        df[] dfVarArr = elbVar.k0;
        kkb kkbVar = elbVar.a0;
        int i2 = kkbVar.M;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > kkbVar.N) {
            int i3 = kkbVar.Y;
            if (i >= i3 && i <= kkbVar.Z) {
                ((ykb) elbVar.U.get(i - i3)).c(elbVar.a, elbVar, dfVarArr, true);
                return true;
            }
            int i4 = kkbVar.V;
            if (i >= i4 && i <= kkbVar.W) {
                ((ykb) elbVar.S.get(i - i4)).c(elbVar.a, elbVar, dfVarArr, true);
                return true;
            }
            int i5 = kkbVar.b0;
            if (i >= i5 && i <= kkbVar.c0) {
                ((ykb) elbVar.T.get(i - i5)).c(elbVar.a, elbVar, dfVarArr, true);
                return true;
            }
        } else {
            final vh7 vh7Var = ((clb) elbVar.C0.get(i - i2)).b;
            if (!vh7Var.I4()) {
                y66 K = y66.K(elbVar, view);
                K.b(R.drawable.msg_stats, qo6.M0(2131742995, null), new Runnable() { // from class: bkb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        vh7 vh7Var2 = vh7Var;
                        elb elbVar2 = elbVar;
                        switch (b3) {
                            case 0:
                                elbVar2.presentFragment(new gk7(vh7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", elbVar2.b);
                                bundle.putInt("message_id", vh7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                elbVar2.presentFragment(new rx1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, qo6.M0(2131742996, null), new Runnable() { // from class: bkb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        vh7 vh7Var2 = vh7Var;
                        elb elbVar2 = elbVar;
                        switch (b3) {
                            case 0:
                                elbVar2.presentFragment(new gk7(vh7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", elbVar2.b);
                                bundle.putInt("message_id", vh7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                elbVar2.presentFragment(new rx1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(elbVar.W.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
