// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m43 extends ImageView {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m43(Object obj, Context context, Object obj2, byte b) {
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
                int min = Math.min(View.MeasureSpec.getSize(i), pm.M(360.0f));
                ln5 ln5Var = (ln5) this.c;
                if (ln5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(pm.M(120.0f), ((((ln5Var.a.getHeight() - ln5Var.a.getPaddingTop()) - ln5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - pm.M(16.0f)));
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
                o43 o43Var = (o43) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (o43Var.n || o43Var.f)) {
                    o43Var.n = false;
                    o43Var.f = false;
                    removeCallbacks(o43Var.r);
                    removeCallbacks(o43Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((ya3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m43(o59 o59Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = o59Var;
    }
}
