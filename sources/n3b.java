// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n3b implements k99, v94 {
    public final /* synthetic */ q4b a;

    public /* synthetic */ n3b(q4b q4bVar) {
        this.a = q4bVar;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        this.a.t0();
    }

    @Override // k99
    public final boolean d(int i, View view) {
        final q4b q4bVar = this.a;
        ie[] ieVarArr = q4bVar.h0;
        v3b v3bVar = q4bVar.X;
        int i2 = v3bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > v3bVar.K) {
            int i3 = v3bVar.V;
            if (i >= i3 && i <= v3bVar.W) {
                ((j4b) q4bVar.R.get(i - i3)).c(q4bVar.a, q4bVar, ieVarArr, true);
                return true;
            }
            int i4 = v3bVar.S;
            if (i >= i4 && i <= v3bVar.T) {
                ((j4b) q4bVar.P.get(i - i4)).c(q4bVar.a, q4bVar, ieVarArr, true);
                return true;
            }
            int i5 = v3bVar.Y;
            if (i >= i5 && i <= v3bVar.Z) {
                ((j4b) q4bVar.Q.get(i - i5)).c(q4bVar.a, q4bVar, ieVarArr, true);
                return true;
            }
        } else {
            final s67 s67Var = ((n4b) q4bVar.z0.get(i - i2)).b;
            if (!s67Var.w4()) {
                bw5 I = bw5.I(q4bVar, view);
                I.b(R.drawable.msg_stats, nd6.M0(2131743169, null), new Runnable() { // from class: m3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        s67 s67Var2 = s67Var;
                        q4b q4bVar2 = q4bVar;
                        switch (b3) {
                            case 0:
                                q4bVar2.presentFragment(new a97(s67Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", q4bVar2.b);
                                bundle.putInt("message_id", s67Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                q4bVar2.presentFragment(new zv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_msgbubble3, nd6.M0(2131743170, null), new Runnable() { // from class: m3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        s67 s67Var2 = s67Var;
                        q4b q4bVar2 = q4bVar;
                        switch (b3) {
                            case 0:
                                q4bVar2.presentFragment(new a97(s67Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", q4bVar2.b);
                                bundle.putInt("message_id", s67Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                q4bVar2.presentFragment(new zv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                I.X(q4bVar.T.X0(view, false));
                I.a0();
                return true;
            }
        }
        return false;
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
