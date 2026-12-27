// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h41 extends FrameLayout {
    public final /* synthetic */ i41 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h41(i41 i41Var, Context context) {
        super(context);
        this.a = i41Var;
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
        i41 i41Var = this.a;
        super.removeView(view);
        try {
            i41Var.dismiss();
        } catch (Exception unused) {
        }
        p51.h(i41Var.a);
    }

    public void setTouchable(boolean z) {
        i41 i41Var = this.a;
        WindowManager.LayoutParams layoutParams = i41Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        i41Var.getWindow().setAttributes(layoutParams);
    }
}
