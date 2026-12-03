// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qa9 extends FrameLayout implements ptb {
    public final bf0 a;
    public final xv b;
    public final Paint c;
    public TLRPC.Chat d;
    public final pc0 e;

    public qa9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new pc0((stb) null);
        bf0 bf0Var = new bf0(getContext());
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(30.0f));
        xv xvVar = new xv(context);
        Paint paint2 = new Paint(1);
        xvVar.b = paint2;
        xvVar.c = xvVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = wtb.h5;
        paint2.setColor(wtb.w0(null, i, false));
        this.b = xvVar;
        xvVar.setAlpha(0.0f);
        addView(bf0Var, sye.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(xvVar, sye.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(wtb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - pl.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // ptb
    public final void updateColors() {
        this.c.setColor(wtb.w0(null, wtb.h5, false));
        invalidate();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
