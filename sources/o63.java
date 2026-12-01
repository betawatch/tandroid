// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class o63 extends ImageView {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public final /* synthetic */ ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o63(q63 q63Var, Context context, tq3 tq3Var) {
        super(context);
        this.c = q63Var;
        this.b = tq3Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                q63 q63Var = (q63) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (q63Var.n || q63Var.f)) {
                    q63Var.n = false;
                    q63Var.f = false;
                    removeCallbacks(q63Var.r);
                    removeCallbacks(q63Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((tq3) this.b).a).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o63(y89 y89Var, Context context) {
        super(context);
        this.c = y89Var;
    }
}
