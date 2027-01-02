// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g30 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d40 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g30(d40 d40Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = d40Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextView textView;
        byte b = this.a;
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                View[] viewArr = d40Var.f2;
                int E = qm8.E(248.0f, i3 - i, 4);
                for (int i5 = 0; i5 < 5; i5++) {
                    int M = (E * i5) + pm.M((i5 * 48) + 4);
                    int M2 = pm.M(9.0f);
                    View view = viewArr[i5];
                    view.layout(M, M2, view.getMeasuredWidth() + M, viewArr[i5].getMeasuredHeight() + M2);
                }
                break;
            case 1:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                t7 t7Var = d40Var.N1;
                if (t7Var != null && (textView = d40Var.S1) != null) {
                    int left = (textView.getLeft() - pm.M(4.0f)) - t7Var.getMeasuredWidth();
                    t7Var.layout(left, t7Var.getTop(), t7Var.getMeasuredWidth() + left, t7Var.getBottom());
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                d40 d40Var = this.b;
                if (d40Var.a2.getTag() != null) {
                    d40Var.M0(false, true);
                }
                return true;
            case 2:
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
