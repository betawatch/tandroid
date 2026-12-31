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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m53 extends FrameLayout implements tue {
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
        int M = pm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = ave.Ee;
        wue wueVar = n53Var.t;
        bwe.x(this, mutate, i, wueVar, PorterDuff.Mode.MULTIPLY);
        if (n53Var.z == 2) {
            paint.setColor(en2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(ave.u0(ave.A8, wueVar));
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
        c99 c99Var;
        byte b3;
        c99 c99Var2;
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
        c99 c99Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        c99 c99Var4;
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
        p99 p99Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        n53 n53Var = this.x;
        RectF rectF8 = n53Var.f;
        byte b8 = n53Var.z;
        RectF rectF9 = n53Var.i;
        j53 j53Var = n53Var.m;
        c99 c99Var5 = n53Var.n;
        if (n53Var.l) {
            float i4 = Utilities.i(n53Var.j, 1.0f, 0.0f);
            RectF rectF10 = pm.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(c99Var5.x);
                rectF8.offset(n53Var.g, n53Var.h);
            }
            pm.Z1(n53Var.j, rectF8, rectF10, rectF9);
            float V1 = pm.V1(n53Var.e, pm.M(b8 == 5 ? 20.0f : 8.0f), n53Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (c99Var5.getDelegate() != null && c99Var5.getDelegate().O1())) {
                f = 1.0f;
                b99 delegate = c99Var5.getDelegate();
                float x = getX();
                m53 m53Var = n53Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.o1(canvas, rectF9, V1, x, b8 == 1 ? m53Var.getY() - pm.m : m53Var.getY() + n53Var.c.getY(), ws7.d4, true);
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
                cn0 cn0Var = n53Var.A;
                Paint paint = this.c;
                if (cn0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = pm.Q;
                    rectF10.round(rect2);
                    rect2.inset(-pm.M(8.0f), -pm.M(8.0f));
                    n53Var.A.setBounds(rect2);
                    n53Var.A.setAlpha(paint.getAlpha());
                    n53Var.A.s(V1);
                    n53Var.A.draw(canvas2);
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
            if (c99Var5.V0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = c99Var5.V0.getY() + rectF.top;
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
                        canvas2.saveLayerAlpha(0.0f, 0.0f, c99Var5.V0.getMeasuredWidth(), c99Var5.V0.getMeasuredHeight(), (int) ((f - n53Var.j) * c99Var5.V0.getAlpha() * f2), 31);
                        c99Var5.V0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = c99Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = V1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, c99Var5.V0.getMeasuredWidth(), c99Var5.V0.getMeasuredHeight(), (int) ((f - n53Var.j) * c99Var5.V0.getAlpha() * f2), 31);
                c99Var5.V0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = V1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - c99Var5.x.width()) + (rectF.left - c99Var5.x.left);
            if (n53Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - c99Var5.x.height()) + (rectF.top - c99Var5.x.top));
                float max = (Math.max(0.25f, Math.min(c99Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                c99Var5.c(c99Var5.I * max, max, c99Var5.J * max, c99Var5.Q0 == b2 ? ws7.d4 : (int) of4.g(1.0f, c99Var5.A0, Utilities.i(c99Var5.A0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                c99Var = c99Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                c99Var = c99Var5;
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
            if (c99Var != null) {
                for (int childCount = j53Var.l0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (j53Var.l0.getChildAt(childCount) instanceof z4a) {
                        z4a z4aVar = (z4a) j53Var.l0.getChildAt(childCount);
                        if (z4aVar.y && (p99Var = z4aVar.x) != null) {
                            hashMap.put(p99Var, z4aVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, of4.A(1.0f, n53Var.j, c99Var.d() + c99Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (j53Var.m0.getVisibility() == 0 ? j53Var.m0.getAlpha() : 0.0f), 1.0f - n53Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (j53Var.l0.getX() + j53Var.getX());
                int y2 = (int) (j53Var.l0.getY() + j53Var.getY());
                boolean z2 = j53Var.h0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (pm.M(36.0f) * n53Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, j53Var.l0.getMeasuredWidth() + y2, j53Var.l0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < c99Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? c99Var.D0 : c99Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        c99Var3 = c99Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof a99) {
                            a99 a99Var = (a99) childAt;
                            z89 z89Var = a99Var.a;
                            z89 z89Var2 = a99Var.b;
                            lq8 lq8Var = a99Var.f;
                            if (lq8Var != null) {
                                lq8Var.setAlpha(1.0f - n53Var.j);
                            }
                            z4a z4aVar2 = (z4a) hashMap.get(a99Var.e);
                            if (z4aVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= c99Var.b.getX();
                                    f10 = y3 - c99Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((j53Var.l0.getX() + (j53Var.getX() + z4aVar2.getX())) - z89Var2.getX()) - pm.M(1.0f);
                                float y4 = (j53Var.l0.getY() + (j53Var.k0.getY() + (j53Var.getY() + z4aVar2.getY()))) - z89Var2.getY();
                                float measuredWidth = z4aVar2.getMeasuredWidth();
                                if (z4aVar2.N) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float V12 = pm.V1(x3, f13, n53Var.j);
                                        float f24 = x3;
                                        float V13 = pm.V1(f10, f23, n53Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / z89Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = pm.V1(1.0f, measuredWidth2, n53Var.j);
                                        if (a99Var.H != 0) {
                                            f14 = pm.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (a99Var.x) {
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
                                                this.f = pm.V1((rectF6.left + f24) - f13, 0.0f, n53Var.j);
                                                this.h = pm.V1((rectF6.top + f25) - f23, 0.0f, n53Var.j);
                                                this.n = pm.V1(1.0f / measuredWidth2, 1.0f, n53Var.j);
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
                                float f26 = z4aVar2.N ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float V122 = pm.V1(x3, f13, n53Var.j);
                                float f242 = x3;
                                float V132 = pm.V1(f10, f232, n53Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / z89Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = pm.V1(1.0f, measuredWidth22, n53Var.j);
                                if (a99Var.H != 0) {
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
                                canvas2.translate(z89Var2.getX() + childAt.getX(), z89Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (z4aVar2 != null) {
                                if (z4aVar2.N) {
                                    float measuredWidth3 = a99Var.getMeasuredWidth() / f4;
                                    float measuredHeight = a99Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = a99Var.getMeasuredWidth() - pm.M(f4);
                                    float V14 = pm.V1(measuredWidth4, (z4aVar2.getMeasuredWidth() - pm.M(f4)) / f9, n53Var.j);
                                    RectF rectF11 = pm.P;
                                    float f28 = V14 / f4;
                                    rectF7 = rectF6;
                                    c99Var4 = c99Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float V15 = pm.V1(measuredWidth4 / f4, pm.M(4.0f), n53Var.j);
                                    canvas2.drawRoundRect(rectF11, V15, V15, j53Var.P);
                                } else {
                                    c99Var4 = c99Var;
                                    rectF7 = rectF6;
                                }
                                a99Var.y = false;
                                if (f5 == 0.0f) {
                                    a99Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = z89Var2.getImageReceiver();
                                    a99Var.a();
                                    en enVar = z89Var2.e;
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
                                    imageReceiver.p0((int) pm.V1(f6, 0.0f, n53Var.j), (int) pm.V1(f7, 0.0f, n53Var.j), (int) pm.V1(f8, 0.0f, n53Var.j), (int) pm.V1(f5, 0.0f, n53Var.j));
                                    a99Var.draw(canvas2);
                                    imageReceiver.q0(iArr);
                                }
                                boolean z3 = z;
                                a99Var.y = z3;
                                if (!z4aVar2.b) {
                                    z4aVar2.b = z3;
                                    z4aVar2.invalidate();
                                }
                            } else {
                                c99Var4 = c99Var;
                                rectF7 = rectF6;
                                if (a99Var.r && z89Var2.getImageReceiver().x() == null) {
                                    float alpha = z89Var.getImageReceiver().getAlpha();
                                    z89Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    z89Var.draw(canvas2);
                                    z89Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    a99Var.a();
                                    ImageReceiver imageReceiver2 = z89Var2.getImageReceiver();
                                    en enVar2 = z89Var2.e;
                                    if (enVar2 != null && (vmVar2 = enVar2.k) != null) {
                                        imageReceiver2 = vmVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    z89Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (z89Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            c99Var3 = c99Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            c99Var3 = c99Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - c99Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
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
                    c99Var = c99Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                c99Var2 = c99Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                c99Var2 = c99Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = n53Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    c99Var2.setSkipDraw(true);
                }
                n53Var.G++;
            }
            Paint paint2 = j53Var.c2;
            n4a n4aVar = j53Var.l0;
            ImageReceiver imageReceiver3 = j53Var.Z0;
            if (j53Var.W0 != null) {
                imageReceiver3.n0(this);
                z4a z4aVar3 = j53Var.W0;
                if (z4aVar3 != null) {
                    float f30 = j53Var.Y0;
                    if (f30 != 1.0f && !j53Var.X0 && j53Var.l1) {
                        float f31 = f30 + 0.010666667f;
                        j53Var.Y0 = f31;
                        if (f31 >= 1.0f) {
                            j53Var.Y0 = 1.0f;
                            o5a o5aVar = j53Var.L;
                            if (o5aVar != null) {
                                boolean z4 = z4aVar3.r;
                                c99 c99Var6 = (c99) ((jt2) o5aVar).b;
                                if (z4) {
                                    c99Var6.i(z4aVar3, z4aVar3.x, true);
                                } else {
                                    long j = z4aVar3.e.documentId;
                                    p99 p99Var2 = new p99();
                                    p99Var2.g = j;
                                    p99Var2.h = j;
                                    c99Var6.i(z4aVar3, p99Var2, true);
                                }
                            }
                        }
                        z4a z4aVar4 = j53Var.W0;
                        f30 = j53Var.Y0;
                        z4aVar4.I = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(j53Var.W0.getX() + n4aVar.getX(), j53Var.W0.getY() + n4aVar.getY() + j53Var.k0.getY());
                    paint2.setColor(ave.u0(ave.A8, j53Var.d1));
                    canvas2.drawRect(0.0f, 0.0f, j53Var.W0.getMeasuredWidth(), j53Var.W0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, j53Var.W0.getMeasuredWidth() / f4, j53Var.W0.getMeasuredHeight());
                    z4a z4aVar5 = j53Var.W0;
                    if (!z4aVar5.r) {
                        imageReceiver3 = z4aVar5.n;
                    }
                    en enVar3 = j53Var.a1;
                    if (enVar3 != null && (vmVar = enVar3.k) != null && vmVar.A()) {
                        imageReceiver3 = j53Var.a1.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.g0(0.0f, 0.0f, j53Var.W0.getMeasuredWidth(), j53Var.W0.getMeasuredHeight());
                        imageReceiver3.g(canvas2);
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
            Runnable runnable = cm5.c;
            if (runnable != null) {
                runnable.run();
                cm5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        n53 n53Var = this.x;
        c99 c99Var = n53Var.n;
        if (n53Var.z == 1 || !(c99Var == null || c99Var.getDelegate() == null || !c99Var.getDelegate().O1())) {
            n53Var.m.j0.invalidate();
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
        c99 c99Var = n53Var.n;
        byte b = n53Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = c99Var.getMeasuredWidth();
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
            if (c99Var.J0) {
                int ceil = (int) Math.ceil(n53Var.p.size() / 8.0f);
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

    @Override // tue
    public final void updateColors() {
        Paint paint;
        try {
            n53 n53Var = this.x;
            if (n53Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(ave.u0(ave.A8, n53Var.t));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
