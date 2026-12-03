// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ln8 implements View.OnClickListener {
    public final /* synthetic */ ea7 a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ mc9 c;
    public final /* synthetic */ LinearLayout d;
    public final /* synthetic */ dy5 e;
    public final /* synthetic */ dy5 f;
    public final /* synthetic */ pn8 h;

    public ln8(pn8 pn8Var, ea7 ea7Var, cw1 cw1Var, mc9 mc9Var, LinearLayout linearLayout, dy5 dy5Var, dy5 dy5Var2) {
        this.h = pn8Var;
        this.a = ea7Var;
        this.b = cw1Var;
        this.c = mc9Var;
        this.d = linearLayout;
        this.e = dy5Var;
        this.f = dy5Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ea7 ea7Var = this.a;
        ArrayList arrayList = ea7Var.b;
        ArrayList arrayList2 = ea7Var.c;
        if (arrayList2.isEmpty()) {
            return;
        }
        int size = arrayList2.size();
        pn8 pn8Var = this.h;
        cw1 cw1Var = this.b;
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
            cw1Var.presentFragment(new ProfileActivity(bundle, null));
            pn8Var.b(false);
            return;
        }
        if (mka.X0 > 0 && cw1Var.m1.getKeyboardHeight() < pl.M(20.0f)) {
            u31 t = new c41(n21.a(pn8Var.getContext()), pn8Var.b).t(pl.U2(qf6.M0(2131748231, null)), null);
            cw1Var.C1 = t;
            t.j = 4000;
            t.j();
            mka.P(mka.X0 - 1);
        }
        mc9 mc9Var = this.c;
        mc9Var.requestLayout();
        this.d.requestLayout();
        mc9Var.getAdapter().f();
        this.e.N(this.f);
    }
}
