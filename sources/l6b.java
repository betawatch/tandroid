// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        qd[] qdVarArr = p7bVar.h0;
        u6b u6bVar = p7bVar.X;
        int i2 = u6bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > u6bVar.K) {
            int i3 = u6bVar.V;
            if (i >= i3 && i <= u6bVar.W) {
                ((i7b) p7bVar.R.get(i - i3)).c(p7bVar.a, p7bVar, qdVarArr, true);
                return true;
            }
            int i4 = u6bVar.S;
            if (i >= i4 && i <= u6bVar.T) {
                ((i7b) p7bVar.P.get(i - i4)).c(p7bVar.a, p7bVar, qdVarArr, true);
                return true;
            }
            int i5 = u6bVar.Y;
            if (i >= i5 && i <= u6bVar.Z) {
                ((i7b) p7bVar.Q.get(i - i5)).c(p7bVar.a, p7bVar, qdVarArr, true);
                return true;
            }
        } else {
            final u87 u87Var = ((m7b) p7bVar.z0.get(i - i2)).b;
            if (!u87Var.x4()) {
                dy5 K = dy5.K(p7bVar, view);
                K.b(R.drawable.msg_stats, qf6.M0(2131743184, null), new Runnable() { // from class: k6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        u87 u87Var2 = u87Var;
                        p7b p7bVar2 = p7bVar;
                        switch (b3) {
                            case 0:
                                p7bVar2.presentFragment(new db7(u87Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", p7bVar2.b);
                                bundle.putInt("message_id", u87Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                p7bVar2.presentFragment(new cw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, qf6.M0(2131743185, null), new Runnable() { // from class: k6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        u87 u87Var2 = u87Var;
                        p7b p7bVar2 = p7bVar;
                        switch (b3) {
                            case 0:
                                p7bVar2.presentFragment(new db7(u87Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", p7bVar2.b);
                                bundle.putInt("message_id", u87Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                p7bVar2.presentFragment(new cw1(bundle), false);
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
