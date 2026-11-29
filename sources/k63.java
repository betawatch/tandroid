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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k63 extends FrameLayout implements tqb {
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
    public final /* synthetic */ l63 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k63(l63 l63Var, Context context) {
        super(context);
        this.x = l63Var;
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
        int L = hm.L(7.0f);
        rect.bottom = L;
        rect.right = L;
        rect.top = L;
        rect.left = L;
        int i = brb.Ke;
        wqb wqbVar = l63Var.t;
        asb.x(this, mutate, i, wqbVar, PorterDuff.Mode.MULTIPLY);
        if (l63Var.z == 2) {
            paint.setColor(co2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(brb.v0(brb.G8, wqbVar));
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
        x69 x69Var;
        byte b3;
        x69 x69Var2;
        byte b4;
        float f4;
        nm nmVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        x69 x69Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        x69 x69Var4;
        RectF rectF7;
        nm nmVar2;
        int[] iArr;
        nm nmVar3;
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
        l79 l79Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        l63 l63Var = this.x;
        RectF rectF8 = l63Var.f;
        byte b8 = l63Var.z;
        RectF rectF9 = l63Var.i;
        h63 h63Var = l63Var.m;
        x69 x69Var5 = l63Var.n;
        if (l63Var.l) {
            float i4 = Utilities.i(l63Var.j, 1.0f, 0.0f);
            RectF rectF10 = hm.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(x69Var5.x);
                rectF8.offset(l63Var.g, l63Var.h);
            }
            hm.X1(rectF8, rectF10, l63Var.j, rectF9);
            float R1 = hm.R1(l63Var.e, hm.L(b8 == 5 ? 20.0f : 8.0f), l63Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (x69Var5.getDelegate() != null && x69Var5.getDelegate().n())) {
                f = 1.0f;
                w69 delegate = x69Var5.getDelegate();
                float x = getX();
                k63 k63Var = l63Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.j(canvas, rectF9, R1, x, b8 == 1 ? k63Var.getY() - hm.m : k63Var.getY() + l63Var.c.getY(), op7.d4, true);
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
                jm0 jm0Var = l63Var.A;
                Paint paint = this.c;
                if (jm0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = hm.Q;
                    rectF10.round(rect2);
                    rect2.inset(-hm.L(8.0f), -hm.L(8.0f));
                    l63Var.A.setBounds(rect2);
                    l63Var.A.setAlpha(paint.getAlpha());
                    l63Var.A.s(R1);
                    l63Var.A.draw(canvas2);
                } else {
                    drawable.draw(canvas2);
                    canvas2.drawRoundRect(rectF9, R1, R1, paint);
                }
                rectF = rectF9;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                z = true;
            }
            if (x69Var5.S0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = x69Var5.S0.getY() + rectF.top;
                if (b8 == 3 || b8 == b) {
                    b7 = 5;
                } else {
                    b7 = 5;
                    if (b8 != 5) {
                        f20 = 0.0f;
                        canvas2.translate(f21, y - f20);
                        rectF2 = rectF8;
                        f3 = R1;
                        b2 = b7;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, x69Var5.S0.getMeasuredWidth(), x69Var5.S0.getMeasuredHeight(), (int) ((f - l63Var.j) * x69Var5.S0.getAlpha() * f2), 31);
                        x69Var5.S0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = x69Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = R1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, x69Var5.S0.getMeasuredWidth(), x69Var5.S0.getMeasuredHeight(), (int) ((f - l63Var.j) * x69Var5.S0.getAlpha() * f2), 31);
                x69Var5.S0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = R1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - x69Var5.x.width()) + (rectF.left - x69Var5.x.left);
            if (l63Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - x69Var5.x.height()) + (rectF.top - x69Var5.x.top));
                float max = (Math.max(0.25f, Math.min(x69Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                x69Var5.c(x69Var5.F * max, max, x69Var5.G * max, x69Var5.N0 == b2 ? op7.d4 : (int) te4.z(1.0f, x69Var5.x0, Utilities.i(x69Var5.x0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                x69Var = x69Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                x69Var = x69Var5;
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
            if (x69Var != null) {
                for (int childCount = h63Var.i0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (h63Var.i0.getChildAt(childCount) instanceof p3a) {
                        p3a p3aVar = (p3a) h63Var.i0.getChildAt(childCount);
                        if (p3aVar.E && (l79Var = p3aVar.y) != null) {
                            hashMap.put(l79Var, p3aVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, te4.A(1.0f, l63Var.j, x69Var.d() + x69Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (h63Var.j0.getVisibility() == 0 ? h63Var.j0.getAlpha() : 0.0f), 1.0f - l63Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (h63Var.i0.getX() + h63Var.getX());
                int y2 = (int) (h63Var.i0.getY() + h63Var.getY());
                boolean z2 = h63Var.e0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (hm.L(36.0f) * l63Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, h63Var.i0.getMeasuredWidth() + y2, h63Var.i0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < x69Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? x69Var.A0 : x69Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        x69Var3 = x69Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof v69) {
                            v69 v69Var = (v69) childAt;
                            u69 u69Var = v69Var.a;
                            u69 u69Var2 = v69Var.b;
                            on8 on8Var = v69Var.f;
                            if (on8Var != null) {
                                on8Var.setAlpha(1.0f - l63Var.j);
                            }
                            p3a p3aVar2 = (p3a) hashMap.get(v69Var.e);
                            if (p3aVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= x69Var.b.getX();
                                    f10 = y3 - x69Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((h63Var.i0.getX() + (h63Var.getX() + p3aVar2.getX())) - u69Var2.getX()) - hm.L(1.0f);
                                float y4 = (h63Var.i0.getY() + (h63Var.h0.getY() + (h63Var.getY() + p3aVar2.getY()))) - u69Var2.getY();
                                float measuredWidth = p3aVar2.getMeasuredWidth();
                                if (p3aVar2.M) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float R12 = hm.R1(x3, f13, l63Var.j);
                                        float f24 = x3;
                                        float R13 = hm.R1(f10, f23, l63Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / u69Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = hm.R1(1.0f, measuredWidth2, l63Var.j);
                                        if (v69Var.E != 0) {
                                            f14 = hm.L(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (v69Var.x) {
                                            f14 = hm.L(6.0f);
                                            f15 = f14;
                                            f16 = f15;
                                            f17 = f16;
                                            canvas2.translate(R12, R13);
                                            canvas2.scale(f9, f9);
                                            if (this.f == 0.0f || this.h != 0.0f) {
                                                f18 = f14;
                                                rectF6 = rectF2;
                                            } else {
                                                rectF6 = rectF2;
                                                f18 = f14;
                                                this.f = hm.R1((rectF6.left + f24) - f13, 0.0f, l63Var.j);
                                                this.h = hm.R1((rectF6.top + f25) - f23, 0.0f, l63Var.j);
                                                this.n = hm.R1(1.0f / measuredWidth2, 1.0f, l63Var.j);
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
                                        canvas2.translate(R12, R13);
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
                                    f11 = x4 - hm.L(0.33f);
                                    y4 -= hm.L(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = p3aVar2.M ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float R122 = hm.R1(x3, f13, l63Var.j);
                                float f242 = x3;
                                float R132 = hm.R1(f10, f232, l63Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / u69Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = hm.R1(1.0f, measuredWidth22, l63Var.j);
                                if (v69Var.E != 0) {
                                }
                                f17 = 0.0f;
                                canvas2.translate(R122, R132);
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
                                canvas2.translate(u69Var2.getX() + childAt.getX(), u69Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (p3aVar2 != null) {
                                if (p3aVar2.M) {
                                    float measuredWidth3 = v69Var.getMeasuredWidth() / f4;
                                    float measuredHeight = v69Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = v69Var.getMeasuredWidth() - hm.L(f4);
                                    float R14 = hm.R1(measuredWidth4, (p3aVar2.getMeasuredWidth() - hm.L(f4)) / f9, l63Var.j);
                                    RectF rectF11 = hm.P;
                                    float f28 = R14 / f4;
                                    rectF7 = rectF6;
                                    x69Var4 = x69Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float R15 = hm.R1(measuredWidth4 / f4, hm.L(4.0f), l63Var.j);
                                    canvas2.drawRoundRect(rectF11, R15, R15, h63Var.M);
                                } else {
                                    x69Var4 = x69Var;
                                    rectF7 = rectF6;
                                }
                                v69Var.y = false;
                                if (f5 == 0.0f) {
                                    v69Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = u69Var2.getImageReceiver();
                                    v69Var.a();
                                    wm wmVar = u69Var2.e;
                                    if (wmVar != null && (nmVar3 = wmVar.k) != null) {
                                        imageReceiver = nmVar3;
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
                                    imageReceiver.r0((int) hm.R1(f6, 0.0f, l63Var.j), (int) hm.R1(f7, 0.0f, l63Var.j), (int) hm.R1(f8, 0.0f, l63Var.j), (int) hm.R1(f5, 0.0f, l63Var.j));
                                    v69Var.draw(canvas2);
                                    imageReceiver.s0(iArr);
                                }
                                boolean z3 = z;
                                v69Var.y = z3;
                                if (!p3aVar2.b) {
                                    p3aVar2.b = z3;
                                    p3aVar2.invalidate();
                                }
                            } else {
                                x69Var4 = x69Var;
                                rectF7 = rectF6;
                                if (v69Var.r && u69Var2.getImageReceiver().y() == null) {
                                    float alpha = u69Var.getImageReceiver().getAlpha();
                                    u69Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    u69Var.draw(canvas2);
                                    u69Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    v69Var.a();
                                    ImageReceiver imageReceiver2 = u69Var2.getImageReceiver();
                                    wm wmVar2 = u69Var2.e;
                                    if (wmVar2 != null && (nmVar2 = wmVar2.k) != null) {
                                        imageReceiver2 = nmVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    u69Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (u69Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            x69Var3 = x69Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            x69Var3 = x69Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - x69Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - l63Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    x69Var = x69Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                x69Var2 = x69Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                x69Var2 = x69Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = l63Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    x69Var2.setSkipDraw(true);
                }
                l63Var.G++;
            }
            Paint paint2 = h63Var.Z1;
            d3a d3aVar = h63Var.i0;
            ImageReceiver imageReceiver3 = h63Var.W0;
            if (h63Var.T0 != null) {
                imageReceiver3.p0(this);
                p3a p3aVar3 = h63Var.T0;
                if (p3aVar3 != null) {
                    float f30 = h63Var.V0;
                    if (f30 != 1.0f && !h63Var.U0 && h63Var.i1) {
                        float f31 = f30 + 0.010666667f;
                        h63Var.V0 = f31;
                        if (f31 >= 1.0f) {
                            h63Var.V0 = 1.0f;
                            e4a e4aVar = h63Var.I;
                            if (e4aVar != null) {
                                boolean z4 = p3aVar3.s;
                                x69 x69Var6 = (x69) ((rk6) e4aVar).b;
                                if (z4) {
                                    x69Var6.i(p3aVar3, p3aVar3.y, true);
                                } else {
                                    long j = p3aVar3.e.documentId;
                                    l79 l79Var2 = new l79();
                                    l79Var2.g = j;
                                    l79Var2.h = j;
                                    x69Var6.i(p3aVar3, l79Var2, true);
                                }
                            }
                        }
                        p3a p3aVar4 = h63Var.T0;
                        f30 = h63Var.V0;
                        p3aVar4.H = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(h63Var.T0.getX() + d3aVar.getX(), h63Var.T0.getY() + d3aVar.getY() + h63Var.h0.getY());
                    paint2.setColor(brb.v0(brb.G8, h63Var.a1));
                    canvas2.drawRect(0.0f, 0.0f, h63Var.T0.getMeasuredWidth(), h63Var.T0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, h63Var.T0.getMeasuredWidth() / f4, h63Var.T0.getMeasuredHeight());
                    p3a p3aVar5 = h63Var.T0;
                    if (!p3aVar5.s) {
                        imageReceiver3 = p3aVar5.r;
                    }
                    wm wmVar3 = h63Var.X0;
                    if (wmVar3 != null && (nmVar = wmVar3.k) != null && nmVar.B()) {
                        imageReceiver3 = h63Var.X0.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.i0(0.0f, 0.0f, h63Var.T0.getMeasuredWidth(), h63Var.T0.getMeasuredHeight());
                        imageReceiver3.h(canvas2, null);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (l63Var.y != null) {
                invalidate();
            }
            Runnable runnable = lk5.c;
            if (runnable != null) {
                runnable.run();
                lk5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        l63 l63Var = this.x;
        x69 x69Var = l63Var.n;
        if (l63Var.z == 1 || !(x69Var == null || x69Var.getDelegate() == null || !x69Var.getDelegate().n())) {
            l63Var.m.g0.invalidate();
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
        int L;
        int L2;
        l63 l63Var = this.x;
        x69 x69Var = l63Var.n;
        byte b = l63Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = x69Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = hm.L(12.0f) + (hm.L(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int L3 = (hm.L(36.0f) << 3) + hm.L(12.0f);
            if (L3 < measuredWidth) {
                measuredWidth = L3;
            }
        }
        if (b != 4) {
            if (x69Var.G0) {
                int ceil = (int) Math.ceil(l63Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = hm.L(8.0f) + (hm.L(36.0f) * ceil);
                } else {
                    L = hm.L(36.0f) << 3;
                    L2 = hm.L(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(hm.L(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        L = hm.L(36.0f) << 3;
        L2 = hm.L(8.0f);
        i3 = L - L2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        Paint paint;
        try {
            l63 l63Var = this.x;
            if (l63Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(brb.v0(brb.G8, l63Var.t));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
