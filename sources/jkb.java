// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jkb implements ko9, hg4 {
    public final /* synthetic */ llb a;

    public /* synthetic */ jkb(llb llbVar) {
        this.a = llbVar;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        final llb llbVar = this.a;
        ef[] efVarArr = llbVar.k0;
        rkb rkbVar = llbVar.a0;
        int i2 = rkbVar.M;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > rkbVar.N) {
            int i3 = rkbVar.Y;
            if (i >= i3 && i <= rkbVar.Z) {
                ((flb) llbVar.U.get(i - i3)).c(llbVar.a, llbVar, efVarArr, true);
                return true;
            }
            int i4 = rkbVar.V;
            if (i >= i4 && i <= rkbVar.W) {
                ((flb) llbVar.S.get(i - i4)).c(llbVar.a, llbVar, efVarArr, true);
                return true;
            }
            int i5 = rkbVar.b0;
            if (i >= i5 && i <= rkbVar.c0) {
                ((flb) llbVar.T.get(i - i5)).c(llbVar.a, llbVar, efVarArr, true);
                return true;
            }
        } else {
            final fi7 fi7Var = ((jlb) llbVar.C0.get(i - i2)).b;
            if (!fi7Var.I4()) {
                g76 K = g76.K(llbVar, view);
                K.b(R.drawable.msg_stats, xo6.M0(2131742992, null), new Runnable() { // from class: ikb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        fi7 fi7Var2 = fi7Var;
                        llb llbVar2 = llbVar;
                        switch (b3) {
                            case 0:
                                llbVar2.presentFragment(new qk7(fi7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", llbVar2.b);
                                bundle.putInt("message_id", fi7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                llbVar2.presentFragment(new yx1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, xo6.M0(2131742993, null), new Runnable() { // from class: ikb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        fi7 fi7Var2 = fi7Var;
                        llb llbVar2 = llbVar;
                        switch (b3) {
                            case 0:
                                llbVar2.presentFragment(new qk7(fi7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", llbVar2.b);
                                bundle.putInt("message_id", fi7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                llbVar2.presentFragment(new yx1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(llbVar.W.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.a.B0();
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
