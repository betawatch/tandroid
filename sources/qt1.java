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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qt1 extends rqa {
    public long A0;
    public boolean B0;
    public ColorDrawable C0;
    public final /* synthetic */ cv1 D0;
    public int m0;
    public int n0;
    public int o0;
    public final ArrayList p0;
    public final ArrayList q0;
    public final ArrayList r0;
    public final ArrayList s0;
    public Paint t0;
    public int u0;
    public final ot1 v0;
    public final ot1 w0;
    public final RectF x0;
    public float y0;
    public float z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [ot1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [ot1] */
    public qt1(cv1 cv1Var, Context context, zm5 zm5Var) {
        super(context, zm5Var);
        this.D0 = cv1Var;
        final byte b = 0;
        this.m0 = 0;
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.v0 = new bl5(this) { // from class: ot1
            public final /* synthetic */ qt1 b;

            {
                this.b = this;
            }

            @Override // bl5
            public final void a(oib oibVar, RectF rectF) {
                byte b2 = b;
                oibVar.b = true;
            }

            @Override // bl5
            public final void f(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cv1 cv1Var2 = this.b.D0;
                        if (cv1Var2.A0.c1() && cv1Var2.A0.getOverScrollMode() != 2) {
                            cv1Var2.A0.f(canvas, rectF);
                            break;
                        } else {
                            cv1Var2.A0.C1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = cv1Var2.A0.getChildCount();
                                yq1 yq1Var = cv1Var2.A0;
                                if (i >= childCount) {
                                    yq1Var.D1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = yq1Var.getChildAt(i);
                                    if (!cv1Var2.Wa(childAt, rectF)) {
                                        if (childAt instanceof fc2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            fc2 fc2Var = (fc2) childAt;
                                            if (fc2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, fc2Var.W);
                                                fc2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            cv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (fc2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(fc2Var.getX(), fc2Var.getY());
                                                fc2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof fl1;
                                            yq1 yq1Var2 = cv1Var2.A0;
                                            if (z) {
                                                yq1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((fl1) childAt).K(canvas);
                                                canvas.restore();
                                            } else {
                                                yq1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        qt1 qt1Var = this.b;
                        cv1 cv1Var3 = qt1Var.D0;
                        RectF rectF2 = qt1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qt1Var.getWidth(), qt1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cv1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, xrb.l0(xrb.p1(f * 0.85f, cv1Var3.getThemedColor(xrb.d6))));
                            }
                            uk0.b(qt1Var.v0, canvas, rectF, cv1Var3.A0, qt1Var, i2);
                            fu fuVar = cv1Var3.a4;
                            if (fuVar != null) {
                                uk0.b(fuVar, canvas, rectF, fuVar, qt1Var, i3);
                            }
                            kr1 kr1Var = cv1Var3.F1;
                            if (kr1Var != null && kr1Var.getVisibility() == 0) {
                                int childCount2 = cv1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = cv1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof kv1) && childAt2.getVisibility() == 0) {
                                        qt1 qt1Var2 = ((kv1) childAt2).a.m1;
                                        uk0.a(qt1Var2.w0, canvas, rectF, qt1Var2, qt1Var);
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
        this.w0 = new bl5(this) { // from class: ot1
            public final /* synthetic */ qt1 b;

            {
                this.b = this;
            }

            @Override // bl5
            public final void a(oib oibVar, RectF rectF) {
                byte b22 = b2;
                oibVar.b = true;
            }

            @Override // bl5
            public final void f(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cv1 cv1Var2 = this.b.D0;
                        if (cv1Var2.A0.c1() && cv1Var2.A0.getOverScrollMode() != 2) {
                            cv1Var2.A0.f(canvas, rectF);
                            break;
                        } else {
                            cv1Var2.A0.C1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = cv1Var2.A0.getChildCount();
                                yq1 yq1Var = cv1Var2.A0;
                                if (i >= childCount) {
                                    yq1Var.D1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = yq1Var.getChildAt(i);
                                    if (!cv1Var2.Wa(childAt, rectF)) {
                                        if (childAt instanceof fc2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            fc2 fc2Var = (fc2) childAt;
                                            if (fc2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, fc2Var.W);
                                                fc2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            cv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (fc2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(fc2Var.getX(), fc2Var.getY());
                                                fc2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof fl1;
                                            yq1 yq1Var2 = cv1Var2.A0;
                                            if (z) {
                                                yq1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((fl1) childAt).K(canvas);
                                                canvas.restore();
                                            } else {
                                                yq1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        qt1 qt1Var = this.b;
                        cv1 cv1Var3 = qt1Var.D0;
                        RectF rectF2 = qt1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qt1Var.getWidth(), qt1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cv1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, xrb.l0(xrb.p1(f * 0.85f, cv1Var3.getThemedColor(xrb.d6))));
                            }
                            uk0.b(qt1Var.v0, canvas, rectF, cv1Var3.A0, qt1Var, i2);
                            fu fuVar = cv1Var3.a4;
                            if (fuVar != null) {
                                uk0.b(fuVar, canvas, rectF, fuVar, qt1Var, i3);
                            }
                            kr1 kr1Var = cv1Var3.F1;
                            if (kr1Var != null && kr1Var.getVisibility() == 0) {
                                int childCount2 = cv1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = cv1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof kv1) && childAt2.getVisibility() == 0) {
                                        qt1 qt1Var2 = ((kv1) childAt2).a.m1;
                                        uk0.a(qt1Var2.w0, canvas, rectF, qt1Var2, qt1Var);
                                    }
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.x0 = new RectF();
        this.I = new pt1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        cv1 cv1Var = this.D0;
        cv1Var.m1.setTranslationY(f);
        aVar = ((e) cv1Var).actionBar;
        aVar.setTranslationY(0.0f);
        is1 is1Var = cv1Var.Qb;
        if (is1Var != null) {
            is1Var.setTranslationY(cv1Var.D1 != null ? r2.getCurrentHeight() : 0);
        }
        ni5 ni5Var = cv1Var.L1;
        if (ni5Var != null) {
            ni5Var.setTranslationY(0.0f);
        }
        ni5 ni5Var2 = cv1Var.K1;
        if (ni5Var2 != null) {
            ni5Var2.setTranslationY(0.0f);
        }
        cv1Var.f1.setTranslationY(0.0f);
        cv1Var.R.setTranslationY(0.0f);
        cv1Var.V9 = 0.0f;
        cv1Var.W9 = 0.0f;
        cv1Var.m1.setBackgroundTranslation(0);
        r rVar = cv1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        b81 b81Var = cv1Var.N2;
        if (b81Var != null) {
            wk0 wk0Var = (wk0) b81Var.b;
            wk0Var.u = 0.0f;
            wk0Var.d.invalidate();
        }
        cv1Var.setFragmentPanTranslationOffset(0);
        cv1Var.M7();
    }

    @Override // rqa
    public final boolean O() {
        return false;
    }

    @Override // rqa
    public final boolean P() {
        return false;
    }

    @Override // rqa
    public final int Q() {
        g41 g41Var = this.D0.Y1;
        if (g41Var == null || !g41Var.isShowing()) {
            return super.Q();
        }
        this.f = 0;
        return 0;
    }

    @Override // rqa
    public final void T(Drawable drawable) {
        cv1 cv1Var = this.D0;
        ozc ozcVar = cv1Var.Y;
        if (drawable instanceof sj7) {
            ((sj7) drawable).o();
        }
        e15 c = ozcVar.c(drawable);
        float B = hl.B(ozcVar.b(c));
        float B2 = hl.B(ozcVar.a(c));
        cv1Var.wc = B <= 0.721f;
        cv1Var.xc = B2 <= 0.9f;
        cv1Var.N.a = c;
        j15 j15Var = cv1Var.J;
        if (j15Var != null) {
            Iterator it = j15Var.w.iterator();
            while (it.hasNext()) {
                hl0 hl0Var = ((jl0) it.next()).h0;
                if (hl0Var != null) {
                    hl0Var.h = true;
                }
            }
        }
        j15 j15Var2 = cv1Var.K;
        if (j15Var2 != null) {
            Iterator it2 = j15Var2.w.iterator();
            while (it2.hasNext()) {
                hl0 hl0Var2 = ((jl0) it2.next()).h0;
                if (hl0Var2 != null) {
                    hl0Var2.h = true;
                }
            }
        }
        mz1 mz1Var = cv1Var.Z;
        if (mz1Var != null) {
            mz1Var.setOverlayColor(cv1Var.S7() ? cv1Var.getThemedColor(xrb.va) : 0);
            cv1Var.Z.invalidate();
        }
        ha2 ha2Var = cv1Var.U;
        if (ha2Var != null) {
            ha2Var.invalidate();
        }
        cv1Var.m1.invalidate();
        Iterator it3 = cv1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        cv1Var.checkSystemBarColors();
    }

    public final void Y(Canvas canvas, float f, fc2 fc2Var, int i) {
        int save = canvas.save();
        cv1 cv1Var = this.D0;
        float x = fc2Var.getX() + cv1Var.A0.getLeft();
        float y = fc2Var.getY() + cv1Var.A0.getY() + fc2Var.getPaddingTop();
        float alpha = fc2Var.a() ? fc2Var.getAlpha() : 1.0f;
        canvas.clipRect(cv1Var.A0.getLeft(), f, cv1Var.A0.getRight(), ((((cv1Var.A0.getY() + cv1Var.A0.getMeasuredHeight()) - cv1Var.ab) - cv1Var.w.e()) - cv1Var.sd) - hl.M(9.0f));
        canvas.translate(x, y);
        fc2Var.setInvalidatesParent(true);
        if (i == 0) {
            fc2Var.A1(alpha, canvas, true);
        } else if (i == 1) {
            fc2Var.h1(canvas, alpha);
        } else if (i == 2) {
            fc2Var.Q0(alpha, canvas, fc2Var.getCurrentPosition() != null && (fc2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = fc2Var.getCurrentPosition() != null && (fc2Var.getCurrentPosition().l & 1) == 0;
            fc2Var.V0(canvas, alpha);
            if (!z) {
                fc2Var.q1(canvas, alpha, null);
            }
        } else if (i == 4 && ((fc2Var.getCurrentPosition() == null || (fc2Var.getCurrentPosition().l & 1) != 0) && cv1Var.e9 != null)) {
            float f2 = (cv1Var.Z8 * cv1Var.c9) / 0.2f;
            canvas.save();
            fc2Var.u1(canvas, cv1Var.e9, f2, cv1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            fc2Var.v1(this, canvas, cv1Var.f9, cv1Var.e9, f2);
            canvas.restore();
        }
        fc2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0081, code lost:
    
        if (r11 != r0.d1) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00a4, code lost:
    
        if (r11 != r0.A0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r11 != r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        if (r11 == r1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(Canvas canvas, View view, long j) {
        b81 b81Var;
        a aVar;
        a77 a77Var;
        boolean z;
        boolean z2;
        sr1 sr1Var;
        a77 a77Var2;
        r rVar;
        a aVar2;
        a aVar3;
        cv1 cv1Var = this.D0;
        boolean z3 = false;
        if ((cv1Var.b9 == null && ((ArrayList) cv1Var.la.c).size() <= 0) || (view != cv1Var.y1 && view != cv1Var.m3 && view != cv1Var.n3 && view != cv1Var.L9 && view != cv1Var.wa && view != cv1Var.t2 && view != null && view != cv1Var.N3 && view != cv1Var.O3)) {
            if ((view != cv1Var.N3 || !PhotoViewer.r0().V0()) && (!cv1Var.ra || view != cv1Var.A0)) {
                if (cv1Var.Ja) {
                    aVar3 = ((e) cv1Var).actionBar;
                }
                if (view != cv1Var.q3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (b81Var = cv1Var.N2) != null && b81Var.a() && cv1Var.N2.getTag() != null) {
                            aVar = ((e) cv1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        a77Var = MediaController.z().v0;
                        if (a77Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == cv1Var.K8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) cv1Var).actionBar;
                    } else {
                        if (view != cv1Var.A0) {
                            if (view != cv1Var.U) {
                            }
                        }
                        a77Var = MediaController.z().v0;
                        if (a77Var == null && a77Var.T == 0) {
                            z = a77Var.g4();
                            if (z || a77.K4(a77Var.k)) {
                                z2 = true;
                                if (view == cv1Var.K8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-cv1Var.ma) - (cv1Var.ta != 0.0f ? (cv1Var.A0.getMeasuredHeight() - cv1Var.ma) * cv1Var.ta : 0.0f));
                                    if (a77Var != null && a77Var.D == 5) {
                                        if (xrb.k3 != null && cv1Var.M8.d) {
                                            int x = ((int) view.getX()) - hl.M(3.0f);
                                            int y = ((int) view.getY()) - hl.M(2.0f);
                                            canvas.save();
                                            canvas.scale(cv1Var.K8.getScaleX(), cv1Var.K8.getScaleY(), view.getX(), view.getY());
                                            xrb.k3.setAlpha(lq7.d4);
                                            xrb.k3.setBounds(x, y, hl.M(6.0f) + hl.c3(cv1Var.d8(), cv1Var.S7()) + x, hl.M(6.0f) + hl.c3(cv1Var.d8(), cv1Var.S7()) + y);
                                            xrb.k3.draw(canvas);
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-hl.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == cv1Var.U && (rVar = cv1Var.q3) != null && rVar.getVisibility() == 0) {
                                    super.drawChild(canvas, cv1Var.q3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == cv1Var.A0 && a77Var.D != 5 && (sr1Var = cv1Var.K8) != null && sr1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-cv1Var.ma) - (cv1Var.ta != 0.0f ? (cv1Var.A0.getMeasuredHeight() - cv1Var.ma) * cv1Var.ta : 0.0f)) + cv1Var.na);
                                    super.drawChild(canvas, cv1Var.K8, j);
                                    if (cv1Var.L8 != null) {
                                        canvas.save();
                                        canvas.translate(cv1Var.L8.getX(), cv1Var.A0.getY() + cv1Var.L8.getTop());
                                        fc2 fc2Var = cv1Var.L8;
                                        if (z) {
                                            fc2Var.t1(canvas);
                                            invalidate();
                                            cv1Var.L8.invalidate();
                                        } else {
                                            fc2Var.j1(canvas);
                                            fc2 fc2Var2 = cv1Var.L8;
                                            if (!fc2Var2.T9 && ((a77Var2 = fc2Var2.Q5) == null || a77Var2.D != 27)) {
                                                fc2Var2.A1(fc2Var2.getAlpha(), canvas, true);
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
                        if (view == cv1Var.K8) {
                        }
                    }
                }
            }
            return true;
        }
        return z3;
    }

    public final boolean a0(View view) {
        if (view == this.M) {
            return true;
        }
        cv1 cv1Var = this.D0;
        return view == cv1Var.N2 || view == cv1Var.F1 || view == cv1Var.L9 || view == cv1Var.Z || view == cv1Var.Z3 || view == cv1Var.n0 || (view instanceof mpa);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        cv1 cv1Var = this.D0;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var == null || view != pr1Var.n0) {
            super.addView(view, i, layoutParams);
        } else {
            mz1 mz1Var = cv1Var.Z;
            int indexOfChild = mz1Var != null ? indexOfChild(mz1Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        pr1 pr1Var2 = cv1Var.a0;
        if (pr1Var2 != null && view == pr1Var2.n0) {
            ap0 ap0Var = (ap0) view;
            ap0Var.setBackgroundDrawable(cv1Var.L.c(ap0Var.c, cv1Var.E, false));
        }
        pr1 pr1Var3 = cv1Var.a0;
        if (pr1Var3 == null || view != (lVar = pr1Var3.D2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(cv1Var.L);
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
    @Override // rqa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        float f;
        float f2;
        Canvas canvas3;
        qt1 qt1Var;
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
        fl1 fl1Var;
        v67 v67Var;
        fc2 fc2Var;
        s67 s67Var;
        v67 v67Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        fc2 fc2Var2;
        ArrayList arrayList6;
        tq1 tq1Var;
        boolean z;
        float f6;
        float f7;
        boolean z2;
        hr1 hr1Var;
        float f8;
        float f9;
        pr1 pr1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        float f14;
        float f15;
        View view2;
        s67 s67Var2;
        Integer num;
        float f16;
        qt1 qt1Var2;
        l89 l89Var;
        fl1 fl1Var2;
        float f17;
        trb trbVar;
        float f18;
        fl1 fl1Var3;
        float f19;
        float f20;
        View view3;
        Canvas canvas5;
        tx1 tx1Var;
        fc2 fc2Var3;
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
        ar1 ar1Var;
        qt1 qt1Var3 = this;
        cv1 cv1Var = qt1Var3.D0;
        tq1 tq1Var2 = cv1Var.w;
        ArrayList arrayList7 = cv1Var.F6;
        cv1Var.a0.X2();
        cv1Var.Qc();
        if (cv1Var.Qa || ((ar1Var = cv1Var.B0) != null && ar1Var.k())) {
            cv1Var.Qa = false;
            cv1Var.bd();
        }
        cv1Var.ud(false, false);
        cv1Var.dd();
        ni5 ni5Var = cv1Var.v2;
        if (ni5Var != null && ni5Var.W) {
            ni5Var.z();
        }
        ni5 ni5Var2 = cv1Var.x2;
        if (ni5Var2 != null && ni5Var2.W) {
            ni5Var2.z();
        }
        float f22 = 0.2f;
        float f23 = 2.0f;
        if (cv1Var.Ja) {
            aVar10 = ((e) cv1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), qt1Var3.getMeasuredWidth(), qt1Var3.getMeasuredHeight(), (int) (cv1Var.Ka * 255.0f), 31);
            float f24 = (cv1Var.Ka * 0.2f) + 0.8f;
            canvas2.scale(f24, f24, qt1Var3.getMeasuredWidth() / 2.0f, qt1Var3.getMeasuredHeight() / 2.0f);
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
            fc2 fc2Var4 = (fc2) arrayList7.get(i9);
            w67 w67Var = fc2Var4.getMessageObject().N1;
            if (w67Var != null) {
                canvas2.save();
                aVar7 = ((e) cv1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) cv1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) cv1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    bs1 bs1Var = cv1Var.D1;
                    int currentHeight = measuredHeight + (bs1Var != null ? bs1Var.getCurrentHeight() : 0);
                    mr1 mr1Var = cv1Var.E1;
                    int currentHeight2 = currentHeight + (mr1Var != null ? mr1Var.getCurrentHeight() : 0);
                    z4 = ((e) cv1Var).inPreviewMode;
                    i7 = currentHeight2 + (z4 ? hl.m : 0);
                } else {
                    i7 = 0;
                }
                f21 = f23;
                canvas2.clipRect(0.0f, i7 + cv1Var.S9, qt1Var3.getWidth(), qt1Var3.getHeight());
                ImageReceiver photoImage = fc2Var4.getPhotoImage();
                fc2Var4.getLocationInWindow(hl.R);
                int topViewEnterProgress = (int) ((cv1Var.a0.getTopViewEnterProgress() * hl.M(48.0f)) + ((int) uv6.B(1.0f, w67Var.g, fc2Var4.getTranslationY(), r8[1])));
                boolean z5 = w67Var.h;
                float f25 = w67Var.e;
                float f26 = w67Var.b;
                float f27 = topViewEnterProgress;
                if (z5) {
                    canvas2.translate(f25, hl.S1(f26, f27, w67Var.g));
                } else {
                    canvas2.translate(f25, hl.S1(f26, photoImage.s() + f27, w67Var.g));
                }
                float f28 = w67Var.d;
                canvas2.scale(f28, f28);
                if (!w67Var.h) {
                    canvas2.translate(-photoImage.r(), -photoImage.s());
                }
                fc2Var4.setTimeAlpha(w67Var.f);
                fc2Var4.draw(canvas2);
                canvas2.restore();
            } else {
                f21 = f23;
            }
            i9++;
            f23 = f21;
        }
        float f29 = f23;
        if (cv1Var.e9 == null || cv1Var.b9 == null) {
            if (cv1Var.V8 != null) {
                cv1Var.W8.reset();
                float measuredWidth = qt1Var3.getMeasuredWidth() / cv1Var.T8.getWidth();
                cv1Var.W8.postScale(measuredWidth, measuredWidth);
                cv1Var.U8.setLocalMatrix(cv1Var.W8);
                cv1Var.V8.setAlpha((int) (cv1Var.d9 * 255.0f));
                if (cv1Var.V8.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, qt1Var3.getMeasuredWidth(), qt1Var3.getMeasuredHeight(), cv1Var.V8);
                }
            } else {
                cv1Var.X8.setAlpha((int) (cv1Var.Z8 * 255.0f * (cv1Var.b9 != null ? cv1Var.c9 : 1.0f)));
                if (cv1Var.X8.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, qt1Var3.getMeasuredWidth(), qt1Var3.getMeasuredHeight(), cv1Var.X8);
                }
            }
        }
        if (cv1Var.e9 != null && cv1Var.g9) {
            qt1Var3.invalidate();
        }
        View view4 = cv1Var.b9;
        if (view4 != null) {
            if (view4 == cv1Var.y1) {
                float f30 = cv1Var.c9;
                if (f30 < 1.0f) {
                    cv1Var.X8.setAlpha((int) ((1.0f - f30) * cv1Var.Z8 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, qt1Var3.getMeasuredWidth(), qt1Var3.getMeasuredHeight(), cv1Var.X8);
                } else {
                    canvas3 = canvas;
                }
                qt1Var = qt1Var3;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
                i3 = 1;
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (cv1Var.c9 < 1.0f) {
                    canvas3 = canvas;
                    i6 = 1;
                    canvas3.saveLayerAlpha(cv1Var.b9.getLeft(), cv1Var.b9.getTop(), cv1Var.b9.getRight(), cv1Var.b9.getBottom(), (int) (cv1Var.c9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                    i6 = 1;
                }
                canvas3.translate(cv1Var.b9.getLeft(), cv1Var.b9.getTop());
                View view5 = cv1Var.b9;
                aVar6 = ((e) cv1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(cv1Var.b9.getX() - cv1Var.b9.getLeft(), 0.0f);
                    float measuredWidth2 = cv1Var.b9.getMeasuredWidth() / f29;
                    float measuredHeight2 = cv1Var.b9.getMeasuredHeight() / f29;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, cv1Var.Y8);
                }
                cv1Var.b9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f31 = cv1Var.c9;
                if (f31 < 1.0f) {
                    cv1Var.X8.setAlpha((int) ((1.0f - f31) * cv1Var.Z8 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, qt1Var3.getMeasuredWidth(), qt1Var3.getMeasuredHeight(), cv1Var.X8);
                }
                qt1Var = qt1Var3;
                i3 = i6;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
            } else {
                canvas3 = canvas;
                float y = ((cv1Var.A0.getY() + cv1Var.R9) - cv1Var.T9) - hl.M(4.0f);
                View view6 = cv1Var.b9;
                v67 currentMessagesGroup = view6 instanceof fc2 ? ((fc2) view6).getCurrentMessagesGroup() : null;
                int childCount = cv1Var.A0.getChildCount();
                int i10 = 0;
                boolean z6 = false;
                while (true) {
                    arrayList = qt1Var3.r0;
                    float f32 = f22;
                    arrayList2 = qt1Var3.q0;
                    arrayList3 = qt1Var3.p0;
                    f4 = f2;
                    arrayList4 = qt1Var3.s0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = cv1Var.A0.getChildAt(i10);
                    if (childAt instanceof fc2) {
                        fc2Var = (fc2) childAt;
                        v67Var = fc2Var.getCurrentMessagesGroup();
                        s67Var = fc2Var.getCurrentPosition();
                        fl1Var = null;
                    } else {
                        fl1Var = childAt instanceof fl1 ? (fl1) childAt : null;
                        v67Var = null;
                        fc2Var = null;
                        s67Var = null;
                    }
                    float f33 = y;
                    if ((childAt == cv1Var.b9 || (currentMessagesGroup != null && currentMessagesGroup == v67Var)) && childAt.getAlpha() != f4) {
                        if (z6 || fc2Var == null || currentMessagesGroup == null) {
                            v67Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            fc2Var2 = fc2Var;
                            arrayList6 = arrayList4;
                            tq1Var = tq1Var2;
                            z = true;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            u67 u67Var = currentMessagesGroup.m;
                            v67Var2 = currentMessagesGroup;
                            fc2 fc2Var5 = u67Var.m;
                            i4 = childCount;
                            if (fc2Var5 != null) {
                                float U1 = fc2Var5.U1(true);
                                float f34 = u67Var.a + U1 + u67Var.e;
                                float f35 = u67Var.b + u67Var.f;
                                float f36 = u67Var.c + U1 + u67Var.g;
                                float f37 = f35;
                                float f38 = u67Var.d + u67Var.h;
                                if (!u67Var.j) {
                                    f37 = u67Var.m.getTranslationY() + f37;
                                    f38 = u67Var.m.getTranslationY() + f38;
                                }
                                float M = f37 < (cv1Var.R9 - ((float) cv1Var.T9)) - ((float) hl.M(20.0f)) ? (cv1Var.R9 - cv1Var.T9) - hl.M(20.0f) : f37;
                                view = childAt;
                                float M2 = f38 > ((float) (hl.M(20.0f) + cv1Var.A0.getMeasuredHeight())) ? hl.M(20.0f) + cv1Var.A0.getMeasuredHeight() : f38;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        fc2Var3 = fc2Var;
                                        z3 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    a77 a77Var = (a77) arrayList8.get(i11);
                                    int i13 = i11;
                                    if (cv1Var.o6[a77.B0(a77Var.k) == cv1Var.l6 ? (char) 0 : (char) 1].indexOfKey(a77Var.e1()) < 0) {
                                        fc2Var3 = fc2Var;
                                        z3 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - tq1Var2.e()) - cv1Var.sd) - hl.M(9.0f);
                                hr1 hr1Var2 = cv1Var.X1;
                                float d = measuredHeight3 - (hr1Var2 != null ? hr1Var2.d() : f4);
                                hr1 hr1Var3 = cv1Var.X1;
                                canvas3.clipRect(f4, f33 + (hr1Var3 != null ? hr1Var3.e() : f4), getMeasuredWidth(), d);
                                canvas3.translate(f4, cv1Var.A0.getY());
                                boolean z7 = u67Var.k;
                                boolean z8 = u67Var.l;
                                arrayList6 = arrayList4;
                                tq1Var = tq1Var2;
                                fc2Var2 = fc2Var3;
                                z = true;
                                f6 = 1.0f;
                                u67Var.m.K0(canvas, (int) f34, (int) M, (int) f36, (int) M2, z7, z8, z3, 0);
                                canvas.restore();
                                z2 = true;
                                if (fc2Var2 != null && fc2Var2.getPhotoImage().F()) {
                                    invalidate();
                                }
                                float left = cv1Var.A0.getLeft();
                                float right = cv1Var.A0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - tq1Var.e()) - cv1Var.sd) - cv1Var.s7(f5c.c)) - hl.M(f7);
                                hr1Var = cv1Var.X1;
                                if (hr1Var == null) {
                                    float max = Math.max(0.0f, hr1Var.e());
                                    f9 = Math.max(0.0f, cv1Var.X1.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                pr1Var = cv1Var.a0;
                                if (pr1Var != null && (tx1Var = pr1Var.n0) != null) {
                                    f9 = Math.max(f9, !tx1Var.f ? 0.0f : Math.max(0.0f, tx1Var.getMeasuredHeight() - (tx1Var.c.getTranslationY() + tx1Var.e)));
                                }
                                float f39 = f33 + f8;
                                float f40 = measuredHeight4 - f9;
                                if (fc2Var2 != null || !fc2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + cv1Var.A0.getLeft());
                                    f39 = Math.max(f39, view.getY() + cv1Var.A0.getY());
                                    right = Math.min(right, view.getX() + cv1Var.A0.getLeft() + view.getMeasuredWidth());
                                    f40 = Math.min(f40, view.getY() + cv1Var.A0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f40;
                                f11 = f39;
                                float f41 = right;
                                float max2 = Math.max(left, cv1Var.m7());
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
                                    if (fc2Var2 != null) {
                                        fc2Var2.setInvalidatesParent(z);
                                        fc2Var2.setScrimReaction(cv1Var.e9);
                                    } else if (fl1Var != null) {
                                        fl1Var.setInvalidatesParent(z);
                                        fl1Var.setScrimReaction(cv1Var.e9);
                                    }
                                    canvas4.clipRect(f14, f12, f15, f13);
                                    canvas4.translate(view.getX() + cv1Var.A0.getLeft(), view.getY() + cv1Var.A0.getY());
                                    if (fc2Var2 != null && v67Var2 == null && fc2Var2.L0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, fc2Var2.getPaddingTop());
                                        fc2Var2.M0(canvas4, z, false);
                                        canvas4.restore();
                                    }
                                    if (fc2Var2 != null && v67Var2 == null) {
                                        fc2Var2.b1(canvas4, cv1Var.d9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (fc2Var2 != null && fc2Var2.l2()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, fc2Var2.getPaddingTop());
                                        fc2Var2.i1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (fl1Var != null) {
                                        fl1Var.K(canvas4);
                                    }
                                    canvas4.restore();
                                    if (fc2Var2 != null) {
                                        fc2Var2.setInvalidatesParent(false);
                                        fc2Var2.setScrimReaction(null);
                                    } else if (fl1Var != null) {
                                        fl1Var.setInvalidatesParent(false);
                                        fl1Var.setScrimReaction(null);
                                    }
                                } else {
                                    canvas4 = canvas;
                                    f12 = f11;
                                    f13 = f10;
                                    f14 = max2;
                                    f15 = f41;
                                    view2 = view;
                                }
                                s67Var2 = s67Var;
                                if (s67Var2 != null) {
                                    if (fc2Var2 != null) {
                                    }
                                    num = cv1Var.e9;
                                    if (num == null && fc2Var2 != null && v67Var2 == null) {
                                        if (cv1Var.V8 != null) {
                                            cv1Var.W8.reset();
                                            float measuredWidth3 = getMeasuredWidth() / cv1Var.T8.getWidth();
                                            cv1Var.W8.postScale(measuredWidth3, measuredWidth3);
                                            cv1Var.U8.setLocalMatrix(cv1Var.W8);
                                            cv1Var.V8.setAlpha((int) (cv1Var.d9 * 255.0f));
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), cv1Var.V8);
                                        } else {
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            cv1Var.X8.setAlpha((int) (cv1Var.Z8 * 255.0f * cv1Var.c9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), cv1Var.X8);
                                        }
                                        if (f11 < f10) {
                                            float f42 = (cv1Var.Z8 * cv1Var.c9) / f32;
                                            float alpha = view3.getAlpha() * cv1Var.c9;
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
                                            canvas5.translate(view3.getX() + cv1Var.A0.getLeft(), view3.getY() + cv1Var.A0.getY() + view3.getPaddingTop());
                                            fc2Var2.u1(canvas5, cv1Var.e9, f42, cv1Var.a9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + cv1Var.A0.getLeft(), view3.getY() + cv1Var.A0.getY() + view3.getPaddingTop());
                                            fc2Var2.v1(this, canvas5, cv1Var.f9, cv1Var.e9, f42);
                                            qt1Var2 = this;
                                            canvas.restore();
                                        } else {
                                            qt1Var2 = this;
                                        }
                                    } else {
                                        f16 = 0.0f;
                                        qt1Var2 = this;
                                        float f44 = f15;
                                        float f45 = f14;
                                        View view7 = view2;
                                        if (num != null && fl1Var != null) {
                                            trb trbVar2 = fl1Var.h1;
                                            l89 l89Var2 = fl1Var.F0;
                                            if (cv1Var.V8 == null) {
                                                cv1Var.W8.reset();
                                                float measuredWidth4 = qt1Var2.getMeasuredWidth() / cv1Var.T8.getWidth();
                                                cv1Var.W8.postScale(measuredWidth4, measuredWidth4);
                                                cv1Var.U8.setLocalMatrix(cv1Var.W8);
                                                cv1Var.V8.setAlpha((int) (cv1Var.d9 * 255.0f));
                                                fl1Var2 = fl1Var;
                                                l89Var = l89Var2;
                                                canvas.drawRect(0.0f, 0.0f, qt1Var2.getMeasuredWidth(), qt1Var2.getMeasuredHeight(), cv1Var.V8);
                                            } else {
                                                l89Var = l89Var2;
                                                fl1Var2 = fl1Var;
                                                cv1Var.X8.setAlpha((int) (cv1Var.Z8 * 255.0f * cv1Var.c9));
                                                canvas.drawRect(0.0f, 0.0f, qt1Var2.getMeasuredWidth(), qt1Var2.getMeasuredHeight(), cv1Var.X8);
                                            }
                                            if (f11 < f10) {
                                                float f46 = (cv1Var.Z8 * cv1Var.c9) / f32;
                                                float alpha2 = view7.getAlpha() * cv1Var.c9;
                                                if (alpha2 < f6) {
                                                    float f47 = f12;
                                                    float f48 = f13;
                                                    trbVar = trbVar2;
                                                    canvas.saveLayerAlpha(f45, f47, f44, f48, (int) (alpha2 * 255.0f), 31);
                                                    f18 = f48;
                                                    f17 = f47;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f17 = f12;
                                                    trbVar = trbVar2;
                                                    f18 = f13;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f45, f17, f44, f18);
                                                canvas3.translate(view7.getX() + cv1Var.A0.getLeft(), view7.getY() + cv1Var.A0.getY() + view7.getPaddingTop());
                                                Integer num2 = cv1Var.e9;
                                                boolean z9 = cv1Var.a9;
                                                l89Var.getClass();
                                                if (trbVar != null) {
                                                    fl1Var3 = fl1Var2;
                                                    trbVar.b(fl1Var3.v0, fl1Var3.u0 + hl.M(4.0f), fl1Var2.getMeasuredWidth(), fl1Var3.w0);
                                                } else {
                                                    fl1Var3 = fl1Var2;
                                                    xrb.q(fl1Var3.v0, fl1Var3.u0 + hl.M(4.0f), fl1Var3.getMeasuredWidth(), fl1Var3.w0);
                                                }
                                                l89 l89Var3 = l89Var;
                                                l89Var3.A = f46;
                                                l89Var3.B = z9;
                                                l89Var3.d(canvas3, fl1Var3.x2.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + cv1Var.A0.getLeft(), view7.getY() + cv1Var.A0.getY() + view7.getPaddingTop());
                                                int i15 = cv1Var.f9;
                                                Integer num3 = cv1Var.e9;
                                                l89Var3.getClass();
                                                if (trbVar != null) {
                                                    trbVar.b(fl1Var3.v0, fl1Var3.u0 + hl.M(4.0f), fl1Var3.getMeasuredWidth(), fl1Var3.w0);
                                                } else {
                                                    xrb.q(fl1Var3.v0, fl1Var3.u0 + hl.M(4.0f), fl1Var3.getMeasuredWidth(), fl1Var3.w0);
                                                }
                                                l89Var3.A = f46;
                                                l89Var3.f(qt1Var2, canvas3, i15, num3);
                                                canvas3.restore();
                                                z6 = z2;
                                            }
                                        }
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                } else if (!s67Var2.h) {
                                    if (s67Var2.a == 0) {
                                    }
                                    if (s67Var2 != null || (s67Var2.l & fc2Var2.F()) != 0) {
                                        arrayList5.add(fc2Var2);
                                    }
                                    if (s67Var2 != null) {
                                        int i16 = s67Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = cv1Var.e9;
                                        if (num == null) {
                                        }
                                        f16 = 0.0f;
                                        qt1Var2 = this;
                                        float f442 = f15;
                                        float f452 = f14;
                                        View view72 = view2;
                                        if (num != null) {
                                            trb trbVar22 = fl1Var.h1;
                                            l89 l89Var22 = fl1Var.F0;
                                            if (cv1Var.V8 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                        }
                                        canvas3 = canvas;
                                        z6 = z2;
                                    }
                                    arrayList6.add(fc2Var2);
                                    num = cv1Var.e9;
                                    if (num == null) {
                                    }
                                    f16 = 0.0f;
                                    qt1Var2 = this;
                                    float f4422 = f15;
                                    float f4522 = f14;
                                    View view722 = view2;
                                    if (num != null) {
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                }
                                if (s67Var2 != null || s67Var2.h) {
                                    arrayList3.add(fc2Var2);
                                }
                                if (s67Var2 != null || (s67Var2.a == 0 && s67Var2.c == 0 && fc2Var2.k2())) {
                                    arrayList2.add(fc2Var2);
                                }
                                if (s67Var2 != null) {
                                }
                                arrayList5.add(fc2Var2);
                                if (s67Var2 != null) {
                                }
                                arrayList6.add(fc2Var2);
                                num = cv1Var.e9;
                                if (num == null) {
                                }
                                f16 = 0.0f;
                                qt1Var2 = this;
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
                                fc2Var2 = fc2Var;
                                arrayList6 = arrayList4;
                                tq1Var = tq1Var2;
                                z = true;
                                f6 = 1.0f;
                            }
                        }
                        z2 = z6;
                        if (fc2Var2 != null) {
                            invalidate();
                        }
                        float left2 = cv1Var.A0.getLeft();
                        float right2 = cv1Var.A0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - tq1Var.e()) - cv1Var.sd) - cv1Var.s7(f5c.c)) - hl.M(f7);
                        hr1Var = cv1Var.X1;
                        if (hr1Var == null) {
                        }
                        pr1Var = cv1Var.a0;
                        if (pr1Var != null) {
                            f9 = Math.max(f9, !tx1Var.f ? 0.0f : Math.max(0.0f, tx1Var.getMeasuredHeight() - (tx1Var.c.getTranslationY() + tx1Var.e)));
                        }
                        float f392 = f33 + f8;
                        float f402 = measuredHeight42 - f9;
                        if (fc2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + cv1Var.A0.getLeft());
                        f392 = Math.max(f392, view.getY() + cv1Var.A0.getY());
                        right2 = Math.min(right2, view.getX() + cv1Var.A0.getLeft() + view.getMeasuredWidth());
                        f402 = Math.min(f402, view.getY() + cv1Var.A0.getY() + view.getMeasuredHeight());
                        f10 = f402;
                        f11 = f392;
                        float f412 = right2;
                        float max22 = Math.max(left2, cv1Var.m7());
                        if (f11 >= f10) {
                        }
                        s67Var2 = s67Var;
                        if (s67Var2 != null) {
                        }
                        if (s67Var2 != null) {
                        }
                        arrayList3.add(fc2Var2);
                        if (s67Var2 != null) {
                        }
                        arrayList2.add(fc2Var2);
                        if (s67Var2 != null) {
                        }
                        arrayList5.add(fc2Var2);
                        if (s67Var2 != null) {
                        }
                        arrayList6.add(fc2Var2);
                        num = cv1Var.e9;
                        if (num == null) {
                        }
                        f16 = 0.0f;
                        qt1Var2 = this;
                        float f442222 = f15;
                        float f452222 = f14;
                        View view72222 = view2;
                        if (num != null) {
                        }
                        canvas3 = canvas;
                        z6 = z2;
                    } else {
                        f6 = 1.0f;
                        qt1Var2 = this;
                        v67Var2 = currentMessagesGroup;
                        i4 = childCount;
                        i5 = i10;
                        tq1Var = tq1Var2;
                        f16 = f4;
                    }
                    i10 = i5 + 1;
                    qt1Var3 = qt1Var2;
                    f22 = f32;
                    tq1Var2 = tq1Var;
                    f = f6;
                    f2 = f16;
                    y = f33;
                    currentMessagesGroup = v67Var2;
                    childCount = i4;
                }
                float f49 = y;
                qt1Var = qt1Var3;
                v67 v67Var3 = currentMessagesGroup;
                f5 = f;
                f3 = f4;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i17 = 0; i17 < size3; i17++) {
                        qt1Var.Y(canvas3, f49, (fc2) arrayList3.get(i17), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i18 = i2; i18 < size4; i18++) {
                        qt1Var.Y(canvas3, f49, (fc2) arrayList2.get(i18), 1);
                    }
                    i3 = 1;
                    arrayList2.clear();
                } else {
                    i3 = 1;
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i19 = i2; i19 < size5; i19++) {
                        fc2 fc2Var6 = (fc2) arrayList.get(i19);
                        if (fc2Var6.getCurrentPosition() != null || fc2Var6.getTransitionParams().x0) {
                            qt1Var.Y(canvas3, f49, fc2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i20 = i2; i20 < size6; i20++) {
                        fc2 fc2Var7 = (fc2) arrayList4.get(i20);
                        if (fc2Var7.getCurrentPosition() != null || fc2Var7.getTransitionParams().x0) {
                            qt1Var.Y(canvas3, f49, fc2Var7, 3);
                        }
                    }
                }
                if (cv1Var.e9 != null && v67Var3 != null) {
                    if (cv1Var.V8 != null) {
                        cv1Var.W8.reset();
                        float measuredWidth5 = qt1Var.getMeasuredWidth() / cv1Var.T8.getWidth();
                        cv1Var.W8.postScale(measuredWidth5, measuredWidth5);
                        cv1Var.U8.setLocalMatrix(cv1Var.W8);
                        cv1Var.V8.setAlpha((int) (cv1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), cv1Var.V8);
                        canvas3 = canvas;
                    } else {
                        cv1Var.X8.setAlpha((int) (cv1Var.Z8 * 255.0f * cv1Var.c9));
                        canvas.drawRect(0.0f, 0.0f, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), cv1Var.X8);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i21 = i2; i21 < size7; i21++) {
                        fc2 fc2Var8 = (fc2) arrayList4.get(i21);
                        if (fc2Var8.getCurrentPosition() != null || fc2Var8.getTransitionParams().x0) {
                            qt1Var.Y(canvas3, f49, fc2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
            }
            if (cv1Var.e9 == null) {
                float f50 = cv1Var.c9;
                if (f50 < f5) {
                    if (cv1Var.V8 != null) {
                        cv1Var.W8.reset();
                        float measuredWidth6 = qt1Var.getMeasuredWidth() / cv1Var.T8.getWidth();
                        cv1Var.W8.postScale(measuredWidth6, measuredWidth6);
                        cv1Var.U8.setLocalMatrix(cv1Var.W8);
                        cv1Var.V8.setAlpha((int) (cv1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), cv1Var.V8);
                        canvas3 = canvas;
                    } else {
                        cv1Var.X8.setAlpha((int) ((f5 - f50) * cv1Var.Z8 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), cv1Var.X8);
                        canvas3 = canvas;
                    }
                }
            }
        } else {
            canvas3 = canvas;
            qt1Var = qt1Var3;
            f3 = 0.0f;
            i2 = 0;
            i3 = 1;
        }
        if (cv1Var.b9 != null || ((ArrayList) cv1Var.la.c).size() > 0) {
            hr1 hr1Var4 = cv1Var.X1;
            if (hr1Var4 == null || hr1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, cv1Var.y1, SystemClock.uptimeMillis());
            }
            gr1 gr1Var = cv1Var.m3;
            if (gr1Var != null && gr1Var.getTag() != null) {
                super.drawChild(canvas3, cv1Var.m3, SystemClock.uptimeMillis());
            }
            fr1 fr1Var = cv1Var.n3;
            if (fr1Var != null && fr1Var.getTag() != null) {
                super.drawChild(canvas3, cv1Var.n3, SystemClock.uptimeMillis());
            }
            uk4 uk4Var = cv1Var.L9;
            if (uk4Var != null) {
                super.drawChild(canvas3, uk4Var, SystemClock.uptimeMillis());
            }
            x49 x49Var = cv1Var.wa;
            if (x49Var != null) {
                super.drawChild(canvas3, x49Var, SystemClock.uptimeMillis());
            }
            ni5 ni5Var3 = cv1Var.t2;
            if (ni5Var3 != null) {
                super.drawChild(canvas3, ni5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = cv1Var.N3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, cv1Var.N3, SystemClock.uptimeMillis());
            }
            ns1 ns1Var = cv1Var.O3;
            if (ns1Var != null && ns1Var.getVisibility() == 0) {
                super.drawChild(canvas3, cv1Var.O3, SystemClock.uptimeMillis());
            }
            ni5 ni5Var4 = cv1Var.M1;
            if (ni5Var4 != null && ni5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, cv1Var.M1, SystemClock.uptimeMillis());
            }
            at1 at1Var = cv1Var.Q1;
            if (at1Var != null && at1Var.getVisibility() == 0) {
                super.drawChild(canvas3, cv1Var.Q1, SystemClock.uptimeMillis());
            }
            ni5 ni5Var5 = cv1Var.O1;
            if (ni5Var5 != null && ni5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, cv1Var.O1, SystemClock.uptimeMillis());
            }
            pr1 pr1Var2 = cv1Var.a0;
            if (pr1Var2 != null && pr1Var2.M != null) {
                canvas3.save();
                canvas3.translate(cv1Var.a0.M.getX() + cv1Var.a0.getX(), cv1Var.a0.M.getY() + cv1Var.a0.getY());
                cv1Var.a0.M.draw(canvas3);
                canvas3.restore();
            }
        }
        if (cv1Var.Oa > 0 && qt1Var.f < hl.M(20.0f)) {
            int themedColor = cv1Var.getThemedColor(xrb.d6);
            Paint paint = qt1Var.t0;
            if (paint == null) {
                paint = new Paint();
                qt1Var.t0 = paint;
            }
            if (qt1Var.u0 != themedColor) {
                qt1Var.u0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, qt1Var.getMeasuredHeight() - cv1Var.Oa, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), qt1Var.t0);
            canvas3 = canvas6;
        }
        jd2 jd2Var = cv1Var.oa;
        if (jd2Var != null) {
            if (((jd2Var.T <= f3 || jd2Var.S) ? i2 : i3) != 0) {
                int inputBubbleTop = (int) cv1Var.U.getInputBubbleTop();
                int inputBubbleBottom = (int) cv1Var.U.getInputBubbleBottom();
                cv1 cv1Var2 = cv1Var.sa;
                int i22 = inputBubbleTop - ((int) ((cv1Var2 == null ? f3 : cv1Var2.na) * cv1Var.ta));
                jd2 jd2Var2 = cv1Var.oa;
                qt1Var.getMeasuredWidth();
                jd2Var2.b(canvas3, i22, inputBubbleBottom);
            }
        }
        if (cv1Var.sa != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), (int) (cv1Var.ta * 255.0f), 31);
            canvas3 = canvas;
            cv1Var.sa.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        cv1Var.Wa.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (cv1Var.Ja) {
            canvas3.save();
            aVar = ((e) cv1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) cv1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) cv1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) cv1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (cv1Var.Ka * 255.0f), 31);
            aVar5 = ((e) cv1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        cv1 cv1Var = this.D0;
        if (cv1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            cv1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ms1 ms1Var;
        cv1 cv1Var = this.D0;
        vz1 vz1Var = cv1Var.c4;
        if (vz1Var != null) {
            vz1Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (ms1Var = cv1Var.eb) == null || !ms1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        ms1Var.a(true);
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
        yr1 yr1Var;
        zm5 zm5Var;
        zm5 zm5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        cv1 cv1Var = this.D0;
        vz1 vz1Var = cv1Var.c4;
        if (vz1Var != null) {
            vz1Var.f();
        }
        if (hl.E || cv1Var.isInBubbleMode()) {
            a34 emojiView = cv1Var.a0.getEmojiView();
            pr1 pr1Var = cv1Var.a0;
            y = emojiView != null ? pr1Var.getEmojiView().getY() : pr1Var.getY();
        } else {
            y = cv1Var.a0.getY();
        }
        View view = cv1Var.b9;
        if (view != null) {
            aVar = ((e) cv1Var).actionBar;
        }
        pr1 pr1Var2 = cv1Var.a0;
        if (pr1Var2 == null || !pr1Var2.o4 || motionEvent.getY() >= y) {
            cv1Var.I9 = motionEvent.getY();
            jqb m = cv1Var.w9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!cv1Var.w9.w() || !cv1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                kr1 kr1Var = cv1Var.F1;
                if (kr1Var != null) {
                    if (cv1Var.J3 != null) {
                        z = kr1Var.C(motionEvent);
                        if (cv1Var.F1.I) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !cv1Var.w9.w() || (motionEvent.getY() >= cv1Var.A0.getTop() && motionEvent.getY() <= cv1Var.A0.getBottom())) {
                            yr1Var = cv1Var.Va;
                            if (!yr1Var.n) {
                                return yr1Var.h(motionEvent);
                            }
                            zi4 zi4Var = zi4.f;
                            if (zi4Var == null || !zi4Var.a) {
                                if (cv1Var.isInPreviewMode() && cv1Var.ia) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (cv1Var.y1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                wz6 wz6Var = cv1Var.y1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (wz6Var != null) {
                                                    ((fv1) wz6Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = hl.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], hl.M(56.0f) + i4, hl.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        sq1 sq1Var = cv1Var.p1;
                                        if (sq1Var != null) {
                                            sq1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = hl.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], cv1Var.p1.getMeasuredWidth() + i5, cv1Var.p1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.y0 = motionEvent.getX();
                                                    this.z0 = motionEvent.getY();
                                                    this.A0 = SystemClock.elapsedRealtime();
                                                    this.B0 = z3;
                                                    sq1 sq1Var2 = cv1Var.p1;
                                                    if (sq1Var2 != null) {
                                                        sq1Var2.i0.c(z3);
                                                    }
                                                    z = true;
                                                } else {
                                                    this.A0 = -1L;
                                                }
                                            }
                                        }
                                        z3 = false;
                                        if (z2) {
                                        }
                                    } else if (motionEvent.getAction() == 1) {
                                        sq1 sq1Var3 = cv1Var.p1;
                                        if (sq1Var3 != null) {
                                            sq1Var3.i0.c(false);
                                        }
                                        if (this.B0 || (vxe.a(this.y0, this.z0, motionEvent.getX(), motionEvent.getY()) < hl.M(6.0f) && SystemClock.elapsedRealtime() - this.A0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.B0) {
                                                zm5Var2 = ((e) cv1Var).parentLayout;
                                                cv1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) zm5Var2).S(ProfileActivity.P2(cv1Var.l6));
                                            } else {
                                                zm5Var = ((e) cv1Var).parentLayout;
                                                ((ActionBarLayout) zm5Var).p();
                                            }
                                            motionEvent.setAction(3);
                                        }
                                        this.A0 = -1L;
                                    } else if (motionEvent.getAction() == 3) {
                                        this.A0 = -1L;
                                    }
                                }
                                if (super.dispatchTouchEvent(motionEvent) || z) {
                                }
                            } else {
                                tb0 tb0Var = (tb0) zi4.t().d;
                                if (tb0Var != null) {
                                    tb0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (cv1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = kr1Var.e;
                        if (kr1Var.I) {
                            kr1Var.J = true;
                            kr1Var.I = false;
                            kr1Var.G(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                kr1Var.G(view2, kr1Var.E ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            kr1Var.d = 0;
                            kr1Var.c = 1.0f;
                            kmc kmcVar = kr1Var.N;
                            if (kmcVar != null) {
                                kmcVar.f(1.0f, 0, kr1Var.b);
                            }
                            kr1Var.y(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                yr1Var = cv1Var.Va;
                if (!yr1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cv1 cv1Var = this.D0;
        l4c l4cVar = cv1Var.n0;
        float progress = (view == l4cVar || view == this.M || view == cv1Var.Z || (view instanceof mpa) || l4cVar == null) ? 0.0f : l4cVar.getProgress() * cv1Var.n0.getContentWidth();
        if (progress <= 0.0f) {
            return Z(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean Z = Z(canvas, view, j);
        canvas.restore();
        return Z;
    }

    @Override // rqa
    public float getBottomOffset() {
        return this.D0.A0.getBottom();
    }

    public cv1 getChatActivity() {
        return this.D0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.D0.getThemedColor(xrb.ua);
        ColorDrawable colorDrawable = this.C0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.C0 = new ColorDrawable(themedColor);
        }
        return this.C0;
    }

    @Override // rqa
    public int getKeyboardHeight() {
        if (this.D0.ob) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // rqa
    public float getListTranslationY() {
        return this.D0.A0.getTranslationY();
    }

    @Override // rqa
    public Drawable getNewDrawable() {
        cv1 cv1Var = this.D0;
        if (cv1Var.S7()) {
            return getCompactBackground();
        }
        Drawable l = cv1Var.Da.l();
        return l != null ? l : super.getNewDrawable();
    }

    @Override // rqa
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.D0.Da.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // rqa
    public int getScrollOffset() {
        return this.D0.A0.computeVerticalScrollOffset();
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        zm5 zm5Var;
        zm5 zm5Var2;
        zm5 zm5Var3;
        yq1 yq1Var;
        super.onAttachedToWindow();
        cv1 cv1Var = this.D0;
        if (cv1Var.ob) {
            this.I.b = cv1Var.m1;
        } else {
            zm5Var = ((e) cv1Var).parentLayout;
            if (zm5Var != null) {
                zm5Var2 = ((e) cv1Var).parentLayout;
                if (((ActionBarLayout) zm5Var2).b) {
                    hb hbVar = this.I;
                    zm5Var3 = ((e) cv1Var).parentLayout;
                    hbVar.b = (FrameLayout) zm5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.I.c();
        cv1Var.a0.setAdjustPanLayoutHelper(this.I);
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null && ((a77Var.g4() || a77.K4(a77Var.k)) && a77Var.T == 0 && a77.B0(a77Var.k) == cv1Var.l6)) {
            MediaController.z().s0(cv1Var.d6(false), cv1Var.M8, cv1Var.K8, true);
        }
        jd2 jd2Var = cv1Var.oa;
        if (jd2Var != null) {
            jd2Var.G.I();
            wl wlVar = jd2Var.l0;
            if (wlVar != null && (yq1Var = jd2Var.b0) != null) {
                wlVar.b(yq1Var);
            }
            lq7.f(jd2Var.f0).b(jd2Var, 2);
        }
        cv1Var.Wa.i();
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        yq1 yq1Var;
        super.onDetachedFromWindow();
        this.I.d();
        cv1 cv1Var = this.D0;
        jd2 jd2Var = cv1Var.oa;
        if (jd2Var != null) {
            lq7.f(jd2Var.f0).n(jd2Var, 2);
            jd2Var.G.K();
            wl wlVar = jd2Var.l0;
            if (wlVar != null && (yq1Var = jd2Var.b0) != null) {
                wlVar.o(yq1Var);
            }
            jd2Var.R = 0.0f;
            jd2Var.Q = 0L;
            cv1Var.oa = null;
        }
        cv1Var.Wa.j();
        hl.d3(new kc((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        cv1 cv1Var;
        b81 b81Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (b81Var = (cv1Var = this.D0).N2) == null || !b81Var.a() || cv1Var.N2.getTag() == null) {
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
    @Override // rqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        cv1 cv1Var = this.D0;
        tq1 tq1Var = cv1Var.w;
        int i12 = (measuredWidth - cv1Var.Gb) - cv1Var.Hb;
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
                int i15 = i14 & lq7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    g = tn8.g(i12, measuredWidth2, 2, cv1Var.Gb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = cv1Var.Gb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) cv1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) cv1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) cv1Var).actionBar;
                                    i9 += aVar7.getMeasuredHeight();
                                }
                            }
                        } else if (i15 != 80) {
                            i9 = layoutParams.topMargin;
                        } else {
                            i7 = (i4 - i2) - measuredHeight;
                            i8 = layoutParams.bottomMargin;
                        }
                        if (a0(childAt)) {
                            i9 = 0;
                            i6 = 0;
                        } else {
                            if (childAt != cv1Var.la && childAt != cv1Var.wa && childAt != cv1Var.U && !(childAt instanceof oi5) && childAt != cv1Var.n0) {
                                if (childAt instanceof jqb) {
                                    i10 = cv1Var.Za;
                                } else if (childAt == cv1Var.f1) {
                                    aVar3 = ((e) cv1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) cv1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (cv1Var.a0.V0(childAt)) {
                                    if (!hl.E) {
                                        z2 = ((e) cv1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = cv1Var.a0.getBottom();
                                        }
                                    }
                                    i9 = cv1Var.a0.getTop() - childAt.getMeasuredHeight();
                                    M = hl.M(1.0f);
                                    i9 += M;
                                } else {
                                    pr1 pr1Var = cv1Var.a0;
                                    if (pr1Var != null && (childAt == pr1Var.D2 || childAt == pr1Var.C2)) {
                                        i9 = tn8.B(7.0f, tq1Var.e(), i9);
                                        i6 -= hl.M(3.0f);
                                    } else if (childAt == cv1Var.L2) {
                                        i9 = tn8.B(7.0f, tq1Var.e(), i9);
                                    } else if (pr1Var != null && childAt == pr1Var.f1) {
                                        i9 = tn8.B(9.0f, tq1Var.e(), i9);
                                    } else if (childAt == cv1Var.A0 || childAt == cv1Var.y0 || childAt == cv1Var.m3 || childAt == cv1Var.n3 || childAt == cv1Var.o3) {
                                        i10 = cv1Var.Za;
                                    } else if (childAt != cv1Var.R) {
                                        aVar = ((e) cv1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (cv1Var.isInPreviewMode()) {
                                                M = hl.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == cv1Var.K8) {
                                            aVar2 = ((e) cv1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != cv1Var.q3 && childAt != cv1Var.r3 && childAt != cv1Var.x0) {
                                            if (childAt instanceof b87) {
                                                i9 = hl.m;
                                            } else if (childAt != cv1Var.V) {
                                                if (childAt != cv1Var.c4) {
                                                }
                                            }
                                        }
                                    } else if (pr1Var.a1()) {
                                        i9 -= hl.M(48.0f);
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
                    if (a0(childAt)) {
                    }
                    childAt.layout(i6, i9, measuredWidth2 + i6, measuredHeight + i9);
                } else {
                    g = (measuredWidth - cv1Var.Hb) - measuredWidth2;
                    i5 = layoutParams.rightMargin;
                }
                i6 = g - i5;
                if (i15 == 16) {
                }
                i9 = i7 - i8;
                if (a0(childAt)) {
                }
                childAt.layout(i6, i9, measuredWidth2 + i6, measuredHeight + i9);
            }
        }
        fr1 fr1Var = cv1Var.n3;
        if (fr1Var != null) {
            fr1Var.setBackgroundHeight(getMeasuredHeight());
        }
        cv1Var.M7();
        cv1Var.O7();
        cv1Var.ud(false, false);
        R();
        cv1Var.E5();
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
        w21 w21Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        sq1 sq1Var;
        r7 r7Var;
        a aVar7;
        r7 r7Var2;
        q6 q6Var;
        a aVar8;
        r7 r7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        cv1 cv1Var = this.D0;
        tq1 tq1Var = cv1Var.w;
        int i7 = (size - cv1Var.Gb) - cv1Var.Hb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        e15 e15Var = cv1Var.N.a;
        if (e15Var instanceof f15) {
            ((f15) e15Var).b(i7, size2);
        }
        int i8 = 0;
        if (this.o0 != i7) {
            cv1Var.T4 = false;
            this.o0 = makeMeasureSpec;
            z4 = ((e) cv1Var).inPreviewMode;
            if (z4 || (user = cv1Var.f) == null || !user.self) {
                cv1Var.ja = false;
            } else {
                xpa titleTextView = cv1Var.p1.getTitleTextView();
                if (i7 - hl.M(152.0f) > hl.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !cv1Var.ka;
                    cv1Var.ja = z5;
                    if (!z5 || cv1Var.ka || jfc.x(cv1Var.f)) {
                        sq1Var = cv1Var.p1;
                        if (sq1Var != null && sq1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) cv1Var.p1.getLayoutParams()).rightMargin = hl.M(cv1Var.g4 != 3 && ((r7Var = cv1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        sq1 sq1Var2 = cv1Var.p1;
                        if (sq1Var2 != null && sq1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) cv1Var.p1.getLayoutParams()).rightMargin = hl.M(52.0f);
                        }
                    }
                    if (cv1Var.ja) {
                        r7 r7Var4 = cv1Var.j0;
                        if (r7Var4 != null) {
                            r7Var4.S(40);
                        }
                        r7 r7Var5 = cv1Var.p0;
                        if (r7Var5 != null) {
                            r7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) cv1Var).actionBar;
                        if (!aVar8.o0 && (r7Var3 = cv1Var.p0) != null) {
                            r7Var3.setVisibility(0);
                        }
                        r7 r7Var6 = cv1Var.j0;
                        if (r7Var6 != null) {
                            r7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) cv1Var).actionBar;
                    if (!aVar7.o0 && (q6Var = cv1Var.q0) != null) {
                        q6Var.e((cv1Var.ka || cv1Var.ja) ? 8 : 0);
                    }
                    r7Var2 = cv1Var.j0;
                    if (r7Var2 != null) {
                        TLRPC.UserFull userFull = cv1Var.t8;
                        if (cv1Var.ka) {
                            r7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            r7Var2.S(32);
                        }
                    }
                    cv1Var.T4 = false;
                } else {
                    cv1Var.ja = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            sq1Var = cv1Var.p1;
            if (sq1Var != null) {
                ((ViewGroup.MarginLayoutParams) cv1Var.p1.getLayoutParams()).rightMargin = hl.M(cv1Var.g4 != 3 && ((r7Var = cv1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (cv1Var.ja) {
            }
            aVar7 = ((e) cv1Var).actionBar;
            if (!aVar7.o0) {
                q6Var.e((cv1Var.ka || cv1Var.ja) ? 8 : 0);
            }
            r7Var2 = cv1Var.j0;
            if (r7Var2 != null) {
            }
            cv1Var.T4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) cv1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) cv1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) cv1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + cv1Var.Na >= hl.M(20.0f);
        if (this.n0 != size2) {
            Q();
        }
        int keyboardHeight = getKeyboardHeight();
        if (cv1Var.Oa > 0 && keyboardHeight <= hl.M(20.0f)) {
            i3 = cv1Var.Oa;
            cv1Var.Na = i3;
        } else if (keyboardHeight <= hl.M(20.0f)) {
            i3 = cv1Var.a0.U0() ? cv1Var.a0.getEmojiPadding() : 0;
            cv1Var.Na = i3;
        } else {
            cv1Var.Na = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + cv1Var.Na >= hl.M(20.0f);
        if (MediaController.z().v0 != null && MediaController.z().v0.g4() && z6 != z7) {
            for (int i9 = 0; i9 < cv1Var.A0.getChildCount(); i9++) {
                View childAt = cv1Var.A0.getChildAt(i9);
                if (childAt instanceof fc2) {
                    a77 messageObject = ((fc2) childAt).getMessageObject();
                    if (messageObject.g4() && MediaController.z().H(messageObject)) {
                        cv1Var.A0.getClass();
                        int S = RecyclerView.S(childAt);
                        if (S >= 0) {
                            cv1Var.C0.h1(S, (int) (((((cv1Var.A0.getMeasuredHeight() - cv1Var.R9) - cv1Var.ab) + ((this.f + cv1Var.Na) - r1)) - (z7 ? hl.u : hl.c3(cv1Var.d8(), cv1Var.S7()))) / 2.0f), false);
                            cv1Var.D0.g(S);
                            this.I.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(cv1Var.a0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) cv1Var).inPreviewMode;
                            if (!z || cv1Var.ob) {
                                this.m0 = 0;
                            } else {
                                this.m0 = cv1Var.a0.getMeasuredHeight();
                            }
                            cv1Var.Za = 0;
                            cv1Var.ab = 0;
                            if (qia.f() && !cv1Var.ob && cv1Var.H != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = cv1Var.I;
                                cv1Var.Za = i11;
                                cv1Var.ab = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != cv1Var.a0) {
                                    aVar4 = ((e) cv1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (a0(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == cv1Var.A0 || childAt2 == cv1Var.y0 || (childAt2 instanceof jqb)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(hl.M(10.0f), cv1Var.Za + size2 + cv1Var.ab), TLObject.FLAG_30));
                                        } else if (childAt2 == cv1Var.R) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = hl.M(10.0f);
                                            int i13 = i10 - this.m0;
                                            z3 = ((e) cv1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, hl.M((cv1Var.a0.a1() ? 48 : i8) + 2) + (i13 - (z3 ? hl.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == cv1Var.q3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            cv1Var.q3.setInternalPadding(hl.M(12.0f) + tq1Var.e() + ((int) cv1Var.td));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == cv1Var.r3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - tq1Var.e()) - ((int) cv1Var.td)) - hl.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == cv1Var.f1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (cv1Var.a0.V0(childAt2)) {
                                            my1 my1Var = cv1Var.a0.w2;
                                            if (childAt2 == my1Var && my1Var != null) {
                                                i12 = my1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) cv1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.m0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, hl.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (hl.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.m0) + measuredHeight) - hl.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, hl.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            hr1 hr1Var = cv1Var.X1;
                                            if (childAt2 == hr1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hr1Var.getLayoutParams();
                                                x37 adapter = cv1Var.X1.getAdapter();
                                                if (adapter.x0 == null || adapter.i0) {
                                                    cv1Var.X1.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    cv1Var.X1.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == cv1Var.w9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + cv1Var.Za;
                                                if (keyboardHeight <= hl.M(20.0f) || getLayoutParams().height >= 0 || cv1Var.ob) {
                                                    rt1 rt1Var = cv1Var.w9;
                                                    rt1Var.d0 = 0;
                                                    rt1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    rt1 rt1Var2 = cv1Var.w9;
                                                    rt1Var2.d0 = keyboardHeight;
                                                    rt1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof b87) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - hl.m) - hl.n, TLObject.FLAG_30));
                                            } else if (childAt2 == cv1Var.g2) {
                                                aVar5 = ((e) cv1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) cv1Var).actionBar;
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
                            if (cv1Var.S4) {
                                cv1Var.T4 = true;
                                cv1Var.M7();
                                cv1Var.O7();
                                cv1Var.S4 = false;
                                yq1 yq1Var = cv1Var.A0;
                                yq1Var.measure(View.MeasureSpec.makeMeasureSpec(yq1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cv1Var.A0.getMeasuredHeight(), TLObject.FLAG_30));
                                cv1Var.T4 = false;
                            }
                            i5 = cv1Var.N4;
                            if (i5 != -1) {
                                hl.d3(new zd((Object) this, i5, (byte) 20));
                                cv1Var.N4 = -1;
                            }
                            w21Var = w21.x;
                            if (w21Var != null && cv1Var.Wc != null) {
                                w21Var.l();
                            }
                            cv1Var.d5();
                            this.n0 = size2;
                        }
                    }
                }
            }
        }
        gx1 gx1Var = cv1Var.a0.M4;
        hl.r(gx1Var);
        gx1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(cv1Var.a0, makeMeasureSpec, 0, i2, 0);
        z = ((e) cv1Var).inPreviewMode;
        if (z) {
        }
        this.m0 = 0;
        cv1Var.Za = 0;
        cv1Var.ab = 0;
        if (qia.f()) {
            int i112 = cv1Var.I;
            cv1Var.Za = i112;
            cv1Var.ab = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (cv1Var.S4) {
        }
        i5 = cv1Var.N4;
        if (i5 != -1) {
        }
        w21Var = w21.x;
        if (w21Var != null) {
            w21Var.l();
        }
        cv1Var.d5();
        this.n0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        cv1 cv1Var = this.D0;
        uk0.c(cv1Var.R8, cv1Var.fragmentView);
        cv1Var.S8.d();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.D0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        cv1 cv1Var = this.D0;
        cv1Var.U9 = i2;
        cv1Var.M7();
        cv1Var.O7();
    }

    @Override // rqa
    public final void L() {
    }

    @Override // rqa
    public final void V() {
    }

    @Override // rqa
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
