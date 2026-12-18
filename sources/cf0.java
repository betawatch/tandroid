// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cf0 extends ImageView {
    public long a;
    public final /* synthetic */ df0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf0(df0 df0Var, Activity activity) {
        super(activity);
        this.b = df0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yvc yvcVar;
        int action = motionEvent.getAction();
        df0 df0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            df0Var.b = true;
            df0Var.c = false;
            cm.g3(new ce(df0Var, v18.U5, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            df0Var.b = false;
            if (!df0Var.c && (yvcVar = df0Var.d) != null) {
                yvcVar.a(Boolean.FALSE);
                try {
                    df0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
