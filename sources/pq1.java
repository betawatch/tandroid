// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pq1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public pq1(db5 db5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = db5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ga5 ga5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        zv1Var.M5(true);
                        break;
                    }
                } else {
                    m8 m8Var = zv1Var.h9;
                    if (m8Var != null && m8Var.isShowing()) {
                        View contentView = zv1Var.h9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            zv1Var.M5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                db5 db5Var = (db5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (ga5Var = db5Var.U4) != null && ga5Var.isShowing()) {
                        db5Var.U4.dismiss();
                        break;
                    }
                } else {
                    ga5 ga5Var2 = db5Var.U4;
                    if (ga5Var2 != null && ga5Var2.isShowing()) {
                        View contentView2 = db5Var.U4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            db5Var.U4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public pq1(zv1 zv1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = zv1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
