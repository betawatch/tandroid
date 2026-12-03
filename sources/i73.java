// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class i73 extends ImageView {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public final /* synthetic */ ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i73(k73 k73Var, Context context, oz3 oz3Var) {
        super(context);
        this.c = k73Var;
        this.b = oz3Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                k73 k73Var = (k73) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (k73Var.n || k73Var.f)) {
                    k73Var.n = false;
                    k73Var.f = false;
                    removeCallbacks(k73Var.r);
                    removeCallbacks(k73Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((oz3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i73(s99 s99Var, Context context) {
        super(context);
        this.c = s99Var;
    }
}
