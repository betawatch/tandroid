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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o53 extends FrameLayout implements qrb {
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
    public final /* synthetic */ p53 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o53(p53 p53Var, Context context) {
        super(context);
        this.x = p53Var;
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
        int M = hl.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = xrb.Ke;
        trb trbVar = p53Var.t;
        vsb.x(this, mutate, i, trbVar, PorterDuff.Mode.MULTIPLY);
        if (p53Var.z == 2) {
            paint.setColor(fn2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(xrb.v0(xrb.G8, trbVar));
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
        w79 w79Var;
        byte b3;
        w79 w79Var2;
        byte b4;
        float f4;
        nl nlVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        w79 w79Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        w79 w79Var4;
        RectF rectF7;
        nl nlVar2;
        int[] iArr;
        nl nlVar3;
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
        k89 k89Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        p53 p53Var = this.x;
        RectF rectF8 = p53Var.f;
        byte b8 = p53Var.z;
        RectF rectF9 = p53Var.i;
        l53 l53Var = p53Var.m;
        w79 w79Var5 = p53Var.n;
        if (p53Var.l) {
            float i4 = Utilities.i(p53Var.j, 1.0f, 0.0f);
            RectF rectF10 = hl.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(w79Var5.x);
                rectF8.offset(p53Var.g, p53Var.h);
            }
            hl.W1(p53Var.j, rectF8, rectF10, rectF9);
            float S1 = hl.S1(p53Var.e, hl.M(b8 == 5 ? 20.0f : 8.0f), p53Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (w79Var5.getDelegate() != null && w79Var5.getDelegate().q())) {
                f = 1.0f;
                v79 delegate = w79Var5.getDelegate();
                float x = getX();
                o53 o53Var = p53Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.j(canvas, rectF9, S1, x, b8 == 1 ? o53Var.getY() - hl.m : o53Var.getY() + p53Var.c.getY(), lq7.d4, true);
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
                jl0 jl0Var = p53Var.A;
                Paint paint = this.c;
                if (jl0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = hl.Q;
                    rectF10.round(rect2);
                    rect2.inset(-hl.M(8.0f), -hl.M(8.0f));
                    p53Var.A.setBounds(rect2);
                    p53Var.A.setAlpha(paint.getAlpha());
                    p53Var.A.s(S1);
                    p53Var.A.draw(canvas2);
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
            if (w79Var5.S0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = w79Var5.S0.getY() + rectF.top;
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
                        canvas2.saveLayerAlpha(0.0f, 0.0f, w79Var5.S0.getMeasuredWidth(), w79Var5.S0.getMeasuredHeight(), (int) ((f - p53Var.j) * w79Var5.S0.getAlpha() * f2), 31);
                        w79Var5.S0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = w79Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = S1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, w79Var5.S0.getMeasuredWidth(), w79Var5.S0.getMeasuredHeight(), (int) ((f - p53Var.j) * w79Var5.S0.getAlpha() * f2), 31);
                w79Var5.S0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = S1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - w79Var5.x.width()) + (rectF.left - w79Var5.x.left);
            if (p53Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - w79Var5.x.height()) + (rectF.top - w79Var5.x.top));
                float max = (Math.max(0.25f, Math.min(w79Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                w79Var5.c(w79Var5.F * max, max, w79Var5.G * max, w79Var5.N0 == b2 ? lq7.d4 : (int) se4.z(1.0f, w79Var5.x0, Utilities.i(w79Var5.x0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                w79Var = w79Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                w79Var = w79Var5;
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
            if (w79Var != null) {
                for (int childCount = l53Var.i0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (l53Var.i0.getChildAt(childCount) instanceof o4a) {
                        o4a o4aVar = (o4a) l53Var.i0.getChildAt(childCount);
                        if (o4aVar.E && (k89Var = o4aVar.y) != null) {
                            hashMap.put(k89Var, o4aVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, se4.A(1.0f, p53Var.j, w79Var.d() + w79Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (l53Var.j0.getVisibility() == 0 ? l53Var.j0.getAlpha() : 0.0f), 1.0f - p53Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (l53Var.i0.getX() + l53Var.getX());
                int y2 = (int) (l53Var.i0.getY() + l53Var.getY());
                boolean z2 = l53Var.e0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (hl.M(36.0f) * p53Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, l53Var.i0.getMeasuredWidth() + y2, l53Var.i0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < w79Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? w79Var.A0 : w79Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        w79Var3 = w79Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof u79) {
                            u79 u79Var = (u79) childAt;
                            t79 t79Var = u79Var.a;
                            t79 t79Var2 = u79Var.b;
                            no8 no8Var = u79Var.f;
                            if (no8Var != null) {
                                no8Var.setAlpha(1.0f - p53Var.j);
                            }
                            o4a o4aVar2 = (o4a) hashMap.get(u79Var.e);
                            if (o4aVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= w79Var.b.getX();
                                    f10 = y3 - w79Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((l53Var.i0.getX() + (l53Var.getX() + o4aVar2.getX())) - t79Var2.getX()) - hl.M(1.0f);
                                float y4 = (l53Var.i0.getY() + (l53Var.h0.getY() + (l53Var.getY() + o4aVar2.getY()))) - t79Var2.getY();
                                float measuredWidth = o4aVar2.getMeasuredWidth();
                                if (o4aVar2.M) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float S12 = hl.S1(x3, f13, p53Var.j);
                                        float f24 = x3;
                                        float S13 = hl.S1(f10, f23, p53Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / t79Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = hl.S1(1.0f, measuredWidth2, p53Var.j);
                                        if (u79Var.E != 0) {
                                            f14 = hl.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (u79Var.x) {
                                            f14 = hl.M(6.0f);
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
                                                this.f = hl.S1((rectF6.left + f24) - f13, 0.0f, p53Var.j);
                                                this.h = hl.S1((rectF6.top + f25) - f23, 0.0f, p53Var.j);
                                                this.n = hl.S1(1.0f / measuredWidth2, 1.0f, p53Var.j);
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
                                    f11 = x4 - hl.M(0.33f);
                                    y4 -= hl.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = o4aVar2.M ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float S122 = hl.S1(x3, f13, p53Var.j);
                                float f242 = x3;
                                float S132 = hl.S1(f10, f232, p53Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / t79Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = hl.S1(1.0f, measuredWidth22, p53Var.j);
                                if (u79Var.E != 0) {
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
                                canvas2.translate(t79Var2.getX() + childAt.getX(), t79Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (o4aVar2 != null) {
                                if (o4aVar2.M) {
                                    float measuredWidth3 = u79Var.getMeasuredWidth() / f4;
                                    float measuredHeight = u79Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = u79Var.getMeasuredWidth() - hl.M(f4);
                                    float S14 = hl.S1(measuredWidth4, (o4aVar2.getMeasuredWidth() - hl.M(f4)) / f9, p53Var.j);
                                    RectF rectF11 = hl.P;
                                    float f28 = S14 / f4;
                                    rectF7 = rectF6;
                                    w79Var4 = w79Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float S15 = hl.S1(measuredWidth4 / f4, hl.M(4.0f), p53Var.j);
                                    canvas2.drawRoundRect(rectF11, S15, S15, l53Var.M);
                                } else {
                                    w79Var4 = w79Var;
                                    rectF7 = rectF6;
                                }
                                u79Var.y = false;
                                if (f5 == 0.0f) {
                                    u79Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = t79Var2.getImageReceiver();
                                    u79Var.a();
                                    wl wlVar = t79Var2.e;
                                    if (wlVar != null && (nlVar3 = wlVar.k) != null) {
                                        imageReceiver = nlVar3;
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
                                    imageReceiver.r0((int) hl.S1(f6, 0.0f, p53Var.j), (int) hl.S1(f7, 0.0f, p53Var.j), (int) hl.S1(f8, 0.0f, p53Var.j), (int) hl.S1(f5, 0.0f, p53Var.j));
                                    u79Var.draw(canvas2);
                                    imageReceiver.s0(iArr);
                                }
                                boolean z3 = z;
                                u79Var.y = z3;
                                if (!o4aVar2.b) {
                                    o4aVar2.b = z3;
                                    o4aVar2.invalidate();
                                }
                            } else {
                                w79Var4 = w79Var;
                                rectF7 = rectF6;
                                if (u79Var.r && t79Var2.getImageReceiver().y() == null) {
                                    float alpha = t79Var.getImageReceiver().getAlpha();
                                    t79Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    t79Var.draw(canvas2);
                                    t79Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    u79Var.a();
                                    ImageReceiver imageReceiver2 = t79Var2.getImageReceiver();
                                    wl wlVar2 = t79Var2.e;
                                    if (wlVar2 != null && (nlVar2 = wlVar2.k) != null) {
                                        imageReceiver2 = nlVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    t79Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (t79Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            w79Var3 = w79Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            w79Var3 = w79Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - w79Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - p53Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    w79Var = w79Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                w79Var2 = w79Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                w79Var2 = w79Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = p53Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    w79Var2.setSkipDraw(true);
                }
                p53Var.G++;
            }
            Paint paint2 = l53Var.Z1;
            c4a c4aVar = l53Var.i0;
            ImageReceiver imageReceiver3 = l53Var.W0;
            if (l53Var.T0 != null) {
                imageReceiver3.p0(this);
                o4a o4aVar3 = l53Var.T0;
                if (o4aVar3 != null) {
                    float f30 = l53Var.V0;
                    if (f30 != 1.0f && !l53Var.U0 && l53Var.i1) {
                        float f31 = f30 + 0.010666667f;
                        l53Var.V0 = f31;
                        if (f31 >= 1.0f) {
                            l53Var.V0 = 1.0f;
                            d5a d5aVar = l53Var.I;
                            if (d5aVar != null) {
                                boolean z4 = o4aVar3.s;
                                w79 w79Var6 = (w79) ((al6) d5aVar).b;
                                if (z4) {
                                    w79Var6.i(o4aVar3, o4aVar3.y, true);
                                } else {
                                    long j = o4aVar3.e.documentId;
                                    k89 k89Var2 = new k89();
                                    k89Var2.g = j;
                                    k89Var2.h = j;
                                    w79Var6.i(o4aVar3, k89Var2, true);
                                }
                            }
                        }
                        o4a o4aVar4 = l53Var.T0;
                        f30 = l53Var.V0;
                        o4aVar4.H = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(l53Var.T0.getX() + c4aVar.getX(), l53Var.T0.getY() + c4aVar.getY() + l53Var.h0.getY());
                    paint2.setColor(xrb.v0(xrb.G8, l53Var.a1));
                    canvas2.drawRect(0.0f, 0.0f, l53Var.T0.getMeasuredWidth(), l53Var.T0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, l53Var.T0.getMeasuredWidth() / f4, l53Var.T0.getMeasuredHeight());
                    o4a o4aVar5 = l53Var.T0;
                    if (!o4aVar5.s) {
                        imageReceiver3 = o4aVar5.r;
                    }
                    wl wlVar3 = l53Var.X0;
                    if (wlVar3 != null && (nlVar = wlVar3.k) != null && nlVar.B()) {
                        imageReceiver3 = l53Var.X0.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.i0(0.0f, 0.0f, l53Var.T0.getMeasuredWidth(), l53Var.T0.getMeasuredHeight());
                        imageReceiver3.h(canvas2, null);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (p53Var.y != null) {
                invalidate();
            }
            Runnable runnable = uk5.c;
            if (runnable != null) {
                runnable.run();
                uk5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        p53 p53Var = this.x;
        w79 w79Var = p53Var.n;
        if (p53Var.z == 1 || !(w79Var == null || w79Var.getDelegate() == null || !w79Var.getDelegate().q())) {
            p53Var.m.g0.invalidate();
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
        p53 p53Var = this.x;
        w79 w79Var = p53Var.n;
        byte b = p53Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = w79Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = hl.M(12.0f) + (hl.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (hl.M(36.0f) << 3) + hl.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (w79Var.G0) {
                int ceil = (int) Math.ceil(p53Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = hl.M(8.0f) + (hl.M(36.0f) * ceil);
                } else {
                    M = hl.M(36.0f) << 3;
                    M2 = hl.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(hl.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = hl.M(36.0f) << 3;
        M2 = hl.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        Paint paint;
        try {
            p53 p53Var = this.x;
            if (p53Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(xrb.v0(xrb.G8, p53Var.t));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
