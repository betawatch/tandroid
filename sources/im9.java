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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class im9 extends FrameLayout {
    public final /* synthetic */ e a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ fi7 d;
    public final /* synthetic */ yx1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ float r;
    public final /* synthetic */ float s;
    public final /* synthetic */ float w;
    public final /* synthetic */ pm9 x;
    public final /* synthetic */ lm9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im9(lm9 lm9Var, Context context, e eVar, View view, boolean z, fi7 fi7Var, yx1 yx1Var, int i, int i2, boolean z2, float f, float f2, float f3, pm9 pm9Var) {
        super(context);
        this.y = lm9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = fi7Var;
        this.e = yx1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = pm9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0304, code lost:
    
        if (r5.c.K != false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x034e, code lost:
    
        if (r25.y.c.getImageReceiver().x().m0 == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0369, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r25.y.y) <= 2000) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0517, code lost:
    
        if (((int) xyb.x(r25.y.b.getImageReceiver().x().e0, r25.y.b.getImageReceiver().x().e[0], r8, r8)) < r5.b) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0391, code lost:
    
        if (r25.y.b.getImageReceiver().x().m0 == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x03a6, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r25.y.y) > 2000) goto L190;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0124  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        View view;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i;
        lm9 lm9Var;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float y;
        float f14;
        float f15;
        nm9 nm9Var;
        int paddingTop;
        yx1 yx1Var;
        lm9 lm9Var2 = this.y;
        final byte b = 0;
        if (lm9Var2.l) {
            float f16 = lm9Var2.m;
            if (f16 != 1.0f) {
                float f17 = f16 + 0.10666667f;
                lm9Var2.m = f17;
                if (f17 > 1.0f) {
                    lm9Var2.m = 1.0f;
                    cn.g3(new Runnable(this) { // from class: hm9
                        public final /* synthetic */ im9 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            im9 im9Var = this.b;
                            switch (b2) {
                                case 0:
                                    im9Var.y.c();
                                    break;
                                default:
                                    im9Var.y.c();
                                    break;
                            }
                        }
                    });
                }
            }
            float f18 = this.y.m;
            if (f18 != 1.0f) {
                setAlpha(1.0f - f18);
                super.dispatchDraw(canvas);
            }
            invalidate();
            return;
        }
        if (!lm9Var2.s) {
            invalidate();
            return;
        }
        zl9 zl9Var = lm9Var2.t;
        if (zl9Var != null) {
            zl9Var.a.setAlpha(0.0f);
            this.y.t.c.setAlpha(0.0f);
        }
        e eVar = this.a;
        if (eVar instanceof yx1) {
            yx1 yx1Var2 = (yx1) eVar;
            int i2 = this.y.n;
            vt1 vt1Var = yx1Var2.E0;
            if (vt1Var != null) {
                int childCount = vt1Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    view = yx1Var2.E0.getChildAt(i3);
                    fi7 a = rke.a(view);
                    if (a != null && a.i1() == i2) {
                        break;
                    }
                }
            }
            view = null;
        } else {
            view = this.b;
        }
        float M = this.c ? cn.M(yxa.j() ? 120.0f : 50.0f) : this.d != null ? cn.M(20.0f) : cn.M(14.0f);
        final byte b2 = 1;
        if (view != null) {
            view.getLocationInWindow(this.y.j);
            lm9 lm9Var3 = this.y;
            int[] iArr = lm9Var3.j;
            f2 = iArr[0];
            f3 = iArr[1];
            if (view instanceof eg2) {
                eg2 eg2Var = (eg2) view;
                f = 0.10666667f;
                nm9Var = eg2Var.R.k(lm9Var3.p);
                if (eg2Var.M && !eg2Var.Y3()) {
                    f3 += cn.M(2.0f);
                }
                paddingTop = eg2Var.getPaddingTop();
            } else {
                f = 0.10666667f;
                if (view instanceof fo1) {
                    nm9Var = ((fo1) view).d0.k(lm9Var3.p);
                    paddingTop = view.getPaddingTop();
                } else {
                    if (view instanceof km5) {
                        f2 += ((km5) view).getReactionCenterX();
                        f3 += view.getMeasuredHeight() / 2.0f;
                    }
                    nm9Var = null;
                    if (nm9Var != null) {
                        Rect rect = nm9Var.s;
                        f2 += rect.left;
                        f3 += rect.top;
                    }
                    yx1Var = this.e;
                    if (yx1Var != null) {
                        f3 += yx1Var.hb;
                    }
                    lm9 lm9Var4 = this.y;
                    lm9Var4.q = f2;
                    lm9Var4.r = f3;
                }
            }
            f3 += paddingTop;
            if (nm9Var != null) {
            }
            yx1Var = this.e;
            if (yx1Var != null) {
            }
            lm9 lm9Var42 = this.y;
            lm9Var42.q = f2;
            lm9Var42.r = f3;
        } else {
            f = 0.10666667f;
            if (this.c) {
                float f19 = M / 2.0f;
                f2 = (getMeasuredWidth() / 2.0f) - f19;
                f3 = (getMeasuredHeight() / 2.0f) - f19;
            } else {
                lm9 lm9Var5 = this.y;
                f2 = lm9Var5.q;
                f3 = lm9Var5.r;
            }
        }
        e eVar2 = this.a;
        if (eVar2 != null && eVar2.getParentActivity() != null && this.a.getFragmentView() != null && this.a.getFragmentView().getParent() != null && this.a.getFragmentView().getVisibility() == 0 && this.a.getFragmentView() != null) {
            this.a.getFragmentView().getLocationOnScreen(this.y.j);
            setAlpha(((View) this.a.getFragmentView().getParent()).getAlpha());
        } else if (!this.c && !(view instanceof km5)) {
            return;
        }
        boolean z = view instanceof km5;
        int i4 = this.f;
        float f20 = (z ? i4 : i4 - M) / 2.0f;
        float f21 = f2 - f20;
        float f22 = f3 - f20;
        if (this.c && this.h == 0) {
            f21 += cn.M(40.0f);
        }
        if (this.h != 1 && !this.c) {
            float f23 = this.y.j[0];
            if (f21 < f23) {
                f21 = f23;
            }
            if (this.f + f21 > getMeasuredWidth() + r12) {
                f21 = (getMeasuredWidth() + this.y.j[0]) - this.f;
            }
        }
        m93 m93Var = m93.f;
        float interpolation = m93Var.getInterpolation(this.y.h);
        if (this.h == 2) {
            f5 = m93.h.getInterpolation(interpolation);
            f6 = m93Var.getInterpolation(interpolation);
            f4 = 2.0f;
        } else if (this.n) {
            f4 = 2.0f;
            f5 = m93.h.getInterpolation(this.y.g);
            f6 = m93Var.getInterpolation(this.y.g);
        } else {
            f4 = 2.0f;
            f5 = this.y.g;
            f6 = f5;
        }
        float f24 = 1.0f - f5;
        float f25 = (this.r * f24) + f5;
        float f26 = M / this.f;
        if (this.h == 1) {
            f25 = 1.0f;
        } else {
            f21 = (f21 * f5) + (this.s * f24);
            f22 = (f22 * f6) + ((1.0f - f6) * this.w);
        }
        this.y.b.setTranslationX(f21);
        this.y.b.setTranslationY(f22);
        float f27 = 1.0f - interpolation;
        this.y.b.setAlpha(f27);
        this.y.b.setScaleX(f25);
        this.y.b.setScaleY(f25);
        int i5 = this.h;
        if (i5 != 2) {
            if (interpolation != 0.0f) {
                f25 = (f25 * f27) + (f26 * interpolation);
                f21 = (f21 * f27) + (f2 * interpolation);
                f7 = f22 * f27;
                f8 = f3 * interpolation;
            }
            if (i5 != 1) {
                boolean z2 = this.c;
                jm9 jm9Var = this.y.d;
                if (z2) {
                    jm9Var.setAlpha(1.0f);
                } else {
                    jm9Var.setAlpha(interpolation > 0.7f ? (interpolation - 0.7f) / 0.3f : 0.0f);
                }
            }
            if (this.h == 0 && this.c) {
                this.y.c.setAlpha(f27);
            }
            this.y.e.setTranslationX(f21);
            this.y.e.setTranslationY(f22);
            this.y.e.setScaleX(f25);
            this.y.e.setScaleY(f25);
            super.dispatchDraw(canvas);
            i = this.h;
            float f28 = 0.045714285f;
            if (i != 1) {
                lm9Var = this.y;
            }
            lm9Var = this.y;
            f9 = lm9Var.g;
            if (f9 != 1.0f) {
                if (this.n) {
                    f10 = f9 + 0.045714285f;
                    lm9Var.g = f10;
                } else {
                    f10 = f9 + 0.07272727f;
                    lm9Var.g = f10;
                }
                if (f10 > 1.0f) {
                    lm9Var.g = 1.0f;
                }
            }
            if (i != 2 && (!lm9Var.u || i != 0)) {
                if (i != 1) {
                    jm9 jm9Var2 = lm9Var.c;
                    if (jm9Var2.K) {
                        if (jm9Var2.getImageReceiver().x() != null) {
                        }
                    }
                }
                if (this.x.g == 0) {
                    f11 = 0.7f;
                } else {
                    f11 = 0.7f;
                }
                if (this.h == 1) {
                    jm9 jm9Var3 = this.y.b;
                    if (jm9Var3.K) {
                        if (jm9Var3.getImageReceiver().x() != null) {
                        }
                    }
                }
                if (this.x.g != 0) {
                }
                if (!this.y.x.isEmpty()) {
                    jm9 jm9Var4 = this.y.b;
                    if (jm9Var4.K) {
                        vj9 x = jm9Var4.getImageReceiver().x();
                        int i6 = 0;
                        while (i6 < this.y.x.size()) {
                            km9 km9Var = (km9) this.y.x.get(i6);
                            float f29 = km9Var.c;
                            if (x != null && x.m0) {
                                float n = this.y.b.getImageReceiver().x().n();
                            }
                            float f30 = km9Var.d;
                            if (f30 != 1.0f) {
                                float f31 = f30 + f;
                                km9Var.d = f31;
                                if (f31 > 1.0f) {
                                    km9Var.d = 1.0f;
                                    this.y.x.remove(i6);
                                    i6--;
                                    f12 = f28;
                                    i6++;
                                    f28 = f12;
                                }
                            }
                            if (f29 < 0.5f) {
                                y = f29 / 0.5f;
                                f13 = 1.0f;
                            } else {
                                f13 = 1.0f;
                                y = rl4.y(f29, 0.5f, 0.5f, 1.0f);
                            }
                            float f32 = (f13 - f29) * 0.5f;
                            float f33 = (km9Var.f * f29) + f32;
                            float f34 = ((km9Var.g * f29) + f32) - (km9Var.e * y);
                            float f35 = (1.0f - km9Var.d) * km9Var.h * f29;
                            float scaleX = (this.y.b.getScaleX() * this.y.b.getWidth() * f33) + this.y.b.getX();
                            float scaleY = (this.y.b.getScaleY() * this.y.b.getHeight() * f34) + this.y.b.getY();
                            int M2 = cn.M(16.0f);
                            float f36 = M2;
                            float f37 = f36 / f4;
                            f12 = f28;
                            ((km9) this.y.x.get(i6)).a.h0(scaleX - f37, scaleY - f37, f36, f36);
                            ((km9) this.y.x.get(i6)).a.p0(M2 >> 1);
                            canvas.save();
                            canvas.translate(0.0f, km9Var.l);
                            canvas.scale(f35, f35, scaleX, scaleY);
                            canvas.rotate(km9Var.j, scaleX, scaleY);
                            ((km9) this.y.x.get(i6)).a.g(canvas);
                            canvas.restore();
                            float f38 = km9Var.c;
                            if (f38 < 1.0f) {
                                float f39 = f38 + f12;
                                km9Var.c = f39;
                                if (f39 > 1.0f) {
                                    km9Var.c = 1.0f;
                                }
                            }
                            if (f29 >= 1.0f) {
                                km9Var.l = yz6.b(cn.M(20.0f), 16.0f, 500.0f, km9Var.l);
                            }
                            boolean z3 = km9Var.k;
                            float f40 = km9Var.j;
                            float f41 = km9Var.i;
                            if (z3) {
                                float f42 = (f41 / 250.0f) + f40;
                                km9Var.j = f42;
                                if (f42 > f41) {
                                    km9Var.k = false;
                                }
                            } else {
                                float f43 = f40 - (f41 / 250.0f);
                                km9Var.j = f43;
                                if (f43 < (-f41)) {
                                    km9Var.k = true;
                                }
                            }
                            i6++;
                            f28 = f12;
                        }
                    }
                }
                invalidate();
            }
            f11 = 0.7f;
            lm9 lm9Var6 = this.y;
            f14 = lm9Var6.h;
            if (f14 != 1.0f) {
                int i7 = this.h;
                if (i7 == 1) {
                    lm9Var6.h = 1.0f;
                    f15 = 1.0f;
                } else {
                    f15 = f14 + (16.0f / (i7 == 2 ? 350.0f : 220.0f));
                    lm9Var6.h = f15;
                }
                if (f15 > f11) {
                    if (!this.c || i7 != 2) {
                        lm9.g();
                    } else if (!lm9Var6.A) {
                        lm9Var6.A = true;
                        try {
                            performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        ((ViewGroup) getParent()).addView(this.y.f.i);
                        lm9 lm9Var7 = this.y.f;
                        lm9Var7.z = true;
                        lm9Var7.s = true;
                        lm9Var7.y = System.currentTimeMillis();
                        this.y.f.i.setTag(R.id.parent_tag, 1);
                        animate().scaleX(0.0f).scaleY(0.0f).setStartDelay(1000L).setDuration(150L).setListener(new j59(this, (byte) 8));
                    }
                }
                lm9 lm9Var8 = this.y;
                if (lm9Var8.h >= 1.0f) {
                    int i8 = this.h;
                    if (i8 == 0 || i8 == 2) {
                        View view2 = this.b;
                        if (view2 instanceof eg2) {
                            ((eg2) view2).R.b(lm9Var8.p);
                        } else if (view2 instanceof fo1) {
                            ((fo1) view2).d0.b(lm9Var8.p);
                        }
                    }
                    this.y.h = 1.0f;
                    if (this.h == 1) {
                        lm9.C = null;
                    } else {
                        lm9.B = null;
                    }
                    View view3 = this.b;
                    if (view3 != null) {
                        view3.invalidate();
                        View view4 = this.b;
                        if ((view4 instanceof eg2) && ((eg2) view4).getCurrentMessagesGroup() != null && this.b.getParent() != null) {
                            ((View) this.b.getParent()).invalidate();
                        }
                    }
                    if (!this.c || this.h != 2) {
                        cn.g3(new Runnable(this) { // from class: hm9
                            public final /* synthetic */ im9 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                im9 im9Var = this.b;
                                switch (b22) {
                                    case 0:
                                        im9Var.y.c();
                                        break;
                                    default:
                                        im9Var.y.c();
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
        f25 = (this.r * f24) + (f26 * f5);
        f21 = (f2 * f5) + (this.s * f24);
        f7 = (1.0f - f6) * this.w;
        f8 = f3 * f6;
        f22 = f7 + f8;
        if (i5 != 1) {
        }
        if (this.h == 0) {
            this.y.c.setAlpha(f27);
        }
        this.y.e.setTranslationX(f21);
        this.y.e.setTranslationY(f22);
        this.y.e.setScaleX(f25);
        this.y.e.setScaleY(f25);
        super.dispatchDraw(canvas);
        i = this.h;
        float f282 = 0.045714285f;
        if (i != 1) {
        }
        lm9Var = this.y;
        f9 = lm9Var.g;
        if (f9 != 1.0f) {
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
        f11 = 0.7f;
        lm9 lm9Var62 = this.y;
        f14 = lm9Var62.h;
        if (f14 != 1.0f) {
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
            ((km9) arrayList.get(i)).a.H();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((km9) arrayList.get(i)).a.J();
        }
    }
}
