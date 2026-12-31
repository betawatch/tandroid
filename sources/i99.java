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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i99 extends FrameLayout {
    public final /* synthetic */ e a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ z77 d;
    public final /* synthetic */ wu1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ float r;
    public final /* synthetic */ float s;
    public final /* synthetic */ float w;
    public final /* synthetic */ p99 x;
    public final /* synthetic */ l99 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i99(l99 l99Var, Context context, e eVar, View view, boolean z, z77 z77Var, wu1 wu1Var, int i, int i2, boolean z2, float f, float f2, float f3, p99 p99Var) {
        super(context);
        this.y = l99Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = z77Var;
        this.e = wu1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = p99Var;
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
    
        if (((int) loa.x(r25.y.b.getImageReceiver().x().e0, r25.y.b.getImageReceiver().x().e[0], r8, r8)) < r5.b) goto L252;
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
        l99 l99Var;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float z;
        float f14;
        float f15;
        n99 n99Var;
        int paddingTop;
        wu1 wu1Var;
        l99 l99Var2 = this.y;
        final byte b = 0;
        if (l99Var2.l) {
            float f16 = l99Var2.m;
            if (f16 != 1.0f) {
                float f17 = f16 + 0.10666667f;
                l99Var2.m = f17;
                if (f17 > 1.0f) {
                    l99Var2.m = 1.0f;
                    pm.h3(new Runnable(this) { // from class: h99
                        public final /* synthetic */ i99 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            i99 i99Var = this.b;
                            switch (b2) {
                                case 0:
                                    i99Var.y.c();
                                    break;
                                default:
                                    i99Var.y.c();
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
        if (!l99Var2.s) {
            invalidate();
            return;
        }
        a99 a99Var = l99Var2.t;
        if (a99Var != null) {
            a99Var.a.setAlpha(0.0f);
            this.y.t.c.setAlpha(0.0f);
        }
        e eVar = this.a;
        if (eVar instanceof wu1) {
            wu1 wu1Var2 = (wu1) eVar;
            int i2 = this.y.n;
            jr1 jr1Var = wu1Var2.E0;
            if (jr1Var != null) {
                int childCount = jr1Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    view = wu1Var2.E0.getChildAt(i3);
                    z77 a = mmh.a(view);
                    if (a != null && a.j1() == i2) {
                        break;
                    }
                }
            }
            view = null;
        } else {
            view = this.b;
        }
        float M = this.c ? pm.M(oia.j() ? 120.0f : 50.0f) : this.d != null ? pm.M(20.0f) : pm.M(14.0f);
        final byte b2 = 1;
        if (view != null) {
            view.getLocationInWindow(this.y.j);
            l99 l99Var3 = this.y;
            int[] iArr = l99Var3.j;
            f2 = iArr[0];
            f3 = iArr[1];
            if (view instanceof hc2) {
                hc2 hc2Var = (hc2) view;
                f = 0.10666667f;
                n99Var = hc2Var.R.k(l99Var3.p);
                if (hc2Var.M && !hc2Var.c4()) {
                    f3 += pm.M(2.0f);
                }
                paddingTop = hc2Var.getPaddingTop();
            } else {
                f = 0.10666667f;
                if (view instanceof wl1) {
                    n99Var = ((wl1) view).d0.k(l99Var3.p);
                    paddingTop = view.getPaddingTop();
                } else {
                    if (view instanceof ce5) {
                        f2 += ((ce5) view).getReactionCenterX();
                        f3 += view.getMeasuredHeight() / 2.0f;
                    }
                    n99Var = null;
                    if (n99Var != null) {
                        Rect rect = n99Var.s;
                        f2 += rect.left;
                        f3 += rect.top;
                    }
                    wu1Var = this.e;
                    if (wu1Var != null) {
                        f3 += wu1Var.ib;
                    }
                    l99 l99Var4 = this.y;
                    l99Var4.q = f2;
                    l99Var4.r = f3;
                }
            }
            f3 += paddingTop;
            if (n99Var != null) {
            }
            wu1Var = this.e;
            if (wu1Var != null) {
            }
            l99 l99Var42 = this.y;
            l99Var42.q = f2;
            l99Var42.r = f3;
        } else {
            f = 0.10666667f;
            if (this.c) {
                float f19 = M / 2.0f;
                f2 = (getMeasuredWidth() / 2.0f) - f19;
                f3 = (getMeasuredHeight() / 2.0f) - f19;
            } else {
                l99 l99Var5 = this.y;
                f2 = l99Var5.q;
                f3 = l99Var5.r;
            }
        }
        e eVar2 = this.a;
        if (eVar2 != null && eVar2.getParentActivity() != null && this.a.getFragmentView() != null && this.a.getFragmentView().getParent() != null && this.a.getFragmentView().getVisibility() == 0 && this.a.getFragmentView() != null) {
            this.a.getFragmentView().getLocationOnScreen(this.y.j);
            setAlpha(((View) this.a.getFragmentView().getParent()).getAlpha());
        } else if (!this.c && !(view instanceof ce5)) {
            return;
        }
        boolean z2 = view instanceof ce5;
        int i4 = this.f;
        float f20 = (z2 ? i4 : i4 - M) / 2.0f;
        float f21 = f2 - f20;
        float f22 = f3 - f20;
        if (this.c && this.h == 0) {
            f21 += pm.M(40.0f);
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
        t43 t43Var = t43.f;
        float interpolation = t43Var.getInterpolation(this.y.h);
        if (this.h == 2) {
            f5 = t43.h.getInterpolation(interpolation);
            f6 = t43Var.getInterpolation(interpolation);
            f4 = 2.0f;
        } else if (this.n) {
            f4 = 2.0f;
            f5 = t43.h.getInterpolation(this.y.g);
            f6 = t43Var.getInterpolation(this.y.g);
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
                boolean z3 = this.c;
                j99 j99Var = this.y.d;
                if (z3) {
                    j99Var.setAlpha(1.0f);
                } else {
                    j99Var.setAlpha(interpolation > 0.7f ? (interpolation - 0.7f) / 0.3f : 0.0f);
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
                l99Var = this.y;
            }
            l99Var = this.y;
            f9 = l99Var.g;
            if (f9 != 1.0f) {
                if (this.n) {
                    f10 = f9 + 0.045714285f;
                    l99Var.g = f10;
                } else {
                    f10 = f9 + 0.07272727f;
                    l99Var.g = f10;
                }
                if (f10 > 1.0f) {
                    l99Var.g = 1.0f;
                }
            }
            if (i != 2 && (!l99Var.u || i != 0)) {
                if (i != 1) {
                    j99 j99Var2 = l99Var.c;
                    if (j99Var2.K) {
                        if (j99Var2.getImageReceiver().x() != null) {
                        }
                    }
                }
                if (this.x.g == 0) {
                    f11 = 0.7f;
                } else {
                    f11 = 0.7f;
                }
                if (this.h == 1) {
                    j99 j99Var3 = this.y.b;
                    if (j99Var3.K) {
                        if (j99Var3.getImageReceiver().x() != null) {
                        }
                    }
                }
                if (this.x.g != 0) {
                }
                if (!this.y.x.isEmpty()) {
                    j99 j99Var4 = this.y.b;
                    if (j99Var4.K) {
                        a79 x = j99Var4.getImageReceiver().x();
                        int i6 = 0;
                        while (i6 < this.y.x.size()) {
                            k99 k99Var = (k99) this.y.x.get(i6);
                            float f29 = k99Var.c;
                            if (x != null && x.m0) {
                                float n = this.y.b.getImageReceiver().x().n();
                            }
                            float f30 = k99Var.d;
                            if (f30 != 1.0f) {
                                float f31 = f30 + f;
                                k99Var.d = f31;
                                if (f31 > 1.0f) {
                                    k99Var.d = 1.0f;
                                    this.y.x.remove(i6);
                                    i6--;
                                    f12 = f28;
                                    i6++;
                                    f28 = f12;
                                }
                            }
                            if (f29 < 0.5f) {
                                z = f29 / 0.5f;
                                f13 = 1.0f;
                            } else {
                                f13 = 1.0f;
                                z = of4.z(f29, 0.5f, 0.5f, 1.0f);
                            }
                            float f32 = (f13 - f29) * 0.5f;
                            float f33 = (k99Var.f * f29) + f32;
                            float f34 = ((k99Var.g * f29) + f32) - (k99Var.e * z);
                            float f35 = (1.0f - k99Var.d) * k99Var.h * f29;
                            float scaleX = (this.y.b.getScaleX() * this.y.b.getWidth() * f33) + this.y.b.getX();
                            float scaleY = (this.y.b.getScaleY() * this.y.b.getHeight() * f34) + this.y.b.getY();
                            int M2 = pm.M(16.0f);
                            float f36 = M2;
                            float f37 = f36 / f4;
                            f12 = f28;
                            ((k99) this.y.x.get(i6)).a.g0(scaleX - f37, scaleY - f37, f36, f36);
                            ((k99) this.y.x.get(i6)).a.o0(M2 >> 1);
                            canvas.save();
                            canvas.translate(0.0f, k99Var.l);
                            canvas.scale(f35, f35, scaleX, scaleY);
                            canvas.rotate(k99Var.j, scaleX, scaleY);
                            ((k99) this.y.x.get(i6)).a.g(canvas);
                            canvas.restore();
                            float f38 = k99Var.c;
                            if (f38 < 1.0f) {
                                float f39 = f38 + f12;
                                k99Var.c = f39;
                                if (f39 > 1.0f) {
                                    k99Var.c = 1.0f;
                                }
                            }
                            if (f29 >= 1.0f) {
                                k99Var.l = zo6.e(pm.M(20.0f), 16.0f, 500.0f, k99Var.l);
                            }
                            boolean z4 = k99Var.k;
                            float f40 = k99Var.j;
                            float f41 = k99Var.i;
                            if (z4) {
                                float f42 = (f41 / 250.0f) + f40;
                                k99Var.j = f42;
                                if (f42 > f41) {
                                    k99Var.k = false;
                                }
                            } else {
                                float f43 = f40 - (f41 / 250.0f);
                                k99Var.j = f43;
                                if (f43 < (-f41)) {
                                    k99Var.k = true;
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
            l99 l99Var6 = this.y;
            f14 = l99Var6.h;
            if (f14 != 1.0f) {
                int i7 = this.h;
                if (i7 == 1) {
                    l99Var6.h = 1.0f;
                    f15 = 1.0f;
                } else {
                    f15 = f14 + (16.0f / (i7 == 2 ? 350.0f : 220.0f));
                    l99Var6.h = f15;
                }
                if (f15 > f11) {
                    if (!this.c || i7 != 2) {
                        l99.g();
                    } else if (!l99Var6.A) {
                        l99Var6.A = true;
                        try {
                            performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        ((ViewGroup) getParent()).addView(this.y.f.i);
                        l99 l99Var7 = this.y.f;
                        l99Var7.z = true;
                        l99Var7.s = true;
                        l99Var7.y = System.currentTimeMillis();
                        this.y.f.i.setTag(R.id.parent_tag, 1);
                        animate().scaleX(0.0f).scaleY(0.0f).setStartDelay(1000L).setDuration(150L).setListener(new bt8(this, (byte) 9));
                    }
                }
                l99 l99Var8 = this.y;
                if (l99Var8.h >= 1.0f) {
                    int i8 = this.h;
                    if (i8 == 0 || i8 == 2) {
                        View view2 = this.b;
                        if (view2 instanceof hc2) {
                            ((hc2) view2).R.b(l99Var8.p);
                        } else if (view2 instanceof wl1) {
                            ((wl1) view2).d0.b(l99Var8.p);
                        }
                    }
                    this.y.h = 1.0f;
                    if (this.h == 1) {
                        l99.C = null;
                    } else {
                        l99.B = null;
                    }
                    View view3 = this.b;
                    if (view3 != null) {
                        view3.invalidate();
                        View view4 = this.b;
                        if ((view4 instanceof hc2) && ((hc2) view4).getCurrentMessagesGroup() != null && this.b.getParent() != null) {
                            ((View) this.b.getParent()).invalidate();
                        }
                    }
                    if (!this.c || this.h != 2) {
                        pm.h3(new Runnable(this) { // from class: h99
                            public final /* synthetic */ i99 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                i99 i99Var = this.b;
                                switch (b22) {
                                    case 0:
                                        i99Var.y.c();
                                        break;
                                    default:
                                        i99Var.y.c();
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
        l99Var = this.y;
        f9 = l99Var.g;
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
        l99 l99Var62 = this.y;
        f14 = l99Var62.h;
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
            ((k99) arrayList.get(i)).a.H();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((k99) arrayList.get(i)).a.J();
        }
    }
}
