// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class j63 extends FrameLayout implements xsb {
    public final Drawable a;
    public final Rect b;
    public final Paint c;
    public final int[] d;
    public final HashMap e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    private final Path w;
    public final /* synthetic */ k63 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j63(k63 k63Var, Context context) {
        super(context);
        this.x = k63Var;
        Rect rect = new Rect();
        this.b = rect;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new int[4];
        this.e = new HashMap();
        this.f = 0.0f;
        this.h = 0.0f;
        this.n = 1.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.w = new Path();
        Drawable mutate = context.getDrawable(R.drawable.reactions_bubble_shadow).mutate();
        this.a = mutate;
        int M = gl.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = etb.Ke;
        atb atbVar = k63Var.t;
        cub.x(this, mutate, i, atbVar, PorterDuff.Mode.MULTIPLY);
        if (k63Var.z == 2) {
            paint.setColor(yn2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(etb.v0(etb.G8, atbVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0451  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        HashMap hashMap;
        byte b;
        float f2;
        RectF rectF;
        float f3;
        RectF rectF2;
        byte b2;
        a99 a99Var;
        byte b3;
        a99 a99Var2;
        byte b4;
        float f4;
        ml mlVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        a99 a99Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        a99 a99Var4;
        RectF rectF7;
        ml mlVar2;
        int[] iArr;
        ml mlVar3;
        float f10;
        byte b6;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        o99 o99Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        k63 k63Var = this.x;
        RectF rectF8 = k63Var.f;
        byte b8 = k63Var.z;
        RectF rectF9 = k63Var.i;
        g63 g63Var = k63Var.m;
        a99 a99Var5 = k63Var.n;
        if (k63Var.l) {
            float i4 = Utilities.i(k63Var.j, 1.0f, 0.0f);
            RectF rectF10 = gl.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(a99Var5.x);
                rectF8.offset(k63Var.g, k63Var.h);
            }
            gl.W1(k63Var.j, rectF8, rectF10, rectF9);
            float S1 = gl.S1(k63Var.e, gl.M(b8 == 5 ? 20.0f : 8.0f), k63Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (a99Var5.getDelegate() != null && a99Var5.getDelegate().t())) {
                f = 1.0f;
                z89 delegate = a99Var5.getDelegate();
                float x = getX();
                j63 j63Var = k63Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.q(canvas, rectF9, S1, x, b8 == 1 ? j63Var.getY() - gl.m : j63Var.getY() + k63Var.c.getY(), or7.d4, true);
                canvas2 = canvas;
                rectF = rectF9;
            } else {
                int i5 = (int) (Utilities.i(i4 / 0.05f, 1.0f, 0.0f) * 255.0f);
                Drawable drawable = this.a;
                drawable.setAlpha(i5);
                int i6 = (int) rectF9.left;
                Rect rect = this.b;
                f = 1.0f;
                drawable.setBounds(i6 - rect.left, ((int) rectF9.top) - rect.top, ((int) rectF9.right) + rect.right, ((int) rectF9.bottom) + rect.bottom);
                ul0 ul0Var = k63Var.A;
                Paint paint = this.c;
                if (ul0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = gl.Q;
                    rectF10.round(rect2);
                    rect2.inset(-gl.M(8.0f), -gl.M(8.0f));
                    k63Var.A.setBounds(rect2);
                    k63Var.A.setAlpha(paint.getAlpha());
                    k63Var.A.s(S1);
                    k63Var.A.draw(canvas2);
                } else {
                    drawable.draw(canvas2);
                    canvas2.drawRoundRect(rectF9, S1, S1, paint);
                }
                rectF = rectF9;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                z = true;
            }
            if (a99Var5.S0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = a99Var5.S0.getY() + rectF.top;
                if (b8 == 3 || b8 == b) {
                    b7 = 5;
                } else {
                    b7 = 5;
                    if (b8 != 5) {
                        f20 = 0.0f;
                        canvas2.translate(f21, y - f20);
                        rectF2 = rectF8;
                        f3 = S1;
                        b2 = b7;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, a99Var5.S0.getMeasuredWidth(), a99Var5.S0.getMeasuredHeight(), (int) ((f - k63Var.j) * a99Var5.S0.getAlpha() * f2), 31);
                        a99Var5.S0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = a99Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = S1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, a99Var5.S0.getMeasuredWidth(), a99Var5.S0.getMeasuredHeight(), (int) ((f - k63Var.j) * a99Var5.S0.getAlpha() * f2), 31);
                a99Var5.S0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = S1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - a99Var5.x.width()) + (rectF.left - a99Var5.x.left);
            if (k63Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - a99Var5.x.height()) + (rectF.top - a99Var5.x.top));
                float max = (Math.max(0.25f, Math.min(a99Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                a99Var5.c(a99Var5.F * max, max, a99Var5.G * max, a99Var5.N0 == b2 ? or7.d4 : (int) nf4.z(1.0f, a99Var5.x0, Utilities.i(a99Var5.x0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                a99Var = a99Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                a99Var = a99Var5;
            }
            if (b8 == b3) {
                this.w.rewind();
                this.w.addRoundRect(rectF, f3, f3, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.w);
            }
            this.f = 0.0f;
            this.h = 0.0f;
            this.n = 1.0f;
            this.r = 0.0f;
            this.s = 0.0f;
            if (a99Var != null) {
                for (int childCount = g63Var.i0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (g63Var.i0.getChildAt(childCount) instanceof r5a) {
                        r5a r5aVar = (r5a) g63Var.i0.getChildAt(childCount);
                        if (r5aVar.E && (o99Var = r5aVar.y) != null) {
                            hashMap.put(o99Var, r5aVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, nf4.A(1.0f, k63Var.j, a99Var.d() + a99Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (g63Var.j0.getVisibility() == 0 ? g63Var.j0.getAlpha() : 0.0f), 1.0f - k63Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (g63Var.i0.getX() + g63Var.getX());
                int y2 = (int) (g63Var.i0.getY() + g63Var.getY());
                boolean z2 = g63Var.e0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (gl.M(36.0f) * k63Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, g63Var.i0.getMeasuredWidth() + y2, g63Var.i0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < a99Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? a99Var.A0 : a99Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        a99Var3 = a99Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof y89) {
                            y89 y89Var = (y89) childAt;
                            x89 x89Var = y89Var.a;
                            x89 x89Var2 = y89Var.b;
                            tp8 tp8Var = y89Var.f;
                            if (tp8Var != null) {
                                tp8Var.setAlpha(1.0f - k63Var.j);
                            }
                            r5a r5aVar2 = (r5a) hashMap.get(y89Var.e);
                            if (r5aVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= a99Var.b.getX();
                                    f10 = y3 - a99Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((g63Var.i0.getX() + (g63Var.getX() + r5aVar2.getX())) - x89Var2.getX()) - gl.M(1.0f);
                                float y4 = (g63Var.i0.getY() + (g63Var.h0.getY() + (g63Var.getY() + r5aVar2.getY()))) - x89Var2.getY();
                                float measuredWidth = r5aVar2.getMeasuredWidth();
                                if (r5aVar2.M) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float S12 = gl.S1(x3, f13, k63Var.j);
                                        float f24 = x3;
                                        float S13 = gl.S1(f10, f23, k63Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / x89Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = gl.S1(1.0f, measuredWidth2, k63Var.j);
                                        if (y89Var.E != 0) {
                                            f14 = gl.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (y89Var.x) {
                                            f14 = gl.M(6.0f);
                                            f15 = f14;
                                            f16 = f15;
                                            f17 = f16;
                                            canvas2.translate(S12, S13);
                                            canvas2.scale(f9, f9);
                                            if (this.f == 0.0f || this.h != 0.0f) {
                                                f18 = f14;
                                                rectF6 = rectF2;
                                            } else {
                                                rectF6 = rectF2;
                                                f18 = f14;
                                                this.f = gl.S1((rectF6.left + f24) - f13, 0.0f, k63Var.j);
                                                this.h = gl.S1((rectF6.top + f25) - f23, 0.0f, k63Var.j);
                                                this.n = gl.S1(1.0f / measuredWidth2, 1.0f, k63Var.j);
                                                this.r = f13;
                                                this.s = f23;
                                            }
                                            f6 = f18;
                                            f7 = f15;
                                            f5 = f16;
                                            f8 = f17;
                                        } else {
                                            f14 = 0.0f;
                                            f15 = 0.0f;
                                            f16 = 0.0f;
                                        }
                                        f17 = 0.0f;
                                        canvas2.translate(S12, S13);
                                        canvas2.scale(f9, f9);
                                        if (this.f == 0.0f) {
                                        }
                                        f18 = f14;
                                        rectF6 = rectF2;
                                        f6 = f18;
                                        f7 = f15;
                                        f5 = f16;
                                        f8 = f17;
                                    }
                                }
                                if (b8 == b6) {
                                    f11 = x4 - gl.M(0.33f);
                                    y4 -= gl.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = r5aVar2.M ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float S122 = gl.S1(x3, f13, k63Var.j);
                                float f242 = x3;
                                float S132 = gl.S1(f10, f232, k63Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / x89Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = gl.S1(1.0f, measuredWidth22, k63Var.j);
                                if (y89Var.E != 0) {
                                }
                                f17 = 0.0f;
                                canvas2.translate(S122, S132);
                                canvas2.scale(f9, f9);
                                if (this.f == 0.0f) {
                                }
                                f18 = f14;
                                rectF6 = rectF2;
                                f6 = f18;
                                f7 = f15;
                                f5 = f16;
                                f8 = f17;
                            } else {
                                i = i8;
                                rectF5 = rectF;
                                b5 = b8;
                                i3 = save;
                                hashMap2 = hashMap;
                                rectF6 = rectF2;
                                canvas2.translate(x89Var2.getX() + childAt.getX(), x89Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (r5aVar2 != null) {
                                if (r5aVar2.M) {
                                    float measuredWidth3 = y89Var.getMeasuredWidth() / f4;
                                    float measuredHeight = y89Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = y89Var.getMeasuredWidth() - gl.M(f4);
                                    float S14 = gl.S1(measuredWidth4, (r5aVar2.getMeasuredWidth() - gl.M(f4)) / f9, k63Var.j);
                                    RectF rectF11 = gl.P;
                                    float f28 = S14 / f4;
                                    rectF7 = rectF6;
                                    a99Var4 = a99Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float S15 = gl.S1(measuredWidth4 / f4, gl.M(4.0f), k63Var.j);
                                    canvas2.drawRoundRect(rectF11, S15, S15, g63Var.M);
                                } else {
                                    a99Var4 = a99Var;
                                    rectF7 = rectF6;
                                }
                                y89Var.y = false;
                                if (f5 == 0.0f) {
                                    y89Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = x89Var2.getImageReceiver();
                                    y89Var.a();
                                    vl vlVar = x89Var2.e;
                                    if (vlVar != null && (mlVar3 = vlVar.k) != null) {
                                        imageReceiver = mlVar3;
                                    }
                                    int[] iArr2 = imageReceiver.X0;
                                    int i9 = 0;
                                    while (true) {
                                        iArr = this.d;
                                        if (i9 >= 4) {
                                            break;
                                        }
                                        iArr[i9] = iArr2[i9];
                                        i9++;
                                    }
                                    imageReceiver.r0((int) gl.S1(f6, 0.0f, k63Var.j), (int) gl.S1(f7, 0.0f, k63Var.j), (int) gl.S1(f8, 0.0f, k63Var.j), (int) gl.S1(f5, 0.0f, k63Var.j));
                                    y89Var.draw(canvas2);
                                    imageReceiver.s0(iArr);
                                }
                                boolean z3 = z;
                                y89Var.y = z3;
                                if (!r5aVar2.b) {
                                    r5aVar2.b = z3;
                                    r5aVar2.invalidate();
                                }
                            } else {
                                a99Var4 = a99Var;
                                rectF7 = rectF6;
                                if (y89Var.r && x89Var2.getImageReceiver().y() == null) {
                                    float alpha = x89Var.getImageReceiver().getAlpha();
                                    x89Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    x89Var.draw(canvas2);
                                    x89Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    y89Var.a();
                                    ImageReceiver imageReceiver2 = x89Var2.getImageReceiver();
                                    vl vlVar2 = x89Var2.e;
                                    if (vlVar2 != null && (mlVar2 = vlVar2.k) != null) {
                                        imageReceiver2 = mlVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    x89Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (x89Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            a99Var3 = a99Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            a99Var3 = a99Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - a99Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - k63Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    a99Var = a99Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                a99Var2 = a99Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                a99Var2 = a99Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = k63Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    a99Var2.setSkipDraw(true);
                }
                k63Var.G++;
            }
            Paint paint2 = g63Var.Z1;
            f5a f5aVar = g63Var.i0;
            ImageReceiver imageReceiver3 = g63Var.W0;
            if (g63Var.T0 != null) {
                imageReceiver3.p0(this);
                r5a r5aVar3 = g63Var.T0;
                if (r5aVar3 != null) {
                    float f30 = g63Var.V0;
                    if (f30 != 1.0f && !g63Var.U0 && g63Var.i1) {
                        float f31 = f30 + 0.010666667f;
                        g63Var.V0 = f31;
                        if (f31 >= 1.0f) {
                            g63Var.V0 = 1.0f;
                            g6a g6aVar = g63Var.I;
                            if (g6aVar != null) {
                                boolean z4 = r5aVar3.s;
                                a99 a99Var6 = (a99) ((vr9) g6aVar).b;
                                if (z4) {
                                    a99Var6.i(r5aVar3, r5aVar3.y, true);
                                } else {
                                    long j = r5aVar3.e.documentId;
                                    o99 o99Var2 = new o99();
                                    o99Var2.g = j;
                                    o99Var2.h = j;
                                    a99Var6.i(r5aVar3, o99Var2, true);
                                }
                            }
                        }
                        r5a r5aVar4 = g63Var.T0;
                        f30 = g63Var.V0;
                        r5aVar4.H = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(g63Var.T0.getX() + f5aVar.getX(), g63Var.T0.getY() + f5aVar.getY() + g63Var.h0.getY());
                    paint2.setColor(etb.v0(etb.G8, g63Var.a1));
                    canvas2.drawRect(0.0f, 0.0f, g63Var.T0.getMeasuredWidth(), g63Var.T0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, g63Var.T0.getMeasuredWidth() / f4, g63Var.T0.getMeasuredHeight());
                    r5a r5aVar5 = g63Var.T0;
                    if (!r5aVar5.s) {
                        imageReceiver3 = r5aVar5.r;
                    }
                    vl vlVar3 = g63Var.X0;
                    if (vlVar3 != null && (mlVar = vlVar3.k) != null && mlVar.B()) {
                        imageReceiver3 = g63Var.X0.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.i0(0.0f, 0.0f, g63Var.T0.getMeasuredWidth(), g63Var.T0.getMeasuredHeight());
                        imageReceiver3.h(canvas2, null);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (k63Var.y != null) {
                invalidate();
            }
            Runnable runnable = rl5.c;
            if (runnable != null) {
                runnable.run();
                rl5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        k63 k63Var = this.x;
        a99 a99Var = k63Var.n;
        if (k63Var.z == 1 || !(a99Var == null || a99Var.getDelegate() == null || !a99Var.getDelegate().t())) {
            k63Var.m.g0.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0081  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        int i3;
        int M;
        int M2;
        k63 k63Var = this.x;
        a99 a99Var = k63Var.n;
        byte b = k63Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = a99Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = gl.M(12.0f) + (gl.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (gl.M(36.0f) << 3) + gl.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (a99Var.G0) {
                int ceil = (int) Math.ceil(k63Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = gl.M(8.0f) + (gl.M(36.0f) * ceil);
                } else {
                    M = gl.M(36.0f) << 3;
                    M2 = gl.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(gl.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = gl.M(36.0f) << 3;
        M2 = gl.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        Paint paint;
        try {
            k63 k63Var = this.x;
            if (k63Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(etb.v0(etb.G8, k63Var.t));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
