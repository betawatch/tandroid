// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class f9 {
    public boolean a;
    public Object b;

    public f9(Context context, j63 j63Var, boolean z) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, z ? 1 : 0, j63Var, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
        byte b = 4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new a7(this, b));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new hu2(this, (byte) 11));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
        j(actionBarPopupWindow$ActionBarPopupWindowLayout);
        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.b = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        m8Var.setOutsideTouchable(true);
        m8Var.setClippingEnabled(true);
        m8Var.setInputMethodMode(2);
        m8Var.setSoftInputMode(0);
        m8Var.getContentView().setFocusableInTouchMode(true);
        if (hl.B1()) {
            m8Var.setFocusable(true);
        }
        m8Var.setOnDismissListener(new x6(this, b));
    }

    public final void a() {
        m8 m8Var = (m8) this.b;
        if (m8Var != null) {
            m8Var.d(true);
        }
    }

    public abstract void b();

    public abstract View c();

    public abstract l47 d();

    public abstract qjb e();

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
