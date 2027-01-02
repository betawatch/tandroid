// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q21 extends FrameLayout {
    public final /* synthetic */ r21 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q21(r21 r21Var, Context context) {
        super(context);
        this.a = r21Var;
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
        r21 r21Var = this.a;
        super.removeView(view);
        try {
            r21Var.dismiss();
        } catch (Exception unused) {
        }
        w31.h(r21Var.a);
    }

    public void setTouchable(boolean z) {
        r21 r21Var = this.a;
        WindowManager.LayoutParams layoutParams = r21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        r21Var.getWindow().setAttributes(layoutParams);
    }
}
