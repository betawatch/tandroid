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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lya extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oya b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lya(oya oyaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = oyaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                this.b.M();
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
        tr5 tr5Var;
        jha jhaVar;
        int i;
        int i2;
        Drawable drawable;
        mya myaVar;
        mya myaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        oya oyaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = oyaVar.b;
                tr5 tr5Var2 = oyaVar.H;
                jha jhaVar2 = oyaVar.S;
                if (drawable2 != null && !oyaVar.K) {
                    Drawable newDrawable = oyaVar.getNewDrawable();
                    boolean newDrawableMotion = oyaVar.getNewDrawableMotion();
                    if (newDrawable != oyaVar.b && newDrawable != null) {
                        if (p0c.f1()) {
                            oyaVar.d = oyaVar.b;
                            oyaVar.e = oyaVar.c;
                        }
                        Drawable drawable3 = oyaVar.b;
                        if (drawable3 instanceof cp7) {
                            ((cp7) drawable3).r(null);
                        }
                        if (newDrawable instanceof cp7) {
                            cp7 cp7Var = (cp7) newDrawable;
                            cp7Var.t(oyaVar.M);
                            cp7Var.s(jhaVar2);
                            cp7Var.r(oyaVar.O);
                        }
                        Drawable drawable4 = oyaVar.b;
                        if ((drawable4 instanceof cp7) && oyaVar.d != drawable4) {
                            ((cp7) drawable4).s(null);
                        }
                        oyaVar.b = newDrawable;
                        if (oyaVar.P && (newDrawable instanceof aa2)) {
                            ((aa2) newDrawable).f(this);
                        }
                        if (oyaVar.P) {
                            Drawable drawable5 = oyaVar.b;
                            if (drawable5 instanceof cp7) {
                                ((cp7) drawable5).m();
                            }
                        }
                        oyaVar.c = newDrawableMotion;
                        oyaVar.Q = 0.0f;
                        oyaVar.N(oyaVar.b);
                        oyaVar.F();
                    } else if (oyaVar.c != newDrawableMotion) {
                        oyaVar.c = newDrawableMotion;
                        oyaVar.F();
                    }
                    float f8 = 1.0f;
                    oyaVar.Q = Utilities.i((bm.t / 200.0f) + oyaVar.Q, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? oyaVar.d : oyaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            tr5Var = tr5Var2;
                            jhaVar = jhaVar2;
                        } else {
                            if (i5 != 1 || oyaVar.d == null || tr5Var2 == null) {
                                drawable6.setAlpha(xw7.d4);
                            } else {
                                drawable6.setAlpha((int) (oyaVar.Q * 255.0f));
                            }
                            if (i5 == 0 ? oyaVar.e : oyaVar.c) {
                                f = oyaVar.E;
                                f3 = oyaVar.x;
                                f4 = oyaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof cp7;
                            f5 = f7;
                            if (z2) {
                                cp7 cp7Var2 = (cp7) drawable6;
                                if (cp7Var2.t != null) {
                                    int currentActionBarHeight = oyaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (oyaVar.I()) {
                                        f6 = 2.0f;
                                        if (oyaVar.s) {
                                            i3 = bm.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !oyaVar.Q() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            int i7 = measuredHeight;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            tr5Var = tr5Var2;
                                            jhaVar = jhaVar2;
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i8 = (int) f3;
                                            int i9 = ((i7 - ceil2) / 2) + oyaVar.F + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - oyaVar.h);
                                            drawable6.setBounds(i8, i9, ceil + i8, ceil2 + i9);
                                            drawable6.draw(canvas);
                                            oyaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                bp7 bp7Var = oyaVar.R;
                                                if (oyaVar.N != null) {
                                                    Matrix matrix = cp7Var2.j0;
                                                    Bitmap bitmap = cp7Var2.t;
                                                    if (bitmap == null || cp7Var2.L == null || (list = cp7Var2.J) == null || (i4 = cp7Var2.K) < 0 || i4 >= list.size()) {
                                                        mya myaVar3 = oyaVar.N;
                                                        myaVar3.d = false;
                                                        myaVar3.b();
                                                    } else {
                                                        Rect bounds = cp7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (cp7Var2.s < 0 && cp7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((r9d) cp7Var2.J.get(cp7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((r9d) cp7Var2.J.get(cp7Var2.K)).a;
                                                        float[] fArr = cp7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        bp7Var.a = fArr[0];
                                                        bp7Var.b = fArr[1];
                                                        bp7Var.c = rectF.width() * hypot;
                                                        bp7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        bp7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        bp7Var.f = f11 < f5;
                                                        mya myaVar4 = oyaVar.N;
                                                        myaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(bp7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(bp7Var.d));
                                                        double radians = Math.toRadians(bp7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        oya.O(myaVar4, ((int) Math.ceil((bp7Var.d * abs2) + (bp7Var.c * abs))) + 2, ((int) Math.ceil((bp7Var.d * abs) + (bp7Var.c * abs2))) + 2);
                                                        lya lyaVar = myaVar4.a;
                                                        oya.O(lyaVar, max3, max4);
                                                        lyaVar.setScaleX(bp7Var.c / max3);
                                                        lyaVar.setScaleY(((bp7Var.f ? -1 : 1) * bp7Var.d) / max4);
                                                        lyaVar.setRotation(bp7Var.e);
                                                        lyaVar.setTranslationX((r11 - max3) / f6);
                                                        lyaVar.setTranslationY((r6 - max4) / f6);
                                                        myaVar4.b = bp7Var.a;
                                                        myaVar4.c = bp7Var.b;
                                                        myaVar4.a();
                                                        myaVar4.d = true;
                                                        myaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!oyaVar.Q()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    int i72 = measuredHeight;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    tr5Var = tr5Var2;
                                    jhaVar = jhaVar2;
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i82 = (int) f3;
                                    int i92 = ((i72 - ceil22) / 2) + oyaVar.F + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - oyaVar.h);
                                    drawable6.setBounds(i82, i92, ceil3 + i82, ceil22 + i92);
                                    drawable6.draw(canvas);
                                    oyaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    tr5Var = tr5Var2;
                                    jhaVar = jhaVar2;
                                    if (i5 == 1 && (myaVar2 = oyaVar.N) != null) {
                                        myaVar2.d = false;
                                        myaVar2.b();
                                    }
                                    if (oyaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - oyaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, oyaVar.F, getMeasuredWidth(), oyaVar.F + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (oyaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                tr5Var = tr5Var2;
                                jhaVar = jhaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (oyaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - oyaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    oyaVar.G(canvas);
                                    if (oyaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (oyaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - oyaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, oyaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + oyaVar.F);
                                    drawable6.draw(canvas);
                                    oyaVar.G(canvas);
                                    if (oyaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (oyaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - oyaVar.h);
                                    }
                                    if (drawable6 instanceof aa2) {
                                        aa2 aa2Var = (aa2) drawable6;
                                        aa2Var.b = this;
                                        cp7 cp7Var3 = aa2Var.f;
                                        if (cp7Var3 != null) {
                                            cp7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float A = ho4.A(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float A2 = ho4.A(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) A, (int) (oyaVar.F + A2), (int) ((getMeasuredWidth() * f) + A), (int) xu2.f(getRootView().getMeasuredHeight(), f, oyaVar.F, A2));
                                    drawable6.draw(canvas);
                                    oyaVar.G(canvas);
                                    if (oyaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / bm.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    oyaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (oyaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((oyaVar.I() && oyaVar.s) ? bm.m : 0);
                                    int measuredHeight3 = oyaVar.Q() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i10 = ((measuredHeight3 - ceil5) / 2) + oyaVar.F + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - oyaVar.h);
                                    drawable6.setBounds(measuredWidth, i10, ceil4 + measuredWidth, ceil5 + i10);
                                    drawable6.draw(canvas);
                                    oyaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (myaVar = oyaVar.N) != null) {
                                if (!z) {
                                    myaVar.d = false;
                                    myaVar.b();
                                }
                                oyaVar.N.setAlpha((oyaVar.d == null || tr5Var == null) ? f2 : oyaVar.Q);
                            }
                            if (i5 == 0 && (drawable = oyaVar.d) != null && oyaVar.Q >= f2) {
                                if (oyaVar.P && (drawable instanceof aa2)) {
                                    ((aa2) drawable).g(oyaVar.M);
                                }
                                if (oyaVar.P) {
                                    Drawable drawable7 = oyaVar.d;
                                    if (drawable7 instanceof cp7) {
                                        ((cp7) drawable7).n();
                                    }
                                }
                                oyaVar.d = null;
                                oyaVar.e = false;
                                oyaVar.F();
                                oyaVar.M.invalidate();
                                bm.g3(jhaVar);
                            }
                        }
                        i5++;
                        tr5Var2 = tr5Var;
                        f8 = f2;
                        f7 = f5;
                        jhaVar2 = jhaVar;
                    }
                    if (oyaVar.Q != f8) {
                        oyaVar.M.invalidate();
                        break;
                    }
                } else {
                    mya myaVar5 = oyaVar.N;
                    if (myaVar5 != null) {
                        myaVar5.d = false;
                        myaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = oyaVar.b;
                if ((drawable8 instanceof cp7) && oyaVar.M != null) {
                    cp7 cp7Var4 = (cp7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = cp7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.g0(0.0f, 0.0f, width3, height3);
                        cp7Var4.L.g(canvas);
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
                mya myaVar = this.b.N;
                if (myaVar != null) {
                    myaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
