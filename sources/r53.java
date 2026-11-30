// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r53 extends ImageView {
    public final /* synthetic */ byte a = 1;
    public Object b;
    public final /* synthetic */ ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r53(t53 t53Var, Context context, hk4 hk4Var) {
        super(context);
        this.c = t53Var;
        this.b = hk4Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                t53 t53Var = (t53) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (t53Var.n || t53Var.f)) {
                    t53Var.n = false;
                    t53Var.f = false;
                    removeCallbacks(t53Var.r);
                    removeCallbacks(t53Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((hk4) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r53(q69 q69Var, Context context) {
        super(context);
        this.c = q69Var;
    }
}
