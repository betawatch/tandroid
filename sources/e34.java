// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class e34 extends ImageView {
    public final /* synthetic */ n54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e34(n54 n54Var, Context context) {
        super(context);
        this.a = n54Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o44 o44Var;
        int action = motionEvent.getAction();
        n54 n54Var = this.a;
        if (action == 0) {
            n54Var.Q1 = true;
            n54Var.R1 = false;
            bm.h3(new d33((Object) n54Var, xw7.U5, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            n54Var.Q1 = false;
            if (!n54Var.R1 && (o44Var = n54Var.u1) != null && o44Var.l()) {
                try {
                    n54Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
