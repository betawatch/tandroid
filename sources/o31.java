// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o31 extends FrameLayout {
    public final /* synthetic */ p31 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o31(p31 p31Var, Context context) {
        super(context);
        this.a = p31Var;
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
        p31 p31Var = this.a;
        super.removeView(view);
        try {
            p31Var.dismiss();
        } catch (Exception unused) {
        }
        w41.h(p31Var.a);
    }

    public void setTouchable(boolean z) {
        p31 p31Var = this.a;
        WindowManager.LayoutParams layoutParams = p31Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        p31Var.getWindow().setAttributes(layoutParams);
    }
}
