// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s5b implements kb9, y94 {
    public final /* synthetic */ w6b a;

    public /* synthetic */ s5b(w6b w6bVar) {
        this.a = w6bVar;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        final w6b w6bVar = this.a;
        hd[] hdVarArr = w6bVar.h0;
        b6b b6bVar = w6bVar.X;
        int i2 = b6bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > b6bVar.K) {
            int i3 = b6bVar.V;
            if (i >= i3 && i <= b6bVar.W) {
                ((p6b) w6bVar.R.get(i - i3)).c(w6bVar.a, w6bVar, hdVarArr, true);
                return true;
            }
            int i4 = b6bVar.S;
            if (i >= i4 && i <= b6bVar.T) {
                ((p6b) w6bVar.P.get(i - i4)).c(w6bVar.a, w6bVar, hdVarArr, true);
                return true;
            }
            int i5 = b6bVar.Y;
            if (i >= i5 && i <= b6bVar.Z) {
                ((p6b) w6bVar.Q.get(i - i5)).c(w6bVar.a, w6bVar, hdVarArr, true);
                return true;
            }
        } else {
            final z77 z77Var = ((t6b) w6bVar.z0.get(i - i2)).b;
            if (!z77Var.w4()) {
                hx5 K = hx5.K(w6bVar, view);
                K.b(R.drawable.msg_stats, ue6.M0(2131743188, null), new Runnable() { // from class: r5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        z77 z77Var2 = z77Var;
                        w6b w6bVar2 = w6bVar;
                        switch (b3) {
                            case 0:
                                w6bVar2.presentFragment(new ia7(z77Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", w6bVar2.b);
                                bundle.putInt("message_id", z77Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                w6bVar2.presentFragment(new ov1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, ue6.M0(2131743189, null), new Runnable() { // from class: r5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        z77 z77Var2 = z77Var;
                        w6b w6bVar2 = w6bVar;
                        switch (b3) {
                            case 0:
                                w6bVar2.presentFragment(new ia7(z77Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", w6bVar2.b);
                                bundle.putInt("message_id", z77Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                w6bVar2.presentFragment(new ov1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(w6bVar.T.Z0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.a.t0();
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
