// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lib implements rm9, df4 {
    public final /* synthetic */ njb a;

    public /* synthetic */ lib(njb njbVar) {
        this.a = njbVar;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.a.B0();
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        final njb njbVar = this.a;
        ee[] eeVarArr = njbVar.k0;
        tib tibVar = njbVar.a0;
        int i2 = tibVar.M;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > tibVar.N) {
            int i3 = tibVar.Y;
            if (i >= i3 && i <= tibVar.Z) {
                ((hjb) njbVar.U.get(i - i3)).c(njbVar.a, njbVar, eeVarArr, true);
                return true;
            }
            int i4 = tibVar.V;
            if (i >= i4 && i <= tibVar.W) {
                ((hjb) njbVar.S.get(i - i4)).c(njbVar.a, njbVar, eeVarArr, true);
                return true;
            }
            int i5 = tibVar.b0;
            if (i >= i5 && i <= tibVar.c0) {
                ((hjb) njbVar.T.get(i - i5)).c(njbVar.a, njbVar, eeVarArr, true);
                return true;
            }
        } else {
            final ug7 ug7Var = ((ljb) njbVar.C0.get(i - i2)).b;
            if (!ug7Var.B4()) {
                y56 K = y56.K(njbVar, view);
                K.b(R.drawable.msg_stats, on6.M0(2131743068, null), new Runnable() { // from class: kib
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        ug7 ug7Var2 = ug7Var;
                        njb njbVar2 = njbVar;
                        switch (b3) {
                            case 0:
                                njbVar2.presentFragment(new ej7(ug7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", njbVar2.b);
                                bundle.putInt("message_id", ug7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                njbVar2.presentFragment(new zw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, on6.M0(2131743069, null), new Runnable() { // from class: kib
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ug7 ug7Var2 = ug7Var;
                        njb njbVar2 = njbVar;
                        switch (b3) {
                            case 0:
                                njbVar2.presentFragment(new ej7(ug7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", njbVar2.b);
                                bundle.putInt("message_id", ug7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                njbVar2.presentFragment(new zw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(njbVar.W.b1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
