// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ag0 extends ImageView {
    public long a;
    public final /* synthetic */ bg0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag0(bg0 bg0Var, Activity activity) {
        super(activity);
        this.b = bg0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ege egeVar;
        int action = motionEvent.getAction();
        bg0 bg0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            bg0Var.b = true;
            bg0Var.c = false;
            an.i3(new bf(bg0Var, q28.U5, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            bg0Var.b = false;
            if (!bg0Var.c && (egeVar = bg0Var.d) != null) {
                egeVar.a(Boolean.FALSE);
                try {
                    bg0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
