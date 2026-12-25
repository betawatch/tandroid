// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m41 extends FrameLayout {
    public final /* synthetic */ n41 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m41(n41 n41Var, Context context) {
        super(context);
        this.a = n41Var;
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
        n41 n41Var = this.a;
        super.removeView(view);
        try {
            n41Var.dismiss();
        } catch (Exception unused) {
        }
        u51.h(n41Var.a);
    }

    public void setTouchable(boolean z) {
        n41 n41Var = this.a;
        WindowManager.LayoutParams layoutParams = n41Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        n41Var.getWindow().setAttributes(layoutParams);
    }
}
