// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h31 extends FrameLayout {
    public final /* synthetic */ i31 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h31(i31 i31Var, Context context) {
        super(context);
        this.a = i31Var;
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
        i31 i31Var = this.a;
        super.removeView(view);
        try {
            i31Var.dismiss();
        } catch (Exception unused) {
        }
        o41.h(i31Var.a);
    }

    public void setTouchable(boolean z) {
        i31 i31Var = this.a;
        WindowManager.LayoutParams layoutParams = i31Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        i31Var.getWindow().setAttributes(layoutParams);
    }
}
