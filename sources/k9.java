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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class k9 extends FrameLayout {
    public final tn a;
    public final Paint b;
    public final yz2 c;
    public final Drawable d;
    public final int e;
    public int f;

    public k9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new yz2(new m0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(R.drawable.filled_gift_sell_24).mutate();
        tn tnVar = new tn(false, false, false);
        this.a = tnVar;
        tnVar.N = ol.q.x;
        tnVar.setCallback(this);
        tnVar.x(ol.o());
        tnVar.w(ol.M(14.0f));
        tnVar.u(-1);
        tnVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, ol.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        tn tnVar = this.a;
        if (j == 0) {
            tnVar.t(pf6.M0(2131750289, null), true, true);
        } else {
            int i = (int) j;
            tnVar.t(j > 3600 ? ol.h0(i, false, false) : ol.i0(i, false), isAttachedToWindow(), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - ol.M(14.0f);
        tn tnVar = this.a;
        int c = measuredWidth - ((int) tnVar.c());
        int M = c - ol.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), ol.M(14.0f), ol.M(14.0f), this.b);
        canvas.restore();
        tnVar.setBounds(c, 0, getMeasuredWidth() - ol.M(8.0f), getMeasuredHeight() - ol.M(1.0f));
        tnVar.draw(canvas);
        int M2 = ol.M(-22.0f) + c;
        int M3 = ol.M(5.0f);
        int M4 = ol.M(-4.0f) + c;
        int M5 = ol.M(23.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(172.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(28.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
