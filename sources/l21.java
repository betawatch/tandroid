// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l21 extends FrameLayout {
    public final /* synthetic */ m21 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l21(m21 m21Var, Context context) {
        super(context);
        this.a = m21Var;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        super.addView(view);
        this.a.show();
    }

    public WindowManager.LayoutParams getLayout() {
        return this.a.b;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        m21 m21Var = this.a;
        super.removeView(view);
        try {
            m21Var.dismiss();
        } catch (Exception unused) {
        }
        t31.h(m21Var.a);
    }

    public void setTouchable(boolean z) {
        m21 m21Var = this.a;
        WindowManager.LayoutParams layoutParams = m21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        m21Var.getWindow().setAttributes(layoutParams);
    }
}
