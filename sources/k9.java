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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k9 extends FrameLayout {
    public final io a;
    public final Paint b;
    public final hz2 c;
    public final Drawable d;
    public final int e;
    public int f;

    public k9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new hz2(new m0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(R.drawable.filled_gift_sell_24).mutate();
        io ioVar = new io(false, false, false);
        this.a = ioVar;
        ioVar.N = hm.q.x;
        ioVar.setCallback(this);
        ioVar.x(hm.o());
        ioVar.w(hm.L(14.0f));
        ioVar.u(-1);
        ioVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, hm.L(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        io ioVar = this.a;
        if (j == 0) {
            ioVar.t(nd6.M0(2131750265, null), true, true);
        } else {
            int i = (int) j;
            ioVar.t(j > 3600 ? hm.g0(i, false, false) : hm.h0(i, false), isAttachedToWindow(), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - hm.L(14.0f);
        io ioVar = this.a;
        int c = measuredWidth - ((int) ioVar.c());
        int L = c - hm.L(30.0f);
        canvas.save();
        canvas.translate(L, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - L, getHeight(), hm.L(14.0f), hm.L(14.0f), this.b);
        canvas.restore();
        ioVar.setBounds(c, 0, getMeasuredWidth() - hm.L(8.0f), getMeasuredHeight() - hm.L(1.0f));
        ioVar.draw(canvas);
        int L2 = hm.L(-22.0f) + c;
        int L3 = hm.L(5.0f);
        int L4 = hm.L(-4.0f) + c;
        int L5 = hm.L(23.0f);
        Drawable drawable = this.d;
        drawable.setBounds(L2, L3, L4, L5);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(172.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(28.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
