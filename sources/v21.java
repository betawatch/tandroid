// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v21 extends FrameLayout {
    public final /* synthetic */ w21 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v21(w21 w21Var, Context context) {
        super(context);
        this.a = w21Var;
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
        w21 w21Var = this.a;
        super.removeView(view);
        try {
            w21Var.dismiss();
        } catch (Exception unused) {
        }
        c41.h(w21Var.a);
    }

    public void setTouchable(boolean z) {
        w21 w21Var = this.a;
        WindowManager.LayoutParams layoutParams = w21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        w21Var.getWindow().setAttributes(layoutParams);
    }
}
