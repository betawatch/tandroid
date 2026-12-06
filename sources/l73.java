// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l73 extends ImageView {
    public final /* synthetic */ byte a = 1;
    public Object b;
    public final /* synthetic */ ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l73(n73 n73Var, Context context, ad3 ad3Var) {
        super(context);
        this.c = n73Var;
        this.b = ad3Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                n73 n73Var = (n73) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (n73Var.n || n73Var.f)) {
                    n73Var.n = false;
                    n73Var.f = false;
                    removeCallbacks(n73Var.r);
                    removeCallbacks(n73Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((ad3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l73(ib9 ib9Var, Context context) {
        super(context);
        this.c = ib9Var;
    }
}
