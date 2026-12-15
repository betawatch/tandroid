// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ke9 extends FrameLayout implements zxb {
    public final mf0 a;
    public final hw b;
    public final Paint c;
    public TLRPC.Chat d;
    public final ad0 e;

    public ke9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new ad0((cyb) null);
        mf0 mf0Var = new mf0(getContext());
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(30.0f));
        hw hwVar = new hw(context);
        Paint paint2 = new Paint(1);
        hwVar.b = paint2;
        hwVar.c = hwVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = gyb.b5;
        paint2.setColor(gyb.v0(null, i, false));
        this.b = hwVar;
        hwVar.setAlpha(0.0f);
        addView(mf0Var, l3f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(hwVar, l3f.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(gyb.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // zxb
    public final void updateColors() {
        this.c.setColor(gyb.v0(null, gyb.b5, false));
        invalidate();
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
