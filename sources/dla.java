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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dla extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gla b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dla(gla glaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = glaVar;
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
        hm5 hm5Var;
        j1a j1aVar;
        int i;
        int i2;
        Drawable drawable;
        ela elaVar;
        ela elaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        gla glaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = glaVar.b;
                hm5 hm5Var2 = glaVar.K;
                j1a j1aVar2 = glaVar.V;
                if (drawable2 != null && !glaVar.N) {
                    Drawable newDrawable = glaVar.getNewDrawable();
                    boolean newDrawableMotion = glaVar.getNewDrawableMotion();
                    if (newDrawable != glaVar.b && newDrawable != null) {
                        if (eve.g1()) {
                            glaVar.d = glaVar.b;
                            glaVar.e = glaVar.c;
                        }
                        Drawable drawable3 = glaVar.b;
                        if (drawable3 instanceof gi7) {
                            ((gi7) drawable3).r(null);
                        }
                        if (newDrawable instanceof gi7) {
                            gi7 gi7Var = (gi7) newDrawable;
                            gi7Var.t(glaVar.P);
                            gi7Var.s(j1aVar2);
                            gi7Var.r(glaVar.R);
                        }
                        Drawable drawable4 = glaVar.b;
                        if ((drawable4 instanceof gi7) && glaVar.d != drawable4) {
                            ((gi7) drawable4).s(null);
                        }
                        glaVar.b = newDrawable;
                        if (glaVar.S && (newDrawable instanceof y72)) {
                            ((y72) newDrawable).f(this);
                        }
                        if (glaVar.S) {
                            Drawable drawable5 = glaVar.b;
                            if (drawable5 instanceof gi7) {
                                ((gi7) drawable5).m();
                            }
                        }
                        glaVar.c = newDrawableMotion;
                        glaVar.T = 0.0f;
                        glaVar.M(glaVar.b);
                        glaVar.F();
                    } else if (glaVar.c != newDrawableMotion) {
                        glaVar.c = newDrawableMotion;
                        glaVar.F();
                    }
                    float f8 = 1.0f;
                    glaVar.T = Utilities.i((pm.t / 200.0f) + glaVar.T, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? glaVar.d : glaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            hm5Var = hm5Var2;
                            j1aVar = j1aVar2;
                        } else {
                            if (i5 != 1 || glaVar.d == null || hm5Var2 == null) {
                                drawable6.setAlpha(jq7.d4);
                            } else {
                                drawable6.setAlpha((int) (glaVar.T * 255.0f));
                            }
                            if (i5 == 0 ? glaVar.e : glaVar.c) {
                                f = glaVar.H;
                                f3 = glaVar.x;
                                f4 = glaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof gi7;
                            f5 = f7;
                            if (z2) {
                                gi7 gi7Var2 = (gi7) drawable6;
                                if (gi7Var2.t != null) {
                                    int currentActionBarHeight = glaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (glaVar.I()) {
                                        f6 = 2.0f;
                                        if (glaVar.s) {
                                            i3 = pm.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !glaVar.P() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            int i7 = measuredHeight;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            hm5Var = hm5Var2;
                                            j1aVar = j1aVar2;
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i8 = (int) f3;
                                            int i9 = ((i7 - ceil2) / 2) + glaVar.I + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - glaVar.h);
                                            drawable6.setBounds(i8, i9, ceil + i8, ceil2 + i9);
                                            drawable6.draw(canvas);
                                            glaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                fi7 fi7Var = glaVar.U;
                                                if (glaVar.Q != null) {
                                                    Matrix matrix = gi7Var2.j0;
                                                    Bitmap bitmap = gi7Var2.t;
                                                    if (bitmap == null || gi7Var2.L == null || (list = gi7Var2.J) == null || (i4 = gi7Var2.K) < 0 || i4 >= list.size()) {
                                                        ela elaVar3 = glaVar.Q;
                                                        elaVar3.d = false;
                                                        elaVar3.b();
                                                    } else {
                                                        Rect bounds = gi7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (gi7Var2.s < 0 && gi7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((k4g) gi7Var2.J.get(gi7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((k4g) gi7Var2.J.get(gi7Var2.K)).a;
                                                        float[] fArr = gi7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        fi7Var.a = fArr[0];
                                                        fi7Var.b = fArr[1];
                                                        fi7Var.c = rectF.width() * hypot;
                                                        fi7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        fi7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        fi7Var.f = f11 < f5;
                                                        ela elaVar4 = glaVar.Q;
                                                        elaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(fi7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(fi7Var.d));
                                                        double radians = Math.toRadians(fi7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        gla.N(elaVar4, ((int) Math.ceil((fi7Var.d * abs2) + (fi7Var.c * abs))) + 2, ((int) Math.ceil((fi7Var.d * abs) + (fi7Var.c * abs2))) + 2);
                                                        dla dlaVar = elaVar4.a;
                                                        gla.N(dlaVar, max3, max4);
                                                        dlaVar.setScaleX(fi7Var.c / max3);
                                                        dlaVar.setScaleY(((fi7Var.f ? -1 : 1) * fi7Var.d) / max4);
                                                        dlaVar.setRotation(fi7Var.e);
                                                        dlaVar.setTranslationX((r11 - max3) / f6);
                                                        dlaVar.setTranslationY((r6 - max4) / f6);
                                                        elaVar4.b = fi7Var.a;
                                                        elaVar4.c = fi7Var.b;
                                                        elaVar4.a();
                                                        elaVar4.d = true;
                                                        elaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!glaVar.P()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    int i72 = measuredHeight;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    hm5Var = hm5Var2;
                                    j1aVar = j1aVar2;
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i82 = (int) f3;
                                    int i92 = ((i72 - ceil22) / 2) + glaVar.I + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - glaVar.h);
                                    drawable6.setBounds(i82, i92, ceil3 + i82, ceil22 + i92);
                                    drawable6.draw(canvas);
                                    glaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    hm5Var = hm5Var2;
                                    j1aVar = j1aVar2;
                                    if (i5 == 1 && (elaVar2 = glaVar.Q) != null) {
                                        elaVar2.d = false;
                                        elaVar2.b();
                                    }
                                    if (glaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - glaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, glaVar.I, getMeasuredWidth(), glaVar.I + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (glaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                hm5Var = hm5Var2;
                                j1aVar = j1aVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (glaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - glaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    glaVar.G(canvas);
                                    if (glaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (glaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - glaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, glaVar.I, getMeasuredWidth(), getRootView().getMeasuredHeight() + glaVar.I);
                                    drawable6.draw(canvas);
                                    glaVar.G(canvas);
                                    if (glaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (glaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - glaVar.h);
                                    }
                                    if (drawable6 instanceof y72) {
                                        y72 y72Var = (y72) drawable6;
                                        y72Var.b = this;
                                        gi7 gi7Var3 = y72Var.f;
                                        if (gi7Var3 != null) {
                                            gi7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float f13 = tm6.f(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float f14 = tm6.f(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) f13, (int) (glaVar.I + f14), (int) ((getMeasuredWidth() * f) + f13), (int) sr2.i(getRootView().getMeasuredHeight(), f, glaVar.I, f14));
                                    drawable6.draw(canvas);
                                    glaVar.G(canvas);
                                    if (glaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f15 = 2.0f / pm.p;
                                    canvas.scale(f15, f15);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f15), (int) Math.ceil(getRootView().getMeasuredHeight() / f15));
                                    drawable6.draw(canvas);
                                    glaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (glaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((glaVar.I() && glaVar.s) ? pm.m : 0);
                                    int measuredHeight3 = glaVar.P() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i10 = ((measuredHeight3 - ceil5) / 2) + glaVar.I + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - glaVar.h);
                                    drawable6.setBounds(measuredWidth, i10, ceil4 + measuredWidth, ceil5 + i10);
                                    drawable6.draw(canvas);
                                    glaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (elaVar = glaVar.Q) != null) {
                                if (!z) {
                                    elaVar.d = false;
                                    elaVar.b();
                                }
                                glaVar.Q.setAlpha((glaVar.d == null || hm5Var == null) ? f2 : glaVar.T);
                            }
                            if (i5 == 0 && (drawable = glaVar.d) != null && glaVar.T >= f2) {
                                if (glaVar.S && (drawable instanceof y72)) {
                                    ((y72) drawable).g(glaVar.P);
                                }
                                if (glaVar.S) {
                                    Drawable drawable7 = glaVar.d;
                                    if (drawable7 instanceof gi7) {
                                        ((gi7) drawable7).n();
                                    }
                                }
                                glaVar.d = null;
                                glaVar.e = false;
                                glaVar.F();
                                glaVar.P.invalidate();
                                pm.h3(j1aVar);
                            }
                        }
                        i5++;
                        hm5Var2 = hm5Var;
                        f8 = f2;
                        f7 = f5;
                        j1aVar2 = j1aVar;
                    }
                    if (glaVar.T != f8) {
                        glaVar.P.invalidate();
                        break;
                    }
                } else {
                    ela elaVar5 = glaVar.Q;
                    if (elaVar5 != null) {
                        elaVar5.d = false;
                        elaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = glaVar.b;
                if ((drawable8 instanceof gi7) && glaVar.P != null) {
                    gi7 gi7Var4 = (gi7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = gi7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.g0(0.0f, 0.0f, width3, height3);
                        gi7Var4.L.g(canvas);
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
                ela elaVar = this.b.Q;
                if (elaVar != null) {
                    elaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
