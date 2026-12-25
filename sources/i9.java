// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class i9 {
    public boolean a;
    public Object b;

    public i9(Context context, ab3 ab3Var, boolean z) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, z ? 1 : 0, ab3Var, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
        byte b = 4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new c7(this, b));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new uq2(this, (byte) 13));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
        j(actionBarPopupWindow$ActionBarPopupWindowLayout);
        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.b = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        o8Var.setOutsideTouchable(true);
        o8Var.setClippingEnabled(true);
        o8Var.setInputMethodMode(2);
        o8Var.setSoftInputMode(0);
        o8Var.getContentView().setFocusableInTouchMode(true);
        if (cn.E1()) {
            o8Var.setFocusable(true);
        }
        o8Var.setOnDismissListener(new z6(this, b));
    }

    public final void a() {
        o8 o8Var = (o8) this.b;
        if (o8Var != null) {
            o8Var.d(true);
        }
    }

    public abstract void b();

    public abstract View c();

    public abstract bf7 d();

    public abstract vyb e();

    public abstract CharSequence f();

    public abstract CharSequence g();

    public abstract void h();

    public abstract boolean i();

    public abstract void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout);

    public abstract void l(View view);

    public abstract void n(int i);

    public abstract void o(CharSequence charSequence);

    public abstract void p(int i);

    public abstract void q(CharSequence charSequence);

    public abstract void r(boolean z);

    public void k() {
    }
}
