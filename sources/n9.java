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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n9 extends FrameLayout {
    public final wo a;
    public final Paint b;
    public final jx2 c;
    public final Drawable d;
    public final int e;
    public int f;

    public n9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new jx2(new l0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(R.drawable.filled_gift_sell_24).mutate();
        wo woVar = new wo(false, false, false);
        this.a = woVar;
        woVar.N = pm.q.x;
        woVar.setCallback(this);
        woVar.x(pm.o());
        woVar.w(pm.M(14.0f));
        woVar.u(-1);
        woVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, pm.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        wo woVar = this.a;
        if (j == 0) {
            woVar.t(md6.M0(2131750216, null), true, true);
        } else {
            int i = (int) j;
            woVar.t(j > 3600 ? pm.h0(i, false, false) : pm.i0(i, false), isAttachedToWindow(), true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - pm.M(14.0f);
        wo woVar = this.a;
        int c = measuredWidth - ((int) woVar.c());
        int M = c - pm.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), pm.M(14.0f), pm.M(14.0f), this.b);
        canvas.restore();
        woVar.setBounds(c, 0, getMeasuredWidth() - pm.M(8.0f), getMeasuredHeight() - pm.M(1.0f));
        woVar.draw(canvas);
        int M2 = pm.M(-22.0f) + c;
        int M3 = pm.M(5.0f);
        int M4 = pm.M(-4.0f) + c;
        int M5 = pm.M(23.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(172.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(28.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
