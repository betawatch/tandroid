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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class a04 extends View {
    public final eod a;
    public final Drawable b;
    public final ImageReceiver c;
    public final Rect d;
    public final RectF e;
    public eo0 f;

    public a04(Context context, String str) {
        super(context);
        this.d = new Rect();
        this.e = new RectF();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.p0(an.M(22.66f));
        this.a = new eod(str, 14.0f, an.o());
        Drawable e = w50.e(context, R.drawable.arrow_newchat);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        TLRPC.PhotoSize y = hk4.y(photo.sizes, an.M(48.0f), false, null, true);
        TLRPC.PhotoSize y2 = hk4.y(photo.sizes, an.M(24.0f), false, y, false);
        this.c.Y(oz5.i(y, photo), "24_24", oz5.i(y2, photo), "24_24", null, 0L, null, obj, 0);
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
        this.c.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver = this.c;
        boolean A = imageReceiver.A();
        int M = an.M(19.0f) + ((int) Math.ceil(this.a.c)) + an.M(A ? 30.33f : 11.33f);
        int M2 = an.M(24.0f);
        int width = (getWidth() - M) / 2;
        int height = getHeight() / 2;
        int i = height - (M2 / 2);
        int i2 = M + width;
        Rect rect = this.d;
        rect.set(width, i, i2, M2 + i);
        rect.inset(-an.M(4.0f), -an.M(4.0f));
        eo0 eo0Var = this.f;
        if (eo0Var != null) {
            eo0Var.setBounds(rect);
            this.f.draw(canvas);
        }
        if (A) {
            float M3 = an.M(0.66f) + width;
            float f = height;
            float M4 = f - (an.M(22.66f) / 2.0f);
            float M5 = an.M(23.32f) + width;
            float M6 = (an.M(22.66f) / 2.0f) + f;
            RectF rectF = this.e;
            rectF.set(M3, M4, M5, M6);
            imageReceiver.j0(rectF);
            imageReceiver.g(canvas);
        }
        this.a.c(width + r2, height, 1.0f, -1, canvas);
        int M7 = i2 - an.M(17.0f);
        int M8 = height - an.M(6.0f);
        int M9 = i2 - an.M(5.0f);
        int M10 = an.M(6.0f) + height;
        Drawable drawable = this.b;
        drawable.setBounds(M7, M8, M9, M10);
        drawable.draw(canvas);
    }

    public void setBlurredBackgroundDrawable(eo0 eo0Var) {
        eo0Var.r(an.M(4.0f));
        eo0Var.s(an.M(11.0f));
        this.f = eo0Var;
    }

    public void setImage(String str) {
        if (str == null) {
            setImage((Bitmap) null);
        } else {
            Utilities.e.b(new uj3(this, str, (byte) 24));
        }
    }

    public void setImage(Bitmap bitmap) {
        this.c.e0(bitmap);
        invalidate();
    }
}
