// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p63 extends ImageView {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public final /* synthetic */ ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p63(r63 r63Var, Context context, dj4 dj4Var) {
        super(context);
        this.c = r63Var;
        this.b = dj4Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                r63 r63Var = (r63) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (r63Var.n || r63Var.f)) {
                    r63Var.n = false;
                    r63Var.f = false;
                    removeCallbacks(r63Var.r);
                    removeCallbacks(r63Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((dj4) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p63(x69 x69Var, Context context) {
        super(context);
        this.c = x69Var;
    }
}
