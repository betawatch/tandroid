// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jy5 extends View {
    private final Path E;
    public final int[] F;
    public final int[] G;
    public Paint H;
    public Paint I;
    public LinearGradient J;
    public final Matrix K;
    public final /* synthetic */ ny5 L;
    public boolean a;
    public final Bitmap b;
    public final Paint c;
    public Bitmap d;
    public final Paint e;
    public final float f;
    public final float h;
    public final int n;
    private final Path r;
    public final RectF s;
    public float w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy5(ny5 ny5Var, Context context) {
        super(context);
        float f;
        this.L = ny5Var;
        this.r = new Path();
        this.s = new RectF();
        this.E = new Path();
        this.F = new int[2];
        this.G = new int[2];
        this.K = new Matrix();
        View view = ny5Var.f;
        Rect rect = ny5Var.F;
        if (view == null || !(view.getParent() instanceof View)) {
            this.f = 0.0f;
            this.h = 0.0f;
        } else {
            this.f = view.getY() + ((View) view.getParent()).getY();
            if (ny5Var.R) {
                f = Math.min(pl.M(68.0f), Math.max(0.0f, view.getY() + ((View) view.getParent()).getY() + view.getHeight()));
            } else {
                f = 0.0f;
            }
            this.h = f;
        }
        this.n = mo2.o(0, ny5Var.s);
        if (ny5Var.t && (view instanceof kic) && (ny5Var.c instanceof ProfileActivity)) {
            this.c = new Paint(3);
            Bitmap createBitmap = Bitmap.createBitmap(rect.width() + view.getWidth(), rect.height() + view.getHeight(), Bitmap.Config.ARGB_8888);
            this.b = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(rect.left, rect.top);
            view.draw(canvas);
        } else {
            this.c = null;
            this.b = null;
        }
        if (ny5Var.u || ny5Var.v) {
            this.e = new Paint(3);
            view.setAlpha(0.0f);
            ViewGroup viewGroup = ny5Var.b;
            ix4 ix4Var = new ix4((Object) this, (byte) 13);
            if (viewGroup == null) {
                d1a.d(ix4Var);
            } else {
                int i = d1a.P;
                pl.l2(new xx9(viewGroup, ix4Var, (byte) 1), 15.0f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a() {
        this.E.rewind();
        getLocationInWindow(this.G);
        ArrayList arrayList = this.L.X;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view.isShown() && view.getAlpha() > 0.0f) {
                view.getLocationInWindow(this.F);
                ((ky5) view).f(new iy5(this, r7[0] - r0[0], r7[1] - r0[1], (byte) 0));
            }
        }
        return !this.E.isEmpty();
    }

    public final /* synthetic */ void b(float f, float f2, Path path) {
        this.E.addPath(path, f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0393  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        int i2;
        int i3;
        float f4;
        float f5;
        float f6;
        float f7;
        float width;
        int height;
        int i4;
        float f8;
        float f9;
        float f10;
        float f11;
        Drawable drawable;
        float f12;
        boolean z;
        int i5;
        jy5 jy5Var;
        float f13;
        float f14;
        ArrayList arrayList;
        int size;
        int i6;
        Canvas canvas2 = canvas;
        ny5 ny5Var = this.L;
        float[] fArr = ny5Var.o;
        View view = ny5Var.f;
        Rect rect = ny5Var.F;
        super.onDraw(canvas);
        if (this.d != null) {
            canvas2.save();
            float max = Math.max(getWidth() / this.d.getWidth(), getHeight() / this.d.getHeight());
            canvas2.scale(max, max);
            int i7 = (int) (this.y * 255.0f);
            Paint paint = this.e;
            paint.setAlpha(i7);
            canvas2.drawBitmap(this.d, 0.0f, 0.0f, paint);
            canvas2.restore();
        } else {
            canvas2.drawColor(lvb.p1(this.y, this.n));
        }
        if (!ny5Var.t) {
            return;
        }
        float f15 = this.f;
        Bitmap bitmap = this.b;
        if (bitmap != null && (view.getParent() instanceof View)) {
            canvas2.save();
            if (f15 < 1.0f) {
                canvas2.clipRect(-rect.left, (((-rect.top) + fArr[1]) - (f15 * (ny5Var.u ? 1.0f - this.y : 1.0f))) + 1.0f, getMeasuredWidth() + rect.right, getMeasuredHeight() + rect.bottom);
            }
            if (ny5Var.R) {
                ny5.D(view, ny5Var.b, fArr);
                canvas2.translate(pl.T1(fArr[0], this.w, this.y), pl.T1(fArr[1], this.x, this.y));
            } else {
                canvas2.translate(fArr[0], fArr[1]);
            }
            Drawable drawable2 = ny5Var.g;
            if (drawable2 != null) {
                if (drawable2.getIntrinsicWidth() <= 0 || ny5Var.g.getIntrinsicHeight() <= 0) {
                    ny5Var.g.setBounds(-rect.left, -rect.top, view.getWidth() + rect.right, view.getHeight() + rect.bottom);
                } else {
                    ny5Var.g.setBounds((((view.getWidth() + rect.right) - ny5Var.g.getIntrinsicWidth()) / 2) + (-rect.left), (((view.getHeight() + rect.bottom) - ny5Var.g.getIntrinsicHeight()) / 2) + (-rect.top), ((ny5Var.g.getIntrinsicWidth() + (view.getWidth() + rect.right)) / 2) + (-rect.left), ((ny5Var.g.getIntrinsicHeight() + (view.getHeight() + rect.bottom)) / 2) + (-rect.top));
                }
                ny5Var.g.draw(canvas2);
            }
            if (ny5Var.k > 0 || ny5Var.l > 0) {
                this.r.rewind();
                RectF rectF = pl.P;
                float f16 = -rect.left;
                float f17 = ny5Var.k;
                rectF.set((this.y * f17) + f16, (getAlpha() * f17) + (-rect.top), (bitmap.getWidth() + (-rect.left)) - (getAlpha() * ny5Var.k), (bitmap.getHeight() + (-rect.top)) - (getAlpha() * ny5Var.k));
                Path path = this.r;
                float f18 = ny5Var.l * this.y;
                path.addRoundRect(rectF, f18, f18, Path.Direction.CW);
                canvas2.clipPath(this.r);
            }
            Paint paint2 = this.c;
            paint2.setAlpha(rt7.d4);
            canvas2.drawBitmap(bitmap, -rect.left, -rect.top, paint2);
            canvas2.restore();
            return;
        }
        if (view == 0 || !(view.getParent() instanceof View)) {
            return;
        }
        if (ny5Var.X == null) {
            f = 0.0f;
        } else if (ny5Var.R) {
            f = 1.0f - (this.a ? 1.0f : this.y);
        } else {
            f = 1.0f;
        }
        int i8 = -1;
        if (f <= 0.0f || f >= 1.0f || !a()) {
            f2 = 255.0f;
            f3 = 1.0f;
            i = -1;
        } else {
            f2 = 255.0f;
            f3 = 1.0f;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        }
        canvas2.save();
        if (ny5Var.X == null) {
            float f19 = this.h;
            if (f15 < f3 || f19 != 0.0f) {
                if (ny5Var.R) {
                    i2 = 1;
                    canvas2.clipRect(-rect.left, pl.T1((((-rect.top) + fArr[1]) - (f15 * (ny5Var.u ? f3 - this.y : f3))) + f3, 0.0f, this.y), getMeasuredWidth() + rect.right, wx6.B(f3, this.y, f19, getMeasuredHeight() + rect.bottom));
                } else {
                    i2 = 1;
                    canvas2.clipRect(-rect.left, (((-rect.top) + fArr[1]) - (f15 * (ny5Var.u ? f3 - this.y : f3))) + f3, getMeasuredWidth() + rect.right, getMeasuredHeight() + rect.bottom);
                }
                if (this.a) {
                    i3 = i;
                    f4 = this.y;
                } else {
                    i3 = i;
                    canvas2.saveLayerAlpha(-rect.left, -rect.top, getWidth() + rect.right, getHeight() + rect.bottom, (int) (this.y * f2));
                    f4 = f3;
                }
                if (ny5Var.R) {
                    f5 = fArr[0];
                    f6 = fArr[i2];
                    canvas2.translate(f5, f6);
                    f7 = f3;
                } else {
                    ny5.D(view, ny5Var.b, fArr);
                    f5 = pl.T1(fArr[0], this.w, f4);
                    f6 = pl.T1(fArr[i2], this.x - ny5Var.d0, f4);
                    float T1 = pl.T1(f3, ny5Var.a0, f4);
                    canvas2.translate(f5, f6);
                    if (T1 != f3) {
                        canvas2.scale(T1, T1, view.getWidth() / 2.0f, 0.0f);
                    }
                    f7 = T1;
                }
                if (ny5Var.T != 0 || ny5Var.U == 0) {
                    width = view.getWidth();
                    height = view.getHeight();
                } else {
                    width = pl.W1(f4, view.getWidth(), ny5Var.T);
                    height = pl.W1(f4, view.getHeight(), ny5Var.U);
                }
                float f20 = height;
                float f21 = width;
                i4 = (ny5Var.R || ny5Var.c0 <= 0.0f) ? 0 : i2;
                if (i4 == 0) {
                    float M = pl.M(16.0f) / f7;
                    float f22 = f5;
                    float f23 = -M;
                    f10 = f3;
                    f11 = f22;
                    f9 = f21;
                    f8 = f20;
                    i8 = canvas2.saveLayer(f23, f23, view.getWidth() + M, M + view.getHeight(), null);
                } else {
                    f8 = f20;
                    f9 = f21;
                    f10 = f3;
                    f11 = f5;
                }
                drawable = ny5Var.g;
                if (drawable == null) {
                    if (drawable.getIntrinsicWidth() <= 0 || ny5Var.g.getIntrinsicHeight() <= 0) {
                        f12 = f6;
                        ny5Var.g.setBounds(-rect.left, -rect.top, view.getWidth() + rect.right, view.getHeight() + rect.bottom);
                    } else {
                        f12 = f6;
                        ny5Var.g.setBounds((((view.getWidth() + rect.right) - ny5Var.g.getIntrinsicWidth()) / 2) + (-rect.left), (((view.getHeight() + rect.bottom) - ny5Var.g.getIntrinsicHeight()) / 2) + (-rect.top), ((ny5Var.g.getIntrinsicWidth() + (view.getWidth() + rect.right)) / 2) + (-rect.left), ((ny5Var.g.getIntrinsicHeight() + (view.getHeight() + rect.bottom)) / 2) + (-rect.top));
                    }
                    ny5Var.g.setAlpha((int) ((this.a ? f10 : this.y) * f2));
                    if (Build.VERSION.SDK_INT >= 29) {
                        Drawable drawable3 = ny5Var.g;
                        if (drawable3 instanceof ShapeDrawable) {
                            Paint paint3 = ((ShapeDrawable) drawable3).getPaint();
                            paint3.setShadowLayer(paint3.getShadowLayerRadius(), paint3.getShadowLayerDx(), paint3.getShadowLayerDy(), lvb.p1(this.y, ny5Var.h));
                        }
                    }
                    ny5Var.g.draw(canvas2);
                } else {
                    f12 = f6;
                }
                int save = canvas2.save();
                if (ny5Var.k <= 0 || ny5Var.l > 0) {
                    this.r.rewind();
                    z = view instanceof my5;
                    RectF rectF2 = this.s;
                    if (z) {
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                    } else {
                        ((my5) view).e(rectF2);
                    }
                    RectF rectF3 = pl.P;
                    float f24 = -rect.left;
                    float f25 = rectF2.left + f24;
                    float f26 = ny5Var.k * this.y;
                    float f27 = -rect.top;
                    rectF3.set(f25 + f26, rectF2.top + f27 + f26, (f24 + rectF2.right) - f26, (f27 + rectF2.bottom) - f26);
                    Path path2 = this.r;
                    float f28 = ny5Var.l;
                    boolean z2 = this.a;
                    path2.addRoundRect(rectF3, (!z2 ? f10 : this.y) * f28, f28 * (!z2 ? f10 : this.y), Path.Direction.CW);
                    canvas2.clipPath(this.r);
                }
                if (view instanceof fqa) {
                    float f29 = f9;
                    i5 = i8;
                    float f30 = f8;
                    if (!(view instanceof k15) || ny5Var.T == 0 || ny5Var.U == 0) {
                        jy5Var = this;
                        f13 = f4;
                        f14 = f12;
                        if (!ny5Var.R || ny5Var.Z) {
                            canvas2 = canvas;
                            canvas2.save();
                        } else {
                            canvas.saveLayerAlpha(0.0f, 0.0f, view.getWidth(), view.getHeight(), (int) (jy5Var.y * f2), 31);
                            canvas2 = canvas;
                        }
                        if (view instanceof my5) {
                            ((my5) view).f(canvas2, jy5Var.y);
                        } else {
                            canvas2.translate(-view.getScrollX(), -view.getScrollY());
                            view.draw(canvas2);
                        }
                        canvas2.restore();
                    } else if (view.getAlpha() >= 1.0f) {
                        f14 = f12;
                        ((k15) view).b(this, canvas2, f29, f30, this.y);
                        canvas2 = canvas;
                        jy5Var = this;
                        f13 = f4;
                    } else {
                        jy5Var = this;
                        f14 = f12;
                        f13 = f4;
                        canvas.saveLayerAlpha(0.0f, 0.0f, f29, f30, (int) (jy5Var.y * f2), 31);
                        float T12 = pl.T1(1.0f, 0.9f, jy5Var.y);
                        canvas.scale(T12, T12, f29 / 2.0f, f30 / 2.0f);
                        ((k15) view).b(jy5Var, canvas, f29, f30, jy5Var.y);
                        canvas.restore();
                        canvas2 = canvas;
                    }
                    float f31 = 1.0f - jy5Var.y;
                    arrayList = ny5Var.Y;
                    if (arrayList != null) {
                    }
                    canvas2.restoreToCount(save);
                    if (i4 != 0) {
                    }
                    if (jy5Var.a) {
                    }
                    canvas2.restore();
                    if (i3 >= 0) {
                    }
                } else {
                    if (view.getAlpha() >= f10) {
                        ((fqa) view).a(canvas2, f9, f8, this.y);
                        jy5Var = this;
                        i5 = i8;
                        f14 = f12;
                        f13 = f4;
                        float f312 = 1.0f - jy5Var.y;
                        arrayList = ny5Var.Y;
                        if (arrayList != null && !arrayList.isEmpty() && f312 > 0.0f) {
                            jy5Var.getLocationInWindow(jy5Var.G);
                            canvas2.save();
                            canvas2.clipRect(0, 0, view.getWidth(), view.getHeight());
                            float f32 = 1.0f / f7;
                            canvas2.scale(f32, f32, view.getWidth() / 2.0f, 0.0f);
                            canvas2.translate(-f11, -f14);
                            ArrayList arrayList2 = ny5Var.Y;
                            size = arrayList2.size();
                            i6 = 0;
                            while (i6 < size) {
                                int i9 = i6 + 1;
                                View view2 = (View) arrayList2.get(i6);
                                if (!view2.isShown() || view2.getAlpha() <= 0.0f) {
                                    i6 = i9;
                                } else {
                                    view2.getLocationInWindow(jy5Var.F);
                                    canvas2.save();
                                    canvas2.translate(r3[0] - r15[0], r3[i2] - r15[i2]);
                                    canvas.saveLayerAlpha(0.0f, 0.0f, view2.getWidth(), view2.getHeight(), (int) (f312 * f2 * view2.getAlpha()));
                                    canvas2 = canvas;
                                    view2.draw(canvas2);
                                    canvas2.restore();
                                    canvas2.restore();
                                    i6 = i9;
                                    size = size;
                                    f312 = f312;
                                }
                            }
                            canvas2.restore();
                        }
                        canvas2.restoreToCount(save);
                        if (i4 != 0) {
                            float f33 = (ny5Var.V - f14) / f7;
                            float f34 = (ny5Var.e0 - f14) / f7;
                            if (f13 > 0.0f) {
                                float height2 = view.getHeight() - f34;
                                if (height2 > 0.0f || f33 > 0.0f) {
                                    if (jy5Var.I == null) {
                                        jy5Var.I = new Paint(i2);
                                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
                                        jy5Var.J = linearGradient;
                                        jy5Var.I.setShader(linearGradient);
                                        jy5Var.I.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                                    }
                                    jy5Var.I.setAlpha((int) (f13 * f2));
                                    float M2 = pl.M(16.0f) / f7;
                                    float M3 = pl.M(56.0f) / f7;
                                    float f35 = 0.0f;
                                    Matrix matrix = jy5Var.K;
                                    if (height2 > 0.0f) {
                                        float min = Math.min(M3, height2);
                                        matrix.reset();
                                        matrix.postScale(1.0f, Math.max(1.0f, min));
                                        float f36 = f34 - min;
                                        matrix.postTranslate(0.0f, f36);
                                        jy5Var.J.setLocalMatrix(matrix);
                                        canvas2.drawRect(-M2, f36, view.getWidth() + M2, view.getHeight() + M2, jy5Var.I);
                                        f35 = 0.0f;
                                    }
                                    if (f33 > f35) {
                                        float min2 = Math.min(M3, f33);
                                        matrix.reset();
                                        matrix.postScale(1.0f, -Math.max(1.0f, min2));
                                        float f37 = f33 + min2;
                                        matrix.postTranslate(f35, f37);
                                        jy5Var.J.setLocalMatrix(matrix);
                                        float f38 = -M2;
                                        canvas.drawRect(f38, f38, view.getWidth() + M2, f37, jy5Var.I);
                                        canvas2 = canvas;
                                    } else {
                                        canvas2 = canvas;
                                    }
                                }
                            }
                            canvas2.restoreToCount(i5);
                        }
                        if (jy5Var.a) {
                            canvas2.restore();
                        }
                        canvas2.restore();
                        if (i3 >= 0) {
                            if (jy5Var.H == null) {
                                Paint paint4 = new Paint(1);
                                jy5Var.H = paint4;
                                paint4.setColor(-16777216);
                                jy5Var.H.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                            }
                            jy5Var.H.setAlpha((int) (f * f2));
                            canvas2.drawPath(jy5Var.E, jy5Var.H);
                            canvas2.restoreToCount(i3);
                            return;
                        }
                        return;
                    }
                    float f39 = f8;
                    float f40 = f9;
                    i5 = i8;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f40, f39, (int) (this.y * f2), 31);
                    float T13 = pl.T1(f10, 0.9f, this.y);
                    canvas2.scale(T13, T13, f40 / 2.0f, f39 / 2.0f);
                    ((fqa) view).a(canvas2, f40, f39, this.y);
                    canvas2.restore();
                    jy5Var = this;
                    f13 = f4;
                    f14 = f12;
                    float f3122 = 1.0f - jy5Var.y;
                    arrayList = ny5Var.Y;
                    if (arrayList != null) {
                        jy5Var.getLocationInWindow(jy5Var.G);
                        canvas2.save();
                        canvas2.clipRect(0, 0, view.getWidth(), view.getHeight());
                        float f322 = 1.0f / f7;
                        canvas2.scale(f322, f322, view.getWidth() / 2.0f, 0.0f);
                        canvas2.translate(-f11, -f14);
                        ArrayList arrayList22 = ny5Var.Y;
                        size = arrayList22.size();
                        i6 = 0;
                        while (i6 < size) {
                        }
                        canvas2.restore();
                    }
                    canvas2.restoreToCount(save);
                    if (i4 != 0) {
                    }
                    if (jy5Var.a) {
                    }
                    canvas2.restore();
                    if (i3 >= 0) {
                    }
                }
            }
        } else if (f >= f3 && a()) {
            int i10 = Build.VERSION.SDK_INT;
            Path path3 = this.E;
            if (i10 >= 26) {
                canvas2.clipOutPath(path3);
            } else {
                canvas2.clipPath(path3, Region.Op.DIFFERENCE);
            }
        }
        i2 = 1;
        if (this.a) {
        }
        if (ny5Var.R) {
        }
        if (ny5Var.T != 0) {
        }
        width = view.getWidth();
        height = view.getHeight();
        float f202 = height;
        float f212 = width;
        if (ny5Var.R) {
        }
        if (i4 == 0) {
        }
        drawable = ny5Var.g;
        if (drawable == null) {
        }
        int save2 = canvas2.save();
        if (ny5Var.k <= 0) {
        }
        this.r.rewind();
        z = view instanceof my5;
        RectF rectF22 = this.s;
        if (z) {
        }
        RectF rectF32 = pl.P;
        float f242 = -rect.left;
        float f252 = rectF22.left + f242;
        float f262 = ny5Var.k * this.y;
        float f272 = -rect.top;
        rectF32.set(f252 + f262, rectF22.top + f272 + f262, (f242 + rectF22.right) - f262, (f272 + rectF22.bottom) - f262);
        Path path22 = this.r;
        float f282 = ny5Var.l;
        boolean z22 = this.a;
        path22.addRoundRect(rectF32, (!z22 ? f10 : this.y) * f282, f282 * (!z22 ? f10 : this.y), Path.Direction.CW);
        canvas2.clipPath(this.r);
        if (view instanceof fqa) {
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ny5 ny5Var = this.L;
        sl0.d(ny5Var.n, this);
        ViewGroup viewGroup = ny5Var.G;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    public void setProgress(float f) {
        if (this.y == f) {
            return;
        }
        this.y = f;
        invalidate();
    }
}
