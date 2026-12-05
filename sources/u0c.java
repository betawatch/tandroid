// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u0c implements View.OnClickListener {
    public final /* synthetic */ oa7 a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ td9 c;
    public final /* synthetic */ LinearLayout d;
    public final /* synthetic */ ny5 e;
    public final /* synthetic */ ny5 f;
    public final /* synthetic */ y0c h;

    public u0c(y0c y0cVar, oa7 oa7Var, bw1 bw1Var, td9 td9Var, LinearLayout linearLayout, ny5 ny5Var, ny5 ny5Var2) {
        this.h = y0cVar;
        this.a = oa7Var;
        this.b = bw1Var;
        this.c = td9Var;
        this.d = linearLayout;
        this.e = ny5Var;
        this.f = ny5Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oa7 oa7Var = this.a;
        ArrayList arrayList = oa7Var.b;
        ArrayList arrayList2 = oa7Var.c;
        if (arrayList2.isEmpty()) {
            return;
        }
        int size = arrayList2.size();
        y0c y0cVar = this.h;
        bw1 bw1Var = this.b;
        if (size == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
            TLObject tLObject = (TLObject) arrayList2.get(0);
            if (tLObject == null) {
                return;
            }
            Bundle bundle = new Bundle();
            if (tLObject instanceof TLRPC.User) {
                bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
            } else if (tLObject instanceof TLRPC.Chat) {
                bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
            }
            bw1Var.presentFragment(new ProfileActivity(bundle, null));
            y0cVar.b(false);
            return;
        }
        if (tla.X0 > 0 && bw1Var.m1.getKeyboardHeight() < pl.M(20.0f)) {
            u31 t = new c41(n21.a(y0cVar.getContext()), y0cVar.a).t(pl.U2(ag6.M0(2131748231, null)), null);
            bw1Var.C1 = t;
            t.j = 4000;
            t.j();
            tla.P(tla.X0 - 1);
        }
        td9 td9Var = this.c;
        td9Var.requestLayout();
        this.d.requestLayout();
        td9Var.getAdapter().f();
        this.e.N(this.f);
    }
}
