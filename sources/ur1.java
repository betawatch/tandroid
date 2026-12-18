// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ur1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public ur1(rk5 rk5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = rk5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        uj5 uj5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                zw1 zw1Var = (zw1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        zw1Var.S5(true);
                        break;
                    }
                } else {
                    o8 o8Var = zw1Var.m9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = zw1Var.m9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            zw1Var.S5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (uj5Var = rk5Var.T4) != null && uj5Var.isShowing()) {
                        rk5Var.T4.dismiss();
                        break;
                    }
                } else {
                    uj5 uj5Var2 = rk5Var.T4;
                    if (uj5Var2 != null && uj5Var2.isShowing()) {
                        View contentView2 = rk5Var.T4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            rk5Var.T4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public ur1(zw1 zw1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = zw1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
