// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class os1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public os1(pl5 pl5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = pl5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        tk5 tk5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                rx1 rx1Var = (rx1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        rx1Var.T5(true);
                        break;
                    }
                } else {
                    o8 o8Var = rx1Var.p9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = rx1Var.p9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            rx1Var.T5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                pl5 pl5Var = (pl5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (tk5Var = pl5Var.T4) != null && tk5Var.isShowing()) {
                        pl5Var.T4.dismiss();
                        break;
                    }
                } else {
                    tk5 tk5Var2 = pl5Var.T4;
                    if (tk5Var2 != null && tk5Var2.isShowing()) {
                        View contentView2 = pl5Var.T4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            pl5Var.T4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public os1(rx1 rx1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = rx1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
