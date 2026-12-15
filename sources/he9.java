// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class he9 extends FrameLayout implements vxb {
    public final mf0 a;
    public final hw b;
    public final Paint c;
    public TLRPC.Chat d;
    public final ad0 e;

    public he9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new ad0((yxb) null);
        mf0 mf0Var = new mf0(getContext());
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(30.0f));
        hw hwVar = new hw(context);
        Paint paint2 = new Paint(1);
        hwVar.b = paint2;
        hwVar.c = hwVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = cyb.b5;
        paint2.setColor(cyb.v0(null, i, false));
        this.b = hwVar;
        hwVar.setAlpha(0.0f);
        addView(mf0Var, h3f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(hwVar, h3f.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(cyb.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // vxb
    public final void updateColors() {
        this.c.setColor(cyb.v0(null, cyb.b5, false));
        invalidate();
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
