// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class bq1 implements View.OnClickListener {
    public final /* synthetic */ j97 a;
    public final /* synthetic */ ub9 b;
    public final /* synthetic */ LinearLayout c;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ ov1 f;

    public bq1(ov1 ov1Var, j97 j97Var, ub9 ub9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = ov1Var;
        this.a = j97Var;
        this.b = ub9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j97 j97Var = this.a;
        ArrayList arrayList = j97Var.b;
        ArrayList arrayList2 = j97Var.c;
        ov1 ov1Var = this.f;
        if (ov1Var.i9 == null || arrayList2.isEmpty()) {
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
                ov1Var.presentFragment(new ProfileActivity(bundle, null));
                ov1Var.M5(true);
                return;
            }
            return;
        }
        if (wja.Y0 > 0 && ov1Var.m1.getKeyboardHeight() < gl.M(20.0f)) {
            h31 t = new p31(a21.a(ov1Var.getParentActivity()), ov1Var.Da).t(gl.T2(ue6.M0(2131748231, null)), null);
            ov1Var.C1 = t;
            t.j = 4000;
            t.j();
            wja.P(wja.Y0 - 1);
        }
        ub9 ub9Var = this.b;
        ub9Var.requestLayout();
        this.c.requestLayout();
        ub9Var.getAdapter().f();
        this.d.getSwipeBack().e(this.e[0]);
    }
}
