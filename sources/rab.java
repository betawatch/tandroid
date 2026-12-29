// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rab implements sg9, lc4 {
    public final /* synthetic */ sbb a;

    public /* synthetic */ rab(sbb sbbVar) {
        this.a = sbbVar;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        this.a.B0();
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        final sbb sbbVar = this.a;
        ze[] zeVarArr = sbbVar.k0;
        yab yabVar = sbbVar.a0;
        int i2 = yabVar.M;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > yabVar.N) {
            int i3 = yabVar.Y;
            if (i >= i3 && i <= yabVar.Z) {
                ((mbb) sbbVar.U.get(i - i3)).c(sbbVar.a, sbbVar, zeVarArr, true);
                return true;
            }
            int i4 = yabVar.V;
            if (i >= i4 && i <= yabVar.W) {
                ((mbb) sbbVar.S.get(i - i4)).c(sbbVar.a, sbbVar, zeVarArr, true);
                return true;
            }
            int i5 = yabVar.b0;
            if (i >= i5 && i <= yabVar.c0) {
                ((mbb) sbbVar.T.get(i - i5)).c(sbbVar.a, sbbVar, zeVarArr, true);
                return true;
            }
        } else {
            final dc7 dc7Var = ((qbb) sbbVar.C0.get(i - i2)).b;
            if (!dc7Var.K4()) {
                h16 K = h16.K(sbbVar, view);
                K.b(R.drawable.msg_stats, fj6.M0(2131742960, null), new Runnable() { // from class: qab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        dc7 dc7Var2 = dc7Var;
                        sbb sbbVar2 = sbbVar;
                        switch (b3) {
                            case 0:
                                sbbVar2.presentFragment(new je7(dc7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", sbbVar2.b);
                                bundle.putInt("message_id", dc7Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                sbbVar2.presentFragment(new yv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, fj6.M0(2131742961, null), new Runnable() { // from class: qab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        dc7 dc7Var2 = dc7Var;
                        sbb sbbVar2 = sbbVar;
                        switch (b3) {
                            case 0:
                                sbbVar2.presentFragment(new je7(dc7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", sbbVar2.b);
                                bundle.putInt("message_id", dc7Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                sbbVar2.presentFragment(new yv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(sbbVar.W.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
