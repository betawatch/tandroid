// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cr8 implements View.OnClickListener {
    public final /* synthetic */ oc7 a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ gg9 c;
    public final /* synthetic */ LinearLayout d;
    public final /* synthetic */ v06 e;
    public final /* synthetic */ v06 f;
    public final /* synthetic */ gr8 h;

    public cr8(gr8 gr8Var, oc7 oc7Var, gw1 gw1Var, gg9 gg9Var, LinearLayout linearLayout, v06 v06Var, v06 v06Var2) {
        this.h = gr8Var;
        this.a = oc7Var;
        this.b = gw1Var;
        this.c = gg9Var;
        this.d = linearLayout;
        this.e = v06Var;
        this.f = v06Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oc7 oc7Var = this.a;
        ArrayList arrayList = oc7Var.b;
        ArrayList arrayList2 = oc7Var.c;
        if (arrayList2.isEmpty()) {
            return;
        }
        int size = arrayList2.size();
        gr8 gr8Var = this.h;
        gw1 gw1Var = this.b;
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
            gw1Var.presentFragment(new ProfileActivity(bundle, null));
            gr8Var.b(false);
            return;
        }
        if (joa.Y0 > 0 && gw1Var.m1.getKeyboardHeight() < bm.M(20.0f)) {
            e41 t = new m41(x21.a(gr8Var.getContext()), gr8Var.b).t(bm.V2(ki6.M0(2131748206, null)), null);
            gw1Var.C1 = t;
            t.j = 4000;
            t.j();
            joa.O(joa.Y0 - 1);
        }
        gg9 gg9Var = this.c;
        gg9Var.requestLayout();
        this.d.requestLayout();
        gg9Var.getAdapter().f();
        this.e.N(this.f);
    }
}
