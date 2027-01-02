// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gz3 extends vu9 {
    public int h;
    public boolean n;
    public float r;
    public final /* synthetic */ hz3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz3(hz3 hz3Var, Context context) {
        super(context);
        this.s = hz3Var;
        boolean z = hz3Var.h;
        this.n = z;
        this.r = z ? 1.0f : 0.0f;
        setSmoothScrollingEnabled(true);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setNestedScrollingEnabled(true);
        rve rveVar = new rve((byte) 6, context, this);
        this.b = rveVar;
        rveVar.setOrientation(0);
        addView(this.b, new FrameLayout.LayoutParams(-2, -1));
        for (int i = 0; i < 8; i++) {
            int i2 = hz3.h0[i];
            fz3 fz3Var = new fz3(this, context, hz3.i0[i]);
            fz3Var.setContentDescription(hz3.f(i));
            this.b.addView(fz3Var);
        }
    }

    public final void d(MotionEvent motionEvent) {
        if (!this.n || this.d) {
            return;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.a = false;
                return;
            } else if (action != 2) {
                return;
            }
        }
        this.a = true;
        if (!this.d) {
            this.e = -1;
        }
        this.s.requestDisallowInterceptTouchEvent(true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.Y1(this.r, pm.M(30.0f), pm.M(Math.min(5.7f, this.b.getChildCount()) * 32.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30));
    }

    @Override // vu9, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
