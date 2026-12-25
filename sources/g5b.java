// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g5b extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j5b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g5b(j5b j5bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = j5bVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                this.b.L();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        dx5 dx5Var;
        kia kiaVar;
        int i;
        int i2;
        Drawable drawable;
        h5b h5bVar;
        h5b h5bVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        j5b j5bVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = j5bVar.b;
                dx5 dx5Var2 = j5bVar.K;
                kia kiaVar2 = j5bVar.V;
                if (drawable2 != null && !j5bVar.N) {
                    Drawable newDrawable = j5bVar.getNewDrawable();
                    boolean newDrawableMotion = j5bVar.getNewDrawableMotion();
                    if (newDrawable != j5bVar.b && newDrawable != null) {
                        if (d7c.g1()) {
                            j5bVar.d = j5bVar.b;
                            j5bVar.e = j5bVar.c;
                        }
                        Drawable drawable3 = j5bVar.b;
                        if (drawable3 instanceof pu7) {
                            ((pu7) drawable3).r(null);
                        }
                        if (newDrawable instanceof pu7) {
                            pu7 pu7Var = (pu7) newDrawable;
                            pu7Var.t(j5bVar.P);
                            pu7Var.s(kiaVar2);
                            pu7Var.r(j5bVar.R);
                        }
                        Drawable drawable4 = j5bVar.b;
                        if ((drawable4 instanceof pu7) && j5bVar.d != drawable4) {
                            ((pu7) drawable4).s(null);
                        }
                        j5bVar.b = newDrawable;
                        if (j5bVar.S && (newDrawable instanceof dc2)) {
                            ((dc2) newDrawable).f(this);
                        }
                        if (j5bVar.S) {
                            Drawable drawable5 = j5bVar.b;
                            if (drawable5 instanceof pu7) {
                                ((pu7) drawable5).m();
                            }
                        }
                        j5bVar.c = newDrawableMotion;
                        j5bVar.T = 0.0f;
                        j5bVar.M(j5bVar.b);
                        j5bVar.F();
                    } else if (j5bVar.c != newDrawableMotion) {
                        j5bVar.c = newDrawableMotion;
                        j5bVar.F();
                    }
                    float f8 = 1.0f;
                    j5bVar.T = Utilities.i((cn.t / 200.0f) + j5bVar.T, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? j5bVar.d : j5bVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            dx5Var = dx5Var2;
                            kiaVar = kiaVar2;
                        } else {
                            if (i5 != 1 || j5bVar.d == null || dx5Var2 == null) {
                                drawable6.setAlpha(v28.d4);
                            } else {
                                drawable6.setAlpha((int) (j5bVar.T * 255.0f));
                            }
                            if (i5 == 0 ? j5bVar.e : j5bVar.c) {
                                f = j5bVar.H;
                                f3 = j5bVar.x;
                                f4 = j5bVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof pu7;
                            f5 = f7;
                            if (z2) {
                                pu7 pu7Var2 = (pu7) drawable6;
                                if (pu7Var2.t != null) {
                                    int currentActionBarHeight = j5bVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (j5bVar.I()) {
                                        f6 = 2.0f;
                                        if (j5bVar.s) {
                                            i3 = cn.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !j5bVar.P() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            int i7 = measuredHeight;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            dx5Var = dx5Var2;
                                            kiaVar = kiaVar2;
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i8 = (int) f3;
                                            int i9 = ((i7 - ceil2) / 2) + j5bVar.I + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - j5bVar.h);
                                            drawable6.setBounds(i8, i9, ceil + i8, ceil2 + i9);
                                            drawable6.draw(canvas);
                                            j5bVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                ou7 ou7Var = j5bVar.U;
                                                if (j5bVar.Q != null) {
                                                    Matrix matrix = pu7Var2.j0;
                                                    Bitmap bitmap = pu7Var2.t;
                                                    if (bitmap == null || pu7Var2.L == null || (list = pu7Var2.J) == null || (i4 = pu7Var2.K) < 0 || i4 >= list.size()) {
                                                        h5b h5bVar3 = j5bVar.Q;
                                                        h5bVar3.d = false;
                                                        h5bVar3.b();
                                                    } else {
                                                        Rect bounds = pu7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (pu7Var2.s < 0 && pu7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((xhd) pu7Var2.J.get(pu7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((xhd) pu7Var2.J.get(pu7Var2.K)).a;
                                                        float[] fArr = pu7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        ou7Var.a = fArr[0];
                                                        ou7Var.b = fArr[1];
                                                        ou7Var.c = rectF.width() * hypot;
                                                        ou7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        ou7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        ou7Var.f = f11 < f5;
                                                        h5b h5bVar4 = j5bVar.Q;
                                                        h5bVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(ou7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(ou7Var.d));
                                                        double radians = Math.toRadians(ou7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        j5b.N(h5bVar4, ((int) Math.ceil((ou7Var.d * abs2) + (ou7Var.c * abs))) + 2, ((int) Math.ceil((ou7Var.d * abs) + (ou7Var.c * abs2))) + 2);
                                                        g5b g5bVar = h5bVar4.a;
                                                        j5b.N(g5bVar, max3, max4);
                                                        g5bVar.setScaleX(ou7Var.c / max3);
                                                        g5bVar.setScaleY(((ou7Var.f ? -1 : 1) * ou7Var.d) / max4);
                                                        g5bVar.setRotation(ou7Var.e);
                                                        g5bVar.setTranslationX((r11 - max3) / f6);
                                                        g5bVar.setTranslationY((r6 - max4) / f6);
                                                        h5bVar4.b = ou7Var.a;
                                                        h5bVar4.c = ou7Var.b;
                                                        h5bVar4.a();
                                                        h5bVar4.d = true;
                                                        h5bVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!j5bVar.P()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    int i72 = measuredHeight;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    dx5Var = dx5Var2;
                                    kiaVar = kiaVar2;
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i82 = (int) f3;
                                    int i92 = ((i72 - ceil22) / 2) + j5bVar.I + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - j5bVar.h);
                                    drawable6.setBounds(i82, i92, ceil3 + i82, ceil22 + i92);
                                    drawable6.draw(canvas);
                                    j5bVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    dx5Var = dx5Var2;
                                    kiaVar = kiaVar2;
                                    if (i5 == 1 && (h5bVar2 = j5bVar.Q) != null) {
                                        h5bVar2.d = false;
                                        h5bVar2.b();
                                    }
                                    if (j5bVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - j5bVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, j5bVar.I, getMeasuredWidth(), j5bVar.I + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (j5bVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                dx5Var = dx5Var2;
                                kiaVar = kiaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (j5bVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - j5bVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    j5bVar.G(canvas);
                                    if (j5bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (j5bVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - j5bVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, j5bVar.I, getMeasuredWidth(), getRootView().getMeasuredHeight() + j5bVar.I);
                                    drawable6.draw(canvas);
                                    j5bVar.G(canvas);
                                    if (j5bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (j5bVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - j5bVar.h);
                                    }
                                    if (drawable6 instanceof dc2) {
                                        dc2 dc2Var = (dc2) drawable6;
                                        dc2Var.b = this;
                                        pu7 pu7Var3 = dc2Var.f;
                                        if (pu7Var3 != null) {
                                            pu7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float c = jz6.c(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float c2 = jz6.c(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) c, (int) (j5bVar.I + c2), (int) ((getMeasuredWidth() * f) + c), (int) yw2.i(getRootView().getMeasuredHeight(), f, j5bVar.I, c2));
                                    drawable6.draw(canvas);
                                    j5bVar.G(canvas);
                                    if (j5bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / cn.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    j5bVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (j5bVar.H() ? a.getCurrentActionBarHeight() : 0) + ((j5bVar.I() && j5bVar.s) ? cn.m : 0);
                                    int measuredHeight3 = j5bVar.P() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i10 = ((measuredHeight3 - ceil5) / 2) + j5bVar.I + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - j5bVar.h);
                                    drawable6.setBounds(measuredWidth, i10, ceil4 + measuredWidth, ceil5 + i10);
                                    drawable6.draw(canvas);
                                    j5bVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (h5bVar = j5bVar.Q) != null) {
                                if (!z) {
                                    h5bVar.d = false;
                                    h5bVar.b();
                                }
                                j5bVar.Q.setAlpha((j5bVar.d == null || dx5Var == null) ? f2 : j5bVar.T);
                            }
                            if (i5 == 0 && (drawable = j5bVar.d) != null && j5bVar.T >= f2) {
                                if (j5bVar.S && (drawable instanceof dc2)) {
                                    ((dc2) drawable).g(j5bVar.P);
                                }
                                if (j5bVar.S) {
                                    Drawable drawable7 = j5bVar.d;
                                    if (drawable7 instanceof pu7) {
                                        ((pu7) drawable7).n();
                                    }
                                }
                                j5bVar.d = null;
                                j5bVar.e = false;
                                j5bVar.F();
                                j5bVar.P.invalidate();
                                cn.g3(kiaVar);
                            }
                        }
                        i5++;
                        dx5Var2 = dx5Var;
                        f8 = f2;
                        f7 = f5;
                        kiaVar2 = kiaVar;
                    }
                    if (j5bVar.T != f8) {
                        j5bVar.P.invalidate();
                        break;
                    }
                } else {
                    h5b h5bVar5 = j5bVar.Q;
                    if (h5bVar5 != null) {
                        h5bVar5.d = false;
                        h5bVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = j5bVar.b;
                if ((drawable8 instanceof pu7) && j5bVar.P != null) {
                    pu7 pu7Var4 = (pu7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = pu7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.h0(0.0f, 0.0f, width3, height3);
                        pu7Var4.L.g(canvas);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                h5b h5bVar = this.b.Q;
                if (h5bVar != null) {
                    h5bVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
