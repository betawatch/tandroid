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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f6b extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i6b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f6b(i6b i6bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = i6bVar;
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
        hx5 hx5Var;
        fka fkaVar;
        int i;
        int i2;
        Drawable drawable;
        g6b g6bVar;
        g6b g6bVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        i6b i6bVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = i6bVar.b;
                hx5 hx5Var2 = i6bVar.K;
                fka fkaVar2 = i6bVar.V;
                if (drawable2 != null && !i6bVar.N) {
                    Drawable newDrawable = i6bVar.getNewDrawable();
                    boolean newDrawableMotion = i6bVar.getNewDrawableMotion();
                    if (newDrawable != i6bVar.b && newDrawable != null) {
                        if (l8c.g1()) {
                            i6bVar.d = i6bVar.b;
                            i6bVar.e = i6bVar.c;
                        }
                        Drawable drawable3 = i6bVar.b;
                        if (drawable3 instanceof dv7) {
                            ((dv7) drawable3).r(null);
                        }
                        if (newDrawable instanceof dv7) {
                            dv7 dv7Var = (dv7) newDrawable;
                            dv7Var.t(i6bVar.P);
                            dv7Var.s(fkaVar2);
                            dv7Var.r(i6bVar.R);
                        }
                        Drawable drawable4 = i6bVar.b;
                        if ((drawable4 instanceof dv7) && i6bVar.d != drawable4) {
                            ((dv7) drawable4).s(null);
                        }
                        i6bVar.b = newDrawable;
                        if (i6bVar.S && (newDrawable instanceof fc2)) {
                            ((fc2) newDrawable).f(this);
                        }
                        if (i6bVar.S) {
                            Drawable drawable5 = i6bVar.b;
                            if (drawable5 instanceof dv7) {
                                ((dv7) drawable5).m();
                            }
                        }
                        i6bVar.c = newDrawableMotion;
                        i6bVar.T = 0.0f;
                        i6bVar.M(i6bVar.b);
                        i6bVar.F();
                    } else if (i6bVar.c != newDrawableMotion) {
                        i6bVar.c = newDrawableMotion;
                        i6bVar.F();
                    }
                    float f8 = 1.0f;
                    i6bVar.T = Utilities.i((cn.t / 200.0f) + i6bVar.T, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? i6bVar.d : i6bVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            hx5Var = hx5Var2;
                            fkaVar = fkaVar2;
                        } else {
                            if (i5 != 1 || i6bVar.d == null || hx5Var2 == null) {
                                drawable6.setAlpha(j38.d4);
                            } else {
                                drawable6.setAlpha((int) (i6bVar.T * 255.0f));
                            }
                            if (i5 == 0 ? i6bVar.e : i6bVar.c) {
                                f = i6bVar.H;
                                f3 = i6bVar.x;
                                f4 = i6bVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof dv7;
                            f5 = f7;
                            if (z2) {
                                dv7 dv7Var2 = (dv7) drawable6;
                                if (dv7Var2.t != null) {
                                    int currentActionBarHeight = i6bVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (i6bVar.I()) {
                                        f6 = 2.0f;
                                        if (i6bVar.s) {
                                            i3 = cn.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !i6bVar.P() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            int i7 = measuredHeight;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            hx5Var = hx5Var2;
                                            fkaVar = fkaVar2;
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i8 = (int) f3;
                                            int i9 = ((i7 - ceil2) / 2) + i6bVar.I + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - i6bVar.h);
                                            drawable6.setBounds(i8, i9, ceil + i8, ceil2 + i9);
                                            drawable6.draw(canvas);
                                            i6bVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                cv7 cv7Var = i6bVar.U;
                                                if (i6bVar.Q != null) {
                                                    Matrix matrix = dv7Var2.j0;
                                                    Bitmap bitmap = dv7Var2.t;
                                                    if (bitmap == null || dv7Var2.L == null || (list = dv7Var2.J) == null || (i4 = dv7Var2.K) < 0 || i4 >= list.size()) {
                                                        g6b g6bVar3 = i6bVar.Q;
                                                        g6bVar3.d = false;
                                                        g6bVar3.b();
                                                    } else {
                                                        Rect bounds = dv7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (dv7Var2.s < 0 && dv7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((hjd) dv7Var2.J.get(dv7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((hjd) dv7Var2.J.get(dv7Var2.K)).a;
                                                        float[] fArr = dv7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        cv7Var.a = fArr[0];
                                                        cv7Var.b = fArr[1];
                                                        cv7Var.c = rectF.width() * hypot;
                                                        cv7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        cv7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        cv7Var.f = f11 < f5;
                                                        g6b g6bVar4 = i6bVar.Q;
                                                        g6bVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(cv7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(cv7Var.d));
                                                        double radians = Math.toRadians(cv7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        i6b.N(g6bVar4, ((int) Math.ceil((cv7Var.d * abs2) + (cv7Var.c * abs))) + 2, ((int) Math.ceil((cv7Var.d * abs) + (cv7Var.c * abs2))) + 2);
                                                        f6b f6bVar = g6bVar4.a;
                                                        i6b.N(f6bVar, max3, max4);
                                                        f6bVar.setScaleX(cv7Var.c / max3);
                                                        f6bVar.setScaleY(((cv7Var.f ? -1 : 1) * cv7Var.d) / max4);
                                                        f6bVar.setRotation(cv7Var.e);
                                                        f6bVar.setTranslationX((r11 - max3) / f6);
                                                        f6bVar.setTranslationY((r6 - max4) / f6);
                                                        g6bVar4.b = cv7Var.a;
                                                        g6bVar4.c = cv7Var.b;
                                                        g6bVar4.a();
                                                        g6bVar4.d = true;
                                                        g6bVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!i6bVar.P()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    int i72 = measuredHeight;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    hx5Var = hx5Var2;
                                    fkaVar = fkaVar2;
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i82 = (int) f3;
                                    int i92 = ((i72 - ceil22) / 2) + i6bVar.I + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - i6bVar.h);
                                    drawable6.setBounds(i82, i92, ceil3 + i82, ceil22 + i92);
                                    drawable6.draw(canvas);
                                    i6bVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    hx5Var = hx5Var2;
                                    fkaVar = fkaVar2;
                                    if (i5 == 1 && (g6bVar2 = i6bVar.Q) != null) {
                                        g6bVar2.d = false;
                                        g6bVar2.b();
                                    }
                                    if (i6bVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - i6bVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, i6bVar.I, getMeasuredWidth(), i6bVar.I + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (i6bVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                hx5Var = hx5Var2;
                                fkaVar = fkaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (i6bVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - i6bVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    i6bVar.G(canvas);
                                    if (i6bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (i6bVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - i6bVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, i6bVar.I, getMeasuredWidth(), getRootView().getMeasuredHeight() + i6bVar.I);
                                    drawable6.draw(canvas);
                                    i6bVar.G(canvas);
                                    if (i6bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (i6bVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - i6bVar.h);
                                    }
                                    if (drawable6 instanceof fc2) {
                                        fc2 fc2Var = (fc2) drawable6;
                                        fc2Var.b = this;
                                        dv7 dv7Var3 = fc2Var.f;
                                        if (dv7Var3 != null) {
                                            dv7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float b2 = yz6.b(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float b3 = yz6.b(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) b2, (int) (i6bVar.I + b3), (int) ((getMeasuredWidth() * f) + b2), (int) ax2.i(getRootView().getMeasuredHeight(), f, i6bVar.I, b3));
                                    drawable6.draw(canvas);
                                    i6bVar.G(canvas);
                                    if (i6bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / cn.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    i6bVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (i6bVar.H() ? a.getCurrentActionBarHeight() : 0) + ((i6bVar.I() && i6bVar.s) ? cn.m : 0);
                                    int measuredHeight3 = i6bVar.P() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i10 = ((measuredHeight3 - ceil5) / 2) + i6bVar.I + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - i6bVar.h);
                                    drawable6.setBounds(measuredWidth, i10, ceil4 + measuredWidth, ceil5 + i10);
                                    drawable6.draw(canvas);
                                    i6bVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (g6bVar = i6bVar.Q) != null) {
                                if (!z) {
                                    g6bVar.d = false;
                                    g6bVar.b();
                                }
                                i6bVar.Q.setAlpha((i6bVar.d == null || hx5Var == null) ? f2 : i6bVar.T);
                            }
                            if (i5 == 0 && (drawable = i6bVar.d) != null && i6bVar.T >= f2) {
                                if (i6bVar.S && (drawable instanceof fc2)) {
                                    ((fc2) drawable).g(i6bVar.P);
                                }
                                if (i6bVar.S) {
                                    Drawable drawable7 = i6bVar.d;
                                    if (drawable7 instanceof dv7) {
                                        ((dv7) drawable7).n();
                                    }
                                }
                                i6bVar.d = null;
                                i6bVar.e = false;
                                i6bVar.F();
                                i6bVar.P.invalidate();
                                cn.g3(fkaVar);
                            }
                        }
                        i5++;
                        hx5Var2 = hx5Var;
                        f8 = f2;
                        f7 = f5;
                        fkaVar2 = fkaVar;
                    }
                    if (i6bVar.T != f8) {
                        i6bVar.P.invalidate();
                        break;
                    }
                } else {
                    g6b g6bVar5 = i6bVar.Q;
                    if (g6bVar5 != null) {
                        g6bVar5.d = false;
                        g6bVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = i6bVar.b;
                if ((drawable8 instanceof dv7) && i6bVar.P != null) {
                    dv7 dv7Var4 = (dv7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = dv7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.h0(0.0f, 0.0f, width3, height3);
                        dv7Var4.L.g(canvas);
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
                g6b g6bVar = this.b.Q;
                if (g6bVar != null) {
                    g6bVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
