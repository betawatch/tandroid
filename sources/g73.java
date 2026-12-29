// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g73 extends ImageView {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g73(Object obj, Context context, Object obj2, byte b) {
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
                int min = Math.min(View.MeasureSpec.getSize(i), nm.M(360.0f));
                ps5 ps5Var = (ps5) this.c;
                if (ps5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(nm.M(120.0f), ((((ps5Var.a.getHeight() - ps5Var.a.getPaddingTop()) - ps5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - nm.M(16.0f)));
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
                i73 i73Var = (i73) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (i73Var.n || i73Var.f)) {
                    i73Var.n = false;
                    i73Var.f = false;
                    removeCallbacks(i73Var.r);
                    removeCallbacks(i73Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((cf3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g73(ne9 ne9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = ne9Var;
    }
}
