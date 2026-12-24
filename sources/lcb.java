// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lcb implements rh9, nb4 {
    public final /* synthetic */ pdb a;

    public /* synthetic */ lcb(pdb pdbVar) {
        this.a = pdbVar;
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        final pdb pdbVar = this.a;
        de[] deVarArr = pdbVar.h0;
        ucb ucbVar = pdbVar.X;
        int i2 = ucbVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > ucbVar.K) {
            int i3 = ucbVar.V;
            if (i >= i3 && i <= ucbVar.W) {
                ((idb) pdbVar.R.get(i - i3)).c(pdbVar.a, pdbVar, deVarArr, true);
                return true;
            }
            int i4 = ucbVar.S;
            if (i >= i4 && i <= ucbVar.T) {
                ((idb) pdbVar.P.get(i - i4)).c(pdbVar.a, pdbVar, deVarArr, true);
                return true;
            }
            int i5 = ucbVar.Y;
            if (i >= i5 && i <= ucbVar.Z) {
                ((idb) pdbVar.Q.get(i - i5)).c(pdbVar.a, pdbVar, deVarArr, true);
                return true;
            }
        } else {
            final fc7 fc7Var = ((mdb) pdbVar.z0.get(i - i2)).b;
            if (!fc7Var.G4()) {
                g16 K = g16.K(pdbVar, view);
                K.b(R.drawable.msg_stats, wi6.M0(2131743023, null), new Runnable() { // from class: kcb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        fc7 fc7Var2 = fc7Var;
                        pdb pdbVar2 = pdbVar;
                        switch (b3) {
                            case 0:
                                pdbVar2.presentFragment(new pe7(fc7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", pdbVar2.b);
                                bundle.putInt("message_id", fc7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                pdbVar2.presentFragment(new zv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, wi6.M0(2131743024, null), new Runnable() { // from class: kcb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        fc7 fc7Var2 = fc7Var;
                        pdb pdbVar2 = pdbVar;
                        switch (b3) {
                            case 0:
                                pdbVar2.presentFragment(new pe7(fc7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", pdbVar2.b);
                                bundle.putInt("message_id", fc7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                pdbVar2.presentFragment(new zv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(pdbVar.T.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.a.u0();
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
