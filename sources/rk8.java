// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rk8 implements View.OnClickListener {
    public final /* synthetic */ b87 a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ u99 c;
    public final /* synthetic */ LinearLayout d;
    public final /* synthetic */ bw5 e;
    public final /* synthetic */ bw5 f;
    public final /* synthetic */ vk8 h;

    public rk8(vk8 vk8Var, b87 b87Var, zv1 zv1Var, u99 u99Var, LinearLayout linearLayout, bw5 bw5Var, bw5 bw5Var2) {
        this.h = vk8Var;
        this.a = b87Var;
        this.b = zv1Var;
        this.c = u99Var;
        this.d = linearLayout;
        this.e = bw5Var;
        this.f = bw5Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b87 b87Var = this.a;
        ArrayList arrayList = b87Var.b;
        ArrayList arrayList2 = b87Var.c;
        if (arrayList2.isEmpty()) {
            return;
        }
        int size = arrayList2.size();
        vk8 vk8Var = this.h;
        zv1 zv1Var = this.b;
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
            zv1Var.presentFragment(new ProfileActivity(bundle, null));
            vk8Var.b(false);
            return;
        }
        if (rha.Y0 > 0 && zv1Var.m1.getKeyboardHeight() < hm.L(20.0f)) {
            v31 t = new d41(o21.a(vk8Var.getContext()), vk8Var.b).t(hm.S2(nd6.M0(2131748210, null)), null);
            zv1Var.C1 = t;
            t.j = 4000;
            t.j();
            rha.P(rha.Y0 - 1);
        }
        u99 u99Var = this.c;
        u99Var.requestLayout();
        this.d.requestLayout();
        u99Var.getAdapter().f();
        this.e.L(this.f);
    }
}
