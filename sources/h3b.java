// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h3b implements b99, b94 {
    public final /* synthetic */ k4b a;

    public /* synthetic */ h3b(k4b k4bVar) {
        this.a = k4bVar;
    }

    @Override // b99
    public final boolean e(int i, View view) {
        final k4b k4bVar = this.a;
        hd[] hdVarArr = k4bVar.h0;
        p3b p3bVar = k4bVar.X;
        int i2 = p3bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > p3bVar.K) {
            int i3 = p3bVar.V;
            if (i >= i3 && i <= p3bVar.W) {
                ((d4b) k4bVar.R.get(i - i3)).c(k4bVar.a, k4bVar, hdVarArr, true);
                return true;
            }
            int i4 = p3bVar.S;
            if (i >= i4 && i <= p3bVar.T) {
                ((d4b) k4bVar.P.get(i - i4)).c(k4bVar.a, k4bVar, hdVarArr, true);
                return true;
            }
            int i5 = p3bVar.Y;
            if (i >= i5 && i <= p3bVar.Z) {
                ((d4b) k4bVar.Q.get(i - i5)).c(k4bVar.a, k4bVar, hdVarArr, true);
                return true;
            }
        } else {
            final y57 y57Var = ((h4b) k4bVar.z0.get(i - i2)).b;
            if (!y57Var.w4()) {
                gv5 K = gv5.K(k4bVar, view);
                K.b(R.drawable.msg_stats, sc6.M0(2131743193, null), new Runnable() { // from class: g3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        y57 y57Var2 = y57Var;
                        k4b k4bVar2 = k4bVar;
                        switch (b3) {
                            case 0:
                                k4bVar2.presentFragment(new g87(y57Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", k4bVar2.b);
                                bundle.putInt("message_id", y57Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                k4bVar2.presentFragment(new cv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, sc6.M0(2131743194, null), new Runnable() { // from class: g3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        y57 y57Var2 = y57Var;
                        k4b k4bVar2 = k4bVar;
                        switch (b3) {
                            case 0:
                                k4bVar2.presentFragment(new g87(y57Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", k4bVar2.b);
                                bundle.putInt("message_id", y57Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                k4bVar2.presentFragment(new cv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(k4bVar.T.Y0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        this.a.r0();
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
