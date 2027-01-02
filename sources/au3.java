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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class au3 extends View {
    public final tre a;
    public final Drawable b;
    public final ImageReceiver c;
    public final Rect d;
    public final RectF e;
    public zm0 f;

    public au3(Context context, String str) {
        super(context);
        this.d = new Rect();
        this.e = new RectF();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.o0(pm.M(22.66f));
        this.a = new tre(str, 14.0f, pm.o());
        Drawable e = b50.e(context, R.drawable.arrow_newchat);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        qnc y = sc4.y(photo.sizes, pm.M(48.0f), false, null, true);
        qnc y2 = sc4.y(photo.sizes, pm.M(24.0f), false, y, false);
        this.c.X(vo5.h(y, photo), "24_24", vo5.h(y2, photo), "24_24", null, 0L, null, obj, 0);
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
        int M = pm.M(19.0f) + ((int) Math.ceil(this.a.c)) + pm.M(A ? 30.33f : 11.33f);
        int M2 = pm.M(24.0f);
        int width = (getWidth() - M) / 2;
        int height = getHeight() / 2;
        int i = height - (M2 / 2);
        int i2 = M + width;
        Rect rect = this.d;
        rect.set(width, i, i2, M2 + i);
        rect.inset(-pm.M(4.0f), -pm.M(4.0f));
        zm0 zm0Var = this.f;
        if (zm0Var != null) {
            zm0Var.setBounds(rect);
            this.f.draw(canvas);
        }
        if (A) {
            float M3 = pm.M(0.66f) + width;
            float f = height;
            float M4 = f - (pm.M(22.66f) / 2.0f);
            float M5 = pm.M(23.32f) + width;
            float M6 = (pm.M(22.66f) / 2.0f) + f;
            RectF rectF = this.e;
            rectF.set(M3, M4, M5, M6);
            imageReceiver.i0(rectF);
            imageReceiver.g(canvas);
        }
        this.a.c(width + r2, height, 1.0f, -1, canvas);
        int M7 = i2 - pm.M(17.0f);
        int M8 = height - pm.M(6.0f);
        int M9 = i2 - pm.M(5.0f);
        int M10 = pm.M(6.0f) + height;
        Drawable drawable = this.b;
        drawable.setBounds(M7, M8, M9, M10);
        drawable.draw(canvas);
    }

    public void setBlurredBackgroundDrawable(zm0 zm0Var) {
        zm0Var.r(pm.M(4.0f));
        zm0Var.s(pm.M(11.0f));
        this.f = zm0Var;
    }

    public void setImage(String str) {
        if (str == null) {
            setImage((Bitmap) null);
        } else {
            Utilities.e.b(new fe3(this, str, (byte) 24));
        }
    }

    public void setImage(Bitmap bitmap) {
        this.c.d0(bitmap);
        invalidate();
    }
}
