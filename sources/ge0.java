// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ge0 extends ImageView {
    public long a;
    public final /* synthetic */ he0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge0(he0 he0Var, Activity activity) {
        super(activity);
        this.b = he0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qic qicVar;
        int action = motionEvent.getAction();
        he0 he0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            he0Var.b = true;
            he0Var.c = false;
            pl.f3(new he(he0Var, es7.U5, (byte) 8), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            he0Var.b = false;
            if (!he0Var.c && (qicVar = he0Var.d) != null) {
                qicVar.a(Boolean.FALSE);
                try {
                    he0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
