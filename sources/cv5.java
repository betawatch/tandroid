// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cv5 extends View {
    public final int[] E;
    public final int[] F;
    public final /* synthetic */ gv5 G;
    public final Bitmap a;
    public final Paint b;
    public Bitmap c;
    public final Paint d;
    public final float e;
    public final float f;
    public final int h;
    private final Path n;
    public final RectF r;
    public float s;
    public float w;
    public float x;
    private final Path y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv5(gv5 gv5Var, Context context) {
        super(context);
        float f;
        this.G = gv5Var;
        this.n = new Path();
        this.r = new RectF();
        this.y = new Path();
        this.E = new int[2];
        this.F = new int[2];
        View view = gv5Var.f;
        Rect rect = gv5Var.E;
        if (view == null || !(view.getParent() instanceof View)) {
            this.e = 0.0f;
            this.f = 0.0f;
        } else {
            this.e = view.getY() + ((View) view.getParent()).getY();
            if (gv5Var.Q) {
                f = Math.min(gl.M(68.0f), Math.max(0.0f, view.getY() + ((View) view.getParent()).getY() + view.getHeight()));
            } else {
                f = 0.0f;
            }
            this.f = f;
        }
        byte b = 0;
        this.h = en2.o(0, gv5Var.s);
        if (gv5Var.t && (view instanceof mdc) && (gv5Var.c instanceof ProfileActivity)) {
            this.b = new Paint(3);
            Bitmap createBitmap = Bitmap.createBitmap(rect.width() + view.getWidth(), rect.height() + view.getHeight(), Bitmap.Config.ARGB_8888);
            this.a = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(rect.left, rect.top);
            view.draw(canvas);
        } else {
            this.b = null;
            this.a = null;
        }
        if (gv5Var.u || gv5Var.v) {
            this.d = new Paint(3);
            view.setAlpha(0.0f);
            ViewGroup viewGroup = gv5Var.b;
            vu4 vu4Var = new vu4((Object) this, (byte) 12);
            if (viewGroup == null) {
                ww9.d(vu4Var);
            } else {
                int i = ww9.P;
                gl.k2(new tw9(viewGroup, vu4Var, b), 15.0f);
            }
        }
    }

    public final /* synthetic */ void a(float f, float f2, Path path) {
        this.y.addPath(path, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0259, code lost:
    
        if (r8 != 0.0f) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v40, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        ?? r19;
        float f4;
        float f5;
        float f6;
        float width;
        int height;
        int[] iArr;
        int[] iArr2;
        float f7;
        int[] iArr3;
        cv5 cv5Var;
        int[] iArr4;
        Canvas canvas2 = canvas;
        gv5 gv5Var = this.G;
        float[] fArr = gv5Var.o;
        ?? r10 = gv5Var.f;
        Rect rect = gv5Var.E;
        super.onDraw(canvas);
        float f8 = 255.0f;
        float f9 = 0.0f;
        if (this.c != null) {
            canvas2.save();
            float max = Math.max(getWidth() / this.c.getWidth(), getHeight() / this.c.getHeight());
            canvas2.scale(max, max);
            int i = (int) (this.x * 255.0f);
            Paint paint = this.d;
            paint.setAlpha(i);
            canvas2.drawBitmap(this.c, 0.0f, 0.0f, paint);
            canvas2.restore();
        } else {
            canvas2.drawColor(pqb.p1(this.x, this.h));
        }
        if (gv5Var.t) {
            float f10 = this.e;
            Bitmap bitmap = this.a;
            boolean z = true;
            if (bitmap != null && (r10.getParent() instanceof View)) {
                canvas2.save();
                if (f10 < 1.0f) {
                    canvas2.clipRect(-rect.left, (((-rect.top) + fArr[1]) - (f10 * (gv5Var.u ? 1.0f - this.x : 1.0f))) + 1.0f, getMeasuredWidth() + rect.right, getMeasuredHeight() + rect.bottom);
                }
                if (gv5Var.Q) {
                    gv5.D(r10, gv5Var.b, fArr);
                    canvas2.translate(gl.S1(fArr[0], this.s, this.x), gl.S1(fArr[1], this.w, this.x));
                } else {
                    canvas2.translate(fArr[0], fArr[1]);
                }
                Drawable drawable = gv5Var.g;
                if (drawable != null) {
                    if (drawable.getIntrinsicWidth() <= 0 || gv5Var.g.getIntrinsicHeight() <= 0) {
                        gv5Var.g.setBounds(-rect.left, -rect.top, r10.getWidth() + rect.right, r10.getHeight() + rect.bottom);
                    } else {
                        gv5Var.g.setBounds((((r10.getWidth() + rect.right) - gv5Var.g.getIntrinsicWidth()) / 2) + (-rect.left), (((r10.getHeight() + rect.bottom) - gv5Var.g.getIntrinsicHeight()) / 2) + (-rect.top), ((gv5Var.g.getIntrinsicWidth() + (r10.getWidth() + rect.right)) / 2) + (-rect.left), ((gv5Var.g.getIntrinsicHeight() + (r10.getHeight() + rect.bottom)) / 2) + (-rect.top));
                    }
                    gv5Var.g.draw(canvas2);
                }
                if (gv5Var.k > 0 || gv5Var.l > 0) {
                    this.n.rewind();
                    RectF rectF = gl.P;
                    float f11 = -rect.left;
                    float f12 = gv5Var.k;
                    rectF.set((this.x * f12) + f11, (getAlpha() * f12) + (-rect.top), (bitmap.getWidth() + (-rect.left)) - (getAlpha() * gv5Var.k), (bitmap.getHeight() + (-rect.top)) - (getAlpha() * gv5Var.k));
                    Path path = this.n;
                    float f13 = gv5Var.l * this.x;
                    path.addRoundRect(rectF, f13, f13, Path.Direction.CW);
                    canvas2.clipPath(this.n);
                }
                Paint paint2 = this.b;
                paint2.setAlpha(ep7.d4);
                canvas2.drawBitmap(bitmap, -rect.left, -rect.top, paint2);
                canvas2.restore();
                return;
            }
            if (r10 == 0 || !(r10.getParent() instanceof View)) {
                return;
            }
            canvas2.save();
            ArrayList arrayList = gv5Var.W;
            int[] iArr5 = this.F;
            int[] iArr6 = this.E;
            if (arrayList != null) {
                this.y.rewind();
                getLocationInWindow(iArr5);
                ArrayList arrayList2 = gv5Var.W;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    float f14 = f8;
                    ?? r11 = (View) obj;
                    if (!r11.isShown() || r11.getAlpha() <= f9) {
                        f8 = f14;
                    } else {
                        r11.getLocationInWindow(iArr6);
                        boolean z2 = z;
                        ((dv5) r11).e(new bv5(this, iArr6[0] - iArr5[0], iArr6[z2 ? 1 : 0] - iArr5[z2 ? 1 : 0], (byte) 0));
                        f9 = f9;
                        f8 = f14;
                        z = z2 ? 1 : 0;
                    }
                }
                f = f8;
                boolean z3 = z;
                r19 = z3;
                if (!this.y.isEmpty()) {
                    int i3 = Build.VERSION.SDK_INT;
                    Path path2 = this.y;
                    if (i3 >= 26) {
                        canvas2.clipOutPath(path2);
                        r19 = z3;
                    } else {
                        canvas2.clipPath(path2, Region.Op.DIFFERENCE);
                        r19 = z3;
                    }
                }
            } else {
                f = 255.0f;
                boolean z4 = true;
                float f15 = this.f;
                if (f10 >= 1.0f) {
                    r19 = z4;
                }
                if (gv5Var.Q) {
                    canvas2.clipRect(-rect.left, gl.S1((((-rect.top) + fArr[1]) - (f10 * (gv5Var.u ? 1.0f - this.x : 1.0f))) + 1.0f, 0.0f, this.x), getMeasuredWidth() + rect.right, uv6.B(1.0f, this.x, f15, getMeasuredHeight() + rect.bottom));
                    r19 = z4;
                } else {
                    float f16 = -rect.left;
                    float f17 = (-rect.top) + fArr[1];
                    if (gv5Var.u) {
                        f2 = 1.0f;
                        f3 = 1.0f - this.x;
                    } else {
                        f2 = 1.0f;
                        f3 = 1.0f;
                    }
                    canvas2.clipRect(f16, (f17 - (f10 * f3)) + f2, getMeasuredWidth() + rect.right, getMeasuredHeight() + rect.bottom);
                    r19 = z4;
                }
            }
            float f18 = this.x;
            if (gv5Var.Q) {
                gv5.D(r10, gv5Var.b, fArr);
                f4 = gl.S1(fArr[0], this.s, f18);
                f5 = gl.S1(fArr[r19], this.w, f18);
                float S1 = gl.S1(1.0f, gv5Var.Z, f18);
                canvas2.translate(f4, f5);
                if (S1 != 1.0f) {
                    canvas2.scale(S1, S1, r10.getWidth() / 2.0f, 0.0f);
                }
                f6 = S1;
            } else {
                f4 = fArr[0];
                f5 = fArr[r19];
                canvas2.translate(f4, f5);
                f6 = 1.0f;
            }
            float f19 = f5;
            float f20 = f4;
            if (gv5Var.S == 0 || gv5Var.T == 0) {
                width = r10.getWidth();
                height = r10.getHeight();
            } else {
                width = gl.V1(f18, r10.getWidth(), gv5Var.S);
                height = gl.V1(f18, r10.getHeight(), gv5Var.T);
            }
            float f21 = height;
            float f22 = width;
            Drawable drawable2 = gv5Var.g;
            if (drawable2 != null) {
                if (drawable2.getIntrinsicWidth() <= 0 || gv5Var.g.getIntrinsicHeight() <= 0) {
                    iArr = iArr5;
                    iArr2 = iArr6;
                    f7 = 2.0f;
                    gv5Var.g.setBounds(-rect.left, -rect.top, r10.getWidth() + rect.right, r10.getHeight() + rect.bottom);
                } else {
                    f7 = 2.0f;
                    iArr = iArr5;
                    iArr2 = iArr6;
                    gv5Var.g.setBounds((((r10.getWidth() + rect.right) - gv5Var.g.getIntrinsicWidth()) / 2) + (-rect.left), (((r10.getHeight() + rect.bottom) - gv5Var.g.getIntrinsicHeight()) / 2) + (-rect.top), ((gv5Var.g.getIntrinsicWidth() + (r10.getWidth() + rect.right)) / 2) + (-rect.left), ((gv5Var.g.getIntrinsicHeight() + (r10.getHeight() + rect.bottom)) / 2) + (-rect.top));
                }
                gv5Var.g.setAlpha((int) (this.x * f));
                if (Build.VERSION.SDK_INT >= 29) {
                    Drawable drawable3 = gv5Var.g;
                    if (drawable3 instanceof ShapeDrawable) {
                        Paint paint3 = ((ShapeDrawable) drawable3).getPaint();
                        paint3.setShadowLayer(paint3.getShadowLayerRadius(), paint3.getShadowLayerDx(), paint3.getShadowLayerDy(), pqb.p1(this.x, gv5Var.h));
                    }
                }
                gv5Var.g.draw(canvas2);
            } else {
                iArr = iArr5;
                iArr2 = iArr6;
                f7 = 2.0f;
            }
            if (gv5Var.k > 0 || gv5Var.l > 0) {
                this.n.rewind();
                boolean z5 = r10 instanceof fv5;
                RectF rectF2 = this.r;
                if (z5) {
                    ((fv5) r10).e(rectF2);
                } else {
                    rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                }
                RectF rectF3 = gl.P;
                float f23 = -rect.left;
                float f24 = rectF2.left + f23;
                float f25 = gv5Var.k * this.x;
                float f26 = -rect.top;
                rectF3.set(f24 + f25, rectF2.top + f26 + f25, (f23 + rectF2.right) - f25, (f26 + rectF2.bottom) - f25);
                Path path3 = this.n;
                float f27 = gv5Var.l * this.x;
                path3.addRoundRect(rectF3, f27, f27, Path.Direction.CW);
                canvas2.clipPath(this.n);
            }
            if (r10 instanceof vla) {
                if (r10.getAlpha() >= 1.0f) {
                    ((vla) r10).a(canvas2, f22, f21, this.x);
                    cv5Var = this;
                    iArr3 = iArr;
                } else {
                    iArr3 = iArr;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f22, f21, (int) (this.x * f), 31);
                    float S12 = gl.S1(1.0f, 0.9f, this.x);
                    canvas2.scale(S12, S12, f22 / f7, f21 / f7);
                    ((vla) r10).a(canvas2, f22, f21, this.x);
                    canvas2.restore();
                    cv5Var = this;
                }
                iArr4 = iArr2;
            } else {
                iArr3 = iArr;
                if (!(r10 instanceof py4) || gv5Var.S == 0 || gv5Var.T == 0) {
                    cv5Var = this;
                    iArr4 = iArr2;
                    if (!gv5Var.Q || gv5Var.Y) {
                        canvas2 = canvas;
                        canvas2.save();
                    } else {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, r10.getWidth(), r10.getHeight(), (int) (cv5Var.x * f), 31);
                    }
                    if (r10 instanceof fv5) {
                        ((fv5) r10).f(canvas2, cv5Var.x);
                    } else {
                        canvas2.translate(-r10.getScrollX(), -r10.getScrollY());
                        r10.draw(canvas2);
                    }
                    canvas2.restore();
                } else if (r10.getAlpha() >= 1.0f) {
                    iArr4 = iArr2;
                    ((py4) r10).b(this, canvas, f22, f21, this.x);
                    canvas2 = canvas;
                    cv5Var = this;
                } else {
                    cv5Var = this;
                    iArr4 = iArr2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, f22, f21, (int) (cv5Var.x * f), 31);
                    float S13 = gl.S1(1.0f, 0.9f, cv5Var.x);
                    canvas.scale(S13, S13, f22 / f7, f21 / f7);
                    ((py4) r10).b(cv5Var, canvas, f22, f21, cv5Var.x);
                    canvas.restore();
                    canvas2 = canvas;
                }
            }
            float f28 = 1.0f - cv5Var.x;
            ArrayList arrayList3 = gv5Var.X;
            if (arrayList3 != null && !arrayList3.isEmpty() && f28 > 0.0f) {
                cv5Var.getLocationInWindow(iArr3);
                canvas2.save();
                canvas2.clipRect(0, 0, r10.getWidth(), r10.getHeight());
                float f29 = 1.0f / f6;
                canvas2.scale(f29, f29, r10.getWidth() / f7, 0.0f);
                canvas2.translate(-f20, -f19);
                ArrayList arrayList4 = gv5Var.X;
                int size2 = arrayList4.size();
                int i4 = 0;
                while (i4 < size2) {
                    int i5 = i4 + 1;
                    View view = (View) arrayList4.get(i4);
                    if (view.isShown() && view.getAlpha() > 0.0f) {
                        view.getLocationInWindow(iArr4);
                        canvas2.save();
                        canvas2.translate(iArr4[0] - iArr3[0], iArr4[r19] - iArr3[r19]);
                        canvas2.saveLayerAlpha(0.0f, 0.0f, view.getWidth(), view.getHeight(), (int) (view.getAlpha() * f28 * f));
                        view.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                    i4 = i5;
                }
                canvas2.restore();
            }
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        gv5 gv5Var = this.G;
        uk0.c(gv5Var.n, this);
        ViewGroup viewGroup = gv5Var.F;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    public void setProgress(float f) {
        if (this.x == f) {
            return;
        }
        this.x = f;
        invalidate();
    }
}
