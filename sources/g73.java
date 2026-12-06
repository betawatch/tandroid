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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g73 extends FrameLayout implements kvb {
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
    public final /* synthetic */ h73 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g73(h73 h73Var, Context context) {
        super(context);
        this.x = h73Var;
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
        int M = ul.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = svb.Ke;
        nvb nvbVar = h73Var.t;
        qwb.x(this, mutate, i, nvbVar, PorterDuff.Mode.MULTIPLY);
        if (h73Var.z == 2) {
            paint.setColor(qo2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(svb.w0(svb.G8, nvbVar));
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
        ib9 ib9Var;
        byte b3;
        ib9 ib9Var2;
        byte b4;
        float f4;
        am amVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        ib9 ib9Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        ib9 ib9Var4;
        RectF rectF7;
        am amVar2;
        int[] iArr;
        am amVar3;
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
        wb9 wb9Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        h73 h73Var = this.x;
        RectF rectF8 = h73Var.f;
        byte b8 = h73Var.z;
        RectF rectF9 = h73Var.i;
        d73 d73Var = h73Var.m;
        ib9 ib9Var5 = h73Var.n;
        if (h73Var.l) {
            float i4 = Utilities.i(h73Var.j, 1.0f, 0.0f);
            RectF rectF10 = ul.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(ib9Var5.x);
                rectF8.offset(h73Var.g, h73Var.h);
            }
            ul.X1(h73Var.j, rectF8, rectF10, rectF9);
            float T1 = ul.T1(h73Var.e, ul.M(b8 == 5 ? 20.0f : 8.0f), h73Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (ib9Var5.getDelegate() != null && ib9Var5.getDelegate().E())) {
                f = 1.0f;
                hb9 delegate = ib9Var5.getDelegate();
                float x = getX();
                g73 g73Var = h73Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.v(canvas, rectF9, T1, x, b8 == 1 ? g73Var.getY() - ul.m : g73Var.getY() + h73Var.c.getY(), yt7.d4, true);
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
                lm0 lm0Var = h73Var.A;
                Paint paint = this.c;
                if (lm0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = ul.Q;
                    rectF10.round(rect2);
                    rect2.inset(-ul.M(8.0f), -ul.M(8.0f));
                    h73Var.A.setBounds(rect2);
                    h73Var.A.setAlpha(paint.getAlpha());
                    h73Var.A.s(T1);
                    h73Var.A.draw(canvas2);
                } else {
                    drawable.draw(canvas2);
                    canvas2.drawRoundRect(rectF9, T1, T1, paint);
                }
                rectF = rectF9;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                z = true;
            }
            if (ib9Var5.S0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = ib9Var5.S0.getY() + rectF.top;
                if (b8 == 3 || b8 == b) {
                    b7 = 5;
                } else {
                    b7 = 5;
                    if (b8 != 5) {
                        f20 = 0.0f;
                        canvas2.translate(f21, y - f20);
                        rectF2 = rectF8;
                        f3 = T1;
                        b2 = b7;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, ib9Var5.S0.getMeasuredWidth(), ib9Var5.S0.getMeasuredHeight(), (int) ((f - h73Var.j) * ib9Var5.S0.getAlpha() * f2), 31);
                        ib9Var5.S0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = ib9Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = T1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ib9Var5.S0.getMeasuredWidth(), ib9Var5.S0.getMeasuredHeight(), (int) ((f - h73Var.j) * ib9Var5.S0.getAlpha() * f2), 31);
                ib9Var5.S0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = T1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - ib9Var5.x.width()) + (rectF.left - ib9Var5.x.left);
            if (h73Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - ib9Var5.x.height()) + (rectF.top - ib9Var5.x.top));
                float max = (Math.max(0.25f, Math.min(ib9Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                ib9Var5.c(ib9Var5.F * max, max, ib9Var5.G * max, ib9Var5.N0 == b2 ? yt7.d4 : (int) xg4.z(1.0f, ib9Var5.x0, Utilities.i(ib9Var5.x0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                ib9Var = ib9Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                ib9Var = ib9Var5;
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
            if (ib9Var != null) {
                for (int childCount = d73Var.i0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (d73Var.i0.getChildAt(childCount) instanceof a8a) {
                        a8a a8aVar = (a8a) d73Var.i0.getChildAt(childCount);
                        if (a8aVar.E && (wb9Var = a8aVar.y) != null) {
                            hashMap.put(wb9Var, a8aVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, xg4.A(1.0f, h73Var.j, ib9Var.d() + ib9Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (d73Var.j0.getVisibility() == 0 ? d73Var.j0.getAlpha() : 0.0f), 1.0f - h73Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (d73Var.i0.getX() + d73Var.getX());
                int y2 = (int) (d73Var.i0.getY() + d73Var.getY());
                boolean z2 = d73Var.e0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (ul.M(36.0f) * h73Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, d73Var.i0.getMeasuredWidth() + y2, d73Var.i0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < ib9Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? ib9Var.A0 : ib9Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        ib9Var3 = ib9Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof gb9) {
                            gb9 gb9Var = (gb9) childAt;
                            fb9 fb9Var = gb9Var.a;
                            fb9 fb9Var2 = gb9Var.b;
                            yr8 yr8Var = gb9Var.f;
                            if (yr8Var != null) {
                                yr8Var.setAlpha(1.0f - h73Var.j);
                            }
                            a8a a8aVar2 = (a8a) hashMap.get(gb9Var.e);
                            if (a8aVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= ib9Var.b.getX();
                                    f10 = y3 - ib9Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((d73Var.i0.getX() + (d73Var.getX() + a8aVar2.getX())) - fb9Var2.getX()) - ul.M(1.0f);
                                float y4 = (d73Var.i0.getY() + (d73Var.h0.getY() + (d73Var.getY() + a8aVar2.getY()))) - fb9Var2.getY();
                                float measuredWidth = a8aVar2.getMeasuredWidth();
                                if (a8aVar2.M) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float T12 = ul.T1(x3, f13, h73Var.j);
                                        float f24 = x3;
                                        float T13 = ul.T1(f10, f23, h73Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / fb9Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = ul.T1(1.0f, measuredWidth2, h73Var.j);
                                        if (gb9Var.E != 0) {
                                            f14 = ul.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (gb9Var.x) {
                                            f14 = ul.M(6.0f);
                                            f15 = f14;
                                            f16 = f15;
                                            f17 = f16;
                                            canvas2.translate(T12, T13);
                                            canvas2.scale(f9, f9);
                                            if (this.f == 0.0f || this.h != 0.0f) {
                                                f18 = f14;
                                                rectF6 = rectF2;
                                            } else {
                                                rectF6 = rectF2;
                                                f18 = f14;
                                                this.f = ul.T1((rectF6.left + f24) - f13, 0.0f, h73Var.j);
                                                this.h = ul.T1((rectF6.top + f25) - f23, 0.0f, h73Var.j);
                                                this.n = ul.T1(1.0f / measuredWidth2, 1.0f, h73Var.j);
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
                                        canvas2.translate(T12, T13);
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
                                    f11 = x4 - ul.M(0.33f);
                                    y4 -= ul.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = a8aVar2.M ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float T122 = ul.T1(x3, f13, h73Var.j);
                                float f242 = x3;
                                float T132 = ul.T1(f10, f232, h73Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / fb9Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = ul.T1(1.0f, measuredWidth22, h73Var.j);
                                if (gb9Var.E != 0) {
                                }
                                f17 = 0.0f;
                                canvas2.translate(T122, T132);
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
                                canvas2.translate(fb9Var2.getX() + childAt.getX(), fb9Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (a8aVar2 != null) {
                                if (a8aVar2.M) {
                                    float measuredWidth3 = gb9Var.getMeasuredWidth() / f4;
                                    float measuredHeight = gb9Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = gb9Var.getMeasuredWidth() - ul.M(f4);
                                    float T14 = ul.T1(measuredWidth4, (a8aVar2.getMeasuredWidth() - ul.M(f4)) / f9, h73Var.j);
                                    RectF rectF11 = ul.P;
                                    float f28 = T14 / f4;
                                    rectF7 = rectF6;
                                    ib9Var4 = ib9Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float T15 = ul.T1(measuredWidth4 / f4, ul.M(4.0f), h73Var.j);
                                    canvas2.drawRoundRect(rectF11, T15, T15, d73Var.M);
                                } else {
                                    ib9Var4 = ib9Var;
                                    rectF7 = rectF6;
                                }
                                gb9Var.y = false;
                                if (f5 == 0.0f) {
                                    gb9Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = fb9Var2.getImageReceiver();
                                    gb9Var.a();
                                    jm jmVar = fb9Var2.e;
                                    if (jmVar != null && (amVar3 = jmVar.k) != null) {
                                        imageReceiver = amVar3;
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
                                    imageReceiver.r0((int) ul.T1(f6, 0.0f, h73Var.j), (int) ul.T1(f7, 0.0f, h73Var.j), (int) ul.T1(f8, 0.0f, h73Var.j), (int) ul.T1(f5, 0.0f, h73Var.j));
                                    gb9Var.draw(canvas2);
                                    imageReceiver.s0(iArr);
                                }
                                boolean z3 = z;
                                gb9Var.y = z3;
                                if (!a8aVar2.b) {
                                    a8aVar2.b = z3;
                                    a8aVar2.invalidate();
                                }
                            } else {
                                ib9Var4 = ib9Var;
                                rectF7 = rectF6;
                                if (gb9Var.r && fb9Var2.getImageReceiver().y() == null) {
                                    float alpha = fb9Var.getImageReceiver().getAlpha();
                                    fb9Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    fb9Var.draw(canvas2);
                                    fb9Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    gb9Var.a();
                                    ImageReceiver imageReceiver2 = fb9Var2.getImageReceiver();
                                    jm jmVar2 = fb9Var2.e;
                                    if (jmVar2 != null && (amVar2 = jmVar2.k) != null) {
                                        imageReceiver2 = amVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    fb9Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (fb9Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            ib9Var3 = ib9Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            ib9Var3 = ib9Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - ib9Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - h73Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    ib9Var = ib9Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                ib9Var2 = ib9Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                ib9Var2 = ib9Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = h73Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    ib9Var2.setSkipDraw(true);
                }
                h73Var.G++;
            }
            Paint paint2 = d73Var.Z1;
            o7a o7aVar = d73Var.i0;
            ImageReceiver imageReceiver3 = d73Var.W0;
            if (d73Var.T0 != null) {
                imageReceiver3.p0(this);
                a8a a8aVar3 = d73Var.T0;
                if (a8aVar3 != null) {
                    float f30 = d73Var.V0;
                    if (f30 != 1.0f && !d73Var.U0 && d73Var.i1) {
                        float f31 = f30 + 0.010666667f;
                        d73Var.V0 = f31;
                        if (f31 >= 1.0f) {
                            d73Var.V0 = 1.0f;
                            p8a p8aVar = d73Var.I;
                            if (p8aVar != null) {
                                boolean z4 = a8aVar3.s;
                                ib9 ib9Var6 = (ib9) ((mhd) p8aVar).a;
                                if (z4) {
                                    ib9Var6.i(a8aVar3, a8aVar3.y, true);
                                } else {
                                    long j = a8aVar3.e.documentId;
                                    wb9 wb9Var2 = new wb9();
                                    wb9Var2.g = j;
                                    wb9Var2.h = j;
                                    ib9Var6.i(a8aVar3, wb9Var2, true);
                                }
                            }
                        }
                        a8a a8aVar4 = d73Var.T0;
                        f30 = d73Var.V0;
                        a8aVar4.H = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(d73Var.T0.getX() + o7aVar.getX(), d73Var.T0.getY() + o7aVar.getY() + d73Var.h0.getY());
                    paint2.setColor(svb.w0(svb.G8, d73Var.a1));
                    canvas2.drawRect(0.0f, 0.0f, d73Var.T0.getMeasuredWidth(), d73Var.T0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, d73Var.T0.getMeasuredWidth() / f4, d73Var.T0.getMeasuredHeight());
                    a8a a8aVar5 = d73Var.T0;
                    if (!a8aVar5.s) {
                        imageReceiver3 = a8aVar5.r;
                    }
                    jm jmVar3 = d73Var.X0;
                    if (jmVar3 != null && (amVar = jmVar3.k) != null && amVar.B()) {
                        imageReceiver3 = d73Var.X0.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.i0(0.0f, 0.0f, d73Var.T0.getMeasuredWidth(), d73Var.T0.getMeasuredHeight());
                        imageReceiver3.h(canvas2, null);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (h73Var.y != null) {
                invalidate();
            }
            Runnable runnable = an5.c;
            if (runnable != null) {
                runnable.run();
                an5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        h73 h73Var = this.x;
        ib9 ib9Var = h73Var.n;
        if (h73Var.z == 1 || !(ib9Var == null || ib9Var.getDelegate() == null || !ib9Var.getDelegate().E())) {
            h73Var.m.g0.invalidate();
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
        h73 h73Var = this.x;
        ib9 ib9Var = h73Var.n;
        byte b = h73Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = ib9Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = ul.M(12.0f) + (ul.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (ul.M(36.0f) << 3) + ul.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (ib9Var.G0) {
                int ceil = (int) Math.ceil(h73Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = ul.M(8.0f) + (ul.M(36.0f) * ceil);
                } else {
                    M = ul.M(36.0f) << 3;
                    M2 = ul.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(ul.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = ul.M(36.0f) << 3;
        M2 = ul.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        Paint paint;
        try {
            h73 h73Var = this.x;
            if (h73Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(svb.w0(svb.G8, h73Var.t));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
