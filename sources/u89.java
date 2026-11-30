// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u89 extends FrameLayout implements qrb {
    public final de0 a;
    public final kv b;
    public final Paint c;
    public TLRPC.Chat d;
    public final rb0 e;

    public u89(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new rb0((trb) null);
        de0 de0Var = new de0(getContext());
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(30.0f));
        kv kvVar = new kv(context);
        Paint paint2 = new Paint(1);
        kvVar.b = paint2;
        kvVar.c = kvVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = xrb.h5;
        paint2.setColor(xrb.w0(null, i, false));
        this.b = kvVar;
        kvVar.setAlpha(0.0f);
        addView(de0Var, rwe.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(kvVar, rwe.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(xrb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - hl.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // qrb
    public final void updateColors() {
        this.c.setColor(xrb.w0(null, xrb.h5, false));
        invalidate();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
