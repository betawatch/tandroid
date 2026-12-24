// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o41 extends FrameLayout {
    public final /* synthetic */ p41 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o41(p41 p41Var, Context context) {
        super(context);
        this.a = p41Var;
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
        p41 p41Var = this.a;
        super.removeView(view);
        try {
            p41Var.dismiss();
        } catch (Exception unused) {
        }
        w51.h(p41Var.a);
    }

    public void setTouchable(boolean z) {
        p41 p41Var = this.a;
        WindowManager.LayoutParams layoutParams = p41Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        p41Var.getWindow().setAttributes(layoutParams);
    }
}
