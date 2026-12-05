// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class g9 {
    public boolean a;
    public Object b;

    public g9(Context context, w73 w73Var, boolean z) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, z ? 1 : 0, w73Var, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
        byte b = 4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new b7(this, b));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new dv2(this, (byte) 12));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
        j(actionBarPopupWindow$ActionBarPopupWindowLayout);
        n8 n8Var = new n8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.b = n8Var;
        n8Var.b = false;
        n8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        n8Var.setOutsideTouchable(true);
        n8Var.setClippingEnabled(true);
        n8Var.setInputMethodMode(2);
        n8Var.setSoftInputMode(0);
        n8Var.getContentView().setFocusableInTouchMode(true);
        if (pl.C1()) {
            n8Var.setFocusable(true);
        }
        n8Var.setOnDismissListener(new y6(this, b));
    }

    public final void a() {
        n8 n8Var = (n8) this.b;
        if (n8Var != null) {
            n8Var.d(true);
        }
    }

    public abstract void b();

    public abstract View c();

    public abstract o67 d();

    public abstract cnb e();

    public abstract CharSequence f();

    public abstract CharSequence g();

    public abstract void h();

    public abstract boolean i();

    public abstract void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout);

    public abstract void l(View view);

    public abstract void m(int i);

    public abstract void n(CharSequence charSequence);

    public abstract void o(int i);

    public abstract void p(CharSequence charSequence);

    public abstract void q(boolean z);

    public void k() {
    }
}
