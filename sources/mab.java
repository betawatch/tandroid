// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mab implements qf9, nb4 {
    public final /* synthetic */ pbb a;

    public /* synthetic */ mab(pbb pbbVar) {
        this.a = pbbVar;
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        final pbb pbbVar = this.a;
        de[] deVarArr = pbbVar.h0;
        uab uabVar = pbbVar.X;
        int i2 = uabVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > uabVar.K) {
            int i3 = uabVar.V;
            if (i >= i3 && i <= uabVar.W) {
                ((ibb) pbbVar.R.get(i - i3)).c(pbbVar.a, pbbVar, deVarArr, true);
                return true;
            }
            int i4 = uabVar.S;
            if (i >= i4 && i <= uabVar.T) {
                ((ibb) pbbVar.P.get(i - i4)).c(pbbVar.a, pbbVar, deVarArr, true);
                return true;
            }
            int i5 = uabVar.Y;
            if (i >= i5 && i <= uabVar.Z) {
                ((ibb) pbbVar.Q.get(i - i5)).c(pbbVar.a, pbbVar, deVarArr, true);
                return true;
            }
        } else {
            final xa7 xa7Var = ((mbb) pbbVar.z0.get(i - i2)).b;
            if (!xa7Var.y4()) {
                q06 K = q06.K(pbbVar, view);
                K.b(R.drawable.msg_stats, fi6.M0(2131743104, null), new Runnable() { // from class: lab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        xa7 xa7Var2 = xa7Var;
                        pbb pbbVar2 = pbbVar;
                        switch (b3) {
                            case 0:
                                pbbVar2.presentFragment(new id7(xa7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", pbbVar2.b);
                                bundle.putInt("message_id", xa7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                pbbVar2.presentFragment(new gw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, fi6.M0(2131743105, null), new Runnable() { // from class: lab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        xa7 xa7Var2 = xa7Var;
                        pbb pbbVar2 = pbbVar;
                        switch (b3) {
                            case 0:
                                pbbVar2.presentFragment(new id7(xa7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", pbbVar2.b);
                                bundle.putInt("message_id", xa7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                pbbVar2.presentFragment(new gw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(pbbVar.T.b1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        this.a.u0();
    }

    @Override // nb4
    public final void F(float f, int i) {
    }
}
