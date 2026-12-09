// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r73 extends ImageView {
    public final /* synthetic */ byte a = 1;
    public Object b;
    public final /* synthetic */ ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r73(t73 t73Var, Context context, wr3 wr3Var) {
        super(context);
        this.c = t73Var;
        this.b = wr3Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                t73 t73Var = (t73) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (t73Var.n || t73Var.f)) {
                    t73Var.n = false;
                    t73Var.f = false;
                    removeCallbacks(t73Var.r);
                    removeCallbacks(t73Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((wr3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r73(nc9 nc9Var, Context context) {
        super(context);
        this.c = nc9Var;
    }
}
