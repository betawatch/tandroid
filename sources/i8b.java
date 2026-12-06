// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i8b implements sd9, wa4 {
    public final /* synthetic */ l9b a;

    public /* synthetic */ i8b(l9b l9bVar) {
        this.a = l9bVar;
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        final l9b l9bVar = this.a;
        wd[] wdVarArr = l9bVar.h0;
        q8b q8bVar = l9bVar.X;
        int i2 = q8bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > q8bVar.K) {
            int i3 = q8bVar.V;
            if (i >= i3 && i <= q8bVar.W) {
                ((e9b) l9bVar.R.get(i - i3)).c(l9bVar.a, l9bVar, wdVarArr, true);
                return true;
            }
            int i4 = q8bVar.S;
            if (i >= i4 && i <= q8bVar.T) {
                ((e9b) l9bVar.P.get(i - i4)).c(l9bVar.a, l9bVar, wdVarArr, true);
                return true;
            }
            int i5 = q8bVar.Y;
            if (i >= i5 && i <= q8bVar.Z) {
                ((e9b) l9bVar.Q.get(i - i5)).c(l9bVar.a, l9bVar, wdVarArr, true);
                return true;
            }
        } else {
            final k97 k97Var = ((i9b) l9bVar.z0.get(i - i2)).b;
            if (!k97Var.x4()) {
                sy5 K = sy5.K(l9bVar, view);
                K.b(R.drawable.msg_stats, fg6.M0(2131743143, null), new Runnable() { // from class: h8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        k97 k97Var2 = k97Var;
                        l9b l9bVar2 = l9bVar;
                        switch (b3) {
                            case 0:
                                l9bVar2.presentFragment(new tb7(k97Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", l9bVar2.b);
                                bundle.putInt("message_id", k97Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                l9bVar2.presentFragment(new gw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, fg6.M0(2131743144, null), new Runnable() { // from class: h8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        k97 k97Var2 = k97Var;
                        l9b l9bVar2 = l9bVar;
                        switch (b3) {
                            case 0:
                                l9bVar2.presentFragment(new tb7(k97Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", l9bVar2.b);
                                bundle.putInt("message_id", k97Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                l9bVar2.presentFragment(new gw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(l9bVar.T.a1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.a.t0();
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
