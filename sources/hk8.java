// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hk8 implements View.OnClickListener {
    public final /* synthetic */ h77 a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ l99 c;
    public final /* synthetic */ LinearLayout d;
    public final /* synthetic */ gv5 e;
    public final /* synthetic */ gv5 f;
    public final /* synthetic */ lk8 h;

    public hk8(lk8 lk8Var, h77 h77Var, cv1 cv1Var, l99 l99Var, LinearLayout linearLayout, gv5 gv5Var, gv5 gv5Var2) {
        this.h = lk8Var;
        this.a = h77Var;
        this.b = cv1Var;
        this.c = l99Var;
        this.d = linearLayout;
        this.e = gv5Var;
        this.f = gv5Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h77 h77Var = this.a;
        ArrayList arrayList = h77Var.b;
        ArrayList arrayList2 = h77Var.c;
        if (arrayList2.isEmpty()) {
            return;
        }
        int size = arrayList2.size();
        lk8 lk8Var = this.h;
        cv1 cv1Var = this.b;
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
            cv1Var.presentFragment(new ProfileActivity(bundle, null));
            lk8Var.b(false);
            return;
        }
        if (kha.Y0 > 0 && cv1Var.m1.getKeyboardHeight() < gl.M(20.0f)) {
            w21 t = new e31(p11.a(lk8Var.getContext()), lk8Var.b).t(gl.T2(sc6.M0(2131748234, null)), null);
            cv1Var.C1 = t;
            t.j = 4000;
            t.j();
            kha.P(kha.Y0 - 1);
        }
        l99 l99Var = this.c;
        l99Var.requestLayout();
        this.d.requestLayout();
        l99Var.getAdapter().f();
        this.e.N(this.f);
    }
}
