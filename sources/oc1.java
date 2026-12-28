// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oc1 extends Drawable {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public oc1(boolean z) {
        this.a = (byte) 2;
        Paint paint = new Paint();
        this.b = paint;
        Paint paint2 = new Paint();
        this.c = paint2;
        paint2.setStrokeWidth(nm.M(1.0f));
        if (z) {
            paint.setColor(-14865331);
            paint2.setColor(-15854042);
        } else {
            paint.setColor(-2172970);
            paint2.setColor(-3752002);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2 = canvas;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                pc1 pc1Var = (pc1) obj2;
                if (pc1Var.c <= 1) {
                    pc1Var.c(canvas2, (Paint) obj);
                    break;
                } else {
                    pc1Var.c(canvas2, pc1Var.o);
                    break;
                }
            case 1:
                Paint paint = (Paint) obj;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                if (chatActivityEnterView.Y0 != null) {
                    paint.setAlpha(Math.round(chatActivityEnterView.u4 * 102.0f));
                    float width = chatActivityEnterView.getWidth();
                    float y = (chatActivityEnterView.Y0.getY() - chatActivityEnterView.getHeight()) + aje.c3.getIntrinsicHeight();
                    uy1 uy1Var = chatActivityEnterView.I0;
                    canvas.drawRect(0.0f, 0.0f, width, y + (uy1Var == null ? 0.0f : uy1Var.getOffsetY()), paint);
                    break;
                }
                break;
            case 2:
                Paint paint2 = (Paint) obj2;
                canvas2.drawRect(getBounds(), (Paint) obj);
                int M = nm.M(9.0f);
                int width2 = getBounds().width() / M;
                int height = getBounds().height() / M;
                int i = getBounds().left;
                int i2 = getBounds().top;
                int i3 = 0;
                while (i3 < width2) {
                    int i4 = i3 + 1;
                    float f = (M * i4) + i;
                    canvas2.drawLine(f, i2, f, getBounds().height() + i2, paint2);
                    canvas2 = canvas;
                    i3 = i4;
                }
                int i5 = 0;
                while (i5 < height) {
                    i5++;
                    float f2 = (M * i5) + i2;
                    canvas.drawLine(i, f2, getBounds().width() + i, f2, paint2);
                }
                break;
            case 3:
                qfe qfeVar = (qfe) obj;
                qfeVar.c(getBounds().centerX() - (qfeVar.c / 2.0f), getBounds().centerY(), 1.0f, aje.u0(aje.A6, (wie) obj2), canvas2);
                break;
            case 4:
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                imageReceiver.g(canvas2);
                Drawable drawable = (Drawable) obj2;
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
                int x = (int) mq1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - h63.k.getInterpolation(imageReceiver.l1)) * nm.M(16.0f)));
                drawable.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                drawable.draw(canvas2);
                break;
            default:
                lbf lbfVar = (lbf) obj2;
                jbf jbfVar = lbfVar.W;
                int[] iArr = lbfVar.e0;
                int[] iArr2 = lbfVar.d0;
                if (jbfVar != null) {
                    lbfVar.getLocationInWindow(iArr2);
                    ((View) obj).getLocationInWindow(iArr);
                    canvas2.save();
                    canvas2.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                    Paint paint3 = lbfVar.i0;
                    RectF rectF = lbfVar.h0;
                    RectF rectF2 = lbfVar.g0;
                    Bitmap bitmap = lbfVar.f0;
                    if (bitmap != null) {
                        float min = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - lbfVar.j0) / 220.0f);
                        if (min >= 1.0f) {
                            lbfVar.f0 = null;
                            bitmap.recycle();
                            z = false;
                        } else {
                            float f3 = 1.0f - min;
                            float f4 = 1.0f - (f3 * f3);
                            float f5 = 1.0f - (0.15f * f4);
                            float width3 = (rectF2.width() / 2.0f) * f5;
                            float height2 = (rectF2.height() / 2.0f) * f5;
                            rectF.set(rectF2.centerX() - width3, rectF2.centerY() - height2, rectF2.centerX() + width3, rectF2.centerY() + height2);
                            paint3.setAlpha((int) ((1.0f - f4) * 255.0f));
                            canvas2.drawBitmap(bitmap, (Rect) null, rectF, paint3);
                            z = true;
                        }
                    }
                    boolean z2 = jbfVar.a(canvas2) || z;
                    canvas2.restore();
                    if (!z2) {
                        lbfVar.post(new dwe(lbfVar, (byte) 18));
                        break;
                    } else {
                        invalidateSelf();
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        switch (this.a) {
            case 4:
                return (int) (((ImageReceiver) this.b).getAlpha() * 255.0f);
            default:
                return super.getAlpha();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 2:
                return 0;
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 2:
                return 0;
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.a) {
            case 0:
            case 1:
            case 3:
                return -2;
            case 2:
            case 4:
                return 0;
            default:
                return -3;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        switch (this.a) {
            case 4:
                ((ImageReceiver) this.b).g0(nm.M(2.0f) + rect.left, nm.M(2.0f) + rect.top, vs8.C(2.0f, rect.left, rect.right - nm.M(2.0f)), vs8.C(2.0f, rect.top, rect.bottom - nm.M(2.0f)));
                break;
            default:
                super.onBoundsChange(rect);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        switch (this.a) {
            case 4:
                ((ImageReceiver) this.b).setAlpha(i / 255.0f);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(int i) {
    }

    private final void d(int i) {
    }

    private final void e(int i) {
    }

    private final void f(ColorFilter colorFilter) {
    }

    private final void g(ColorFilter colorFilter) {
    }

    private final void h(ColorFilter colorFilter) {
    }

    private final void i(ColorFilter colorFilter) {
    }

    private final void j(ColorFilter colorFilter) {
    }

    private final void k(ColorFilter colorFilter) {
    }

    public /* synthetic */ oc1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ oc1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public oc1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 1;
        this.c = chatActivityEnterView;
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(0);
    }
}
