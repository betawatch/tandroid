// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g31 extends FrameLayout {
    public final /* synthetic */ h31 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g31(h31 h31Var, Context context) {
        super(context);
        this.a = h31Var;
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
        h31 h31Var = this.a;
        super.removeView(view);
        try {
            h31Var.dismiss();
        } catch (Exception unused) {
        }
        n41.h(h31Var.a);
    }

    public void setTouchable(boolean z) {
        h31 h31Var = this.a;
        WindowManager.LayoutParams layoutParams = h31Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        h31Var.getWindow().setAttributes(layoutParams);
    }
}
