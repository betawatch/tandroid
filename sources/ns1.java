// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ns1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public ns1(nl5 nl5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = nl5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        rk5 rk5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                qx1 qx1Var = (qx1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        qx1Var.T5(true);
                        break;
                    }
                } else {
                    o8 o8Var = qx1Var.p9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = qx1Var.p9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            qx1Var.T5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                nl5 nl5Var = (nl5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (rk5Var = nl5Var.T4) != null && rk5Var.isShowing()) {
                        nl5Var.T4.dismiss();
                        break;
                    }
                } else {
                    rk5 rk5Var2 = nl5Var.T4;
                    if (rk5Var2 != null && rk5Var2.isShowing()) {
                        View contentView2 = nl5Var.T4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            nl5Var.T4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public ns1(qx1 qx1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = qx1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
