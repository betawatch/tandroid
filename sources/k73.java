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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k73 extends FrameLayout implements bwb {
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
    public final /* synthetic */ l73 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k73(l73 l73Var, Context context) {
        super(context);
        this.x = l73Var;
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
        int M = am.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = jwb.Ke;
        ewb ewbVar = l73Var.t;
        hxb.x(this, mutate, i, ewbVar, PorterDuff.Mode.MULTIPLY);
        if (l73Var.z == 2) {
            paint.setColor(vo2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(jwb.w0(jwb.G8, ewbVar));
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
        ec9 ec9Var;
        byte b3;
        ec9 ec9Var2;
        byte b4;
        float f4;
        gm gmVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        ec9 ec9Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        ec9 ec9Var4;
        RectF rectF7;
        gm gmVar2;
        int[] iArr;
        gm gmVar3;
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
        sc9 sc9Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        l73 l73Var = this.x;
        RectF rectF8 = l73Var.f;
        byte b8 = l73Var.z;
        RectF rectF9 = l73Var.i;
        h73 h73Var = l73Var.m;
        ec9 ec9Var5 = l73Var.n;
        if (l73Var.l) {
            float i4 = Utilities.i(l73Var.j, 1.0f, 0.0f);
            RectF rectF10 = am.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(ec9Var5.x);
                rectF8.offset(l73Var.g, l73Var.h);
            }
            am.Y1(l73Var.j, rectF8, rectF10, rectF9);
            float U1 = am.U1(l73Var.e, am.M(b8 == 5 ? 20.0f : 8.0f), l73Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (ec9Var5.getDelegate() != null && ec9Var5.getDelegate().y())) {
                f = 1.0f;
                dc9 delegate = ec9Var5.getDelegate();
                float x = getX();
                k73 k73Var = l73Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.r(canvas, rectF9, U1, x, b8 == 1 ? k73Var.getY() - am.m : k73Var.getY() + l73Var.c.getY(), ru7.d4, true);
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
                rm0 rm0Var = l73Var.A;
                Paint paint = this.c;
                if (rm0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = am.Q;
                    rectF10.round(rect2);
                    rect2.inset(-am.M(8.0f), -am.M(8.0f));
                    l73Var.A.setBounds(rect2);
                    l73Var.A.setAlpha(paint.getAlpha());
                    l73Var.A.s(U1);
                    l73Var.A.draw(canvas2);
                } else {
                    drawable.draw(canvas2);
                    canvas2.drawRoundRect(rectF9, U1, U1, paint);
                }
                rectF = rectF9;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                z = true;
            }
            if (ec9Var5.S0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = ec9Var5.S0.getY() + rectF.top;
                if (b8 == 3 || b8 == b) {
                    b7 = 5;
                } else {
                    b7 = 5;
                    if (b8 != 5) {
                        f20 = 0.0f;
                        canvas2.translate(f21, y - f20);
                        rectF2 = rectF8;
                        f3 = U1;
                        b2 = b7;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, ec9Var5.S0.getMeasuredWidth(), ec9Var5.S0.getMeasuredHeight(), (int) ((f - l73Var.j) * ec9Var5.S0.getAlpha() * f2), 31);
                        ec9Var5.S0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = ec9Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = U1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ec9Var5.S0.getMeasuredWidth(), ec9Var5.S0.getMeasuredHeight(), (int) ((f - l73Var.j) * ec9Var5.S0.getAlpha() * f2), 31);
                ec9Var5.S0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = U1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - ec9Var5.x.width()) + (rectF.left - ec9Var5.x.left);
            if (l73Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - ec9Var5.x.height()) + (rectF.top - ec9Var5.x.top));
                float max = (Math.max(0.25f, Math.min(ec9Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                ec9Var5.c(ec9Var5.F * max, max, ec9Var5.G * max, ec9Var5.N0 == b2 ? ru7.d4 : (int) ah4.z(1.0f, ec9Var5.x0, Utilities.i(ec9Var5.x0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                ec9Var = ec9Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                ec9Var = ec9Var5;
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
            if (ec9Var != null) {
                for (int childCount = h73Var.i0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (h73Var.i0.getChildAt(childCount) instanceof n8a) {
                        n8a n8aVar = (n8a) h73Var.i0.getChildAt(childCount);
                        if (n8aVar.E && (sc9Var = n8aVar.y) != null) {
                            hashMap.put(sc9Var, n8aVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, ah4.A(1.0f, l73Var.j, ec9Var.d() + ec9Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (h73Var.j0.getVisibility() == 0 ? h73Var.j0.getAlpha() : 0.0f), 1.0f - l73Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (h73Var.i0.getX() + h73Var.getX());
                int y2 = (int) (h73Var.i0.getY() + h73Var.getY());
                boolean z2 = h73Var.e0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (am.M(36.0f) * l73Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, h73Var.i0.getMeasuredWidth() + y2, h73Var.i0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < ec9Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? ec9Var.A0 : ec9Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        ec9Var3 = ec9Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof cc9) {
                            cc9 cc9Var = (cc9) childAt;
                            bc9 bc9Var = cc9Var.a;
                            bc9 bc9Var2 = cc9Var.b;
                            ts8 ts8Var = cc9Var.f;
                            if (ts8Var != null) {
                                ts8Var.setAlpha(1.0f - l73Var.j);
                            }
                            n8a n8aVar2 = (n8a) hashMap.get(cc9Var.e);
                            if (n8aVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= ec9Var.b.getX();
                                    f10 = y3 - ec9Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((h73Var.i0.getX() + (h73Var.getX() + n8aVar2.getX())) - bc9Var2.getX()) - am.M(1.0f);
                                float y4 = (h73Var.i0.getY() + (h73Var.h0.getY() + (h73Var.getY() + n8aVar2.getY()))) - bc9Var2.getY();
                                float measuredWidth = n8aVar2.getMeasuredWidth();
                                if (n8aVar2.M) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float U12 = am.U1(x3, f13, l73Var.j);
                                        float f24 = x3;
                                        float U13 = am.U1(f10, f23, l73Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / bc9Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = am.U1(1.0f, measuredWidth2, l73Var.j);
                                        if (cc9Var.E != 0) {
                                            f14 = am.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (cc9Var.x) {
                                            f14 = am.M(6.0f);
                                            f15 = f14;
                                            f16 = f15;
                                            f17 = f16;
                                            canvas2.translate(U12, U13);
                                            canvas2.scale(f9, f9);
                                            if (this.f == 0.0f || this.h != 0.0f) {
                                                f18 = f14;
                                                rectF6 = rectF2;
                                            } else {
                                                rectF6 = rectF2;
                                                f18 = f14;
                                                this.f = am.U1((rectF6.left + f24) - f13, 0.0f, l73Var.j);
                                                this.h = am.U1((rectF6.top + f25) - f23, 0.0f, l73Var.j);
                                                this.n = am.U1(1.0f / measuredWidth2, 1.0f, l73Var.j);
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
                                        canvas2.translate(U12, U13);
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
                                    f11 = x4 - am.M(0.33f);
                                    y4 -= am.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = n8aVar2.M ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float U122 = am.U1(x3, f13, l73Var.j);
                                float f242 = x3;
                                float U132 = am.U1(f10, f232, l73Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / bc9Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = am.U1(1.0f, measuredWidth22, l73Var.j);
                                if (cc9Var.E != 0) {
                                }
                                f17 = 0.0f;
                                canvas2.translate(U122, U132);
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
                                canvas2.translate(bc9Var2.getX() + childAt.getX(), bc9Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (n8aVar2 != null) {
                                if (n8aVar2.M) {
                                    float measuredWidth3 = cc9Var.getMeasuredWidth() / f4;
                                    float measuredHeight = cc9Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = cc9Var.getMeasuredWidth() - am.M(f4);
                                    float U14 = am.U1(measuredWidth4, (n8aVar2.getMeasuredWidth() - am.M(f4)) / f9, l73Var.j);
                                    RectF rectF11 = am.P;
                                    float f28 = U14 / f4;
                                    rectF7 = rectF6;
                                    ec9Var4 = ec9Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float U15 = am.U1(measuredWidth4 / f4, am.M(4.0f), l73Var.j);
                                    canvas2.drawRoundRect(rectF11, U15, U15, h73Var.M);
                                } else {
                                    ec9Var4 = ec9Var;
                                    rectF7 = rectF6;
                                }
                                cc9Var.y = false;
                                if (f5 == 0.0f) {
                                    cc9Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = bc9Var2.getImageReceiver();
                                    cc9Var.a();
                                    pm pmVar = bc9Var2.e;
                                    if (pmVar != null && (gmVar3 = pmVar.k) != null) {
                                        imageReceiver = gmVar3;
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
                                    imageReceiver.r0((int) am.U1(f6, 0.0f, l73Var.j), (int) am.U1(f7, 0.0f, l73Var.j), (int) am.U1(f8, 0.0f, l73Var.j), (int) am.U1(f5, 0.0f, l73Var.j));
                                    cc9Var.draw(canvas2);
                                    imageReceiver.s0(iArr);
                                }
                                boolean z3 = z;
                                cc9Var.y = z3;
                                if (!n8aVar2.b) {
                                    n8aVar2.b = z3;
                                    n8aVar2.invalidate();
                                }
                            } else {
                                ec9Var4 = ec9Var;
                                rectF7 = rectF6;
                                if (cc9Var.r && bc9Var2.getImageReceiver().y() == null) {
                                    float alpha = bc9Var.getImageReceiver().getAlpha();
                                    bc9Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    bc9Var.draw(canvas2);
                                    bc9Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    cc9Var.a();
                                    ImageReceiver imageReceiver2 = bc9Var2.getImageReceiver();
                                    pm pmVar2 = bc9Var2.e;
                                    if (pmVar2 != null && (gmVar2 = pmVar2.k) != null) {
                                        imageReceiver2 = gmVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    bc9Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (bc9Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            ec9Var3 = ec9Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            ec9Var3 = ec9Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - ec9Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - l73Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    ec9Var = ec9Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                ec9Var2 = ec9Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                ec9Var2 = ec9Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = l73Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    ec9Var2.setSkipDraw(true);
                }
                l73Var.G++;
            }
            Paint paint2 = h73Var.Z1;
            b8a b8aVar = h73Var.i0;
            ImageReceiver imageReceiver3 = h73Var.W0;
            if (h73Var.T0 != null) {
                imageReceiver3.p0(this);
                n8a n8aVar3 = h73Var.T0;
                if (n8aVar3 != null) {
                    float f30 = h73Var.V0;
                    if (f30 != 1.0f && !h73Var.U0 && h73Var.i1) {
                        float f31 = f30 + 0.010666667f;
                        h73Var.V0 = f31;
                        if (f31 >= 1.0f) {
                            h73Var.V0 = 1.0f;
                            c9a c9aVar = h73Var.I;
                            if (c9aVar != null) {
                                boolean z4 = n8aVar3.s;
                                ec9 ec9Var6 = (ec9) ((ou9) c9aVar).b;
                                if (z4) {
                                    ec9Var6.i(n8aVar3, n8aVar3.y, true);
                                } else {
                                    long j = n8aVar3.e.documentId;
                                    sc9 sc9Var2 = new sc9();
                                    sc9Var2.g = j;
                                    sc9Var2.h = j;
                                    ec9Var6.i(n8aVar3, sc9Var2, true);
                                }
                            }
                        }
                        n8a n8aVar4 = h73Var.T0;
                        f30 = h73Var.V0;
                        n8aVar4.H = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(h73Var.T0.getX() + b8aVar.getX(), h73Var.T0.getY() + b8aVar.getY() + h73Var.h0.getY());
                    paint2.setColor(jwb.w0(jwb.G8, h73Var.a1));
                    canvas2.drawRect(0.0f, 0.0f, h73Var.T0.getMeasuredWidth(), h73Var.T0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, h73Var.T0.getMeasuredWidth() / f4, h73Var.T0.getMeasuredHeight());
                    n8a n8aVar5 = h73Var.T0;
                    if (!n8aVar5.s) {
                        imageReceiver3 = n8aVar5.r;
                    }
                    pm pmVar3 = h73Var.X0;
                    if (pmVar3 != null && (gmVar = pmVar3.k) != null && gmVar.B()) {
                        imageReceiver3 = h73Var.X0.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.i0(0.0f, 0.0f, h73Var.T0.getMeasuredWidth(), h73Var.T0.getMeasuredHeight());
                        imageReceiver3.h(canvas2, null);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (l73Var.y != null) {
                invalidate();
            }
            Runnable runnable = do5.c;
            if (runnable != null) {
                runnable.run();
                do5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        l73 l73Var = this.x;
        ec9 ec9Var = l73Var.n;
        if (l73Var.z == 1 || !(ec9Var == null || ec9Var.getDelegate() == null || !ec9Var.getDelegate().y())) {
            l73Var.m.g0.invalidate();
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
        l73 l73Var = this.x;
        ec9 ec9Var = l73Var.n;
        byte b = l73Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = ec9Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = am.M(12.0f) + (am.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (am.M(36.0f) << 3) + am.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (ec9Var.G0) {
                int ceil = (int) Math.ceil(l73Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = am.M(8.0f) + (am.M(36.0f) * ceil);
                } else {
                    M = am.M(36.0f) << 3;
                    M2 = am.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(am.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = am.M(36.0f) << 3;
        M2 = am.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // bwb
    public final void updateColors() {
        Paint paint;
        try {
            l73 l73Var = this.x;
            if (l73Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(jwb.w0(jwb.G8, l73Var.t));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
