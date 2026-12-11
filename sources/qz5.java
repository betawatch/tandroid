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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qz5 extends View {
    private final Path E;
    public final int[] F;
    public final int[] G;
    public Paint H;
    public Paint I;
    public LinearGradient J;
    public final Matrix K;
    public final /* synthetic */ uz5 L;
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
    public qz5(uz5 uz5Var, Context context) {
        super(context);
        float f;
        this.L = uz5Var;
        this.r = new Path();
        this.s = new RectF();
        this.E = new Path();
        this.F = new int[2];
        this.G = new int[2];
        this.K = new Matrix();
        View view = uz5Var.f;
        Rect rect = uz5Var.G;
        if (view == null || !(view.getParent() instanceof View)) {
            this.f = 0.0f;
            this.h = 0.0f;
        } else {
            this.f = view.getY() + ((View) view.getParent()).getY();
            if (uz5Var.S) {
                f = Math.min(am.M(68.0f), Math.max(0.0f, view.getY() + ((View) view.getParent()).getY() + view.getHeight()));
            } else {
                f = 0.0f;
            }
            this.h = f;
        }
        this.n = vo2.o(0, uz5Var.s);
        byte b = 3;
        if (uz5Var.t && (view instanceof ajc) && (uz5Var.c instanceof ProfileActivity)) {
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
        if (uz5Var.u || uz5Var.v) {
            this.e = new Paint(3);
            view.setAlpha(0.0f);
            ViewGroup viewGroup = uz5Var.b;
            qx4 qx4Var = new qx4((Object) this, (byte) 13);
            if (viewGroup == null) {
                a2a.d(qx4Var);
            } else {
                int i = a2a.P;
                am.m2(new yn9(viewGroup, qx4Var, b), 15.0f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a() {
        this.E.rewind();
        getLocationInWindow(this.G);
        ArrayList arrayList = this.L.Y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view.isShown() && view.getAlpha() > 0.0f) {
                view.getLocationInWindow(this.F);
                ((rz5) view).d(new pz5(this, r7[0] - r0[0], r7[1] - r0[1], (byte) 0));
            }
        }
        return !this.E.isEmpty();
    }

    public final /* synthetic */ void b(float f, float f2, Path path) {
        this.E.addPath(path, f, f2);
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
        qz5 qz5Var;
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
        uz5 uz5Var = this.L;
        float[] fArr = uz5Var.o;
        View view = uz5Var.f;
        Rect rect = uz5Var.G;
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
            canvas2.drawColor(jwb.r1(this.y, this.n));
        }
        if (!uz5Var.t) {
            return;
        }
        float f18 = this.f;
        Bitmap bitmap = this.b;
        if (bitmap != null && (view.getParent() instanceof View)) {
            canvas2.save();
            if (f18 < 1.0f) {
                canvas2.clipRect(-rect.left, (((-rect.top) + fArr[1]) - (f18 * (uz5Var.u ? 1.0f - this.y : 1.0f))) + 1.0f, getMeasuredWidth() + rect.right, getMeasuredHeight() + rect.bottom);
            }
            if (uz5Var.S) {
                uz5.D(view, uz5Var.b, fArr);
                canvas2.translate(am.U1(fArr[0], this.w, this.y), am.U1(fArr[1], this.x, this.y));
            } else {
                canvas2.translate(fArr[0], fArr[1]);
            }
            Drawable drawable2 = uz5Var.g;
            if (drawable2 != null) {
                if (drawable2.getIntrinsicWidth() <= 0 || uz5Var.g.getIntrinsicHeight() <= 0) {
                    uz5Var.g.setBounds(-rect.left, -rect.top, view.getWidth() + rect.right, view.getHeight() + rect.bottom);
                } else {
                    uz5Var.g.setBounds((((view.getWidth() + rect.right) - uz5Var.g.getIntrinsicWidth()) / 2) + (-rect.left), (((view.getHeight() + rect.bottom) - uz5Var.g.getIntrinsicHeight()) / 2) + (-rect.top), ((uz5Var.g.getIntrinsicWidth() + (view.getWidth() + rect.right)) / 2) + (-rect.left), ((uz5Var.g.getIntrinsicHeight() + (view.getHeight() + rect.bottom)) / 2) + (-rect.top));
                }
                uz5Var.g.draw(canvas2);
            }
            if (uz5Var.k > 0 || uz5Var.l > 0) {
                this.r.rewind();
                RectF rectF = am.P;
                float f19 = -rect.left;
                float f20 = uz5Var.k;
                rectF.set((this.y * f20) + f19, (getAlpha() * f20) + (-rect.top), (bitmap.getWidth() + (-rect.left)) - (getAlpha() * uz5Var.k), (bitmap.getHeight() + (-rect.top)) - (getAlpha() * uz5Var.k));
                Path path = this.r;
                float f21 = uz5Var.l * this.y;
                path.addRoundRect(rectF, f21, f21, Path.Direction.CW);
                canvas2.clipPath(this.r);
            }
            Paint paint2 = this.c;
            paint2.setAlpha(ru7.d4);
            canvas2.drawBitmap(bitmap, -rect.left, -rect.top, paint2);
            canvas2.restore();
            return;
        }
        if (view == 0 || !(view.getParent() instanceof View)) {
            return;
        }
        if (uz5Var.Y == null) {
            f = 0.0f;
        } else if (uz5Var.S) {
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
        if (uz5Var.Y == null) {
            float f22 = this.h;
            if (f18 < f3 || f22 != 0.0f) {
                if (uz5Var.S) {
                    i2 = 0;
                    canvas2.clipRect(-rect.left, am.U1((((-rect.top) + fArr[1]) - (f18 * (uz5Var.u ? f3 - this.y : f3))) + f3, 0.0f, this.y), getMeasuredWidth() + rect.right, xz6.B(f3, this.y, f22, getMeasuredHeight() + rect.bottom));
                } else {
                    i2 = 0;
                    canvas2.clipRect(-rect.left, (((-rect.top) + fArr[1]) - (f18 * (uz5Var.u ? f3 - this.y : f3))) + f3, getMeasuredWidth() + rect.right, getMeasuredHeight() + rect.bottom);
                }
                if (this.a) {
                    i3 = i;
                    f4 = this.y;
                } else {
                    i3 = i;
                    canvas2.saveLayerAlpha(-rect.left, -rect.top, getWidth() + rect.right, getHeight() + rect.bottom, (int) (this.y * f2));
                    f4 = f3;
                }
                if (uz5Var.S) {
                    f5 = fArr[i2];
                    f6 = fArr[1];
                    canvas2.translate(f5, f6);
                    f7 = f3;
                } else {
                    uz5.D(view, uz5Var.b, fArr);
                    f5 = am.U1(fArr[i2], this.w, f4);
                    f6 = am.U1(fArr[1], this.x - uz5Var.e0, f4);
                    float U1 = am.U1(f3, uz5Var.b0, f4);
                    canvas2.translate(f5, f6);
                    if (U1 != f3) {
                        canvas2.scale(U1, U1, view.getWidth() / 2.0f, 0.0f);
                    }
                    f7 = U1;
                }
                if (uz5Var.U != 0 || uz5Var.V == 0) {
                    width = view.getWidth();
                    height = view.getHeight();
                } else {
                    width = am.X1(f4, view.getWidth(), uz5Var.U);
                    height = am.X1(f4, view.getHeight(), uz5Var.V);
                }
                float f23 = height;
                float f24 = width;
                i4 = (uz5Var.S || uz5Var.d0 <= 0.0f) ? i2 : 1;
                if (i4 == 0) {
                    float M = am.M(16.0f) / f7;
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
                drawable = uz5Var.g;
                if (drawable != null) {
                    if (drawable.getIntrinsicWidth() <= 0 || uz5Var.g.getIntrinsicHeight() <= 0) {
                        uz5Var.g.setBounds(-rect.left, -rect.top, view.getWidth() + rect.right, view.getHeight() + rect.bottom);
                    } else {
                        uz5Var.g.setBounds((((view.getWidth() + rect.right) - uz5Var.g.getIntrinsicWidth()) / 2) + (-rect.left), (((view.getHeight() + rect.bottom) - uz5Var.g.getIntrinsicHeight()) / 2) + (-rect.top), ((uz5Var.g.getIntrinsicWidth() + (view.getWidth() + rect.right)) / 2) + (-rect.left), ((uz5Var.g.getIntrinsicHeight() + (view.getHeight() + rect.bottom)) / 2) + (-rect.top));
                    }
                    uz5Var.g.setAlpha((int) ((this.a ? f10 : this.y) * f2));
                    if (Build.VERSION.SDK_INT >= 29) {
                        Drawable drawable3 = uz5Var.g;
                        if (drawable3 instanceof ShapeDrawable) {
                            Paint paint3 = ((ShapeDrawable) drawable3).getPaint();
                            paint3.setShadowLayer(paint3.getShadowLayerRadius(), paint3.getShadowLayerDx(), paint3.getShadowLayerDy(), jwb.r1(this.y, uz5Var.h));
                        }
                    }
                    uz5Var.g.draw(canvas2);
                }
                int save = canvas2.save();
                if (uz5Var.k <= 0 || uz5Var.l > 0) {
                    this.r.rewind();
                    z = view instanceof tz5;
                    RectF rectF2 = this.s;
                    if (z) {
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                    } else {
                        ((tz5) view).d(rectF2);
                    }
                    RectF rectF3 = am.P;
                    float f27 = -rect.left;
                    float f28 = rectF2.left + f27;
                    float f29 = uz5Var.k * this.y;
                    float f30 = -rect.top;
                    rectF3.set(f28 + f29, rectF2.top + f30 + f29, (f27 + rectF2.right) - f29, (f30 + rectF2.bottom) - f29);
                    Path path2 = this.r;
                    float f31 = uz5Var.l;
                    boolean z3 = this.a;
                    path2.addRoundRect(rectF3, (!z3 ? f10 : this.y) * f31, f31 * (!z3 ? f10 : this.y), Path.Direction.CW);
                    canvas2.clipPath(this.r);
                }
                if (view instanceof hra) {
                    float f32 = f9;
                    i5 = i9;
                    f12 = f4;
                    float f33 = f8;
                    if (!(view instanceof u25) || uz5Var.U == 0 || uz5Var.V == 0) {
                        f13 = f6;
                        qz5Var = this;
                        i6 = i3;
                        if (!uz5Var.S || uz5Var.a0) {
                            canvas2 = canvas;
                            canvas2.save();
                        } else {
                            canvas.saveLayerAlpha(0.0f, 0.0f, view.getWidth(), view.getHeight(), (int) (qz5Var.y * f2), 31);
                            canvas2 = canvas;
                        }
                        if (view instanceof tz5) {
                            ((tz5) view).e(canvas2, qz5Var.y);
                        } else {
                            canvas2.translate(-view.getScrollX(), -view.getScrollY());
                            view.draw(canvas2);
                        }
                        canvas2.restore();
                    } else {
                        u25 u25Var = (u25) view;
                        float f34 = this.y;
                        RectF rectF4 = uz5Var.L0;
                        if (!uz5Var.v || uz5Var.n == null) {
                            f14 = f32;
                            f15 = f33;
                            i6 = i3;
                            z2 = i2;
                        } else {
                            int M2 = am.M(8.0f);
                            if (uz5Var.K0 == null) {
                                f16 = f34;
                                r45 r45Var = uz5Var.n;
                                i6 = i3;
                                rm0 c = new tm0(r45Var, r45Var, r45Var).c(null, null, true);
                                jm0 jm0Var = uz5Var.x;
                                if (jm0Var == null) {
                                    jm0Var = o2e.k(uz5Var.d);
                                }
                                c.q(jm0Var);
                                c.r(M2);
                                c.T.e = true;
                                c.s(am.M(11.0f));
                                uz5Var.K0 = c;
                            } else {
                                f16 = f34;
                                i6 = i3;
                            }
                            int[] iArr = u25.x0;
                            rectF4.set(0.0f, 0.0f, f32, f33);
                            rectF4.inset(am.M(3.33f), am.M(4.0f));
                            f14 = f32;
                            f15 = f33;
                            uz5Var.K0.setBounds(((int) rectF4.left) - M2, ((int) rectF4.top) - M2, ((int) Math.ceil(rectF4.right)) + M2, ((int) Math.ceil(rectF4.bottom)) + M2);
                            uz5Var.K0.i(f11, f6);
                            uz5Var.K0.setAlpha((int) (f16 * f2));
                            uz5Var.K0.draw(canvas2);
                            z2 = 1;
                        }
                        u25Var.setLiftedOnGlass(z2);
                        if (view.getAlpha() >= 1.0f) {
                            f13 = f6;
                            ((u25) view).b(this, canvas2, f14, f15, this.y);
                            canvas2 = canvas;
                            qz5Var = this;
                        } else {
                            f13 = f6;
                            qz5Var = this;
                            float f35 = f14;
                            float f36 = f15;
                            canvas.saveLayerAlpha(0.0f, 0.0f, f35, f36, (int) (qz5Var.y * f2), 31);
                            float U12 = am.U1(1.0f, 0.9f, qz5Var.y);
                            canvas.scale(U12, U12, f35 / 2.0f, f36 / 2.0f);
                            ((u25) view).b(qz5Var, canvas, f35, f36, qz5Var.y);
                            canvas.restore();
                            canvas2 = canvas;
                        }
                    }
                } else if (view.getAlpha() >= f10) {
                    ((hra) view).a(canvas2, f9, f8, this.y);
                    f13 = f6;
                    qz5Var = this;
                    i6 = i3;
                    i5 = i9;
                    f12 = f4;
                } else {
                    float f37 = f8;
                    float f38 = f9;
                    i5 = i9;
                    f12 = f4;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f38, f37, (int) (this.y * f2), 31);
                    float U13 = am.U1(f10, 0.9f, this.y);
                    canvas2.scale(U13, U13, f38 / 2.0f, f37 / 2.0f);
                    ((hra) view).a(canvas2, f38, f37, this.y);
                    canvas2.restore();
                    f13 = f6;
                    qz5Var = this;
                    i6 = i3;
                }
                float f39 = 1.0f - qz5Var.y;
                arrayList = uz5Var.Z;
                if (arrayList != null && !arrayList.isEmpty() && f39 > 0.0f) {
                    qz5Var.getLocationInWindow(qz5Var.G);
                    canvas2.save();
                    int i10 = i2;
                    canvas2.clipRect(i10, i10, view.getWidth(), view.getHeight());
                    float f40 = 1.0f / f7;
                    canvas2.scale(f40, f40, view.getWidth() / 2.0f, 0.0f);
                    canvas2.translate(-f11, -f13);
                    ArrayList arrayList2 = uz5Var.Z;
                    size = arrayList2.size();
                    i7 = 0;
                    while (i7 < size) {
                        int i11 = i7 + 1;
                        View view2 = (View) arrayList2.get(i7);
                        if (!view2.isShown() || view2.getAlpha() <= 0.0f) {
                            i7 = i11;
                        } else {
                            view2.getLocationInWindow(qz5Var.F);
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
                    float f41 = (uz5Var.W - f13) / f7;
                    float f42 = (uz5Var.f0 - f13) / f7;
                    if (f12 > 0.0f) {
                        float height2 = view.getHeight() - f42;
                        if (height2 > 0.0f || f41 > 0.0f) {
                            if (qz5Var.I == null) {
                                qz5Var.I = new Paint(1);
                                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
                                qz5Var.J = linearGradient;
                                qz5Var.I.setShader(linearGradient);
                                qz5Var.I.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                            }
                            qz5Var.I.setAlpha((int) (f12 * f2));
                            float M3 = am.M(16.0f) / f7;
                            float M4 = am.M(56.0f) / f7;
                            Matrix matrix = qz5Var.K;
                            if (height2 > 0.0f) {
                                float min = Math.min(M4, height2);
                                matrix.reset();
                                matrix.postScale(1.0f, Math.max(1.0f, min));
                                float f43 = f42 - min;
                                matrix.postTranslate(0.0f, f43);
                                qz5Var.J.setLocalMatrix(matrix);
                                canvas2.drawRect(-M3, f43, view.getWidth() + M3, view.getHeight() + M3, qz5Var.I);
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
                                qz5Var.J.setLocalMatrix(matrix);
                                float f45 = -M3;
                                canvas.drawRect(f45, f45, view.getWidth() + M3, f44, qz5Var.I);
                                canvas2 = canvas;
                            } else {
                                canvas2 = canvas;
                            }
                        }
                    }
                    canvas2.restoreToCount(i5);
                }
                if (qz5Var.a) {
                    canvas2.restore();
                }
                canvas2.restore();
                if (i6 < 0) {
                    if (qz5Var.H == null) {
                        Paint paint4 = new Paint(1);
                        qz5Var.H = paint4;
                        paint4.setColor(-16777216);
                        qz5Var.H.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    qz5Var.H.setAlpha((int) (f * f2));
                    canvas2.drawPath(qz5Var.E, qz5Var.H);
                    canvas2.restoreToCount(i6);
                    return;
                }
                return;
            }
        } else if (f >= f3 && a()) {
            int i12 = Build.VERSION.SDK_INT;
            Path path3 = this.E;
            if (i12 >= 26) {
                canvas2.clipOutPath(path3);
            } else {
                canvas2.clipPath(path3, Region.Op.DIFFERENCE);
            }
        }
        i2 = 0;
        if (this.a) {
        }
        if (uz5Var.S) {
        }
        if (uz5Var.U != 0) {
        }
        width = view.getWidth();
        height = view.getHeight();
        float f232 = height;
        float f242 = width;
        if (uz5Var.S) {
        }
        if (i4 == 0) {
        }
        drawable = uz5Var.g;
        if (drawable != null) {
        }
        int save2 = canvas2.save();
        if (uz5Var.k <= 0) {
        }
        this.r.rewind();
        z = view instanceof tz5;
        RectF rectF22 = this.s;
        if (z) {
        }
        RectF rectF32 = am.P;
        float f272 = -rect.left;
        float f282 = rectF22.left + f272;
        float f292 = uz5Var.k * this.y;
        float f302 = -rect.top;
        rectF32.set(f282 + f292, rectF22.top + f302 + f292, (f272 + rectF22.right) - f292, (f302 + rectF22.bottom) - f292);
        Path path22 = this.r;
        float f312 = uz5Var.l;
        boolean z32 = this.a;
        path22.addRoundRect(rectF32, (!z32 ? f10 : this.y) * f312, f312 * (!z32 ? f10 : this.y), Path.Direction.CW);
        canvas2.clipPath(this.r);
        if (view instanceof hra) {
        }
        float f392 = 1.0f - qz5Var.y;
        arrayList = uz5Var.Z;
        if (arrayList != null) {
            qz5Var.getLocationInWindow(qz5Var.G);
            canvas2.save();
            int i102 = i2;
            canvas2.clipRect(i102, i102, view.getWidth(), view.getHeight());
            float f402 = 1.0f / f7;
            canvas2.scale(f402, f402, view.getWidth() / 2.0f, 0.0f);
            canvas2.translate(-f11, -f13);
            ArrayList arrayList22 = uz5Var.Z;
            size = arrayList22.size();
            i7 = 0;
            while (i7 < size) {
            }
            canvas2.restore();
        }
        canvas2.restoreToCount(save2);
        if (i4 != 0) {
        }
        if (qz5Var.a) {
        }
        canvas2.restore();
        if (i6 < 0) {
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        uz5 uz5Var = this.L;
        em0.d(uz5Var.n, this);
        ViewGroup viewGroup = uz5Var.H;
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
