// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo3 implements ko3, rh9 {
    public final /* synthetic */ mo3 a;

    public /* synthetic */ eo3(mo3 mo3Var) {
        this.a = mo3Var;
    }

    @Override // ko3
    public final void a(kp6 kp6Var, ArrayList arrayList) {
        mo3 mo3Var = this.a;
        int i = mo3Var.t0;
        mo3Var.u0 = arrayList;
        mo3Var.y0 = kp6Var;
        for (int i2 = 0; i2 < mo3Var.u0.size(); i2++) {
            lo3 lo3Var = (lo3) mo3Var.u0.get(i2);
            TLObject tLObject = lo3Var.a;
            if (tLObject instanceof TLRPC.User) {
                pk7.u1(i).l4((TLRPC.User) lo3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                pk7.u1(i).d4((TLRPC.Chat) lo3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                pk7.u1(i).i4((TLRPC.EncryptedChat) lo3Var.a, true);
            }
        }
        mo3Var.G(null);
        mo3Var.f();
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        TLRPC.User Z1;
        wl3 wl3Var = this.a.V;
        if (wl3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            om3 om3Var = wl3Var.a;
            if (om3Var.getParentActivity() != null && (Z1 = om3Var.getMessagesController().Z1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(om3Var.getParentActivity());
                String M0 = wi6.M0(2131752190, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.W2(wi6.a0("ChatHintsDeleteAlert", null, 2131752191, yx2.m(0, Z1.first_name, Z1.last_name)));
                alertDialog$Builder.j(wi6.M0(2131744336, null), new f12((Object) wl3Var, longValue, (byte) 2));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                om3Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, om3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
