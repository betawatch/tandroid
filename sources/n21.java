// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n21 extends FrameLayout {
    public final /* synthetic */ o21 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n21(o21 o21Var, Context context) {
        super(context);
        this.a = o21Var;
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
        o21 o21Var = this.a;
        super.removeView(view);
        try {
            o21Var.dismiss();
        } catch (Exception unused) {
        }
        v31.h(o21Var.a);
    }

    public void setTouchable(boolean z) {
        o21 o21Var = this.a;
        WindowManager.LayoutParams layoutParams = o21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        o21Var.getWindow().setAttributes(layoutParams);
    }
}
