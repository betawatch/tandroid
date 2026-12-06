// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ap8 implements View.OnClickListener {
    public final /* synthetic */ ua7 a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ ce9 c;
    public final /* synthetic */ LinearLayout d;
    public final /* synthetic */ sy5 e;
    public final /* synthetic */ sy5 f;
    public final /* synthetic */ fp8 h;

    public ap8(fp8 fp8Var, ua7 ua7Var, gw1 gw1Var, ce9 ce9Var, LinearLayout linearLayout, sy5 sy5Var, sy5 sy5Var2) {
        this.h = fp8Var;
        this.a = ua7Var;
        this.b = gw1Var;
        this.c = ce9Var;
        this.d = linearLayout;
        this.e = sy5Var;
        this.f = sy5Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ua7 ua7Var = this.a;
        ArrayList arrayList = ua7Var.b;
        ArrayList arrayList2 = ua7Var.c;
        if (arrayList2.isEmpty()) {
            return;
        }
        int size = arrayList2.size();
        fp8 fp8Var = this.h;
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
            fp8Var.b(false);
            return;
        }
        if (fma.X0 > 0 && gw1Var.m1.getKeyboardHeight() < ul.M(20.0f)) {
            z31 t = new h41(s21.a(fp8Var.getContext()), fp8Var.b).t(ul.U2(fg6.M0(2131748232, null)), null);
            gw1Var.C1 = t;
            t.j = 4000;
            t.j();
            fma.O(fma.X0 - 1);
        }
        ce9 ce9Var = this.c;
        ce9Var.requestLayout();
        this.d.requestLayout();
        ce9Var.getAdapter().f();
        this.e.N(this.f);
    }
}
