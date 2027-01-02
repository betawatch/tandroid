// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fq1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public fq1(vb5 vb5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = vb5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        cb5 cb5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        ku1Var.T5(true);
                        break;
                    }
                } else {
                    o8 o8Var = ku1Var.p9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = ku1Var.p9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            ku1Var.T5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                vb5 vb5Var = (vb5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (cb5Var = vb5Var.T4) != null && cb5Var.isShowing()) {
                        vb5Var.T4.dismiss();
                        break;
                    }
                } else {
                    cb5 cb5Var2 = vb5Var.T4;
                    if (cb5Var2 != null && cb5Var2.isShowing()) {
                        View contentView2 = vb5Var.T4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            vb5Var.T4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public fq1(ku1 ku1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = ku1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
