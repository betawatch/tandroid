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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i43 extends FrameLayout implements xue {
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
    public final /* synthetic */ j43 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i43(j43 j43Var, Context context) {
        super(context);
        this.x = j43Var;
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
        int M = pm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = eve.Ee;
        ave aveVar = j43Var.t;
        fwe.x(this, mutate, i, aveVar, PorterDuff.Mode.MULTIPLY);
        if (j43Var.z == 2) {
            paint.setColor(im2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(eve.u0(eve.A8, aveVar));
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
        o59 o59Var;
        byte b3;
        o59 o59Var2;
        byte b4;
        float f4;
        vm vmVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        o59 o59Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        o59 o59Var4;
        RectF rectF7;
        vm vmVar2;
        int[] iArr;
        vm vmVar3;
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
        a69 a69Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        j43 j43Var = this.x;
        RectF rectF8 = j43Var.f;
        byte b8 = j43Var.z;
        RectF rectF9 = j43Var.i;
        wh1 wh1Var = j43Var.m;
        o59 o59Var5 = j43Var.n;
        if (j43Var.l) {
            float i4 = Utilities.i(j43Var.j, 1.0f, 0.0f);
            RectF rectF10 = pm.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(o59Var5.x);
                rectF8.offset(j43Var.g, j43Var.h);
            }
            pm.Z1(j43Var.j, rectF8, rectF10, rectF9);
            float V1 = pm.V1(j43Var.e, pm.M(b8 == 5 ? 20.0f : 8.0f), j43Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (o59Var5.getDelegate() != null && o59Var5.getDelegate().e1())) {
                f = 1.0f;
                n59 delegate = o59Var5.getDelegate();
                float x = getX();
                i43 i43Var = j43Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.z0(canvas, rectF9, V1, x, b8 == 1 ? i43Var.getY() - pm.m : i43Var.getY() + j43Var.c.getY(), jq7.d4, true);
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
                zm0 zm0Var = j43Var.A;
                Paint paint = this.c;
                if (zm0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = pm.Q;
                    rectF10.round(rect2);
                    rect2.inset(-pm.M(8.0f), -pm.M(8.0f));
                    j43Var.A.setBounds(rect2);
                    j43Var.A.setAlpha(paint.getAlpha());
                    j43Var.A.s(V1);
                    j43Var.A.draw(canvas2);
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
            if (o59Var5.V0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = o59Var5.V0.getY() + rectF.top;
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
                        canvas2.saveLayerAlpha(0.0f, 0.0f, o59Var5.V0.getMeasuredWidth(), o59Var5.V0.getMeasuredHeight(), (int) ((f - j43Var.j) * o59Var5.V0.getAlpha() * f2), 31);
                        o59Var5.V0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = o59Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = V1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, o59Var5.V0.getMeasuredWidth(), o59Var5.V0.getMeasuredHeight(), (int) ((f - j43Var.j) * o59Var5.V0.getAlpha() * f2), 31);
                o59Var5.V0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = V1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - o59Var5.x.width()) + (rectF.left - o59Var5.x.left);
            if (j43Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - o59Var5.x.height()) + (rectF.top - o59Var5.x.top));
                float max = (Math.max(0.25f, Math.min(o59Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                o59Var5.c(o59Var5.I * max, max, o59Var5.J * max, o59Var5.Q0 == b2 ? jq7.d4 : (int) vd4.g(1.0f, o59Var5.A0, Utilities.i(o59Var5.A0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                o59Var = o59Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                o59Var = o59Var5;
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
            if (o59Var != null) {
                for (int childCount = wh1Var.l0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (wh1Var.l0.getChildAt(childCount) instanceof n0a) {
                        n0a n0aVar = (n0a) wh1Var.l0.getChildAt(childCount);
                        if (n0aVar.y && (a69Var = n0aVar.x) != null) {
                            hashMap.put(a69Var, n0aVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, vd4.A(1.0f, j43Var.j, o59Var.d() + o59Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (wh1Var.m0.getVisibility() == 0 ? wh1Var.m0.getAlpha() : 0.0f), 1.0f - j43Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (wh1Var.l0.getX() + wh1Var.getX());
                int y2 = (int) (wh1Var.l0.getY() + wh1Var.getY());
                boolean z2 = wh1Var.h0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (pm.M(36.0f) * j43Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, wh1Var.l0.getMeasuredWidth() + y2, wh1Var.l0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < o59Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? o59Var.D0 : o59Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        o59Var3 = o59Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof m59) {
                            m59 m59Var = (m59) childAt;
                            l59 l59Var = m59Var.a;
                            l59 l59Var2 = m59Var.b;
                            ln8 ln8Var = m59Var.f;
                            if (ln8Var != null) {
                                ln8Var.setAlpha(1.0f - j43Var.j);
                            }
                            n0a n0aVar2 = (n0a) hashMap.get(m59Var.e);
                            if (n0aVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= o59Var.b.getX();
                                    f10 = y3 - o59Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((wh1Var.l0.getX() + (wh1Var.getX() + n0aVar2.getX())) - l59Var2.getX()) - pm.M(1.0f);
                                float y4 = (wh1Var.l0.getY() + (wh1Var.k0.getY() + (wh1Var.getY() + n0aVar2.getY()))) - l59Var2.getY();
                                float measuredWidth = n0aVar2.getMeasuredWidth();
                                if (n0aVar2.N) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float V12 = pm.V1(x3, f13, j43Var.j);
                                        float f24 = x3;
                                        float V13 = pm.V1(f10, f23, j43Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / l59Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = pm.V1(1.0f, measuredWidth2, j43Var.j);
                                        if (m59Var.H != 0) {
                                            f14 = pm.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (m59Var.x) {
                                            f14 = pm.M(6.0f);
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
                                                this.f = pm.V1((rectF6.left + f24) - f13, 0.0f, j43Var.j);
                                                this.h = pm.V1((rectF6.top + f25) - f23, 0.0f, j43Var.j);
                                                this.n = pm.V1(1.0f / measuredWidth2, 1.0f, j43Var.j);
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
                                    f11 = x4 - pm.M(0.33f);
                                    y4 -= pm.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = n0aVar2.N ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float V122 = pm.V1(x3, f13, j43Var.j);
                                float f242 = x3;
                                float V132 = pm.V1(f10, f232, j43Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / l59Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = pm.V1(1.0f, measuredWidth22, j43Var.j);
                                if (m59Var.H != 0) {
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
                                canvas2.translate(l59Var2.getX() + childAt.getX(), l59Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (n0aVar2 != null) {
                                if (n0aVar2.N) {
                                    float measuredWidth3 = m59Var.getMeasuredWidth() / f4;
                                    float measuredHeight = m59Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = m59Var.getMeasuredWidth() - pm.M(f4);
                                    float V14 = pm.V1(measuredWidth4, (n0aVar2.getMeasuredWidth() - pm.M(f4)) / f9, j43Var.j);
                                    RectF rectF11 = pm.P;
                                    float f28 = V14 / f4;
                                    rectF7 = rectF6;
                                    o59Var4 = o59Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float V15 = pm.V1(measuredWidth4 / f4, pm.M(4.0f), j43Var.j);
                                    canvas2.drawRoundRect(rectF11, V15, V15, wh1Var.P);
                                } else {
                                    o59Var4 = o59Var;
                                    rectF7 = rectF6;
                                }
                                m59Var.y = false;
                                if (f5 == 0.0f) {
                                    m59Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = l59Var2.getImageReceiver();
                                    m59Var.a();
                                    en enVar = l59Var2.e;
                                    if (enVar != null && (vmVar3 = enVar.k) != null) {
                                        imageReceiver = vmVar3;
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
                                    imageReceiver.p0((int) pm.V1(f6, 0.0f, j43Var.j), (int) pm.V1(f7, 0.0f, j43Var.j), (int) pm.V1(f8, 0.0f, j43Var.j), (int) pm.V1(f5, 0.0f, j43Var.j));
                                    m59Var.draw(canvas2);
                                    imageReceiver.q0(iArr);
                                }
                                boolean z3 = z;
                                m59Var.y = z3;
                                if (!n0aVar2.b) {
                                    n0aVar2.b = z3;
                                    n0aVar2.invalidate();
                                }
                            } else {
                                o59Var4 = o59Var;
                                rectF7 = rectF6;
                                if (m59Var.r && l59Var2.getImageReceiver().x() == null) {
                                    float alpha = l59Var.getImageReceiver().getAlpha();
                                    l59Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    l59Var.draw(canvas2);
                                    l59Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    m59Var.a();
                                    ImageReceiver imageReceiver2 = l59Var2.getImageReceiver();
                                    en enVar2 = l59Var2.e;
                                    if (enVar2 != null && (vmVar2 = enVar2.k) != null) {
                                        imageReceiver2 = vmVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    l59Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (l59Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            o59Var3 = o59Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            o59Var3 = o59Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - o59Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - j43Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    o59Var = o59Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                o59Var2 = o59Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                o59Var2 = o59Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = j43Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    o59Var2.setSkipDraw(true);
                }
                j43Var.G++;
            }
            Paint paint2 = wh1Var.c2;
            c0a c0aVar = wh1Var.l0;
            ImageReceiver imageReceiver3 = wh1Var.Z0;
            if (wh1Var.W0 != null) {
                imageReceiver3.n0(this);
                n0a n0aVar3 = wh1Var.W0;
                if (n0aVar3 != null) {
                    float f30 = wh1Var.Y0;
                    if (f30 != 1.0f && !wh1Var.X0 && wh1Var.l1) {
                        float f31 = f30 + 0.010666667f;
                        wh1Var.Y0 = f31;
                        if (f31 >= 1.0f) {
                            wh1Var.Y0 = 1.0f;
                            b1a b1aVar = wh1Var.L;
                            if (b1aVar != null) {
                                boolean z4 = n0aVar3.r;
                                o59 o59Var6 = (o59) ((pk6) b1aVar).b;
                                if (z4) {
                                    o59Var6.i(n0aVar3, n0aVar3.x, true);
                                } else {
                                    long j = n0aVar3.e.documentId;
                                    a69 a69Var2 = new a69();
                                    a69Var2.g = j;
                                    a69Var2.h = j;
                                    o59Var6.i(n0aVar3, a69Var2, true);
                                }
                            }
                        }
                        n0a n0aVar4 = wh1Var.W0;
                        f30 = wh1Var.Y0;
                        n0aVar4.I = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(wh1Var.W0.getX() + c0aVar.getX(), wh1Var.W0.getY() + c0aVar.getY() + wh1Var.k0.getY());
                    paint2.setColor(eve.u0(eve.A8, wh1Var.d1));
                    canvas2.drawRect(0.0f, 0.0f, wh1Var.W0.getMeasuredWidth(), wh1Var.W0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, wh1Var.W0.getMeasuredWidth() / f4, wh1Var.W0.getMeasuredHeight());
                    n0a n0aVar5 = wh1Var.W0;
                    if (!n0aVar5.r) {
                        imageReceiver3 = n0aVar5.n;
                    }
                    en enVar3 = wh1Var.a1;
                    if (enVar3 != null && (vmVar = enVar3.k) != null && vmVar.A()) {
                        imageReceiver3 = wh1Var.a1.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.g0(0.0f, 0.0f, wh1Var.W0.getMeasuredWidth(), wh1Var.W0.getMeasuredHeight());
                        imageReceiver3.g(canvas2);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (j43Var.y != null) {
                invalidate();
            }
            Runnable runnable = ek5.c;
            if (runnable != null) {
                runnable.run();
                ek5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        j43 j43Var = this.x;
        o59 o59Var = j43Var.n;
        if (j43Var.z == 1 || !(o59Var == null || o59Var.getDelegate() == null || !o59Var.getDelegate().e1())) {
            j43Var.m.j0.invalidate();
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
        j43 j43Var = this.x;
        o59 o59Var = j43Var.n;
        byte b = j43Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = o59Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = pm.M(12.0f) + (pm.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (pm.M(36.0f) << 3) + pm.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (o59Var.J0) {
                int ceil = (int) Math.ceil(j43Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = pm.M(8.0f) + (pm.M(36.0f) * ceil);
                } else {
                    M = pm.M(36.0f) << 3;
                    M2 = pm.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(pm.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = pm.M(36.0f) << 3;
        M2 = pm.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        Paint paint;
        try {
            j43 j43Var = this.x;
            if (j43Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(eve.u0(eve.A8, j43Var.t));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
