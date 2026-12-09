// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uc9 extends FrameLayout {
    public final /* synthetic */ e a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ pa7 d;
    public final /* synthetic */ kw1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ float r;
    public final /* synthetic */ float s;
    public final /* synthetic */ float w;
    public final /* synthetic */ bd9 x;
    public final /* synthetic */ xc9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc9(xc9 xc9Var, Context context, e eVar, View view, boolean z, pa7 pa7Var, kw1 kw1Var, int i, int i2, boolean z2, float f, float f2, float f3, bd9 bd9Var) {
        super(context);
        this.y = xc9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = pa7Var;
        this.e = kw1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = bd9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0317, code lost:
    
        if (r5.c.H != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0361, code lost:
    
        if (r24.y.c.getImageReceiver().y().l0 == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x037b, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r24.y.y) <= 2000) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0528, code lost:
    
        if (((int) op9.x(r24.y.b.getImageReceiver().y().b0, r24.y.b.getImageReceiver().y().e[0], r8, r8)) < r5.b) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x03a3, code lost:
    
        if (r24.y.b.getImageReceiver().y().l0 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x03b8, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r24.y.y) > 2000) goto L195;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
    /* JADX WARN: Type inference failed for: r4v42, types: [org.telegram.messenger.ImageReceiver] */
    /* JADX WARN: Type inference failed for: r9v17, types: [ys5] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        View view;
        float f;
        float f2;
        float f3;
        xc9 xc9Var;
        float f4;
        float f5;
        float f6;
        float f7;
        int i;
        xc9 xc9Var2;
        float f8;
        float f9;
        float f10;
        float f11;
        ?? r9;
        float f12;
        float x;
        float f13;
        float f14;
        zc9 zc9Var;
        int paddingTop;
        kw1 kw1Var;
        pa7 messageObject;
        xc9 xc9Var3 = this.y;
        final byte b = 0;
        if (xc9Var3.l) {
            float f15 = xc9Var3.m;
            if (f15 != 1.0f) {
                float f16 = f15 + 0.10666667f;
                xc9Var3.m = f16;
                if (f16 > 1.0f) {
                    xc9Var3.m = 1.0f;
                    bm.f3(new Runnable(this) { // from class: tc9
                        public final /* synthetic */ uc9 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            uc9 uc9Var = this.b;
                            switch (b2) {
                                case 0:
                                    uc9Var.y.c();
                                    break;
                                default:
                                    uc9Var.y.c();
                                    break;
                            }
                        }
                    });
                }
            }
            float f17 = this.y.m;
            if (f17 != 1.0f) {
                setAlpha(1.0f - f17);
                super.dispatchDraw(canvas);
            }
            invalidate();
            return;
        }
        if (!xc9Var3.s) {
            invalidate();
            return;
        }
        lc9 lc9Var = xc9Var3.t;
        if (lc9Var != null) {
            lc9Var.a.setAlpha(0.0f);
            this.y.t.c.setAlpha(0.0f);
        }
        e eVar = this.a;
        if (eVar instanceof kw1) {
            kw1 kw1Var2 = (kw1) eVar;
            int i2 = this.y.n;
            hs1 hs1Var = kw1Var2.A0;
            if (hs1Var != null) {
                int childCount = hs1Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    view = kw1Var2.A0.getChildAt(i3);
                    if (view instanceof vd2) {
                        messageObject = ((vd2) view).getMessageObject();
                    } else if (view instanceof pm1) {
                        messageObject = ((pm1) view).getMessageObject();
                    } else {
                        continue;
                    }
                    if (messageObject != null && messageObject.f1() == i2) {
                        break;
                    }
                }
            }
            view = null;
        } else {
            view = this.b;
        }
        float M = this.c ? bm.M(bna.j() ? 120.0f : 50.0f) : this.d != null ? bm.M(20.0f) : bm.M(14.0f);
        final byte b2 = 1;
        if (view != null) {
            view.getLocationInWindow(this.y.j);
            xc9 xc9Var4 = this.y;
            int[] iArr = xc9Var4.j;
            f2 = iArr[0];
            f3 = iArr[1];
            if (view instanceof vd2) {
                vd2 vd2Var = (vd2) view;
                f = 0.10666667f;
                zc9Var = vd2Var.N.k(xc9Var4.p);
                if (vd2Var.J && !vd2Var.G3()) {
                    f3 += bm.M(2.0f);
                }
                paddingTop = vd2Var.getPaddingTop();
            } else {
                f = 0.10666667f;
                if (view instanceof pm1) {
                    zc9Var = ((pm1) view).E0.k(xc9Var4.p);
                    paddingTop = view.getPaddingTop();
                } else {
                    if (view instanceof jf5) {
                        f2 += ((jf5) view).getReactionCenterX();
                        f3 += view.getMeasuredHeight() / 2.0f;
                    }
                    zc9Var = null;
                    if (zc9Var != null) {
                        Rect rect = zc9Var.s;
                        f2 += rect.left;
                        f3 += rect.top;
                    }
                    kw1Var = this.e;
                    if (kw1Var != null) {
                        f3 += kw1Var.Ya;
                    }
                    xc9 xc9Var5 = this.y;
                    xc9Var5.q = f2;
                    xc9Var5.r = f3;
                }
            }
            f3 += paddingTop;
            if (zc9Var != null) {
            }
            kw1Var = this.e;
            if (kw1Var != null) {
            }
            xc9 xc9Var52 = this.y;
            xc9Var52.q = f2;
            xc9Var52.r = f3;
        } else {
            f = 0.10666667f;
            if (this.c) {
                float f18 = M / 2.0f;
                f2 = (getMeasuredWidth() / 2.0f) - f18;
                f3 = (getMeasuredHeight() / 2.0f) - f18;
            } else {
                xc9 xc9Var6 = this.y;
                f2 = xc9Var6.q;
                f3 = xc9Var6.r;
            }
        }
        e eVar2 = this.a;
        if (eVar2 != null && eVar2.getParentActivity() != null && this.a.getFragmentView() != null && this.a.getFragmentView().getParent() != null && this.a.getFragmentView().getVisibility() == 0 && this.a.getFragmentView() != null) {
            this.a.getFragmentView().getLocationOnScreen(this.y.j);
            setAlpha(((View) this.a.getFragmentView().getParent()).getAlpha());
        } else if (!this.c && !(view instanceof jf5)) {
            return;
        }
        boolean z = view instanceof jf5;
        int i4 = this.f;
        float f19 = (z ? i4 : i4 - M) / 2.0f;
        float f20 = f2 - f19;
        float f21 = f3 - f19;
        if (this.c && this.h == 0) {
            f20 += bm.M(40.0f);
        }
        if (this.h != 1 && !this.c) {
            float f22 = this.y.j[0];
            if (f20 < f22) {
                f20 = f22;
            }
            if (this.f + f20 > getMeasuredWidth() + r12) {
                f20 = (getMeasuredWidth() + this.y.j[0]) - this.f;
            }
        }
        t63 t63Var = t63.f;
        float interpolation = t63Var.getInterpolation(this.y.h);
        if (this.h == 2) {
            f4 = t63.h.getInterpolation(interpolation);
            f5 = t63Var.getInterpolation(interpolation);
            xc9Var = null;
        } else if (this.n) {
            xc9Var = null;
            f4 = t63.h.getInterpolation(this.y.g);
            f5 = t63Var.getInterpolation(this.y.g);
        } else {
            xc9Var = null;
            f4 = this.y.g;
            f5 = f4;
        }
        float f23 = 1.0f - f4;
        float f24 = (this.r * f23) + f4;
        float f25 = M / this.f;
        if (this.h == 1) {
            f24 = 1.0f;
        } else {
            f20 = (f20 * f4) + (this.s * f23);
            f21 = (f21 * f5) + ((1.0f - f5) * this.w);
        }
        this.y.b.setTranslationX(f20);
        this.y.b.setTranslationY(f21);
        float f26 = 1.0f - interpolation;
        this.y.b.setAlpha(f26);
        this.y.b.setScaleX(f24);
        this.y.b.setScaleY(f24);
        int i5 = this.h;
        if (i5 != 2) {
            if (interpolation != 0.0f) {
                f24 = (f24 * f26) + (f25 * interpolation);
                f20 = (f20 * f26) + (f2 * interpolation);
                f6 = f21 * f26;
                f7 = f3 * interpolation;
            }
            if (i5 != 1) {
                boolean z2 = this.c;
                vc9 vc9Var = this.y.d;
                if (z2) {
                    vc9Var.setAlpha(1.0f);
                } else {
                    vc9Var.setAlpha(interpolation > 0.7f ? (interpolation - 0.7f) / 0.3f : 0.0f);
                }
            }
            if (this.h == 0 && this.c) {
                this.y.c.setAlpha(f26);
            }
            this.y.e.setTranslationX(f20);
            this.y.e.setTranslationY(f21);
            this.y.e.setScaleX(f24);
            this.y.e.setScaleY(f24);
            super.dispatchDraw(canvas);
            i = this.h;
            float f27 = 0.045714285f;
            if (i != 1) {
                xc9Var2 = this.y;
            }
            xc9Var2 = this.y;
            f8 = xc9Var2.g;
            if (f8 != 1.0f) {
                if (this.n) {
                    f9 = f8 + 0.045714285f;
                    xc9Var2.g = f9;
                } else {
                    f9 = f8 + 0.07272727f;
                    xc9Var2.g = f9;
                }
                if (f9 > 1.0f) {
                    xc9Var2.g = 1.0f;
                }
            }
            if (i != 2 && (!xc9Var2.u || i != 0)) {
                if (i != 1) {
                    vc9 vc9Var2 = xc9Var2.c;
                    if (vc9Var2.H) {
                        if (vc9Var2.getImageReceiver().y() != null) {
                        }
                    }
                }
                if (this.x.g == 0) {
                    f10 = 0.7f;
                } else {
                    f10 = 0.7f;
                }
                if (this.h == 1) {
                    vc9 vc9Var3 = this.y.b;
                    if (vc9Var3.H) {
                        if (vc9Var3.getImageReceiver().y() != null) {
                        }
                    }
                }
                if (this.x.g != 0) {
                }
                if (!this.y.x.isEmpty()) {
                    vc9 vc9Var4 = this.y.b;
                    if (vc9Var4.H) {
                        ia9 y = vc9Var4.getImageReceiver().y();
                        int i6 = 0;
                        while (i6 < this.y.x.size()) {
                            wc9 wc9Var = (wc9) this.y.x.get(i6);
                            float f28 = wc9Var.c;
                            if (y != null && y.l0) {
                                float n = this.y.b.getImageReceiver().y().n();
                            }
                            float f29 = wc9Var.d;
                            if (f29 != 1.0f) {
                                float f30 = f29 + f;
                                wc9Var.d = f30;
                                if (f30 > 1.0f) {
                                    wc9Var.d = 1.0f;
                                    this.y.x.remove(i6);
                                    i6--;
                                    f11 = f27;
                                    r9 = xc9Var;
                                    i6++;
                                    xc9Var = r9;
                                    f27 = f11;
                                }
                            }
                            if (f28 < 0.5f) {
                                x = f28 / 0.5f;
                                f12 = 1.0f;
                            } else {
                                f12 = 1.0f;
                                x = bh4.x(f28, 0.5f, 0.5f, 1.0f);
                            }
                            float f31 = (f12 - f28) * 0.5f;
                            float f32 = (wc9Var.f * f28) + f31;
                            float f33 = ((wc9Var.g * f28) + f31) - (wc9Var.e * x);
                            float f34 = (1.0f - wc9Var.d) * wc9Var.h * f28;
                            float scaleX = (this.y.b.getScaleX() * this.y.b.getWidth() * f32) + this.y.b.getX();
                            float scaleY = (this.y.b.getScaleY() * this.y.b.getHeight() * f33) + this.y.b.getY();
                            int M2 = bm.M(16.0f);
                            float f35 = M2;
                            float f36 = f35 / 2.0f;
                            f11 = f27;
                            ((wc9) this.y.x.get(i6)).a.i0(scaleX - f36, scaleY - f36, f35, f35);
                            ((wc9) this.y.x.get(i6)).a.q0(M2 >> 1);
                            canvas.save();
                            canvas.translate(0.0f, wc9Var.l);
                            canvas.scale(f34, f34, scaleX, scaleY);
                            canvas.rotate(wc9Var.j, scaleX, scaleY);
                            r9 = xc9Var;
                            ((wc9) this.y.x.get(i6)).a.h(canvas, r9);
                            canvas.restore();
                            float f37 = wc9Var.c;
                            if (f37 < 1.0f) {
                                float f38 = f37 + f11;
                                wc9Var.c = f38;
                                if (f38 > 1.0f) {
                                    wc9Var.c = 1.0f;
                                }
                            }
                            if (f28 >= 1.0f) {
                                wc9Var.l = j07.d(bm.M(20.0f), 16.0f, 500.0f, wc9Var.l);
                            }
                            boolean z3 = wc9Var.k;
                            float f39 = wc9Var.j;
                            float f40 = wc9Var.i;
                            if (z3) {
                                float f41 = (f40 / 250.0f) + f39;
                                wc9Var.j = f41;
                                if (f41 > f40) {
                                    wc9Var.k = false;
                                }
                            } else {
                                float f42 = f39 - (f40 / 250.0f);
                                wc9Var.j = f42;
                                if (f42 < (-f40)) {
                                    wc9Var.k = true;
                                }
                            }
                            i6++;
                            xc9Var = r9;
                            f27 = f11;
                        }
                    }
                }
                invalidate();
            }
            f10 = 0.7f;
            xc9 xc9Var7 = this.y;
            f13 = xc9Var7.h;
            if (f13 != 1.0f) {
                int i7 = this.h;
                if (i7 == 1) {
                    xc9Var7.h = 1.0f;
                    f14 = 1.0f;
                } else {
                    f14 = f13 + (16.0f / (i7 == 2 ? 350.0f : 220.0f));
                    xc9Var7.h = f14;
                }
                if (f14 > f10) {
                    if (!this.c || i7 != 2) {
                        xc9.g();
                    } else if (!xc9Var7.A) {
                        xc9Var7.A = true;
                        try {
                            performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        ((ViewGroup) getParent()).addView(this.y.f.i);
                        xc9 xc9Var8 = this.y.f;
                        xc9Var8.z = true;
                        xc9Var8.s = true;
                        xc9Var8.y = System.currentTimeMillis();
                        this.y.f.i.setTag(R.id.parent_tag, 1);
                        animate().scaleX(0.0f).scaleY(0.0f).setStartDelay(1000L).setDuration(150L).setListener(new h39(this, (byte) 5));
                    }
                }
                xc9 xc9Var9 = this.y;
                if (xc9Var9.h >= 1.0f) {
                    int i8 = this.h;
                    if (i8 == 0 || i8 == 2) {
                        View view2 = this.b;
                        if (view2 instanceof vd2) {
                            ((vd2) view2).N.b(xc9Var9.p);
                        } else if (view2 instanceof pm1) {
                            ((pm1) view2).E0.b(xc9Var9.p);
                        }
                    }
                    this.y.h = 1.0f;
                    if (this.h == 1) {
                        xc9.C = xc9Var;
                    } else {
                        xc9.B = xc9Var;
                    }
                    View view3 = this.b;
                    if (view3 != null) {
                        view3.invalidate();
                        View view4 = this.b;
                        if ((view4 instanceof vd2) && ((vd2) view4).getCurrentMessagesGroup() != null && this.b.getParent() != null) {
                            ((View) this.b.getParent()).invalidate();
                        }
                    }
                    if (!this.c || this.h != 2) {
                        bm.f3(new Runnable(this) { // from class: tc9
                            public final /* synthetic */ uc9 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                uc9 uc9Var = this.b;
                                switch (b22) {
                                    case 0:
                                        uc9Var.y.c();
                                        break;
                                    default:
                                        uc9Var.y.c();
                                        break;
                                }
                            }
                        });
                    }
                }
            }
            if (!this.y.x.isEmpty()) {
            }
            invalidate();
        }
        f24 = (this.r * f23) + (f25 * f4);
        f20 = (f2 * f4) + (this.s * f23);
        f6 = (1.0f - f5) * this.w;
        f7 = f3 * f5;
        f21 = f6 + f7;
        if (i5 != 1) {
        }
        if (this.h == 0) {
            this.y.c.setAlpha(f26);
        }
        this.y.e.setTranslationX(f20);
        this.y.e.setTranslationY(f21);
        this.y.e.setScaleX(f24);
        this.y.e.setScaleY(f24);
        super.dispatchDraw(canvas);
        i = this.h;
        float f272 = 0.045714285f;
        if (i != 1) {
        }
        xc9Var2 = this.y;
        f8 = xc9Var2.g;
        if (f8 != 1.0f) {
        }
        if (i != 2) {
            if (i != 1) {
            }
            if (this.x.g == 0) {
            }
            if (this.h == 1) {
            }
            if (this.x.g != 0) {
            }
            if (!this.y.x.isEmpty()) {
            }
            invalidate();
        }
        f10 = 0.7f;
        xc9 xc9Var72 = this.y;
        f13 = xc9Var72.h;
        if (f13 != 1.0f) {
        }
        if (!this.y.x.isEmpty()) {
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ArrayList arrayList = this.y.x;
        super.onAttachedToWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((wc9) arrayList.get(i)).a.I();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((wc9) arrayList.get(i)).a.K();
        }
    }
}
