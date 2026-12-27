// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class djb implements fn9, zf4 {
    public final /* synthetic */ fkb a;

    public /* synthetic */ djb(fkb fkbVar) {
        this.a = fkbVar;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        this.a.B0();
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        final fkb fkbVar = this.a;
        df[] dfVarArr = fkbVar.k0;
        ljb ljbVar = fkbVar.a0;
        int i2 = ljbVar.M;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > ljbVar.N) {
            int i3 = ljbVar.Y;
            if (i >= i3 && i <= ljbVar.Z) {
                ((zjb) fkbVar.U.get(i - i3)).c(fkbVar.a, fkbVar, dfVarArr, true);
                return true;
            }
            int i4 = ljbVar.V;
            if (i >= i4 && i <= ljbVar.W) {
                ((zjb) fkbVar.S.get(i - i4)).c(fkbVar.a, fkbVar, dfVarArr, true);
                return true;
            }
            int i5 = ljbVar.b0;
            if (i >= i5 && i <= ljbVar.c0) {
                ((zjb) fkbVar.T.get(i - i5)).c(fkbVar.a, fkbVar, dfVarArr, true);
                return true;
            }
        } else {
            final hh7 hh7Var = ((dkb) fkbVar.C0.get(i - i2)).b;
            if (!hh7Var.I4()) {
                w66 K = w66.K(fkbVar, view);
                K.b(R.drawable.msg_stats, oo6.M0(2131742995, null), new Runnable() { // from class: cjb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        hh7 hh7Var2 = hh7Var;
                        fkb fkbVar2 = fkbVar;
                        switch (b3) {
                            case 0:
                                fkbVar2.presentFragment(new sj7(hh7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", fkbVar2.b);
                                bundle.putInt("message_id", hh7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                fkbVar2.presentFragment(new qx1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, oo6.M0(2131742996, null), new Runnable() { // from class: cjb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        hh7 hh7Var2 = hh7Var;
                        fkb fkbVar2 = fkbVar;
                        switch (b3) {
                            case 0:
                                fkbVar2.presentFragment(new sj7(hh7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", fkbVar2.b);
                                bundle.putInt("message_id", hh7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                fkbVar2.presentFragment(new qx1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(fkbVar.W.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
