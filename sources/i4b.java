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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i4b extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l4b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i4b(l4b l4bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = l4bVar;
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
        aw5 aw5Var;
        cla claVar;
        int i;
        int i2;
        Drawable drawable;
        j4b j4bVar;
        j4b j4bVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        l4b l4bVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = l4bVar.b;
                aw5 aw5Var2 = l4bVar.K;
                cla claVar2 = l4bVar.V;
                if (drawable2 != null && !l4bVar.N) {
                    Drawable newDrawable = l4bVar.getNewDrawable();
                    boolean newDrawableMotion = l4bVar.getNewDrawableMotion();
                    if (newDrawable != l4bVar.b && newDrawable != null) {
                        if (j6c.f1()) {
                            l4bVar.d = l4bVar.b;
                            l4bVar.e = l4bVar.c;
                        }
                        Drawable drawable3 = l4bVar.b;
                        if (drawable3 instanceof rt7) {
                            ((rt7) drawable3).r(null);
                        }
                        if (newDrawable instanceof rt7) {
                            rt7 rt7Var = (rt7) newDrawable;
                            rt7Var.t(l4bVar.P);
                            rt7Var.s(claVar2);
                            rt7Var.r(l4bVar.R);
                        }
                        Drawable drawable4 = l4bVar.b;
                        if ((drawable4 instanceof rt7) && l4bVar.d != drawable4) {
                            ((rt7) drawable4).s(null);
                        }
                        l4bVar.b = newDrawable;
                        if (l4bVar.S && (newDrawable instanceof eb2)) {
                            ((eb2) newDrawable).f(this);
                        }
                        if (l4bVar.S) {
                            Drawable drawable5 = l4bVar.b;
                            if (drawable5 instanceof rt7) {
                                ((rt7) drawable5).m();
                            }
                        }
                        l4bVar.c = newDrawableMotion;
                        l4bVar.T = 0.0f;
                        l4bVar.M(l4bVar.b);
                        l4bVar.F();
                    } else if (l4bVar.c != newDrawableMotion) {
                        l4bVar.c = newDrawableMotion;
                        l4bVar.F();
                    }
                    float f8 = 1.0f;
                    l4bVar.T = Utilities.i((cm.t / 200.0f) + l4bVar.T, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? l4bVar.d : l4bVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            aw5Var = aw5Var2;
                            claVar = claVar2;
                        } else {
                            if (i5 != 1 || l4bVar.d == null || aw5Var2 == null) {
                                drawable6.setAlpha(v18.d4);
                            } else {
                                drawable6.setAlpha((int) (l4bVar.T * 255.0f));
                            }
                            if (i5 == 0 ? l4bVar.e : l4bVar.c) {
                                f = l4bVar.H;
                                f3 = l4bVar.x;
                                f4 = l4bVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof rt7;
                            f5 = f7;
                            if (z2) {
                                rt7 rt7Var2 = (rt7) drawable6;
                                if (rt7Var2.t != null) {
                                    int currentActionBarHeight = l4bVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (l4bVar.I()) {
                                        f6 = 2.0f;
                                        if (l4bVar.s) {
                                            i3 = cm.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !l4bVar.P() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            int i7 = measuredHeight;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            aw5Var = aw5Var2;
                                            claVar = claVar2;
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i8 = (int) f3;
                                            int i9 = ((i7 - ceil2) / 2) + l4bVar.I + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - l4bVar.h);
                                            drawable6.setBounds(i8, i9, ceil + i8, ceil2 + i9);
                                            drawable6.draw(canvas);
                                            l4bVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                qt7 qt7Var = l4bVar.U;
                                                if (l4bVar.Q != null) {
                                                    Matrix matrix = rt7Var2.j0;
                                                    Bitmap bitmap = rt7Var2.t;
                                                    if (bitmap == null || rt7Var2.L == null || (list = rt7Var2.J) == null || (i4 = rt7Var2.K) < 0 || i4 >= list.size()) {
                                                        j4b j4bVar3 = l4bVar.Q;
                                                        j4bVar3.d = false;
                                                        j4bVar3.b();
                                                    } else {
                                                        Rect bounds = rt7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (rt7Var2.s < 0 && rt7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((sgd) rt7Var2.J.get(rt7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((sgd) rt7Var2.J.get(rt7Var2.K)).a;
                                                        float[] fArr = rt7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        qt7Var.a = fArr[0];
                                                        qt7Var.b = fArr[1];
                                                        qt7Var.c = rectF.width() * hypot;
                                                        qt7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        qt7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        qt7Var.f = f11 < f5;
                                                        j4b j4bVar4 = l4bVar.Q;
                                                        j4bVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(qt7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(qt7Var.d));
                                                        double radians = Math.toRadians(qt7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        l4b.N(j4bVar4, ((int) Math.ceil((qt7Var.d * abs2) + (qt7Var.c * abs))) + 2, ((int) Math.ceil((qt7Var.d * abs) + (qt7Var.c * abs2))) + 2);
                                                        i4b i4bVar = j4bVar4.a;
                                                        l4b.N(i4bVar, max3, max4);
                                                        i4bVar.setScaleX(qt7Var.c / max3);
                                                        i4bVar.setScaleY(((qt7Var.f ? -1 : 1) * qt7Var.d) / max4);
                                                        i4bVar.setRotation(qt7Var.e);
                                                        i4bVar.setTranslationX((r11 - max3) / f6);
                                                        i4bVar.setTranslationY((r6 - max4) / f6);
                                                        j4bVar4.b = qt7Var.a;
                                                        j4bVar4.c = qt7Var.b;
                                                        j4bVar4.a();
                                                        j4bVar4.d = true;
                                                        j4bVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!l4bVar.P()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    int i72 = measuredHeight;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    aw5Var = aw5Var2;
                                    claVar = claVar2;
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i82 = (int) f3;
                                    int i92 = ((i72 - ceil22) / 2) + l4bVar.I + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - l4bVar.h);
                                    drawable6.setBounds(i82, i92, ceil3 + i82, ceil22 + i92);
                                    drawable6.draw(canvas);
                                    l4bVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    aw5Var = aw5Var2;
                                    claVar = claVar2;
                                    if (i5 == 1 && (j4bVar2 = l4bVar.Q) != null) {
                                        j4bVar2.d = false;
                                        j4bVar2.b();
                                    }
                                    if (l4bVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - l4bVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, l4bVar.I, getMeasuredWidth(), l4bVar.I + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (l4bVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                aw5Var = aw5Var2;
                                claVar = claVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (l4bVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - l4bVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    l4bVar.G(canvas);
                                    if (l4bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (l4bVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - l4bVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, l4bVar.I, getMeasuredWidth(), getRootView().getMeasuredHeight() + l4bVar.I);
                                    drawable6.draw(canvas);
                                    l4bVar.G(canvas);
                                    if (l4bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (l4bVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - l4bVar.h);
                                    }
                                    if (drawable6 instanceof eb2) {
                                        eb2 eb2Var = (eb2) drawable6;
                                        eb2Var.b = this;
                                        rt7 rt7Var3 = eb2Var.f;
                                        if (rt7Var3 != null) {
                                            rt7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float b2 = ny6.b(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float b3 = ny6.b(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) b2, (int) (l4bVar.I + b3), (int) ((getMeasuredWidth() * f) + b2), (int) xv2.i(getRootView().getMeasuredHeight(), f, l4bVar.I, b3));
                                    drawable6.draw(canvas);
                                    l4bVar.G(canvas);
                                    if (l4bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / cm.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    l4bVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (l4bVar.H() ? a.getCurrentActionBarHeight() : 0) + ((l4bVar.I() && l4bVar.s) ? cm.m : 0);
                                    int measuredHeight3 = l4bVar.P() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i10 = ((measuredHeight3 - ceil5) / 2) + l4bVar.I + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - l4bVar.h);
                                    drawable6.setBounds(measuredWidth, i10, ceil4 + measuredWidth, ceil5 + i10);
                                    drawable6.draw(canvas);
                                    l4bVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (j4bVar = l4bVar.Q) != null) {
                                if (!z) {
                                    j4bVar.d = false;
                                    j4bVar.b();
                                }
                                l4bVar.Q.setAlpha((l4bVar.d == null || aw5Var == null) ? f2 : l4bVar.T);
                            }
                            if (i5 == 0 && (drawable = l4bVar.d) != null && l4bVar.T >= f2) {
                                if (l4bVar.S && (drawable instanceof eb2)) {
                                    ((eb2) drawable).g(l4bVar.P);
                                }
                                if (l4bVar.S) {
                                    Drawable drawable7 = l4bVar.d;
                                    if (drawable7 instanceof rt7) {
                                        ((rt7) drawable7).n();
                                    }
                                }
                                l4bVar.d = null;
                                l4bVar.e = false;
                                l4bVar.F();
                                l4bVar.P.invalidate();
                                cm.f3(claVar);
                            }
                        }
                        i5++;
                        aw5Var2 = aw5Var;
                        f8 = f2;
                        f7 = f5;
                        claVar2 = claVar;
                    }
                    if (l4bVar.T != f8) {
                        l4bVar.P.invalidate();
                        break;
                    }
                } else {
                    j4b j4bVar5 = l4bVar.Q;
                    if (j4bVar5 != null) {
                        j4bVar5.d = false;
                        j4bVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = l4bVar.b;
                if ((drawable8 instanceof rt7) && l4bVar.P != null) {
                    rt7 rt7Var4 = (rt7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = rt7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.h0(0.0f, 0.0f, width3, height3);
                        rt7Var4.L.g(canvas);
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
                j4b j4bVar = this.b.Q;
                if (j4bVar != null) {
                    j4bVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
