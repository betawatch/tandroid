// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nq1 implements View.OnClickListener {
    public final /* synthetic */ b87 a;
    public final /* synthetic */ u99 b;
    public final /* synthetic */ LinearLayout c;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ zv1 f;

    public nq1(zv1 zv1Var, b87 b87Var, u99 u99Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = zv1Var;
        this.a = b87Var;
        this.b = u99Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b87 b87Var = this.a;
        ArrayList arrayList = b87Var.b;
        ArrayList arrayList2 = b87Var.c;
        zv1 zv1Var = this.f;
        if (zv1Var.h9 == null || arrayList2.isEmpty()) {
            return;
        }
        if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
            TLObject tLObject = (TLObject) arrayList2.get(0);
            if (tLObject != null) {
                Bundle bundle = new Bundle();
                if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                } else if (tLObject instanceof TLRPC.Chat) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                }
                zv1Var.presentFragment(new ProfileActivity(bundle, null));
                zv1Var.M5(true);
                return;
            }
            return;
        }
        if (rha.Y0 > 0 && zv1Var.m1.getKeyboardHeight() < hm.L(20.0f)) {
            v31 t = new d41(o21.a(zv1Var.getParentActivity()), zv1Var.Ca).t(hm.S2(nd6.M0(2131748210, null)), null);
            zv1Var.C1 = t;
            t.j = 4000;
            t.j();
            rha.P(rha.Y0 - 1);
        }
        u99 u99Var = this.b;
        u99Var.requestLayout();
        this.c.requestLayout();
        u99Var.getAdapter().f();
        this.d.getSwipeBack().e(this.e[0]);
    }
}
