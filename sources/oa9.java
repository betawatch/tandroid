// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oa9 extends FrameLayout implements otb {
    public final af0 a;
    public final wv b;
    public final Paint c;
    public TLRPC.Chat d;
    public final oc0 e;

    public oa9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new oc0((rtb) null);
        af0 af0Var = new af0(getContext());
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(30.0f));
        wv wvVar = new wv(context);
        Paint paint2 = new Paint(1);
        wvVar.b = paint2;
        wvVar.c = wvVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = wtb.h5;
        paint2.setColor(wtb.w0(null, i, false));
        this.b = wvVar;
        wvVar.setAlpha(0.0f);
        addView(af0Var, sye.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(wvVar, sye.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(wtb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - ol.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // otb
    public final void updateColors() {
        this.c.setColor(wtb.w0(null, wtb.h5, false));
        invalidate();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
