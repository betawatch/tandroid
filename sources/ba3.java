// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ba3 extends ImageView {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ba3(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                FrameLayout frameLayout = (FrameLayout) this.b;
                int min = Math.min(View.MeasureSpec.getSize(i), an.M(360.0f));
                cy5 cy5Var = (cy5) this.c;
                if (cy5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(an.M(120.0f), ((((cy5Var.a.getHeight() - cy5Var.a.getPaddingTop()) - cy5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - an.M(16.0f)));
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                da3 da3Var = (da3) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (da3Var.n || da3Var.f)) {
                    da3Var.n = false;
                    da3Var.f = false;
                    removeCallbacks(da3Var.r);
                    removeCallbacks(da3Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((hk3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba3(vl9 vl9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = vl9Var;
    }
}
