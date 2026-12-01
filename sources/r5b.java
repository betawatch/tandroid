// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r5b implements jb9, z94 {
    public final /* synthetic */ v6b a;

    public /* synthetic */ r5b(v6b v6bVar) {
        this.a = v6bVar;
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        final v6b v6bVar = this.a;
        hd[] hdVarArr = v6bVar.h0;
        a6b a6bVar = v6bVar.X;
        int i2 = a6bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > a6bVar.K) {
            int i3 = a6bVar.V;
            if (i >= i3 && i <= a6bVar.W) {
                ((o6b) v6bVar.R.get(i - i3)).c(v6bVar.a, v6bVar, hdVarArr, true);
                return true;
            }
            int i4 = a6bVar.S;
            if (i >= i4 && i <= a6bVar.T) {
                ((o6b) v6bVar.P.get(i - i4)).c(v6bVar.a, v6bVar, hdVarArr, true);
                return true;
            }
            int i5 = a6bVar.Y;
            if (i >= i5 && i <= a6bVar.Z) {
                ((o6b) v6bVar.Q.get(i - i5)).c(v6bVar.a, v6bVar, hdVarArr, true);
                return true;
            }
        } else {
            final a87 a87Var = ((s6b) v6bVar.z0.get(i - i2)).b;
            if (!a87Var.w4()) {
                ix5 K = ix5.K(v6bVar, view);
                K.b(R.drawable.msg_stats, ve6.M0(2131743193, null), new Runnable() { // from class: q5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        a87 a87Var2 = a87Var;
                        v6b v6bVar2 = v6bVar;
                        switch (b3) {
                            case 0:
                                v6bVar2.presentFragment(new ja7(a87Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", v6bVar2.b);
                                bundle.putInt("message_id", a87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                v6bVar2.presentFragment(new ov1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, ve6.M0(2131743194, null), new Runnable() { // from class: q5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        a87 a87Var2 = a87Var;
                        v6b v6bVar2 = v6bVar;
                        switch (b3) {
                            case 0:
                                v6bVar2.presentFragment(new ja7(a87Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", v6bVar2.b);
                                bundle.putInt("message_id", a87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                v6bVar2.presentFragment(new ov1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(v6bVar.T.Z0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.a.s0();
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
