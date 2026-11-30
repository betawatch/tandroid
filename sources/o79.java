// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o79 extends FrameLayout implements hqb {
    public final de0 a;
    public final kv b;
    public final Paint c;
    public TLRPC.Chat d;
    public final rb0 e;

    public o79(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new rb0((kqb) null);
        de0 de0Var = new de0(getContext());
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(30.0f));
        kv kvVar = new kv(context);
        Paint paint2 = new Paint(1);
        kvVar.b = paint2;
        kvVar.c = kvVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = pqb.h5;
        paint2.setColor(pqb.w0(null, i, false));
        this.b = kvVar;
        kvVar.setAlpha(0.0f);
        addView(de0Var, que.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(kvVar, que.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(pqb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - gl.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // hqb
    public final void updateColors() {
        this.c.setColor(pqb.w0(null, pqb.h5, false));
        invalidate();
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
