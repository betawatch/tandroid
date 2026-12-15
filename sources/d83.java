// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d83 extends ImageView {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d83(Object obj, Context context, Object obj2, byte b) {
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
                int min = Math.min(View.MeasureSpec.getSize(i), bm.M(360.0f));
                ms5 ms5Var = (ms5) this.c;
                if (ms5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(bm.M(120.0f), ((((ms5Var.a.getHeight() - ms5Var.a.getPaddingTop()) - ms5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - bm.M(16.0f)));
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
                f83 f83Var = (f83) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (f83Var.n || f83Var.f)) {
                    f83Var.n = false;
                    f83Var.f = false;
                    removeCallbacks(f83Var.r);
                    removeCallbacks(f83Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((xl4) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d83(md9 md9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = md9Var;
    }
}
