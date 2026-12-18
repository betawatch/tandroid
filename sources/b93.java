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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b93 extends FrameLayout implements c6c {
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
    public final /* synthetic */ c93 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b93(c93 c93Var, Context context) {
        super(context);
        this.x = c93Var;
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
        int M = cm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = j6c.Ee;
        f6c f6cVar = c93Var.t;
        m7c.x(this, mutate, i, f6cVar, PorterDuff.Mode.MULTIPLY);
        if (c93Var.z == 2) {
            paint.setColor(lq2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(j6c.u0(j6c.A8, f6cVar));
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
        hk9 hk9Var;
        byte b3;
        hk9 hk9Var2;
        byte b4;
        float f4;
        im imVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        hk9 hk9Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        hk9 hk9Var4;
        RectF rectF7;
        im imVar2;
        int[] iArr;
        im imVar3;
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
        vk9 vk9Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        c93 c93Var = this.x;
        RectF rectF8 = c93Var.f;
        byte b8 = c93Var.z;
        RectF rectF9 = c93Var.i;
        y83 y83Var = c93Var.m;
        hk9 hk9Var5 = c93Var.n;
        if (c93Var.l) {
            float i4 = Utilities.i(c93Var.j, 1.0f, 0.0f);
            RectF rectF10 = cm.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(hk9Var5.x);
                rectF8.offset(c93Var.g, c93Var.h);
            }
            cm.Y1(c93Var.j, rectF8, rectF10, rectF9);
            float U1 = cm.U1(c93Var.e, cm.M(b8 == 5 ? 20.0f : 8.0f), c93Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (hk9Var5.getDelegate() != null && hk9Var5.getDelegate().S())) {
                f = 1.0f;
                gk9 delegate = hk9Var5.getDelegate();
                float x = getX();
                b93 b93Var = c93Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.K(canvas, rectF9, U1, x, b8 == 1 ? b93Var.getY() - cm.m : b93Var.getY() + c93Var.c.getY(), v18.d4, true);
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
                hn0 hn0Var = c93Var.A;
                Paint paint = this.c;
                if (hn0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = cm.Q;
                    rectF10.round(rect2);
                    rect2.inset(-cm.M(8.0f), -cm.M(8.0f));
                    c93Var.A.setBounds(rect2);
                    c93Var.A.setAlpha(paint.getAlpha());
                    c93Var.A.s(U1);
                    c93Var.A.draw(canvas2);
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
            if (hk9Var5.V0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = hk9Var5.V0.getY() + rectF.top;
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
                        canvas2.saveLayerAlpha(0.0f, 0.0f, hk9Var5.V0.getMeasuredWidth(), hk9Var5.V0.getMeasuredHeight(), (int) ((f - c93Var.j) * hk9Var5.V0.getAlpha() * f2), 31);
                        hk9Var5.V0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = hk9Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = U1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, hk9Var5.V0.getMeasuredWidth(), hk9Var5.V0.getMeasuredHeight(), (int) ((f - c93Var.j) * hk9Var5.V0.getAlpha() * f2), 31);
                hk9Var5.V0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = U1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - hk9Var5.x.width()) + (rectF.left - hk9Var5.x.left);
            if (c93Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - hk9Var5.x.height()) + (rectF.top - hk9Var5.x.top));
                float max = (Math.max(0.25f, Math.min(hk9Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                hk9Var5.c(hk9Var5.I * max, max, hk9Var5.J * max, hk9Var5.Q0 == b2 ? v18.d4 : (int) nk4.h(1.0f, hk9Var5.A0, Utilities.i(hk9Var5.A0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                hk9Var = hk9Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                hk9Var = hk9Var5;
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
            if (hk9Var != null) {
                for (int childCount = y83Var.l0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (y83Var.l0.getChildAt(childCount) instanceof rha) {
                        rha rhaVar = (rha) y83Var.l0.getChildAt(childCount);
                        if (rhaVar.y && (vk9Var = rhaVar.x) != null) {
                            hashMap.put(vk9Var, rhaVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, nk4.z(1.0f, c93Var.j, hk9Var.d() + hk9Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (y83Var.m0.getVisibility() == 0 ? y83Var.m0.getAlpha() : 0.0f), 1.0f - c93Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (y83Var.l0.getX() + y83Var.getX());
                int y2 = (int) (y83Var.l0.getY() + y83Var.getY());
                boolean z2 = y83Var.h0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (cm.M(36.0f) * c93Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, y83Var.l0.getMeasuredWidth() + y2, y83Var.l0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < hk9Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? hk9Var.D0 : hk9Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        hk9Var3 = hk9Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof fk9) {
                            fk9 fk9Var = (fk9) childAt;
                            ek9 ek9Var = fk9Var.a;
                            ek9 ek9Var2 = fk9Var.b;
                            r09 r09Var = fk9Var.f;
                            if (r09Var != null) {
                                r09Var.setAlpha(1.0f - c93Var.j);
                            }
                            rha rhaVar2 = (rha) hashMap.get(fk9Var.e);
                            if (rhaVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= hk9Var.b.getX();
                                    f10 = y3 - hk9Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((y83Var.l0.getX() + (y83Var.getX() + rhaVar2.getX())) - ek9Var2.getX()) - cm.M(1.0f);
                                float y4 = (y83Var.l0.getY() + (y83Var.k0.getY() + (y83Var.getY() + rhaVar2.getY()))) - ek9Var2.getY();
                                float measuredWidth = rhaVar2.getMeasuredWidth();
                                if (rhaVar2.N) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float U12 = cm.U1(x3, f13, c93Var.j);
                                        float f24 = x3;
                                        float U13 = cm.U1(f10, f23, c93Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / ek9Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = cm.U1(1.0f, measuredWidth2, c93Var.j);
                                        if (fk9Var.H != 0) {
                                            f14 = cm.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (fk9Var.x) {
                                            f14 = cm.M(6.0f);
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
                                                this.f = cm.U1((rectF6.left + f24) - f13, 0.0f, c93Var.j);
                                                this.h = cm.U1((rectF6.top + f25) - f23, 0.0f, c93Var.j);
                                                this.n = cm.U1(1.0f / measuredWidth2, 1.0f, c93Var.j);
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
                                    f11 = x4 - cm.M(0.33f);
                                    y4 -= cm.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = rhaVar2.N ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float U122 = cm.U1(x3, f13, c93Var.j);
                                float f242 = x3;
                                float U132 = cm.U1(f10, f232, c93Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / ek9Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = cm.U1(1.0f, measuredWidth22, c93Var.j);
                                if (fk9Var.H != 0) {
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
                                canvas2.translate(ek9Var2.getX() + childAt.getX(), ek9Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (rhaVar2 != null) {
                                if (rhaVar2.N) {
                                    float measuredWidth3 = fk9Var.getMeasuredWidth() / f4;
                                    float measuredHeight = fk9Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = fk9Var.getMeasuredWidth() - cm.M(f4);
                                    float U14 = cm.U1(measuredWidth4, (rhaVar2.getMeasuredWidth() - cm.M(f4)) / f9, c93Var.j);
                                    RectF rectF11 = cm.P;
                                    float f28 = U14 / f4;
                                    rectF7 = rectF6;
                                    hk9Var4 = hk9Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float U15 = cm.U1(measuredWidth4 / f4, cm.M(4.0f), c93Var.j);
                                    canvas2.drawRoundRect(rectF11, U15, U15, y83Var.P);
                                } else {
                                    hk9Var4 = hk9Var;
                                    rectF7 = rectF6;
                                }
                                fk9Var.y = false;
                                if (f5 == 0.0f) {
                                    fk9Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = ek9Var2.getImageReceiver();
                                    fk9Var.a();
                                    rm rmVar = ek9Var2.e;
                                    if (rmVar != null && (imVar3 = rmVar.k) != null) {
                                        imageReceiver = imVar3;
                                    }
                                    int[] iArr2 = imageReceiver.a1;
                                    int i9 = 0;
                                    while (true) {
                                        iArr = this.d;
                                        if (i9 >= 4) {
                                            break;
                                        }
                                        iArr[i9] = iArr2[i9];
                                        i9++;
                                    }
                                    imageReceiver.q0((int) cm.U1(f6, 0.0f, c93Var.j), (int) cm.U1(f7, 0.0f, c93Var.j), (int) cm.U1(f8, 0.0f, c93Var.j), (int) cm.U1(f5, 0.0f, c93Var.j));
                                    fk9Var.draw(canvas2);
                                    imageReceiver.r0(iArr);
                                }
                                boolean z3 = z;
                                fk9Var.y = z3;
                                if (!rhaVar2.b) {
                                    rhaVar2.b = z3;
                                    rhaVar2.invalidate();
                                }
                            } else {
                                hk9Var4 = hk9Var;
                                rectF7 = rectF6;
                                if (fk9Var.r && ek9Var2.getImageReceiver().x() == null) {
                                    float alpha = ek9Var.getImageReceiver().getAlpha();
                                    ek9Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    ek9Var.draw(canvas2);
                                    ek9Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    fk9Var.a();
                                    ImageReceiver imageReceiver2 = ek9Var2.getImageReceiver();
                                    rm rmVar2 = ek9Var2.e;
                                    if (rmVar2 != null && (imVar2 = rmVar2.k) != null) {
                                        imageReceiver2 = imVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    ek9Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (ek9Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            hk9Var3 = hk9Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            hk9Var3 = hk9Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - hk9Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - c93Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    hk9Var = hk9Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                hk9Var2 = hk9Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                hk9Var2 = hk9Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = c93Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    hk9Var2.setSkipDraw(true);
                }
                c93Var.G++;
            }
            Paint paint2 = y83Var.c2;
            fha fhaVar = y83Var.l0;
            ImageReceiver imageReceiver3 = y83Var.Z0;
            if (y83Var.W0 != null) {
                imageReceiver3.o0(this);
                rha rhaVar3 = y83Var.W0;
                if (rhaVar3 != null) {
                    float f30 = y83Var.Y0;
                    if (f30 != 1.0f && !y83Var.X0 && y83Var.l1) {
                        float f31 = f30 + 0.010666667f;
                        y83Var.Y0 = f31;
                        if (f31 >= 1.0f) {
                            y83Var.Y0 = 1.0f;
                            gia giaVar = y83Var.L;
                            if (giaVar != null) {
                                boolean z4 = rhaVar3.r;
                                hk9 hk9Var6 = (hk9) ((uu6) giaVar).a;
                                if (z4) {
                                    hk9Var6.i(rhaVar3, rhaVar3.x, true);
                                } else {
                                    long j = rhaVar3.e.documentId;
                                    vk9 vk9Var2 = new vk9();
                                    vk9Var2.g = j;
                                    vk9Var2.h = j;
                                    hk9Var6.i(rhaVar3, vk9Var2, true);
                                }
                            }
                        }
                        rha rhaVar4 = y83Var.W0;
                        f30 = y83Var.Y0;
                        rhaVar4.I = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(y83Var.W0.getX() + fhaVar.getX(), y83Var.W0.getY() + fhaVar.getY() + y83Var.k0.getY());
                    paint2.setColor(j6c.u0(j6c.A8, y83Var.d1));
                    canvas2.drawRect(0.0f, 0.0f, y83Var.W0.getMeasuredWidth(), y83Var.W0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, y83Var.W0.getMeasuredWidth() / f4, y83Var.W0.getMeasuredHeight());
                    rha rhaVar5 = y83Var.W0;
                    if (!rhaVar5.r) {
                        imageReceiver3 = rhaVar5.n;
                    }
                    rm rmVar3 = y83Var.a1;
                    if (rmVar3 != null && (imVar = rmVar3.k) != null && imVar.A()) {
                        imageReceiver3 = y83Var.a1.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.h0(0.0f, 0.0f, y83Var.W0.getMeasuredWidth(), y83Var.W0.getMeasuredHeight());
                        imageReceiver3.g(canvas2);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (c93Var.y != null) {
                invalidate();
            }
            Runnable runnable = vt5.c;
            if (runnable != null) {
                runnable.run();
                vt5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        c93 c93Var = this.x;
        hk9 hk9Var = c93Var.n;
        if (c93Var.z == 1 || !(hk9Var == null || hk9Var.getDelegate() == null || !hk9Var.getDelegate().S())) {
            c93Var.m.j0.invalidate();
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
        c93 c93Var = this.x;
        hk9 hk9Var = c93Var.n;
        byte b = c93Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = hk9Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = cm.M(12.0f) + (cm.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (cm.M(36.0f) << 3) + cm.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (hk9Var.J0) {
                int ceil = (int) Math.ceil(c93Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = cm.M(8.0f) + (cm.M(36.0f) * ceil);
                } else {
                    M = cm.M(36.0f) << 3;
                    M2 = cm.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(cm.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = cm.M(36.0f) << 3;
        M2 = cm.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        Paint paint;
        try {
            c93 c93Var = this.x;
            if (c93Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(j6c.u0(j6c.A8, c93Var.t));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
