// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class su3 extends View {
    public final upb a;
    public final Drawable b;
    public final ImageReceiver c;
    public final Rect d;
    public final RectF e;
    public ul0 f;

    public su3(Context context, String str) {
        super(context);
        this.d = new Rect();
        this.e = new RectF();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(gl.M(22.66f));
        this.a = new upb(str, 14.0f, gl.o());
        Drawable e = m00.e(context, R.drawable.arrow_newchat);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        TLRPC.PhotoSize x = ud4.x(photo.sizes, gl.M(48.0f), false, null, true);
        TLRPC.PhotoSize x2 = ud4.x(photo.sizes, gl.M(24.0f), false, x, false);
        this.c.Z(iq5.i(x, photo), "24_24", iq5.i(x2, photo), "24_24", null, 0L, null, obj, 0);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.d.contains((int) motionEvent.getX(), (int) motionEvent.getY()) || motionEvent.getAction() != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver = this.c;
        boolean B = imageReceiver.B();
        int M = gl.M(19.0f) + ((int) Math.ceil(this.a.c)) + gl.M(B ? 30.33f : 11.33f);
        int M2 = gl.M(24.0f);
        int width = (getWidth() - M) / 2;
        int height = getHeight() / 2;
        int i = height - (M2 / 2);
        int i2 = M + width;
        Rect rect = this.d;
        rect.set(width, i, i2, M2 + i);
        rect.inset(-gl.M(4.0f), -gl.M(4.0f));
        ul0 ul0Var = this.f;
        if (ul0Var != null) {
            ul0Var.setBounds(rect);
            this.f.draw(canvas);
        }
        if (B) {
            float M3 = gl.M(0.66f) + width;
            float f = height;
            float M4 = f - (gl.M(22.66f) / 2.0f);
            float M5 = gl.M(23.32f) + width;
            float M6 = (gl.M(22.66f) / 2.0f) + f;
            RectF rectF = this.e;
            rectF.set(M3, M4, M5, M6);
            imageReceiver.k0(rectF);
            imageReceiver.h(canvas, null);
        }
        this.a.c(width + r2, height, 1.0f, -1, canvas);
        int M7 = i2 - gl.M(17.0f);
        int M8 = height - gl.M(6.0f);
        int M9 = i2 - gl.M(5.0f);
        int M10 = gl.M(6.0f) + height;
        Drawable drawable = this.b;
        drawable.setBounds(M7, M8, M9, M10);
        drawable.draw(canvas);
    }

    public void setBlurredBackgroundDrawable(ul0 ul0Var) {
        ul0Var.r(gl.M(4.0f));
        ul0Var.s(gl.M(11.0f));
        this.f = ul0Var;
    }

    public void setImage(String str) {
        if (str == null) {
            setImage((Bitmap) null);
        } else {
            Utilities.e.c(new bi3(this, str, (byte) 22));
        }
    }

    public void setImage(Bitmap bitmap) {
        this.c.f0(bitmap);
        invalidate();
    }
}
