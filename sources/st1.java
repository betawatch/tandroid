// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.l;
import org.telegram.ui.Components.s;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class st1 extends cqa {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final qt1 j0;
    public final qt1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final /* synthetic */ wu1 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [qt1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [qt1] */
    public st1(wu1 wu1Var, Context context, fo5 fo5Var) {
        super(context, fo5Var);
        this.s0 = wu1Var;
        final byte b = 0;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new hm5(this) { // from class: qt1
            public final /* synthetic */ st1 b;

            {
                this.b = this;
            }

            @Override // hm5
            public final void a(thb thbVar, RectF rectF) {
                byte b2 = b;
                thbVar.b = true;
            }

            @Override // hm5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        wu1 wu1Var2 = this.b.s0;
                        if (wu1Var2.E0.f1() && wu1Var2.E0.getOverScrollMode() != 2) {
                            wu1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            wu1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = wu1Var2.E0.getChildCount();
                                jr1 jr1Var = wu1Var2.E0;
                                if (i >= childCount) {
                                    jr1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = jr1Var.getChildAt(i);
                                    if (!wu1Var2.ib(childAt, rectF)) {
                                        if (childAt instanceof hc2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            hc2 hc2Var = (hc2) childAt;
                                            if (hc2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, hc2Var.c0);
                                                hc2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            wu1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (hc2Var.v2()) {
                                                canvas.save();
                                                canvas.translate(hc2Var.getX(), hc2Var.getY());
                                                hc2Var.k1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof wl1;
                                            jr1 jr1Var2 = wu1Var2.E0;
                                            if (z) {
                                                jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((wl1) childAt).F(canvas);
                                                canvas.restore();
                                            } else {
                                                jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        st1 st1Var = this.b;
                        wu1 wu1Var3 = st1Var.s0;
                        RectF rectF2 = st1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, st1Var.getWidth(), st1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = wu1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, ave.k0(ave.q1(f * 0.85f, wu1Var3.getThemedColor(ave.X5))));
                            }
                            pm0.b(st1Var.j0, canvas, rectF, wu1Var3.E0, st1Var, i2);
                            pv pvVar = wu1Var3.e4;
                            if (pvVar != null) {
                                pm0.b(pvVar, canvas, rectF, pvVar, st1Var, i3);
                            }
                            tr1 tr1Var = wu1Var3.J1;
                            if (tr1Var != null && tr1Var.getVisibility() == 0) {
                                int childCount2 = wu1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = wu1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof ev1) && childAt2.getVisibility() == 0) {
                                        st1 st1Var2 = ((ev1) childAt2).a.q1;
                                        pm0.a(st1Var2.k0, canvas, rectF, st1Var2, st1Var);
                                    }
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.k0 = new hm5(this) { // from class: qt1
            public final /* synthetic */ st1 b;

            {
                this.b = this;
            }

            @Override // hm5
            public final void a(thb thbVar, RectF rectF) {
                byte b22 = b2;
                thbVar.b = true;
            }

            @Override // hm5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        wu1 wu1Var2 = this.b.s0;
                        if (wu1Var2.E0.f1() && wu1Var2.E0.getOverScrollMode() != 2) {
                            wu1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            wu1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = wu1Var2.E0.getChildCount();
                                jr1 jr1Var = wu1Var2.E0;
                                if (i >= childCount) {
                                    jr1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = jr1Var.getChildAt(i);
                                    if (!wu1Var2.ib(childAt, rectF)) {
                                        if (childAt instanceof hc2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            hc2 hc2Var = (hc2) childAt;
                                            if (hc2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, hc2Var.c0);
                                                hc2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            wu1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (hc2Var.v2()) {
                                                canvas.save();
                                                canvas.translate(hc2Var.getX(), hc2Var.getY());
                                                hc2Var.k1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof wl1;
                                            jr1 jr1Var2 = wu1Var2.E0;
                                            if (z) {
                                                jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((wl1) childAt).F(canvas);
                                                canvas.restore();
                                            } else {
                                                jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        st1 st1Var = this.b;
                        wu1 wu1Var3 = st1Var.s0;
                        RectF rectF2 = st1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, st1Var.getWidth(), st1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = wu1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, ave.k0(ave.q1(f * 0.85f, wu1Var3.getThemedColor(ave.X5))));
                            }
                            pm0.b(st1Var.j0, canvas, rectF, wu1Var3.E0, st1Var, i2);
                            pv pvVar = wu1Var3.e4;
                            if (pvVar != null) {
                                pm0.b(pvVar, canvas, rectF, pvVar, st1Var, i3);
                            }
                            tr1 tr1Var = wu1Var3.J1;
                            if (tr1Var != null && tr1Var.getVisibility() == 0) {
                                int childCount2 = wu1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = wu1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof ev1) && childAt2.getVisibility() == 0) {
                                        st1 st1Var2 = ((ev1) childAt2).a.q1;
                                        pm0.a(st1Var2.k0, canvas, rectF, st1Var2, st1Var);
                                    }
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.l0 = new RectF();
        this.L = new rt1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        wu1 wu1Var = this.s0;
        wu1Var.q1.setTranslationY(f);
        aVar = ((e) wu1Var).actionBar;
        aVar.setTranslationY(0.0f);
        ms1 ms1Var = wu1Var.fc;
        if (ms1Var != null) {
            ms1Var.setTranslationY(wu1Var.H1 != null ? r2.getCurrentHeight() : 0);
        }
        wj5 wj5Var = wu1Var.P1;
        if (wj5Var != null) {
            wj5Var.setTranslationY(0.0f);
        }
        wj5 wj5Var2 = wu1Var.O1;
        if (wj5Var2 != null) {
            wj5Var2.setTranslationY(0.0f);
        }
        wu1Var.j1.setTranslationY(0.0f);
        wu1Var.V.setTranslationY(0.0f);
        wu1Var.ca = 0.0f;
        wu1Var.q1.setBackgroundTranslation(0);
        s sVar = wu1Var.u3;
        if (sVar != null) {
            sVar.B0 = 0.0f;
            sVar.f0();
        }
        i91 i91Var = wu1Var.R2;
        if (i91Var != null) {
            rm0 rm0Var = (rm0) i91Var.b;
            rm0Var.u = 0.0f;
            rm0Var.d.invalidate();
        }
        wu1Var.setFragmentPanTranslationOffset(0);
        wu1Var.W7();
    }

    @Override // cqa
    public final boolean H() {
        return false;
    }

    @Override // cqa
    public final boolean I() {
        return false;
    }

    @Override // cqa
    public final int J() {
        l51 l51Var = this.s0.c2;
        if (l51Var == null || !l51Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // cqa
    public final void M(Drawable drawable) {
        wu1 wu1Var = this.s0;
        f4g f4gVar = wu1Var.c0;
        b45 c = f4gVar.c(drawable);
        float B = pm.B(f4gVar.b(c));
        float B2 = pm.B(f4gVar.a(c));
        wu1Var.Nc = B <= 0.721f;
        wu1Var.Oc = B2 <= 0.9f;
        wu1Var.R.a = c;
        k45 k45Var = wu1Var.N;
        if (k45Var != null) {
            Iterator it = k45Var.w.iterator();
            while (it.hasNext()) {
                an0 an0Var = ((cn0) it.next()).k0;
                if (an0Var != null) {
                    an0Var.h = true;
                }
            }
        }
        k45 k45Var2 = wu1Var.O;
        if (k45Var2 != null) {
            Iterator it2 = k45Var2.w.iterator();
            while (it2.hasNext()) {
                an0 an0Var2 = ((cn0) it2.next()).k0;
                if (an0Var2 != null) {
                    an0Var2.h = true;
                }
            }
        }
        kz1 kz1Var = wu1Var.d0;
        if (kz1Var != null) {
            kz1Var.setOverlayColor(oia.B0 ? wu1Var.getThemedColor(ave.pa) : 0);
            wu1Var.d0.invalidate();
        }
        ma2 ma2Var = wu1Var.Y;
        if (ma2Var != null) {
            ma2Var.invalidate();
        }
        wu1Var.q1.invalidate();
        Iterator it3 = wu1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        wu1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, hc2 hc2Var, int i) {
        int save = canvas.save();
        wu1 wu1Var = this.s0;
        float x = hc2Var.getX() + wu1Var.E0.getLeft();
        float y = hc2Var.getY() + wu1Var.E0.getY() + hc2Var.getPaddingTop();
        float alpha = hc2Var.a() ? hc2Var.getAlpha() : 1.0f;
        canvas.clipRect(wu1Var.E0.getLeft(), f, wu1Var.E0.getRight(), ((((wu1Var.E0.getY() + wu1Var.E0.getMeasuredHeight()) - wu1Var.kb) - wu1Var.w.e()) - wu1Var.Jd) - pm.M(9.0f));
        canvas.translate(x, y);
        hc2Var.setInvalidatesParent(true);
        if (i == 0) {
            hc2Var.D1(alpha, canvas, true);
        } else if (i == 1) {
            hc2Var.j1(canvas, alpha);
        } else if (i == 2) {
            hc2Var.R0(alpha, canvas, hc2Var.getCurrentPosition() != null && (hc2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = hc2Var.getCurrentPosition() != null && (hc2Var.getCurrentPosition().l & 1) == 0;
            hc2Var.W0(canvas, alpha);
            if (!z) {
                hc2Var.s1(canvas, alpha, null);
            }
        } else if (i == 4 && ((hc2Var.getCurrentPosition() == null || (hc2Var.getCurrentPosition().l & 1) != 0) && wu1Var.l9 != null)) {
            float f2 = (wu1Var.g9 * wu1Var.j9) / 0.2f;
            canvas.save();
            hc2Var.x1(canvas, wu1Var.l9, f2, wu1Var.h9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            hc2Var.y1(this, canvas, wu1Var.m9, wu1Var.l9, f2);
            canvas.restore();
        }
        hc2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0081, code lost:
    
        if (r13 != r0.h1) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x00a4, code lost:
    
        if (r13 != r0.E0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r13 != r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        if (r13 == r1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean T(Canvas canvas, View view, long j) {
        i91 i91Var;
        a aVar;
        z77 z77Var;
        boolean z;
        boolean z2;
        xq1 xq1Var;
        z77 z77Var2;
        s sVar;
        a aVar2;
        a aVar3;
        wu1 wu1Var = this.s0;
        boolean z3 = false;
        if ((wu1Var.i9 == null && ((ArrayList) wu1Var.va.b).size() <= 0) || (view != wu1Var.C1 && view != wu1Var.q3 && view != wu1Var.r3 && view != wu1Var.S9 && view != wu1Var.Ga && view != wu1Var.x2 && view != null && view != wu1Var.R3 && view != wu1Var.S3)) {
            if ((view != wu1Var.R3 || !PhotoViewer.q0().W0()) && (!wu1Var.Ba || view != wu1Var.E0)) {
                if (wu1Var.Ta) {
                    aVar3 = ((e) wu1Var).actionBar;
                }
                if (view != wu1Var.u3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (i91Var = wu1Var.R2) != null && i91Var.a() && wu1Var.R2.getTag() != null) {
                            aVar = ((e) wu1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        z77Var = MediaController.x().y0;
                        if (z77Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == wu1Var.Q8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) wu1Var).actionBar;
                    } else {
                        if (view != wu1Var.E0) {
                            if (view != wu1Var.Y) {
                            }
                        }
                        z77Var = MediaController.x().y0;
                        if (z77Var == null && z77Var.T == 0) {
                            z = z77Var.u4();
                            if (z || z77.Z4(z77Var.k)) {
                                z2 = true;
                                if (view == wu1Var.Q8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-wu1Var.wa) - (wu1Var.Da != 0.0f ? (wu1Var.E0.getMeasuredHeight() - wu1Var.wa) * wu1Var.Da : 0.0f));
                                    if (z77Var != null && z77Var.D == 5) {
                                        if (ave.e3 != null && wu1Var.S8.d) {
                                            int g3 = pm.g3(wu1Var.p8(), oia.B0);
                                            int x = ((int) view.getX()) - pm.M(3.0f);
                                            int y = ((int) view.getY()) - pm.M(2.0f);
                                            canvas.save();
                                            canvas.scale(wu1Var.Q8.getScaleX(), wu1Var.Q8.getScaleY(), view.getX(), view.getY());
                                            ave.e3.setAlpha(ws7.d4);
                                            TLRPC.Document I0 = z77Var.I0();
                                            st9 W1 = I0 != null ? z77Var.W1(rt9.a(I0.id)) : null;
                                            if (W1 != null) {
                                                ts9 ts9Var = wu1Var.T8;
                                                if (ts9Var == null) {
                                                    ts9Var = new ts9();
                                                    wu1Var.T8 = ts9Var;
                                                }
                                                ts9Var.f(W1, Math.max(0L, MediaController.x().A(z77Var)));
                                                ave.e3.a(canvas, wu1Var.T8.d(view.getX(), view.getY(), g3, pm.M(1.0f)));
                                            } else {
                                                ave.e3.setBounds(x, y, pm.M(6.0f) + x + g3, pm.M(6.0f) + g3 + y);
                                                ave.e3.draw(canvas);
                                            }
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-pm.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == wu1Var.Y && (sVar = wu1Var.u3) != null && sVar.getVisibility() == 0) {
                                    super.drawChild(canvas, wu1Var.u3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == wu1Var.E0 && z77Var.D != 5 && (xq1Var = wu1Var.Q8) != null && xq1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-wu1Var.wa) - (wu1Var.Da != 0.0f ? (wu1Var.E0.getMeasuredHeight() - wu1Var.wa) * wu1Var.Da : 0.0f)) + wu1Var.xa);
                                    super.drawChild(canvas, wu1Var.Q8, j);
                                    if (wu1Var.R8 != null) {
                                        canvas.save();
                                        canvas.translate(wu1Var.R8.getX(), wu1Var.E0.getY() + wu1Var.R8.getTop());
                                        hc2 hc2Var = wu1Var.R8;
                                        if (z) {
                                            hc2Var.v1(canvas);
                                            invalidate();
                                            wu1Var.R8.invalidate();
                                        } else {
                                            hc2Var.l1(canvas);
                                            hc2 hc2Var2 = wu1Var.R8;
                                            if (!hc2Var2.oa && ((z77Var2 = hc2Var2.W5) == null || z77Var2.D != 27)) {
                                                hc2Var2.D1(hc2Var2.getAlpha(), canvas, true);
                                            }
                                        }
                                        canvas.restore();
                                    }
                                    canvas.restore();
                                }
                            }
                        } else {
                            z = false;
                        }
                        z2 = false;
                        if (view == wu1Var.Q8) {
                        }
                    }
                }
            }
            return true;
        }
        return z3;
    }

    public final boolean U(View view) {
        if (view == this.P) {
            return true;
        }
        wu1 wu1Var = this.s0;
        return view == wu1Var.R2 || view == wu1Var.J1 || view == wu1Var.S9 || view == wu1Var.d0 || view == wu1Var.d4 || view == wu1Var.r0 || (view instanceof yoa);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        wu1 wu1Var = this.s0;
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var == null || view != xr1Var.q0) {
            super.addView(view, i, layoutParams);
        } else {
            kz1 kz1Var = wu1Var.d0;
            int indexOfChild = kz1Var != null ? indexOfChild(kz1Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        xr1 xr1Var2 = wu1Var.e0;
        if (xr1Var2 != null && view == xr1Var2.q0) {
            oq0 oq0Var = (oq0) view;
            oq0Var.setBackgroundDrawable(wu1Var.P.c(oq0Var.c, wu1Var.I, false));
        }
        xr1 xr1Var3 = wu1Var.e0;
        if (xr1Var3 == null || view != (lVar = xr1Var3.G2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(wu1Var.P);
    }

    /* JADX WARN: Code restructure failed: missing block: B:295:0x06bb, code lost:
    
        if (r0.getTransitionParams().x0 != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0700, code lost:
    
        if ((r5 & 1) != 0) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x06c8, code lost:
    
        if (r7.c != 0) goto L248;
     */
    /* JADX WARN: Removed duplicated region for block: B:243:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x070b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x081b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0a5a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        float f;
        float f2;
        Canvas canvas3;
        st1 st1Var;
        float f3;
        float f4;
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        float f5;
        int i2;
        wl1 wl1Var;
        u77 u77Var;
        hc2 hc2Var;
        r77 r77Var;
        u77 u77Var2;
        int i3;
        View view;
        int i4;
        ArrayList arrayList5;
        hc2 hc2Var2;
        ArrayList arrayList6;
        kz kzVar;
        Integer num;
        float f6;
        float f7;
        boolean z;
        qr1 qr1Var;
        float f8;
        float f9;
        xr1 xr1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        View view2;
        float f14;
        float f15;
        float f16;
        r77 r77Var2;
        Integer num2;
        float f17;
        float f18;
        st1 st1Var2;
        q99 q99Var;
        wl1 wl1Var2;
        float f19;
        float f20;
        float f21;
        View view3;
        Canvas canvas5;
        float f22;
        float f23;
        float f24;
        float f25;
        sx1 sx1Var;
        hc2 hc2Var3;
        boolean z2;
        a aVar6;
        float f26;
        float f27;
        a aVar7;
        int i5;
        a aVar8;
        a aVar9;
        boolean z3;
        a aVar10;
        lr1 lr1Var;
        st1 st1Var3 = this;
        wu1 wu1Var = st1Var3.s0;
        kz kzVar2 = wu1Var.w;
        ArrayList arrayList7 = wu1Var.K6;
        wu1Var.e0.C3();
        wu1Var.jd();
        if (wu1Var.ab || ((lr1Var = wu1Var.F0) != null && lr1Var.k())) {
            wu1Var.ab = false;
            wu1Var.xd();
        }
        wu1Var.Qd(false, false);
        wu1Var.zd();
        wj5 wj5Var = wu1Var.z2;
        if (wj5Var != null && wj5Var.c0) {
            wj5Var.B();
        }
        wj5 wj5Var2 = wu1Var.B2;
        if (wj5Var2 != null && wj5Var2.c0) {
            wj5Var2.B();
        }
        float f28 = 0.2f;
        float f29 = 2.0f;
        if (wu1Var.Ta) {
            aVar10 = ((e) wu1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), st1Var3.getMeasuredWidth(), st1Var3.getMeasuredHeight(), (int) (wu1Var.Ua * 255.0f), 31);
            float f30 = (wu1Var.Ua * 0.2f) + 0.8f;
            canvas2.scale(f30, f30, st1Var3.getMeasuredWidth() / 2.0f, st1Var3.getMeasuredHeight() / 2.0f);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        int i6 = i;
        super.dispatchDraw(canvas);
        int size = arrayList7.size();
        int i7 = 0;
        while (true) {
            f = 1.0f;
            f2 = 0.0f;
            if (i7 >= size) {
                break;
            }
            hc2 hc2Var4 = (hc2) arrayList7.get(i7);
            v77 v77Var = hc2Var4.getMessageObject().N1;
            if (v77Var != null) {
                canvas2.save();
                aVar7 = ((e) wu1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) wu1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) wu1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    gs1 gs1Var = wu1Var.H1;
                    int currentHeight = measuredHeight + (gs1Var != null ? gs1Var.getCurrentHeight() : 0);
                    vr1 vr1Var = wu1Var.I1;
                    int currentHeight2 = currentHeight + (vr1Var != null ? vr1Var.getCurrentHeight() : 0);
                    z3 = ((e) wu1Var).inPreviewMode;
                    i5 = currentHeight2 + (z3 ? pm.m : 0);
                } else {
                    i5 = 0;
                }
                f26 = f29;
                f27 = f28;
                canvas2.clipRect(0.0f, i5 + wu1Var.Z9, st1Var3.getWidth(), st1Var3.getHeight());
                ImageReceiver photoImage = hc2Var4.getPhotoImage();
                hc2Var4.getLocationInWindow(pm.R);
                int topViewEnterProgress = (int) ((wu1Var.e0.getTopViewEnterProgress() * pm.M(48.0f)) + ((int) dd8.u(1.0f, v77Var.g, hc2Var4.getTranslationY(), r9[1])));
                boolean z4 = v77Var.h;
                float f31 = v77Var.e;
                float f32 = v77Var.b;
                float f33 = topViewEnterProgress;
                if (z4) {
                    canvas2.translate(f31, pm.V1(f32, f33, v77Var.g));
                } else {
                    canvas2.translate(f31, pm.V1(f32, photoImage.r() + f33, v77Var.g));
                }
                float f34 = v77Var.d;
                canvas2.scale(f34, f34);
                if (!v77Var.h) {
                    canvas2.translate(-photoImage.q(), -photoImage.r());
                }
                hc2Var4.setTimeAlpha(v77Var.f);
                hc2Var4.draw(canvas2);
                canvas2.restore();
            } else {
                f26 = f29;
                f27 = f28;
            }
            i7++;
            f29 = f26;
            f28 = f27;
        }
        float f35 = f29;
        float f36 = f28;
        if (wu1Var.l9 == null || wu1Var.i9 == null) {
            if (wu1Var.c9 != null) {
                wu1Var.d9.reset();
                float measuredWidth = st1Var3.getMeasuredWidth() / wu1Var.a9.getWidth();
                wu1Var.d9.postScale(measuredWidth, measuredWidth);
                wu1Var.b9.setLocalMatrix(wu1Var.d9);
                wu1Var.c9.setAlpha((int) (wu1Var.k9 * 255.0f));
                if (wu1Var.c9.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, st1Var3.getMeasuredWidth(), st1Var3.getMeasuredHeight(), wu1Var.c9);
                }
            } else {
                wu1Var.e9.setAlpha((int) (wu1Var.g9 * 255.0f * (wu1Var.i9 != null ? wu1Var.j9 : 1.0f)));
                if (wu1Var.e9.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, st1Var3.getMeasuredWidth(), st1Var3.getMeasuredHeight(), wu1Var.e9);
                }
            }
        }
        if (wu1Var.l9 != null && wu1Var.n9) {
            st1Var3.invalidate();
        }
        View view4 = wu1Var.i9;
        if (view4 != null) {
            if (view4 == wu1Var.C1) {
                float f37 = wu1Var.j9;
                if (f37 < 1.0f) {
                    wu1Var.e9.setAlpha((int) ((1.0f - f37) * wu1Var.g9 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, st1Var3.getMeasuredWidth(), st1Var3.getMeasuredHeight(), wu1Var.e9);
                } else {
                    canvas3 = canvas;
                }
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (wu1Var.j9 < 1.0f) {
                    canvas3 = canvas;
                    canvas3.saveLayerAlpha(wu1Var.i9.getLeft(), wu1Var.i9.getTop(), wu1Var.i9.getRight(), wu1Var.i9.getBottom(), (int) (wu1Var.j9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                }
                canvas3.translate(wu1Var.i9.getLeft(), wu1Var.i9.getTop());
                View view5 = wu1Var.i9;
                aVar6 = ((e) wu1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(wu1Var.i9.getX() - wu1Var.i9.getLeft(), 0.0f);
                    float measuredWidth2 = wu1Var.i9.getMeasuredWidth() / f35;
                    float measuredHeight2 = wu1Var.i9.getMeasuredHeight() / f35;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, wu1Var.f9);
                }
                wu1Var.i9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f38 = wu1Var.j9;
                if (f38 < 1.0f) {
                    wu1Var.e9.setAlpha((int) ((1.0f - f38) * wu1Var.g9 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, st1Var3.getMeasuredWidth(), st1Var3.getMeasuredHeight(), wu1Var.e9);
                }
            } else {
                canvas3 = canvas;
                float y = ((wu1Var.E0.getY() + wu1Var.Y9) - wu1Var.aa) - pm.M(4.0f);
                View view6 = wu1Var.i9;
                u77 currentMessagesGroup = view6 instanceof hc2 ? ((hc2) view6).getCurrentMessagesGroup() : null;
                int childCount = wu1Var.E0.getChildCount();
                int i8 = 0;
                boolean z5 = false;
                while (true) {
                    arrayList = st1Var3.f0;
                    f4 = 20.0f;
                    arrayList2 = st1Var3.e0;
                    arrayList3 = st1Var3.d0;
                    f3 = f2;
                    arrayList4 = st1Var3.g0;
                    if (i8 >= childCount) {
                        break;
                    }
                    View childAt = wu1Var.E0.getChildAt(i8);
                    if (childAt instanceof hc2) {
                        hc2Var = (hc2) childAt;
                        u77Var = hc2Var.getCurrentMessagesGroup();
                        r77Var = hc2Var.getCurrentPosition();
                        wl1Var = null;
                    } else {
                        wl1Var = childAt instanceof wl1 ? (wl1) childAt : null;
                        u77Var = null;
                        hc2Var = null;
                        r77Var = null;
                    }
                    float f39 = y;
                    if ((childAt == wu1Var.i9 || (currentMessagesGroup != null && currentMessagesGroup == u77Var)) && childAt.getAlpha() != f3) {
                        if (z5 || hc2Var == null || currentMessagesGroup == null) {
                            u77Var2 = currentMessagesGroup;
                            i3 = childCount;
                            view = childAt;
                            i4 = i8;
                            arrayList5 = arrayList;
                            hc2Var2 = hc2Var;
                            arrayList6 = arrayList4;
                            kzVar = kzVar2;
                            num = null;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            t77 t77Var = currentMessagesGroup.m;
                            u77Var2 = currentMessagesGroup;
                            hc2 hc2Var5 = t77Var.m;
                            i3 = childCount;
                            if (hc2Var5 != null) {
                                float a2 = hc2Var5.a2(true);
                                float f40 = t77Var.a + a2 + t77Var.e;
                                float f41 = t77Var.b + t77Var.f;
                                float f42 = t77Var.c + a2 + t77Var.g;
                                float f43 = f41;
                                float f44 = t77Var.d + t77Var.h;
                                if (!t77Var.j) {
                                    f43 = t77Var.m.getTranslationY() + f43;
                                    f44 = t77Var.m.getTranslationY() + f44;
                                }
                                float M = f43 < (wu1Var.Y9 - ((float) wu1Var.aa)) - ((float) pm.M(20.0f)) ? (wu1Var.Y9 - wu1Var.aa) - pm.M(20.0f) : f43;
                                view = childAt;
                                float M2 = f44 > ((float) (pm.M(20.0f) + wu1Var.E0.getMeasuredHeight())) ? pm.M(20.0f) + wu1Var.E0.getMeasuredHeight() : f44;
                                i4 = i8;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= size2) {
                                        hc2Var3 = hc2Var;
                                        z2 = true;
                                        break;
                                    }
                                    int i10 = size2;
                                    z77 z77Var = (z77) arrayList8.get(i9);
                                    ArrayList arrayList9 = arrayList8;
                                    int i11 = i9;
                                    if (wu1Var.t6[z77.E0(z77Var.k) == wu1Var.q6 ? (char) 0 : (char) 1].indexOfKey(z77Var.j1()) < 0) {
                                        hc2Var3 = hc2Var;
                                        z2 = false;
                                        break;
                                    } else {
                                        i9 = i11 + 1;
                                        arrayList8 = arrayList9;
                                        size2 = i10;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - kzVar2.e()) - wu1Var.Jd) - pm.M(9.0f);
                                qr1 qr1Var2 = wu1Var.b2;
                                float d = measuredHeight3 - (qr1Var2 != null ? qr1Var2.d() : f3);
                                qr1 qr1Var3 = wu1Var.b2;
                                canvas3.clipRect(f3, f39 + (qr1Var3 != null ? qr1Var3.e() : f3), getMeasuredWidth(), d);
                                canvas3.translate(f3, wu1Var.E0.getY());
                                boolean z6 = t77Var.k;
                                boolean z7 = t77Var.l;
                                arrayList6 = arrayList4;
                                kzVar = kzVar2;
                                hc2Var2 = hc2Var3;
                                num = null;
                                f6 = 1.0f;
                                t77Var.m.L0(canvas, (int) f40, (int) M, (int) f42, (int) M2, z6, z7, z2, 0);
                                canvas.restore();
                                z = true;
                                if (hc2Var2 != null && hc2Var2.getPhotoImage().E()) {
                                    invalidate();
                                }
                                float left = wu1Var.E0.getLeft();
                                float right = wu1Var.E0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - kzVar.e()) - wu1Var.Jd) - wu1Var.C7(v7f.c)) - pm.M(f7);
                                qr1Var = wu1Var.b2;
                                if (qr1Var == null) {
                                    float max = Math.max(0.0f, qr1Var.e());
                                    f9 = Math.max(0.0f, wu1Var.b2.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                xr1Var = wu1Var.e0;
                                if (xr1Var != null && (sx1Var = xr1Var.q0) != null) {
                                    f9 = Math.max(f9, !sx1Var.f ? 0.0f : Math.max(0.0f, sx1Var.getMeasuredHeight() - (sx1Var.c.getTranslationY() + sx1Var.e)));
                                }
                                float f45 = f39 + f8;
                                float f46 = measuredHeight4 - f9;
                                if (hc2Var2 != null || !hc2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + wu1Var.E0.getLeft());
                                    f45 = Math.max(f45, view.getY() + wu1Var.E0.getY());
                                    right = Math.min(right, view.getX() + wu1Var.E0.getLeft() + view.getMeasuredWidth());
                                    f46 = Math.min(f46, view.getY() + wu1Var.E0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f46;
                                f11 = f45;
                                float f47 = right;
                                float max2 = Math.max(left, wu1Var.x7());
                                if (f11 >= f10) {
                                    float alpha = view.getAlpha();
                                    if (hc2Var2 != null && u77Var2 == null && wu1.c8(hc2Var2)) {
                                        alpha *= Utilities.l(wu1Var.k9);
                                    }
                                    if (alpha != f6) {
                                        int i12 = (int) (alpha * 255.0f);
                                        canvas4 = canvas;
                                        canvas4.saveLayerAlpha(max2, f11, f47, f10, i12, 31);
                                        f25 = f11;
                                        f13 = f10;
                                        f15 = max2;
                                        f16 = f47;
                                    } else {
                                        canvas4 = canvas;
                                        f25 = f11;
                                        f13 = f10;
                                        f15 = max2;
                                        f16 = f47;
                                        canvas4.save();
                                    }
                                    if (hc2Var2 != null) {
                                        hc2Var2.setInvalidatesParent(true);
                                        hc2Var2.setScrimReaction(wu1Var.l9);
                                    } else if (wl1Var != null) {
                                        wl1Var.setInvalidatesParent(true);
                                        wl1Var.setScrimReaction(wu1Var.l9);
                                    }
                                    canvas4.clipRect(f15, f25, f16, f13);
                                    canvas4.translate(view.getX() + wu1Var.E0.getLeft(), view.getY() + wu1Var.E0.getY());
                                    if (hc2Var2 != null && u77Var2 == null && hc2Var2.M0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, hc2Var2.getPaddingTop());
                                        hc2Var2.N0(canvas4, true, false);
                                        canvas4.restore();
                                    }
                                    if (hc2Var2 != null && u77Var2 == null) {
                                        hc2Var2.d1(canvas4, wu1Var.k9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (hc2Var2 == null || !hc2Var2.v2()) {
                                        f12 = f25;
                                        f14 = 0.0f;
                                    } else {
                                        canvas4.save();
                                        f12 = f25;
                                        f14 = 0.0f;
                                        canvas4.translate(0.0f, hc2Var2.getPaddingTop());
                                        hc2Var2.k1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (wl1Var != null) {
                                        wl1Var.F(canvas4);
                                    }
                                    canvas4.restore();
                                    if (hc2Var2 != null) {
                                        hc2Var2.setInvalidatesParent(false);
                                        hc2Var2.setScrimReaction(num);
                                    } else if (wl1Var != null) {
                                        wl1Var.setInvalidatesParent(false);
                                        wl1Var.setScrimReaction(num);
                                    }
                                } else {
                                    canvas4 = canvas;
                                    f12 = f11;
                                    f13 = f10;
                                    view2 = view;
                                    f14 = 0.0f;
                                    f15 = max2;
                                    f16 = f47;
                                }
                                r77Var2 = r77Var;
                                if (r77Var2 != null) {
                                    if (hc2Var2 != null) {
                                    }
                                    num2 = wu1Var.l9;
                                    if (num2 == null && hc2Var2 != null && u77Var2 == null) {
                                        if (wu1Var.c9 != null) {
                                            wu1Var.d9.reset();
                                            float measuredWidth3 = getMeasuredWidth() / wu1Var.a9.getWidth();
                                            wu1Var.d9.postScale(measuredWidth3, measuredWidth3);
                                            wu1Var.b9.setLocalMatrix(wu1Var.d9);
                                            wu1Var.c9.setAlpha((int) (wu1Var.k9 * 255.0f));
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), wu1Var.c9);
                                        } else {
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            wu1Var.e9.setAlpha((int) (wu1Var.g9 * 255.0f * wu1Var.j9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), wu1Var.e9);
                                        }
                                        if (f11 < f10) {
                                            float f48 = (wu1Var.g9 * wu1Var.j9) / f36;
                                            float alpha2 = view3.getAlpha() * wu1Var.j9;
                                            if (alpha2 < f6) {
                                                int i13 = (int) (alpha2 * 255.0f);
                                                f22 = f14;
                                                canvas5 = canvas;
                                                f23 = f13;
                                                float f49 = f12;
                                                canvas5.saveLayerAlpha(f21, f49, f20, f23, i13, 31);
                                                f24 = f49;
                                            } else {
                                                canvas5 = canvas;
                                                f22 = f14;
                                                f23 = f13;
                                                f24 = f12;
                                                canvas5.save();
                                            }
                                            canvas5.clipRect(f21, f24, f20, f23);
                                            canvas5.translate(view3.getX() + wu1Var.E0.getLeft(), view3.getY() + wu1Var.E0.getY() + view3.getPaddingTop());
                                            hc2Var2.x1(canvas5, wu1Var.l9, f48, wu1Var.h9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + wu1Var.E0.getLeft(), view3.getY() + wu1Var.E0.getY() + view3.getPaddingTop());
                                            f17 = f22;
                                            f18 = f39;
                                            hc2Var2.y1(this, canvas5, wu1Var.m9, wu1Var.l9, f48);
                                            canvas.restore();
                                        } else {
                                            f17 = f14;
                                            f18 = f39;
                                        }
                                    } else {
                                        float f50 = f16;
                                        float f51 = f15;
                                        View view7 = view2;
                                        f17 = f14;
                                        float f52 = f13;
                                        float f53 = f12;
                                        f18 = f39;
                                        if (num2 != null && wl1Var != null) {
                                            q99 q99Var2 = wl1Var.d0;
                                            if (wu1Var.c9 == null) {
                                                wu1Var.d9.reset();
                                                float measuredWidth4 = getMeasuredWidth() / wu1Var.a9.getWidth();
                                                wu1Var.d9.postScale(measuredWidth4, measuredWidth4);
                                                wu1Var.b9.setLocalMatrix(wu1Var.d9);
                                                wu1Var.c9.setAlpha((int) (wu1Var.k9 * 255.0f));
                                                st1Var2 = this;
                                                wl1Var2 = wl1Var;
                                                q99Var = q99Var2;
                                                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), wu1Var.c9);
                                            } else {
                                                st1Var2 = this;
                                                q99Var = q99Var2;
                                                wl1Var2 = wl1Var;
                                                wu1Var.e9.setAlpha((int) (wu1Var.g9 * 255.0f * wu1Var.j9));
                                                canvas.drawRect(0.0f, 0.0f, st1Var2.getMeasuredWidth(), st1Var2.getMeasuredHeight(), wu1Var.e9);
                                            }
                                            if (f11 < f10) {
                                                float f54 = (wu1Var.g9 * wu1Var.j9) / f36;
                                                float alpha3 = view7.getAlpha() * wu1Var.j9;
                                                if (alpha3 < f6) {
                                                    canvas.saveLayerAlpha(f51, f53, f50, f52, (int) (alpha3 * 255.0f), 31);
                                                    f52 = f52;
                                                    f19 = f53;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f19 = f53;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f51, f19, f50, f52);
                                                canvas3.translate(view7.getX() + wu1Var.E0.getLeft(), view7.getY() + wu1Var.E0.getY() + view7.getPaddingTop());
                                                Integer num3 = wu1Var.l9;
                                                boolean z8 = wu1Var.h9;
                                                q99Var.getClass();
                                                wl1 wl1Var3 = wl1Var2;
                                                wl1Var3.d0(f17, f17);
                                                q99 q99Var3 = q99Var;
                                                q99Var3.A = f54;
                                                q99Var3.B = z8;
                                                q99Var3.d(canvas3, wl1Var3.A0.c, num3);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + wu1Var.E0.getLeft(), view7.getY() + wu1Var.E0.getY() + view7.getPaddingTop());
                                                int i14 = wu1Var.m9;
                                                Integer num4 = wu1Var.l9;
                                                q99Var3.getClass();
                                                wl1Var3.d0(f17, f17);
                                                q99Var3.A = f54;
                                                q99Var3.f(st1Var2, canvas3, i14, num4);
                                                canvas3.restore();
                                            }
                                            canvas3 = canvas;
                                        }
                                    }
                                    st1Var2 = this;
                                    canvas3 = canvas;
                                } else if (!r77Var2.h) {
                                    if (r77Var2.a == 0) {
                                    }
                                    if (r77Var2 != null || (r77Var2.l & hc2Var2.y()) != 0) {
                                        arrayList5.add(hc2Var2);
                                    }
                                    if (r77Var2 != null) {
                                        int i15 = r77Var2.l;
                                        if ((i15 & 8) != 0) {
                                        }
                                        num2 = wu1Var.l9;
                                        if (num2 == null) {
                                        }
                                        float f502 = f16;
                                        float f512 = f15;
                                        View view72 = view2;
                                        f17 = f14;
                                        float f522 = f13;
                                        float f532 = f12;
                                        f18 = f39;
                                        if (num2 != null) {
                                            q99 q99Var22 = wl1Var.d0;
                                            if (wu1Var.c9 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                            canvas3 = canvas;
                                        }
                                        st1Var2 = this;
                                        canvas3 = canvas;
                                    }
                                    arrayList6.add(hc2Var2);
                                    num2 = wu1Var.l9;
                                    if (num2 == null) {
                                    }
                                    float f5022 = f16;
                                    float f5122 = f15;
                                    View view722 = view2;
                                    f17 = f14;
                                    float f5222 = f13;
                                    float f5322 = f12;
                                    f18 = f39;
                                    if (num2 != null) {
                                    }
                                    st1Var2 = this;
                                    canvas3 = canvas;
                                }
                                if (r77Var2 != null || r77Var2.h) {
                                    arrayList3.add(hc2Var2);
                                }
                                if (r77Var2 != null || (r77Var2.a == 0 && r77Var2.c == 0 && hc2Var2.u2())) {
                                    arrayList2.add(hc2Var2);
                                }
                                if (r77Var2 != null) {
                                }
                                arrayList5.add(hc2Var2);
                                if (r77Var2 != null) {
                                }
                                arrayList6.add(hc2Var2);
                                num2 = wu1Var.l9;
                                if (num2 == null) {
                                }
                                float f50222 = f16;
                                float f51222 = f15;
                                View view7222 = view2;
                                f17 = f14;
                                float f52222 = f13;
                                float f53222 = f12;
                                f18 = f39;
                                if (num2 != null) {
                                }
                                st1Var2 = this;
                                canvas3 = canvas;
                            } else {
                                view = childAt;
                                i4 = i8;
                                arrayList5 = arrayList;
                                hc2Var2 = hc2Var;
                                arrayList6 = arrayList4;
                                kzVar = kzVar2;
                                num = null;
                                f6 = 1.0f;
                            }
                        }
                        z = z5;
                        if (hc2Var2 != null) {
                            invalidate();
                        }
                        float left2 = wu1Var.E0.getLeft();
                        float right2 = wu1Var.E0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - kzVar.e()) - wu1Var.Jd) - wu1Var.C7(v7f.c)) - pm.M(f7);
                        qr1Var = wu1Var.b2;
                        if (qr1Var == null) {
                        }
                        xr1Var = wu1Var.e0;
                        if (xr1Var != null) {
                            f9 = Math.max(f9, !sx1Var.f ? 0.0f : Math.max(0.0f, sx1Var.getMeasuredHeight() - (sx1Var.c.getTranslationY() + sx1Var.e)));
                        }
                        float f452 = f39 + f8;
                        float f462 = measuredHeight42 - f9;
                        if (hc2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + wu1Var.E0.getLeft());
                        f452 = Math.max(f452, view.getY() + wu1Var.E0.getY());
                        right2 = Math.min(right2, view.getX() + wu1Var.E0.getLeft() + view.getMeasuredWidth());
                        f462 = Math.min(f462, view.getY() + wu1Var.E0.getY() + view.getMeasuredHeight());
                        f10 = f462;
                        f11 = f452;
                        float f472 = right2;
                        float max22 = Math.max(left2, wu1Var.x7());
                        if (f11 >= f10) {
                        }
                        r77Var2 = r77Var;
                        if (r77Var2 != null) {
                        }
                        if (r77Var2 != null) {
                        }
                        arrayList3.add(hc2Var2);
                        if (r77Var2 != null) {
                        }
                        arrayList2.add(hc2Var2);
                        if (r77Var2 != null) {
                        }
                        arrayList5.add(hc2Var2);
                        if (r77Var2 != null) {
                        }
                        arrayList6.add(hc2Var2);
                        num2 = wu1Var.l9;
                        if (num2 == null) {
                        }
                        float f502222 = f16;
                        float f512222 = f15;
                        View view72222 = view2;
                        f17 = f14;
                        float f522222 = f13;
                        float f532222 = f12;
                        f18 = f39;
                        if (num2 != null) {
                        }
                        st1Var2 = this;
                        canvas3 = canvas;
                    } else {
                        f6 = 1.0f;
                        u77Var2 = currentMessagesGroup;
                        i3 = childCount;
                        i4 = i8;
                        z = z5;
                        kzVar = kzVar2;
                        f17 = f3;
                        f18 = f39;
                        st1Var2 = this;
                    }
                    i8 = i4 + 1;
                    y = f18;
                    st1Var3 = st1Var2;
                    kzVar2 = kzVar;
                    f = f6;
                    currentMessagesGroup = u77Var2;
                    childCount = i3;
                    f2 = f17;
                    z5 = z;
                }
                st1Var = st1Var3;
                u77 u77Var3 = currentMessagesGroup;
                f5 = f;
                float f55 = y;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i16 = 0; i16 < size3; i16++) {
                        st1Var.S(canvas3, f55, (hc2) arrayList3.get(i16), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i17 = i2; i17 < size4; i17++) {
                        st1Var.S(canvas3, f55, (hc2) arrayList2.get(i17), 1);
                    }
                    arrayList2.clear();
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i18 = i2; i18 < size5; i18++) {
                        hc2 hc2Var6 = (hc2) arrayList.get(i18);
                        if (hc2Var6.getCurrentPosition() != null || hc2Var6.getTransitionParams().x0) {
                            st1Var.S(canvas3, f55, hc2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i19 = i2; i19 < size6; i19++) {
                        hc2 hc2Var7 = (hc2) arrayList4.get(i19);
                        if (hc2Var7.getCurrentPosition() != null || hc2Var7.getTransitionParams().x0) {
                            st1Var.S(canvas3, f55, hc2Var7, 3);
                        }
                    }
                }
                if (wu1Var.l9 != null && u77Var3 != null) {
                    if (wu1Var.c9 != null) {
                        wu1Var.d9.reset();
                        float measuredWidth5 = st1Var.getMeasuredWidth() / wu1Var.a9.getWidth();
                        wu1Var.d9.postScale(measuredWidth5, measuredWidth5);
                        wu1Var.b9.setLocalMatrix(wu1Var.d9);
                        wu1Var.c9.setAlpha((int) (wu1Var.k9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, st1Var.getMeasuredWidth(), st1Var.getMeasuredHeight(), wu1Var.c9);
                        canvas3 = canvas;
                    } else {
                        wu1Var.e9.setAlpha((int) (wu1Var.g9 * 255.0f * wu1Var.j9));
                        canvas.drawRect(0.0f, 0.0f, st1Var.getMeasuredWidth(), st1Var.getMeasuredHeight(), wu1Var.e9);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i20 = i2; i20 < size7; i20++) {
                        hc2 hc2Var8 = (hc2) arrayList4.get(i20);
                        if (hc2Var8.getCurrentPosition() != null || hc2Var8.getTransitionParams().x0) {
                            st1Var.S(canvas3, f55, hc2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
                if (wu1Var.l9 == null) {
                    float f56 = wu1Var.j9;
                    if (f56 < f5) {
                        if (wu1Var.c9 != null) {
                            wu1Var.d9.reset();
                            float measuredWidth6 = st1Var.getMeasuredWidth() / wu1Var.a9.getWidth();
                            wu1Var.d9.postScale(measuredWidth6, measuredWidth6);
                            wu1Var.b9.setLocalMatrix(wu1Var.d9);
                            wu1Var.c9.setAlpha((int) (wu1Var.k9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, st1Var.getMeasuredWidth(), st1Var.getMeasuredHeight(), wu1Var.c9);
                            canvas3 = canvas;
                        } else {
                            wu1Var.e9.setAlpha((int) ((f5 - f56) * wu1Var.g9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, st1Var.getMeasuredWidth(), st1Var.getMeasuredHeight(), wu1Var.e9);
                            canvas3 = canvas;
                        }
                    }
                }
            }
            st1Var = st1Var3;
            f5 = 1.0f;
            f3 = 0.0f;
            f4 = 20.0f;
            if (wu1Var.l9 == null) {
            }
        } else {
            canvas3 = canvas;
            st1Var = st1Var3;
            f3 = 0.0f;
            f4 = 20.0f;
        }
        if (wu1Var.i9 != null || ((ArrayList) wu1Var.va.b).size() > 0) {
            qr1 qr1Var4 = wu1Var.b2;
            if (qr1Var4 == null || qr1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, wu1Var.C1, SystemClock.uptimeMillis());
            }
            pr1 pr1Var = wu1Var.q3;
            if (pr1Var != null && pr1Var.getTag() != null) {
                super.drawChild(canvas3, wu1Var.q3, SystemClock.uptimeMillis());
            }
            or1 or1Var = wu1Var.r3;
            if (or1Var != null && or1Var.getTag() != null) {
                super.drawChild(canvas3, wu1Var.r3, SystemClock.uptimeMillis());
            }
            zl4 zl4Var = wu1Var.S9;
            if (zl4Var != null) {
                super.drawChild(canvas3, zl4Var, SystemClock.uptimeMillis());
            }
            e77 e77Var = wu1Var.Ga;
            if (e77Var != null) {
                super.drawChild(canvas3, e77Var, SystemClock.uptimeMillis());
            }
            wj5 wj5Var3 = wu1Var.x2;
            if (wj5Var3 != null) {
                super.drawChild(canvas3, wj5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = wu1Var.R3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, wu1Var.R3, SystemClock.uptimeMillis());
            }
            rs1 rs1Var = wu1Var.S3;
            if (rs1Var != null && rs1Var.getVisibility() == 0) {
                super.drawChild(canvas3, wu1Var.S3, SystemClock.uptimeMillis());
            }
            wj5 wj5Var4 = wu1Var.Q1;
            if (wj5Var4 != null && wj5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, wu1Var.Q1, SystemClock.uptimeMillis());
            }
            dt1 dt1Var = wu1Var.U1;
            if (dt1Var != null && dt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, wu1Var.U1, SystemClock.uptimeMillis());
            }
            wj5 wj5Var5 = wu1Var.S1;
            if (wj5Var5 != null && wj5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, wu1Var.S1, SystemClock.uptimeMillis());
            }
            xr1 xr1Var2 = wu1Var.e0;
            if (xr1Var2 != null && xr1Var2.P != null) {
                canvas3.save();
                canvas3.translate(wu1Var.e0.P.getX() + wu1Var.e0.getX(), wu1Var.e0.P.getY() + wu1Var.e0.getY());
                wu1Var.e0.P.draw(canvas3);
                canvas3.restore();
            }
        }
        if (wu1Var.Ya > 0 && st1Var.f < pm.M(f4)) {
            int themedColor = wu1Var.getThemedColor(ave.X5);
            Paint paint = st1Var.h0;
            if (paint == null) {
                paint = new Paint();
                st1Var.h0 = paint;
            }
            if (st1Var.i0 != themedColor) {
                st1Var.i0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, st1Var.getMeasuredHeight() - wu1Var.Ya, st1Var.getMeasuredWidth(), st1Var.getMeasuredHeight(), st1Var.h0);
            canvas3 = canvas6;
        }
        md2 md2Var = wu1Var.ya;
        if (md2Var != null && md2Var.W > f3 && !md2Var.V) {
            int inputBubbleTop = (int) wu1Var.Y.getInputBubbleTop();
            int inputBubbleBottom = (int) wu1Var.Y.getInputBubbleBottom();
            wu1 wu1Var2 = wu1Var.Ca;
            int i21 = inputBubbleTop - ((int) ((wu1Var2 == null ? f3 : wu1Var2.xa) * wu1Var.Da));
            md2 md2Var2 = wu1Var.ya;
            st1Var.getMeasuredWidth();
            md2Var2.b(canvas3, i21, inputBubbleBottom);
        }
        if (wu1Var.Ca != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, st1Var.getMeasuredWidth(), st1Var.getMeasuredHeight(), (int) (wu1Var.Da * 255.0f), 31);
            canvas3 = canvas;
            wu1Var.Ca.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        wu1Var.gb.e(canvas3);
        if (i6 >= 0) {
            canvas3.restore();
        }
        if (wu1Var.Ta) {
            canvas3.save();
            aVar = ((e) wu1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) wu1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) wu1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) wu1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (wu1Var.Ua * 255.0f), 31);
            aVar5 = ((e) wu1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        wu1 wu1Var = this.s0;
        if (wu1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            wu1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        qs1 qs1Var;
        wu1 wu1Var = this.s0;
        tz1 tz1Var = wu1Var.g4;
        if (tz1Var != null) {
            tz1Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (qs1Var = wu1Var.ob) == null || !qs1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        qs1Var.a(true);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if (r4 == r6.getBackButton()) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0242  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y;
        boolean z;
        es1 es1Var;
        fo5 fo5Var;
        fo5 fo5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        wu1 wu1Var = this.s0;
        tz1 tz1Var = wu1Var.g4;
        if (tz1Var != null) {
            tz1Var.f();
        }
        if (pm.E || wu1Var.isInBubbleMode()) {
            w34 emojiView = wu1Var.e0.getEmojiView();
            xr1 xr1Var = wu1Var.e0;
            y = emojiView != null ? xr1Var.getEmojiView().getY() : xr1Var.getY();
        } else {
            y = wu1Var.e0.getY();
        }
        View view = wu1Var.i9;
        if (view != null) {
            aVar = ((e) wu1Var).actionBar;
        }
        xr1 xr1Var2 = wu1Var.e0;
        if (xr1Var2 == null || !xr1Var2.r4 || motionEvent.getY() >= y) {
            wu1Var.P9 = motionEvent.getY();
            lte m = wu1Var.D9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!wu1Var.D9.w() || !wu1Var.D9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                tr1 tr1Var = wu1Var.J1;
                if (tr1Var != null) {
                    if (wu1Var.N3 != null) {
                        z = tr1Var.z(motionEvent);
                        if (wu1Var.J1.L) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !wu1Var.D9.w() || (motionEvent.getY() >= wu1Var.E0.getTop() && motionEvent.getY() <= wu1Var.E0.getBottom())) {
                            es1Var = wu1Var.fb;
                            if (!es1Var.n) {
                                return es1Var.h(motionEvent);
                            }
                            gk4 gk4Var = gk4.h;
                            if (gk4Var == null || !gk4Var.b) {
                                if (wu1Var.isInPreviewMode() && wu1Var.sa) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (wu1Var.C1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                f17 f17Var = wu1Var.C1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (f17Var != null) {
                                                    ((av1) f17Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = pm.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], pm.M(56.0f) + i4, pm.M(61.0f) + (iArr2[1] - iArr[1]));
                                                    if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                        z2 = true;
                                                        break;
                                                    }
                                                }
                                                i2++;
                                                i = 2;
                                            }
                                        }
                                        z2 = false;
                                        fr1 fr1Var = wu1Var.t1;
                                        if (fr1Var != null) {
                                            fr1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = pm.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], wu1Var.t1.getMeasuredWidth() + i5, wu1Var.t1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.m0 = motionEvent.getX();
                                                    this.n0 = motionEvent.getY();
                                                    this.o0 = SystemClock.elapsedRealtime();
                                                    this.p0 = z3;
                                                    fr1 fr1Var2 = wu1Var.t1;
                                                    if (fr1Var2 != null) {
                                                        fr1Var2.l0.c(z3);
                                                    }
                                                    z = true;
                                                } else {
                                                    this.o0 = -1L;
                                                }
                                            }
                                        }
                                        z3 = false;
                                        if (z2) {
                                        }
                                    } else if (motionEvent.getAction() == 1) {
                                        fr1 fr1Var3 = wu1Var.t1;
                                        if (fr1Var3 != null) {
                                            fr1Var3.l0.c(false);
                                        }
                                        if (this.p0 || (n3i.a(this.m0, this.n0, motionEvent.getX(), motionEvent.getY()) < pm.M(6.0f) && SystemClock.elapsedRealtime() - this.o0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.p0) {
                                                fo5Var2 = ((e) wu1Var).parentLayout;
                                                wu1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) fo5Var2).S(ProfileActivity.m3(wu1Var.q6));
                                            } else {
                                                fo5Var = ((e) wu1Var).parentLayout;
                                                ((ActionBarLayout) fo5Var).p();
                                            }
                                            motionEvent.setAction(3);
                                        }
                                        this.o0 = -1L;
                                    } else if (motionEvent.getAction() == 3) {
                                        this.o0 = -1L;
                                    }
                                }
                                if (super.dispatchTouchEvent(motionEvent) || z) {
                                }
                            } else {
                                pd0 pd0Var = (pd0) gk4.u().e;
                                if (pd0Var != null) {
                                    pd0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (wu1Var.D9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = tr1Var.e;
                        if (tr1Var.L) {
                            tr1Var.M = true;
                            tr1Var.L = false;
                            tr1Var.D(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                tr1Var.D(view2, tr1Var.H ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            tr1Var.d = 0;
                            tr1Var.c = 1.0f;
                            krf krfVar = tr1Var.Q;
                            if (krfVar != null) {
                                krfVar.g(1.0f, 0, tr1Var.b);
                            }
                            tr1Var.v(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                es1Var = wu1Var.fb;
                if (!es1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wu1 wu1Var = this.s0;
        b7f b7fVar = wu1Var.r0;
        float progress = (view == b7fVar || (view != null && (view == this.P || view == this.Q)) || view == wu1Var.d0 || (view instanceof yoa) || b7fVar == null) ? 0.0f : b7fVar.getProgress() * wu1Var.r0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public wu1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(ave.oa);
        ColorDrawable colorDrawable = this.q0;
        if (colorDrawable != null && this.r0 == themedColor) {
            return colorDrawable;
        }
        ColorDrawable colorDrawable2 = new ColorDrawable(themedColor);
        this.q0 = colorDrawable2;
        this.r0 = themedColor;
        return colorDrawable2;
    }

    @Override // cqa
    public int getKeyboardHeight() {
        if (this.s0.yb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // cqa
    public Drawable getNewDrawable() {
        if (oia.B0) {
            return getCompactBackground();
        }
        Drawable m = this.s0.Na.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // cqa
    public boolean getNewDrawableMotion() {
        ibd ibdVar = this.s0.Na.g;
        if (ibdVar == null) {
            return super.getNewDrawableMotion();
        }
        jbd jbdVar = ibdVar.settings;
        return jbdVar != null && jbdVar.motion;
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        fo5 fo5Var;
        fo5 fo5Var2;
        fo5 fo5Var3;
        jr1 jr1Var;
        super.onAttachedToWindow();
        wu1 wu1Var = this.s0;
        if (wu1Var.yb) {
            this.L.b = wu1Var.q1;
        } else {
            fo5Var = ((e) wu1Var).parentLayout;
            if (fo5Var != null) {
                fo5Var2 = ((e) wu1Var).parentLayout;
                if (((ActionBarLayout) fo5Var2).b) {
                    kb kbVar = this.L;
                    fo5Var3 = ((e) wu1Var).parentLayout;
                    kbVar.b = (FrameLayout) fo5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.L.c();
        wu1Var.e0.setAdjustPanLayoutHelper(this.L);
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null && ((z77Var.u4() || z77.Z4(z77Var.k)) && z77Var.T == 0 && z77.E0(z77Var.k) == wu1Var.q6)) {
            MediaController.x().o0(wu1Var.l6(false), wu1Var.S8, wu1Var.Q8, true);
        }
        md2 md2Var = wu1Var.ya;
        if (md2Var != null) {
            md2Var.J.H();
            en enVar = md2Var.p0;
            if (enVar != null && (jr1Var = md2Var.e0) != null) {
                enVar.b(jr1Var);
            }
            ws7.f(md2Var.i0).b(md2Var, 2);
        }
        wu1Var.gb.i();
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        jr1 jr1Var;
        super.onDetachedFromWindow();
        this.L.d();
        wu1 wu1Var = this.s0;
        md2 md2Var = wu1Var.ya;
        if (md2Var != null) {
            ws7.f(md2Var.i0).n(md2Var, 2);
            md2Var.J.J();
            en enVar = md2Var.p0;
            if (enVar != null && (jr1Var = md2Var.e0) != null) {
                enVar.o(jr1Var);
            }
            md2Var.U = 0.0f;
            md2Var.T = 0L;
            wu1Var.ya = null;
        }
        wu1Var.gb.j();
        pm.h3(new ud((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wu1 wu1Var;
        i91 i91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (i91Var = (wu1Var = this.s0).R2) == null || !i91Var.a() || wu1Var.R2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Wd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int h;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        a aVar2;
        int M;
        boolean z2;
        a aVar3;
        int i11;
        a aVar4;
        a aVar5;
        a aVar6;
        a aVar7;
        int childCount = getChildCount();
        int measuredWidth = getMeasuredWidth();
        wu1 wu1Var = this.s0;
        kz kzVar = wu1Var.w;
        int i12 = (measuredWidth - wu1Var.Vb) - wu1Var.Wb;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i14 = layoutParams.gravity;
                if (i14 == -1) {
                    i14 = 51;
                }
                int i15 = i14 & ws7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    h = qp8.h(i12, measuredWidth2, 2, wu1Var.Vb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = wu1Var.Vb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) wu1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) wu1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) wu1Var).actionBar;
                                    i9 += aVar7.getMeasuredHeight();
                                }
                            }
                        } else if (i15 != 80) {
                            i9 = layoutParams.topMargin;
                        } else {
                            i7 = (i4 - i2) - measuredHeight;
                            i8 = layoutParams.bottomMargin;
                        }
                        if (U(childAt)) {
                            i9 = 0;
                            i6 = 0;
                        } else {
                            if (childAt != wu1Var.va && childAt != wu1Var.Ga && childAt != wu1Var.Y && !(childAt instanceof xj5) && childAt != wu1Var.r0) {
                                if (childAt instanceof lte) {
                                    i10 = wu1Var.jb;
                                } else if (childAt == wu1Var.j1) {
                                    aVar3 = ((e) wu1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) wu1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (wu1Var.e0.b1(childAt)) {
                                    if (!pm.E) {
                                        z2 = ((e) wu1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = wu1Var.e0.getBottom();
                                        }
                                    }
                                    i9 = wu1Var.e0.getTop() - childAt.getMeasuredHeight();
                                    M = pm.M(1.0f);
                                    i9 += M;
                                } else {
                                    xr1 xr1Var = wu1Var.e0;
                                    if (xr1Var != null && (childAt == xr1Var.G2 || childAt == xr1Var.F2)) {
                                        i9 = qp8.C(7.0f, kzVar.e(), i9);
                                        i6 -= pm.M(3.0f);
                                    } else if (childAt == wu1Var.P2) {
                                        i9 = qp8.C(7.0f, kzVar.e(), i9);
                                    } else if (xr1Var != null && childAt == xr1Var.i1) {
                                        i9 = qp8.C(9.0f, kzVar.e(), i9);
                                    } else if (childAt == wu1Var.E0 || childAt == wu1Var.C0 || childAt == wu1Var.q3 || childAt == wu1Var.r3 || childAt == wu1Var.s3) {
                                        i10 = wu1Var.jb;
                                    } else if (childAt != wu1Var.V) {
                                        aVar = ((e) wu1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (wu1Var.isInPreviewMode()) {
                                                M = pm.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == wu1Var.Q8) {
                                            aVar2 = ((e) wu1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != wu1Var.u3 && childAt != wu1Var.v3 && childAt != wu1Var.B0) {
                                            if (childAt instanceof y87) {
                                                i9 = pm.m;
                                            } else if (childAt != wu1Var.Z) {
                                                if (childAt != wu1Var.g4) {
                                                }
                                            }
                                        }
                                    } else if (xr1Var.h1()) {
                                        i9 -= pm.M(48.0f);
                                    }
                                }
                                i9 = -i10;
                            }
                            i9 = 0;
                        }
                        childAt.layout(i6, i9, measuredWidth2 + i6, measuredHeight + i9);
                    } else {
                        i7 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i8 = layoutParams.bottomMargin;
                    }
                    i9 = i7 - i8;
                    if (U(childAt)) {
                    }
                    childAt.layout(i6, i9, measuredWidth2 + i6, measuredHeight + i9);
                } else {
                    h = (measuredWidth - wu1Var.Wb) - measuredWidth2;
                    i5 = layoutParams.rightMargin;
                }
                i6 = h - i5;
                if (i15 == 16) {
                }
                i9 = i7 - i8;
                if (U(childAt)) {
                }
                childAt.layout(i6, i9, measuredWidth2 + i6, measuredHeight + i9);
            }
        }
        wu1Var.W7();
        wu1Var.Y7();
        wu1Var.Qd(false, false);
        K();
        wu1Var.M5();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04f1 A[EDGE_INSN: B:246:0x04f1->B:247:0x04f1 BREAK  A[LOOP:1: B:135:0x028b->B:149:0x04ec], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cb  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        int i3;
        int childCount;
        boolean z;
        int i4;
        int i5;
        c41 c41Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        fr1 fr1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        s6 s6Var;
        a aVar8;
        t7 t7Var3;
        s8d s8dVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        wu1 wu1Var = this.s0;
        kz kzVar = wu1Var.w;
        int i7 = (size - wu1Var.Vb) - wu1Var.Wb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        b45 b45Var = wu1Var.R.a;
        if (b45Var instanceof f45) {
            f45 f45Var = (f45) b45Var;
            f45Var.h = i7;
            f45Var.n = size2;
        }
        int i8 = 0;
        if (this.c0 != i7) {
            wu1Var.Y4 = false;
            this.c0 = makeMeasureSpec;
            z4 = ((e) wu1Var).inPreviewMode;
            if (z4 || (s8dVar = wu1Var.f) == null || !s8dVar.self) {
                wu1Var.ta = false;
            } else {
                kpa titleTextView = wu1Var.t1.getTitleTextView();
                if (i7 - pm.M(152.0f) > pm.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !wu1Var.ua;
                    wu1Var.ta = z5;
                    if (!z5 || wu1Var.ua || iif.x(wu1Var.f)) {
                        fr1Var = wu1Var.t1;
                        if (fr1Var != null && fr1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) wu1Var.t1.getLayoutParams()).rightMargin = pm.M(wu1Var.k4 != 3 && ((t7Var = wu1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        fr1 fr1Var2 = wu1Var.t1;
                        if (fr1Var2 != null && fr1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) wu1Var.t1.getLayoutParams()).rightMargin = pm.M(52.0f);
                        }
                    }
                    if (wu1Var.ta) {
                        t7 t7Var4 = wu1Var.n0;
                        if (t7Var4 != null) {
                            t7Var4.T(40);
                        }
                        t7 t7Var5 = wu1Var.t0;
                        if (t7Var5 != null) {
                            t7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) wu1Var).actionBar;
                        if (!aVar8.r0 && (t7Var3 = wu1Var.t0) != null) {
                            t7Var3.setVisibility(0);
                        }
                        t7 t7Var6 = wu1Var.n0;
                        if (t7Var6 != null) {
                            t7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) wu1Var).actionBar;
                    if (!aVar7.r0 && (s6Var = wu1Var.u0) != null) {
                        s6Var.e((wu1Var.ua || wu1Var.ta) ? 8 : 0);
                    }
                    t7Var2 = wu1Var.n0;
                    if (t7Var2 != null) {
                        t8d t8dVar = wu1Var.z8;
                        if (wu1Var.ua) {
                            t7Var2.u(32);
                        } else if (t8dVar != null && t8dVar.phone_calls_available) {
                            t7Var2.T(32);
                        }
                    }
                    wu1Var.Y4 = false;
                } else {
                    wu1Var.ta = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            fr1Var = wu1Var.t1;
            if (fr1Var != null) {
                ((ViewGroup.MarginLayoutParams) wu1Var.t1.getLayoutParams()).rightMargin = pm.M(wu1Var.k4 != 3 && ((t7Var = wu1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (wu1Var.ta) {
            }
            aVar7 = ((e) wu1Var).actionBar;
            if (!aVar7.r0) {
                s6Var.e((wu1Var.ua || wu1Var.ta) ? 8 : 0);
            }
            t7Var2 = wu1Var.n0;
            if (t7Var2 != null) {
            }
            wu1Var.Y4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) wu1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) wu1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) wu1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + wu1Var.Xa >= pm.M(20.0f);
        if (this.b0 != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (wu1Var.Ya > 0 && keyboardHeight <= pm.M(20.0f)) {
            i3 = wu1Var.Ya;
            wu1Var.Xa = i3;
        } else if (keyboardHeight <= pm.M(20.0f)) {
            i3 = wu1Var.e0.a1() ? wu1Var.e0.getEmojiPadding() : 0;
            wu1Var.Xa = i3;
        } else {
            wu1Var.Xa = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + wu1Var.Xa >= pm.M(20.0f);
        if (MediaController.x().y0 != null && MediaController.x().y0.u4() && z6 != z7) {
            for (int i9 = 0; i9 < wu1Var.E0.getChildCount(); i9++) {
                View childAt = wu1Var.E0.getChildAt(i9);
                if (childAt instanceof hc2) {
                    z77 messageObject = ((hc2) childAt).getMessageObject();
                    if (messageObject.u4() && MediaController.x().H(messageObject)) {
                        wu1Var.E0.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0) {
                            wu1Var.G0.h1(U, (int) (((((wu1Var.E0.getMeasuredHeight() - wu1Var.Y9) - wu1Var.kb) + ((this.f + wu1Var.Xa) - r1)) - (z7 ? pm.u : pm.g3(wu1Var.p8(), oia.B0))) / 2.0f), false);
                            wu1Var.H0.g(U);
                            this.L.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(wu1Var.e0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) wu1Var).inPreviewMode;
                            if (!z || wu1Var.yb) {
                                this.a0 = 0;
                            } else {
                                this.a0 = wu1Var.e0.getMeasuredHeight();
                            }
                            wu1Var.jb = 0;
                            wu1Var.kb = 0;
                            if (oia.f() && !wu1Var.yb && wu1Var.L != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = wu1Var.M;
                                wu1Var.jb = i11;
                                wu1Var.kb = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != wu1Var.e0) {
                                    aVar4 = ((e) wu1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == wu1Var.E0 || childAt2 == wu1Var.C0 || (childAt2 instanceof lte)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), wu1Var.jb + size2 + wu1Var.kb), TLObject.FLAG_30));
                                        } else if (childAt2 == wu1Var.V) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = pm.M(10.0f);
                                            int i13 = i10 - this.a0;
                                            z3 = ((e) wu1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, pm.M((wu1Var.e0.h1() ? 48 : i8) + 2) + (i13 - (z3 ? pm.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == wu1Var.u3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            wu1Var.u3.setInternalPadding(pm.M(12.0f) + kzVar.e() + ((int) wu1Var.Kd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == wu1Var.v3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - kzVar.e()) - ((int) wu1Var.Kd)) - pm.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == wu1Var.j1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (wu1Var.e0.b1(childAt2)) {
                                            ky1 ky1Var = wu1Var.e0.z2;
                                            if (childAt2 == ky1Var && ky1Var != null) {
                                                i12 = ky1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) wu1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.a0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, pm.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (pm.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.a0) + measuredHeight) - pm.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, pm.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            qr1 qr1Var = wu1Var.b2;
                                            if (childAt2 == qr1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qr1Var.getLayoutParams();
                                                d57 adapter = wu1Var.b2.getAdapter();
                                                if (adapter.A0 == null || adapter.l0) {
                                                    wu1Var.b2.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    wu1Var.b2.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == wu1Var.D9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + wu1Var.jb;
                                                if (keyboardHeight <= pm.M(20.0f) || getLayoutParams().height >= 0 || wu1Var.yb) {
                                                    tt1 tt1Var = wu1Var.D9;
                                                    tt1Var.d0 = 0;
                                                    tt1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    tt1 tt1Var2 = wu1Var.D9;
                                                    tt1Var2.d0 = keyboardHeight;
                                                    tt1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof y87) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - pm.m) - pm.n, TLObject.FLAG_30));
                                            } else if (childAt2 == wu1Var.k2) {
                                                aVar5 = ((e) wu1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) wu1Var).actionBar;
                                                    i6 = size2 - aVar6.getMeasuredHeight();
                                                } else {
                                                    i6 = size2;
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30));
                                            } else {
                                                measureChildWithMargins(childAt2, makeMeasureSpec, 0, i2, 0);
                                            }
                                        }
                                    }
                                }
                                i4++;
                                i8 = 0;
                            }
                            if (wu1Var.X4) {
                                wu1Var.Y4 = true;
                                wu1Var.W7();
                                wu1Var.Y7();
                                wu1Var.X4 = false;
                                jr1 jr1Var = wu1Var.E0;
                                jr1Var.measure(View.MeasureSpec.makeMeasureSpec(jr1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(wu1Var.E0.getMeasuredHeight(), TLObject.FLAG_30));
                                wu1Var.Y4 = false;
                            }
                            i5 = wu1Var.S4;
                            if (i5 != -1) {
                                pm.h3(new ze((Object) this, i5, (byte) 21));
                                wu1Var.S4 = -1;
                            }
                            c41Var = c41.x;
                            if (c41Var != null && wu1Var.nd != null) {
                                c41Var.l();
                            }
                            wu1Var.l5();
                            this.b0 = size2;
                        }
                    }
                }
            }
        }
        ex1 ex1Var = wu1Var.e0.P4;
        pm.r(ex1Var);
        ex1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(wu1Var.e0, makeMeasureSpec, 0, i2, 0);
        z = ((e) wu1Var).inPreviewMode;
        if (z) {
        }
        this.a0 = 0;
        wu1Var.jb = 0;
        wu1Var.kb = 0;
        if (oia.f()) {
            int i112 = wu1Var.M;
            wu1Var.jb = i112;
            wu1Var.kb = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (wu1Var.X4) {
        }
        i5 = wu1Var.S4;
        if (i5 != -1) {
        }
        c41Var = c41.x;
        if (c41Var != null) {
            c41Var.l();
        }
        wu1Var.l5();
        this.b0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        wu1 wu1Var = this.s0;
        pm0.d(wu1Var.Y8, wu1Var.fragmentView);
        wu1Var.Z8.d();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.s0.Y4) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        wu1 wu1Var = this.s0;
        wu1Var.ba = i2;
        wu1Var.W7();
        wu1Var.Y7();
    }
}
