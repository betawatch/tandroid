// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn3 implements xn3, xe9 {
    public final /* synthetic */ zn3 a;

    public /* synthetic */ rn3(zn3 zn3Var) {
        this.a = zn3Var;
    }

    @Override // xn3
    public final void a(wn6 wn6Var, ArrayList arrayList) {
        zn3 zn3Var = this.a;
        int i = zn3Var.t0;
        zn3Var.u0 = arrayList;
        zn3Var.y0 = wn6Var;
        for (int i2 = 0; i2 < zn3Var.u0.size(); i2++) {
            yn3 yn3Var = (yn3) zn3Var.u0.get(i2);
            TLObject tLObject = yn3Var.a;
            if (tLObject instanceof TLRPC.User) {
                xi7.s1(i).j4((TLRPC.User) yn3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                xi7.s1(i).b4((TLRPC.Chat) yn3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                xi7.s1(i).g4((TLRPC.EncryptedChat) yn3Var.a, true);
            }
        }
        zn3Var.G(null);
        zn3Var.f();
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        TLRPC.User X1;
        kl3 kl3Var = this.a.V;
        if (kl3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            bm3 bm3Var = kl3Var.a;
            if (bm3Var.getParentActivity() != null && (X1 = bm3Var.getMessagesController().X1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bm3Var.getParentActivity());
                String M0 = kh6.M0(2131752192, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.V2(kh6.a0("ChatHintsDeleteAlert", null, 2131752193, sx2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(kh6.M0(2131744445, null), new q12((Object) kl3Var, longValue, (byte) 2));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                bm3Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, bm3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
