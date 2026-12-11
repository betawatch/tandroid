// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cd9 extends FrameLayout implements bwb {
    public final lf0 a;
    public final gw b;
    public final Paint c;
    public TLRPC.Chat d;
    public final zc0 e;

    public cd9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new zc0((ewb) null);
        lf0 lf0Var = new lf0(getContext());
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(30.0f));
        gw gwVar = new gw(context);
        Paint paint2 = new Paint(1);
        gwVar.b = paint2;
        gwVar.c = gwVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = jwb.h5;
        paint2.setColor(jwb.x0(null, i, false));
        this.b = gwVar;
        gwVar.setAlpha(0.0f);
        addView(lf0Var, b1f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(gwVar, b1f.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(jwb.x0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - am.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // bwb
    public final void updateColors() {
        this.c.setColor(jwb.x0(null, jwb.h5, false));
        invalidate();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
