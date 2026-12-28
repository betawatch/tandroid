// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qd9 extends FrameLayout implements tie {
    public final cg0 a;
    public final tw b;
    public final Paint c;
    public tub d;
    public final sd0 e;

    public qd9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new sd0((wie) null);
        cg0 cg0Var = new cg0(getContext());
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(30.0f));
        tw twVar = new tw(context);
        Paint paint2 = new Paint(1);
        twVar.b = paint2;
        twVar.c = twVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = aje.b5;
        paint2.setColor(aje.v0(null, i, false));
        this.b = twVar;
        twVar.setAlpha(0.0f);
        addView(cg0Var, nqh.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(twVar, nqh.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(aje.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - nm.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // tie
    public final void updateColors() {
        this.c.setColor(aje.v0(null, aje.b5, false));
        invalidate();
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
