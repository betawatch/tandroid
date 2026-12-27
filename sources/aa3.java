// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aa3 extends ImageView {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aa3(Object obj, Context context, Object obj2, byte b) {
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
                ay5 ay5Var = (ay5) this.c;
                if (ay5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(an.M(120.0f), ((((ay5Var.a.getHeight() - ay5Var.a.getPaddingTop()) - ay5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - an.M(16.0f)));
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
                ca3 ca3Var = (ca3) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (ca3Var.n || ca3Var.f)) {
                    ca3Var.n = false;
                    ca3Var.f = false;
                    removeCallbacks(ca3Var.r);
                    removeCallbacks(ca3Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((gk3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa3(wk9 wk9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = wk9Var;
    }
}
