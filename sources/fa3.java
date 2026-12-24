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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fa3 extends FrameLayout implements e8c {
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
    public final /* synthetic */ ga3 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa3(ga3 ga3Var, Context context) {
        super(context);
        this.x = ga3Var;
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
        int M = cn.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = l8c.Ee;
        h8c h8cVar = ga3Var.t;
        n9c.x(this, mutate, i, h8cVar, PorterDuff.Mode.MULTIPLY);
        if (ga3Var.z == 2) {
            paint.setColor(or2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(l8c.u0(l8c.A8, h8cVar));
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
        bm9 bm9Var;
        byte b3;
        bm9 bm9Var2;
        byte b4;
        float f4;
        in inVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        bm9 bm9Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        bm9 bm9Var4;
        RectF rectF7;
        in inVar2;
        int[] iArr;
        in inVar3;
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
        pm9 pm9Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        ga3 ga3Var = this.x;
        RectF rectF8 = ga3Var.f;
        byte b8 = ga3Var.z;
        RectF rectF9 = ga3Var.i;
        ca3 ca3Var = ga3Var.m;
        bm9 bm9Var5 = ga3Var.n;
        if (ga3Var.l) {
            float i4 = Utilities.i(ga3Var.j, 1.0f, 0.0f);
            RectF rectF10 = cn.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(bm9Var5.x);
                rectF8.offset(ga3Var.g, ga3Var.h);
            }
            cn.Z1(ga3Var.j, rectF8, rectF10, rectF9);
            float V1 = cn.V1(ga3Var.e, cn.M(b8 == 5 ? 20.0f : 8.0f), ga3Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (bm9Var5.getDelegate() != null && bm9Var5.getDelegate().Q())) {
                f = 1.0f;
                am9 delegate = bm9Var5.getDelegate();
                float x = getX();
                fa3 fa3Var = ga3Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.H(canvas, rectF9, V1, x, b8 == 1 ? fa3Var.getY() - cn.m : fa3Var.getY() + ga3Var.c.getY(), j38.d4, true);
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
                io0 io0Var = ga3Var.A;
                Paint paint = this.c;
                if (io0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = cn.Q;
                    rectF10.round(rect2);
                    rect2.inset(-cn.M(8.0f), -cn.M(8.0f));
                    ga3Var.A.setBounds(rect2);
                    ga3Var.A.setAlpha(paint.getAlpha());
                    ga3Var.A.s(V1);
                    ga3Var.A.draw(canvas2);
                } else {
                    drawable.draw(canvas2);
                    canvas2.drawRoundRect(rectF9, V1, V1, paint);
                }
                rectF = rectF9;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                z = true;
            }
            if (bm9Var5.V0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = bm9Var5.V0.getY() + rectF.top;
                if (b8 == 3 || b8 == b) {
                    b7 = 5;
                } else {
                    b7 = 5;
                    if (b8 != 5) {
                        f20 = 0.0f;
                        canvas2.translate(f21, y - f20);
                        rectF2 = rectF8;
                        f3 = V1;
                        b2 = b7;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, bm9Var5.V0.getMeasuredWidth(), bm9Var5.V0.getMeasuredHeight(), (int) ((f - ga3Var.j) * bm9Var5.V0.getAlpha() * f2), 31);
                        bm9Var5.V0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = bm9Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = V1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, bm9Var5.V0.getMeasuredWidth(), bm9Var5.V0.getMeasuredHeight(), (int) ((f - ga3Var.j) * bm9Var5.V0.getAlpha() * f2), 31);
                bm9Var5.V0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = V1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - bm9Var5.x.width()) + (rectF.left - bm9Var5.x.left);
            if (ga3Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - bm9Var5.x.height()) + (rectF.top - bm9Var5.x.top));
                float max = (Math.max(0.25f, Math.min(bm9Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                bm9Var5.c(bm9Var5.I * max, max, bm9Var5.J * max, bm9Var5.Q0 == b2 ? j38.d4 : (int) rl4.h(1.0f, bm9Var5.A0, Utilities.i(bm9Var5.A0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                bm9Var = bm9Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                bm9Var = bm9Var5;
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
            if (bm9Var != null) {
                for (int childCount = ca3Var.l0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (ca3Var.l0.getChildAt(childCount) instanceof hja) {
                        hja hjaVar = (hja) ca3Var.l0.getChildAt(childCount);
                        if (hjaVar.y && (pm9Var = hjaVar.x) != null) {
                            hashMap.put(pm9Var, hjaVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, rl4.z(1.0f, ga3Var.j, bm9Var.d() + bm9Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (ca3Var.m0.getVisibility() == 0 ? ca3Var.m0.getAlpha() : 0.0f), 1.0f - ga3Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (ca3Var.l0.getX() + ca3Var.getX());
                int y2 = (int) (ca3Var.l0.getY() + ca3Var.getY());
                boolean z2 = ca3Var.h0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (cn.M(36.0f) * ga3Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, ca3Var.l0.getMeasuredWidth() + y2, ca3Var.l0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < bm9Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? bm9Var.D0 : bm9Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        bm9Var3 = bm9Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof zl9) {
                            zl9 zl9Var = (zl9) childAt;
                            yl9 yl9Var = zl9Var.a;
                            yl9 yl9Var2 = zl9Var.b;
                            e29 e29Var = zl9Var.f;
                            if (e29Var != null) {
                                e29Var.setAlpha(1.0f - ga3Var.j);
                            }
                            hja hjaVar2 = (hja) hashMap.get(zl9Var.e);
                            if (hjaVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= bm9Var.b.getX();
                                    f10 = y3 - bm9Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((ca3Var.l0.getX() + (ca3Var.getX() + hjaVar2.getX())) - yl9Var2.getX()) - cn.M(1.0f);
                                float y4 = (ca3Var.l0.getY() + (ca3Var.k0.getY() + (ca3Var.getY() + hjaVar2.getY()))) - yl9Var2.getY();
                                float measuredWidth = hjaVar2.getMeasuredWidth();
                                if (hjaVar2.N) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float V12 = cn.V1(x3, f13, ga3Var.j);
                                        float f24 = x3;
                                        float V13 = cn.V1(f10, f23, ga3Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / yl9Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = cn.V1(1.0f, measuredWidth2, ga3Var.j);
                                        if (zl9Var.H != 0) {
                                            f14 = cn.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (zl9Var.x) {
                                            f14 = cn.M(6.0f);
                                            f15 = f14;
                                            f16 = f15;
                                            f17 = f16;
                                            canvas2.translate(V12, V13);
                                            canvas2.scale(f9, f9);
                                            if (this.f == 0.0f || this.h != 0.0f) {
                                                f18 = f14;
                                                rectF6 = rectF2;
                                            } else {
                                                rectF6 = rectF2;
                                                f18 = f14;
                                                this.f = cn.V1((rectF6.left + f24) - f13, 0.0f, ga3Var.j);
                                                this.h = cn.V1((rectF6.top + f25) - f23, 0.0f, ga3Var.j);
                                                this.n = cn.V1(1.0f / measuredWidth2, 1.0f, ga3Var.j);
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
                                        canvas2.translate(V12, V13);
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
                                    f11 = x4 - cn.M(0.33f);
                                    y4 -= cn.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = hjaVar2.N ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float V122 = cn.V1(x3, f13, ga3Var.j);
                                float f242 = x3;
                                float V132 = cn.V1(f10, f232, ga3Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / yl9Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = cn.V1(1.0f, measuredWidth22, ga3Var.j);
                                if (zl9Var.H != 0) {
                                }
                                f17 = 0.0f;
                                canvas2.translate(V122, V132);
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
                                canvas2.translate(yl9Var2.getX() + childAt.getX(), yl9Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (hjaVar2 != null) {
                                if (hjaVar2.N) {
                                    float measuredWidth3 = zl9Var.getMeasuredWidth() / f4;
                                    float measuredHeight = zl9Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = zl9Var.getMeasuredWidth() - cn.M(f4);
                                    float V14 = cn.V1(measuredWidth4, (hjaVar2.getMeasuredWidth() - cn.M(f4)) / f9, ga3Var.j);
                                    RectF rectF11 = cn.P;
                                    float f28 = V14 / f4;
                                    rectF7 = rectF6;
                                    bm9Var4 = bm9Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float V15 = cn.V1(measuredWidth4 / f4, cn.M(4.0f), ga3Var.j);
                                    canvas2.drawRoundRect(rectF11, V15, V15, ca3Var.P);
                                } else {
                                    bm9Var4 = bm9Var;
                                    rectF7 = rectF6;
                                }
                                zl9Var.y = false;
                                if (f5 == 0.0f) {
                                    zl9Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = yl9Var2.getImageReceiver();
                                    zl9Var.a();
                                    rn rnVar = yl9Var2.e;
                                    if (rnVar != null && (inVar3 = rnVar.k) != null) {
                                        imageReceiver = inVar3;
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
                                    imageReceiver.q0((int) cn.V1(f6, 0.0f, ga3Var.j), (int) cn.V1(f7, 0.0f, ga3Var.j), (int) cn.V1(f8, 0.0f, ga3Var.j), (int) cn.V1(f5, 0.0f, ga3Var.j));
                                    zl9Var.draw(canvas2);
                                    imageReceiver.r0(iArr);
                                }
                                boolean z3 = z;
                                zl9Var.y = z3;
                                if (!hjaVar2.b) {
                                    hjaVar2.b = z3;
                                    hjaVar2.invalidate();
                                }
                            } else {
                                bm9Var4 = bm9Var;
                                rectF7 = rectF6;
                                if (zl9Var.r && yl9Var2.getImageReceiver().x() == null) {
                                    float alpha = yl9Var.getImageReceiver().getAlpha();
                                    yl9Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    yl9Var.draw(canvas2);
                                    yl9Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    zl9Var.a();
                                    ImageReceiver imageReceiver2 = yl9Var2.getImageReceiver();
                                    rn rnVar2 = yl9Var2.e;
                                    if (rnVar2 != null && (inVar2 = rnVar2.k) != null) {
                                        imageReceiver2 = inVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    yl9Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (yl9Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            bm9Var3 = bm9Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            bm9Var3 = bm9Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - bm9Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - ga3Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    bm9Var = bm9Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                bm9Var2 = bm9Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                bm9Var2 = bm9Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = ga3Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    bm9Var2.setSkipDraw(true);
                }
                ga3Var.G++;
            }
            Paint paint2 = ca3Var.c2;
            via viaVar = ca3Var.l0;
            ImageReceiver imageReceiver3 = ca3Var.Z0;
            if (ca3Var.W0 != null) {
                imageReceiver3.o0(this);
                hja hjaVar3 = ca3Var.W0;
                if (hjaVar3 != null) {
                    float f30 = ca3Var.Y0;
                    if (f30 != 1.0f && !ca3Var.X0 && ca3Var.l1) {
                        float f31 = f30 + 0.010666667f;
                        ca3Var.Y0 = f31;
                        if (f31 >= 1.0f) {
                            ca3Var.Y0 = 1.0f;
                            vja vjaVar = ca3Var.L;
                            if (vjaVar != null) {
                                boolean z4 = hjaVar3.r;
                                bm9 bm9Var6 = (bm9) ((ew6) vjaVar).a;
                                if (z4) {
                                    bm9Var6.i(hjaVar3, hjaVar3.x, true);
                                } else {
                                    long j = hjaVar3.e.documentId;
                                    pm9 pm9Var2 = new pm9();
                                    pm9Var2.g = j;
                                    pm9Var2.h = j;
                                    bm9Var6.i(hjaVar3, pm9Var2, true);
                                }
                            }
                        }
                        hja hjaVar4 = ca3Var.W0;
                        f30 = ca3Var.Y0;
                        hjaVar4.I = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(ca3Var.W0.getX() + viaVar.getX(), ca3Var.W0.getY() + viaVar.getY() + ca3Var.k0.getY());
                    paint2.setColor(l8c.u0(l8c.A8, ca3Var.d1));
                    canvas2.drawRect(0.0f, 0.0f, ca3Var.W0.getMeasuredWidth(), ca3Var.W0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, ca3Var.W0.getMeasuredWidth() / f4, ca3Var.W0.getMeasuredHeight());
                    hja hjaVar5 = ca3Var.W0;
                    if (!hjaVar5.r) {
                        imageReceiver3 = hjaVar5.n;
                    }
                    rn rnVar3 = ca3Var.a1;
                    if (rnVar3 != null && (inVar = rnVar3.k) != null && inVar.A()) {
                        imageReceiver3 = ca3Var.a1.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.h0(0.0f, 0.0f, ca3Var.W0.getMeasuredWidth(), ca3Var.W0.getMeasuredHeight());
                        imageReceiver3.g(canvas2);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (ga3Var.y != null) {
                invalidate();
            }
            Runnable runnable = cv5.c;
            if (runnable != null) {
                runnable.run();
                cv5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        ga3 ga3Var = this.x;
        bm9 bm9Var = ga3Var.n;
        if (ga3Var.z == 1 || !(bm9Var == null || bm9Var.getDelegate() == null || !bm9Var.getDelegate().Q())) {
            ga3Var.m.j0.invalidate();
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
        ga3 ga3Var = this.x;
        bm9 bm9Var = ga3Var.n;
        byte b = ga3Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = bm9Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = cn.M(12.0f) + (cn.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (cn.M(36.0f) << 3) + cn.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (bm9Var.J0) {
                int ceil = (int) Math.ceil(ga3Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = cn.M(8.0f) + (cn.M(36.0f) * ceil);
                } else {
                    M = cn.M(36.0f) << 3;
                    M2 = cn.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(cn.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = cn.M(36.0f) << 3;
        M2 = cn.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        Paint paint;
        try {
            ga3 ga3Var = this.x;
            if (ga3Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(l8c.u0(l8c.A8, ga3Var.t));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
