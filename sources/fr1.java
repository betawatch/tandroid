// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fr1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public fr1(og5 og5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = og5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        vf5 vf5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        yv1Var.T5(true);
                        break;
                    }
                } else {
                    m8 m8Var = yv1Var.p9;
                    if (m8Var != null && m8Var.isShowing()) {
                        View contentView = yv1Var.p9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            yv1Var.T5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                og5 og5Var = (og5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (vf5Var = og5Var.T4) != null && vf5Var.isShowing()) {
                        og5Var.T4.dismiss();
                        break;
                    }
                } else {
                    vf5 vf5Var2 = og5Var.T4;
                    if (vf5Var2 != null && vf5Var2.isShowing()) {
                        View contentView2 = og5Var.T4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            og5Var.T4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public fr1(yv1 yv1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = yv1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
