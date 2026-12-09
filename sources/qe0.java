// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qe0 extends ImageView {
    public long a;
    public final /* synthetic */ re0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe0(re0 re0Var, Activity activity) {
        super(activity);
        this.b = re0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        glc glcVar;
        int action = motionEvent.getAction();
        re0 re0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            re0Var.b = true;
            re0Var.c = false;
            bm.g3(new be(re0Var, dv7.U5, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            re0Var.b = false;
            if (!re0Var.c && (glcVar = re0Var.d) != null) {
                glcVar.a(Boolean.FALSE);
                try {
                    re0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
