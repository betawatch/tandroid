// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pp1 implements View.OnClickListener {
    public final /* synthetic */ j87 a;
    public final /* synthetic */ ra9 b;
    public final /* synthetic */ LinearLayout c;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ cv1 f;

    public pp1(cv1 cv1Var, j87 j87Var, ra9 ra9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = cv1Var;
        this.a = j87Var;
        this.b = ra9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j87 j87Var = this.a;
        ArrayList arrayList = j87Var.b;
        ArrayList arrayList2 = j87Var.c;
        cv1 cv1Var = this.f;
        if (cv1Var.i9 == null || arrayList2.isEmpty()) {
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
                cv1Var.presentFragment(new ProfileActivity(bundle, null));
                cv1Var.L5(true);
                return;
            }
            return;
        }
        if (qia.Y0 > 0 && cv1Var.m1.getKeyboardHeight() < hl.M(20.0f)) {
            w21 t = new e31(p11.a(cv1Var.getParentActivity()), cv1Var.Da).t(hl.T2(xd6.M0(2131748234, null)), null);
            cv1Var.C1 = t;
            t.j = 4000;
            t.j();
            qia.P(qia.Y0 - 1);
        }
        ra9 ra9Var = this.b;
        ra9Var.requestLayout();
        this.c.requestLayout();
        ra9Var.getAdapter().f();
        this.d.getSwipeBack().e(this.e[0]);
    }
}
