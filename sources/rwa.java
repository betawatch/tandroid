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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rwa extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uwa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rwa(uwa uwaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = uwaVar;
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
        lr5 lr5Var;
        qwa qwaVar;
        int i;
        int i2;
        Drawable drawable;
        swa swaVar;
        swa swaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        uwa uwaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = uwaVar.b;
                lr5 lr5Var2 = uwaVar.K;
                qwa qwaVar2 = uwaVar.V;
                if (drawable2 != null && !uwaVar.N) {
                    Drawable newDrawable = uwaVar.getNewDrawable();
                    boolean newDrawableMotion = uwaVar.getNewDrawableMotion();
                    if (newDrawable != uwaVar.b && newDrawable != null) {
                        if (yle.g1()) {
                            uwaVar.d = uwaVar.b;
                            uwaVar.e = uwaVar.c;
                        }
                        Drawable drawable3 = uwaVar.b;
                        if (drawable3 instanceof bp7) {
                            ((bp7) drawable3).r(null);
                        }
                        if (newDrawable instanceof bp7) {
                            bp7 bp7Var = (bp7) newDrawable;
                            bp7Var.t(uwaVar.P);
                            bp7Var.s(qwaVar2);
                            bp7Var.r(uwaVar.R);
                        }
                        Drawable drawable4 = uwaVar.b;
                        if ((drawable4 instanceof bp7) && uwaVar.d != drawable4) {
                            ((bp7) drawable4).s(null);
                        }
                        uwaVar.b = newDrawable;
                        if (uwaVar.S && (newDrawable instanceof w92)) {
                            ((w92) newDrawable).f(this);
                        }
                        if (uwaVar.S) {
                            Drawable drawable5 = uwaVar.b;
                            if (drawable5 instanceof bp7) {
                                ((bp7) drawable5).m();
                            }
                        }
                        uwaVar.c = newDrawableMotion;
                        uwaVar.T = 0.0f;
                        uwaVar.M(uwaVar.b);
                        uwaVar.F();
                    } else if (uwaVar.c != newDrawableMotion) {
                        uwaVar.c = newDrawableMotion;
                        uwaVar.F();
                    }
                    float f8 = 1.0f;
                    uwaVar.T = Utilities.i((nm.t / 200.0f) + uwaVar.T, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? uwaVar.d : uwaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            lr5Var = lr5Var2;
                            qwaVar = qwaVar2;
                        } else {
                            if (i5 != 1 || uwaVar.d == null || lr5Var2 == null) {
                                drawable6.setAlpha(ex7.d4);
                            } else {
                                drawable6.setAlpha((int) (uwaVar.T * 255.0f));
                            }
                            if (i5 == 0 ? uwaVar.e : uwaVar.c) {
                                f = uwaVar.H;
                                f3 = uwaVar.x;
                                f4 = uwaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof bp7;
                            f5 = f7;
                            if (z2) {
                                bp7 bp7Var2 = (bp7) drawable6;
                                if (bp7Var2.t != null) {
                                    int currentActionBarHeight = uwaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (uwaVar.I()) {
                                        f6 = 2.0f;
                                        if (uwaVar.s) {
                                            i3 = nm.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !uwaVar.P() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            int i7 = measuredHeight;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            lr5Var = lr5Var2;
                                            qwaVar = qwaVar2;
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i8 = (int) f3;
                                            int i9 = ((i7 - ceil2) / 2) + uwaVar.I + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - uwaVar.h);
                                            drawable6.setBounds(i8, i9, ceil + i8, ceil2 + i9);
                                            drawable6.draw(canvas);
                                            uwaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                ap7 ap7Var = uwaVar.U;
                                                if (uwaVar.Q != null) {
                                                    Matrix matrix = bp7Var2.j0;
                                                    Bitmap bitmap = bp7Var2.t;
                                                    if (bitmap == null || bp7Var2.L == null || (list = bp7Var2.J) == null || (i4 = bp7Var2.K) < 0 || i4 >= list.size()) {
                                                        swa swaVar3 = uwaVar.Q;
                                                        swaVar3.d = false;
                                                        swaVar3.b();
                                                    } else {
                                                        Rect bounds = bp7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (bp7Var2.s < 0 && bp7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((twf) bp7Var2.J.get(bp7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((twf) bp7Var2.J.get(bp7Var2.K)).a;
                                                        float[] fArr = bp7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        ap7Var.a = fArr[0];
                                                        ap7Var.b = fArr[1];
                                                        ap7Var.c = rectF.width() * hypot;
                                                        ap7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        ap7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        ap7Var.f = f11 < f5;
                                                        swa swaVar4 = uwaVar.Q;
                                                        swaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(ap7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(ap7Var.d));
                                                        double radians = Math.toRadians(ap7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        uwa.N(swaVar4, ((int) Math.ceil((ap7Var.d * abs2) + (ap7Var.c * abs))) + 2, ((int) Math.ceil((ap7Var.d * abs) + (ap7Var.c * abs2))) + 2);
                                                        rwa rwaVar = swaVar4.a;
                                                        uwa.N(rwaVar, max3, max4);
                                                        rwaVar.setScaleX(ap7Var.c / max3);
                                                        rwaVar.setScaleY(((ap7Var.f ? -1 : 1) * ap7Var.d) / max4);
                                                        rwaVar.setRotation(ap7Var.e);
                                                        rwaVar.setTranslationX((r11 - max3) / f6);
                                                        rwaVar.setTranslationY((r6 - max4) / f6);
                                                        swaVar4.b = ap7Var.a;
                                                        swaVar4.c = ap7Var.b;
                                                        swaVar4.a();
                                                        swaVar4.d = true;
                                                        swaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!uwaVar.P()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    int i72 = measuredHeight;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    lr5Var = lr5Var2;
                                    qwaVar = qwaVar2;
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i82 = (int) f3;
                                    int i92 = ((i72 - ceil22) / 2) + uwaVar.I + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - uwaVar.h);
                                    drawable6.setBounds(i82, i92, ceil3 + i82, ceil22 + i92);
                                    drawable6.draw(canvas);
                                    uwaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    lr5Var = lr5Var2;
                                    qwaVar = qwaVar2;
                                    if (i5 == 1 && (swaVar2 = uwaVar.Q) != null) {
                                        swaVar2.d = false;
                                        swaVar2.b();
                                    }
                                    if (uwaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - uwaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, uwaVar.I, getMeasuredWidth(), uwaVar.I + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (uwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                lr5Var = lr5Var2;
                                qwaVar = qwaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (uwaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - uwaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    uwaVar.G(canvas);
                                    if (uwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (uwaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - uwaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, uwaVar.I, getMeasuredWidth(), getRootView().getMeasuredHeight() + uwaVar.I);
                                    drawable6.draw(canvas);
                                    uwaVar.G(canvas);
                                    if (uwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (uwaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - uwaVar.h);
                                    }
                                    if (drawable6 instanceof w92) {
                                        w92 w92Var = (w92) drawable6;
                                        w92Var.b = this;
                                        bp7 bp7Var3 = w92Var.f;
                                        if (bp7Var3 != null) {
                                            bp7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float d = zt6.d(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float d2 = zt6.d(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) d, (int) (uwaVar.I + d2), (int) ((getMeasuredWidth() * f) + d), (int) eu2.i(getRootView().getMeasuredHeight(), f, uwaVar.I, d2));
                                    drawable6.draw(canvas);
                                    uwaVar.G(canvas);
                                    if (uwaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / nm.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    uwaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (uwaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((uwaVar.I() && uwaVar.s) ? nm.m : 0);
                                    int measuredHeight3 = uwaVar.P() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i10 = ((measuredHeight3 - ceil5) / 2) + uwaVar.I + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - uwaVar.h);
                                    drawable6.setBounds(measuredWidth, i10, ceil4 + measuredWidth, ceil5 + i10);
                                    drawable6.draw(canvas);
                                    uwaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (swaVar = uwaVar.Q) != null) {
                                if (!z) {
                                    swaVar.d = false;
                                    swaVar.b();
                                }
                                uwaVar.Q.setAlpha((uwaVar.d == null || lr5Var == null) ? f2 : uwaVar.T);
                            }
                            if (i5 == 0 && (drawable = uwaVar.d) != null && uwaVar.T >= f2) {
                                if (uwaVar.S && (drawable instanceof w92)) {
                                    ((w92) drawable).g(uwaVar.P);
                                }
                                if (uwaVar.S) {
                                    Drawable drawable7 = uwaVar.d;
                                    if (drawable7 instanceof bp7) {
                                        ((bp7) drawable7).n();
                                    }
                                }
                                uwaVar.d = null;
                                uwaVar.e = false;
                                uwaVar.F();
                                uwaVar.P.invalidate();
                                nm.h3(qwaVar);
                            }
                        }
                        i5++;
                        lr5Var2 = lr5Var;
                        f8 = f2;
                        f7 = f5;
                        qwaVar2 = qwaVar;
                    }
                    if (uwaVar.T != f8) {
                        uwaVar.P.invalidate();
                        break;
                    }
                } else {
                    swa swaVar5 = uwaVar.Q;
                    if (swaVar5 != null) {
                        swaVar5.d = false;
                        swaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = uwaVar.b;
                if ((drawable8 instanceof bp7) && uwaVar.P != null) {
                    bp7 bp7Var4 = (bp7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = bp7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.g0(0.0f, 0.0f, width3, height3);
                        bp7Var4.L.g(canvas);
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
                swa swaVar = this.b.Q;
                if (swaVar != null) {
                    swaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
