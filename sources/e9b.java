// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e9b implements xe9, ab4 {
    public final /* synthetic */ hab a;

    public /* synthetic */ e9b(hab habVar) {
        this.a = habVar;
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        final hab habVar = this.a;
        de[] deVarArr = habVar.h0;
        m9b m9bVar = habVar.X;
        int i2 = m9bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > m9bVar.K) {
            int i3 = m9bVar.V;
            if (i >= i3 && i <= m9bVar.W) {
                ((aab) habVar.R.get(i - i3)).c(habVar.a, habVar, deVarArr, true);
                return true;
            }
            int i4 = m9bVar.S;
            if (i >= i4 && i <= m9bVar.T) {
                ((aab) habVar.P.get(i - i4)).c(habVar.a, habVar, deVarArr, true);
                return true;
            }
            int i5 = m9bVar.Y;
            if (i >= i5 && i <= m9bVar.Z) {
                ((aab) habVar.Q.get(i - i5)).c(habVar.a, habVar, deVarArr, true);
                return true;
            }
        } else {
            final pa7 pa7Var = ((eab) habVar.z0.get(i - i2)).b;
            if (!pa7Var.x4()) {
                wz5 K = wz5.K(habVar, view);
                K.b(R.drawable.msg_stats, kh6.M0(2131743134, null), new Runnable() { // from class: d9b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        pa7 pa7Var2 = pa7Var;
                        hab habVar2 = habVar;
                        switch (b3) {
                            case 0:
                                habVar2.presentFragment(new zc7(pa7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", habVar2.b);
                                bundle.putInt("message_id", pa7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                habVar2.presentFragment(new kw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, kh6.M0(2131743135, null), new Runnable() { // from class: d9b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        pa7 pa7Var2 = pa7Var;
                        hab habVar2 = habVar;
                        switch (b3) {
                            case 0:
                                habVar2.presentFragment(new zc7(pa7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", habVar2.b);
                                bundle.putInt("message_id", pa7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                habVar2.presentFragment(new kw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(habVar.T.a1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        this.a.t0();
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
