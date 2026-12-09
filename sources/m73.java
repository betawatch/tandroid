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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m73 extends FrameLayout implements fwb {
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
    public final /* synthetic */ n73 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m73(n73 n73Var, Context context) {
        super(context);
        this.x = n73Var;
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
        int i = nwb.Ke;
        iwb iwbVar = n73Var.t;
        lxb.x(this, mutate, i, iwbVar, PorterDuff.Mode.MULTIPLY);
        if (n73Var.z == 2) {
            paint.setColor(vo2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(nwb.w0(nwb.G8, iwbVar));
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
        nc9 nc9Var;
        byte b3;
        nc9 nc9Var2;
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
        nc9 nc9Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        nc9 nc9Var4;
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
        bd9 bd9Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        n73 n73Var = this.x;
        RectF rectF8 = n73Var.f;
        byte b8 = n73Var.z;
        RectF rectF9 = n73Var.i;
        j73 j73Var = n73Var.m;
        nc9 nc9Var5 = n73Var.n;
        if (n73Var.l) {
            float i4 = Utilities.i(n73Var.j, 1.0f, 0.0f);
            RectF rectF10 = bm.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(nc9Var5.x);
                rectF8.offset(n73Var.g, n73Var.h);
            }
            bm.Y1(n73Var.j, rectF8, rectF10, rectF9);
            float U1 = bm.U1(n73Var.e, bm.M(b8 == 5 ? 20.0f : 8.0f), n73Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (nc9Var5.getDelegate() != null && nc9Var5.getDelegate().t())) {
                f = 1.0f;
                mc9 delegate = nc9Var5.getDelegate();
                float x = getX();
                m73 m73Var = n73Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.r(canvas, rectF9, U1, x, b8 == 1 ? m73Var.getY() - bm.m : m73Var.getY() + n73Var.c.getY(), dv7.d4, true);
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
                qm0 qm0Var = n73Var.A;
                Paint paint = this.c;
                if (qm0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = bm.Q;
                    rectF10.round(rect2);
                    rect2.inset(-bm.M(8.0f), -bm.M(8.0f));
                    n73Var.A.setBounds(rect2);
                    n73Var.A.setAlpha(paint.getAlpha());
                    n73Var.A.s(U1);
                    n73Var.A.draw(canvas2);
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
            if (nc9Var5.S0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = nc9Var5.S0.getY() + rectF.top;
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
                        canvas2.saveLayerAlpha(0.0f, 0.0f, nc9Var5.S0.getMeasuredWidth(), nc9Var5.S0.getMeasuredHeight(), (int) ((f - n73Var.j) * nc9Var5.S0.getAlpha() * f2), 31);
                        nc9Var5.S0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = nc9Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = U1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, nc9Var5.S0.getMeasuredWidth(), nc9Var5.S0.getMeasuredHeight(), (int) ((f - n73Var.j) * nc9Var5.S0.getAlpha() * f2), 31);
                nc9Var5.S0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = U1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - nc9Var5.x.width()) + (rectF.left - nc9Var5.x.left);
            if (n73Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - nc9Var5.x.height()) + (rectF.top - nc9Var5.x.top));
                float max = (Math.max(0.25f, Math.min(nc9Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                nc9Var5.c(nc9Var5.F * max, max, nc9Var5.G * max, nc9Var5.N0 == b2 ? dv7.d4 : (int) bh4.z(1.0f, nc9Var5.x0, Utilities.i(nc9Var5.x0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                nc9Var = nc9Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                nc9Var = nc9Var5;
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
            if (nc9Var != null) {
                for (int childCount = j73Var.i0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (j73Var.i0.getChildAt(childCount) instanceof u8a) {
                        u8a u8aVar = (u8a) j73Var.i0.getChildAt(childCount);
                        if (u8aVar.E && (bd9Var = u8aVar.y) != null) {
                            hashMap.put(bd9Var, u8aVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, bh4.A(1.0f, n73Var.j, nc9Var.d() + nc9Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (j73Var.j0.getVisibility() == 0 ? j73Var.j0.getAlpha() : 0.0f), 1.0f - n73Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (j73Var.i0.getX() + j73Var.getX());
                int y2 = (int) (j73Var.i0.getY() + j73Var.getY());
                boolean z2 = j73Var.e0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (bm.M(36.0f) * n73Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, j73Var.i0.getMeasuredWidth() + y2, j73Var.i0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < nc9Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? nc9Var.A0 : nc9Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        nc9Var3 = nc9Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof lc9) {
                            lc9 lc9Var = (lc9) childAt;
                            kc9 kc9Var = lc9Var.a;
                            kc9 kc9Var2 = lc9Var.b;
                            dt8 dt8Var = lc9Var.f;
                            if (dt8Var != null) {
                                dt8Var.setAlpha(1.0f - n73Var.j);
                            }
                            u8a u8aVar2 = (u8a) hashMap.get(lc9Var.e);
                            if (u8aVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= nc9Var.b.getX();
                                    f10 = y3 - nc9Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((j73Var.i0.getX() + (j73Var.getX() + u8aVar2.getX())) - kc9Var2.getX()) - bm.M(1.0f);
                                float y4 = (j73Var.i0.getY() + (j73Var.h0.getY() + (j73Var.getY() + u8aVar2.getY()))) - kc9Var2.getY();
                                float measuredWidth = u8aVar2.getMeasuredWidth();
                                if (u8aVar2.M) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float U12 = bm.U1(x3, f13, n73Var.j);
                                        float f24 = x3;
                                        float U13 = bm.U1(f10, f23, n73Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / kc9Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = bm.U1(1.0f, measuredWidth2, n73Var.j);
                                        if (lc9Var.E != 0) {
                                            f14 = bm.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (lc9Var.x) {
                                            f14 = bm.M(6.0f);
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
                                                this.f = bm.U1((rectF6.left + f24) - f13, 0.0f, n73Var.j);
                                                this.h = bm.U1((rectF6.top + f25) - f23, 0.0f, n73Var.j);
                                                this.n = bm.U1(1.0f / measuredWidth2, 1.0f, n73Var.j);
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
                                    f11 = x4 - bm.M(0.33f);
                                    y4 -= bm.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = u8aVar2.M ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float U122 = bm.U1(x3, f13, n73Var.j);
                                float f242 = x3;
                                float U132 = bm.U1(f10, f232, n73Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / kc9Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = bm.U1(1.0f, measuredWidth22, n73Var.j);
                                if (lc9Var.E != 0) {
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
                                canvas2.translate(kc9Var2.getX() + childAt.getX(), kc9Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (u8aVar2 != null) {
                                if (u8aVar2.M) {
                                    float measuredWidth3 = lc9Var.getMeasuredWidth() / f4;
                                    float measuredHeight = lc9Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = lc9Var.getMeasuredWidth() - bm.M(f4);
                                    float U14 = bm.U1(measuredWidth4, (u8aVar2.getMeasuredWidth() - bm.M(f4)) / f9, n73Var.j);
                                    RectF rectF11 = bm.P;
                                    float f28 = U14 / f4;
                                    rectF7 = rectF6;
                                    nc9Var4 = nc9Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float U15 = bm.U1(measuredWidth4 / f4, bm.M(4.0f), n73Var.j);
                                    canvas2.drawRoundRect(rectF11, U15, U15, j73Var.M);
                                } else {
                                    nc9Var4 = nc9Var;
                                    rectF7 = rectF6;
                                }
                                lc9Var.y = false;
                                if (f5 == 0.0f) {
                                    lc9Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = kc9Var2.getImageReceiver();
                                    lc9Var.a();
                                    qm qmVar = kc9Var2.e;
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
                                    imageReceiver.r0((int) bm.U1(f6, 0.0f, n73Var.j), (int) bm.U1(f7, 0.0f, n73Var.j), (int) bm.U1(f8, 0.0f, n73Var.j), (int) bm.U1(f5, 0.0f, n73Var.j));
                                    lc9Var.draw(canvas2);
                                    imageReceiver.s0(iArr);
                                }
                                boolean z3 = z;
                                lc9Var.y = z3;
                                if (!u8aVar2.b) {
                                    u8aVar2.b = z3;
                                    u8aVar2.invalidate();
                                }
                            } else {
                                nc9Var4 = nc9Var;
                                rectF7 = rectF6;
                                if (lc9Var.r && kc9Var2.getImageReceiver().y() == null) {
                                    float alpha = kc9Var.getImageReceiver().getAlpha();
                                    kc9Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    kc9Var.draw(canvas2);
                                    kc9Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    lc9Var.a();
                                    ImageReceiver imageReceiver2 = kc9Var2.getImageReceiver();
                                    qm qmVar2 = kc9Var2.e;
                                    if (qmVar2 != null && (hmVar2 = qmVar2.k) != null) {
                                        imageReceiver2 = hmVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    kc9Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (kc9Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            nc9Var3 = nc9Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            nc9Var3 = nc9Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - nc9Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - n73Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    nc9Var = nc9Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                nc9Var2 = nc9Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                nc9Var2 = nc9Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = n73Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    nc9Var2.setSkipDraw(true);
                }
                n73Var.G++;
            }
            Paint paint2 = j73Var.Z1;
            i8a i8aVar = j73Var.i0;
            ImageReceiver imageReceiver3 = j73Var.W0;
            if (j73Var.T0 != null) {
                imageReceiver3.p0(this);
                u8a u8aVar3 = j73Var.T0;
                if (u8aVar3 != null) {
                    float f30 = j73Var.V0;
                    if (f30 != 1.0f && !j73Var.U0 && j73Var.i1) {
                        float f31 = f30 + 0.010666667f;
                        j73Var.V0 = f31;
                        if (f31 >= 1.0f) {
                            j73Var.V0 = 1.0f;
                            k9a k9aVar = j73Var.I;
                            if (k9aVar != null) {
                                boolean z4 = u8aVar3.s;
                                nc9 nc9Var6 = (nc9) ((fid) k9aVar).b;
                                if (z4) {
                                    nc9Var6.i(u8aVar3, u8aVar3.y, true);
                                } else {
                                    long j = u8aVar3.e.documentId;
                                    bd9 bd9Var2 = new bd9();
                                    bd9Var2.g = j;
                                    bd9Var2.h = j;
                                    nc9Var6.i(u8aVar3, bd9Var2, true);
                                }
                            }
                        }
                        u8a u8aVar4 = j73Var.T0;
                        f30 = j73Var.V0;
                        u8aVar4.H = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(j73Var.T0.getX() + i8aVar.getX(), j73Var.T0.getY() + i8aVar.getY() + j73Var.h0.getY());
                    paint2.setColor(nwb.w0(nwb.G8, j73Var.a1));
                    canvas2.drawRect(0.0f, 0.0f, j73Var.T0.getMeasuredWidth(), j73Var.T0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, j73Var.T0.getMeasuredWidth() / f4, j73Var.T0.getMeasuredHeight());
                    u8a u8aVar5 = j73Var.T0;
                    if (!u8aVar5.s) {
                        imageReceiver3 = u8aVar5.r;
                    }
                    qm qmVar3 = j73Var.X0;
                    if (qmVar3 != null && (hmVar = qmVar3.k) != null && hmVar.B()) {
                        imageReceiver3 = j73Var.X0.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.i0(0.0f, 0.0f, j73Var.T0.getMeasuredWidth(), j73Var.T0.getMeasuredHeight());
                        imageReceiver3.h(canvas2, null);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (n73Var.y != null) {
                invalidate();
            }
            Runnable runnable = eo5.c;
            if (runnable != null) {
                runnable.run();
                eo5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        n73 n73Var = this.x;
        nc9 nc9Var = n73Var.n;
        if (n73Var.z == 1 || !(nc9Var == null || nc9Var.getDelegate() == null || !nc9Var.getDelegate().t())) {
            n73Var.m.g0.invalidate();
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
        n73 n73Var = this.x;
        nc9 nc9Var = n73Var.n;
        byte b = n73Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = nc9Var.getMeasuredWidth();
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
            if (nc9Var.G0) {
                int ceil = (int) Math.ceil(n73Var.p.size() / 8.0f);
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

    @Override // fwb
    public final void updateColors() {
        Paint paint;
        try {
            n73 n73Var = this.x;
            if (n73Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(nwb.w0(nwb.G8, n73Var.t));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
