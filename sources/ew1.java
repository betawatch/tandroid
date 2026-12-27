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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ew1 extends b6b {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final cw1 j0;
    public final cw1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final /* synthetic */ rx1 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [cw1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [cw1] */
    public ew1(rx1 rx1Var, Context context, yw5 yw5Var) {
        super(context, yw5Var);
        this.s0 = rx1Var;
        final byte b = 0;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new av5(this) { // from class: cw1
            public final /* synthetic */ ew1 b;

            {
                this.b = this;
            }

            @Override // av5
            public final void a(tyb tybVar, RectF rectF) {
                byte b2 = b;
                tybVar.b = true;
            }

            @Override // av5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        rx1 rx1Var2 = this.b.s0;
                        if (rx1Var2.E0.f1() && rx1Var2.E0.getOverScrollMode() != 2) {
                            rx1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            rx1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = rx1Var2.E0.getChildCount();
                                pt1 pt1Var = rx1Var2.E0;
                                if (i >= childCount) {
                                    pt1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = pt1Var.getChildAt(i);
                                    if (!rx1Var2.ib(childAt, rectF)) {
                                        if (childAt instanceof wf2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            wf2 wf2Var = (wf2) childAt;
                                            if (wf2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, wf2Var.c0);
                                                wf2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            rx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (wf2Var.t2()) {
                                                canvas.save();
                                                canvas.translate(wf2Var.getX(), wf2Var.getY());
                                                wf2Var.k1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof zn1;
                                            pt1 pt1Var2 = rx1Var2.E0;
                                            if (z) {
                                                pt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((zn1) childAt).G(canvas);
                                                canvas.restore();
                                            } else {
                                                pt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        ew1 ew1Var = this.b;
                        rx1 rx1Var3 = ew1Var.s0;
                        RectF rectF2 = ew1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, ew1Var.getWidth(), ew1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = rx1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, ord.k0(ord.q1(f * 0.85f, rx1Var3.getThemedColor(ord.X5))));
                            }
                            rn0.b(ew1Var.j0, canvas, rectF, rx1Var3.E0, ew1Var, i2);
                            cw cwVar = rx1Var3.e4;
                            if (cwVar != null) {
                                rn0.b(cwVar, canvas, rectF, cwVar, ew1Var, i3);
                            }
                            zt1 zt1Var = rx1Var3.J1;
                            if (zt1Var != null && zt1Var.getVisibility() == 0) {
                                int childCount2 = rx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = rx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof ay1) && childAt2.getVisibility() == 0) {
                                        ew1 ew1Var2 = ((ay1) childAt2).a.q1;
                                        rn0.a(ew1Var2.k0, canvas, rectF, ew1Var2, ew1Var);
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
        this.k0 = new av5(this) { // from class: cw1
            public final /* synthetic */ ew1 b;

            {
                this.b = this;
            }

            @Override // av5
            public final void a(tyb tybVar, RectF rectF) {
                byte b22 = b2;
                tybVar.b = true;
            }

            @Override // av5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        rx1 rx1Var2 = this.b.s0;
                        if (rx1Var2.E0.f1() && rx1Var2.E0.getOverScrollMode() != 2) {
                            rx1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            rx1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = rx1Var2.E0.getChildCount();
                                pt1 pt1Var = rx1Var2.E0;
                                if (i >= childCount) {
                                    pt1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = pt1Var.getChildAt(i);
                                    if (!rx1Var2.ib(childAt, rectF)) {
                                        if (childAt instanceof wf2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            wf2 wf2Var = (wf2) childAt;
                                            if (wf2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, wf2Var.c0);
                                                wf2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            rx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (wf2Var.t2()) {
                                                canvas.save();
                                                canvas.translate(wf2Var.getX(), wf2Var.getY());
                                                wf2Var.k1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof zn1;
                                            pt1 pt1Var2 = rx1Var2.E0;
                                            if (z) {
                                                pt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((zn1) childAt).G(canvas);
                                                canvas.restore();
                                            } else {
                                                pt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        ew1 ew1Var = this.b;
                        rx1 rx1Var3 = ew1Var.s0;
                        RectF rectF2 = ew1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, ew1Var.getWidth(), ew1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = rx1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, ord.k0(ord.q1(f * 0.85f, rx1Var3.getThemedColor(ord.X5))));
                            }
                            rn0.b(ew1Var.j0, canvas, rectF, rx1Var3.E0, ew1Var, i2);
                            cw cwVar = rx1Var3.e4;
                            if (cwVar != null) {
                                rn0.b(cwVar, canvas, rectF, cwVar, ew1Var, i3);
                            }
                            zt1 zt1Var = rx1Var3.J1;
                            if (zt1Var != null && zt1Var.getVisibility() == 0) {
                                int childCount2 = rx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = rx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof ay1) && childAt2.getVisibility() == 0) {
                                        ew1 ew1Var2 = ((ay1) childAt2).a.q1;
                                        rn0.a(ew1Var2.k0, canvas, rectF, ew1Var2, ew1Var);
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
        this.L = new dw1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        rx1 rx1Var = this.s0;
        rx1Var.q1.setTranslationY(f);
        aVar = ((e) rx1Var).actionBar;
        aVar.setTranslationY(0.0f);
        wu1 wu1Var = rx1Var.fc;
        if (wu1Var != null) {
            wu1Var.setTranslationY(rx1Var.H1 != null ? r2.getCurrentHeight() : 0);
        }
        ns5 ns5Var = rx1Var.P1;
        if (ns5Var != null) {
            ns5Var.setTranslationY(0.0f);
        }
        ns5 ns5Var2 = rx1Var.O1;
        if (ns5Var2 != null) {
            ns5Var2.setTranslationY(0.0f);
        }
        rx1Var.j1.setTranslationY(0.0f);
        rx1Var.V.setTranslationY(0.0f);
        rx1Var.ca = 0.0f;
        rx1Var.q1.setBackgroundTranslation(0);
        s sVar = rx1Var.u3;
        if (sVar != null) {
            sVar.A0 = 0.0f;
            sVar.f0();
        }
        ya1 ya1Var = rx1Var.R2;
        if (ya1Var != null) {
            tn0 tn0Var = (tn0) ya1Var.b;
            tn0Var.u = 0.0f;
            tn0Var.d.invalidate();
        }
        rx1Var.setFragmentPanTranslationOffset(0);
        rx1Var.W7();
    }

    @Override // b6b
    public final boolean H() {
        return false;
    }

    @Override // b6b
    public final boolean I() {
        return false;
    }

    @Override // b6b
    public final int J() {
        z61 z61Var = this.s0.c2;
        if (z61Var == null || !z61Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // b6b
    public final void M(Drawable drawable) {
        rx1 rx1Var = this.s0;
        g2f g2fVar = rx1Var.c0;
        wa5 c = g2fVar.c(drawable);
        float B = an.B(g2fVar.b(c));
        float B2 = an.B(g2fVar.a(c));
        rx1Var.Nc = B <= 0.721f;
        rx1Var.Oc = B2 <= 0.9f;
        rx1Var.R.a = c;
        fb5 fb5Var = rx1Var.N;
        if (fb5Var != null) {
            Iterator it = fb5Var.w.iterator();
            while (it.hasNext()) {
                co0 co0Var = ((eo0) it.next()).k0;
                if (co0Var != null) {
                    co0Var.h = true;
                }
            }
        }
        fb5 fb5Var2 = rx1Var.O;
        if (fb5Var2 != null) {
            Iterator it2 = fb5Var2.w.iterator();
            while (it2.hasNext()) {
                co0 co0Var2 = ((eo0) it2.next()).k0;
                if (co0Var2 != null) {
                    co0Var2.h = true;
                }
            }
        }
        i22 i22Var = rx1Var.d0;
        if (i22Var != null) {
            i22Var.setOverlayColor(pxa.B0 ? rx1Var.getThemedColor(ord.pa) : 0);
            rx1Var.d0.invalidate();
        }
        wd2 wd2Var = rx1Var.Y;
        if (wd2Var != null) {
            wd2Var.invalidate();
        }
        rx1Var.q1.invalidate();
        Iterator it3 = rx1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        rx1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, wf2 wf2Var, int i) {
        int save = canvas.save();
        rx1 rx1Var = this.s0;
        float x = wf2Var.getX() + rx1Var.E0.getLeft();
        float y = wf2Var.getY() + rx1Var.E0.getY() + wf2Var.getPaddingTop();
        float alpha = wf2Var.a() ? wf2Var.getAlpha() : 1.0f;
        canvas.clipRect(rx1Var.E0.getLeft(), f, rx1Var.E0.getRight(), ((((rx1Var.E0.getY() + rx1Var.E0.getMeasuredHeight()) - rx1Var.kb) - rx1Var.w.e()) - rx1Var.Jd) - an.M(9.0f));
        canvas.translate(x, y);
        wf2Var.setInvalidatesParent(true);
        if (i == 0) {
            wf2Var.C1(alpha, canvas, true);
        } else if (i == 1) {
            wf2Var.j1(canvas, alpha);
        } else if (i == 2) {
            wf2Var.R0(alpha, canvas, wf2Var.getCurrentPosition() != null && (wf2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = wf2Var.getCurrentPosition() != null && (wf2Var.getCurrentPosition().l & 1) == 0;
            wf2Var.W0(canvas, alpha);
            if (!z) {
                wf2Var.s1(canvas, alpha, null);
            }
        } else if (i == 4 && ((wf2Var.getCurrentPosition() == null || (wf2Var.getCurrentPosition().l & 1) != 0) && rx1Var.l9 != null)) {
            float f2 = (rx1Var.g9 * rx1Var.j9) / 0.2f;
            canvas.save();
            wf2Var.x1(canvas, rx1Var.l9, f2, rx1Var.h9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            wf2Var.y1(this, canvas, rx1Var.m9, rx1Var.l9, f2);
            canvas.restore();
        }
        wf2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x007f, code lost:
    
        if (r13 != r0.h1) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x00a2, code lost:
    
        if (r13 != r0.E0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r13 != r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (r13 == r1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean T(Canvas canvas, View view, long j) {
        ya1 ya1Var;
        a aVar;
        vh7 vh7Var;
        boolean z;
        boolean z2;
        hu1 hu1Var;
        vh7 vh7Var2;
        s sVar;
        a aVar2;
        a aVar3;
        rx1 rx1Var = this.s0;
        boolean z3 = false;
        if ((rx1Var.i9 == null && rx1Var.va.a.size() <= 0) || (view != rx1Var.C1 && view != rx1Var.q3 && view != rx1Var.r3 && view != rx1Var.S9 && view != rx1Var.Ga && view != rx1Var.x2 && view != null && view != rx1Var.R3 && view != rx1Var.S3)) {
            if ((view != rx1Var.R3 || !PhotoViewer.s0().W0()) && (!rx1Var.Ba || view != rx1Var.E0)) {
                if (rx1Var.Ta) {
                    aVar3 = ((e) rx1Var).actionBar;
                }
                if (view != rx1Var.u3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (ya1Var = rx1Var.R2) != null && ya1Var.a() && rx1Var.R2.getTag() != null) {
                            aVar = ((e) rx1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        vh7Var = MediaController.x().y0;
                        if (vh7Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == rx1Var.Q8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) rx1Var).actionBar;
                    } else {
                        if (view != rx1Var.E0) {
                            if (view != rx1Var.Y) {
                            }
                        }
                        vh7Var = MediaController.x().y0;
                        if (vh7Var == null && vh7Var.T == 0) {
                            z = vh7Var.s4();
                            if (z || vh7.X4(vh7Var.k)) {
                                z2 = true;
                                if (view == rx1Var.Q8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-rx1Var.wa) - (rx1Var.Da != 0.0f ? (rx1Var.E0.getMeasuredHeight() - rx1Var.wa) * rx1Var.Da : 0.0f));
                                    if (vh7Var != null && vh7Var.D == 5) {
                                        if (ord.e3 != null && rx1Var.S8.d) {
                                            int g3 = an.g3(rx1Var.p8(), pxa.B0);
                                            int x = ((int) view.getX()) - an.M(3.0f);
                                            int y = ((int) view.getY()) - an.M(2.0f);
                                            canvas.save();
                                            canvas.scale(rx1Var.Q8.getScaleX(), rx1Var.Q8.getScaleY(), view.getX(), view.getY());
                                            ord.e3.setAlpha(e38.d4);
                                            TLRPC.Document I0 = vh7Var.I0();
                                            g7a V1 = I0 != null ? vh7Var.V1(f7a.a(I0.id)) : null;
                                            if (V1 != null) {
                                                g6a g6aVar = rx1Var.T8;
                                                if (g6aVar == null) {
                                                    g6aVar = new g6a();
                                                    rx1Var.T8 = g6aVar;
                                                }
                                                g6aVar.f(V1, Math.max(0L, MediaController.x().A(vh7Var)));
                                                ord.e3.a(canvas, rx1Var.T8.d(view.getX(), view.getY(), g3, an.M(1.0f)));
                                            } else {
                                                ord.e3.setBounds(x, y, an.M(6.0f) + x + g3, an.M(6.0f) + g3 + y);
                                                ord.e3.draw(canvas);
                                            }
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-an.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == rx1Var.Y && (sVar = rx1Var.u3) != null && sVar.getVisibility() == 0) {
                                    super.drawChild(canvas, rx1Var.u3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == rx1Var.E0 && vh7Var.D != 5 && (hu1Var = rx1Var.Q8) != null && hu1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-rx1Var.wa) - (rx1Var.Da != 0.0f ? (rx1Var.E0.getMeasuredHeight() - rx1Var.wa) * rx1Var.Da : 0.0f)) + rx1Var.xa);
                                    super.drawChild(canvas, rx1Var.Q8, j);
                                    if (rx1Var.R8 != null) {
                                        canvas.save();
                                        canvas.translate(rx1Var.R8.getX(), rx1Var.E0.getY() + rx1Var.R8.getTop());
                                        wf2 wf2Var = rx1Var.R8;
                                        if (z) {
                                            wf2Var.v1(canvas);
                                            invalidate();
                                            rx1Var.R8.invalidate();
                                        } else {
                                            wf2Var.l1(canvas);
                                            wf2 wf2Var2 = rx1Var.R8;
                                            if (!wf2Var2.ba && ((vh7Var2 = wf2Var2.W5) == null || vh7Var2.D != 27)) {
                                                wf2Var2.C1(wf2Var2.getAlpha(), canvas, true);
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
                        if (view == rx1Var.Q8) {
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
        rx1 rx1Var = this.s0;
        return view == rx1Var.R2 || view == rx1Var.J1 || view == rx1Var.S9 || view == rx1Var.d0 || view == rx1Var.d4 || view == rx1Var.r0 || (view instanceof w4b);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        rx1 rx1Var = this.s0;
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var == null || view != eu1Var.q0) {
            super.addView(view, i, layoutParams);
        } else {
            i22 i22Var = rx1Var.d0;
            int indexOfChild = i22Var != null ? indexOfChild(i22Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        eu1 eu1Var2 = rx1Var.e0;
        if (eu1Var2 != null && view == eu1Var2.q0) {
            ur0 ur0Var = (ur0) view;
            ur0Var.setBackgroundDrawable(rx1Var.P.c(ur0Var.c, rx1Var.I, false));
        }
        eu1 eu1Var3 = rx1Var.e0;
        if (eu1Var3 == null || view != (lVar = eu1Var3.G2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(rx1Var.P);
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
        ew1 ew1Var;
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
        zn1 zn1Var;
        qh7 qh7Var;
        wf2 wf2Var;
        nh7 nh7Var;
        qh7 qh7Var2;
        int i3;
        View view;
        int i4;
        ArrayList arrayList5;
        wf2 wf2Var2;
        ArrayList arrayList6;
        d00 d00Var;
        Integer num;
        float f6;
        float f7;
        boolean z;
        wt1 wt1Var;
        float f8;
        float f9;
        eu1 eu1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        View view2;
        float f14;
        float f15;
        float f16;
        nh7 nh7Var2;
        Integer num2;
        float f17;
        float f18;
        ew1 ew1Var2;
        km9 km9Var;
        zn1 zn1Var2;
        float f19;
        float f20;
        float f21;
        View view3;
        Canvas canvas5;
        float f22;
        float f23;
        float f24;
        float f25;
        n02 n02Var;
        wf2 wf2Var3;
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
        rt1 rt1Var;
        ew1 ew1Var3 = this;
        rx1 rx1Var = ew1Var3.s0;
        d00 d00Var2 = rx1Var.w;
        ArrayList arrayList7 = rx1Var.K6;
        rx1Var.e0.A3();
        rx1Var.hd();
        if (rx1Var.ab || ((rt1Var = rx1Var.F0) != null && rt1Var.k())) {
            rx1Var.ab = false;
            rx1Var.vd();
        }
        rx1Var.Od(false, false);
        rx1Var.xd();
        ns5 ns5Var = rx1Var.z2;
        if (ns5Var != null && ns5Var.c0) {
            ns5Var.B();
        }
        ns5 ns5Var2 = rx1Var.B2;
        if (ns5Var2 != null && ns5Var2.c0) {
            ns5Var2.B();
        }
        float f28 = 0.2f;
        float f29 = 2.0f;
        if (rx1Var.Ta) {
            aVar10 = ((e) rx1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), ew1Var3.getMeasuredWidth(), ew1Var3.getMeasuredHeight(), (int) (rx1Var.Ua * 255.0f), 31);
            float f30 = (rx1Var.Ua * 0.2f) + 0.8f;
            canvas2.scale(f30, f30, ew1Var3.getMeasuredWidth() / 2.0f, ew1Var3.getMeasuredHeight() / 2.0f);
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
            wf2 wf2Var4 = (wf2) arrayList7.get(i7);
            rh7 rh7Var = wf2Var4.getMessageObject().N1;
            if (rh7Var != null) {
                canvas2.save();
                aVar7 = ((e) rx1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) rx1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) rx1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    pu1 pu1Var = rx1Var.H1;
                    int currentHeight = measuredHeight + (pu1Var != null ? pu1Var.getCurrentHeight() : 0);
                    cu1 cu1Var = rx1Var.I1;
                    int currentHeight2 = currentHeight + (cu1Var != null ? cu1Var.getCurrentHeight() : 0);
                    z3 = ((e) rx1Var).inPreviewMode;
                    i5 = currentHeight2 + (z3 ? an.m : 0);
                } else {
                    i5 = 0;
                }
                f26 = f29;
                f27 = f28;
                canvas2.clipRect(0.0f, i5 + rx1Var.Z9, ew1Var3.getWidth(), ew1Var3.getHeight());
                ImageReceiver photoImage = wf2Var4.getPhotoImage();
                wf2Var4.getLocationInWindow(an.R);
                int topViewEnterProgress = (int) ((rx1Var.e0.getTopViewEnterProgress() * an.M(48.0f)) + ((int) de9.d(1.0f, rh7Var.g, wf2Var4.getTranslationY(), r9[1])));
                boolean z4 = rh7Var.h;
                float f31 = rh7Var.e;
                float f32 = rh7Var.b;
                float f33 = topViewEnterProgress;
                if (z4) {
                    canvas2.translate(f31, an.V1(f32, f33, rh7Var.g));
                } else {
                    canvas2.translate(f31, an.V1(f32, photoImage.r() + f33, rh7Var.g));
                }
                float f34 = rh7Var.d;
                canvas2.scale(f34, f34);
                if (!rh7Var.h) {
                    canvas2.translate(-photoImage.q(), -photoImage.r());
                }
                wf2Var4.setTimeAlpha(rh7Var.f);
                wf2Var4.draw(canvas2);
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
        if (rx1Var.l9 == null || rx1Var.i9 == null) {
            if (rx1Var.c9 != null) {
                rx1Var.d9.reset();
                float measuredWidth = ew1Var3.getMeasuredWidth() / rx1Var.a9.getWidth();
                rx1Var.d9.postScale(measuredWidth, measuredWidth);
                rx1Var.b9.setLocalMatrix(rx1Var.d9);
                rx1Var.c9.setAlpha((int) (rx1Var.k9 * 255.0f));
                if (rx1Var.c9.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, ew1Var3.getMeasuredWidth(), ew1Var3.getMeasuredHeight(), rx1Var.c9);
                }
            } else {
                rx1Var.e9.setAlpha((int) (rx1Var.g9 * 255.0f * (rx1Var.i9 != null ? rx1Var.j9 : 1.0f)));
                if (rx1Var.e9.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, ew1Var3.getMeasuredWidth(), ew1Var3.getMeasuredHeight(), rx1Var.e9);
                }
            }
        }
        if (rx1Var.l9 != null && rx1Var.n9) {
            ew1Var3.invalidate();
        }
        View view4 = rx1Var.i9;
        if (view4 != null) {
            if (view4 == rx1Var.C1) {
                float f37 = rx1Var.j9;
                if (f37 < 1.0f) {
                    rx1Var.e9.setAlpha((int) ((1.0f - f37) * rx1Var.g9 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, ew1Var3.getMeasuredWidth(), ew1Var3.getMeasuredHeight(), rx1Var.e9);
                } else {
                    canvas3 = canvas;
                }
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (rx1Var.j9 < 1.0f) {
                    canvas3 = canvas;
                    canvas3.saveLayerAlpha(rx1Var.i9.getLeft(), rx1Var.i9.getTop(), rx1Var.i9.getRight(), rx1Var.i9.getBottom(), (int) (rx1Var.j9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                }
                canvas3.translate(rx1Var.i9.getLeft(), rx1Var.i9.getTop());
                View view5 = rx1Var.i9;
                aVar6 = ((e) rx1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(rx1Var.i9.getX() - rx1Var.i9.getLeft(), 0.0f);
                    float measuredWidth2 = rx1Var.i9.getMeasuredWidth() / f35;
                    float measuredHeight2 = rx1Var.i9.getMeasuredHeight() / f35;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, rx1Var.f9);
                }
                rx1Var.i9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f38 = rx1Var.j9;
                if (f38 < 1.0f) {
                    rx1Var.e9.setAlpha((int) ((1.0f - f38) * rx1Var.g9 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, ew1Var3.getMeasuredWidth(), ew1Var3.getMeasuredHeight(), rx1Var.e9);
                }
            } else {
                canvas3 = canvas;
                float y = ((rx1Var.E0.getY() + rx1Var.Y9) - rx1Var.aa) - an.M(4.0f);
                View view6 = rx1Var.i9;
                qh7 currentMessagesGroup = view6 instanceof wf2 ? ((wf2) view6).getCurrentMessagesGroup() : null;
                int childCount = rx1Var.E0.getChildCount();
                int i8 = 0;
                boolean z5 = false;
                while (true) {
                    arrayList = ew1Var3.f0;
                    f4 = 20.0f;
                    arrayList2 = ew1Var3.e0;
                    arrayList3 = ew1Var3.d0;
                    f3 = f2;
                    arrayList4 = ew1Var3.g0;
                    if (i8 >= childCount) {
                        break;
                    }
                    View childAt = rx1Var.E0.getChildAt(i8);
                    if (childAt instanceof wf2) {
                        wf2Var = (wf2) childAt;
                        qh7Var = wf2Var.getCurrentMessagesGroup();
                        nh7Var = wf2Var.getCurrentPosition();
                        zn1Var = null;
                    } else {
                        zn1Var = childAt instanceof zn1 ? (zn1) childAt : null;
                        qh7Var = null;
                        wf2Var = null;
                        nh7Var = null;
                    }
                    float f39 = y;
                    if ((childAt == rx1Var.i9 || (currentMessagesGroup != null && currentMessagesGroup == qh7Var)) && childAt.getAlpha() != f3) {
                        if (z5 || wf2Var == null || currentMessagesGroup == null) {
                            qh7Var2 = currentMessagesGroup;
                            i3 = childCount;
                            view = childAt;
                            i4 = i8;
                            arrayList5 = arrayList;
                            wf2Var2 = wf2Var;
                            arrayList6 = arrayList4;
                            d00Var = d00Var2;
                            num = null;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            ph7 ph7Var = currentMessagesGroup.m;
                            qh7Var2 = currentMessagesGroup;
                            wf2 wf2Var5 = ph7Var.m;
                            i3 = childCount;
                            if (wf2Var5 != null) {
                                float Y1 = wf2Var5.Y1(true);
                                float f40 = ph7Var.a + Y1 + ph7Var.e;
                                float f41 = ph7Var.b + ph7Var.f;
                                float f42 = ph7Var.c + Y1 + ph7Var.g;
                                float f43 = f41;
                                float f44 = ph7Var.d + ph7Var.h;
                                if (!ph7Var.j) {
                                    f43 = ph7Var.m.getTranslationY() + f43;
                                    f44 = ph7Var.m.getTranslationY() + f44;
                                }
                                float M = f43 < (rx1Var.Y9 - ((float) rx1Var.aa)) - ((float) an.M(20.0f)) ? (rx1Var.Y9 - rx1Var.aa) - an.M(20.0f) : f43;
                                view = childAt;
                                float M2 = f44 > ((float) (an.M(20.0f) + rx1Var.E0.getMeasuredHeight())) ? an.M(20.0f) + rx1Var.E0.getMeasuredHeight() : f44;
                                i4 = i8;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= size2) {
                                        wf2Var3 = wf2Var;
                                        z2 = true;
                                        break;
                                    }
                                    int i10 = size2;
                                    vh7 vh7Var = (vh7) arrayList8.get(i9);
                                    ArrayList arrayList9 = arrayList8;
                                    int i11 = i9;
                                    if (rx1Var.t6[vh7.E0(vh7Var.k) == rx1Var.q6 ? (char) 0 : (char) 1].indexOfKey(vh7Var.i1()) < 0) {
                                        wf2Var3 = wf2Var;
                                        z2 = false;
                                        break;
                                    } else {
                                        i9 = i11 + 1;
                                        arrayList8 = arrayList9;
                                        size2 = i10;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - d00Var2.e()) - rx1Var.Jd) - an.M(9.0f);
                                wt1 wt1Var2 = rx1Var.b2;
                                float d = measuredHeight3 - (wt1Var2 != null ? wt1Var2.d() : f3);
                                wt1 wt1Var3 = rx1Var.b2;
                                canvas3.clipRect(f3, f39 + (wt1Var3 != null ? wt1Var3.e() : f3), getMeasuredWidth(), d);
                                canvas3.translate(f3, rx1Var.E0.getY());
                                boolean z6 = ph7Var.k;
                                boolean z7 = ph7Var.l;
                                arrayList6 = arrayList4;
                                d00Var = d00Var2;
                                wf2Var2 = wf2Var3;
                                num = null;
                                f6 = 1.0f;
                                ph7Var.m.L0(canvas, (int) f40, (int) M, (int) f42, (int) M2, z6, z7, z2, 0);
                                canvas.restore();
                                z = true;
                                if (wf2Var2 != null && wf2Var2.getPhotoImage().E()) {
                                    invalidate();
                                }
                                float left = rx1Var.E0.getLeft();
                                float right = rx1Var.E0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - d00Var.e()) - rx1Var.Jd) - rx1Var.C7(i5e.c)) - an.M(f7);
                                wt1Var = rx1Var.b2;
                                if (wt1Var == null) {
                                    float max = Math.max(0.0f, wt1Var.e());
                                    f9 = Math.max(0.0f, rx1Var.b2.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                eu1Var = rx1Var.e0;
                                if (eu1Var != null && (n02Var = eu1Var.q0) != null) {
                                    f9 = Math.max(f9, !n02Var.f ? 0.0f : Math.max(0.0f, n02Var.getMeasuredHeight() - (n02Var.c.getTranslationY() + n02Var.e)));
                                }
                                float f45 = f39 + f8;
                                float f46 = measuredHeight4 - f9;
                                if (wf2Var2 != null || !wf2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + rx1Var.E0.getLeft());
                                    f45 = Math.max(f45, view.getY() + rx1Var.E0.getY());
                                    right = Math.min(right, view.getX() + rx1Var.E0.getLeft() + view.getMeasuredWidth());
                                    f46 = Math.min(f46, view.getY() + rx1Var.E0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f46;
                                f11 = f45;
                                float f47 = right;
                                float max2 = Math.max(left, rx1Var.x7());
                                if (f11 >= f10) {
                                    float alpha = view.getAlpha();
                                    if (wf2Var2 != null && qh7Var2 == null && rx1.c8(wf2Var2)) {
                                        alpha *= Utilities.l(rx1Var.k9);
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
                                    if (wf2Var2 != null) {
                                        wf2Var2.setInvalidatesParent(true);
                                        wf2Var2.setScrimReaction(rx1Var.l9);
                                    } else if (zn1Var != null) {
                                        zn1Var.setInvalidatesParent(true);
                                        zn1Var.setScrimReaction(rx1Var.l9);
                                    }
                                    canvas4.clipRect(f15, f25, f16, f13);
                                    canvas4.translate(view.getX() + rx1Var.E0.getLeft(), view.getY() + rx1Var.E0.getY());
                                    if (wf2Var2 != null && qh7Var2 == null && wf2Var2.M0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, wf2Var2.getPaddingTop());
                                        wf2Var2.N0(canvas4, true, false);
                                        canvas4.restore();
                                    }
                                    if (wf2Var2 != null && qh7Var2 == null) {
                                        wf2Var2.d1(canvas4, rx1Var.k9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (wf2Var2 == null || !wf2Var2.t2()) {
                                        f12 = f25;
                                        f14 = 0.0f;
                                    } else {
                                        canvas4.save();
                                        f12 = f25;
                                        f14 = 0.0f;
                                        canvas4.translate(0.0f, wf2Var2.getPaddingTop());
                                        wf2Var2.k1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (zn1Var != null) {
                                        zn1Var.G(canvas4);
                                    }
                                    canvas4.restore();
                                    if (wf2Var2 != null) {
                                        wf2Var2.setInvalidatesParent(false);
                                        wf2Var2.setScrimReaction(num);
                                    } else if (zn1Var != null) {
                                        zn1Var.setInvalidatesParent(false);
                                        zn1Var.setScrimReaction(num);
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
                                nh7Var2 = nh7Var;
                                if (nh7Var2 != null) {
                                    if (wf2Var2 != null) {
                                    }
                                    num2 = rx1Var.l9;
                                    if (num2 == null && wf2Var2 != null && qh7Var2 == null) {
                                        if (rx1Var.c9 != null) {
                                            rx1Var.d9.reset();
                                            float measuredWidth3 = getMeasuredWidth() / rx1Var.a9.getWidth();
                                            rx1Var.d9.postScale(measuredWidth3, measuredWidth3);
                                            rx1Var.b9.setLocalMatrix(rx1Var.d9);
                                            rx1Var.c9.setAlpha((int) (rx1Var.k9 * 255.0f));
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rx1Var.c9);
                                        } else {
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            rx1Var.e9.setAlpha((int) (rx1Var.g9 * 255.0f * rx1Var.j9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rx1Var.e9);
                                        }
                                        if (f11 < f10) {
                                            float f48 = (rx1Var.g9 * rx1Var.j9) / f36;
                                            float alpha2 = view3.getAlpha() * rx1Var.j9;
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
                                            canvas5.translate(view3.getX() + rx1Var.E0.getLeft(), view3.getY() + rx1Var.E0.getY() + view3.getPaddingTop());
                                            wf2Var2.x1(canvas5, rx1Var.l9, f48, rx1Var.h9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + rx1Var.E0.getLeft(), view3.getY() + rx1Var.E0.getY() + view3.getPaddingTop());
                                            f17 = f22;
                                            f18 = f39;
                                            wf2Var2.y1(this, canvas5, rx1Var.m9, rx1Var.l9, f48);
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
                                        if (num2 != null && zn1Var != null) {
                                            km9 km9Var2 = zn1Var.d0;
                                            if (rx1Var.c9 == null) {
                                                rx1Var.d9.reset();
                                                float measuredWidth4 = getMeasuredWidth() / rx1Var.a9.getWidth();
                                                rx1Var.d9.postScale(measuredWidth4, measuredWidth4);
                                                rx1Var.b9.setLocalMatrix(rx1Var.d9);
                                                rx1Var.c9.setAlpha((int) (rx1Var.k9 * 255.0f));
                                                ew1Var2 = this;
                                                zn1Var2 = zn1Var;
                                                km9Var = km9Var2;
                                                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rx1Var.c9);
                                            } else {
                                                ew1Var2 = this;
                                                km9Var = km9Var2;
                                                zn1Var2 = zn1Var;
                                                rx1Var.e9.setAlpha((int) (rx1Var.g9 * 255.0f * rx1Var.j9));
                                                canvas.drawRect(0.0f, 0.0f, ew1Var2.getMeasuredWidth(), ew1Var2.getMeasuredHeight(), rx1Var.e9);
                                            }
                                            if (f11 < f10) {
                                                float f54 = (rx1Var.g9 * rx1Var.j9) / f36;
                                                float alpha3 = view7.getAlpha() * rx1Var.j9;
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
                                                canvas3.translate(view7.getX() + rx1Var.E0.getLeft(), view7.getY() + rx1Var.E0.getY() + view7.getPaddingTop());
                                                Integer num3 = rx1Var.l9;
                                                boolean z8 = rx1Var.h9;
                                                km9Var.getClass();
                                                zn1 zn1Var3 = zn1Var2;
                                                zn1Var3.d0(f17, f17);
                                                km9 km9Var3 = km9Var;
                                                km9Var3.A = f54;
                                                km9Var3.B = z8;
                                                km9Var3.d(canvas3, zn1Var3.A0.c, num3);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + rx1Var.E0.getLeft(), view7.getY() + rx1Var.E0.getY() + view7.getPaddingTop());
                                                int i14 = rx1Var.m9;
                                                Integer num4 = rx1Var.l9;
                                                km9Var3.getClass();
                                                zn1Var3.d0(f17, f17);
                                                km9Var3.A = f54;
                                                km9Var3.f(ew1Var2, canvas3, i14, num4);
                                                canvas3.restore();
                                            }
                                            canvas3 = canvas;
                                        }
                                    }
                                    ew1Var2 = this;
                                    canvas3 = canvas;
                                } else if (!nh7Var2.h) {
                                    if (nh7Var2.a == 0) {
                                    }
                                    if (nh7Var2 != null || (nh7Var2.l & wf2Var2.x()) != 0) {
                                        arrayList5.add(wf2Var2);
                                    }
                                    if (nh7Var2 != null) {
                                        int i15 = nh7Var2.l;
                                        if ((i15 & 8) != 0) {
                                        }
                                        num2 = rx1Var.l9;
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
                                            km9 km9Var22 = zn1Var.d0;
                                            if (rx1Var.c9 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                            canvas3 = canvas;
                                        }
                                        ew1Var2 = this;
                                        canvas3 = canvas;
                                    }
                                    arrayList6.add(wf2Var2);
                                    num2 = rx1Var.l9;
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
                                    ew1Var2 = this;
                                    canvas3 = canvas;
                                }
                                if (nh7Var2 != null || nh7Var2.h) {
                                    arrayList3.add(wf2Var2);
                                }
                                if (nh7Var2 != null || (nh7Var2.a == 0 && nh7Var2.c == 0 && wf2Var2.s2())) {
                                    arrayList2.add(wf2Var2);
                                }
                                if (nh7Var2 != null) {
                                }
                                arrayList5.add(wf2Var2);
                                if (nh7Var2 != null) {
                                }
                                arrayList6.add(wf2Var2);
                                num2 = rx1Var.l9;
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
                                ew1Var2 = this;
                                canvas3 = canvas;
                            } else {
                                view = childAt;
                                i4 = i8;
                                arrayList5 = arrayList;
                                wf2Var2 = wf2Var;
                                arrayList6 = arrayList4;
                                d00Var = d00Var2;
                                num = null;
                                f6 = 1.0f;
                            }
                        }
                        z = z5;
                        if (wf2Var2 != null) {
                            invalidate();
                        }
                        float left2 = rx1Var.E0.getLeft();
                        float right2 = rx1Var.E0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - d00Var.e()) - rx1Var.Jd) - rx1Var.C7(i5e.c)) - an.M(f7);
                        wt1Var = rx1Var.b2;
                        if (wt1Var == null) {
                        }
                        eu1Var = rx1Var.e0;
                        if (eu1Var != null) {
                            f9 = Math.max(f9, !n02Var.f ? 0.0f : Math.max(0.0f, n02Var.getMeasuredHeight() - (n02Var.c.getTranslationY() + n02Var.e)));
                        }
                        float f452 = f39 + f8;
                        float f462 = measuredHeight42 - f9;
                        if (wf2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + rx1Var.E0.getLeft());
                        f452 = Math.max(f452, view.getY() + rx1Var.E0.getY());
                        right2 = Math.min(right2, view.getX() + rx1Var.E0.getLeft() + view.getMeasuredWidth());
                        f462 = Math.min(f462, view.getY() + rx1Var.E0.getY() + view.getMeasuredHeight());
                        f10 = f462;
                        f11 = f452;
                        float f472 = right2;
                        float max22 = Math.max(left2, rx1Var.x7());
                        if (f11 >= f10) {
                        }
                        nh7Var2 = nh7Var;
                        if (nh7Var2 != null) {
                        }
                        if (nh7Var2 != null) {
                        }
                        arrayList3.add(wf2Var2);
                        if (nh7Var2 != null) {
                        }
                        arrayList2.add(wf2Var2);
                        if (nh7Var2 != null) {
                        }
                        arrayList5.add(wf2Var2);
                        if (nh7Var2 != null) {
                        }
                        arrayList6.add(wf2Var2);
                        num2 = rx1Var.l9;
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
                        ew1Var2 = this;
                        canvas3 = canvas;
                    } else {
                        f6 = 1.0f;
                        qh7Var2 = currentMessagesGroup;
                        i3 = childCount;
                        i4 = i8;
                        z = z5;
                        d00Var = d00Var2;
                        f17 = f3;
                        f18 = f39;
                        ew1Var2 = this;
                    }
                    i8 = i4 + 1;
                    y = f18;
                    ew1Var3 = ew1Var2;
                    d00Var2 = d00Var;
                    f = f6;
                    currentMessagesGroup = qh7Var2;
                    childCount = i3;
                    f2 = f17;
                    z5 = z;
                }
                ew1Var = ew1Var3;
                qh7 qh7Var3 = currentMessagesGroup;
                f5 = f;
                float f55 = y;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i16 = 0; i16 < size3; i16++) {
                        ew1Var.S(canvas3, f55, (wf2) arrayList3.get(i16), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i17 = i2; i17 < size4; i17++) {
                        ew1Var.S(canvas3, f55, (wf2) arrayList2.get(i17), 1);
                    }
                    arrayList2.clear();
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i18 = i2; i18 < size5; i18++) {
                        wf2 wf2Var6 = (wf2) arrayList.get(i18);
                        if (wf2Var6.getCurrentPosition() != null || wf2Var6.getTransitionParams().x0) {
                            ew1Var.S(canvas3, f55, wf2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i19 = i2; i19 < size6; i19++) {
                        wf2 wf2Var7 = (wf2) arrayList4.get(i19);
                        if (wf2Var7.getCurrentPosition() != null || wf2Var7.getTransitionParams().x0) {
                            ew1Var.S(canvas3, f55, wf2Var7, 3);
                        }
                    }
                }
                if (rx1Var.l9 != null && qh7Var3 != null) {
                    if (rx1Var.c9 != null) {
                        rx1Var.d9.reset();
                        float measuredWidth5 = ew1Var.getMeasuredWidth() / rx1Var.a9.getWidth();
                        rx1Var.d9.postScale(measuredWidth5, measuredWidth5);
                        rx1Var.b9.setLocalMatrix(rx1Var.d9);
                        rx1Var.c9.setAlpha((int) (rx1Var.k9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, ew1Var.getMeasuredWidth(), ew1Var.getMeasuredHeight(), rx1Var.c9);
                        canvas3 = canvas;
                    } else {
                        rx1Var.e9.setAlpha((int) (rx1Var.g9 * 255.0f * rx1Var.j9));
                        canvas.drawRect(0.0f, 0.0f, ew1Var.getMeasuredWidth(), ew1Var.getMeasuredHeight(), rx1Var.e9);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i20 = i2; i20 < size7; i20++) {
                        wf2 wf2Var8 = (wf2) arrayList4.get(i20);
                        if (wf2Var8.getCurrentPosition() != null || wf2Var8.getTransitionParams().x0) {
                            ew1Var.S(canvas3, f55, wf2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
                if (rx1Var.l9 == null) {
                    float f56 = rx1Var.j9;
                    if (f56 < f5) {
                        if (rx1Var.c9 != null) {
                            rx1Var.d9.reset();
                            float measuredWidth6 = ew1Var.getMeasuredWidth() / rx1Var.a9.getWidth();
                            rx1Var.d9.postScale(measuredWidth6, measuredWidth6);
                            rx1Var.b9.setLocalMatrix(rx1Var.d9);
                            rx1Var.c9.setAlpha((int) (rx1Var.k9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, ew1Var.getMeasuredWidth(), ew1Var.getMeasuredHeight(), rx1Var.c9);
                            canvas3 = canvas;
                        } else {
                            rx1Var.e9.setAlpha((int) ((f5 - f56) * rx1Var.g9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, ew1Var.getMeasuredWidth(), ew1Var.getMeasuredHeight(), rx1Var.e9);
                            canvas3 = canvas;
                        }
                    }
                }
            }
            ew1Var = ew1Var3;
            f5 = 1.0f;
            f3 = 0.0f;
            f4 = 20.0f;
            if (rx1Var.l9 == null) {
            }
        } else {
            canvas3 = canvas;
            ew1Var = ew1Var3;
            f3 = 0.0f;
            f4 = 20.0f;
        }
        if (rx1Var.i9 != null || rx1Var.va.a.size() > 0) {
            wt1 wt1Var4 = rx1Var.b2;
            if (wt1Var4 == null || wt1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, rx1Var.C1, SystemClock.uptimeMillis());
            }
            vt1 vt1Var = rx1Var.q3;
            if (vt1Var != null && vt1Var.getTag() != null) {
                super.drawChild(canvas3, rx1Var.q3, SystemClock.uptimeMillis());
            }
            ut1 ut1Var = rx1Var.r3;
            if (ut1Var != null && ut1Var.getTag() != null) {
                super.drawChild(canvas3, rx1Var.r3, SystemClock.uptimeMillis());
            }
            hs4 hs4Var = rx1Var.S9;
            if (hs4Var != null) {
                super.drawChild(canvas3, hs4Var, SystemClock.uptimeMillis());
            }
            yi9 yi9Var = rx1Var.Ga;
            if (yi9Var != null) {
                super.drawChild(canvas3, yi9Var, SystemClock.uptimeMillis());
            }
            ns5 ns5Var3 = rx1Var.x2;
            if (ns5Var3 != null) {
                super.drawChild(canvas3, ns5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = rx1Var.R3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, rx1Var.R3, SystemClock.uptimeMillis());
            }
            bv1 bv1Var = rx1Var.S3;
            if (bv1Var != null && bv1Var.getVisibility() == 0) {
                super.drawChild(canvas3, rx1Var.S3, SystemClock.uptimeMillis());
            }
            ns5 ns5Var4 = rx1Var.Q1;
            if (ns5Var4 != null && ns5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, rx1Var.Q1, SystemClock.uptimeMillis());
            }
            ov1 ov1Var = rx1Var.U1;
            if (ov1Var != null && ov1Var.getVisibility() == 0) {
                super.drawChild(canvas3, rx1Var.U1, SystemClock.uptimeMillis());
            }
            ns5 ns5Var5 = rx1Var.S1;
            if (ns5Var5 != null && ns5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, rx1Var.S1, SystemClock.uptimeMillis());
            }
            eu1 eu1Var2 = rx1Var.e0;
            if (eu1Var2 != null && eu1Var2.P != null) {
                canvas3.save();
                canvas3.translate(rx1Var.e0.P.getX() + rx1Var.e0.getX(), rx1Var.e0.P.getY() + rx1Var.e0.getY());
                rx1Var.e0.P.draw(canvas3);
                canvas3.restore();
            }
        }
        if (rx1Var.Ya > 0 && ew1Var.f < an.M(f4)) {
            int themedColor = rx1Var.getThemedColor(ord.X5);
            Paint paint = ew1Var.h0;
            if (paint == null) {
                paint = new Paint();
                ew1Var.h0 = paint;
            }
            if (ew1Var.i0 != themedColor) {
                ew1Var.i0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, ew1Var.getMeasuredHeight() - rx1Var.Ya, ew1Var.getMeasuredWidth(), ew1Var.getMeasuredHeight(), ew1Var.h0);
            canvas3 = canvas6;
        }
        eh2 eh2Var = rx1Var.ya;
        if (eh2Var != null && eh2Var.W > f3 && !eh2Var.V) {
            int inputBubbleTop = (int) rx1Var.Y.getInputBubbleTop();
            int inputBubbleBottom = (int) rx1Var.Y.getInputBubbleBottom();
            rx1 rx1Var2 = rx1Var.Ca;
            int i21 = inputBubbleTop - ((int) ((rx1Var2 == null ? f3 : rx1Var2.xa) * rx1Var.Da));
            eh2 eh2Var2 = rx1Var.ya;
            ew1Var.getMeasuredWidth();
            eh2Var2.b(canvas3, i21, inputBubbleBottom);
        }
        if (rx1Var.Ca != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, ew1Var.getMeasuredWidth(), ew1Var.getMeasuredHeight(), (int) (rx1Var.Da * 255.0f), 31);
            canvas3 = canvas;
            rx1Var.Ca.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        rx1Var.gb.e(canvas3);
        if (i6 >= 0) {
            canvas3.restore();
        }
        if (rx1Var.Ta) {
            canvas3.save();
            aVar = ((e) rx1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) rx1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) rx1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) rx1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (rx1Var.Ua * 255.0f), 31);
            aVar5 = ((e) rx1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        rx1 rx1Var = this.s0;
        if (rx1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            rx1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        av1 av1Var;
        rx1 rx1Var = this.s0;
        r22 r22Var = rx1Var.g4;
        if (r22Var != null) {
            r22Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (av1Var = rx1Var.ob) == null || !av1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        av1Var.a(true);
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
        mu1 mu1Var;
        yw5 yw5Var;
        yw5 yw5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        rx1 rx1Var = this.s0;
        r22 r22Var = rx1Var.g4;
        if (r22Var != null) {
            r22Var.f();
        }
        if (an.E || rx1Var.isInBubbleMode()) {
            j94 emojiView = rx1Var.e0.getEmojiView();
            eu1 eu1Var = rx1Var.e0;
            y = emojiView != null ? eu1Var.getEmojiView().getY() : eu1Var.getY();
        } else {
            y = rx1Var.e0.getY();
        }
        View view = rx1Var.i9;
        if (view != null) {
            aVar = ((e) rx1Var).actionBar;
        }
        eu1 eu1Var2 = rx1Var.e0;
        if (eu1Var2 == null || !eu1Var2.r4 || motionEvent.getY() >= y) {
            rx1Var.P9 = motionEvent.getY();
            bqd m = rx1Var.D9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!rx1Var.D9.w() || !rx1Var.D9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                zt1 zt1Var = rx1Var.J1;
                if (zt1Var != null) {
                    if (rx1Var.N3 != null) {
                        z = zt1Var.B(motionEvent);
                        if (rx1Var.J1.L) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !rx1Var.D9.w() || (motionEvent.getY() >= rx1Var.E0.getTop() && motionEvent.getY() <= rx1Var.E0.getBottom())) {
                            mu1Var = rx1Var.fb;
                            if (!mu1Var.n) {
                                return mu1Var.h(motionEvent);
                            }
                            mq4 mq4Var = mq4.f;
                            if (mq4Var == null || !mq4Var.a) {
                                if (rx1Var.isInPreviewMode() && rx1Var.sa) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (rx1Var.C1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                ta7 ta7Var = rx1Var.C1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (ta7Var != null) {
                                                    ((vx1) ta7Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = an.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], an.M(56.0f) + i4, an.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        kt1 kt1Var = rx1Var.t1;
                                        if (kt1Var != null) {
                                            kt1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = an.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], rx1Var.t1.getMeasuredWidth() + i5, rx1Var.t1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.m0 = motionEvent.getX();
                                                    this.n0 = motionEvent.getY();
                                                    this.o0 = SystemClock.elapsedRealtime();
                                                    this.p0 = z3;
                                                    kt1 kt1Var2 = rx1Var.t1;
                                                    if (kt1Var2 != null) {
                                                        kt1Var2.l0.c(z3);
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
                                        kt1 kt1Var3 = rx1Var.t1;
                                        if (kt1Var3 != null) {
                                            kt1Var3.l0.c(false);
                                        }
                                        if (this.p0 || (w0h.a(this.m0, this.n0, motionEvent.getX(), motionEvent.getY()) < an.M(6.0f) && SystemClock.elapsedRealtime() - this.o0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.p0) {
                                                yw5Var2 = ((e) rx1Var).parentLayout;
                                                rx1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) yw5Var2).S(ProfileActivity.m3(rx1Var.q6));
                                            } else {
                                                yw5Var = ((e) rx1Var).parentLayout;
                                                ((ActionBarLayout) yw5Var).p();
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
                                le0 le0Var = (le0) mq4.p().d;
                                if (le0Var != null) {
                                    le0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (rx1Var.D9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = zt1Var.e;
                        if (zt1Var.L) {
                            zt1Var.M = true;
                            zt1Var.L = false;
                            zt1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                zt1Var.F(view2, zt1Var.H ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            zt1Var.d = 0;
                            zt1Var.c = 1.0f;
                            voe voeVar = zt1Var.Q;
                            if (voeVar != null) {
                                voeVar.g(1.0f, 0, zt1Var.b);
                            }
                            zt1Var.w(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                mu1Var = rx1Var.fb;
                if (!mu1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rx1 rx1Var = this.s0;
        n4e n4eVar = rx1Var.r0;
        float progress = (view == n4eVar || (view != null && (view == this.P || view == this.Q)) || view == rx1Var.d0 || (view instanceof w4b) || n4eVar == null) ? 0.0f : n4eVar.getProgress() * rx1Var.r0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public rx1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(ord.oa);
        ColorDrawable colorDrawable = this.q0;
        if (colorDrawable != null && this.r0 == themedColor) {
            return colorDrawable;
        }
        ColorDrawable colorDrawable2 = new ColorDrawable(themedColor);
        this.q0 = colorDrawable2;
        this.r0 = themedColor;
        return colorDrawable2;
    }

    @Override // b6b
    public int getKeyboardHeight() {
        if (this.s0.yb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // b6b
    public Drawable getNewDrawable() {
        if (pxa.B0) {
            return getCompactBackground();
        }
        Drawable m = this.s0.Na.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // b6b
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.s0.Na.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        yw5 yw5Var;
        yw5 yw5Var2;
        yw5 yw5Var3;
        pt1 pt1Var;
        super.onAttachedToWindow();
        rx1 rx1Var = this.s0;
        if (rx1Var.yb) {
            this.L.b = rx1Var.q1;
        } else {
            yw5Var = ((e) rx1Var).parentLayout;
            if (yw5Var != null) {
                yw5Var2 = ((e) rx1Var).parentLayout;
                if (((ActionBarLayout) yw5Var2).b) {
                    kb kbVar = this.L;
                    yw5Var3 = ((e) rx1Var).parentLayout;
                    kbVar.b = (FrameLayout) yw5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.L.c();
        rx1Var.e0.setAdjustPanLayoutHelper(this.L);
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && ((vh7Var.s4() || vh7.X4(vh7Var.k)) && vh7Var.T == 0 && vh7.E0(vh7Var.k) == rx1Var.q6)) {
            MediaController.x().o0(rx1Var.l6(false), rx1Var.S8, rx1Var.Q8, true);
        }
        eh2 eh2Var = rx1Var.ya;
        if (eh2Var != null) {
            eh2Var.J.H();
            pn pnVar = eh2Var.p0;
            if (pnVar != null && (pt1Var = eh2Var.e0) != null) {
                pnVar.b(pt1Var);
            }
            e38.f(eh2Var.i0).b(eh2Var, 2);
        }
        rx1Var.gb.i();
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        pt1 pt1Var;
        super.onDetachedFromWindow();
        this.L.d();
        rx1 rx1Var = this.s0;
        eh2 eh2Var = rx1Var.ya;
        if (eh2Var != null) {
            e38.f(eh2Var.i0).n(eh2Var, 2);
            eh2Var.J.J();
            pn pnVar = eh2Var.p0;
            if (pnVar != null && (pt1Var = eh2Var.e0) != null) {
                pnVar.o(pt1Var);
            }
            eh2Var.U = 0.0f;
            eh2Var.T = 0L;
            rx1Var.ya = null;
        }
        rx1Var.gb.j();
        an.h3(new wd((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        rx1 rx1Var;
        ya1 ya1Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (ya1Var = (rx1Var = this.s0).R2) == null || !ya1Var.a() || rx1Var.R2.getTag() == null) {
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
    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        rx1 rx1Var = this.s0;
        d00 d00Var = rx1Var.w;
        int i12 = (measuredWidth - rx1Var.Vb) - rx1Var.Wb;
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
                int i15 = i14 & e38.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    h = g19.h(i12, measuredWidth2, 2, rx1Var.Vb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = rx1Var.Vb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) rx1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) rx1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) rx1Var).actionBar;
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
                            if (childAt != rx1Var.va && childAt != rx1Var.Ga && childAt != rx1Var.Y && !(childAt instanceof os5) && childAt != rx1Var.r0) {
                                if (childAt instanceof bqd) {
                                    i10 = rx1Var.jb;
                                } else if (childAt == rx1Var.j1) {
                                    aVar3 = ((e) rx1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) rx1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (rx1Var.e0.a1(childAt)) {
                                    if (!an.E) {
                                        z2 = ((e) rx1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = rx1Var.e0.getBottom();
                                        }
                                    }
                                    i9 = rx1Var.e0.getTop() - childAt.getMeasuredHeight();
                                    M = an.M(1.0f);
                                    i9 += M;
                                } else {
                                    eu1 eu1Var = rx1Var.e0;
                                    if (eu1Var != null && (childAt == eu1Var.G2 || childAt == eu1Var.F2)) {
                                        i9 = g19.C(7.0f, d00Var.e(), i9);
                                        i6 -= an.M(3.0f);
                                    } else if (childAt == rx1Var.P2) {
                                        i9 = g19.C(7.0f, d00Var.e(), i9);
                                    } else if (eu1Var != null && childAt == eu1Var.i1) {
                                        i9 = g19.C(9.0f, d00Var.e(), i9);
                                    } else if (childAt == rx1Var.E0 || childAt == rx1Var.C0 || childAt == rx1Var.q3 || childAt == rx1Var.r3 || childAt == rx1Var.s3) {
                                        i10 = rx1Var.jb;
                                    } else if (childAt != rx1Var.V) {
                                        aVar = ((e) rx1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (rx1Var.isInPreviewMode()) {
                                                M = an.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == rx1Var.Q8) {
                                            aVar2 = ((e) rx1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != rx1Var.u3 && childAt != rx1Var.v3 && childAt != rx1Var.B0) {
                                            if (childAt instanceof xi7) {
                                                i9 = an.m;
                                            } else if (childAt != rx1Var.Z) {
                                                if (childAt != rx1Var.g4) {
                                                }
                                            }
                                        }
                                    } else if (eu1Var.g1()) {
                                        i9 -= an.M(48.0f);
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
                    h = (measuredWidth - rx1Var.Wb) - measuredWidth2;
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
        rx1Var.W7();
        rx1Var.Y7();
        rx1Var.Od(false, false);
        K();
        rx1Var.M5();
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
        q51 q51Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        kt1 kt1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        r6 r6Var;
        a aVar8;
        t7 t7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        rx1 rx1Var = this.s0;
        d00 d00Var = rx1Var.w;
        int i7 = (size - rx1Var.Vb) - rx1Var.Wb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        wa5 wa5Var = rx1Var.R.a;
        if (wa5Var instanceof ab5) {
            ab5 ab5Var = (ab5) wa5Var;
            ab5Var.h = i7;
            ab5Var.n = size2;
        }
        int i8 = 0;
        if (this.c0 != i7) {
            rx1Var.Y4 = false;
            this.c0 = makeMeasureSpec;
            z4 = ((e) rx1Var).inPreviewMode;
            if (z4 || (user = rx1Var.f) == null || !user.self) {
                rx1Var.ta = false;
            } else {
                i5b titleTextView = rx1Var.t1.getTitleTextView();
                if (i7 - an.M(152.0f) > an.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !rx1Var.ua;
                    rx1Var.ta = z5;
                    if (!z5 || rx1Var.ua || zfe.x(rx1Var.f)) {
                        kt1Var = rx1Var.t1;
                        if (kt1Var != null && kt1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) rx1Var.t1.getLayoutParams()).rightMargin = an.M(rx1Var.k4 != 3 && ((t7Var = rx1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        kt1 kt1Var2 = rx1Var.t1;
                        if (kt1Var2 != null && kt1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) rx1Var.t1.getLayoutParams()).rightMargin = an.M(52.0f);
                        }
                    }
                    if (rx1Var.ta) {
                        t7 t7Var4 = rx1Var.n0;
                        if (t7Var4 != null) {
                            t7Var4.S(40);
                        }
                        t7 t7Var5 = rx1Var.t0;
                        if (t7Var5 != null) {
                            t7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) rx1Var).actionBar;
                        if (!aVar8.r0 && (t7Var3 = rx1Var.t0) != null) {
                            t7Var3.setVisibility(0);
                        }
                        t7 t7Var6 = rx1Var.n0;
                        if (t7Var6 != null) {
                            t7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) rx1Var).actionBar;
                    if (!aVar7.r0 && (r6Var = rx1Var.u0) != null) {
                        r6Var.e((rx1Var.ua || rx1Var.ta) ? 8 : 0);
                    }
                    t7Var2 = rx1Var.n0;
                    if (t7Var2 != null) {
                        TLRPC.UserFull userFull = rx1Var.z8;
                        if (rx1Var.ua) {
                            t7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            t7Var2.S(32);
                        }
                    }
                    rx1Var.Y4 = false;
                } else {
                    rx1Var.ta = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            kt1Var = rx1Var.t1;
            if (kt1Var != null) {
                ((ViewGroup.MarginLayoutParams) rx1Var.t1.getLayoutParams()).rightMargin = an.M(rx1Var.k4 != 3 && ((t7Var = rx1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (rx1Var.ta) {
            }
            aVar7 = ((e) rx1Var).actionBar;
            if (!aVar7.r0) {
                r6Var.e((rx1Var.ua || rx1Var.ta) ? 8 : 0);
            }
            t7Var2 = rx1Var.n0;
            if (t7Var2 != null) {
            }
            rx1Var.Y4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) rx1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) rx1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) rx1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + rx1Var.Xa >= an.M(20.0f);
        if (this.b0 != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (rx1Var.Ya > 0 && keyboardHeight <= an.M(20.0f)) {
            i3 = rx1Var.Ya;
            rx1Var.Xa = i3;
        } else if (keyboardHeight <= an.M(20.0f)) {
            i3 = rx1Var.e0.Z0() ? rx1Var.e0.getEmojiPadding() : 0;
            rx1Var.Xa = i3;
        } else {
            rx1Var.Xa = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + rx1Var.Xa >= an.M(20.0f);
        if (MediaController.x().y0 != null && MediaController.x().y0.s4() && z6 != z7) {
            for (int i9 = 0; i9 < rx1Var.E0.getChildCount(); i9++) {
                View childAt = rx1Var.E0.getChildAt(i9);
                if (childAt instanceof wf2) {
                    vh7 messageObject = ((wf2) childAt).getMessageObject();
                    if (messageObject.s4() && MediaController.x().H(messageObject)) {
                        rx1Var.E0.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0) {
                            rx1Var.G0.h1(U, (int) (((((rx1Var.E0.getMeasuredHeight() - rx1Var.Y9) - rx1Var.kb) + ((this.f + rx1Var.Xa) - r1)) - (z7 ? an.u : an.g3(rx1Var.p8(), pxa.B0))) / 2.0f), false);
                            rx1Var.H0.g(U);
                            this.L.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(rx1Var.e0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) rx1Var).inPreviewMode;
                            if (!z || rx1Var.yb) {
                                this.a0 = 0;
                            } else {
                                this.a0 = rx1Var.e0.getMeasuredHeight();
                            }
                            rx1Var.jb = 0;
                            rx1Var.kb = 0;
                            if (pxa.f() && !rx1Var.yb && rx1Var.L != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = rx1Var.M;
                                rx1Var.jb = i11;
                                rx1Var.kb = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != rx1Var.e0) {
                                    aVar4 = ((e) rx1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == rx1Var.E0 || childAt2 == rx1Var.C0 || (childAt2 instanceof bqd)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(an.M(10.0f), rx1Var.jb + size2 + rx1Var.kb), TLObject.FLAG_30));
                                        } else if (childAt2 == rx1Var.V) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = an.M(10.0f);
                                            int i13 = i10 - this.a0;
                                            z3 = ((e) rx1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, an.M((rx1Var.e0.g1() ? 48 : i8) + 2) + (i13 - (z3 ? an.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == rx1Var.u3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            rx1Var.u3.setInternalPadding(an.M(12.0f) + d00Var.e() + ((int) rx1Var.Kd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == rx1Var.v3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - d00Var.e()) - ((int) rx1Var.Kd)) - an.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == rx1Var.j1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (rx1Var.e0.a1(childAt2)) {
                                            g12 g12Var = rx1Var.e0.z2;
                                            if (childAt2 == g12Var && g12Var != null) {
                                                i12 = g12Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) rx1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.a0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, an.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (an.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.a0) + measuredHeight) - an.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, an.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            wt1 wt1Var = rx1Var.b2;
                                            if (childAt2 == wt1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wt1Var.getLayoutParams();
                                                ue7 adapter = rx1Var.b2.getAdapter();
                                                if (adapter.A0 == null || adapter.l0) {
                                                    rx1Var.b2.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    rx1Var.b2.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == rx1Var.D9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + rx1Var.jb;
                                                if (keyboardHeight <= an.M(20.0f) || getLayoutParams().height >= 0 || rx1Var.yb) {
                                                    fw1 fw1Var = rx1Var.D9;
                                                    fw1Var.d0 = 0;
                                                    fw1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    fw1 fw1Var2 = rx1Var.D9;
                                                    fw1Var2.d0 = keyboardHeight;
                                                    fw1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof xi7) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - an.m) - an.n, TLObject.FLAG_30));
                                            } else if (childAt2 == rx1Var.k2) {
                                                aVar5 = ((e) rx1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) rx1Var).actionBar;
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
                            if (rx1Var.X4) {
                                rx1Var.Y4 = true;
                                rx1Var.W7();
                                rx1Var.Y7();
                                rx1Var.X4 = false;
                                pt1 pt1Var = rx1Var.E0;
                                pt1Var.measure(View.MeasureSpec.makeMeasureSpec(pt1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(rx1Var.E0.getMeasuredHeight(), TLObject.FLAG_30));
                                rx1Var.Y4 = false;
                            }
                            i5 = rx1Var.S4;
                            if (i5 != -1) {
                                an.h3(new bf((Object) this, i5, (byte) 21));
                                rx1Var.S4 = -1;
                            }
                            q51Var = q51.x;
                            if (q51Var != null && rx1Var.nd != null) {
                                q51Var.l();
                            }
                            rx1Var.l5();
                            this.b0 = size2;
                        }
                    }
                }
            }
        }
        zz1 zz1Var = rx1Var.e0.P4;
        an.r(zz1Var);
        zz1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(rx1Var.e0, makeMeasureSpec, 0, i2, 0);
        z = ((e) rx1Var).inPreviewMode;
        if (z) {
        }
        this.a0 = 0;
        rx1Var.jb = 0;
        rx1Var.kb = 0;
        if (pxa.f()) {
            int i112 = rx1Var.M;
            rx1Var.jb = i112;
            rx1Var.kb = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (rx1Var.X4) {
        }
        i5 = rx1Var.S4;
        if (i5 != -1) {
        }
        q51Var = q51.x;
        if (q51Var != null) {
            q51Var.l();
        }
        rx1Var.l5();
        this.b0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        rx1 rx1Var = this.s0;
        rn0.d(rx1Var.Y8, rx1Var.fragmentView);
        rx1Var.Z8.d();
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
        rx1 rx1Var = this.s0;
        rx1Var.ba = i2;
        rx1Var.W7();
        rx1Var.Y7();
    }
}
