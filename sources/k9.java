// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k9 extends FrameLayout {
    public final un a;
    public final Paint b;
    public final zz2 c;
    public final Drawable d;
    public final int e;
    public int f;

    public k9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new zz2(new m0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(R.drawable.filled_gift_sell_24).mutate();
        un unVar = new un(false, false, false);
        this.a = unVar;
        unVar.N = pl.q.x;
        unVar.setCallback(this);
        unVar.x(pl.o());
        unVar.w(pl.M(14.0f));
        unVar.u(-1);
        unVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, pl.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
    }

    public final void a(int i) {
        this.f = i;
        if (isAttachedToWindow()) {
            long max = Math.max(0, i - ConnectionsManager.getInstance(this.e).getCurrentTime());
            this.c.a(max);
            b(max);
        }
    }

    public final void b(long j) {
        un unVar = this.a;
        if (j == 0) {
            unVar.t(qf6.M0(2131750289, null), true, true);
        } else {
            int i = (int) j;
            unVar.t(j > 3600 ? pl.h0(i, false, false) : pl.i0(i, false), isAttachedToWindow(), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - pl.M(14.0f);
        un unVar = this.a;
        int c = measuredWidth - ((int) unVar.c());
        int M = c - pl.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), pl.M(14.0f), pl.M(14.0f), this.b);
        canvas.restore();
        unVar.setBounds(c, 0, getMeasuredWidth() - pl.M(8.0f), getMeasuredHeight() - pl.M(1.0f));
        unVar.draw(canvas);
        int M2 = pl.M(-22.0f) + c;
        int M3 = pl.M(5.0f);
        int M4 = pl.M(-4.0f) + c;
        int M5 = pl.M(23.0f);
        Drawable drawable = this.d;
        drawable.setBounds(M2, M3, M4, M5);
        drawable.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(this.f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(172.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(28.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
