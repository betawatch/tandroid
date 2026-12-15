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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n9 extends FrameLayout {
    public final io a;
    public final Paint b;
    public final s03 c;
    public final Drawable d;
    public final int e;
    public int f;

    public n9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new s03(new m0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(R.drawable.filled_gift_sell_24).mutate();
        io ioVar = new io(false, false, false);
        this.a = ioVar;
        ioVar.N = bm.q.x;
        ioVar.setCallback(this);
        ioVar.x(bm.o());
        ioVar.w(bm.M(14.0f));
        ioVar.u(-1);
        ioVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, bm.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
            ioVar.t(ki6.M0(2131750287, null), true, true);
        } else {
            int i = (int) j;
            ioVar.t(j > 3600 ? bm.h0(i, false, false) : bm.i0(i, false), isAttachedToWindow(), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - bm.M(14.0f);
        io ioVar = this.a;
        int c = measuredWidth - ((int) ioVar.c());
        int M = c - bm.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), bm.M(14.0f), bm.M(14.0f), this.b);
        canvas.restore();
        ioVar.setBounds(c, 0, getMeasuredWidth() - bm.M(8.0f), getMeasuredHeight() - bm.M(1.0f));
        ioVar.draw(canvas);
        int M2 = bm.M(-22.0f) + c;
        int M3 = bm.M(5.0f);
        int M4 = bm.M(-4.0f) + c;
        int M5 = bm.M(23.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(172.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
