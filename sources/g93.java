// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g93 extends ImageView {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g93(Object obj, Context context, Object obj2, byte b) {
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
                int min = Math.min(View.MeasureSpec.getSize(i), cm.M(360.0f));
                ex5 ex5Var = (ex5) this.c;
                if (ex5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(cm.M(120.0f), ((((ex5Var.a.getHeight() - ex5Var.a.getPaddingTop()) - ex5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - cm.M(16.0f)));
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
                i93 i93Var = (i93) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (i93Var.n || i93Var.f)) {
                    i93Var.n = false;
                    i93Var.f = false;
                    removeCallbacks(i93Var.r);
                    removeCallbacks(i93Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((hn4) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g93(hk9 hk9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = hk9Var;
    }
}
