// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t3b implements hb9, ka4 {
    public final /* synthetic */ t4b a;

    public /* synthetic */ t3b(t4b t4bVar) {
        this.a = t4bVar;
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        this.a.A0();
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        final t4b t4bVar = this.a;
        bf[] bfVarArr = t4bVar.k0;
        a4b a4bVar = t4bVar.a0;
        int i2 = a4bVar.M;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > a4bVar.N) {
            int i3 = a4bVar.Y;
            if (i >= i3 && i <= a4bVar.Z) {
                ((n4b) t4bVar.U.get(i - i3)).c(t4bVar.a, t4bVar, bfVarArr, true);
                return true;
            }
            int i4 = a4bVar.V;
            if (i >= i4 && i <= a4bVar.W) {
                ((n4b) t4bVar.S.get(i - i4)).c(t4bVar.a, t4bVar, bfVarArr, true);
                return true;
            }
            int i5 = a4bVar.b0;
            if (i >= i5 && i <= a4bVar.c0) {
                ((n4b) t4bVar.T.get(i - i5)).c(t4bVar.a, t4bVar, bfVarArr, true);
                return true;
            }
        } else {
            final z77 z77Var = ((r4b) t4bVar.C0.get(i - i2)).b;
            if (!z77Var.K4()) {
                wx5 K = wx5.K(t4bVar, view);
                K.b(R.drawable.msg_stats, rf6.M0(2131742958, null), new Runnable() { // from class: q3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        z77 z77Var2 = z77Var;
                        t4b t4bVar2 = t4bVar;
                        switch (b3) {
                            case 0:
                                t4bVar2.presentFragment(new da7(z77Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", t4bVar2.b);
                                bundle.putInt("message_id", z77Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                t4bVar2.presentFragment(new wu1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, rf6.M0(2131742959, null), new Runnable() { // from class: q3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        z77 z77Var2 = z77Var;
                        t4b t4bVar2 = t4bVar;
                        switch (b3) {
                            case 0:
                                t4bVar2.presentFragment(new da7(z77Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", t4bVar2.b);
                                bundle.putInt("message_id", z77Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                t4bVar2.presentFragment(new wu1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(t4bVar.W.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
