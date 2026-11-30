// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rp1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public rp1(lb5 lb5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = lb5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        pa5 pa5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        cv1Var.L5(true);
                        break;
                    }
                } else {
                    m8 m8Var = cv1Var.i9;
                    if (m8Var != null && m8Var.isShowing()) {
                        View contentView = cv1Var.i9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            cv1Var.L5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                lb5 lb5Var = (lb5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (pa5Var = lb5Var.U4) != null && pa5Var.isShowing()) {
                        lb5Var.U4.dismiss();
                        break;
                    }
                } else {
                    pa5 pa5Var2 = lb5Var.U4;
                    if (pa5Var2 != null && pa5Var2.isShowing()) {
                        View contentView2 = lb5Var.U4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            lb5Var.U4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public rp1(cv1 cv1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = cv1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
