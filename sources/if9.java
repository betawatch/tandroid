// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class if9 extends FrameLayout implements rle {
    public final cg0 a;
    public final tw b;
    public final Paint c;
    public bxb d;
    public final sd0 e;

    public if9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new sd0((ule) null);
        cg0 cg0Var = new cg0(getContext());
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(30.0f));
        tw twVar = new tw(context);
        Paint paint2 = new Paint(1);
        twVar.b = paint2;
        twVar.c = twVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = yle.b5;
        paint2.setColor(yle.v0(null, i, false));
        this.b = twVar;
        twVar.setAlpha(0.0f);
        addView(cg0Var, euh.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(twVar, euh.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(yle.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - nm.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // rle
    public final void updateColors() {
        this.c.setColor(yle.v0(null, yle.b5, false));
        invalidate();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
