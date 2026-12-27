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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n9 extends FrameLayout {
    public final hp a;
    public final Paint b;
    public final q23 c;
    public final Drawable d;
    public final int e;
    public int f;

    public n9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new q23(new l0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(R.drawable.filled_gift_sell_24).mutate();
        hp hpVar = new hp(false, false, false);
        this.a = hpVar;
        hpVar.N = an.q.x;
        hpVar.setCallback(this);
        hpVar.x(an.o());
        hpVar.w(an.M(14.0f));
        hpVar.u(-1);
        hpVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, an.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        hp hpVar = this.a;
        if (j == 0) {
            hpVar.t(oo6.M0(2131750216, null), true, true);
        } else {
            int i = (int) j;
            hpVar.t(j > 3600 ? an.h0(i, false, false) : an.i0(i, false), isAttachedToWindow(), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - an.M(14.0f);
        hp hpVar = this.a;
        int c = measuredWidth - ((int) hpVar.c());
        int M = c - an.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), an.M(14.0f), an.M(14.0f), this.b);
        canvas.restore();
        hpVar.setBounds(c, 0, getMeasuredWidth() - an.M(8.0f), getMeasuredHeight() - an.M(1.0f));
        hpVar.draw(canvas);
        int M2 = an.M(-22.0f) + c;
        int M3 = an.M(5.0f);
        int M4 = an.M(-4.0f) + c;
        int M5 = an.M(23.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(172.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(28.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
