// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n4b implements ha9, d94 {
    public final /* synthetic */ q5b a;

    public /* synthetic */ n4b(q5b q5bVar) {
        this.a = q5bVar;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        this.a.s0();
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        final q5b q5bVar = this.a;
        id[] idVarArr = q5bVar.h0;
        v4b v4bVar = q5bVar.X;
        int i2 = v4bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > v4bVar.K) {
            int i3 = v4bVar.V;
            if (i >= i3 && i <= v4bVar.W) {
                ((j5b) q5bVar.R.get(i - i3)).c(q5bVar.a, q5bVar, idVarArr, true);
                return true;
            }
            int i4 = v4bVar.S;
            if (i >= i4 && i <= v4bVar.T) {
                ((j5b) q5bVar.P.get(i - i4)).c(q5bVar.a, q5bVar, idVarArr, true);
                return true;
            }
            int i5 = v4bVar.Y;
            if (i >= i5 && i <= v4bVar.Z) {
                ((j5b) q5bVar.Q.get(i - i5)).c(q5bVar.a, q5bVar, idVarArr, true);
                return true;
            }
        } else {
            final a77 a77Var = ((n5b) q5bVar.z0.get(i - i2)).b;
            if (!a77Var.w4()) {
                jw5 K = jw5.K(q5bVar, view);
                K.b(R.drawable.msg_stats, xd6.M0(2131743193, null), new Runnable() { // from class: m4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        a77 a77Var2 = a77Var;
                        q5b q5bVar2 = q5bVar;
                        switch (b3) {
                            case 0:
                                q5bVar2.presentFragment(new i97(a77Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", q5bVar2.b);
                                bundle.putInt("message_id", a77Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                q5bVar2.presentFragment(new cv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, xd6.M0(2131743194, null), new Runnable() { // from class: m4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        a77 a77Var2 = a77Var;
                        q5b q5bVar2 = q5bVar;
                        switch (b3) {
                            case 0:
                                q5bVar2.presentFragment(new i97(a77Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", q5bVar2.b);
                                bundle.putInt("message_id", a77Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                q5bVar2.presentFragment(new cv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(q5bVar.T.Y0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
