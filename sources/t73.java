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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class t73 extends FrameLayout implements h0c {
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
    public final /* synthetic */ u73 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t73(u73 u73Var, Context context) {
        super(context);
        this.x = u73Var;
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
        int M = bm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = p0c.Ee;
        k0c k0cVar = u73Var.t;
        r1c.x(this, mutate, i, k0cVar, PorterDuff.Mode.MULTIPLY);
        if (u73Var.z == 2) {
            paint.setColor(fp2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(p0c.u0(p0c.A8, k0cVar));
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
        hf9 hf9Var;
        byte b3;
        hf9 hf9Var2;
        byte b4;
        float f4;
        hm hmVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        hf9 hf9Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        hf9 hf9Var4;
        RectF rectF7;
        hm hmVar2;
        int[] iArr;
        hm hmVar3;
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
        vf9 vf9Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        u73 u73Var = this.x;
        RectF rectF8 = u73Var.f;
        byte b8 = u73Var.z;
        RectF rectF9 = u73Var.i;
        q73 q73Var = u73Var.m;
        hf9 hf9Var5 = u73Var.n;
        if (u73Var.l) {
            float i4 = Utilities.i(u73Var.j, 1.0f, 0.0f);
            RectF rectF10 = bm.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(hf9Var5.x);
                rectF8.offset(u73Var.g, u73Var.h);
            }
            bm.Z1(u73Var.j, rectF8, rectF10, rectF9);
            float V1 = bm.V1(u73Var.e, bm.M(b8 == 5 ? 20.0f : 8.0f), u73Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (hf9Var5.getDelegate() != null && hf9Var5.getDelegate().B())) {
                f = 1.0f;
                gf9 delegate = hf9Var5.getDelegate();
                float x = getX();
                t73 t73Var = u73Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.w(canvas, rectF9, V1, x, b8 == 1 ? t73Var.getY() - bm.m : t73Var.getY() + u73Var.c.getY(), xw7.d4, true);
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
                qm0 qm0Var = u73Var.A;
                Paint paint = this.c;
                if (qm0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = bm.Q;
                    rectF10.round(rect2);
                    rect2.inset(-bm.M(8.0f), -bm.M(8.0f));
                    u73Var.A.setBounds(rect2);
                    u73Var.A.setAlpha(paint.getAlpha());
                    u73Var.A.s(V1);
                    u73Var.A.draw(canvas2);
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
            if (hf9Var5.S0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = hf9Var5.S0.getY() + rectF.top;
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
                        canvas2.saveLayerAlpha(0.0f, 0.0f, hf9Var5.S0.getMeasuredWidth(), hf9Var5.S0.getMeasuredHeight(), (int) ((f - u73Var.j) * hf9Var5.S0.getAlpha() * f2), 31);
                        hf9Var5.S0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = hf9Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = V1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, hf9Var5.S0.getMeasuredWidth(), hf9Var5.S0.getMeasuredHeight(), (int) ((f - u73Var.j) * hf9Var5.S0.getAlpha() * f2), 31);
                hf9Var5.S0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = V1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - hf9Var5.x.width()) + (rectF.left - hf9Var5.x.left);
            if (u73Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - hf9Var5.x.height()) + (rectF.top - hf9Var5.x.top));
                float max = (Math.max(0.25f, Math.min(hf9Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                hf9Var5.c(hf9Var5.F * max, max, hf9Var5.G * max, hf9Var5.N0 == b2 ? xw7.d4 : (int) ho4.f(1.0f, hf9Var5.x0, Utilities.i(hf9Var5.x0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                hf9Var = hf9Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                hf9Var = hf9Var5;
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
            if (hf9Var != null) {
                for (int childCount = q73Var.i0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (q73Var.i0.getChildAt(childCount) instanceof sba) {
                        sba sbaVar = (sba) q73Var.i0.getChildAt(childCount);
                        if (sbaVar.y && (vf9Var = sbaVar.x) != null) {
                            hashMap.put(vf9Var, sbaVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, ho4.z(1.0f, u73Var.j, hf9Var.d() + hf9Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (q73Var.j0.getVisibility() == 0 ? q73Var.j0.getAlpha() : 0.0f), 1.0f - u73Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (q73Var.i0.getX() + q73Var.getX());
                int y2 = (int) (q73Var.i0.getY() + q73Var.getY());
                boolean z2 = q73Var.e0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (bm.M(36.0f) * u73Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, q73Var.i0.getMeasuredWidth() + y2, q73Var.i0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < hf9Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? hf9Var.A0 : hf9Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        hf9Var3 = hf9Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof ff9) {
                            ff9 ff9Var = (ff9) childAt;
                            ef9 ef9Var = ff9Var.a;
                            ef9 ef9Var2 = ff9Var.b;
                            qv8 qv8Var = ff9Var.f;
                            if (qv8Var != null) {
                                qv8Var.setAlpha(1.0f - u73Var.j);
                            }
                            sba sbaVar2 = (sba) hashMap.get(ff9Var.e);
                            if (sbaVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= hf9Var.b.getX();
                                    f10 = y3 - hf9Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((q73Var.i0.getX() + (q73Var.getX() + sbaVar2.getX())) - ef9Var2.getX()) - bm.M(1.0f);
                                float y4 = (q73Var.i0.getY() + (q73Var.h0.getY() + (q73Var.getY() + sbaVar2.getY()))) - ef9Var2.getY();
                                float measuredWidth = sbaVar2.getMeasuredWidth();
                                if (sbaVar2.K) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float V12 = bm.V1(x3, f13, u73Var.j);
                                        float f24 = x3;
                                        float V13 = bm.V1(f10, f23, u73Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / ef9Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = bm.V1(1.0f, measuredWidth2, u73Var.j);
                                        if (ff9Var.E != 0) {
                                            f14 = bm.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (ff9Var.x) {
                                            f14 = bm.M(6.0f);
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
                                                this.f = bm.V1((rectF6.left + f24) - f13, 0.0f, u73Var.j);
                                                this.h = bm.V1((rectF6.top + f25) - f23, 0.0f, u73Var.j);
                                                this.n = bm.V1(1.0f / measuredWidth2, 1.0f, u73Var.j);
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
                                    f11 = x4 - bm.M(0.33f);
                                    y4 -= bm.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = sbaVar2.K ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float V122 = bm.V1(x3, f13, u73Var.j);
                                float f242 = x3;
                                float V132 = bm.V1(f10, f232, u73Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / ef9Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = bm.V1(1.0f, measuredWidth22, u73Var.j);
                                if (ff9Var.E != 0) {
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
                                canvas2.translate(ef9Var2.getX() + childAt.getX(), ef9Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (sbaVar2 != null) {
                                if (sbaVar2.K) {
                                    float measuredWidth3 = ff9Var.getMeasuredWidth() / f4;
                                    float measuredHeight = ff9Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = ff9Var.getMeasuredWidth() - bm.M(f4);
                                    float V14 = bm.V1(measuredWidth4, (sbaVar2.getMeasuredWidth() - bm.M(f4)) / f9, u73Var.j);
                                    RectF rectF11 = bm.P;
                                    float f28 = V14 / f4;
                                    rectF7 = rectF6;
                                    hf9Var4 = hf9Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float V15 = bm.V1(measuredWidth4 / f4, bm.M(4.0f), u73Var.j);
                                    canvas2.drawRoundRect(rectF11, V15, V15, q73Var.M);
                                } else {
                                    hf9Var4 = hf9Var;
                                    rectF7 = rectF6;
                                }
                                ff9Var.y = false;
                                if (f5 == 0.0f) {
                                    ff9Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = ef9Var2.getImageReceiver();
                                    ff9Var.a();
                                    qm qmVar = ef9Var2.e;
                                    if (qmVar != null && (hmVar3 = qmVar.k) != null) {
                                        imageReceiver = hmVar3;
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
                                    imageReceiver.p0((int) bm.V1(f6, 0.0f, u73Var.j), (int) bm.V1(f7, 0.0f, u73Var.j), (int) bm.V1(f8, 0.0f, u73Var.j), (int) bm.V1(f5, 0.0f, u73Var.j));
                                    ff9Var.draw(canvas2);
                                    imageReceiver.q0(iArr);
                                }
                                boolean z3 = z;
                                ff9Var.y = z3;
                                if (!sbaVar2.b) {
                                    sbaVar2.b = z3;
                                    sbaVar2.invalidate();
                                }
                            } else {
                                hf9Var4 = hf9Var;
                                rectF7 = rectF6;
                                if (ff9Var.r && ef9Var2.getImageReceiver().x() == null) {
                                    float alpha = ef9Var.getImageReceiver().getAlpha();
                                    ef9Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    ef9Var.draw(canvas2);
                                    ef9Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    ff9Var.a();
                                    ImageReceiver imageReceiver2 = ef9Var2.getImageReceiver();
                                    qm qmVar2 = ef9Var2.e;
                                    if (qmVar2 != null && (hmVar2 = qmVar2.k) != null) {
                                        imageReceiver2 = hmVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    ef9Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (ef9Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            hf9Var3 = hf9Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            hf9Var3 = hf9Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - hf9Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - u73Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    hf9Var = hf9Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                hf9Var2 = hf9Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                hf9Var2 = hf9Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = u73Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    hf9Var2.setSkipDraw(true);
                }
                u73Var.G++;
            }
            Paint paint2 = q73Var.Z1;
            gba gbaVar = q73Var.i0;
            ImageReceiver imageReceiver3 = q73Var.W0;
            if (q73Var.T0 != null) {
                imageReceiver3.n0(this);
                sba sbaVar3 = q73Var.T0;
                if (sbaVar3 != null) {
                    float f30 = q73Var.V0;
                    if (f30 != 1.0f && !q73Var.U0 && q73Var.i1) {
                        float f31 = f30 + 0.010666667f;
                        q73Var.V0 = f31;
                        if (f31 >= 1.0f) {
                            q73Var.V0 = 1.0f;
                            hca hcaVar = q73Var.I;
                            if (hcaVar != null) {
                                boolean z4 = sbaVar3.r;
                                hf9 hf9Var6 = (hf9) ((cq6) hcaVar).b;
                                if (z4) {
                                    hf9Var6.i(sbaVar3, sbaVar3.x, true);
                                } else {
                                    long j = sbaVar3.e.documentId;
                                    vf9 vf9Var2 = new vf9();
                                    vf9Var2.g = j;
                                    vf9Var2.h = j;
                                    hf9Var6.i(sbaVar3, vf9Var2, true);
                                }
                            }
                        }
                        sba sbaVar4 = q73Var.T0;
                        f30 = q73Var.V0;
                        sbaVar4.F = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(q73Var.T0.getX() + gbaVar.getX(), q73Var.T0.getY() + gbaVar.getY() + q73Var.h0.getY());
                    paint2.setColor(p0c.u0(p0c.A8, q73Var.a1));
                    canvas2.drawRect(0.0f, 0.0f, q73Var.T0.getMeasuredWidth(), q73Var.T0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, q73Var.T0.getMeasuredWidth() / f4, q73Var.T0.getMeasuredHeight());
                    sba sbaVar5 = q73Var.T0;
                    if (!sbaVar5.r) {
                        imageReceiver3 = sbaVar5.n;
                    }
                    qm qmVar3 = q73Var.X0;
                    if (qmVar3 != null && (hmVar = qmVar3.k) != null && hmVar.A()) {
                        imageReceiver3 = q73Var.X0.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.g0(0.0f, 0.0f, q73Var.T0.getMeasuredWidth(), q73Var.T0.getMeasuredHeight());
                        imageReceiver3.g(canvas2);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (u73Var.y != null) {
                invalidate();
            }
            Runnable runnable = op5.c;
            if (runnable != null) {
                runnable.run();
                op5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        u73 u73Var = this.x;
        hf9 hf9Var = u73Var.n;
        if (u73Var.z == 1 || !(hf9Var == null || hf9Var.getDelegate() == null || !hf9Var.getDelegate().B())) {
            u73Var.m.g0.invalidate();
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
        u73 u73Var = this.x;
        hf9 hf9Var = u73Var.n;
        byte b = u73Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = hf9Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = bm.M(12.0f) + (bm.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (bm.M(36.0f) << 3) + bm.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (hf9Var.G0) {
                int ceil = (int) Math.ceil(u73Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = bm.M(8.0f) + (bm.M(36.0f) * ceil);
                } else {
                    M = bm.M(36.0f) << 3;
                    M2 = bm.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(bm.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = bm.M(36.0f) << 3;
        M2 = bm.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        Paint paint;
        try {
            u73 u73Var = this.x;
            if (u73Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(p0c.u0(p0c.A8, u73Var.t));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
