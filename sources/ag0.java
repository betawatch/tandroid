// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        qhe qheVar;
        int action = motionEvent.getAction();
        bg0 bg0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            bg0Var.b = true;
            bg0Var.c = false;
            an.i3(new bf(bg0Var, e38.U5, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            bg0Var.b = false;
            if (!bg0Var.c && (qheVar = bg0Var.d) != null) {
                qheVar.a(Boolean.FALSE);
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
