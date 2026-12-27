// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ul9 extends FrameLayout implements ypd {
    public final vg0 a;
    public final hx b;
    public final Paint c;
    public TLRPC.Chat d;
    public final je0 e;

    public ul9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new je0((bqd) null);
        vg0 vg0Var = new vg0(getContext());
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(30.0f));
        hx hxVar = new hx(context);
        Paint paint2 = new Paint(1);
        hxVar.b = paint2;
        hxVar.c = hxVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = fqd.b5;
        paint2.setColor(fqd.v0(null, i, false));
        this.b = hxVar;
        hxVar.setAlpha(0.0f);
        addView(vg0Var, hyg.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(hxVar, hyg.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(fqd.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - an.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // ypd
    public final void updateColors() {
        this.c.setColor(fqd.v0(null, fqd.b5, false));
        invalidate();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
