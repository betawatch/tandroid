// default package

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pr3 implements vr3, fn9 {
    public final /* synthetic */ xr3 a;

    public /* synthetic */ pr3(xr3 xr3Var) {
        this.a = xr3Var;
    }

    @Override // vr3
    public final void a(dv6 dv6Var, ArrayList arrayList) {
        xr3 xr3Var = this.a;
        int i = xr3Var.w0;
        xr3Var.x0 = arrayList;
        xr3Var.B0 = dv6Var;
        for (int i2 = 0; i2 < xr3Var.x0.size(); i2++) {
            wr3 wr3Var = (wr3) xr3Var.x0.get(i2);
            TLObject tLObject = wr3Var.a;
            if (tLObject instanceof TLRPC.User) {
                wp7.w1(i).p4((TLRPC.User) wr3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                wp7.w1(i).h4((TLRPC.Chat) wr3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                wp7.w1(i).m4((TLRPC.EncryptedChat) wr3Var.a, true);
            }
        }
        xr3Var.G(null);
        xr3Var.f();
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        TLRPC.User b2;
        hp3 hp3Var = this.a.Y;
        if (hp3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            yp3 yp3Var = hp3Var.a;
            if (yp3Var.getParentActivity() != null && (b2 = yp3Var.getMessagesController().b2(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yp3Var.getParentActivity());
                String M0 = oo6.M0(2131752158, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = an.X2(oo6.a0("ChatHintsDeleteAlert", null, 2131752159, a03.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(oo6.M0(2131744308, null), new d32((Object) hp3Var, longValue, (byte) 2));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                yp3Var.showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    hrd.X(textView, fqd.k7, yp3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
