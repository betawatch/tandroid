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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b73 extends FrameLayout implements rle {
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
    public final /* synthetic */ c73 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b73(c73 c73Var, Context context) {
        super(context);
        this.x = c73Var;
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
        int M = nm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = yle.Ee;
        ule uleVar = c73Var.t;
        ane.x(this, mutate, i, uleVar, PorterDuff.Mode.MULTIPLY);
        if (c73Var.z == 2) {
            paint.setColor(so2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(yle.u0(yle.A8, uleVar));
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
        ne9 ne9Var;
        byte b3;
        ne9 ne9Var2;
        byte b4;
        float f4;
        tm tmVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        ne9 ne9Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        ne9 ne9Var4;
        RectF rectF7;
        tm tmVar2;
        int[] iArr;
        tm tmVar3;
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
        af9 af9Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        c73 c73Var = this.x;
        RectF rectF8 = c73Var.f;
        byte b8 = c73Var.z;
        RectF rectF9 = c73Var.i;
        y63 y63Var = c73Var.m;
        ne9 ne9Var5 = c73Var.n;
        if (c73Var.l) {
            float i4 = Utilities.i(c73Var.j, 1.0f, 0.0f);
            RectF rectF10 = nm.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(ne9Var5.x);
                rectF8.offset(c73Var.g, c73Var.h);
            }
            nm.Z1(c73Var.j, rectF8, rectF10, rectF9);
            float V1 = nm.V1(c73Var.e, nm.M(b8 == 5 ? 20.0f : 8.0f), c73Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (ne9Var5.getDelegate() != null && ne9Var5.getDelegate().n0())) {
                f = 1.0f;
                me9 delegate = ne9Var5.getDelegate();
                float x = getX();
                b73 b73Var = c73Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.a0(canvas, rectF9, V1, x, b8 == 1 ? b73Var.getY() - nm.m : b73Var.getY() + c73Var.c.getY(), ex7.d4, true);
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
                in0 in0Var = c73Var.A;
                Paint paint = this.c;
                if (in0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = nm.Q;
                    rectF10.round(rect2);
                    rect2.inset(-nm.M(8.0f), -nm.M(8.0f));
                    c73Var.A.setBounds(rect2);
                    c73Var.A.setAlpha(paint.getAlpha());
                    c73Var.A.s(V1);
                    c73Var.A.draw(canvas2);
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
            if (ne9Var5.V0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = ne9Var5.V0.getY() + rectF.top;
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
                        canvas2.saveLayerAlpha(0.0f, 0.0f, ne9Var5.V0.getMeasuredWidth(), ne9Var5.V0.getMeasuredHeight(), (int) ((f - c73Var.j) * ne9Var5.V0.getAlpha() * f2), 31);
                        ne9Var5.V0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = ne9Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = V1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ne9Var5.V0.getMeasuredWidth(), ne9Var5.V0.getMeasuredHeight(), (int) ((f - c73Var.j) * ne9Var5.V0.getAlpha() * f2), 31);
                ne9Var5.V0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = V1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - ne9Var5.x.width()) + (rectF.left - ne9Var5.x.left);
            if (c73Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - ne9Var5.x.height()) + (rectF.top - ne9Var5.x.top));
                float max = (Math.max(0.25f, Math.min(ne9Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                ne9Var5.c(ne9Var5.I * max, max, ne9Var5.J * max, ne9Var5.Q0 == b2 ? ex7.d4 : (int) sh4.h(1.0f, ne9Var5.A0, Utilities.i(ne9Var5.A0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                ne9Var = ne9Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                ne9Var = ne9Var5;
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
            if (ne9Var != null) {
                for (int childCount = y63Var.l0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (y63Var.l0.getChildAt(childCount) instanceof aba) {
                        aba abaVar = (aba) y63Var.l0.getChildAt(childCount);
                        if (abaVar.y && (af9Var = abaVar.x) != null) {
                            hashMap.put(af9Var, abaVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, sh4.z(1.0f, c73Var.j, ne9Var.d() + ne9Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (y63Var.m0.getVisibility() == 0 ? y63Var.m0.getAlpha() : 0.0f), 1.0f - c73Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (y63Var.l0.getX() + y63Var.getX());
                int y2 = (int) (y63Var.l0.getY() + y63Var.getY());
                boolean z2 = y63Var.h0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (nm.M(36.0f) * c73Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, y63Var.l0.getMeasuredWidth() + y2, y63Var.l0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < ne9Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? ne9Var.D0 : ne9Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        ne9Var3 = ne9Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof le9) {
                            le9 le9Var = (le9) childAt;
                            ke9 ke9Var = le9Var.a;
                            ke9 ke9Var2 = le9Var.b;
                            iv8 iv8Var = le9Var.f;
                            if (iv8Var != null) {
                                iv8Var.setAlpha(1.0f - c73Var.j);
                            }
                            aba abaVar2 = (aba) hashMap.get(le9Var.e);
                            if (abaVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= ne9Var.b.getX();
                                    f10 = y3 - ne9Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((y63Var.l0.getX() + (y63Var.getX() + abaVar2.getX())) - ke9Var2.getX()) - nm.M(1.0f);
                                float y4 = (y63Var.l0.getY() + (y63Var.k0.getY() + (y63Var.getY() + abaVar2.getY()))) - ke9Var2.getY();
                                float measuredWidth = abaVar2.getMeasuredWidth();
                                if (abaVar2.N) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float V12 = nm.V1(x3, f13, c73Var.j);
                                        float f24 = x3;
                                        float V13 = nm.V1(f10, f23, c73Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / ke9Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = nm.V1(1.0f, measuredWidth2, c73Var.j);
                                        if (le9Var.H != 0) {
                                            f14 = nm.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (le9Var.x) {
                                            f14 = nm.M(6.0f);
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
                                                this.f = nm.V1((rectF6.left + f24) - f13, 0.0f, c73Var.j);
                                                this.h = nm.V1((rectF6.top + f25) - f23, 0.0f, c73Var.j);
                                                this.n = nm.V1(1.0f / measuredWidth2, 1.0f, c73Var.j);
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
                                    f11 = x4 - nm.M(0.33f);
                                    y4 -= nm.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = abaVar2.N ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float V122 = nm.V1(x3, f13, c73Var.j);
                                float f242 = x3;
                                float V132 = nm.V1(f10, f232, c73Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / ke9Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = nm.V1(1.0f, measuredWidth22, c73Var.j);
                                if (le9Var.H != 0) {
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
                                canvas2.translate(ke9Var2.getX() + childAt.getX(), ke9Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (abaVar2 != null) {
                                if (abaVar2.N) {
                                    float measuredWidth3 = le9Var.getMeasuredWidth() / f4;
                                    float measuredHeight = le9Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = le9Var.getMeasuredWidth() - nm.M(f4);
                                    float V14 = nm.V1(measuredWidth4, (abaVar2.getMeasuredWidth() - nm.M(f4)) / f9, c73Var.j);
                                    RectF rectF11 = nm.P;
                                    float f28 = V14 / f4;
                                    rectF7 = rectF6;
                                    ne9Var4 = ne9Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float V15 = nm.V1(measuredWidth4 / f4, nm.M(4.0f), c73Var.j);
                                    canvas2.drawRoundRect(rectF11, V15, V15, y63Var.P);
                                } else {
                                    ne9Var4 = ne9Var;
                                    rectF7 = rectF6;
                                }
                                le9Var.y = false;
                                if (f5 == 0.0f) {
                                    le9Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = ke9Var2.getImageReceiver();
                                    le9Var.a();
                                    cn cnVar = ke9Var2.e;
                                    if (cnVar != null && (tmVar3 = cnVar.k) != null) {
                                        imageReceiver = tmVar3;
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
                                    imageReceiver.p0((int) nm.V1(f6, 0.0f, c73Var.j), (int) nm.V1(f7, 0.0f, c73Var.j), (int) nm.V1(f8, 0.0f, c73Var.j), (int) nm.V1(f5, 0.0f, c73Var.j));
                                    le9Var.draw(canvas2);
                                    imageReceiver.q0(iArr);
                                }
                                boolean z3 = z;
                                le9Var.y = z3;
                                if (!abaVar2.b) {
                                    abaVar2.b = z3;
                                    abaVar2.invalidate();
                                }
                            } else {
                                ne9Var4 = ne9Var;
                                rectF7 = rectF6;
                                if (le9Var.r && ke9Var2.getImageReceiver().x() == null) {
                                    float alpha = ke9Var.getImageReceiver().getAlpha();
                                    ke9Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    ke9Var.draw(canvas2);
                                    ke9Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    le9Var.a();
                                    ImageReceiver imageReceiver2 = ke9Var2.getImageReceiver();
                                    cn cnVar2 = ke9Var2.e;
                                    if (cnVar2 != null && (tmVar2 = cnVar2.k) != null) {
                                        imageReceiver2 = tmVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    ke9Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (ke9Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            ne9Var3 = ne9Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            ne9Var3 = ne9Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - ne9Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - c73Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    ne9Var = ne9Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                ne9Var2 = ne9Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                ne9Var2 = ne9Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = c73Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    ne9Var2.setSkipDraw(true);
                }
                c73Var.G++;
            }
            Paint paint2 = y63Var.c2;
            oaa oaaVar = y63Var.l0;
            ImageReceiver imageReceiver3 = y63Var.Z0;
            if (y63Var.W0 != null) {
                imageReceiver3.n0(this);
                aba abaVar3 = y63Var.W0;
                if (abaVar3 != null) {
                    float f30 = y63Var.Y0;
                    if (f30 != 1.0f && !y63Var.X0 && y63Var.l1) {
                        float f31 = f30 + 0.010666667f;
                        y63Var.Y0 = f31;
                        if (f31 >= 1.0f) {
                            y63Var.Y0 = 1.0f;
                            oba obaVar = y63Var.L;
                            if (obaVar != null) {
                                boolean z4 = abaVar3.r;
                                ne9 ne9Var6 = (ne9) ((kq6) obaVar).b;
                                if (z4) {
                                    ne9Var6.i(abaVar3, abaVar3.x, true);
                                } else {
                                    long j = abaVar3.e.documentId;
                                    af9 af9Var2 = new af9();
                                    af9Var2.g = j;
                                    af9Var2.h = j;
                                    ne9Var6.i(abaVar3, af9Var2, true);
                                }
                            }
                        }
                        aba abaVar4 = y63Var.W0;
                        f30 = y63Var.Y0;
                        abaVar4.I = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(y63Var.W0.getX() + oaaVar.getX(), y63Var.W0.getY() + oaaVar.getY() + y63Var.k0.getY());
                    paint2.setColor(yle.u0(yle.A8, y63Var.d1));
                    canvas2.drawRect(0.0f, 0.0f, y63Var.W0.getMeasuredWidth(), y63Var.W0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, y63Var.W0.getMeasuredWidth() / f4, y63Var.W0.getMeasuredHeight());
                    aba abaVar5 = y63Var.W0;
                    if (!abaVar5.r) {
                        imageReceiver3 = abaVar5.n;
                    }
                    cn cnVar3 = y63Var.a1;
                    if (cnVar3 != null && (tmVar = cnVar3.k) != null && tmVar.A()) {
                        imageReceiver3 = y63Var.a1.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.g0(0.0f, 0.0f, y63Var.W0.getMeasuredWidth(), y63Var.W0.getMeasuredHeight());
                        imageReceiver3.g(canvas2);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (c73Var.y != null) {
                invalidate();
            }
            Runnable runnable = gp5.c;
            if (runnable != null) {
                runnable.run();
                gp5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        c73 c73Var = this.x;
        ne9 ne9Var = c73Var.n;
        if (c73Var.z == 1 || !(ne9Var == null || ne9Var.getDelegate() == null || !ne9Var.getDelegate().n0())) {
            c73Var.m.j0.invalidate();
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
        c73 c73Var = this.x;
        ne9 ne9Var = c73Var.n;
        byte b = c73Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = ne9Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = nm.M(12.0f) + (nm.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (nm.M(36.0f) << 3) + nm.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (ne9Var.J0) {
                int ceil = (int) Math.ceil(c73Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = nm.M(8.0f) + (nm.M(36.0f) * ceil);
                } else {
                    M = nm.M(36.0f) << 3;
                    M2 = nm.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(nm.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = nm.M(36.0f) << 3;
        M2 = nm.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // rle
    public final void updateColors() {
        Paint paint;
        try {
            c73 c73Var = this.x;
            if (c73Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(yle.u0(yle.A8, c73Var.t));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
