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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.l;
import org.telegram.ui.Components.r;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pu1 extends osa {
    public final nu1 A0;
    public final RectF B0;
    public float C0;
    public float D0;
    public long E0;
    public boolean F0;
    public ColorDrawable G0;
    public final /* synthetic */ bw1 H0;
    public int q0;
    public int r0;
    public int s0;
    public final ArrayList t0;
    public final ArrayList u0;
    public final ArrayList v0;
    public final ArrayList w0;
    public Paint x0;
    public int y0;
    public final nu1 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [nu1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [nu1] */
    public pu1(bw1 bw1Var, Context context, qo5 qo5Var) {
        super(context, qo5Var);
        this.H0 = bw1Var;
        final byte b = 0;
        this.q0 = 0;
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.z0 = new sm5(this) { // from class: nu1
            public final /* synthetic */ pu1 b;

            {
                this.b = this;
            }

            @Override // sm5
            public final void a(mkb mkbVar, RectF rectF) {
                byte b2 = b;
                mkbVar.b = true;
            }

            @Override // sm5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        bw1 bw1Var2 = this.b.H0;
                        if (bw1Var2.A0.d1() && bw1Var2.A0.getOverScrollMode() != 2) {
                            bw1Var2.A0.e(canvas, rectF);
                            break;
                        } else {
                            bw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = bw1Var2.A0.getChildCount();
                                wr1 wr1Var = bw1Var2.A0;
                                if (i >= childCount) {
                                    wr1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = wr1Var.getChildAt(i);
                                    if (!bw1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof ld2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ld2 ld2Var = (ld2) childAt;
                                            if (ld2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, ld2Var.W);
                                                ld2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            bw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (ld2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(ld2Var.getX(), ld2Var.getY());
                                                ld2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof em1;
                                            wr1 wr1Var2 = bw1Var2.A0;
                                            if (z) {
                                                wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((em1) childAt).L(canvas);
                                                canvas.restore();
                                            } else {
                                                wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        pu1 pu1Var = this.b;
                        bw1 bw1Var3 = pu1Var.H0;
                        RectF rectF2 = pu1Var.B0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, pu1Var.getWidth(), pu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = bw1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, wtb.l0(wtb.p1(f * 0.85f, bw1Var3.getThemedColor(wtb.d6))));
                            }
                            rl0.b(pu1Var.z0, canvas, rectF, bw1Var3.A0, pu1Var, i2);
                            ru ruVar = bw1Var3.a4;
                            if (ruVar != null) {
                                rl0.b(ruVar, canvas, rectF, ruVar, pu1Var, i3);
                            }
                            is1 is1Var = bw1Var3.F1;
                            if (is1Var != null && is1Var.getVisibility() == 0) {
                                int childCount2 = bw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = bw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof jw1) && childAt2.getVisibility() == 0) {
                                        pu1 pu1Var2 = ((jw1) childAt2).a.m1;
                                        rl0.a(pu1Var2.A0, canvas, rectF, pu1Var2, pu1Var);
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
        this.A0 = new sm5(this) { // from class: nu1
            public final /* synthetic */ pu1 b;

            {
                this.b = this;
            }

            @Override // sm5
            public final void a(mkb mkbVar, RectF rectF) {
                byte b22 = b2;
                mkbVar.b = true;
            }

            @Override // sm5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        bw1 bw1Var2 = this.b.H0;
                        if (bw1Var2.A0.d1() && bw1Var2.A0.getOverScrollMode() != 2) {
                            bw1Var2.A0.e(canvas, rectF);
                            break;
                        } else {
                            bw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = bw1Var2.A0.getChildCount();
                                wr1 wr1Var = bw1Var2.A0;
                                if (i >= childCount) {
                                    wr1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = wr1Var.getChildAt(i);
                                    if (!bw1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof ld2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ld2 ld2Var = (ld2) childAt;
                                            if (ld2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, ld2Var.W);
                                                ld2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            bw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (ld2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(ld2Var.getX(), ld2Var.getY());
                                                ld2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof em1;
                                            wr1 wr1Var2 = bw1Var2.A0;
                                            if (z) {
                                                wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((em1) childAt).L(canvas);
                                                canvas.restore();
                                            } else {
                                                wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        pu1 pu1Var = this.b;
                        bw1 bw1Var3 = pu1Var.H0;
                        RectF rectF2 = pu1Var.B0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, pu1Var.getWidth(), pu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = bw1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, wtb.l0(wtb.p1(f * 0.85f, bw1Var3.getThemedColor(wtb.d6))));
                            }
                            rl0.b(pu1Var.z0, canvas, rectF, bw1Var3.A0, pu1Var, i2);
                            ru ruVar = bw1Var3.a4;
                            if (ruVar != null) {
                                rl0.b(ruVar, canvas, rectF, ruVar, pu1Var, i3);
                            }
                            is1 is1Var = bw1Var3.F1;
                            if (is1Var != null && is1Var.getVisibility() == 0) {
                                int childCount2 = bw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = bw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof jw1) && childAt2.getVisibility() == 0) {
                                        pu1 pu1Var2 = ((jw1) childAt2).a.m1;
                                        rl0.a(pu1Var2.A0, canvas, rectF, pu1Var2, pu1Var);
                                    }
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.B0 = new RectF();
        this.I = new ou1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        bw1 bw1Var = this.H0;
        bw1Var.m1.setTranslationY(f);
        aVar = ((e) bw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        ht1 ht1Var = bw1Var.Qb;
        if (ht1Var != null) {
            ht1Var.setTranslationY(bw1Var.D1 != null ? r2.getCurrentHeight() : 0);
        }
        ek5 ek5Var = bw1Var.L1;
        if (ek5Var != null) {
            ek5Var.setTranslationY(0.0f);
        }
        ek5 ek5Var2 = bw1Var.K1;
        if (ek5Var2 != null) {
            ek5Var2.setTranslationY(0.0f);
        }
        bw1Var.f1.setTranslationY(0.0f);
        bw1Var.R.setTranslationY(0.0f);
        bw1Var.V9 = 0.0f;
        bw1Var.W9 = 0.0f;
        bw1Var.m1.setBackgroundTranslation(0);
        r rVar = bw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        y81 y81Var = bw1Var.N2;
        if (y81Var != null) {
            tl0 tl0Var = (tl0) y81Var.b;
            tl0Var.u = 0.0f;
            tl0Var.d.invalidate();
        }
        bw1Var.setFragmentPanTranslationOffset(0);
        bw1Var.N7();
    }

    @Override // osa
    public final boolean P() {
        return false;
    }

    @Override // osa
    public final boolean Q() {
        return false;
    }

    @Override // osa
    public final int R() {
        d51 d51Var = this.H0.Y1;
        if (d51Var == null || !d51Var.isShowing()) {
            return super.R();
        }
        this.f = 0;
        return 0;
    }

    @Override // osa
    public final void U(Drawable drawable) {
        bw1 bw1Var = this.H0;
        m1d m1dVar = bw1Var.Y;
        v25 c = m1dVar.c(drawable);
        float B = ol.B(m1dVar.b(c));
        float B2 = ol.B(m1dVar.a(c));
        bw1Var.wc = B <= 0.721f;
        bw1Var.xc = B2 <= 0.9f;
        bw1Var.N.a = c;
        a35 a35Var = bw1Var.J;
        if (a35Var != null) {
            Iterator it = a35Var.w.iterator();
            while (it.hasNext()) {
                em0 em0Var = ((gm0) it.next()).h0;
                if (em0Var != null) {
                    em0Var.h = true;
                }
            }
        }
        a35 a35Var2 = bw1Var.K;
        if (a35Var2 != null) {
            Iterator it2 = a35Var2.w.iterator();
            while (it2.hasNext()) {
                em0 em0Var2 = ((gm0) it2.next()).h0;
                if (em0Var2 != null) {
                    em0Var2.h = true;
                }
            }
        }
        k02 k02Var = bw1Var.Z;
        if (k02Var != null) {
            k02Var.setOverlayColor(bw1Var.T7() ? bw1Var.getThemedColor(wtb.va) : 0);
            bw1Var.Z.invalidate();
        }
        ob2 ob2Var = bw1Var.U;
        if (ob2Var != null) {
            ob2Var.invalidate();
        }
        bw1Var.m1.invalidate();
        Iterator it3 = bw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        bw1Var.checkSystemBarColors();
    }

    public final void a0(Canvas canvas, float f, ld2 ld2Var, int i) {
        int save = canvas.save();
        bw1 bw1Var = this.H0;
        float x = ld2Var.getX() + bw1Var.A0.getLeft();
        float y = ld2Var.getY() + bw1Var.A0.getY() + ld2Var.getPaddingTop();
        float alpha = ld2Var.a() ? ld2Var.getAlpha() : 1.0f;
        canvas.clipRect(bw1Var.A0.getLeft(), f, bw1Var.A0.getRight(), ((((bw1Var.A0.getY() + bw1Var.A0.getMeasuredHeight()) - bw1Var.ab) - bw1Var.w.e()) - bw1Var.sd) - ol.M(9.0f));
        canvas.translate(x, y);
        ld2Var.setInvalidatesParent(true);
        if (i == 0) {
            ld2Var.A1(alpha, canvas, true);
        } else if (i == 1) {
            ld2Var.h1(canvas, alpha);
        } else if (i == 2) {
            ld2Var.Q0(alpha, canvas, ld2Var.getCurrentPosition() != null && (ld2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = ld2Var.getCurrentPosition() != null && (ld2Var.getCurrentPosition().l & 1) == 0;
            ld2Var.V0(canvas, alpha);
            if (!z) {
                ld2Var.q1(canvas, alpha, null);
            }
        } else if (i == 4 && ((ld2Var.getCurrentPosition() == null || (ld2Var.getCurrentPosition().l & 1) != 0) && bw1Var.e9 != null)) {
            float f2 = (bw1Var.Z8 * bw1Var.c9) / 0.2f;
            canvas.save();
            ld2Var.u1(canvas, bw1Var.e9, f2, bw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            ld2Var.v1(this, canvas, bw1Var.f9, bw1Var.e9, f2);
            canvas.restore();
        }
        ld2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        bw1 bw1Var = this.H0;
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var == null || view != ns1Var.n0) {
            super.addView(view, i, layoutParams);
        } else {
            k02 k02Var = bw1Var.Z;
            int indexOfChild = k02Var != null ? indexOfChild(k02Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        ns1 ns1Var2 = bw1Var.a0;
        if (ns1Var2 != null && view == ns1Var2.n0) {
            xp0 xp0Var = (xp0) view;
            xp0Var.setBackgroundDrawable(bw1Var.L.c(xp0Var.c, bw1Var.E, false));
        }
        ns1 ns1Var3 = bw1Var.a0;
        if (ns1Var3 == null || view != (lVar = ns1Var3.D2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(bw1Var.L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x007f, code lost:
    
        if (r11 != r0.d1) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00a2, code lost:
    
        if (r11 != r0.A0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r11 != r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (r11 == r1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b0(Canvas canvas, View view, long j) {
        y81 y81Var;
        a aVar;
        s87 s87Var;
        boolean z;
        boolean z2;
        qs1 qs1Var;
        s87 s87Var2;
        r rVar;
        a aVar2;
        a aVar3;
        bw1 bw1Var = this.H0;
        boolean z3 = false;
        if ((bw1Var.b9 == null && bw1Var.la.a.size() <= 0) || (view != bw1Var.y1 && view != bw1Var.m3 && view != bw1Var.n3 && view != bw1Var.L9 && view != bw1Var.wa && view != bw1Var.t2 && view != null && view != bw1Var.N3 && view != bw1Var.O3)) {
            if ((view != bw1Var.N3 || !PhotoViewer.r0().V0()) && (!bw1Var.ra || view != bw1Var.A0)) {
                if (bw1Var.Ja) {
                    aVar3 = ((e) bw1Var).actionBar;
                }
                if (view != bw1Var.q3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (y81Var = bw1Var.N2) != null && y81Var.a() && bw1Var.N2.getTag() != null) {
                            aVar = ((e) bw1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        s87Var = MediaController.y().v0;
                        if (s87Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == bw1Var.K8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) bw1Var).actionBar;
                    } else {
                        if (view != bw1Var.A0) {
                            if (view != bw1Var.U) {
                            }
                        }
                        s87Var = MediaController.y().v0;
                        if (s87Var == null && s87Var.T == 0) {
                            z = s87Var.g4();
                            if (z || s87.K4(s87Var.k)) {
                                z2 = true;
                                if (view == bw1Var.K8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-bw1Var.ma) - (bw1Var.ta != 0.0f ? (bw1Var.A0.getMeasuredHeight() - bw1Var.ma) * bw1Var.ta : 0.0f));
                                    if (s87Var != null && s87Var.D == 5) {
                                        if (wtb.k3 != null && bw1Var.M8.d) {
                                            int x = ((int) view.getX()) - ol.M(3.0f);
                                            int y = ((int) view.getY()) - ol.M(2.0f);
                                            canvas.save();
                                            canvas.scale(bw1Var.K8.getScaleX(), bw1Var.K8.getScaleY(), view.getX(), view.getY());
                                            wtb.k3.setAlpha(ds7.d4);
                                            wtb.k3.setBounds(x, y, ol.M(6.0f) + ol.c3(bw1Var.e8(), bw1Var.T7()) + x, ol.M(6.0f) + ol.c3(bw1Var.e8(), bw1Var.T7()) + y);
                                            wtb.k3.draw(canvas);
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-ol.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == bw1Var.U && (rVar = bw1Var.q3) != null && rVar.getVisibility() == 0) {
                                    super.drawChild(canvas, bw1Var.q3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == bw1Var.A0 && s87Var.D != 5 && (qs1Var = bw1Var.K8) != null && qs1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-bw1Var.ma) - (bw1Var.ta != 0.0f ? (bw1Var.A0.getMeasuredHeight() - bw1Var.ma) * bw1Var.ta : 0.0f)) + bw1Var.na);
                                    super.drawChild(canvas, bw1Var.K8, j);
                                    if (bw1Var.L8 != null) {
                                        canvas.save();
                                        canvas.translate(bw1Var.L8.getX(), bw1Var.A0.getY() + bw1Var.L8.getTop());
                                        ld2 ld2Var = bw1Var.L8;
                                        if (z) {
                                            ld2Var.t1(canvas);
                                            invalidate();
                                            bw1Var.L8.invalidate();
                                        } else {
                                            ld2Var.j1(canvas);
                                            ld2 ld2Var2 = bw1Var.L8;
                                            if (!ld2Var2.W9 && ((s87Var2 = ld2Var2.T5) == null || s87Var2.D != 27)) {
                                                ld2Var2.A1(ld2Var2.getAlpha(), canvas, true);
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
                        if (view == bw1Var.K8) {
                        }
                    }
                }
            }
            return true;
        }
        return z3;
    }

    public final boolean c0(View view) {
        if (view == this.M) {
            return true;
        }
        bw1 bw1Var = this.H0;
        return view == bw1Var.N2 || view == bw1Var.F1 || view == bw1Var.L9 || view == bw1Var.Z || view == bw1Var.Z3 || view == bw1Var.n0 || (view instanceof jra);
    }

    /* JADX WARN: Code restructure failed: missing block: B:292:0x06aa, code lost:
    
        if (r0.getTransitionParams().x0 != false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x06ef, code lost:
    
        if ((r6 & 1) != 0) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x06b7, code lost:
    
        if (r6.c != 0) goto L242;
     */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0801 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x054c  */
    @Override // osa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        float f;
        float f2;
        Canvas canvas3;
        pu1 pu1Var;
        float f3;
        int i2;
        int i3;
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        float f4;
        ArrayList arrayList4;
        float f5;
        em1 em1Var;
        n87 n87Var;
        ld2 ld2Var;
        k87 k87Var;
        n87 n87Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        ld2 ld2Var2;
        ArrayList arrayList6;
        oy oyVar;
        boolean z;
        float f6;
        float f7;
        boolean z2;
        fs1 fs1Var;
        float f8;
        float f9;
        ns1 ns1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        float f14;
        float f15;
        View view2;
        k87 k87Var2;
        Integer num;
        float f16;
        pu1 pu1Var2;
        fa9 fa9Var;
        em1 em1Var2;
        float f17;
        rtb rtbVar;
        float f18;
        em1 em1Var3;
        float f19;
        float f20;
        View view3;
        Canvas canvas5;
        sy1 sy1Var;
        ld2 ld2Var3;
        boolean z3;
        int i6;
        a aVar6;
        float f21;
        a aVar7;
        int i7;
        a aVar8;
        a aVar9;
        boolean z4;
        a aVar10;
        yr1 yr1Var;
        pu1 pu1Var3 = this;
        bw1 bw1Var = pu1Var3.H0;
        oy oyVar2 = bw1Var.w;
        ArrayList arrayList7 = bw1Var.F6;
        bw1Var.a0.W2();
        bw1Var.Rc();
        if (bw1Var.Qa || ((yr1Var = bw1Var.B0) != null && yr1Var.k())) {
            bw1Var.Qa = false;
            bw1Var.cd();
        }
        bw1Var.vd(false, false);
        bw1Var.ed();
        ek5 ek5Var = bw1Var.v2;
        if (ek5Var != null && ek5Var.W) {
            ek5Var.z();
        }
        ek5 ek5Var2 = bw1Var.x2;
        if (ek5Var2 != null && ek5Var2.W) {
            ek5Var2.z();
        }
        float f22 = 0.2f;
        float f23 = 2.0f;
        if (bw1Var.Ja) {
            aVar10 = ((e) bw1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), pu1Var3.getMeasuredWidth(), pu1Var3.getMeasuredHeight(), (int) (bw1Var.Ka * 255.0f), 31);
            float f24 = (bw1Var.Ka * 0.2f) + 0.8f;
            canvas2.scale(f24, f24, pu1Var3.getMeasuredWidth() / 2.0f, pu1Var3.getMeasuredHeight() / 2.0f);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        int i8 = i;
        super.dispatchDraw(canvas);
        int size = arrayList7.size();
        int i9 = 0;
        while (true) {
            f = 1.0f;
            f2 = 0.0f;
            if (i9 >= size) {
                break;
            }
            ld2 ld2Var4 = (ld2) arrayList7.get(i9);
            o87 o87Var = ld2Var4.getMessageObject().N1;
            if (o87Var != null) {
                canvas2.save();
                aVar7 = ((e) bw1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) bw1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) bw1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    zs1 zs1Var = bw1Var.D1;
                    int currentHeight = measuredHeight + (zs1Var != null ? zs1Var.getCurrentHeight() : 0);
                    ks1 ks1Var = bw1Var.E1;
                    int currentHeight2 = currentHeight + (ks1Var != null ? ks1Var.getCurrentHeight() : 0);
                    z4 = ((e) bw1Var).inPreviewMode;
                    i7 = currentHeight2 + (z4 ? ol.m : 0);
                } else {
                    i7 = 0;
                }
                f21 = f23;
                canvas2.clipRect(0.0f, i7 + bw1Var.S9, pu1Var3.getWidth(), pu1Var3.getHeight());
                ImageReceiver photoImage = ld2Var4.getPhotoImage();
                ld2Var4.getLocationInWindow(ol.R);
                int topViewEnterProgress = (int) ((bw1Var.a0.getTopViewEnterProgress() * ol.M(48.0f)) + ((int) my6.B(1.0f, o87Var.g, ld2Var4.getTranslationY(), r8[1])));
                boolean z5 = o87Var.h;
                float f25 = o87Var.e;
                float f26 = o87Var.b;
                float f27 = topViewEnterProgress;
                if (z5) {
                    canvas2.translate(f25, ol.S1(f26, f27, o87Var.g));
                } else {
                    canvas2.translate(f25, ol.S1(f26, photoImage.s() + f27, o87Var.g));
                }
                float f28 = o87Var.d;
                canvas2.scale(f28, f28);
                if (!o87Var.h) {
                    canvas2.translate(-photoImage.r(), -photoImage.s());
                }
                ld2Var4.setTimeAlpha(o87Var.f);
                ld2Var4.draw(canvas2);
                canvas2.restore();
            } else {
                f21 = f23;
            }
            i9++;
            f23 = f21;
        }
        float f29 = f23;
        if (bw1Var.e9 == null || bw1Var.b9 == null) {
            if (bw1Var.V8 != null) {
                bw1Var.W8.reset();
                float measuredWidth = pu1Var3.getMeasuredWidth() / bw1Var.T8.getWidth();
                bw1Var.W8.postScale(measuredWidth, measuredWidth);
                bw1Var.U8.setLocalMatrix(bw1Var.W8);
                bw1Var.V8.setAlpha((int) (bw1Var.d9 * 255.0f));
                if (bw1Var.V8.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, pu1Var3.getMeasuredWidth(), pu1Var3.getMeasuredHeight(), bw1Var.V8);
                }
            } else {
                bw1Var.X8.setAlpha((int) (bw1Var.Z8 * 255.0f * (bw1Var.b9 != null ? bw1Var.c9 : 1.0f)));
                if (bw1Var.X8.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, pu1Var3.getMeasuredWidth(), pu1Var3.getMeasuredHeight(), bw1Var.X8);
                }
            }
        }
        if (bw1Var.e9 != null && bw1Var.g9) {
            pu1Var3.invalidate();
        }
        View view4 = bw1Var.b9;
        if (view4 != null) {
            if (view4 == bw1Var.y1) {
                float f30 = bw1Var.c9;
                if (f30 < 1.0f) {
                    bw1Var.X8.setAlpha((int) ((1.0f - f30) * bw1Var.Z8 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, pu1Var3.getMeasuredWidth(), pu1Var3.getMeasuredHeight(), bw1Var.X8);
                } else {
                    canvas3 = canvas;
                }
                pu1Var = pu1Var3;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
                i3 = 1;
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (bw1Var.c9 < 1.0f) {
                    canvas3 = canvas;
                    i6 = 1;
                    canvas3.saveLayerAlpha(bw1Var.b9.getLeft(), bw1Var.b9.getTop(), bw1Var.b9.getRight(), bw1Var.b9.getBottom(), (int) (bw1Var.c9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                    i6 = 1;
                }
                canvas3.translate(bw1Var.b9.getLeft(), bw1Var.b9.getTop());
                View view5 = bw1Var.b9;
                aVar6 = ((e) bw1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(bw1Var.b9.getX() - bw1Var.b9.getLeft(), 0.0f);
                    float measuredWidth2 = bw1Var.b9.getMeasuredWidth() / f29;
                    float measuredHeight2 = bw1Var.b9.getMeasuredHeight() / f29;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, bw1Var.Y8);
                }
                bw1Var.b9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f31 = bw1Var.c9;
                if (f31 < 1.0f) {
                    bw1Var.X8.setAlpha((int) ((1.0f - f31) * bw1Var.Z8 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, pu1Var3.getMeasuredWidth(), pu1Var3.getMeasuredHeight(), bw1Var.X8);
                }
                pu1Var = pu1Var3;
                i3 = i6;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
            } else {
                canvas3 = canvas;
                float y = ((bw1Var.A0.getY() + bw1Var.R9) - bw1Var.T9) - ol.M(4.0f);
                View view6 = bw1Var.b9;
                n87 currentMessagesGroup = view6 instanceof ld2 ? ((ld2) view6).getCurrentMessagesGroup() : null;
                int childCount = bw1Var.A0.getChildCount();
                int i10 = 0;
                boolean z6 = false;
                while (true) {
                    arrayList = pu1Var3.v0;
                    float f32 = f22;
                    arrayList2 = pu1Var3.u0;
                    arrayList3 = pu1Var3.t0;
                    f4 = f2;
                    arrayList4 = pu1Var3.w0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = bw1Var.A0.getChildAt(i10);
                    if (childAt instanceof ld2) {
                        ld2Var = (ld2) childAt;
                        n87Var = ld2Var.getCurrentMessagesGroup();
                        k87Var = ld2Var.getCurrentPosition();
                        em1Var = null;
                    } else {
                        em1Var = childAt instanceof em1 ? (em1) childAt : null;
                        n87Var = null;
                        ld2Var = null;
                        k87Var = null;
                    }
                    float f33 = y;
                    if ((childAt == bw1Var.b9 || (currentMessagesGroup != null && currentMessagesGroup == n87Var)) && childAt.getAlpha() != f4) {
                        if (z6 || ld2Var == null || currentMessagesGroup == null) {
                            n87Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            ld2Var2 = ld2Var;
                            arrayList6 = arrayList4;
                            oyVar = oyVar2;
                            z = true;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            m87 m87Var = currentMessagesGroup.m;
                            n87Var2 = currentMessagesGroup;
                            ld2 ld2Var5 = m87Var.m;
                            i4 = childCount;
                            if (ld2Var5 != null) {
                                float U1 = ld2Var5.U1(true);
                                float f34 = m87Var.a + U1 + m87Var.e;
                                float f35 = m87Var.b + m87Var.f;
                                float f36 = m87Var.c + U1 + m87Var.g;
                                float f37 = f35;
                                float f38 = m87Var.d + m87Var.h;
                                if (!m87Var.j) {
                                    f37 = m87Var.m.getTranslationY() + f37;
                                    f38 = m87Var.m.getTranslationY() + f38;
                                }
                                float M = f37 < (bw1Var.R9 - ((float) bw1Var.T9)) - ((float) ol.M(20.0f)) ? (bw1Var.R9 - bw1Var.T9) - ol.M(20.0f) : f37;
                                view = childAt;
                                float M2 = f38 > ((float) (ol.M(20.0f) + bw1Var.A0.getMeasuredHeight())) ? ol.M(20.0f) + bw1Var.A0.getMeasuredHeight() : f38;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        ld2Var3 = ld2Var;
                                        z3 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    s87 s87Var = (s87) arrayList8.get(i11);
                                    int i13 = i11;
                                    if (bw1Var.o6[s87.B0(s87Var.k) == bw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(s87Var.e1()) < 0) {
                                        ld2Var3 = ld2Var;
                                        z3 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - oyVar2.e()) - bw1Var.sd) - ol.M(9.0f);
                                fs1 fs1Var2 = bw1Var.X1;
                                float d = measuredHeight3 - (fs1Var2 != null ? fs1Var2.d() : f4);
                                fs1 fs1Var3 = bw1Var.X1;
                                canvas3.clipRect(f4, f33 + (fs1Var3 != null ? fs1Var3.e() : f4), getMeasuredWidth(), d);
                                canvas3.translate(f4, bw1Var.A0.getY());
                                boolean z7 = m87Var.k;
                                boolean z8 = m87Var.l;
                                arrayList6 = arrayList4;
                                oyVar = oyVar2;
                                ld2Var2 = ld2Var3;
                                z = true;
                                f6 = 1.0f;
                                m87Var.m.K0(canvas, (int) f34, (int) M, (int) f36, (int) M2, z7, z8, z3, 0);
                                canvas.restore();
                                z2 = true;
                                if (ld2Var2 != null && ld2Var2.getPhotoImage().F()) {
                                    invalidate();
                                }
                                float left = bw1Var.A0.getLeft();
                                float right = bw1Var.A0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - oyVar.e()) - bw1Var.sd) - bw1Var.t7(e7c.c)) - ol.M(f7);
                                fs1Var = bw1Var.X1;
                                if (fs1Var == null) {
                                    float max = Math.max(0.0f, fs1Var.e());
                                    f9 = Math.max(0.0f, bw1Var.X1.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                ns1Var = bw1Var.a0;
                                if (ns1Var != null && (sy1Var = ns1Var.n0) != null) {
                                    f9 = Math.max(f9, !sy1Var.f ? 0.0f : Math.max(0.0f, sy1Var.getMeasuredHeight() - (sy1Var.c.getTranslationY() + sy1Var.e)));
                                }
                                float f39 = f33 + f8;
                                float f40 = measuredHeight4 - f9;
                                if (ld2Var2 != null || !ld2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + bw1Var.A0.getLeft());
                                    f39 = Math.max(f39, view.getY() + bw1Var.A0.getY());
                                    right = Math.min(right, view.getX() + bw1Var.A0.getLeft() + view.getMeasuredWidth());
                                    f40 = Math.min(f40, view.getY() + bw1Var.A0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f40;
                                f11 = f39;
                                float f41 = right;
                                float max2 = Math.max(left, bw1Var.n7());
                                if (f11 >= f10) {
                                    if (view.getAlpha() != f6) {
                                        canvas4 = canvas;
                                        canvas4.saveLayerAlpha(max2, f11, f41, f10, (int) (view.getAlpha() * 255.0f), 31);
                                        f12 = f11;
                                        f13 = f10;
                                        f14 = max2;
                                        f15 = f41;
                                    } else {
                                        canvas4 = canvas;
                                        f12 = f11;
                                        f13 = f10;
                                        f14 = max2;
                                        f15 = f41;
                                        canvas4.save();
                                    }
                                    if (ld2Var2 != null) {
                                        ld2Var2.setInvalidatesParent(z);
                                        ld2Var2.setScrimReaction(bw1Var.e9);
                                    } else if (em1Var != null) {
                                        em1Var.setInvalidatesParent(z);
                                        em1Var.setScrimReaction(bw1Var.e9);
                                    }
                                    canvas4.clipRect(f14, f12, f15, f13);
                                    canvas4.translate(view.getX() + bw1Var.A0.getLeft(), view.getY() + bw1Var.A0.getY());
                                    if (ld2Var2 != null && n87Var2 == null && ld2Var2.L0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, ld2Var2.getPaddingTop());
                                        ld2Var2.M0(canvas4, z, false);
                                        canvas4.restore();
                                    }
                                    if (ld2Var2 != null && n87Var2 == null) {
                                        ld2Var2.b1(canvas4, bw1Var.d9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (ld2Var2 != null && ld2Var2.l2()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, ld2Var2.getPaddingTop());
                                        ld2Var2.i1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (em1Var != null) {
                                        em1Var.L(canvas4);
                                    }
                                    canvas4.restore();
                                    if (ld2Var2 != null) {
                                        ld2Var2.setInvalidatesParent(false);
                                        ld2Var2.setScrimReaction(null);
                                    } else if (em1Var != null) {
                                        em1Var.setInvalidatesParent(false);
                                        em1Var.setScrimReaction(null);
                                    }
                                } else {
                                    canvas4 = canvas;
                                    f12 = f11;
                                    f13 = f10;
                                    f14 = max2;
                                    f15 = f41;
                                    view2 = view;
                                }
                                k87Var2 = k87Var;
                                if (k87Var2 != null) {
                                    if (ld2Var2 != null) {
                                    }
                                    num = bw1Var.e9;
                                    if (num == null && ld2Var2 != null && n87Var2 == null) {
                                        if (bw1Var.V8 != null) {
                                            bw1Var.W8.reset();
                                            float measuredWidth3 = getMeasuredWidth() / bw1Var.T8.getWidth();
                                            bw1Var.W8.postScale(measuredWidth3, measuredWidth3);
                                            bw1Var.U8.setLocalMatrix(bw1Var.W8);
                                            bw1Var.V8.setAlpha((int) (bw1Var.d9 * 255.0f));
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), bw1Var.V8);
                                        } else {
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            bw1Var.X8.setAlpha((int) (bw1Var.Z8 * 255.0f * bw1Var.c9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), bw1Var.X8);
                                        }
                                        if (f11 < f10) {
                                            float f42 = (bw1Var.Z8 * bw1Var.c9) / f32;
                                            float alpha = view3.getAlpha() * bw1Var.c9;
                                            if (alpha < f6) {
                                                int i14 = (int) (alpha * 255.0f);
                                                float f43 = f12;
                                                canvas5 = canvas;
                                                canvas5.saveLayerAlpha(f20, f43, f19, f13, i14, 31);
                                                f12 = f43;
                                            } else {
                                                canvas5 = canvas;
                                                canvas5.save();
                                            }
                                            canvas5.clipRect(f20, f12, f19, f13);
                                            canvas5.translate(view3.getX() + bw1Var.A0.getLeft(), view3.getY() + bw1Var.A0.getY() + view3.getPaddingTop());
                                            ld2Var2.u1(canvas5, bw1Var.e9, f42, bw1Var.a9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + bw1Var.A0.getLeft(), view3.getY() + bw1Var.A0.getY() + view3.getPaddingTop());
                                            ld2Var2.v1(this, canvas5, bw1Var.f9, bw1Var.e9, f42);
                                            pu1Var2 = this;
                                            canvas.restore();
                                        } else {
                                            pu1Var2 = this;
                                        }
                                    } else {
                                        f16 = 0.0f;
                                        pu1Var2 = this;
                                        float f44 = f15;
                                        float f45 = f14;
                                        View view7 = view2;
                                        if (num != null && em1Var != null) {
                                            rtb rtbVar2 = em1Var.h1;
                                            fa9 fa9Var2 = em1Var.F0;
                                            if (bw1Var.V8 == null) {
                                                bw1Var.W8.reset();
                                                float measuredWidth4 = pu1Var2.getMeasuredWidth() / bw1Var.T8.getWidth();
                                                bw1Var.W8.postScale(measuredWidth4, measuredWidth4);
                                                bw1Var.U8.setLocalMatrix(bw1Var.W8);
                                                bw1Var.V8.setAlpha((int) (bw1Var.d9 * 255.0f));
                                                em1Var2 = em1Var;
                                                fa9Var = fa9Var2;
                                                canvas.drawRect(0.0f, 0.0f, pu1Var2.getMeasuredWidth(), pu1Var2.getMeasuredHeight(), bw1Var.V8);
                                            } else {
                                                fa9Var = fa9Var2;
                                                em1Var2 = em1Var;
                                                bw1Var.X8.setAlpha((int) (bw1Var.Z8 * 255.0f * bw1Var.c9));
                                                canvas.drawRect(0.0f, 0.0f, pu1Var2.getMeasuredWidth(), pu1Var2.getMeasuredHeight(), bw1Var.X8);
                                            }
                                            if (f11 < f10) {
                                                float f46 = (bw1Var.Z8 * bw1Var.c9) / f32;
                                                float alpha2 = view7.getAlpha() * bw1Var.c9;
                                                if (alpha2 < f6) {
                                                    float f47 = f12;
                                                    float f48 = f13;
                                                    rtbVar = rtbVar2;
                                                    canvas.saveLayerAlpha(f45, f47, f44, f48, (int) (alpha2 * 255.0f), 31);
                                                    f18 = f48;
                                                    f17 = f47;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f17 = f12;
                                                    rtbVar = rtbVar2;
                                                    f18 = f13;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f45, f17, f44, f18);
                                                canvas3.translate(view7.getX() + bw1Var.A0.getLeft(), view7.getY() + bw1Var.A0.getY() + view7.getPaddingTop());
                                                Integer num2 = bw1Var.e9;
                                                boolean z9 = bw1Var.a9;
                                                fa9Var.getClass();
                                                if (rtbVar != null) {
                                                    em1Var3 = em1Var2;
                                                    rtbVar.c(em1Var3.v0, em1Var3.u0 + ol.M(4.0f), em1Var2.getMeasuredWidth(), em1Var3.w0);
                                                } else {
                                                    em1Var3 = em1Var2;
                                                    wtb.q(em1Var3.v0, em1Var3.u0 + ol.M(4.0f), em1Var3.getMeasuredWidth(), em1Var3.w0);
                                                }
                                                fa9 fa9Var3 = fa9Var;
                                                fa9Var3.A = f46;
                                                fa9Var3.B = z9;
                                                fa9Var3.d(canvas3, em1Var3.x2.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + bw1Var.A0.getLeft(), view7.getY() + bw1Var.A0.getY() + view7.getPaddingTop());
                                                int i15 = bw1Var.f9;
                                                Integer num3 = bw1Var.e9;
                                                fa9Var3.getClass();
                                                if (rtbVar != null) {
                                                    rtbVar.c(em1Var3.v0, em1Var3.u0 + ol.M(4.0f), em1Var3.getMeasuredWidth(), em1Var3.w0);
                                                } else {
                                                    wtb.q(em1Var3.v0, em1Var3.u0 + ol.M(4.0f), em1Var3.getMeasuredWidth(), em1Var3.w0);
                                                }
                                                fa9Var3.A = f46;
                                                fa9Var3.f(pu1Var2, canvas3, i15, num3);
                                                canvas3.restore();
                                                z6 = z2;
                                            }
                                        }
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                } else if (!k87Var2.h) {
                                    if (k87Var2.a == 0) {
                                    }
                                    if (k87Var2 != null || (k87Var2.l & ld2Var2.F()) != 0) {
                                        arrayList5.add(ld2Var2);
                                    }
                                    if (k87Var2 != null) {
                                        int i16 = k87Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = bw1Var.e9;
                                        if (num == null) {
                                        }
                                        f16 = 0.0f;
                                        pu1Var2 = this;
                                        float f442 = f15;
                                        float f452 = f14;
                                        View view72 = view2;
                                        if (num != null) {
                                            rtb rtbVar22 = em1Var.h1;
                                            fa9 fa9Var22 = em1Var.F0;
                                            if (bw1Var.V8 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                        }
                                        canvas3 = canvas;
                                        z6 = z2;
                                    }
                                    arrayList6.add(ld2Var2);
                                    num = bw1Var.e9;
                                    if (num == null) {
                                    }
                                    f16 = 0.0f;
                                    pu1Var2 = this;
                                    float f4422 = f15;
                                    float f4522 = f14;
                                    View view722 = view2;
                                    if (num != null) {
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                }
                                if (k87Var2 != null || k87Var2.h) {
                                    arrayList3.add(ld2Var2);
                                }
                                if (k87Var2 != null || (k87Var2.a == 0 && k87Var2.c == 0 && ld2Var2.k2())) {
                                    arrayList2.add(ld2Var2);
                                }
                                if (k87Var2 != null) {
                                }
                                arrayList5.add(ld2Var2);
                                if (k87Var2 != null) {
                                }
                                arrayList6.add(ld2Var2);
                                num = bw1Var.e9;
                                if (num == null) {
                                }
                                f16 = 0.0f;
                                pu1Var2 = this;
                                float f44222 = f15;
                                float f45222 = f14;
                                View view7222 = view2;
                                if (num != null) {
                                }
                                canvas3 = canvas;
                                z6 = z2;
                            } else {
                                view = childAt;
                                i5 = i10;
                                arrayList5 = arrayList;
                                ld2Var2 = ld2Var;
                                arrayList6 = arrayList4;
                                oyVar = oyVar2;
                                z = true;
                                f6 = 1.0f;
                            }
                        }
                        z2 = z6;
                        if (ld2Var2 != null) {
                            invalidate();
                        }
                        float left2 = bw1Var.A0.getLeft();
                        float right2 = bw1Var.A0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - oyVar.e()) - bw1Var.sd) - bw1Var.t7(e7c.c)) - ol.M(f7);
                        fs1Var = bw1Var.X1;
                        if (fs1Var == null) {
                        }
                        ns1Var = bw1Var.a0;
                        if (ns1Var != null) {
                            f9 = Math.max(f9, !sy1Var.f ? 0.0f : Math.max(0.0f, sy1Var.getMeasuredHeight() - (sy1Var.c.getTranslationY() + sy1Var.e)));
                        }
                        float f392 = f33 + f8;
                        float f402 = measuredHeight42 - f9;
                        if (ld2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + bw1Var.A0.getLeft());
                        f392 = Math.max(f392, view.getY() + bw1Var.A0.getY());
                        right2 = Math.min(right2, view.getX() + bw1Var.A0.getLeft() + view.getMeasuredWidth());
                        f402 = Math.min(f402, view.getY() + bw1Var.A0.getY() + view.getMeasuredHeight());
                        f10 = f402;
                        f11 = f392;
                        float f412 = right2;
                        float max22 = Math.max(left2, bw1Var.n7());
                        if (f11 >= f10) {
                        }
                        k87Var2 = k87Var;
                        if (k87Var2 != null) {
                        }
                        if (k87Var2 != null) {
                        }
                        arrayList3.add(ld2Var2);
                        if (k87Var2 != null) {
                        }
                        arrayList2.add(ld2Var2);
                        if (k87Var2 != null) {
                        }
                        arrayList5.add(ld2Var2);
                        if (k87Var2 != null) {
                        }
                        arrayList6.add(ld2Var2);
                        num = bw1Var.e9;
                        if (num == null) {
                        }
                        f16 = 0.0f;
                        pu1Var2 = this;
                        float f442222 = f15;
                        float f452222 = f14;
                        View view72222 = view2;
                        if (num != null) {
                        }
                        canvas3 = canvas;
                        z6 = z2;
                    } else {
                        f6 = 1.0f;
                        pu1Var2 = this;
                        n87Var2 = currentMessagesGroup;
                        i4 = childCount;
                        i5 = i10;
                        oyVar = oyVar2;
                        f16 = f4;
                    }
                    i10 = i5 + 1;
                    pu1Var3 = pu1Var2;
                    f22 = f32;
                    oyVar2 = oyVar;
                    f = f6;
                    f2 = f16;
                    y = f33;
                    currentMessagesGroup = n87Var2;
                    childCount = i4;
                }
                float f49 = y;
                pu1Var = pu1Var3;
                n87 n87Var3 = currentMessagesGroup;
                f5 = f;
                f3 = f4;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i17 = 0; i17 < size3; i17++) {
                        pu1Var.a0(canvas3, f49, (ld2) arrayList3.get(i17), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i18 = i2; i18 < size4; i18++) {
                        pu1Var.a0(canvas3, f49, (ld2) arrayList2.get(i18), 1);
                    }
                    i3 = 1;
                    arrayList2.clear();
                } else {
                    i3 = 1;
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i19 = i2; i19 < size5; i19++) {
                        ld2 ld2Var6 = (ld2) arrayList.get(i19);
                        if (ld2Var6.getCurrentPosition() != null || ld2Var6.getTransitionParams().x0) {
                            pu1Var.a0(canvas3, f49, ld2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i20 = i2; i20 < size6; i20++) {
                        ld2 ld2Var7 = (ld2) arrayList4.get(i20);
                        if (ld2Var7.getCurrentPosition() != null || ld2Var7.getTransitionParams().x0) {
                            pu1Var.a0(canvas3, f49, ld2Var7, 3);
                        }
                    }
                }
                if (bw1Var.e9 != null && n87Var3 != null) {
                    if (bw1Var.V8 != null) {
                        bw1Var.W8.reset();
                        float measuredWidth5 = pu1Var.getMeasuredWidth() / bw1Var.T8.getWidth();
                        bw1Var.W8.postScale(measuredWidth5, measuredWidth5);
                        bw1Var.U8.setLocalMatrix(bw1Var.W8);
                        bw1Var.V8.setAlpha((int) (bw1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), bw1Var.V8);
                        canvas3 = canvas;
                    } else {
                        bw1Var.X8.setAlpha((int) (bw1Var.Z8 * 255.0f * bw1Var.c9));
                        canvas.drawRect(0.0f, 0.0f, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), bw1Var.X8);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i21 = i2; i21 < size7; i21++) {
                        ld2 ld2Var8 = (ld2) arrayList4.get(i21);
                        if (ld2Var8.getCurrentPosition() != null || ld2Var8.getTransitionParams().x0) {
                            pu1Var.a0(canvas3, f49, ld2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
            }
            if (bw1Var.e9 == null) {
                float f50 = bw1Var.c9;
                if (f50 < f5) {
                    if (bw1Var.V8 != null) {
                        bw1Var.W8.reset();
                        float measuredWidth6 = pu1Var.getMeasuredWidth() / bw1Var.T8.getWidth();
                        bw1Var.W8.postScale(measuredWidth6, measuredWidth6);
                        bw1Var.U8.setLocalMatrix(bw1Var.W8);
                        bw1Var.V8.setAlpha((int) (bw1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), bw1Var.V8);
                        canvas3 = canvas;
                    } else {
                        bw1Var.X8.setAlpha((int) ((f5 - f50) * bw1Var.Z8 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), bw1Var.X8);
                        canvas3 = canvas;
                    }
                }
            }
        } else {
            canvas3 = canvas;
            pu1Var = pu1Var3;
            f3 = 0.0f;
            i2 = 0;
            i3 = 1;
        }
        if (bw1Var.b9 != null || bw1Var.la.a.size() > 0) {
            fs1 fs1Var4 = bw1Var.X1;
            if (fs1Var4 == null || fs1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, bw1Var.y1, SystemClock.uptimeMillis());
            }
            es1 es1Var = bw1Var.m3;
            if (es1Var != null && es1Var.getTag() != null) {
                super.drawChild(canvas3, bw1Var.m3, SystemClock.uptimeMillis());
            }
            ds1 ds1Var = bw1Var.n3;
            if (ds1Var != null && ds1Var.getTag() != null) {
                super.drawChild(canvas3, bw1Var.n3, SystemClock.uptimeMillis());
            }
            lm4 lm4Var = bw1Var.L9;
            if (lm4Var != null) {
                super.drawChild(canvas3, lm4Var, SystemClock.uptimeMillis());
            }
            s69 s69Var = bw1Var.wa;
            if (s69Var != null) {
                super.drawChild(canvas3, s69Var, SystemClock.uptimeMillis());
            }
            ek5 ek5Var3 = bw1Var.t2;
            if (ek5Var3 != null) {
                super.drawChild(canvas3, ek5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = bw1Var.N3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, bw1Var.N3, SystemClock.uptimeMillis());
            }
            mt1 mt1Var = bw1Var.O3;
            if (mt1Var != null && mt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, bw1Var.O3, SystemClock.uptimeMillis());
            }
            ek5 ek5Var4 = bw1Var.M1;
            if (ek5Var4 != null && ek5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, bw1Var.M1, SystemClock.uptimeMillis());
            }
            zt1 zt1Var = bw1Var.Q1;
            if (zt1Var != null && zt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, bw1Var.Q1, SystemClock.uptimeMillis());
            }
            ek5 ek5Var5 = bw1Var.O1;
            if (ek5Var5 != null && ek5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, bw1Var.O1, SystemClock.uptimeMillis());
            }
            ns1 ns1Var2 = bw1Var.a0;
            if (ns1Var2 != null && ns1Var2.M != null) {
                canvas3.save();
                canvas3.translate(bw1Var.a0.M.getX() + bw1Var.a0.getX(), bw1Var.a0.M.getY() + bw1Var.a0.getY());
                bw1Var.a0.M.draw(canvas3);
                canvas3.restore();
            }
        }
        if (bw1Var.Oa > 0 && pu1Var.f < ol.M(20.0f)) {
            int themedColor = bw1Var.getThemedColor(wtb.d6);
            Paint paint = pu1Var.x0;
            if (paint == null) {
                paint = new Paint();
                pu1Var.x0 = paint;
            }
            if (pu1Var.y0 != themedColor) {
                pu1Var.y0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, pu1Var.getMeasuredHeight() - bw1Var.Oa, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), pu1Var.x0);
            canvas3 = canvas6;
        }
        qe2 qe2Var = bw1Var.oa;
        if (qe2Var != null) {
            if (((qe2Var.T <= f3 || qe2Var.S) ? i2 : i3) != 0) {
                int inputBubbleTop = (int) bw1Var.U.getInputBubbleTop();
                int inputBubbleBottom = (int) bw1Var.U.getInputBubbleBottom();
                bw1 bw1Var2 = bw1Var.sa;
                int i22 = inputBubbleTop - ((int) ((bw1Var2 == null ? f3 : bw1Var2.na) * bw1Var.ta));
                qe2 qe2Var2 = bw1Var.oa;
                pu1Var.getMeasuredWidth();
                qe2Var2.b(canvas3, i22, inputBubbleBottom);
            }
        }
        if (bw1Var.sa != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), (int) (bw1Var.ta * 255.0f), 31);
            canvas3 = canvas;
            bw1Var.sa.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        bw1Var.Wa.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (bw1Var.Ja) {
            canvas3.save();
            aVar = ((e) bw1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) bw1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) bw1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) bw1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (bw1Var.Ka * 255.0f), 31);
            aVar5 = ((e) bw1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        bw1 bw1Var = this.H0;
        if (bw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            bw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        lt1 lt1Var;
        bw1 bw1Var = this.H0;
        t02 t02Var = bw1Var.c4;
        if (t02Var != null) {
            t02Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (lt1Var = bw1Var.eb) == null || !lt1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        lt1Var.a(true);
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
        ws1 ws1Var;
        qo5 qo5Var;
        qo5 qo5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        bw1 bw1Var = this.H0;
        t02 t02Var = bw1Var.c4;
        if (t02Var != null) {
            t02Var.f();
        }
        if (ol.E || bw1Var.isInBubbleMode()) {
            r44 emojiView = bw1Var.a0.getEmojiView();
            ns1 ns1Var = bw1Var.a0;
            y = emojiView != null ? ns1Var.getEmojiView().getY() : ns1Var.getY();
        } else {
            y = bw1Var.a0.getY();
        }
        View view = bw1Var.b9;
        if (view != null) {
            aVar = ((e) bw1Var).actionBar;
        }
        ns1 ns1Var2 = bw1Var.a0;
        if (ns1Var2 == null || !ns1Var2.o4 || motionEvent.getY() >= y) {
            bw1Var.I9 = motionEvent.getY();
            jsb m = bw1Var.w9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!bw1Var.w9.w() || !bw1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                is1 is1Var = bw1Var.F1;
                if (is1Var != null) {
                    if (bw1Var.J3 != null) {
                        z = is1Var.A(motionEvent);
                        if (bw1Var.F1.I) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !bw1Var.w9.w() || (motionEvent.getY() >= bw1Var.A0.getTop() && motionEvent.getY() <= bw1Var.A0.getBottom())) {
                            ws1Var = bw1Var.Va;
                            if (!ws1Var.n) {
                                return ws1Var.h(motionEvent);
                            }
                            pk4 pk4Var = pk4.f;
                            if (pk4Var == null || !pk4Var.a) {
                                if (bw1Var.isInPreviewMode() && bw1Var.ia) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (bw1Var.y1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                n17 n17Var = bw1Var.y1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (n17Var != null) {
                                                    ((ew1) n17Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = ol.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], ol.M(56.0f) + i4, ol.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        rr1 rr1Var = bw1Var.p1;
                                        if (rr1Var != null) {
                                            rr1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = ol.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], bw1Var.p1.getMeasuredWidth() + i5, bw1Var.p1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.C0 = motionEvent.getX();
                                                    this.D0 = motionEvent.getY();
                                                    this.E0 = SystemClock.elapsedRealtime();
                                                    this.F0 = z3;
                                                    rr1 rr1Var2 = bw1Var.p1;
                                                    if (rr1Var2 != null) {
                                                        rr1Var2.i0.c(z3);
                                                    }
                                                    z = true;
                                                } else {
                                                    this.E0 = -1L;
                                                }
                                            }
                                        }
                                        z3 = false;
                                        if (z2) {
                                        }
                                    } else if (motionEvent.getAction() == 1) {
                                        rr1 rr1Var3 = bw1Var.p1;
                                        if (rr1Var3 != null) {
                                            rr1Var3.i0.c(false);
                                        }
                                        if (this.F0 || (xze.a(this.C0, this.D0, motionEvent.getX(), motionEvent.getY()) < ol.M(6.0f) && SystemClock.elapsedRealtime() - this.E0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.F0) {
                                                qo5Var2 = ((e) bw1Var).parentLayout;
                                                bw1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) qo5Var2).S(ProfileActivity.Q2(bw1Var.l6));
                                            } else {
                                                qo5Var = ((e) bw1Var).parentLayout;
                                                ((ActionBarLayout) qo5Var).p();
                                            }
                                            motionEvent.setAction(3);
                                        }
                                        this.E0 = -1L;
                                    } else if (motionEvent.getAction() == 3) {
                                        this.E0 = -1L;
                                    }
                                }
                                if (super.dispatchTouchEvent(motionEvent) || z) {
                                }
                            } else {
                                qc0 qc0Var = (qc0) pk4.t().d;
                                if (qc0Var != null) {
                                    qc0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (bw1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = is1Var.e;
                        if (is1Var.I) {
                            is1Var.J = true;
                            is1Var.I = false;
                            is1Var.E(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                is1Var.E(view2, is1Var.E ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            is1Var.d = 0;
                            is1Var.c = 1.0f;
                            loc locVar = is1Var.N;
                            if (locVar != null) {
                                locVar.f(1.0f, 0, is1Var.b);
                            }
                            is1Var.w(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                ws1Var = bw1Var.Va;
                if (!ws1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bw1 bw1Var = this.H0;
        k6c k6cVar = bw1Var.n0;
        float progress = (view == k6cVar || (view != null && (view == this.M || view == this.N)) || view == bw1Var.Z || (view instanceof jra) || k6cVar == null) ? 0.0f : k6cVar.getProgress() * bw1Var.n0.getContentWidth();
        if (progress <= 0.0f) {
            return b0(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean b0 = b0(canvas, view, j);
        canvas.restore();
        return b0;
    }

    @Override // osa
    public float getBottomOffset() {
        return this.H0.A0.getBottom();
    }

    public bw1 getChatActivity() {
        return this.H0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.H0.getThemedColor(wtb.ua);
        ColorDrawable colorDrawable = this.G0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.G0 = new ColorDrawable(themedColor);
        }
        return this.G0;
    }

    @Override // osa
    public int getKeyboardHeight() {
        if (this.H0.ob) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // osa
    public float getListTranslationY() {
        return this.H0.A0.getTranslationY();
    }

    @Override // osa
    public Drawable getNewDrawable() {
        bw1 bw1Var = this.H0;
        if (bw1Var.T7()) {
            return getCompactBackground();
        }
        Drawable l = bw1Var.Da.l();
        return l != null ? l : super.getNewDrawable();
    }

    @Override // osa
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.H0.Da.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // osa
    public int getScrollOffset() {
        return this.H0.A0.computeVerticalScrollOffset();
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        qo5 qo5Var;
        qo5 qo5Var2;
        qo5 qo5Var3;
        wr1 wr1Var;
        super.onAttachedToWindow();
        bw1 bw1Var = this.H0;
        if (bw1Var.ob) {
            this.I.b = bw1Var.m1;
        } else {
            qo5Var = ((e) bw1Var).parentLayout;
            if (qo5Var != null) {
                qo5Var2 = ((e) bw1Var).parentLayout;
                if (((ActionBarLayout) qo5Var2).b) {
                    hb hbVar = this.I;
                    qo5Var3 = ((e) bw1Var).parentLayout;
                    hbVar.b = (FrameLayout) qo5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.I.c();
        bw1Var.a0.setAdjustPanLayoutHelper(this.I);
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null && ((s87Var.g4() || s87.K4(s87Var.k)) && s87Var.T == 0 && s87.B0(s87Var.k) == bw1Var.l6)) {
            MediaController.y().r0(bw1Var.e6(false), bw1Var.M8, bw1Var.K8, true);
        }
        qe2 qe2Var = bw1Var.oa;
        if (qe2Var != null) {
            qe2Var.G.I();
            dm dmVar = qe2Var.l0;
            if (dmVar != null && (wr1Var = qe2Var.b0) != null) {
                dmVar.b(wr1Var);
            }
            ds7.f(qe2Var.f0).b(qe2Var, 2);
        }
        bw1Var.Wa.i();
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        wr1 wr1Var;
        super.onDetachedFromWindow();
        this.I.d();
        bw1 bw1Var = this.H0;
        qe2 qe2Var = bw1Var.oa;
        if (qe2Var != null) {
            ds7.f(qe2Var.f0).n(qe2Var, 2);
            qe2Var.G.K();
            dm dmVar = qe2Var.l0;
            if (dmVar != null && (wr1Var = qe2Var.b0) != null) {
                dmVar.o(wr1Var);
            }
            qe2Var.R = 0.0f;
            qe2Var.Q = 0L;
            bw1Var.oa = null;
        }
        bw1Var.Wa.j();
        ol.d3(new rc((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        bw1 bw1Var;
        y81 y81Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (y81Var = (bw1Var = this.H0).N2) == null || !y81Var.a() || bw1Var.N2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Cd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // osa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int g;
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
        bw1 bw1Var = this.H0;
        oy oyVar = bw1Var.w;
        int i12 = (measuredWidth - bw1Var.Gb) - bw1Var.Hb;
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
                int i15 = i14 & ds7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    g = np8.g(i12, measuredWidth2, 2, bw1Var.Gb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = bw1Var.Gb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) bw1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) bw1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) bw1Var).actionBar;
                                    i9 += aVar7.getMeasuredHeight();
                                }
                            }
                        } else if (i15 != 80) {
                            i9 = layoutParams.topMargin;
                        } else {
                            i7 = (i4 - i2) - measuredHeight;
                            i8 = layoutParams.bottomMargin;
                        }
                        if (c0(childAt)) {
                            i9 = 0;
                            i6 = 0;
                        } else {
                            if (childAt != bw1Var.la && childAt != bw1Var.wa && childAt != bw1Var.U && !(childAt instanceof fk5) && childAt != bw1Var.n0) {
                                if (childAt instanceof jsb) {
                                    i10 = bw1Var.Za;
                                } else if (childAt == bw1Var.f1) {
                                    aVar3 = ((e) bw1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) bw1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (bw1Var.a0.V0(childAt)) {
                                    if (!ol.E) {
                                        z2 = ((e) bw1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = bw1Var.a0.getBottom();
                                        }
                                    }
                                    i9 = bw1Var.a0.getTop() - childAt.getMeasuredHeight();
                                    M = ol.M(1.0f);
                                    i9 += M;
                                } else {
                                    ns1 ns1Var = bw1Var.a0;
                                    if (ns1Var != null && (childAt == ns1Var.D2 || childAt == ns1Var.C2)) {
                                        i9 = np8.B(7.0f, oyVar.e(), i9);
                                        i6 -= ol.M(3.0f);
                                    } else if (childAt == bw1Var.L2) {
                                        i9 = np8.B(7.0f, oyVar.e(), i9);
                                    } else if (ns1Var != null && childAt == ns1Var.f1) {
                                        i9 = np8.B(9.0f, oyVar.e(), i9);
                                    } else if (childAt == bw1Var.A0 || childAt == bw1Var.y0 || childAt == bw1Var.m3 || childAt == bw1Var.n3 || childAt == bw1Var.o3) {
                                        i10 = bw1Var.Za;
                                    } else if (childAt != bw1Var.R) {
                                        aVar = ((e) bw1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (bw1Var.isInPreviewMode()) {
                                                M = ol.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == bw1Var.K8) {
                                            aVar2 = ((e) bw1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != bw1Var.q3 && childAt != bw1Var.r3 && childAt != bw1Var.x0) {
                                            if (childAt instanceof u97) {
                                                i9 = ol.m;
                                            } else if (childAt != bw1Var.V) {
                                                if (childAt != bw1Var.c4) {
                                                }
                                            }
                                        }
                                    } else if (ns1Var.a1()) {
                                        i9 -= ol.M(48.0f);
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
                    if (c0(childAt)) {
                    }
                    childAt.layout(i6, i9, measuredWidth2 + i6, measuredHeight + i9);
                } else {
                    g = (measuredWidth - bw1Var.Hb) - measuredWidth2;
                    i5 = layoutParams.rightMargin;
                }
                i6 = g - i5;
                if (i15 == 16) {
                }
                i9 = i7 - i8;
                if (c0(childAt)) {
                }
                childAt.layout(i6, i9, measuredWidth2 + i6, measuredHeight + i9);
            }
        }
        ds1 ds1Var = bw1Var.n3;
        if (ds1Var != null) {
            ds1Var.setBackgroundHeight(getMeasuredHeight());
        }
        bw1Var.N7();
        bw1Var.P7();
        bw1Var.vd(false, false);
        S();
        bw1Var.F5();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04f2 A[EDGE_INSN: B:246:0x04f2->B:247:0x04f2 BREAK  A[LOOP:1: B:135:0x028c->B:149:0x04ed], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ca  */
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
        t31 t31Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        rr1 rr1Var;
        r7 r7Var;
        a aVar7;
        r7 r7Var2;
        q6 q6Var;
        a aVar8;
        r7 r7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        bw1 bw1Var = this.H0;
        oy oyVar = bw1Var.w;
        int i7 = (size - bw1Var.Gb) - bw1Var.Hb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        v25 v25Var = bw1Var.N.a;
        if (v25Var instanceof w25) {
            ((w25) v25Var).b(i7, size2);
        }
        int i8 = 0;
        if (this.s0 != i7) {
            bw1Var.T4 = false;
            this.s0 = makeMeasureSpec;
            z4 = ((e) bw1Var).inPreviewMode;
            if (z4 || (user = bw1Var.f) == null || !user.self) {
                bw1Var.ja = false;
            } else {
                tra titleTextView = bw1Var.p1.getTitleTextView();
                if (i7 - ol.M(152.0f) > ol.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !bw1Var.ka;
                    bw1Var.ja = z5;
                    if (!z5 || bw1Var.ka || lhc.x(bw1Var.f)) {
                        rr1Var = bw1Var.p1;
                        if (rr1Var != null && rr1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) bw1Var.p1.getLayoutParams()).rightMargin = ol.M(bw1Var.g4 != 3 && ((r7Var = bw1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        rr1 rr1Var2 = bw1Var.p1;
                        if (rr1Var2 != null && rr1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) bw1Var.p1.getLayoutParams()).rightMargin = ol.M(52.0f);
                        }
                    }
                    if (bw1Var.ja) {
                        r7 r7Var4 = bw1Var.j0;
                        if (r7Var4 != null) {
                            r7Var4.S(40);
                        }
                        r7 r7Var5 = bw1Var.p0;
                        if (r7Var5 != null) {
                            r7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) bw1Var).actionBar;
                        if (!aVar8.o0 && (r7Var3 = bw1Var.p0) != null) {
                            r7Var3.setVisibility(0);
                        }
                        r7 r7Var6 = bw1Var.j0;
                        if (r7Var6 != null) {
                            r7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) bw1Var).actionBar;
                    if (!aVar7.o0 && (q6Var = bw1Var.q0) != null) {
                        q6Var.e((bw1Var.ka || bw1Var.ja) ? 8 : 0);
                    }
                    r7Var2 = bw1Var.j0;
                    if (r7Var2 != null) {
                        TLRPC.UserFull userFull = bw1Var.t8;
                        if (bw1Var.ka) {
                            r7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            r7Var2.S(32);
                        }
                    }
                    bw1Var.T4 = false;
                } else {
                    bw1Var.ja = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            rr1Var = bw1Var.p1;
            if (rr1Var != null) {
                ((ViewGroup.MarginLayoutParams) bw1Var.p1.getLayoutParams()).rightMargin = ol.M(bw1Var.g4 != 3 && ((r7Var = bw1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (bw1Var.ja) {
            }
            aVar7 = ((e) bw1Var).actionBar;
            if (!aVar7.o0) {
                q6Var.e((bw1Var.ka || bw1Var.ja) ? 8 : 0);
            }
            r7Var2 = bw1Var.j0;
            if (r7Var2 != null) {
            }
            bw1Var.T4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) bw1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) bw1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) bw1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + bw1Var.Na >= ol.M(20.0f);
        if (this.r0 != size2) {
            R();
        }
        int keyboardHeight = getKeyboardHeight();
        if (bw1Var.Oa > 0 && keyboardHeight <= ol.M(20.0f)) {
            i3 = bw1Var.Oa;
            bw1Var.Na = i3;
        } else if (keyboardHeight <= ol.M(20.0f)) {
            i3 = bw1Var.a0.U0() ? bw1Var.a0.getEmojiPadding() : 0;
            bw1Var.Na = i3;
        } else {
            bw1Var.Na = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + bw1Var.Na >= ol.M(20.0f);
        if (MediaController.y().v0 != null && MediaController.y().v0.g4() && z6 != z7) {
            for (int i9 = 0; i9 < bw1Var.A0.getChildCount(); i9++) {
                View childAt = bw1Var.A0.getChildAt(i9);
                if (childAt instanceof ld2) {
                    s87 messageObject = ((ld2) childAt).getMessageObject();
                    if (messageObject.g4() && MediaController.y().G(messageObject)) {
                        bw1Var.A0.getClass();
                        int S = RecyclerView.S(childAt);
                        if (S >= 0) {
                            bw1Var.C0.h1(S, (int) (((((bw1Var.A0.getMeasuredHeight() - bw1Var.R9) - bw1Var.ab) + ((this.f + bw1Var.Na) - r1)) - (z7 ? ol.u : ol.c3(bw1Var.e8(), bw1Var.T7()))) / 2.0f), false);
                            bw1Var.D0.g(S);
                            this.I.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(bw1Var.a0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) bw1Var).inPreviewMode;
                            if (!z || bw1Var.ob) {
                                this.q0 = 0;
                            } else {
                                this.q0 = bw1Var.a0.getMeasuredHeight();
                            }
                            bw1Var.Za = 0;
                            bw1Var.ab = 0;
                            if (lka.f() && !bw1Var.ob && bw1Var.H != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = bw1Var.I;
                                bw1Var.Za = i11;
                                bw1Var.ab = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != bw1Var.a0) {
                                    aVar4 = ((e) bw1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (c0(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == bw1Var.A0 || childAt2 == bw1Var.y0 || (childAt2 instanceof jsb)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(ol.M(10.0f), bw1Var.Za + size2 + bw1Var.ab), TLObject.FLAG_30));
                                        } else if (childAt2 == bw1Var.R) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = ol.M(10.0f);
                                            int i13 = i10 - this.q0;
                                            z3 = ((e) bw1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, ol.M((bw1Var.a0.a1() ? 48 : i8) + 2) + (i13 - (z3 ? ol.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == bw1Var.q3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            bw1Var.q3.setInternalPadding(ol.M(12.0f) + oyVar.e() + ((int) bw1Var.td));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == bw1Var.r3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - oyVar.e()) - ((int) bw1Var.td)) - ol.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == bw1Var.f1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (bw1Var.a0.V0(childAt2)) {
                                            lz1 lz1Var = bw1Var.a0.w2;
                                            if (childAt2 == lz1Var && lz1Var != null) {
                                                i12 = lz1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) bw1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.q0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, ol.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (ol.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.q0) + measuredHeight) - ol.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, ol.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            fs1 fs1Var = bw1Var.X1;
                                            if (childAt2 == fs1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fs1Var.getLayoutParams();
                                                o57 adapter = bw1Var.X1.getAdapter();
                                                if (adapter.x0 == null || adapter.i0) {
                                                    bw1Var.X1.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    bw1Var.X1.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == bw1Var.w9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + bw1Var.Za;
                                                if (keyboardHeight <= ol.M(20.0f) || getLayoutParams().height >= 0 || bw1Var.ob) {
                                                    qu1 qu1Var = bw1Var.w9;
                                                    qu1Var.d0 = 0;
                                                    qu1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    qu1 qu1Var2 = bw1Var.w9;
                                                    qu1Var2.d0 = keyboardHeight;
                                                    qu1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof u97) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - ol.m) - ol.n, TLObject.FLAG_30));
                                            } else if (childAt2 == bw1Var.g2) {
                                                aVar5 = ((e) bw1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) bw1Var).actionBar;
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
                            if (bw1Var.S4) {
                                bw1Var.T4 = true;
                                bw1Var.N7();
                                bw1Var.P7();
                                bw1Var.S4 = false;
                                wr1 wr1Var = bw1Var.A0;
                                wr1Var.measure(View.MeasureSpec.makeMeasureSpec(wr1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bw1Var.A0.getMeasuredHeight(), TLObject.FLAG_30));
                                bw1Var.T4 = false;
                            }
                            i5 = bw1Var.N4;
                            if (i5 != -1) {
                                ol.d3(new ge((Object) this, i5, (byte) 20));
                                bw1Var.N4 = -1;
                            }
                            t31Var = t31.x;
                            if (t31Var != null && bw1Var.Wc != null) {
                                t31Var.l();
                            }
                            bw1Var.e5();
                            this.r0 = size2;
                        }
                    }
                }
            }
        }
        fy1 fy1Var = bw1Var.a0.M4;
        ol.r(fy1Var);
        fy1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(bw1Var.a0, makeMeasureSpec, 0, i2, 0);
        z = ((e) bw1Var).inPreviewMode;
        if (z) {
        }
        this.q0 = 0;
        bw1Var.Za = 0;
        bw1Var.ab = 0;
        if (lka.f()) {
            int i112 = bw1Var.I;
            bw1Var.Za = i112;
            bw1Var.ab = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (bw1Var.S4) {
        }
        i5 = bw1Var.N4;
        if (i5 != -1) {
        }
        t31Var = t31.x;
        if (t31Var != null) {
            t31Var.l();
        }
        bw1Var.e5();
        this.r0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        bw1 bw1Var = this.H0;
        rl0.d(bw1Var.R8, bw1Var.fragmentView);
        bw1Var.S8.d();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.H0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        bw1 bw1Var = this.H0;
        bw1Var.U9 = i2;
        bw1Var.N7();
        bw1Var.P7();
    }

    @Override // osa
    public final void L() {
    }

    @Override // osa
    public final void X() {
    }

    @Override // osa
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
