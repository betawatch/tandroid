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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s66 extends View {
    private final Path H;
    public final int[] I;
    public final int[] J;
    public Paint K;
    public Paint L;
    public LinearGradient M;
    public final Matrix N;
    public final /* synthetic */ w66 O;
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
    public s66(w66 w66Var, Context context) {
        super(context);
        float f;
        this.O = w66Var;
        this.r = new Path();
        this.s = new RectF();
        this.H = new Path();
        this.I = new int[2];
        this.J = new int[2];
        this.N = new Matrix();
        View view = w66Var.f;
        Rect rect = w66Var.G;
        if (view == null || !(view.getParent() instanceof View)) {
            this.f = 0.0f;
            this.h = 0.0f;
        } else {
            this.f = view.getY() + ((View) view.getParent()).getY();
            if (w66Var.S) {
                f = Math.min(an.M(68.0f), Math.max(0.0f, view.getY() + ((View) view.getParent()).getY() + view.getHeight()));
            } else {
                f = 0.0f;
            }
            this.h = f;
        }
        this.n = fr2.p(0, w66Var.s);
        if (w66Var.t && (view instanceof xde) && (w66Var.c instanceof ProfileActivity)) {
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
        if (w66Var.u || w66Var.v) {
            this.e = new Paint(3);
            view.setAlpha(0.0f);
            ViewGroup viewGroup = w66Var.b;
            i35 i35Var = new i35((Object) this, (byte) 13);
            if (viewGroup == null) {
                jba.d(i35Var);
            } else {
                int i = jba.S;
                an.n2(new qt9(viewGroup, i35Var, (byte) 6), 15.0f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a() {
        this.H.rewind();
        getLocationInWindow(this.J);
        ArrayList arrayList = this.O.Y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view.isShown() && view.getAlpha() > 0.0f) {
                view.getLocationInWindow(this.I);
                ((t66) view).e(new r66(this, r7[0] - r0[0], r7[1] - r0[1], (byte) 0));
            }
        }
        return !this.H.isEmpty();
    }

    public final /* synthetic */ void b(float f, float f2, Path path) {
        this.H.addPath(path, f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02db  */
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
        boolean z;
        int i5;
        float f12;
        float f13;
        s66 s66Var;
        int i6;
        float f14;
        float f15;
        boolean z2;
        float f16;
        ArrayList arrayList;
        float f17;
        int size;
        int i7;
        Canvas canvas2 = canvas;
        w66 w66Var = this.O;
        float[] fArr = w66Var.o;
        View view = w66Var.f;
        Rect rect = w66Var.G;
        super.onDraw(canvas);
        if (this.d != null) {
            canvas2.save();
            float max = Math.max(getWidth() / this.d.getWidth(), getHeight() / this.d.getHeight());
            canvas2.scale(max, max);
            int i8 = (int) (this.y * 255.0f);
            Paint paint = this.e;
            paint.setAlpha(i8);
            canvas2.drawBitmap(this.d, 0.0f, 0.0f, paint);
            canvas2.restore();
        } else {
            canvas2.drawColor(fqd.q1(this.y, this.n));
        }
        if (!w66Var.t) {
            return;
        }
        float f18 = this.f;
        Bitmap bitmap = this.b;
        if (bitmap != null && (view.getParent() instanceof View)) {
            canvas2.save();
            if (f18 < 1.0f) {
                canvas2.clipRect(-rect.left, (((-rect.top) + fArr[1]) - (f18 * (w66Var.u ? 1.0f - this.y : 1.0f))) + 1.0f, getMeasuredWidth() + rect.right, getMeasuredHeight() + rect.bottom);
            }
            if (w66Var.S) {
                w66.D(view, w66Var.b, fArr);
                canvas2.translate(an.V1(fArr[0], this.w, this.y), an.V1(fArr[1], this.x, this.y));
            } else {
                canvas2.translate(fArr[0], fArr[1]);
            }
            Drawable drawable2 = w66Var.g;
            if (drawable2 != null) {
                if (drawable2.getIntrinsicWidth() <= 0 || w66Var.g.getIntrinsicHeight() <= 0) {
                    w66Var.g.setBounds(-rect.left, -rect.top, view.getWidth() + rect.right, view.getHeight() + rect.bottom);
                } else {
                    w66Var.g.setBounds((((view.getWidth() + rect.right) - w66Var.g.getIntrinsicWidth()) / 2) + (-rect.left), (((view.getHeight() + rect.bottom) - w66Var.g.getIntrinsicHeight()) / 2) + (-rect.top), ((w66Var.g.getIntrinsicWidth() + (view.getWidth() + rect.right)) / 2) + (-rect.left), ((w66Var.g.getIntrinsicHeight() + (view.getHeight() + rect.bottom)) / 2) + (-rect.top));
                }
                w66Var.g.draw(canvas2);
            }
            if (w66Var.k > 0 || w66Var.l > 0) {
                this.r.rewind();
                RectF rectF = an.P;
                float f19 = -rect.left;
                float f20 = w66Var.k;
                rectF.set((this.y * f20) + f19, (getAlpha() * f20) + (-rect.top), (bitmap.getWidth() + (-rect.left)) - (getAlpha() * w66Var.k), (bitmap.getHeight() + (-rect.top)) - (getAlpha() * w66Var.k));
                Path path = this.r;
                float f21 = w66Var.l * this.y;
                path.addRoundRect(rectF, f21, f21, Path.Direction.CW);
                canvas2.clipPath(this.r);
            }
            Paint paint2 = this.c;
            paint2.setAlpha(q28.d4);
            canvas2.drawBitmap(bitmap, -rect.left, -rect.top, paint2);
            canvas2.restore();
            return;
        }
        if (view == 0 || !(view.getParent() instanceof View)) {
            return;
        }
        if (w66Var.Y == null) {
            f = 0.0f;
        } else if (w66Var.S) {
            f = 1.0f - (this.a ? 1.0f : this.y);
        } else {
            f = 1.0f;
        }
        int i9 = -1;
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
        if (w66Var.Y == null) {
            float f22 = this.h;
            if (f18 < f3 || f22 != 0.0f) {
                if (w66Var.S) {
                    i2 = 0;
                    canvas2.clipRect(-rect.left, an.V1((((-rect.top) + fArr[1]) - (f18 * (w66Var.u ? f3 - this.y : f3))) + f3, 0.0f, this.y), getMeasuredWidth() + rect.right, dd9.d(f3, this.y, f22, getMeasuredHeight() + rect.bottom));
                } else {
                    i2 = 0;
                    canvas2.clipRect(-rect.left, (((-rect.top) + fArr[1]) - (f18 * (w66Var.u ? f3 - this.y : f3))) + f3, getMeasuredWidth() + rect.right, getMeasuredHeight() + rect.bottom);
                }
                if (this.a) {
                    i3 = i;
                    f4 = this.y;
                } else {
                    i3 = i;
                    canvas2.saveLayerAlpha(-rect.left, -rect.top, getWidth() + rect.right, getHeight() + rect.bottom, (int) (this.y * f2));
                    f4 = f3;
                }
                if (w66Var.S) {
                    f5 = fArr[i2];
                    f6 = fArr[1];
                    canvas2.translate(f5, f6);
                    f7 = f3;
                } else {
                    w66.D(view, w66Var.b, fArr);
                    f5 = an.V1(fArr[i2], this.w, f4);
                    f6 = an.V1(fArr[1], this.x - w66Var.e0, f4);
                    float V1 = an.V1(f3, w66Var.b0, f4);
                    canvas2.translate(f5, f6);
                    if (V1 != f3) {
                        canvas2.scale(V1, V1, view.getWidth() / 2.0f, 0.0f);
                    }
                    f7 = V1;
                }
                if (w66Var.U != 0 || w66Var.V == 0) {
                    width = view.getWidth();
                    height = view.getHeight();
                } else {
                    width = an.Y1(f4, view.getWidth(), w66Var.U);
                    height = an.Y1(f4, view.getHeight(), w66Var.V);
                }
                float f23 = height;
                float f24 = width;
                i4 = (w66Var.S || w66Var.d0 <= 0.0f) ? i2 : 1;
                if (i4 == 0) {
                    float M = an.M(16.0f) / f7;
                    float f25 = f5;
                    float f26 = -M;
                    f10 = f3;
                    f11 = f25;
                    f9 = f24;
                    f8 = f23;
                    i9 = canvas2.saveLayer(f26, f26, view.getWidth() + M, M + view.getHeight(), null);
                } else {
                    f8 = f23;
                    f9 = f24;
                    f10 = f3;
                    f11 = f5;
                }
                drawable = w66Var.g;
                if (drawable != null) {
                    if (drawable.getIntrinsicWidth() <= 0 || w66Var.g.getIntrinsicHeight() <= 0) {
                        w66Var.g.setBounds(-rect.left, -rect.top, view.getWidth() + rect.right, view.getHeight() + rect.bottom);
                    } else {
                        w66Var.g.setBounds((((view.getWidth() + rect.right) - w66Var.g.getIntrinsicWidth()) / 2) + (-rect.left), (((view.getHeight() + rect.bottom) - w66Var.g.getIntrinsicHeight()) / 2) + (-rect.top), ((w66Var.g.getIntrinsicWidth() + (view.getWidth() + rect.right)) / 2) + (-rect.left), ((w66Var.g.getIntrinsicHeight() + (view.getHeight() + rect.bottom)) / 2) + (-rect.top));
                    }
                    w66Var.g.setAlpha((int) ((this.a ? f10 : this.y) * f2));
                    if (Build.VERSION.SDK_INT >= 29) {
                        Drawable drawable3 = w66Var.g;
                        if (drawable3 instanceof ShapeDrawable) {
                            Paint paint3 = ((ShapeDrawable) drawable3).getPaint();
                            paint3.setShadowLayer(paint3.getShadowLayerRadius(), paint3.getShadowLayerDx(), paint3.getShadowLayerDy(), fqd.q1(this.y, w66Var.h));
                        }
                    }
                    w66Var.g.draw(canvas2);
                }
                int save = canvas2.save();
                if (w66Var.k <= 0 || w66Var.l > 0) {
                    this.r.rewind();
                    z = view instanceof v66;
                    RectF rectF2 = this.s;
                    if (z) {
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                    } else {
                        ((v66) view).d(rectF2);
                    }
                    RectF rectF3 = an.P;
                    float f27 = -rect.left;
                    float f28 = rectF2.left + f27;
                    float f29 = w66Var.k * this.y;
                    float f30 = -rect.top;
                    rectF3.set(f28 + f29, rectF2.top + f30 + f29, (f27 + rectF2.right) - f29, (f30 + rectF2.bottom) - f29);
                    Path path2 = this.r;
                    float f31 = w66Var.l;
                    boolean z3 = this.a;
                    path2.addRoundRect(rectF3, (!z3 ? f10 : this.y) * f31, f31 * (!z3 ? f10 : this.y), Path.Direction.CW);
                    canvas2.clipPath(this.r);
                }
                if (view instanceof w0b) {
                    float f32 = f9;
                    i5 = i9;
                    f12 = f4;
                    float f33 = f8;
                    if (!(view instanceof q85) || w66Var.U == 0 || w66Var.V == 0) {
                        f13 = f6;
                        s66Var = this;
                        i6 = i3;
                        if (!w66Var.S || w66Var.a0) {
                            canvas2 = canvas;
                            canvas2.save();
                        } else {
                            canvas.saveLayerAlpha(0.0f, 0.0f, view.getWidth(), view.getHeight(), (int) (s66Var.y * f2), 31);
                            canvas2 = canvas;
                        }
                        if (view instanceof v66) {
                            ((v66) view).e(canvas2, s66Var.y);
                        } else {
                            canvas2.translate(-view.getScrollX(), -view.getScrollY());
                            view.draw(canvas2);
                        }
                        canvas2.restore();
                    } else {
                        q85 q85Var = (q85) view;
                        float f34 = this.y;
                        RectF rectF4 = w66Var.O0;
                        if (!w66Var.v || w66Var.n == null) {
                            f14 = f32;
                            f15 = f33;
                            i6 = i3;
                            z2 = i2;
                        } else {
                            int M2 = an.M(8.0f);
                            if (w66Var.N0 == null) {
                                f16 = f34;
                                za5 za5Var = w66Var.n;
                                i6 = i3;
                                eo0 c = new go0(za5Var, za5Var, za5Var).c(null, null, true);
                                wn0 wn0Var = w66Var.x;
                                if (wn0Var == null) {
                                    wn0Var = d0g.k(w66Var.d);
                                }
                                c.q(wn0Var);
                                c.r(M2);
                                c.V.e = true;
                                c.s(an.M(11.0f));
                                w66Var.N0 = c;
                            } else {
                                f16 = f34;
                                i6 = i3;
                            }
                            int[] iArr = q85.A0;
                            rectF4.set(0.0f, 0.0f, f32, f33);
                            rectF4.inset(an.M(3.33f), an.M(4.0f));
                            f14 = f32;
                            f15 = f33;
                            w66Var.N0.setBounds(((int) rectF4.left) - M2, ((int) rectF4.top) - M2, ((int) Math.ceil(rectF4.right)) + M2, ((int) Math.ceil(rectF4.bottom)) + M2);
                            w66Var.N0.i(f11, f6);
                            w66Var.N0.setAlpha((int) (f16 * f2));
                            w66Var.N0.draw(canvas2);
                            z2 = 1;
                        }
                        q85Var.setLiftedOnGlass(z2);
                        if (view.getAlpha() >= 1.0f) {
                            f13 = f6;
                            ((q85) view).b(this, canvas2, f14, f15, this.y);
                            canvas2 = canvas;
                            s66Var = this;
                        } else {
                            f13 = f6;
                            s66Var = this;
                            float f35 = f14;
                            float f36 = f15;
                            canvas.saveLayerAlpha(0.0f, 0.0f, f35, f36, (int) (s66Var.y * f2), 31);
                            float V12 = an.V1(1.0f, 0.9f, s66Var.y);
                            canvas.scale(V12, V12, f35 / 2.0f, f36 / 2.0f);
                            ((q85) view).b(s66Var, canvas, f35, f36, s66Var.y);
                            canvas.restore();
                            canvas2 = canvas;
                        }
                    }
                } else if (view.getAlpha() >= f10) {
                    ((w0b) view).b(canvas2, f9, f8, this.y);
                    f13 = f6;
                    s66Var = this;
                    i6 = i3;
                    i5 = i9;
                    f12 = f4;
                } else {
                    float f37 = f8;
                    float f38 = f9;
                    i5 = i9;
                    f12 = f4;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f38, f37, (int) (this.y * f2), 31);
                    float V13 = an.V1(f10, 0.9f, this.y);
                    canvas2.scale(V13, V13, f38 / 2.0f, f37 / 2.0f);
                    ((w0b) view).b(canvas2, f38, f37, this.y);
                    canvas2.restore();
                    f13 = f6;
                    s66Var = this;
                    i6 = i3;
                }
                float f39 = 1.0f - s66Var.y;
                arrayList = w66Var.Z;
                if (arrayList != null && !arrayList.isEmpty() && f39 > 0.0f) {
                    s66Var.getLocationInWindow(s66Var.J);
                    canvas2.save();
                    int i10 = i2;
                    canvas2.clipRect(i10, i10, view.getWidth(), view.getHeight());
                    float f40 = 1.0f / f7;
                    canvas2.scale(f40, f40, view.getWidth() / 2.0f, 0.0f);
                    canvas2.translate(-f11, -f13);
                    ArrayList arrayList2 = w66Var.Z;
                    size = arrayList2.size();
                    i7 = 0;
                    while (i7 < size) {
                        int i11 = i7 + 1;
                        View view2 = (View) arrayList2.get(i7);
                        if (!view2.isShown() || view2.getAlpha() <= 0.0f) {
                            i7 = i11;
                        } else {
                            view2.getLocationInWindow(s66Var.I);
                            canvas2.save();
                            canvas2.translate(r1[0] - r13[0], r1[1] - r13[1]);
                            canvas.saveLayerAlpha(0.0f, 0.0f, view2.getWidth(), view2.getHeight(), (int) (view2.getAlpha() * f39 * f2));
                            canvas2 = canvas;
                            view2.draw(canvas2);
                            canvas2.restore();
                            canvas2.restore();
                            i7 = i11;
                            f39 = f39;
                        }
                    }
                    canvas2.restore();
                }
                canvas2.restoreToCount(save);
                if (i4 != 0) {
                    float f41 = (w66Var.W - f13) / f7;
                    float f42 = (w66Var.f0 - f13) / f7;
                    if (f12 > 0.0f) {
                        float height2 = view.getHeight() - f42;
                        if (height2 > 0.0f || f41 > 0.0f) {
                            if (s66Var.L == null) {
                                s66Var.L = new Paint(1);
                                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
                                s66Var.M = linearGradient;
                                s66Var.L.setShader(linearGradient);
                                s66Var.L.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                            }
                            s66Var.L.setAlpha((int) (f12 * f2));
                            float M3 = an.M(16.0f) / f7;
                            float M4 = an.M(56.0f) / f7;
                            Matrix matrix = s66Var.N;
                            if (height2 > 0.0f) {
                                float min = Math.min(M4, height2);
                                matrix.reset();
                                matrix.postScale(1.0f, Math.max(1.0f, min));
                                float f43 = f42 - min;
                                matrix.postTranslate(0.0f, f43);
                                s66Var.M.setLocalMatrix(matrix);
                                canvas2.drawRect(-M3, f43, view.getWidth() + M3, view.getHeight() + M3, s66Var.L);
                                f17 = 0.0f;
                            } else {
                                f17 = 0.0f;
                            }
                            if (f41 > f17) {
                                float min2 = Math.min(M4, f41);
                                matrix.reset();
                                matrix.postScale(1.0f, -Math.max(1.0f, min2));
                                float f44 = f41 + min2;
                                matrix.postTranslate(f17, f44);
                                s66Var.M.setLocalMatrix(matrix);
                                float f45 = -M3;
                                canvas.drawRect(f45, f45, view.getWidth() + M3, f44, s66Var.L);
                                canvas2 = canvas;
                            } else {
                                canvas2 = canvas;
                            }
                        }
                    }
                    canvas2.restoreToCount(i5);
                }
                if (s66Var.a) {
                    canvas2.restore();
                }
                canvas2.restore();
                if (i6 < 0) {
                    if (s66Var.K == null) {
                        Paint paint4 = new Paint(1);
                        s66Var.K = paint4;
                        paint4.setColor(-16777216);
                        s66Var.K.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    s66Var.K.setAlpha((int) (f * f2));
                    canvas2.drawPath(s66Var.H, s66Var.K);
                    canvas2.restoreToCount(i6);
                    return;
                }
                return;
            }
        } else if (f >= f3 && a()) {
            int i12 = Build.VERSION.SDK_INT;
            Path path3 = this.H;
            if (i12 >= 26) {
                canvas2.clipOutPath(path3);
            } else {
                canvas2.clipPath(path3, Region.Op.DIFFERENCE);
            }
        }
        i2 = 0;
        if (this.a) {
        }
        if (w66Var.S) {
        }
        if (w66Var.U != 0) {
        }
        width = view.getWidth();
        height = view.getHeight();
        float f232 = height;
        float f242 = width;
        if (w66Var.S) {
        }
        if (i4 == 0) {
        }
        drawable = w66Var.g;
        if (drawable != null) {
        }
        int save2 = canvas2.save();
        if (w66Var.k <= 0) {
        }
        this.r.rewind();
        z = view instanceof v66;
        RectF rectF22 = this.s;
        if (z) {
        }
        RectF rectF32 = an.P;
        float f272 = -rect.left;
        float f282 = rectF22.left + f272;
        float f292 = w66Var.k * this.y;
        float f302 = -rect.top;
        rectF32.set(f282 + f292, rectF22.top + f302 + f292, (f272 + rectF22.right) - f292, (f302 + rectF22.bottom) - f292);
        Path path22 = this.r;
        float f312 = w66Var.l;
        boolean z32 = this.a;
        path22.addRoundRect(rectF32, (!z32 ? f10 : this.y) * f312, f312 * (!z32 ? f10 : this.y), Path.Direction.CW);
        canvas2.clipPath(this.r);
        if (view instanceof w0b) {
        }
        float f392 = 1.0f - s66Var.y;
        arrayList = w66Var.Z;
        if (arrayList != null) {
            s66Var.getLocationInWindow(s66Var.J);
            canvas2.save();
            int i102 = i2;
            canvas2.clipRect(i102, i102, view.getWidth(), view.getHeight());
            float f402 = 1.0f / f7;
            canvas2.scale(f402, f402, view.getWidth() / 2.0f, 0.0f);
            canvas2.translate(-f11, -f13);
            ArrayList arrayList22 = w66Var.Z;
            size = arrayList22.size();
            i7 = 0;
            while (i7 < size) {
            }
            canvas2.restore();
        }
        canvas2.restoreToCount(save2);
        if (i4 != 0) {
        }
        if (s66Var.a) {
        }
        canvas2.restore();
        if (i6 < 0) {
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        w66 w66Var = this.O;
        rn0.d(w66Var.n, this);
        ViewGroup viewGroup = w66Var.H;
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
