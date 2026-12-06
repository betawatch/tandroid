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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m9 extends FrameLayout {
    public final zn a;
    public final Paint b;
    public final d03 c;
    public final Drawable d;
    public final int e;
    public int f;

    public m9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new d03(new m0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(R.drawable.filled_gift_sell_24).mutate();
        zn znVar = new zn(false, false, false);
        this.a = znVar;
        znVar.N = ul.q.x;
        znVar.setCallback(this);
        znVar.x(ul.o());
        znVar.w(ul.M(14.0f));
        znVar.u(-1);
        znVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, ul.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        zn znVar = this.a;
        if (j == 0) {
            znVar.t(fg6.M0(2131750290, null), true, true);
        } else {
            int i = (int) j;
            znVar.t(j > 3600 ? ul.h0(i, false, false) : ul.i0(i, false), isAttachedToWindow(), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - ul.M(14.0f);
        zn znVar = this.a;
        int c = measuredWidth - ((int) znVar.c());
        int M = c - ul.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), ul.M(14.0f), ul.M(14.0f), this.b);
        canvas.restore();
        znVar.setBounds(c, 0, getMeasuredWidth() - ul.M(8.0f), getMeasuredHeight() - ul.M(1.0f));
        znVar.draw(canvas);
        int M2 = ul.M(-22.0f) + c;
        int M3 = ul.M(5.0f);
        int M4 = ul.M(-4.0f) + c;
        int M5 = ul.M(23.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(172.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(28.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
