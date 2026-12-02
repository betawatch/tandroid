// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class dq1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public dq1(jc5 jc5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = jc5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        mb5 mb5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        ov1Var.M5(true);
                        break;
                    }
                } else {
                    m8 m8Var = ov1Var.i9;
                    if (m8Var != null && m8Var.isShowing()) {
                        View contentView = ov1Var.i9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            ov1Var.M5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                jc5 jc5Var = (jc5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (mb5Var = jc5Var.Q4) != null && mb5Var.isShowing()) {
                        jc5Var.Q4.dismiss();
                        break;
                    }
                } else {
                    mb5 mb5Var2 = jc5Var.Q4;
                    if (mb5Var2 != null && mb5Var2.isShowing()) {
                        View contentView2 = jc5Var.Q4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            jc5Var.Q4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public dq1(ov1 ov1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = ov1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
