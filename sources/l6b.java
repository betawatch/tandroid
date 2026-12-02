// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l6b implements cc9, ta4 {
    public final /* synthetic */ p7b a;

    public /* synthetic */ l6b(p7b p7bVar) {
        this.a = p7bVar;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.a.t0();
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        final p7b p7bVar = this.a;
        pd[] pdVarArr = p7bVar.h0;
        u6b u6bVar = p7bVar.X;
        int i2 = u6bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > u6bVar.K) {
            int i3 = u6bVar.V;
            if (i >= i3 && i <= u6bVar.W) {
                ((i7b) p7bVar.R.get(i - i3)).c(p7bVar.a, p7bVar, pdVarArr, true);
                return true;
            }
            int i4 = u6bVar.S;
            if (i >= i4 && i <= u6bVar.T) {
                ((i7b) p7bVar.P.get(i - i4)).c(p7bVar.a, p7bVar, pdVarArr, true);
                return true;
            }
            int i5 = u6bVar.Y;
            if (i >= i5 && i <= u6bVar.Z) {
                ((i7b) p7bVar.Q.get(i - i5)).c(p7bVar.a, p7bVar, pdVarArr, true);
                return true;
            }
        } else {
            final t87 t87Var = ((m7b) p7bVar.z0.get(i - i2)).b;
            if (!t87Var.w4()) {
                cy5 K = cy5.K(p7bVar, view);
                K.b(R.drawable.msg_stats, pf6.M0(2131743187, null), new Runnable() { // from class: k6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        t87 t87Var2 = t87Var;
                        p7b p7bVar2 = p7bVar;
                        switch (b3) {
                            case 0:
                                p7bVar2.presentFragment(new cb7(t87Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", p7bVar2.b);
                                bundle.putInt("message_id", t87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                p7bVar2.presentFragment(new bw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, pf6.M0(2131743188, null), new Runnable() { // from class: k6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        t87 t87Var2 = t87Var;
                        p7b p7bVar2 = p7bVar;
                        switch (b3) {
                            case 0:
                                p7bVar2.presentFragment(new cb7(t87Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", p7bVar2.b);
                                bundle.putInt("message_id", t87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                p7bVar2.presentFragment(new bw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(p7bVar.T.Z0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
