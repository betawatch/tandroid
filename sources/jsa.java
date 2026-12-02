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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jsa extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ psa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jsa(psa psaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = psaVar;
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
        ro5 ro5Var;
        isa isaVar;
        int i;
        int i2;
        Drawable drawable;
        lsa lsaVar;
        lsa lsaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        psa psaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = psaVar.b;
                ro5 ro5Var2 = psaVar.H;
                isa isaVar2 = psaVar.h0;
                if (drawable2 != null && !psaVar.K) {
                    Drawable newDrawable = psaVar.getNewDrawable();
                    boolean newDrawableMotion = psaVar.getNewDrawableMotion();
                    if (newDrawable != psaVar.b && newDrawable != null) {
                        if (xtb.f1()) {
                            psaVar.d = psaVar.b;
                            psaVar.e = psaVar.c;
                        }
                        Drawable drawable3 = psaVar.b;
                        if (drawable3 instanceof nl7) {
                            ((nl7) drawable3).q(null);
                        }
                        if (newDrawable instanceof nl7) {
                            nl7 nl7Var = (nl7) newDrawable;
                            nl7Var.s(psaVar.M);
                            nl7Var.r(isaVar2);
                            nl7Var.q(psaVar.O);
                        }
                        Drawable drawable4 = psaVar.b;
                        if ((drawable4 instanceof nl7) && psaVar.d != drawable4) {
                            ((nl7) drawable4).r(null);
                        }
                        psaVar.b = newDrawable;
                        if (psaVar.P && (newDrawable instanceof u92)) {
                            ((u92) newDrawable).f(this);
                        }
                        if (psaVar.P) {
                            Drawable drawable5 = psaVar.b;
                            if (drawable5 instanceof nl7) {
                                ((nl7) drawable5).l();
                            }
                        }
                        psaVar.c = newDrawableMotion;
                        psaVar.f0 = 0.0f;
                        psaVar.U(psaVar.b);
                        psaVar.G();
                    } else if (psaVar.c != newDrawableMotion) {
                        psaVar.c = newDrawableMotion;
                        psaVar.G();
                    }
                    float f8 = 1.0f;
                    psaVar.f0 = Utilities.i((ol.t / 200.0f) + psaVar.f0, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? psaVar.d : psaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            ro5Var = ro5Var2;
                            isaVar = isaVar2;
                        } else {
                            if (i5 != 1 || psaVar.d == null || ro5Var2 == null) {
                                drawable6.setAlpha(es7.d4);
                            } else {
                                drawable6.setAlpha((int) (psaVar.f0 * 255.0f));
                            }
                            if (i5 == 0 ? psaVar.e : psaVar.c) {
                                f = psaVar.E;
                                f3 = psaVar.x;
                                f4 = psaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof nl7;
                            f5 = f7;
                            if (z2) {
                                nl7 nl7Var2 = (nl7) drawable6;
                                if (nl7Var2.p != null) {
                                    int currentActionBarHeight = psaVar.P() ? a.getCurrentActionBarHeight() : 0;
                                    if (psaVar.Q()) {
                                        f6 = 2.0f;
                                        if (psaVar.s) {
                                            i3 = ol.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !psaVar.Y() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            ro5Var = ro5Var2;
                                            isaVar = isaVar2;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i7 = (int) f3;
                                            int i8 = ((measuredHeight - ceil2) / 2) + psaVar.F + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - psaVar.h);
                                            drawable6.setBounds(i7, i8, ceil + i7, ceil2 + i8);
                                            drawable6.draw(canvas);
                                            psaVar.H(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                ml7 ml7Var = psaVar.g0;
                                                if (psaVar.N != null) {
                                                    Matrix matrix = nl7Var2.b0;
                                                    Bitmap bitmap = nl7Var2.p;
                                                    if (bitmap == null || nl7Var2.H == null || (list = nl7Var2.F) == null || (i4 = nl7Var2.G) < 0 || i4 >= list.size()) {
                                                        lsa lsaVar3 = psaVar.N;
                                                        lsaVar3.d = false;
                                                        lsaVar3.b();
                                                    } else {
                                                        Rect bounds = nl7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (nl7Var2.o < 0 && nl7Var2.q && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((v1d) nl7Var2.F.get(nl7Var2.G)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((v1d) nl7Var2.F.get(nl7Var2.G)).a;
                                                        float[] fArr = nl7Var2.c0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        ml7Var.a = fArr[0];
                                                        ml7Var.b = fArr[1];
                                                        ml7Var.c = rectF.width() * hypot;
                                                        ml7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        ml7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        ml7Var.f = f11 < f5;
                                                        lsa lsaVar4 = psaVar.N;
                                                        lsaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(ml7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(ml7Var.d));
                                                        double radians = Math.toRadians(ml7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        psa.V(lsaVar4, ((int) Math.ceil((ml7Var.d * abs2) + (ml7Var.c * abs))) + 2, ((int) Math.ceil((ml7Var.d * abs) + (ml7Var.c * abs2))) + 2);
                                                        jsa jsaVar = lsaVar4.a;
                                                        psa.V(jsaVar, max3, max4);
                                                        jsaVar.setScaleX(ml7Var.c / max3);
                                                        jsaVar.setScaleY(((ml7Var.f ? -1 : 1) * ml7Var.d) / max4);
                                                        jsaVar.setRotation(ml7Var.e);
                                                        jsaVar.setTranslationX((r10 - max3) / f6);
                                                        jsaVar.setTranslationY((r6 - max4) / f6);
                                                        lsaVar4.b = ml7Var.a;
                                                        lsaVar4.c = ml7Var.b;
                                                        lsaVar4.a();
                                                        lsaVar4.d = true;
                                                        lsaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!psaVar.Y()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    ro5Var = ro5Var2;
                                    isaVar = isaVar2;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i72 = (int) f3;
                                    int i82 = ((measuredHeight - ceil22) / 2) + psaVar.F + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - psaVar.h);
                                    drawable6.setBounds(i72, i82, ceil3 + i72, ceil22 + i82);
                                    drawable6.draw(canvas);
                                    psaVar.H(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    isaVar = isaVar2;
                                    ro5Var = ro5Var2;
                                    if (i5 == 1 && (lsaVar2 = psaVar.N) != null) {
                                        lsaVar2.d = false;
                                        lsaVar2.b();
                                    }
                                    if (psaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - psaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, psaVar.F, getMeasuredWidth(), psaVar.F + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (psaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                ro5Var = ro5Var2;
                                isaVar = isaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (psaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - psaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    psaVar.H(canvas);
                                    if (psaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (psaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - psaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, psaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + psaVar.F);
                                    drawable6.draw(canvas);
                                    psaVar.H(canvas);
                                    if (psaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (psaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - psaVar.h);
                                    }
                                    if (drawable6 instanceof u92) {
                                        u92 u92Var = (u92) drawable6;
                                        u92Var.b = this;
                                        nl7 nl7Var3 = u92Var.f;
                                        if (nl7Var3 != null) {
                                            nl7Var3.s(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float d = ny6.d(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float d2 = ny6.d(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) d, (int) (psaVar.F + d2), (int) ((getMeasuredWidth() * f) + d), (int) wt2.i(getRootView().getMeasuredHeight(), f, psaVar.F, d2));
                                    drawable6.draw(canvas);
                                    psaVar.H(canvas);
                                    if (psaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / ol.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    psaVar.H(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (psaVar.P() ? a.getCurrentActionBarHeight() : 0) + ((psaVar.Q() && psaVar.s) ? ol.m : 0);
                                    int measuredHeight3 = psaVar.Y() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i9 = ((measuredHeight3 - ceil5) / 2) + psaVar.F + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - psaVar.h);
                                    drawable6.setBounds(measuredWidth, i9, ceil4 + measuredWidth, ceil5 + i9);
                                    drawable6.draw(canvas);
                                    psaVar.H(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (lsaVar = psaVar.N) != null) {
                                if (!z) {
                                    lsaVar.d = false;
                                    lsaVar.b();
                                }
                                psaVar.N.setAlpha((psaVar.d == null || ro5Var == null) ? f2 : psaVar.f0);
                            }
                            if (i5 == 0 && (drawable = psaVar.d) != null && psaVar.f0 >= f2) {
                                if (psaVar.P && (drawable instanceof u92)) {
                                    ((u92) drawable).g(psaVar.M);
                                }
                                if (psaVar.P) {
                                    Drawable drawable7 = psaVar.d;
                                    if (drawable7 instanceof nl7) {
                                        ((nl7) drawable7).m();
                                    }
                                }
                                psaVar.d = null;
                                psaVar.e = false;
                                psaVar.G();
                                psaVar.M.invalidate();
                                ol.d3(isaVar);
                            }
                        }
                        i5++;
                        ro5Var2 = ro5Var;
                        f8 = f2;
                        f7 = f5;
                        isaVar2 = isaVar;
                    }
                    if (psaVar.f0 != f8) {
                        psaVar.M.invalidate();
                        break;
                    }
                } else {
                    lsa lsaVar5 = psaVar.N;
                    if (lsaVar5 != null) {
                        lsaVar5.d = false;
                        lsaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = psaVar.b;
                if ((drawable8 instanceof nl7) && psaVar.M != null) {
                    nl7 nl7Var4 = (nl7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = nl7Var4.H;
                    if (imageReceiver != null) {
                        imageReceiver.i0(0.0f, 0.0f, width3, height3);
                        nl7Var4.H.h(canvas, null);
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
                lsa lsaVar = this.b.N;
                if (lsaVar != null) {
                    lsaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
