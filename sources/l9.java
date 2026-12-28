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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l9 extends FrameLayout {
    public final uo a;
    public final Paint b;
    public final wz2 c;
    public final Drawable d;
    public final int e;
    public int f;

    public l9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new wz2(new l0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(R.drawable.filled_gift_sell_24).mutate();
        uo uoVar = new uo(false, false, false);
        this.a = uoVar;
        uoVar.N = nm.q.x;
        uoVar.setCallback(this);
        uoVar.x(nm.o());
        uoVar.w(nm.M(14.0f));
        uoVar.u(-1);
        uoVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, nm.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        uo uoVar = this.a;
        if (j == 0) {
            uoVar.t(ki6.M0(2131750216, null), true, true);
        } else {
            int i = (int) j;
            uoVar.t(j > 3600 ? nm.h0(i, false, false) : nm.i0(i, false), isAttachedToWindow(), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - nm.M(14.0f);
        uo uoVar = this.a;
        int c = measuredWidth - ((int) uoVar.c());
        int M = c - nm.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), nm.M(14.0f), nm.M(14.0f), this.b);
        canvas.restore();
        uoVar.setBounds(c, 0, getMeasuredWidth() - nm.M(8.0f), getMeasuredHeight() - nm.M(1.0f));
        uoVar.draw(canvas);
        int M2 = nm.M(-22.0f) + c;
        int M3 = nm.M(5.0f);
        int M4 = nm.M(-4.0f) + c;
        int M5 = nm.M(23.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(172.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(28.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
