// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k6b implements bc9, sa4 {
    public final /* synthetic */ o7b a;

    public /* synthetic */ k6b(o7b o7bVar) {
        this.a = o7bVar;
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        this.a.t0();
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        final o7b o7bVar = this.a;
        pd[] pdVarArr = o7bVar.h0;
        t6b t6bVar = o7bVar.X;
        int i2 = t6bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > t6bVar.K) {
            int i3 = t6bVar.V;
            if (i >= i3 && i <= t6bVar.W) {
                ((h7b) o7bVar.R.get(i - i3)).c(o7bVar.a, o7bVar, pdVarArr, true);
                return true;
            }
            int i4 = t6bVar.S;
            if (i >= i4 && i <= t6bVar.T) {
                ((h7b) o7bVar.P.get(i - i4)).c(o7bVar.a, o7bVar, pdVarArr, true);
                return true;
            }
            int i5 = t6bVar.Y;
            if (i >= i5 && i <= t6bVar.Z) {
                ((h7b) o7bVar.Q.get(i - i5)).c(o7bVar.a, o7bVar, pdVarArr, true);
                return true;
            }
        } else {
            final s87 s87Var = ((l7b) o7bVar.z0.get(i - i2)).b;
            if (!s87Var.w4()) {
                by5 K = by5.K(o7bVar, view);
                K.b(R.drawable.msg_stats, of6.M0(2131743187, null), new Runnable() { // from class: j6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        s87 s87Var2 = s87Var;
                        o7b o7bVar2 = o7bVar;
                        switch (b3) {
                            case 0:
                                o7bVar2.presentFragment(new bb7(s87Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", o7bVar2.b);
                                bundle.putInt("message_id", s87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                o7bVar2.presentFragment(new bw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, of6.M0(2131743188, null), new Runnable() { // from class: j6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        s87 s87Var2 = s87Var;
                        o7b o7bVar2 = o7bVar;
                        switch (b3) {
                            case 0:
                                o7bVar2.presentFragment(new bb7(s87Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", o7bVar2.b);
                                bundle.putInt("message_id", s87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                o7bVar2.presentFragment(new bw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(o7bVar.T.Z0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
