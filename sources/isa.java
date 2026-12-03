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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class isa extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ osa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ isa(osa osaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = osaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                this.b.T();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01af  */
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
        qo5 qo5Var;
        hsa hsaVar;
        int i;
        int i2;
        Drawable drawable;
        ksa ksaVar;
        ksa ksaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        osa osaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = osaVar.b;
                qo5 qo5Var2 = osaVar.H;
                hsa hsaVar2 = osaVar.h0;
                if (drawable2 != null && !osaVar.K) {
                    Drawable newDrawable = osaVar.getNewDrawable();
                    boolean newDrawableMotion = osaVar.getNewDrawableMotion();
                    if (newDrawable != osaVar.b && newDrawable != null) {
                        if (wtb.f1()) {
                            osaVar.d = osaVar.b;
                            osaVar.e = osaVar.c;
                        }
                        Drawable drawable3 = osaVar.b;
                        if (drawable3 instanceof ml7) {
                            ((ml7) drawable3).q(null);
                        }
                        if (newDrawable instanceof ml7) {
                            ml7 ml7Var = (ml7) newDrawable;
                            ml7Var.s(osaVar.M);
                            ml7Var.r(hsaVar2);
                            ml7Var.q(osaVar.O);
                        }
                        Drawable drawable4 = osaVar.b;
                        if ((drawable4 instanceof ml7) && osaVar.d != drawable4) {
                            ((ml7) drawable4).r(null);
                        }
                        osaVar.b = newDrawable;
                        if (osaVar.P && (newDrawable instanceof u92)) {
                            ((u92) newDrawable).f(this);
                        }
                        if (osaVar.P) {
                            Drawable drawable5 = osaVar.b;
                            if (drawable5 instanceof ml7) {
                                ((ml7) drawable5).l();
                            }
                        }
                        osaVar.c = newDrawableMotion;
                        osaVar.f0 = 0.0f;
                        osaVar.U(osaVar.b);
                        osaVar.G();
                    } else if (osaVar.c != newDrawableMotion) {
                        osaVar.c = newDrawableMotion;
                        osaVar.G();
                    }
                    float f8 = 1.0f;
                    osaVar.f0 = Utilities.i((ol.t / 200.0f) + osaVar.f0, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? osaVar.d : osaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            qo5Var = qo5Var2;
                            hsaVar = hsaVar2;
                        } else {
                            if (i5 != 1 || osaVar.d == null || qo5Var2 == null) {
                                drawable6.setAlpha(ds7.d4);
                            } else {
                                drawable6.setAlpha((int) (osaVar.f0 * 255.0f));
                            }
                            if (i5 == 0 ? osaVar.e : osaVar.c) {
                                f = osaVar.E;
                                f3 = osaVar.x;
                                f4 = osaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof ml7;
                            f5 = f7;
                            if (z2) {
                                ml7 ml7Var2 = (ml7) drawable6;
                                if (ml7Var2.p != null) {
                                    int currentActionBarHeight = osaVar.P() ? a.getCurrentActionBarHeight() : 0;
                                    if (osaVar.Q()) {
                                        f6 = 2.0f;
                                        if (osaVar.s) {
                                            i3 = ol.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !osaVar.Y() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            qo5Var = qo5Var2;
                                            hsaVar = hsaVar2;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i7 = (int) f3;
                                            int i8 = ((measuredHeight - ceil2) / 2) + osaVar.F + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - osaVar.h);
                                            drawable6.setBounds(i7, i8, ceil + i7, ceil2 + i8);
                                            drawable6.draw(canvas);
                                            osaVar.H(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                ll7 ll7Var = osaVar.g0;
                                                if (osaVar.N != null) {
                                                    Matrix matrix = ml7Var2.b0;
                                                    Bitmap bitmap = ml7Var2.p;
                                                    if (bitmap == null || ml7Var2.H == null || (list = ml7Var2.F) == null || (i4 = ml7Var2.G) < 0 || i4 >= list.size()) {
                                                        ksa ksaVar3 = osaVar.N;
                                                        ksaVar3.d = false;
                                                        ksaVar3.b();
                                                    } else {
                                                        Rect bounds = ml7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (ml7Var2.o < 0 && ml7Var2.q && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((u1d) ml7Var2.F.get(ml7Var2.G)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((u1d) ml7Var2.F.get(ml7Var2.G)).a;
                                                        float[] fArr = ml7Var2.c0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        ll7Var.a = fArr[0];
                                                        ll7Var.b = fArr[1];
                                                        ll7Var.c = rectF.width() * hypot;
                                                        ll7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        ll7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        ll7Var.f = f11 < f5;
                                                        ksa ksaVar4 = osaVar.N;
                                                        ksaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(ll7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(ll7Var.d));
                                                        double radians = Math.toRadians(ll7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        osa.V(ksaVar4, ((int) Math.ceil((ll7Var.d * abs2) + (ll7Var.c * abs))) + 2, ((int) Math.ceil((ll7Var.d * abs) + (ll7Var.c * abs2))) + 2);
                                                        isa isaVar = ksaVar4.a;
                                                        osa.V(isaVar, max3, max4);
                                                        isaVar.setScaleX(ll7Var.c / max3);
                                                        isaVar.setScaleY(((ll7Var.f ? -1 : 1) * ll7Var.d) / max4);
                                                        isaVar.setRotation(ll7Var.e);
                                                        isaVar.setTranslationX((r10 - max3) / f6);
                                                        isaVar.setTranslationY((r6 - max4) / f6);
                                                        ksaVar4.b = ll7Var.a;
                                                        ksaVar4.c = ll7Var.b;
                                                        ksaVar4.a();
                                                        ksaVar4.d = true;
                                                        ksaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!osaVar.Y()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    qo5Var = qo5Var2;
                                    hsaVar = hsaVar2;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i72 = (int) f3;
                                    int i82 = ((measuredHeight - ceil22) / 2) + osaVar.F + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - osaVar.h);
                                    drawable6.setBounds(i72, i82, ceil3 + i72, ceil22 + i82);
                                    drawable6.draw(canvas);
                                    osaVar.H(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    hsaVar = hsaVar2;
                                    qo5Var = qo5Var2;
                                    if (i5 == 1 && (ksaVar2 = osaVar.N) != null) {
                                        ksaVar2.d = false;
                                        ksaVar2.b();
                                    }
                                    if (osaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - osaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, osaVar.F, getMeasuredWidth(), osaVar.F + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (osaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                qo5Var = qo5Var2;
                                hsaVar = hsaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (osaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - osaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    osaVar.H(canvas);
                                    if (osaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (osaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - osaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, osaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + osaVar.F);
                                    drawable6.draw(canvas);
                                    osaVar.H(canvas);
                                    if (osaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (osaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - osaVar.h);
                                    }
                                    if (drawable6 instanceof u92) {
                                        u92 u92Var = (u92) drawable6;
                                        u92Var.b = this;
                                        ml7 ml7Var3 = u92Var.f;
                                        if (ml7Var3 != null) {
                                            ml7Var3.s(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float d = my6.d(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float d2 = my6.d(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) d, (int) (osaVar.F + d2), (int) ((getMeasuredWidth() * f) + d), (int) wt2.i(getRootView().getMeasuredHeight(), f, osaVar.F, d2));
                                    drawable6.draw(canvas);
                                    osaVar.H(canvas);
                                    if (osaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / ol.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    osaVar.H(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (osaVar.P() ? a.getCurrentActionBarHeight() : 0) + ((osaVar.Q() && osaVar.s) ? ol.m : 0);
                                    int measuredHeight3 = osaVar.Y() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i9 = ((measuredHeight3 - ceil5) / 2) + osaVar.F + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - osaVar.h);
                                    drawable6.setBounds(measuredWidth, i9, ceil4 + measuredWidth, ceil5 + i9);
                                    drawable6.draw(canvas);
                                    osaVar.H(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (ksaVar = osaVar.N) != null) {
                                if (!z) {
                                    ksaVar.d = false;
                                    ksaVar.b();
                                }
                                osaVar.N.setAlpha((osaVar.d == null || qo5Var == null) ? f2 : osaVar.f0);
                            }
                            if (i5 == 0 && (drawable = osaVar.d) != null && osaVar.f0 >= f2) {
                                if (osaVar.P && (drawable instanceof u92)) {
                                    ((u92) drawable).g(osaVar.M);
                                }
                                if (osaVar.P) {
                                    Drawable drawable7 = osaVar.d;
                                    if (drawable7 instanceof ml7) {
                                        ((ml7) drawable7).m();
                                    }
                                }
                                osaVar.d = null;
                                osaVar.e = false;
                                osaVar.G();
                                osaVar.M.invalidate();
                                ol.d3(hsaVar);
                            }
                        }
                        i5++;
                        qo5Var2 = qo5Var;
                        f8 = f2;
                        f7 = f5;
                        hsaVar2 = hsaVar;
                    }
                    if (osaVar.f0 != f8) {
                        osaVar.M.invalidate();
                        break;
                    }
                } else {
                    ksa ksaVar5 = osaVar.N;
                    if (ksaVar5 != null) {
                        ksaVar5.d = false;
                        ksaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = osaVar.b;
                if ((drawable8 instanceof ml7) && osaVar.M != null) {
                    ml7 ml7Var4 = (ml7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = ml7Var4.H;
                    if (imageReceiver != null) {
                        imageReceiver.i0(0.0f, 0.0f, width3, height3);
                        ml7Var4.H.h(canvas, null);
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
                ksa ksaVar = this.b.N;
                if (ksaVar != null) {
                    ksaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
