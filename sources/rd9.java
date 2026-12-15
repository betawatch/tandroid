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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rd9 extends FrameLayout {
    public final /* synthetic */ e a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ bb7 d;
    public final /* synthetic */ gw1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ float r;
    public final /* synthetic */ float s;
    public final /* synthetic */ float w;
    public final /* synthetic */ yd9 x;
    public final /* synthetic */ ud9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd9(ud9 ud9Var, Context context, e eVar, View view, boolean z, bb7 bb7Var, gw1 gw1Var, int i, int i2, boolean z2, float f, float f2, float f3, yd9 yd9Var) {
        super(context);
        this.y = ud9Var;
        this.a = eVar;
        this.b = view;
        this.c = z;
        this.d = bb7Var;
        this.e = gw1Var;
        this.f = i;
        this.h = i2;
        this.n = z2;
        this.r = f;
        this.s = f2;
        this.w = f3;
        this.x = yd9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0304, code lost:
    
        if (r5.c.H != false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x034e, code lost:
    
        if (r24.y.c.getImageReceiver().y().l0 == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0368, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r24.y.y) <= 2000) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0515, code lost:
    
        if (((int) qs9.w(r24.y.b.getImageReceiver().y().b0, r24.y.b.getImageReceiver().y().e[0], r8, r8)) < r5.b) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0390, code lost:
    
        if (r24.y.b.getImageReceiver().y().l0 == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x03a5, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r24.y.y) > 2000) goto L190;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0124  */
    /* JADX WARN: Type inference failed for: r4v42, types: [org.telegram.messenger.ImageReceiver] */
    /* JADX WARN: Type inference failed for: r9v17, types: [vt5] */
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
        ud9 ud9Var;
        float f4;
        float f5;
        float f6;
        float f7;
        int i;
        ud9 ud9Var2;
        float f8;
        float f9;
        float f10;
        float f11;
        ?? r9;
        float f12;
        float w;
        float f13;
        float f14;
        wd9 wd9Var;
        int paddingTop;
        gw1 gw1Var;
        ud9 ud9Var3 = this.y;
        final byte b = 0;
        if (ud9Var3.l) {
            float f15 = ud9Var3.m;
            if (f15 != 1.0f) {
                float f16 = f15 + 0.10666667f;
                ud9Var3.m = f16;
                if (f16 > 1.0f) {
                    ud9Var3.m = 1.0f;
                    bm.f3(new Runnable(this) { // from class: qd9
                        public final /* synthetic */ rd9 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            rd9 rd9Var = this.b;
                            switch (b2) {
                                case 0:
                                    rd9Var.y.c();
                                    break;
                                default:
                                    rd9Var.y.c();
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
        if (!ud9Var3.s) {
            invalidate();
            return;
        }
        id9 id9Var = ud9Var3.t;
        if (id9Var != null) {
            id9Var.a.setAlpha(0.0f);
            this.y.t.c.setAlpha(0.0f);
        }
        e eVar = this.a;
        if (eVar instanceof gw1) {
            gw1 gw1Var2 = (gw1) eVar;
            int i2 = this.y.n;
            es1 es1Var = gw1Var2.A0;
            if (es1Var != null) {
                int childCount = es1Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    view = gw1Var2.A0.getChildAt(i3);
                    bb7 a = d7e.a(view);
                    if (a != null && a.f1() == i2) {
                        break;
                    }
                }
            }
            view = null;
        } else {
            view = this.b;
        }
        float M = this.c ? bm.M(hoa.j() ? 120.0f : 50.0f) : this.d != null ? bm.M(20.0f) : bm.M(14.0f);
        final byte b2 = 1;
        if (view != null) {
            view.getLocationInWindow(this.y.j);
            ud9 ud9Var4 = this.y;
            int[] iArr = ud9Var4.j;
            f2 = iArr[0];
            f3 = iArr[1];
            if (view instanceof yd2) {
                yd2 yd2Var = (yd2) view;
                f = 0.10666667f;
                wd9Var = yd2Var.O.k(ud9Var4.p);
                if (yd2Var.J && !yd2Var.N3()) {
                    f3 += bm.M(2.0f);
                }
                paddingTop = yd2Var.getPaddingTop();
            } else {
                f = 0.10666667f;
                if (view instanceof lm1) {
                    wd9Var = ((lm1) view).a0.k(ud9Var4.p);
                    paddingTop = view.getPaddingTop();
                } else {
                    if (view instanceof hg5) {
                        f2 += ((hg5) view).getReactionCenterX();
                        f3 += view.getMeasuredHeight() / 2.0f;
                    }
                    wd9Var = null;
                    if (wd9Var != null) {
                        Rect rect = wd9Var.s;
                        f2 += rect.left;
                        f3 += rect.top;
                    }
                    gw1Var = this.e;
                    if (gw1Var != null) {
                        f3 += gw1Var.bb;
                    }
                    ud9 ud9Var5 = this.y;
                    ud9Var5.q = f2;
                    ud9Var5.r = f3;
                }
            }
            f3 += paddingTop;
            if (wd9Var != null) {
            }
            gw1Var = this.e;
            if (gw1Var != null) {
            }
            ud9 ud9Var52 = this.y;
            ud9Var52.q = f2;
            ud9Var52.r = f3;
        } else {
            f = 0.10666667f;
            if (this.c) {
                float f18 = M / 2.0f;
                f2 = (getMeasuredWidth() / 2.0f) - f18;
                f3 = (getMeasuredHeight() / 2.0f) - f18;
            } else {
                ud9 ud9Var6 = this.y;
                f2 = ud9Var6.q;
                f3 = ud9Var6.r;
            }
        }
        e eVar2 = this.a;
        if (eVar2 != null && eVar2.getParentActivity() != null && this.a.getFragmentView() != null && this.a.getFragmentView().getParent() != null && this.a.getFragmentView().getVisibility() == 0 && this.a.getFragmentView() != null) {
            this.a.getFragmentView().getLocationOnScreen(this.y.j);
            setAlpha(((View) this.a.getFragmentView().getParent()).getAlpha());
        } else if (!this.c && !(view instanceof hg5)) {
            return;
        }
        boolean z = view instanceof hg5;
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
        f73 f73Var = f73.f;
        float interpolation = f73Var.getInterpolation(this.y.h);
        if (this.h == 2) {
            f4 = f73.h.getInterpolation(interpolation);
            f5 = f73Var.getInterpolation(interpolation);
            ud9Var = null;
        } else if (this.n) {
            ud9Var = null;
            f4 = f73.h.getInterpolation(this.y.g);
            f5 = f73Var.getInterpolation(this.y.g);
        } else {
            ud9Var = null;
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
                sd9 sd9Var = this.y.d;
                if (z2) {
                    sd9Var.setAlpha(1.0f);
                } else {
                    sd9Var.setAlpha(interpolation > 0.7f ? (interpolation - 0.7f) / 0.3f : 0.0f);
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
                ud9Var2 = this.y;
            }
            ud9Var2 = this.y;
            f8 = ud9Var2.g;
            if (f8 != 1.0f) {
                if (this.n) {
                    f9 = f8 + 0.045714285f;
                    ud9Var2.g = f9;
                } else {
                    f9 = f8 + 0.07272727f;
                    ud9Var2.g = f9;
                }
                if (f9 > 1.0f) {
                    ud9Var2.g = 1.0f;
                }
            }
            if (i != 2 && (!ud9Var2.u || i != 0)) {
                if (i != 1) {
                    sd9 sd9Var2 = ud9Var2.c;
                    if (sd9Var2.H) {
                        if (sd9Var2.getImageReceiver().y() != null) {
                        }
                    }
                }
                if (this.x.g == 0) {
                    f10 = 0.7f;
                } else {
                    f10 = 0.7f;
                }
                if (this.h == 1) {
                    sd9 sd9Var3 = this.y.b;
                    if (sd9Var3.H) {
                        if (sd9Var3.getImageReceiver().y() != null) {
                        }
                    }
                }
                if (this.x.g != 0) {
                }
                if (!this.y.x.isEmpty()) {
                    sd9 sd9Var4 = this.y.b;
                    if (sd9Var4.H) {
                        eb9 y = sd9Var4.getImageReceiver().y();
                        int i6 = 0;
                        while (i6 < this.y.x.size()) {
                            td9 td9Var = (td9) this.y.x.get(i6);
                            float f28 = td9Var.c;
                            if (y != null && y.l0) {
                                float n = this.y.b.getImageReceiver().y().n();
                            }
                            float f29 = td9Var.d;
                            if (f29 != 1.0f) {
                                float f30 = f29 + f;
                                td9Var.d = f30;
                                if (f30 > 1.0f) {
                                    td9Var.d = 1.0f;
                                    this.y.x.remove(i6);
                                    i6--;
                                    f11 = f27;
                                    r9 = ud9Var;
                                    i6++;
                                    ud9Var = r9;
                                    f27 = f11;
                                }
                            }
                            if (f28 < 0.5f) {
                                w = f28 / 0.5f;
                                f12 = 1.0f;
                            } else {
                                f12 = 1.0f;
                                w = jo4.w(f28, 0.5f, 0.5f, 1.0f);
                            }
                            float f31 = (f12 - f28) * 0.5f;
                            float f32 = (td9Var.f * f28) + f31;
                            float f33 = ((td9Var.g * f28) + f31) - (td9Var.e * w);
                            float f34 = (1.0f - td9Var.d) * td9Var.h * f28;
                            float scaleX = (this.y.b.getScaleX() * this.y.b.getWidth() * f32) + this.y.b.getX();
                            float scaleY = (this.y.b.getScaleY() * this.y.b.getHeight() * f33) + this.y.b.getY();
                            int M2 = bm.M(16.0f);
                            float f35 = M2;
                            float f36 = f35 / 2.0f;
                            f11 = f27;
                            ((td9) this.y.x.get(i6)).a.i0(scaleX - f36, scaleY - f36, f35, f35);
                            ((td9) this.y.x.get(i6)).a.q0(M2 >> 1);
                            canvas.save();
                            canvas.translate(0.0f, td9Var.l);
                            canvas.scale(f34, f34, scaleX, scaleY);
                            canvas.rotate(td9Var.j, scaleX, scaleY);
                            r9 = ud9Var;
                            ((td9) this.y.x.get(i6)).a.h(canvas, r9);
                            canvas.restore();
                            float f37 = td9Var.c;
                            if (f37 < 1.0f) {
                                float f38 = f37 + f11;
                                td9Var.c = f38;
                                if (f38 > 1.0f) {
                                    td9Var.c = 1.0f;
                                }
                            }
                            if (f28 >= 1.0f) {
                                td9Var.l = jo4.A(bm.M(20.0f), 16.0f, 500.0f, td9Var.l);
                            }
                            boolean z3 = td9Var.k;
                            float f39 = td9Var.j;
                            float f40 = td9Var.i;
                            if (z3) {
                                float f41 = (f40 / 250.0f) + f39;
                                td9Var.j = f41;
                                if (f41 > f40) {
                                    td9Var.k = false;
                                }
                            } else {
                                float f42 = f39 - (f40 / 250.0f);
                                td9Var.j = f42;
                                if (f42 < (-f40)) {
                                    td9Var.k = true;
                                }
                            }
                            i6++;
                            ud9Var = r9;
                            f27 = f11;
                        }
                    }
                }
                invalidate();
            }
            f10 = 0.7f;
            ud9 ud9Var7 = this.y;
            f13 = ud9Var7.h;
            if (f13 != 1.0f) {
                int i7 = this.h;
                if (i7 == 1) {
                    ud9Var7.h = 1.0f;
                    f14 = 1.0f;
                } else {
                    f14 = f13 + (16.0f / (i7 == 2 ? 350.0f : 220.0f));
                    ud9Var7.h = f14;
                }
                if (f14 > f10) {
                    if (!this.c || i7 != 2) {
                        ud9.g();
                    } else if (!ud9Var7.A) {
                        ud9Var7.A = true;
                        try {
                            performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        ((ViewGroup) getParent()).addView(this.y.f.i);
                        ud9 ud9Var8 = this.y.f;
                        ud9Var8.z = true;
                        ud9Var8.s = true;
                        ud9Var8.y = System.currentTimeMillis();
                        this.y.f.i.setTag(R.id.parent_tag, 1);
                        animate().scaleX(0.0f).scaleY(0.0f).setStartDelay(1000L).setDuration(150L).setListener(new a19(this, (byte) 6));
                    }
                }
                ud9 ud9Var9 = this.y;
                if (ud9Var9.h >= 1.0f) {
                    int i8 = this.h;
                    if (i8 == 0 || i8 == 2) {
                        View view2 = this.b;
                        if (view2 instanceof yd2) {
                            ((yd2) view2).O.b(ud9Var9.p);
                        } else if (view2 instanceof lm1) {
                            ((lm1) view2).a0.b(ud9Var9.p);
                        }
                    }
                    this.y.h = 1.0f;
                    if (this.h == 1) {
                        ud9.C = ud9Var;
                    } else {
                        ud9.B = ud9Var;
                    }
                    View view3 = this.b;
                    if (view3 != null) {
                        view3.invalidate();
                        View view4 = this.b;
                        if ((view4 instanceof yd2) && ((yd2) view4).getCurrentMessagesGroup() != null && this.b.getParent() != null) {
                            ((View) this.b.getParent()).invalidate();
                        }
                    }
                    if (!this.c || this.h != 2) {
                        bm.f3(new Runnable(this) { // from class: qd9
                            public final /* synthetic */ rd9 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                rd9 rd9Var = this.b;
                                switch (b22) {
                                    case 0:
                                        rd9Var.y.c();
                                        break;
                                    default:
                                        rd9Var.y.c();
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
        ud9Var2 = this.y;
        f8 = ud9Var2.g;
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
        ud9 ud9Var72 = this.y;
        f13 = ud9Var72.h;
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
            ((td9) arrayList.get(i)).a.I();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.y.x;
        super.onDetachedFromWindow();
        for (int i = 0; i < arrayList.size(); i++) {
            ((td9) arrayList.get(i)).a.K();
        }
    }
}
