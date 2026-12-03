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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class d73 extends FrameLayout implements ptb {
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
    public final /* synthetic */ e73 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d73(e73 e73Var, Context context) {
        super(context);
        this.x = e73Var;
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
        int M = pl.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = wtb.Ke;
        stb stbVar = e73Var.t;
        uub.x(this, mutate, i, stbVar, PorterDuff.Mode.MULTIPLY);
        if (e73Var.z == 2) {
            paint.setColor(mo2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(wtb.v0(wtb.G8, stbVar));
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
        s99 s99Var;
        byte b3;
        s99 s99Var2;
        byte b4;
        float f4;
        vl vlVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        s99 s99Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        s99 s99Var4;
        RectF rectF7;
        vl vlVar2;
        int[] iArr;
        vl vlVar3;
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
        ga9 ga9Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        e73 e73Var = this.x;
        RectF rectF8 = e73Var.f;
        byte b8 = e73Var.z;
        RectF rectF9 = e73Var.i;
        a73 a73Var = e73Var.m;
        s99 s99Var5 = e73Var.n;
        if (e73Var.l) {
            float i4 = Utilities.i(e73Var.j, 1.0f, 0.0f);
            RectF rectF10 = pl.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(s99Var5.x);
                rectF8.offset(e73Var.g, e73Var.h);
            }
            pl.X1(e73Var.j, rectF8, rectF10, rectF9);
            float T1 = pl.T1(e73Var.e, pl.M(b8 == 5 ? 20.0f : 8.0f), e73Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (s99Var5.getDelegate() != null && s99Var5.getDelegate().u())) {
                f = 1.0f;
                r99 delegate = s99Var5.getDelegate();
                float x = getX();
                d73 d73Var = e73Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.p(canvas, rectF9, T1, x, b8 == 1 ? d73Var.getY() - pl.m : d73Var.getY() + e73Var.c.getY(), es7.d4, true);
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
                hm0 hm0Var = e73Var.A;
                Paint paint = this.c;
                if (hm0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = pl.Q;
                    rectF10.round(rect2);
                    rect2.inset(-pl.M(8.0f), -pl.M(8.0f));
                    e73Var.A.setBounds(rect2);
                    e73Var.A.setAlpha(paint.getAlpha());
                    e73Var.A.s(T1);
                    e73Var.A.draw(canvas2);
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
            if (s99Var5.S0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = s99Var5.S0.getY() + rectF.top;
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
                        canvas2.saveLayerAlpha(0.0f, 0.0f, s99Var5.S0.getMeasuredWidth(), s99Var5.S0.getMeasuredHeight(), (int) ((f - e73Var.j) * s99Var5.S0.getAlpha() * f2), 31);
                        s99Var5.S0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = s99Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = T1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, s99Var5.S0.getMeasuredWidth(), s99Var5.S0.getMeasuredHeight(), (int) ((f - e73Var.j) * s99Var5.S0.getAlpha() * f2), 31);
                s99Var5.S0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = T1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - s99Var5.x.width()) + (rectF.left - s99Var5.x.left);
            if (e73Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - s99Var5.x.height()) + (rectF.top - s99Var5.x.top));
                float max = (Math.max(0.25f, Math.min(s99Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                s99Var5.c(s99Var5.F * max, max, s99Var5.G * max, s99Var5.N0 == b2 ? es7.d4 : (int) en4.y(1.0f, s99Var5.x0, Utilities.i(s99Var5.x0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                s99Var = s99Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                s99Var = s99Var5;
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
            if (s99Var != null) {
                for (int childCount = a73Var.i0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (a73Var.i0.getChildAt(childCount) instanceof h6a) {
                        h6a h6aVar = (h6a) a73Var.i0.getChildAt(childCount);
                        if (h6aVar.E && (ga9Var = h6aVar.y) != null) {
                            hashMap.put(ga9Var, h6aVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, en4.z(1.0f, e73Var.j, s99Var.d() + s99Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (a73Var.j0.getVisibility() == 0 ? a73Var.j0.getAlpha() : 0.0f), 1.0f - e73Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (a73Var.i0.getX() + a73Var.getX());
                int y2 = (int) (a73Var.i0.getY() + a73Var.getY());
                boolean z2 = a73Var.e0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (pl.M(36.0f) * e73Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, a73Var.i0.getMeasuredWidth() + y2, a73Var.i0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < s99Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? s99Var.A0 : s99Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        s99Var3 = s99Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof q99) {
                            q99 q99Var = (q99) childAt;
                            p99 p99Var = q99Var.a;
                            p99 p99Var2 = q99Var.b;
                            iq8 iq8Var = q99Var.f;
                            if (iq8Var != null) {
                                iq8Var.setAlpha(1.0f - e73Var.j);
                            }
                            h6a h6aVar2 = (h6a) hashMap.get(q99Var.e);
                            if (h6aVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= s99Var.b.getX();
                                    f10 = y3 - s99Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((a73Var.i0.getX() + (a73Var.getX() + h6aVar2.getX())) - p99Var2.getX()) - pl.M(1.0f);
                                float y4 = (a73Var.i0.getY() + (a73Var.h0.getY() + (a73Var.getY() + h6aVar2.getY()))) - p99Var2.getY();
                                float measuredWidth = h6aVar2.getMeasuredWidth();
                                if (h6aVar2.M) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float T12 = pl.T1(x3, f13, e73Var.j);
                                        float f24 = x3;
                                        float T13 = pl.T1(f10, f23, e73Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / p99Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = pl.T1(1.0f, measuredWidth2, e73Var.j);
                                        if (q99Var.E != 0) {
                                            f14 = pl.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (q99Var.x) {
                                            f14 = pl.M(6.0f);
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
                                                this.f = pl.T1((rectF6.left + f24) - f13, 0.0f, e73Var.j);
                                                this.h = pl.T1((rectF6.top + f25) - f23, 0.0f, e73Var.j);
                                                this.n = pl.T1(1.0f / measuredWidth2, 1.0f, e73Var.j);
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
                                    f11 = x4 - pl.M(0.33f);
                                    y4 -= pl.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = h6aVar2.M ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float T122 = pl.T1(x3, f13, e73Var.j);
                                float f242 = x3;
                                float T132 = pl.T1(f10, f232, e73Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / p99Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = pl.T1(1.0f, measuredWidth22, e73Var.j);
                                if (q99Var.E != 0) {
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
                                canvas2.translate(p99Var2.getX() + childAt.getX(), p99Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (h6aVar2 != null) {
                                if (h6aVar2.M) {
                                    float measuredWidth3 = q99Var.getMeasuredWidth() / f4;
                                    float measuredHeight = q99Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = q99Var.getMeasuredWidth() - pl.M(f4);
                                    float T14 = pl.T1(measuredWidth4, (h6aVar2.getMeasuredWidth() - pl.M(f4)) / f9, e73Var.j);
                                    RectF rectF11 = pl.P;
                                    float f28 = T14 / f4;
                                    rectF7 = rectF6;
                                    s99Var4 = s99Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float T15 = pl.T1(measuredWidth4 / f4, pl.M(4.0f), e73Var.j);
                                    canvas2.drawRoundRect(rectF11, T15, T15, a73Var.M);
                                } else {
                                    s99Var4 = s99Var;
                                    rectF7 = rectF6;
                                }
                                q99Var.y = false;
                                if (f5 == 0.0f) {
                                    q99Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = p99Var2.getImageReceiver();
                                    q99Var.a();
                                    em emVar = p99Var2.e;
                                    if (emVar != null && (vlVar3 = emVar.k) != null) {
                                        imageReceiver = vlVar3;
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
                                    imageReceiver.r0((int) pl.T1(f6, 0.0f, e73Var.j), (int) pl.T1(f7, 0.0f, e73Var.j), (int) pl.T1(f8, 0.0f, e73Var.j), (int) pl.T1(f5, 0.0f, e73Var.j));
                                    q99Var.draw(canvas2);
                                    imageReceiver.s0(iArr);
                                }
                                boolean z3 = z;
                                q99Var.y = z3;
                                if (!h6aVar2.b) {
                                    h6aVar2.b = z3;
                                    h6aVar2.invalidate();
                                }
                            } else {
                                s99Var4 = s99Var;
                                rectF7 = rectF6;
                                if (q99Var.r && p99Var2.getImageReceiver().y() == null) {
                                    float alpha = p99Var.getImageReceiver().getAlpha();
                                    p99Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    p99Var.draw(canvas2);
                                    p99Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    q99Var.a();
                                    ImageReceiver imageReceiver2 = p99Var2.getImageReceiver();
                                    em emVar2 = p99Var2.e;
                                    if (emVar2 != null && (vlVar2 = emVar2.k) != null) {
                                        imageReceiver2 = vlVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    p99Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (p99Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            s99Var3 = s99Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            s99Var3 = s99Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - s99Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - e73Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    s99Var = s99Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                s99Var2 = s99Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                s99Var2 = s99Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = e73Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    s99Var2.setSkipDraw(true);
                }
                e73Var.G++;
            }
            Paint paint2 = a73Var.Z1;
            v5a v5aVar = a73Var.i0;
            ImageReceiver imageReceiver3 = a73Var.W0;
            if (a73Var.T0 != null) {
                imageReceiver3.p0(this);
                h6a h6aVar3 = a73Var.T0;
                if (h6aVar3 != null) {
                    float f30 = a73Var.V0;
                    if (f30 != 1.0f && !a73Var.U0 && a73Var.i1) {
                        float f31 = f30 + 0.010666667f;
                        a73Var.V0 = f31;
                        if (f31 >= 1.0f) {
                            a73Var.V0 = 1.0f;
                            w6a w6aVar = a73Var.I;
                            if (w6aVar != null) {
                                boolean z4 = h6aVar3.s;
                                s99 s99Var6 = (s99) ((ls9) w6aVar).b;
                                if (z4) {
                                    s99Var6.i(h6aVar3, h6aVar3.y, true);
                                } else {
                                    long j = h6aVar3.e.documentId;
                                    ga9 ga9Var2 = new ga9();
                                    ga9Var2.g = j;
                                    ga9Var2.h = j;
                                    s99Var6.i(h6aVar3, ga9Var2, true);
                                }
                            }
                        }
                        h6a h6aVar4 = a73Var.T0;
                        f30 = a73Var.V0;
                        h6aVar4.H = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(a73Var.T0.getX() + v5aVar.getX(), a73Var.T0.getY() + v5aVar.getY() + a73Var.h0.getY());
                    paint2.setColor(wtb.v0(wtb.G8, a73Var.a1));
                    canvas2.drawRect(0.0f, 0.0f, a73Var.T0.getMeasuredWidth(), a73Var.T0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, a73Var.T0.getMeasuredWidth() / f4, a73Var.T0.getMeasuredHeight());
                    h6a h6aVar5 = a73Var.T0;
                    if (!h6aVar5.s) {
                        imageReceiver3 = h6aVar5.r;
                    }
                    em emVar3 = a73Var.X0;
                    if (emVar3 != null && (vlVar = emVar3.k) != null && vlVar.B()) {
                        imageReceiver3 = a73Var.X0.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.i0(0.0f, 0.0f, a73Var.T0.getMeasuredWidth(), a73Var.T0.getMeasuredHeight());
                        imageReceiver3.h(canvas2, null);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (e73Var.y != null) {
                invalidate();
            }
            Runnable runnable = nm5.c;
            if (runnable != null) {
                runnable.run();
                nm5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        e73 e73Var = this.x;
        s99 s99Var = e73Var.n;
        if (e73Var.z == 1 || !(s99Var == null || s99Var.getDelegate() == null || !s99Var.getDelegate().u())) {
            e73Var.m.g0.invalidate();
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
        e73 e73Var = this.x;
        s99 s99Var = e73Var.n;
        byte b = e73Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = s99Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = pl.M(12.0f) + (pl.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (pl.M(36.0f) << 3) + pl.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (s99Var.G0) {
                int ceil = (int) Math.ceil(e73Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = pl.M(8.0f) + (pl.M(36.0f) * ceil);
                } else {
                    M = pl.M(36.0f) << 3;
                    M2 = pl.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(pl.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = pl.M(36.0f) << 3;
        M2 = pl.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        Paint paint;
        try {
            e73 e73Var = this.x;
            if (e73Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(wtb.v0(wtb.G8, e73Var.t));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
