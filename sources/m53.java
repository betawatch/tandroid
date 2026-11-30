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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m53 extends FrameLayout implements hqb {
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
    public final /* synthetic */ n53 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m53(n53 n53Var, Context context) {
        super(context);
        this.x = n53Var;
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
        int i = pqb.Ke;
        kqb kqbVar = n53Var.t;
        nrb.x(this, mutate, i, kqbVar, PorterDuff.Mode.MULTIPLY);
        if (n53Var.z == 2) {
            paint.setColor(en2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(pqb.v0(pqb.G8, kqbVar));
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
        q69 q69Var;
        byte b3;
        q69 q69Var2;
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
        q69 q69Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        q69 q69Var4;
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
        e79 e79Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        n53 n53Var = this.x;
        RectF rectF8 = n53Var.f;
        byte b8 = n53Var.z;
        RectF rectF9 = n53Var.i;
        j53 j53Var = n53Var.m;
        q69 q69Var5 = n53Var.n;
        if (n53Var.l) {
            float i4 = Utilities.i(n53Var.j, 1.0f, 0.0f);
            RectF rectF10 = gl.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(q69Var5.x);
                rectF8.offset(n53Var.g, n53Var.h);
            }
            gl.W1(n53Var.j, rectF8, rectF10, rectF9);
            float S1 = gl.S1(n53Var.e, gl.M(b8 == 5 ? 20.0f : 8.0f), n53Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (q69Var5.getDelegate() != null && q69Var5.getDelegate().n())) {
                f = 1.0f;
                p69 delegate = q69Var5.getDelegate();
                float x = getX();
                m53 m53Var = n53Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.j(canvas, rectF9, S1, x, b8 == 1 ? m53Var.getY() - gl.m : m53Var.getY() + n53Var.c.getY(), ep7.d4, true);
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
                jl0 jl0Var = n53Var.A;
                Paint paint = this.c;
                if (jl0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = gl.Q;
                    rectF10.round(rect2);
                    rect2.inset(-gl.M(8.0f), -gl.M(8.0f));
                    n53Var.A.setBounds(rect2);
                    n53Var.A.setAlpha(paint.getAlpha());
                    n53Var.A.s(S1);
                    n53Var.A.draw(canvas2);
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
            if (q69Var5.S0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = q69Var5.S0.getY() + rectF.top;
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
                        canvas2.saveLayerAlpha(0.0f, 0.0f, q69Var5.S0.getMeasuredWidth(), q69Var5.S0.getMeasuredHeight(), (int) ((f - n53Var.j) * q69Var5.S0.getAlpha() * f2), 31);
                        q69Var5.S0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = q69Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = S1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, q69Var5.S0.getMeasuredWidth(), q69Var5.S0.getMeasuredHeight(), (int) ((f - n53Var.j) * q69Var5.S0.getAlpha() * f2), 31);
                q69Var5.S0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = S1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - q69Var5.x.width()) + (rectF.left - q69Var5.x.left);
            if (n53Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - q69Var5.x.height()) + (rectF.top - q69Var5.x.top));
                float max = (Math.max(0.25f, Math.min(q69Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                q69Var5.c(q69Var5.F * max, max, q69Var5.G * max, q69Var5.N0 == b2 ? ep7.d4 : (int) me4.z(1.0f, q69Var5.x0, Utilities.i(q69Var5.x0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                q69Var = q69Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                q69Var = q69Var5;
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
            if (q69Var != null) {
                for (int childCount = j53Var.i0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (j53Var.i0.getChildAt(childCount) instanceof h3a) {
                        h3a h3aVar = (h3a) j53Var.i0.getChildAt(childCount);
                        if (h3aVar.E && (e79Var = h3aVar.y) != null) {
                            hashMap.put(e79Var, h3aVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, me4.A(1.0f, n53Var.j, q69Var.d() + q69Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (j53Var.j0.getVisibility() == 0 ? j53Var.j0.getAlpha() : 0.0f), 1.0f - n53Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (j53Var.i0.getX() + j53Var.getX());
                int y2 = (int) (j53Var.i0.getY() + j53Var.getY());
                boolean z2 = j53Var.e0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (gl.M(36.0f) * n53Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, j53Var.i0.getMeasuredWidth() + y2, j53Var.i0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < q69Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? q69Var.A0 : q69Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        q69Var3 = q69Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof o69) {
                            o69 o69Var = (o69) childAt;
                            n69 n69Var = o69Var.a;
                            n69 n69Var2 = o69Var.b;
                            fn8 fn8Var = o69Var.f;
                            if (fn8Var != null) {
                                fn8Var.setAlpha(1.0f - n53Var.j);
                            }
                            h3a h3aVar2 = (h3a) hashMap.get(o69Var.e);
                            if (h3aVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= q69Var.b.getX();
                                    f10 = y3 - q69Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((j53Var.i0.getX() + (j53Var.getX() + h3aVar2.getX())) - n69Var2.getX()) - gl.M(1.0f);
                                float y4 = (j53Var.i0.getY() + (j53Var.h0.getY() + (j53Var.getY() + h3aVar2.getY()))) - n69Var2.getY();
                                float measuredWidth = h3aVar2.getMeasuredWidth();
                                if (h3aVar2.M) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float S12 = gl.S1(x3, f13, n53Var.j);
                                        float f24 = x3;
                                        float S13 = gl.S1(f10, f23, n53Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / n69Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = gl.S1(1.0f, measuredWidth2, n53Var.j);
                                        if (o69Var.E != 0) {
                                            f14 = gl.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (o69Var.x) {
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
                                                this.f = gl.S1((rectF6.left + f24) - f13, 0.0f, n53Var.j);
                                                this.h = gl.S1((rectF6.top + f25) - f23, 0.0f, n53Var.j);
                                                this.n = gl.S1(1.0f / measuredWidth2, 1.0f, n53Var.j);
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
                                float f26 = h3aVar2.M ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float S122 = gl.S1(x3, f13, n53Var.j);
                                float f242 = x3;
                                float S132 = gl.S1(f10, f232, n53Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / n69Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = gl.S1(1.0f, measuredWidth22, n53Var.j);
                                if (o69Var.E != 0) {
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
                                canvas2.translate(n69Var2.getX() + childAt.getX(), n69Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (h3aVar2 != null) {
                                if (h3aVar2.M) {
                                    float measuredWidth3 = o69Var.getMeasuredWidth() / f4;
                                    float measuredHeight = o69Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = o69Var.getMeasuredWidth() - gl.M(f4);
                                    float S14 = gl.S1(measuredWidth4, (h3aVar2.getMeasuredWidth() - gl.M(f4)) / f9, n53Var.j);
                                    RectF rectF11 = gl.P;
                                    float f28 = S14 / f4;
                                    rectF7 = rectF6;
                                    q69Var4 = q69Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float S15 = gl.S1(measuredWidth4 / f4, gl.M(4.0f), n53Var.j);
                                    canvas2.drawRoundRect(rectF11, S15, S15, j53Var.M);
                                } else {
                                    q69Var4 = q69Var;
                                    rectF7 = rectF6;
                                }
                                o69Var.y = false;
                                if (f5 == 0.0f) {
                                    o69Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = n69Var2.getImageReceiver();
                                    o69Var.a();
                                    vl vlVar = n69Var2.e;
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
                                    imageReceiver.r0((int) gl.S1(f6, 0.0f, n53Var.j), (int) gl.S1(f7, 0.0f, n53Var.j), (int) gl.S1(f8, 0.0f, n53Var.j), (int) gl.S1(f5, 0.0f, n53Var.j));
                                    o69Var.draw(canvas2);
                                    imageReceiver.s0(iArr);
                                }
                                boolean z3 = z;
                                o69Var.y = z3;
                                if (!h3aVar2.b) {
                                    h3aVar2.b = z3;
                                    h3aVar2.invalidate();
                                }
                            } else {
                                q69Var4 = q69Var;
                                rectF7 = rectF6;
                                if (o69Var.r && n69Var2.getImageReceiver().y() == null) {
                                    float alpha = n69Var.getImageReceiver().getAlpha();
                                    n69Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    n69Var.draw(canvas2);
                                    n69Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    o69Var.a();
                                    ImageReceiver imageReceiver2 = n69Var2.getImageReceiver();
                                    vl vlVar2 = n69Var2.e;
                                    if (vlVar2 != null && (mlVar2 = vlVar2.k) != null) {
                                        imageReceiver2 = mlVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    n69Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (n69Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            q69Var3 = q69Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            q69Var3 = q69Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - q69Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - n53Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    q69Var = q69Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                q69Var2 = q69Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                q69Var2 = q69Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = n53Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    q69Var2.setSkipDraw(true);
                }
                n53Var.G++;
            }
            Paint paint2 = j53Var.Z1;
            v2a v2aVar = j53Var.i0;
            ImageReceiver imageReceiver3 = j53Var.W0;
            if (j53Var.T0 != null) {
                imageReceiver3.p0(this);
                h3a h3aVar3 = j53Var.T0;
                if (h3aVar3 != null) {
                    float f30 = j53Var.V0;
                    if (f30 != 1.0f && !j53Var.U0 && j53Var.i1) {
                        float f31 = f30 + 0.010666667f;
                        j53Var.V0 = f31;
                        if (f31 >= 1.0f) {
                            j53Var.V0 = 1.0f;
                            w3a w3aVar = j53Var.I;
                            if (w3aVar != null) {
                                boolean z4 = h3aVar3.s;
                                q69 q69Var6 = (q69) ((wj6) w3aVar).b;
                                if (z4) {
                                    q69Var6.i(h3aVar3, h3aVar3.y, true);
                                } else {
                                    long j = h3aVar3.e.documentId;
                                    e79 e79Var2 = new e79();
                                    e79Var2.g = j;
                                    e79Var2.h = j;
                                    q69Var6.i(h3aVar3, e79Var2, true);
                                }
                            }
                        }
                        h3a h3aVar4 = j53Var.T0;
                        f30 = j53Var.V0;
                        h3aVar4.H = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(j53Var.T0.getX() + v2aVar.getX(), j53Var.T0.getY() + v2aVar.getY() + j53Var.h0.getY());
                    paint2.setColor(pqb.v0(pqb.G8, j53Var.a1));
                    canvas2.drawRect(0.0f, 0.0f, j53Var.T0.getMeasuredWidth(), j53Var.T0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, j53Var.T0.getMeasuredWidth() / f4, j53Var.T0.getMeasuredHeight());
                    h3a h3aVar5 = j53Var.T0;
                    if (!h3aVar5.s) {
                        imageReceiver3 = h3aVar5.r;
                    }
                    vl vlVar3 = j53Var.X0;
                    if (vlVar3 != null && (mlVar = vlVar3.k) != null && mlVar.B()) {
                        imageReceiver3 = j53Var.X0.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.i0(0.0f, 0.0f, j53Var.T0.getMeasuredWidth(), j53Var.T0.getMeasuredHeight());
                        imageReceiver3.h(canvas2, null);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (n53Var.y != null) {
                invalidate();
            }
            Runnable runnable = qj5.c;
            if (runnable != null) {
                runnable.run();
                qj5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        n53 n53Var = this.x;
        q69 q69Var = n53Var.n;
        if (n53Var.z == 1 || !(q69Var == null || q69Var.getDelegate() == null || !q69Var.getDelegate().n())) {
            n53Var.m.g0.invalidate();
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
        n53 n53Var = this.x;
        q69 q69Var = n53Var.n;
        byte b = n53Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = q69Var.getMeasuredWidth();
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
            if (q69Var.G0) {
                int ceil = (int) Math.ceil(n53Var.p.size() / 8.0f);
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

    @Override // hqb
    public final void updateColors() {
        Paint paint;
        try {
            n53 n53Var = this.x;
            if (n53Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(pqb.v0(pqb.G8, n53Var.t));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
