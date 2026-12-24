// default package

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ka3 extends ImageView {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ka3(Object obj, Context context, Object obj2, byte b) {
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
                int min = Math.min(View.MeasureSpec.getSize(i), cn.M(360.0f));
                ly5 ly5Var = (ly5) this.c;
                if (ly5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(cn.M(120.0f), ((((ly5Var.a.getHeight() - ly5Var.a.getPaddingTop()) - ly5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - cn.M(16.0f)));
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
                ma3 ma3Var = (ma3) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (ma3Var.n || ma3Var.f)) {
                    ma3Var.n = false;
                    ma3Var.f = false;
                    removeCallbacks(ma3Var.r);
                    removeCallbacks(ma3Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((lo4) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka3(bm9 bm9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = bm9Var;
    }
}
