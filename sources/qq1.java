// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qq1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public qq1(dd5 dd5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = dd5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        gc5 gc5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        bw1Var.M5(true);
                        break;
                    }
                } else {
                    m8 m8Var = bw1Var.i9;
                    if (m8Var != null && m8Var.isShowing()) {
                        View contentView = bw1Var.i9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            bw1Var.M5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                dd5 dd5Var = (dd5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (gc5Var = dd5Var.Q4) != null && gc5Var.isShowing()) {
                        dd5Var.Q4.dismiss();
                        break;
                    }
                } else {
                    gc5 gc5Var2 = dd5Var.Q4;
                    if (gc5Var2 != null && gc5Var2.isShowing()) {
                        View contentView2 = dd5Var.Q4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            dd5Var.Q4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public qq1(bw1 bw1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = bw1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
