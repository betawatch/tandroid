// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pab implements tf9, pb4 {
    public final /* synthetic */ sbb a;

    public /* synthetic */ pab(sbb sbbVar) {
        this.a = sbbVar;
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        final sbb sbbVar = this.a;
        de[] deVarArr = sbbVar.h0;
        xab xabVar = sbbVar.X;
        int i2 = xabVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > xabVar.K) {
            int i3 = xabVar.V;
            if (i >= i3 && i <= xabVar.W) {
                ((lbb) sbbVar.R.get(i - i3)).c(sbbVar.a, sbbVar, deVarArr, true);
                return true;
            }
            int i4 = xabVar.S;
            if (i >= i4 && i <= xabVar.T) {
                ((lbb) sbbVar.P.get(i - i4)).c(sbbVar.a, sbbVar, deVarArr, true);
                return true;
            }
            int i5 = xabVar.Y;
            if (i >= i5 && i <= xabVar.Z) {
                ((lbb) sbbVar.Q.get(i - i5)).c(sbbVar.a, sbbVar, deVarArr, true);
                return true;
            }
        } else {
            final ab7 ab7Var = ((pbb) sbbVar.z0.get(i - i2)).b;
            if (!ab7Var.y4()) {
                s06 K = s06.K(sbbVar, view);
                K.b(R.drawable.msg_stats, hi6.M0(2131743104, null), new Runnable() { // from class: oab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        ab7 ab7Var2 = ab7Var;
                        sbb sbbVar2 = sbbVar;
                        switch (b3) {
                            case 0:
                                sbbVar2.presentFragment(new ld7(ab7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", sbbVar2.b);
                                bundle.putInt("message_id", ab7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                sbbVar2.presentFragment(new gw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, hi6.M0(2131743105, null), new Runnable() { // from class: oab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ab7 ab7Var2 = ab7Var;
                        sbb sbbVar2 = sbbVar;
                        switch (b3) {
                            case 0:
                                sbbVar2.presentFragment(new ld7(ab7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", sbbVar2.b);
                                bundle.putInt("message_id", ab7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                sbbVar2.presentFragment(new gw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(sbbVar.T.b1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        this.a.u0();
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
