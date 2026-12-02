// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class h73 extends ImageView {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public final /* synthetic */ ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h73(j73 j73Var, Context context, nz3 nz3Var) {
        super(context);
        this.c = j73Var;
        this.b = nz3Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                j73 j73Var = (j73) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (j73Var.n || j73Var.f)) {
                    j73Var.n = false;
                    j73Var.f = false;
                    removeCallbacks(j73Var.r);
                    removeCallbacks(j73Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((nz3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h73(r99 r99Var, Context context) {
        super(context);
        this.c = r99Var;
    }
}
