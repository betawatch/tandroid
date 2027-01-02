// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uya implements q79, s84 {
    public final /* synthetic */ tza a;

    public /* synthetic */ uya(tza tzaVar) {
        this.a = tzaVar;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        this.a.B0();
    }

    @Override // q79
    public final boolean f(int i, View view) {
        final tza tzaVar = this.a;
        bf[] bfVarArr = tzaVar.k0;
        bza bzaVar = tzaVar.a0;
        int i2 = bzaVar.M;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > bzaVar.N) {
            int i3 = bzaVar.Y;
            if (i >= i3 && i <= bzaVar.Z) {
                ((nza) tzaVar.U.get(i - i3)).c(tzaVar.a, tzaVar, bfVarArr, true);
                return true;
            }
            int i4 = bzaVar.V;
            if (i >= i4 && i <= bzaVar.W) {
                ((nza) tzaVar.S.get(i - i4)).c(tzaVar.a, tzaVar, bfVarArr, true);
                return true;
            }
            int i5 = bzaVar.b0;
            if (i >= i5 && i <= bzaVar.c0) {
                ((nza) tzaVar.T.get(i - i5)).c(tzaVar.a, tzaVar, bfVarArr, true);
                return true;
            }
        } else {
            final n57 n57Var = ((rza) tzaVar.C0.get(i - i2)).b;
            if (!n57Var.K4()) {
                uv5 K = uv5.K(tzaVar, view);
                K.b(R.drawable.msg_stats, md6.M0(2131742896, null), new Runnable() { // from class: rya
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        n57 n57Var2 = n57Var;
                        tza tzaVar2 = tzaVar;
                        switch (b3) {
                            case 0:
                                tzaVar2.presentFragment(new o77(n57Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", tzaVar2.b);
                                bundle.putInt("message_id", n57Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                tzaVar2.presentFragment(new ku1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, md6.M0(2131742897, null), new Runnable() { // from class: rya
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        n57 n57Var2 = n57Var;
                        tza tzaVar2 = tzaVar;
                        switch (b3) {
                            case 0:
                                tzaVar2.presentFragment(new o77(n57Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", tzaVar2.b);
                                bundle.putInt("message_id", n57Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                tzaVar2.presentFragment(new ku1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(tzaVar.W.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
