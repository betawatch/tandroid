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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n9 extends FrameLayout {
    public final jp a;
    public final Paint b;
    public final x23 c;
    public final Drawable d;
    public final int e;
    public int f;

    public n9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new x23(new l0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(R.drawable.filled_gift_sell_24).mutate();
        jp jpVar = new jp(false, false, false);
        this.a = jpVar;
        jpVar.N = cn.q.x;
        jpVar.setCallback(this);
        jpVar.x(cn.o());
        jpVar.w(cn.M(14.0f));
        jpVar.u(-1);
        jpVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, cn.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        jp jpVar = this.a;
        if (j == 0) {
            jpVar.t(uo6.M0(2131750216, null), true, true);
        } else {
            int i = (int) j;
            jpVar.t(j > 3600 ? cn.h0(i, false, false) : cn.i0(i, false), isAttachedToWindow(), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - cn.M(14.0f);
        jp jpVar = this.a;
        int c = measuredWidth - ((int) jpVar.c());
        int M = c - cn.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), cn.M(14.0f), cn.M(14.0f), this.b);
        canvas.restore();
        jpVar.setBounds(c, 0, getMeasuredWidth() - cn.M(8.0f), getMeasuredHeight() - cn.M(1.0f));
        jpVar.draw(canvas);
        int M2 = cn.M(-22.0f) + c;
        int M3 = cn.M(5.0f);
        int M4 = cn.M(-4.0f) + c;
        int M5 = cn.M(23.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(172.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(28.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
