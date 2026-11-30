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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k9 extends FrameLayout {
    public final hn a;
    public final Paint b;
    public final my2 c;
    public final Drawable d;
    public final int e;
    public int f;

    public k9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new my2(new m0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(R.drawable.filled_gift_sell_24).mutate();
        hn hnVar = new hn(false, false, false);
        this.a = hnVar;
        hnVar.N = hl.q.x;
        hnVar.setCallback(this);
        hnVar.x(hl.o());
        hnVar.w(hl.M(14.0f));
        hnVar.u(-1);
        hnVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, hl.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        hn hnVar = this.a;
        if (j == 0) {
            hnVar.t(xd6.M0(2131750289, null), true, true);
        } else {
            int i = (int) j;
            hnVar.t(j > 3600 ? hl.h0(i, false, false) : hl.i0(i, false), isAttachedToWindow(), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - hl.M(14.0f);
        hn hnVar = this.a;
        int c = measuredWidth - ((int) hnVar.c());
        int M = c - hl.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), hl.M(14.0f), hl.M(14.0f), this.b);
        canvas.restore();
        hnVar.setBounds(c, 0, getMeasuredWidth() - hl.M(8.0f), getMeasuredHeight() - hl.M(1.0f));
        hnVar.draw(canvas);
        int M2 = hl.M(-22.0f) + c;
        int M3 = hl.M(5.0f);
        int M4 = hl.M(-4.0f) + c;
        int M5 = hl.M(23.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(172.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(28.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
