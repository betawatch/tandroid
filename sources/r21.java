// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r21 extends FrameLayout {
    public final /* synthetic */ s21 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r21(s21 s21Var, Context context) {
        super(context);
        this.a = s21Var;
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
        s21 s21Var = this.a;
        super.removeView(view);
        try {
            s21Var.dismiss();
        } catch (Exception unused) {
        }
        z31.h(s21Var.a);
    }

    public void setTouchable(boolean z) {
        s21 s21Var = this.a;
        WindowManager.LayoutParams layoutParams = s21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-17);
        } else {
            layoutParams.flags = i | 16;
        }
        s21Var.getWindow().setAttributes(layoutParams);
    }
}
