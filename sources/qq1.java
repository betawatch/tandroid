// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qq1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public qq1(ed5 ed5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = ed5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        hc5 hc5Var;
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
                ed5 ed5Var = (ed5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (hc5Var = ed5Var.Q4) != null && hc5Var.isShowing()) {
                        ed5Var.Q4.dismiss();
                        break;
                    }
                } else {
                    hc5 hc5Var2 = ed5Var.Q4;
                    if (hc5Var2 != null && hc5Var2.isShowing()) {
                        View contentView2 = ed5Var.Q4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            ed5Var.Q4.dismiss();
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
