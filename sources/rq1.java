// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rq1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public rq1(fd5 fd5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = fd5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ic5 ic5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                cw1 cw1Var = (cw1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        cw1Var.M5(true);
                        break;
                    }
                } else {
                    m8 m8Var = cw1Var.i9;
                    if (m8Var != null && m8Var.isShowing()) {
                        View contentView = cw1Var.i9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            cw1Var.M5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                fd5 fd5Var = (fd5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (ic5Var = fd5Var.Q4) != null && ic5Var.isShowing()) {
                        fd5Var.Q4.dismiss();
                        break;
                    }
                } else {
                    ic5 ic5Var2 = fd5Var.Q4;
                    if (ic5Var2 != null && ic5Var2.isShowing()) {
                        View contentView2 = fd5Var.Q4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            fd5Var.Q4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public rq1(cw1 cw1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = cw1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
