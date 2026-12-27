// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i41 extends FrameLayout {
    public final /* synthetic */ j41 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i41(j41 j41Var, Context context) {
        super(context);
        this.a = j41Var;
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
        j41 j41Var = this.a;
        super.removeView(view);
        try {
            j41Var.dismiss();
        } catch (Exception unused) {
        }
        q51.h(j41Var.a);
    }

    public void setTouchable(boolean z) {
        j41 j41Var = this.a;
        WindowManager.LayoutParams layoutParams = j41Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        j41Var.getWindow().setAttributes(layoutParams);
    }
}
