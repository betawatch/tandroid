// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o11 extends FrameLayout {
    public final /* synthetic */ p11 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o11(p11 p11Var, Context context) {
        super(context);
        this.a = p11Var;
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
        p11 p11Var = this.a;
        super.removeView(view);
        try {
            p11Var.dismiss();
        } catch (Exception unused) {
        }
        w21.h(p11Var.a);
    }

    public void setTouchable(boolean z) {
        p11 p11Var = this.a;
        WindowManager.LayoutParams layoutParams = p11Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        p11Var.getWindow().setAttributes(layoutParams);
    }
}
