// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class t21 extends FrameLayout {
    public final /* synthetic */ u21 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t21(u21 u21Var, Context context) {
        super(context);
        this.a = u21Var;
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
        u21 u21Var = this.a;
        super.removeView(view);
        try {
            u21Var.dismiss();
        } catch (Exception unused) {
        }
        b41.h(u21Var.a);
    }

    public void setTouchable(boolean z) {
        u21 u21Var = this.a;
        WindowManager.LayoutParams layoutParams = u21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        u21Var.getWindow().setAttributes(layoutParams);
    }
}
