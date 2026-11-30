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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qt1 extends jpa {
    public int g0;
    public int h0;
    public int i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public final ArrayList l0;
    public final ArrayList m0;
    public Paint n0;
    public int o0;
    public final ot1 p0;
    public final ot1 q0;
    public final RectF r0;
    public float s0;
    public float t0;
    public long u0;
    public boolean v0;
    public ColorDrawable w0;
    public final /* synthetic */ cv1 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [ot1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [ot1] */
    public qt1(cv1 cv1Var, Context context, vl5 vl5Var) {
        super(context, vl5Var);
        this.x0 = cv1Var;
        final byte b = 0;
        this.g0 = 0;
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.p0 = new xj5(this) { // from class: ot1
            public final /* synthetic */ qt1 b;

            {
                this.b = this;
            }

            @Override // xj5
            public final void a(hhb hhbVar, RectF rectF) {
                byte b2 = b;
                hhbVar.b = true;
            }

            @Override // xj5
            public final void g(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cv1 cv1Var2 = this.b.x0;
                        if (cv1Var2.A0.c1() && cv1Var2.A0.getOverScrollMode() != 2) {
                            cv1Var2.A0.g(canvas, rectF);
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
                                    if (!cv1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof ec2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ec2 ec2Var = (ec2) childAt;
                                            if (ec2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, ec2Var.W);
                                                ec2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            cv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (ec2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(ec2Var.getX(), ec2Var.getY());
                                                ec2Var.i1(canvas);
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
                        cv1 cv1Var3 = qt1Var.x0;
                        RectF rectF2 = qt1Var.r0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qt1Var.getWidth(), qt1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cv1Var3.vd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, pqb.l0(pqb.p1(f * 0.85f, cv1Var3.getThemedColor(pqb.d6))));
                            }
                            uk0.b(qt1Var.p0, canvas, rectF, cv1Var3.A0, qt1Var, i2);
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
                                        uk0.a(qt1Var2.q0, canvas, rectF, qt1Var2, qt1Var);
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
        this.q0 = new xj5(this) { // from class: ot1
            public final /* synthetic */ qt1 b;

            {
                this.b = this;
            }

            @Override // xj5
            public final void a(hhb hhbVar, RectF rectF) {
                byte b22 = b2;
                hhbVar.b = true;
            }

            @Override // xj5
            public final void g(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cv1 cv1Var2 = this.b.x0;
                        if (cv1Var2.A0.c1() && cv1Var2.A0.getOverScrollMode() != 2) {
                            cv1Var2.A0.g(canvas, rectF);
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
                                    if (!cv1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof ec2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ec2 ec2Var = (ec2) childAt;
                                            if (ec2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, ec2Var.W);
                                                ec2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            cv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (ec2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(ec2Var.getX(), ec2Var.getY());
                                                ec2Var.i1(canvas);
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
                        cv1 cv1Var3 = qt1Var.x0;
                        RectF rectF2 = qt1Var.r0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qt1Var.getWidth(), qt1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cv1Var3.vd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, pqb.l0(pqb.p1(f * 0.85f, cv1Var3.getThemedColor(pqb.d6))));
                            }
                            uk0.b(qt1Var.p0, canvas, rectF, cv1Var3.A0, qt1Var, i2);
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
                                        uk0.a(qt1Var2.q0, canvas, rectF, qt1Var2, qt1Var);
                                    }
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.r0 = new RectF();
        this.I = new pt1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        cv1 cv1Var = this.x0;
        cv1Var.m1.setTranslationY(f);
        aVar = ((e) cv1Var).actionBar;
        aVar.setTranslationY(0.0f);
        is1 is1Var = cv1Var.Nb;
        if (is1Var != null) {
            is1Var.setTranslationY(cv1Var.D1 != null ? r2.getCurrentHeight() : 0);
        }
        jh5 jh5Var = cv1Var.L1;
        if (jh5Var != null) {
            jh5Var.setTranslationY(0.0f);
        }
        jh5 jh5Var2 = cv1Var.K1;
        if (jh5Var2 != null) {
            jh5Var2.setTranslationY(0.0f);
        }
        cv1Var.f1.setTranslationY(0.0f);
        cv1Var.R.setTranslationY(0.0f);
        cv1Var.U9 = 0.0f;
        cv1Var.V9 = 0.0f;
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
        cv1Var.N7();
    }

    @Override // jpa
    public final boolean O() {
        return false;
    }

    @Override // jpa
    public final boolean P() {
        return false;
    }

    @Override // jpa
    public final int Q() {
        g41 g41Var = this.x0.Y1;
        if (g41Var == null || !g41Var.isShowing()) {
            return super.Q();
        }
        this.f = 0;
        return 0;
    }

    @Override // jpa
    public final void T(Drawable drawable) {
        cv1 cv1Var = this.x0;
        wxc wxcVar = cv1Var.Y;
        if (drawable instanceof pi7) {
            ((pi7) drawable).o();
        }
        j05 c = wxcVar.c(drawable);
        float B = gl.B(wxcVar.b(c));
        float B2 = gl.B(wxcVar.a(c));
        cv1Var.tc = B <= 0.721f;
        cv1Var.uc = B2 <= 0.9f;
        cv1Var.N.a = c;
        o05 o05Var = cv1Var.J;
        if (o05Var != null) {
            Iterator it = o05Var.w.iterator();
            while (it.hasNext()) {
                hl0 hl0Var = ((jl0) it.next()).h0;
                if (hl0Var != null) {
                    hl0Var.h = true;
                }
            }
        }
        o05 o05Var2 = cv1Var.K;
        if (o05Var2 != null) {
            Iterator it2 = o05Var2.w.iterator();
            while (it2.hasNext()) {
                hl0 hl0Var2 = ((jl0) it2.next()).h0;
                if (hl0Var2 != null) {
                    hl0Var2.h = true;
                }
            }
        }
        mz1 mz1Var = cv1Var.Z;
        if (mz1Var != null) {
            mz1Var.setOverlayColor(cv1Var.T7() ? cv1Var.getThemedColor(pqb.va) : 0);
            cv1Var.Z.invalidate();
        }
        ga2 ga2Var = cv1Var.U;
        if (ga2Var != null) {
            ga2Var.invalidate();
        }
        cv1Var.m1.invalidate();
        Iterator it3 = cv1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        cv1Var.checkSystemBarColors();
    }

    public final void Y(Canvas canvas, float f, ec2 ec2Var, int i) {
        int save = canvas.save();
        cv1 cv1Var = this.x0;
        float x = ec2Var.getX() + cv1Var.A0.getLeft();
        float y = ec2Var.getY() + cv1Var.A0.getY() + ec2Var.getPaddingTop();
        float alpha = ec2Var.a() ? ec2Var.getAlpha() : 1.0f;
        canvas.clipRect(cv1Var.A0.getLeft(), f, cv1Var.A0.getRight(), ((((cv1Var.A0.getY() + cv1Var.A0.getMeasuredHeight()) - cv1Var.Za) - cv1Var.w.e()) - cv1Var.pd) - gl.M(9.0f));
        canvas.translate(x, y);
        ec2Var.setInvalidatesParent(true);
        if (i == 0) {
            ec2Var.A1(alpha, canvas, true);
        } else if (i == 1) {
            ec2Var.h1(canvas, alpha);
        } else if (i == 2) {
            ec2Var.Q0(alpha, canvas, ec2Var.getCurrentPosition() != null && (ec2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = ec2Var.getCurrentPosition() != null && (ec2Var.getCurrentPosition().l & 1) == 0;
            ec2Var.V0(canvas, alpha);
            if (!z) {
                ec2Var.q1(canvas, alpha, null);
            }
        } else if (i == 4 && ((ec2Var.getCurrentPosition() == null || (ec2Var.getCurrentPosition().l & 1) != 0) && cv1Var.d9 != null)) {
            float f2 = (cv1Var.Y8 * cv1Var.b9) / 0.2f;
            canvas.save();
            ec2Var.u1(canvas, cv1Var.d9, f2, cv1Var.Z8);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            ec2Var.v1(this, canvas, cv1Var.e9, cv1Var.d9, f2);
            canvas.restore();
        }
        ec2Var.setInvalidatesParent(false);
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
        y57 y57Var;
        boolean z;
        boolean z2;
        sr1 sr1Var;
        y57 y57Var2;
        r rVar;
        a aVar2;
        a aVar3;
        cv1 cv1Var = this.x0;
        boolean z3 = false;
        if ((cv1Var.a9 == null && ((ArrayList) cv1Var.ka.c).size() <= 0) || (view != cv1Var.y1 && view != cv1Var.m3 && view != cv1Var.n3 && view != cv1Var.K9 && view != cv1Var.va && view != cv1Var.t2 && view != null && view != cv1Var.N3 && view != cv1Var.O3)) {
            if ((view != cv1Var.N3 || !PhotoViewer.q0().V0()) && (!cv1Var.qa || view != cv1Var.A0)) {
                if (cv1Var.Ia) {
                    aVar3 = ((e) cv1Var).actionBar;
                }
                if (view != cv1Var.q3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (b81Var = cv1Var.N2) != null && b81Var.a() && cv1Var.N2.getTag() != null) {
                            aVar = ((e) cv1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        y57Var = MediaController.z().v0;
                        if (y57Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == cv1Var.J8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) cv1Var).actionBar;
                    } else {
                        if (view != cv1Var.A0) {
                            if (view != cv1Var.U) {
                            }
                        }
                        y57Var = MediaController.z().v0;
                        if (y57Var == null && y57Var.T == 0) {
                            z = y57Var.g4();
                            if (z || y57.K4(y57Var.k)) {
                                z2 = true;
                                if (view == cv1Var.J8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-cv1Var.la) - (cv1Var.sa != 0.0f ? (cv1Var.A0.getMeasuredHeight() - cv1Var.la) * cv1Var.sa : 0.0f));
                                    if (y57Var != null && y57Var.D == 5) {
                                        if (pqb.k3 != null && cv1Var.L8.d) {
                                            int x = ((int) view.getX()) - gl.M(3.0f);
                                            int y = ((int) view.getY()) - gl.M(2.0f);
                                            canvas.save();
                                            canvas.scale(cv1Var.J8.getScaleX(), cv1Var.J8.getScaleY(), view.getX(), view.getY());
                                            pqb.k3.setAlpha(ep7.d4);
                                            pqb.k3.setBounds(x, y, gl.M(6.0f) + gl.c3(cv1Var.e8(), cv1Var.T7()) + x, gl.M(6.0f) + gl.c3(cv1Var.e8(), cv1Var.T7()) + y);
                                            pqb.k3.draw(canvas);
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-gl.M(1000.0f));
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
                                if (z2 && view == cv1Var.A0 && y57Var.D != 5 && (sr1Var = cv1Var.J8) != null && sr1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-cv1Var.la) - (cv1Var.sa != 0.0f ? (cv1Var.A0.getMeasuredHeight() - cv1Var.la) * cv1Var.sa : 0.0f)) + cv1Var.ma);
                                    super.drawChild(canvas, cv1Var.J8, j);
                                    if (cv1Var.K8 != null) {
                                        canvas.save();
                                        canvas.translate(cv1Var.K8.getX(), cv1Var.A0.getY() + cv1Var.K8.getTop());
                                        ec2 ec2Var = cv1Var.K8;
                                        if (z) {
                                            ec2Var.t1(canvas);
                                            invalidate();
                                            cv1Var.K8.invalidate();
                                        } else {
                                            ec2Var.j1(canvas);
                                            ec2 ec2Var2 = cv1Var.K8;
                                            if (!ec2Var2.T9 && ((y57Var2 = ec2Var2.Q5) == null || y57Var2.D != 27)) {
                                                ec2Var2.A1(ec2Var2.getAlpha(), canvas, true);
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
                        if (view == cv1Var.J8) {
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
        cv1 cv1Var = this.x0;
        return view == cv1Var.N2 || view == cv1Var.F1 || view == cv1Var.K9 || view == cv1Var.Z || view == cv1Var.Z3 || view == cv1Var.n0 || (view instanceof foa);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        cv1 cv1Var = this.x0;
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
    @Override // jpa, android.view.ViewGroup, android.view.View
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
        t57 t57Var;
        ec2 ec2Var;
        q57 q57Var;
        t57 t57Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        ec2 ec2Var2;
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
        q57 q57Var2;
        Integer num;
        float f16;
        qt1 qt1Var2;
        f79 f79Var;
        fl1 fl1Var2;
        float f17;
        kqb kqbVar;
        float f18;
        fl1 fl1Var3;
        float f19;
        float f20;
        View view3;
        Canvas canvas5;
        tx1 tx1Var;
        ec2 ec2Var3;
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
        cv1 cv1Var = qt1Var3.x0;
        tq1 tq1Var2 = cv1Var.w;
        ArrayList arrayList7 = cv1Var.F6;
        cv1Var.a0.X2();
        cv1Var.Qc();
        if (cv1Var.Pa || ((ar1Var = cv1Var.B0) != null && ar1Var.k())) {
            cv1Var.Pa = false;
            cv1Var.bd();
        }
        cv1Var.ud(false, false);
        cv1Var.dd();
        jh5 jh5Var = cv1Var.v2;
        if (jh5Var != null && jh5Var.W) {
            jh5Var.z();
        }
        jh5 jh5Var2 = cv1Var.x2;
        if (jh5Var2 != null && jh5Var2.W) {
            jh5Var2.z();
        }
        float f22 = 0.2f;
        float f23 = 2.0f;
        if (cv1Var.Ia) {
            aVar10 = ((e) cv1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), qt1Var3.getMeasuredWidth(), qt1Var3.getMeasuredHeight(), (int) (cv1Var.Ja * 255.0f), 31);
            float f24 = (cv1Var.Ja * 0.2f) + 0.8f;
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
            ec2 ec2Var4 = (ec2) arrayList7.get(i9);
            u57 u57Var = ec2Var4.getMessageObject().N1;
            if (u57Var != null) {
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
                    i7 = currentHeight2 + (z4 ? gl.m : 0);
                } else {
                    i7 = 0;
                }
                f21 = f23;
                canvas2.clipRect(0.0f, i7 + cv1Var.R9, qt1Var3.getWidth(), qt1Var3.getHeight());
                ImageReceiver photoImage = ec2Var4.getPhotoImage();
                ec2Var4.getLocationInWindow(gl.R);
                int topViewEnterProgress = (int) ((cv1Var.a0.getTopViewEnterProgress() * gl.M(48.0f)) + ((int) uv6.B(1.0f, u57Var.g, ec2Var4.getTranslationY(), r8[1])));
                boolean z5 = u57Var.h;
                float f25 = u57Var.e;
                float f26 = u57Var.b;
                float f27 = topViewEnterProgress;
                if (z5) {
                    canvas2.translate(f25, gl.S1(f26, f27, u57Var.g));
                } else {
                    canvas2.translate(f25, gl.S1(f26, photoImage.s() + f27, u57Var.g));
                }
                float f28 = u57Var.d;
                canvas2.scale(f28, f28);
                if (!u57Var.h) {
                    canvas2.translate(-photoImage.r(), -photoImage.s());
                }
                ec2Var4.setTimeAlpha(u57Var.f);
                ec2Var4.draw(canvas2);
                canvas2.restore();
            } else {
                f21 = f23;
            }
            i9++;
            f23 = f21;
        }
        float f29 = f23;
        if (cv1Var.d9 == null || cv1Var.a9 == null) {
            if (cv1Var.U8 != null) {
                cv1Var.V8.reset();
                float measuredWidth = qt1Var3.getMeasuredWidth() / cv1Var.S8.getWidth();
                cv1Var.V8.postScale(measuredWidth, measuredWidth);
                cv1Var.T8.setLocalMatrix(cv1Var.V8);
                cv1Var.U8.setAlpha((int) (cv1Var.c9 * 255.0f));
                if (cv1Var.U8.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, qt1Var3.getMeasuredWidth(), qt1Var3.getMeasuredHeight(), cv1Var.U8);
                }
            } else {
                cv1Var.W8.setAlpha((int) (cv1Var.Y8 * 255.0f * (cv1Var.a9 != null ? cv1Var.b9 : 1.0f)));
                if (cv1Var.W8.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, qt1Var3.getMeasuredWidth(), qt1Var3.getMeasuredHeight(), cv1Var.W8);
                }
            }
        }
        if (cv1Var.d9 != null && cv1Var.f9) {
            qt1Var3.invalidate();
        }
        View view4 = cv1Var.a9;
        if (view4 != null) {
            if (view4 == cv1Var.y1) {
                float f30 = cv1Var.b9;
                if (f30 < 1.0f) {
                    cv1Var.W8.setAlpha((int) ((1.0f - f30) * cv1Var.Y8 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, qt1Var3.getMeasuredWidth(), qt1Var3.getMeasuredHeight(), cv1Var.W8);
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
                if (cv1Var.b9 < 1.0f) {
                    canvas3 = canvas;
                    i6 = 1;
                    canvas3.saveLayerAlpha(cv1Var.a9.getLeft(), cv1Var.a9.getTop(), cv1Var.a9.getRight(), cv1Var.a9.getBottom(), (int) (cv1Var.b9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                    i6 = 1;
                }
                canvas3.translate(cv1Var.a9.getLeft(), cv1Var.a9.getTop());
                View view5 = cv1Var.a9;
                aVar6 = ((e) cv1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(cv1Var.a9.getX() - cv1Var.a9.getLeft(), 0.0f);
                    float measuredWidth2 = cv1Var.a9.getMeasuredWidth() / f29;
                    float measuredHeight2 = cv1Var.a9.getMeasuredHeight() / f29;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, cv1Var.X8);
                }
                cv1Var.a9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f31 = cv1Var.b9;
                if (f31 < 1.0f) {
                    cv1Var.W8.setAlpha((int) ((1.0f - f31) * cv1Var.Y8 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, qt1Var3.getMeasuredWidth(), qt1Var3.getMeasuredHeight(), cv1Var.W8);
                }
                qt1Var = qt1Var3;
                i3 = i6;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
            } else {
                canvas3 = canvas;
                float y = ((cv1Var.A0.getY() + cv1Var.Q9) - cv1Var.S9) - gl.M(4.0f);
                View view6 = cv1Var.a9;
                t57 currentMessagesGroup = view6 instanceof ec2 ? ((ec2) view6).getCurrentMessagesGroup() : null;
                int childCount = cv1Var.A0.getChildCount();
                int i10 = 0;
                boolean z6 = false;
                while (true) {
                    arrayList = qt1Var3.l0;
                    float f32 = f22;
                    arrayList2 = qt1Var3.k0;
                    arrayList3 = qt1Var3.j0;
                    f4 = f2;
                    arrayList4 = qt1Var3.m0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = cv1Var.A0.getChildAt(i10);
                    if (childAt instanceof ec2) {
                        ec2Var = (ec2) childAt;
                        t57Var = ec2Var.getCurrentMessagesGroup();
                        q57Var = ec2Var.getCurrentPosition();
                        fl1Var = null;
                    } else {
                        fl1Var = childAt instanceof fl1 ? (fl1) childAt : null;
                        t57Var = null;
                        ec2Var = null;
                        q57Var = null;
                    }
                    float f33 = y;
                    if ((childAt == cv1Var.a9 || (currentMessagesGroup != null && currentMessagesGroup == t57Var)) && childAt.getAlpha() != f4) {
                        if (z6 || ec2Var == null || currentMessagesGroup == null) {
                            t57Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            ec2Var2 = ec2Var;
                            arrayList6 = arrayList4;
                            tq1Var = tq1Var2;
                            z = true;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            s57 s57Var = currentMessagesGroup.m;
                            t57Var2 = currentMessagesGroup;
                            ec2 ec2Var5 = s57Var.m;
                            i4 = childCount;
                            if (ec2Var5 != null) {
                                float U1 = ec2Var5.U1(true);
                                float f34 = s57Var.a + U1 + s57Var.e;
                                float f35 = s57Var.b + s57Var.f;
                                float f36 = s57Var.c + U1 + s57Var.g;
                                float f37 = f35;
                                float f38 = s57Var.d + s57Var.h;
                                if (!s57Var.j) {
                                    f37 = s57Var.m.getTranslationY() + f37;
                                    f38 = s57Var.m.getTranslationY() + f38;
                                }
                                float M = f37 < (cv1Var.Q9 - ((float) cv1Var.S9)) - ((float) gl.M(20.0f)) ? (cv1Var.Q9 - cv1Var.S9) - gl.M(20.0f) : f37;
                                view = childAt;
                                float M2 = f38 > ((float) (gl.M(20.0f) + cv1Var.A0.getMeasuredHeight())) ? gl.M(20.0f) + cv1Var.A0.getMeasuredHeight() : f38;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        ec2Var3 = ec2Var;
                                        z3 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    y57 y57Var = (y57) arrayList8.get(i11);
                                    int i13 = i11;
                                    if (cv1Var.o6[y57.B0(y57Var.k) == cv1Var.l6 ? (char) 0 : (char) 1].indexOfKey(y57Var.e1()) < 0) {
                                        ec2Var3 = ec2Var;
                                        z3 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - tq1Var2.e()) - cv1Var.pd) - gl.M(9.0f);
                                hr1 hr1Var2 = cv1Var.X1;
                                float d = measuredHeight3 - (hr1Var2 != null ? hr1Var2.d() : f4);
                                hr1 hr1Var3 = cv1Var.X1;
                                canvas3.clipRect(f4, f33 + (hr1Var3 != null ? hr1Var3.e() : f4), getMeasuredWidth(), d);
                                canvas3.translate(f4, cv1Var.A0.getY());
                                boolean z7 = s57Var.k;
                                boolean z8 = s57Var.l;
                                arrayList6 = arrayList4;
                                tq1Var = tq1Var2;
                                ec2Var2 = ec2Var3;
                                z = true;
                                f6 = 1.0f;
                                s57Var.m.K0(canvas, (int) f34, (int) M, (int) f36, (int) M2, z7, z8, z3, 0);
                                canvas.restore();
                                z2 = true;
                                if (ec2Var2 != null && ec2Var2.getPhotoImage().F()) {
                                    invalidate();
                                }
                                float left = cv1Var.A0.getLeft();
                                float right = cv1Var.A0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - tq1Var.e()) - cv1Var.pd) - cv1Var.t7(y3c.c)) - gl.M(f7);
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
                                if (ec2Var2 != null || !ec2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + cv1Var.A0.getLeft());
                                    f39 = Math.max(f39, view.getY() + cv1Var.A0.getY());
                                    right = Math.min(right, view.getX() + cv1Var.A0.getLeft() + view.getMeasuredWidth());
                                    f40 = Math.min(f40, view.getY() + cv1Var.A0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f40;
                                f11 = f39;
                                float f41 = right;
                                float max2 = Math.max(left, cv1Var.n7());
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
                                    if (ec2Var2 != null) {
                                        ec2Var2.setInvalidatesParent(z);
                                        ec2Var2.setScrimReaction(cv1Var.d9);
                                    } else if (fl1Var != null) {
                                        fl1Var.setInvalidatesParent(z);
                                        fl1Var.setScrimReaction(cv1Var.d9);
                                    }
                                    canvas4.clipRect(f14, f12, f15, f13);
                                    canvas4.translate(view.getX() + cv1Var.A0.getLeft(), view.getY() + cv1Var.A0.getY());
                                    if (ec2Var2 != null && t57Var2 == null && ec2Var2.L0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, ec2Var2.getPaddingTop());
                                        ec2Var2.M0(canvas4, z, false);
                                        canvas4.restore();
                                    }
                                    if (ec2Var2 != null && t57Var2 == null) {
                                        ec2Var2.b1(canvas4, cv1Var.c9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (ec2Var2 != null && ec2Var2.l2()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, ec2Var2.getPaddingTop());
                                        ec2Var2.i1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (fl1Var != null) {
                                        fl1Var.K(canvas4);
                                    }
                                    canvas4.restore();
                                    if (ec2Var2 != null) {
                                        ec2Var2.setInvalidatesParent(false);
                                        ec2Var2.setScrimReaction(null);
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
                                q57Var2 = q57Var;
                                if (q57Var2 != null) {
                                    if (ec2Var2 != null) {
                                    }
                                    num = cv1Var.d9;
                                    if (num == null && ec2Var2 != null && t57Var2 == null) {
                                        if (cv1Var.U8 != null) {
                                            cv1Var.V8.reset();
                                            float measuredWidth3 = getMeasuredWidth() / cv1Var.S8.getWidth();
                                            cv1Var.V8.postScale(measuredWidth3, measuredWidth3);
                                            cv1Var.T8.setLocalMatrix(cv1Var.V8);
                                            cv1Var.U8.setAlpha((int) (cv1Var.c9 * 255.0f));
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), cv1Var.U8);
                                        } else {
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            cv1Var.W8.setAlpha((int) (cv1Var.Y8 * 255.0f * cv1Var.b9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), cv1Var.W8);
                                        }
                                        if (f11 < f10) {
                                            float f42 = (cv1Var.Y8 * cv1Var.b9) / f32;
                                            float alpha = view3.getAlpha() * cv1Var.b9;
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
                                            ec2Var2.u1(canvas5, cv1Var.d9, f42, cv1Var.Z8);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + cv1Var.A0.getLeft(), view3.getY() + cv1Var.A0.getY() + view3.getPaddingTop());
                                            ec2Var2.v1(this, canvas5, cv1Var.e9, cv1Var.d9, f42);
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
                                            kqb kqbVar2 = fl1Var.h1;
                                            f79 f79Var2 = fl1Var.F0;
                                            if (cv1Var.U8 == null) {
                                                cv1Var.V8.reset();
                                                float measuredWidth4 = qt1Var2.getMeasuredWidth() / cv1Var.S8.getWidth();
                                                cv1Var.V8.postScale(measuredWidth4, measuredWidth4);
                                                cv1Var.T8.setLocalMatrix(cv1Var.V8);
                                                cv1Var.U8.setAlpha((int) (cv1Var.c9 * 255.0f));
                                                fl1Var2 = fl1Var;
                                                f79Var = f79Var2;
                                                canvas.drawRect(0.0f, 0.0f, qt1Var2.getMeasuredWidth(), qt1Var2.getMeasuredHeight(), cv1Var.U8);
                                            } else {
                                                f79Var = f79Var2;
                                                fl1Var2 = fl1Var;
                                                cv1Var.W8.setAlpha((int) (cv1Var.Y8 * 255.0f * cv1Var.b9));
                                                canvas.drawRect(0.0f, 0.0f, qt1Var2.getMeasuredWidth(), qt1Var2.getMeasuredHeight(), cv1Var.W8);
                                            }
                                            if (f11 < f10) {
                                                float f46 = (cv1Var.Y8 * cv1Var.b9) / f32;
                                                float alpha2 = view7.getAlpha() * cv1Var.b9;
                                                if (alpha2 < f6) {
                                                    float f47 = f12;
                                                    float f48 = f13;
                                                    kqbVar = kqbVar2;
                                                    canvas.saveLayerAlpha(f45, f47, f44, f48, (int) (alpha2 * 255.0f), 31);
                                                    f18 = f48;
                                                    f17 = f47;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f17 = f12;
                                                    kqbVar = kqbVar2;
                                                    f18 = f13;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f45, f17, f44, f18);
                                                canvas3.translate(view7.getX() + cv1Var.A0.getLeft(), view7.getY() + cv1Var.A0.getY() + view7.getPaddingTop());
                                                Integer num2 = cv1Var.d9;
                                                boolean z9 = cv1Var.Z8;
                                                f79Var.getClass();
                                                if (kqbVar != null) {
                                                    fl1Var3 = fl1Var2;
                                                    kqbVar.b(fl1Var3.v0, fl1Var3.u0 + gl.M(4.0f), fl1Var2.getMeasuredWidth(), fl1Var3.w0);
                                                } else {
                                                    fl1Var3 = fl1Var2;
                                                    pqb.q(fl1Var3.v0, fl1Var3.u0 + gl.M(4.0f), fl1Var3.getMeasuredWidth(), fl1Var3.w0);
                                                }
                                                f79 f79Var3 = f79Var;
                                                f79Var3.A = f46;
                                                f79Var3.B = z9;
                                                f79Var3.d(canvas3, fl1Var3.x2.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + cv1Var.A0.getLeft(), view7.getY() + cv1Var.A0.getY() + view7.getPaddingTop());
                                                int i15 = cv1Var.e9;
                                                Integer num3 = cv1Var.d9;
                                                f79Var3.getClass();
                                                if (kqbVar != null) {
                                                    kqbVar.b(fl1Var3.v0, fl1Var3.u0 + gl.M(4.0f), fl1Var3.getMeasuredWidth(), fl1Var3.w0);
                                                } else {
                                                    pqb.q(fl1Var3.v0, fl1Var3.u0 + gl.M(4.0f), fl1Var3.getMeasuredWidth(), fl1Var3.w0);
                                                }
                                                f79Var3.A = f46;
                                                f79Var3.f(qt1Var2, canvas3, i15, num3);
                                                canvas3.restore();
                                                z6 = z2;
                                            }
                                        }
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                } else if (!q57Var2.h) {
                                    if (q57Var2.a == 0) {
                                    }
                                    if (q57Var2 != null || (q57Var2.l & ec2Var2.G()) != 0) {
                                        arrayList5.add(ec2Var2);
                                    }
                                    if (q57Var2 != null) {
                                        int i16 = q57Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = cv1Var.d9;
                                        if (num == null) {
                                        }
                                        f16 = 0.0f;
                                        qt1Var2 = this;
                                        float f442 = f15;
                                        float f452 = f14;
                                        View view72 = view2;
                                        if (num != null) {
                                            kqb kqbVar22 = fl1Var.h1;
                                            f79 f79Var22 = fl1Var.F0;
                                            if (cv1Var.U8 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                        }
                                        canvas3 = canvas;
                                        z6 = z2;
                                    }
                                    arrayList6.add(ec2Var2);
                                    num = cv1Var.d9;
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
                                if (q57Var2 != null || q57Var2.h) {
                                    arrayList3.add(ec2Var2);
                                }
                                if (q57Var2 != null || (q57Var2.a == 0 && q57Var2.c == 0 && ec2Var2.k2())) {
                                    arrayList2.add(ec2Var2);
                                }
                                if (q57Var2 != null) {
                                }
                                arrayList5.add(ec2Var2);
                                if (q57Var2 != null) {
                                }
                                arrayList6.add(ec2Var2);
                                num = cv1Var.d9;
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
                                ec2Var2 = ec2Var;
                                arrayList6 = arrayList4;
                                tq1Var = tq1Var2;
                                z = true;
                                f6 = 1.0f;
                            }
                        }
                        z2 = z6;
                        if (ec2Var2 != null) {
                            invalidate();
                        }
                        float left2 = cv1Var.A0.getLeft();
                        float right2 = cv1Var.A0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - tq1Var.e()) - cv1Var.pd) - cv1Var.t7(y3c.c)) - gl.M(f7);
                        hr1Var = cv1Var.X1;
                        if (hr1Var == null) {
                        }
                        pr1Var = cv1Var.a0;
                        if (pr1Var != null) {
                            f9 = Math.max(f9, !tx1Var.f ? 0.0f : Math.max(0.0f, tx1Var.getMeasuredHeight() - (tx1Var.c.getTranslationY() + tx1Var.e)));
                        }
                        float f392 = f33 + f8;
                        float f402 = measuredHeight42 - f9;
                        if (ec2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + cv1Var.A0.getLeft());
                        f392 = Math.max(f392, view.getY() + cv1Var.A0.getY());
                        right2 = Math.min(right2, view.getX() + cv1Var.A0.getLeft() + view.getMeasuredWidth());
                        f402 = Math.min(f402, view.getY() + cv1Var.A0.getY() + view.getMeasuredHeight());
                        f10 = f402;
                        f11 = f392;
                        float f412 = right2;
                        float max22 = Math.max(left2, cv1Var.n7());
                        if (f11 >= f10) {
                        }
                        q57Var2 = q57Var;
                        if (q57Var2 != null) {
                        }
                        if (q57Var2 != null) {
                        }
                        arrayList3.add(ec2Var2);
                        if (q57Var2 != null) {
                        }
                        arrayList2.add(ec2Var2);
                        if (q57Var2 != null) {
                        }
                        arrayList5.add(ec2Var2);
                        if (q57Var2 != null) {
                        }
                        arrayList6.add(ec2Var2);
                        num = cv1Var.d9;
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
                        t57Var2 = currentMessagesGroup;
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
                    currentMessagesGroup = t57Var2;
                    childCount = i4;
                }
                float f49 = y;
                qt1Var = qt1Var3;
                t57 t57Var3 = currentMessagesGroup;
                f5 = f;
                f3 = f4;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i17 = 0; i17 < size3; i17++) {
                        qt1Var.Y(canvas3, f49, (ec2) arrayList3.get(i17), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i18 = i2; i18 < size4; i18++) {
                        qt1Var.Y(canvas3, f49, (ec2) arrayList2.get(i18), 1);
                    }
                    i3 = 1;
                    arrayList2.clear();
                } else {
                    i3 = 1;
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i19 = i2; i19 < size5; i19++) {
                        ec2 ec2Var6 = (ec2) arrayList.get(i19);
                        if (ec2Var6.getCurrentPosition() != null || ec2Var6.getTransitionParams().x0) {
                            qt1Var.Y(canvas3, f49, ec2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i20 = i2; i20 < size6; i20++) {
                        ec2 ec2Var7 = (ec2) arrayList4.get(i20);
                        if (ec2Var7.getCurrentPosition() != null || ec2Var7.getTransitionParams().x0) {
                            qt1Var.Y(canvas3, f49, ec2Var7, 3);
                        }
                    }
                }
                if (cv1Var.d9 != null && t57Var3 != null) {
                    if (cv1Var.U8 != null) {
                        cv1Var.V8.reset();
                        float measuredWidth5 = qt1Var.getMeasuredWidth() / cv1Var.S8.getWidth();
                        cv1Var.V8.postScale(measuredWidth5, measuredWidth5);
                        cv1Var.T8.setLocalMatrix(cv1Var.V8);
                        cv1Var.U8.setAlpha((int) (cv1Var.c9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), cv1Var.U8);
                        canvas3 = canvas;
                    } else {
                        cv1Var.W8.setAlpha((int) (cv1Var.Y8 * 255.0f * cv1Var.b9));
                        canvas.drawRect(0.0f, 0.0f, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), cv1Var.W8);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i21 = i2; i21 < size7; i21++) {
                        ec2 ec2Var8 = (ec2) arrayList4.get(i21);
                        if (ec2Var8.getCurrentPosition() != null || ec2Var8.getTransitionParams().x0) {
                            qt1Var.Y(canvas3, f49, ec2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
            }
            if (cv1Var.d9 == null) {
                float f50 = cv1Var.b9;
                if (f50 < f5) {
                    if (cv1Var.U8 != null) {
                        cv1Var.V8.reset();
                        float measuredWidth6 = qt1Var.getMeasuredWidth() / cv1Var.S8.getWidth();
                        cv1Var.V8.postScale(measuredWidth6, measuredWidth6);
                        cv1Var.T8.setLocalMatrix(cv1Var.V8);
                        cv1Var.U8.setAlpha((int) (cv1Var.c9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), cv1Var.U8);
                        canvas3 = canvas;
                    } else {
                        cv1Var.W8.setAlpha((int) ((f5 - f50) * cv1Var.Y8 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), cv1Var.W8);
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
        if (cv1Var.a9 != null || ((ArrayList) cv1Var.ka.c).size() > 0) {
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
            pk4 pk4Var = cv1Var.K9;
            if (pk4Var != null) {
                super.drawChild(canvas3, pk4Var, SystemClock.uptimeMillis());
            }
            r39 r39Var = cv1Var.va;
            if (r39Var != null) {
                super.drawChild(canvas3, r39Var, SystemClock.uptimeMillis());
            }
            jh5 jh5Var3 = cv1Var.t2;
            if (jh5Var3 != null) {
                super.drawChild(canvas3, jh5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = cv1Var.N3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, cv1Var.N3, SystemClock.uptimeMillis());
            }
            ns1 ns1Var = cv1Var.O3;
            if (ns1Var != null && ns1Var.getVisibility() == 0) {
                super.drawChild(canvas3, cv1Var.O3, SystemClock.uptimeMillis());
            }
            jh5 jh5Var4 = cv1Var.M1;
            if (jh5Var4 != null && jh5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, cv1Var.M1, SystemClock.uptimeMillis());
            }
            at1 at1Var = cv1Var.Q1;
            if (at1Var != null && at1Var.getVisibility() == 0) {
                super.drawChild(canvas3, cv1Var.Q1, SystemClock.uptimeMillis());
            }
            jh5 jh5Var5 = cv1Var.O1;
            if (jh5Var5 != null && jh5Var5.getVisibility() == 0) {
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
        if (cv1Var.Na > 0 && qt1Var.f < gl.M(20.0f)) {
            int themedColor = cv1Var.getThemedColor(pqb.d6);
            Paint paint = qt1Var.n0;
            if (paint == null) {
                paint = new Paint();
                qt1Var.n0 = paint;
            }
            if (qt1Var.o0 != themedColor) {
                qt1Var.o0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, qt1Var.getMeasuredHeight() - cv1Var.Na, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), qt1Var.n0);
            canvas3 = canvas6;
        }
        id2 id2Var = cv1Var.na;
        if (id2Var != null) {
            if (((id2Var.T <= f3 || id2Var.S) ? i2 : i3) != 0) {
                int inputBubbleTop = (int) cv1Var.U.getInputBubbleTop();
                int inputBubbleBottom = (int) cv1Var.U.getInputBubbleBottom();
                cv1 cv1Var2 = cv1Var.ra;
                int i22 = inputBubbleTop - ((int) ((cv1Var2 == null ? f3 : cv1Var2.ma) * cv1Var.sa));
                id2 id2Var2 = cv1Var.na;
                qt1Var.getMeasuredWidth();
                id2Var2.b(canvas3, i22, inputBubbleBottom);
            }
        }
        if (cv1Var.ra != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, qt1Var.getMeasuredWidth(), qt1Var.getMeasuredHeight(), (int) (cv1Var.sa * 255.0f), 31);
            canvas3 = canvas;
            cv1Var.ra.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        cv1Var.Va.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (cv1Var.Ia) {
            canvas3.save();
            aVar = ((e) cv1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) cv1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) cv1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) cv1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (cv1Var.Ja * 255.0f), 31);
            aVar5 = ((e) cv1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        cv1 cv1Var = this.x0;
        if (cv1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            cv1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ms1 ms1Var;
        cv1 cv1Var = this.x0;
        vz1 vz1Var = cv1Var.c4;
        if (vz1Var != null) {
            vz1Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (ms1Var = cv1Var.db) == null || !ms1Var.s) {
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
        vl5 vl5Var;
        vl5 vl5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        cv1 cv1Var = this.x0;
        vz1 vz1Var = cv1Var.c4;
        if (vz1Var != null) {
            vz1Var.f();
        }
        if (gl.E || cv1Var.isInBubbleMode()) {
            x24 emojiView = cv1Var.a0.getEmojiView();
            pr1 pr1Var = cv1Var.a0;
            y = emojiView != null ? pr1Var.getEmojiView().getY() : pr1Var.getY();
        } else {
            y = cv1Var.a0.getY();
        }
        View view = cv1Var.a9;
        if (view != null) {
            aVar = ((e) cv1Var).actionBar;
        }
        pr1 pr1Var2 = cv1Var.a0;
        if (pr1Var2 == null || !pr1Var2.o4 || motionEvent.getY() >= y) {
            cv1Var.H9 = motionEvent.getY();
            bpb m = cv1Var.v9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!cv1Var.v9.w() || !cv1Var.v9.m(getContext()).onTouchEvent(motionEvent)) {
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
                        if (motionEvent.getAction() == 0 || !cv1Var.v9.w() || (motionEvent.getY() >= cv1Var.A0.getTop() && motionEvent.getY() <= cv1Var.A0.getBottom())) {
                            yr1Var = cv1Var.Ua;
                            if (!yr1Var.n) {
                                return yr1Var.h(motionEvent);
                            }
                            si4 si4Var = si4.f;
                            if (si4Var == null || !si4Var.a) {
                                if (cv1Var.isInPreviewMode() && cv1Var.ha) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (cv1Var.y1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                vy6 vy6Var = cv1Var.y1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (vy6Var != null) {
                                                    ((fv1) vy6Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = gl.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], gl.M(56.0f) + i4, gl.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                            Rect rect2 = gl.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], cv1Var.p1.getMeasuredWidth() + i5, cv1Var.p1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.s0 = motionEvent.getX();
                                                    this.t0 = motionEvent.getY();
                                                    this.u0 = SystemClock.elapsedRealtime();
                                                    this.v0 = z3;
                                                    sq1 sq1Var2 = cv1Var.p1;
                                                    if (sq1Var2 != null) {
                                                        sq1Var2.i0.c(z3);
                                                    }
                                                    z = true;
                                                } else {
                                                    this.u0 = -1L;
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
                                        if (this.v0 || (awe.a(this.s0, this.t0, motionEvent.getX(), motionEvent.getY()) < gl.M(6.0f) && SystemClock.elapsedRealtime() - this.u0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.v0) {
                                                vl5Var2 = ((e) cv1Var).parentLayout;
                                                cv1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) vl5Var2).S(ProfileActivity.P2(cv1Var.l6));
                                            } else {
                                                vl5Var = ((e) cv1Var).parentLayout;
                                                ((ActionBarLayout) vl5Var).p();
                                            }
                                            motionEvent.setAction(3);
                                        }
                                        this.u0 = -1L;
                                    } else if (motionEvent.getAction() == 3) {
                                        this.u0 = -1L;
                                    }
                                }
                                if (super.dispatchTouchEvent(motionEvent) || z) {
                                }
                            } else {
                                tb0 tb0Var = (tb0) si4.r().d;
                                if (tb0Var != null) {
                                    tb0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (cv1Var.v9.m(getContext()).onTouchEvent(motionEvent)) {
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
                            clc clcVar = kr1Var.N;
                            if (clcVar != null) {
                                clcVar.f(1.0f, 0, kr1Var.b);
                            }
                            kr1Var.y(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                yr1Var = cv1Var.Ua;
                if (!yr1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cv1 cv1Var = this.x0;
        e3c e3cVar = cv1Var.n0;
        float progress = (view == e3cVar || view == this.M || view == cv1Var.Z || (view instanceof foa) || e3cVar == null) ? 0.0f : e3cVar.getProgress() * cv1Var.n0.getContentWidth();
        if (progress <= 0.0f) {
            return Z(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean Z = Z(canvas, view, j);
        canvas.restore();
        return Z;
    }

    @Override // jpa
    public float getBottomOffset() {
        return this.x0.A0.getBottom();
    }

    public cv1 getChatActivity() {
        return this.x0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.x0.getThemedColor(pqb.ua);
        ColorDrawable colorDrawable = this.w0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.w0 = new ColorDrawable(themedColor);
        }
        return this.w0;
    }

    @Override // jpa
    public int getKeyboardHeight() {
        if (this.x0.nb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // jpa
    public float getListTranslationY() {
        return this.x0.A0.getTranslationY();
    }

    @Override // jpa
    public Drawable getNewDrawable() {
        cv1 cv1Var = this.x0;
        if (cv1Var.T7()) {
            return getCompactBackground();
        }
        Drawable l = cv1Var.Ca.l();
        return l != null ? l : super.getNewDrawable();
    }

    @Override // jpa
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.x0.Ca.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // jpa
    public int getScrollOffset() {
        return this.x0.A0.computeVerticalScrollOffset();
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        vl5 vl5Var;
        vl5 vl5Var2;
        vl5 vl5Var3;
        yq1 yq1Var;
        super.onAttachedToWindow();
        cv1 cv1Var = this.x0;
        if (cv1Var.nb) {
            this.I.b = cv1Var.m1;
        } else {
            vl5Var = ((e) cv1Var).parentLayout;
            if (vl5Var != null) {
                vl5Var2 = ((e) cv1Var).parentLayout;
                if (((ActionBarLayout) vl5Var2).b) {
                    gb gbVar = this.I;
                    vl5Var3 = ((e) cv1Var).parentLayout;
                    gbVar.b = (FrameLayout) vl5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.I.c();
        cv1Var.a0.setAdjustPanLayoutHelper(this.I);
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null && ((y57Var.g4() || y57.K4(y57Var.k)) && y57Var.T == 0 && y57.B0(y57Var.k) == cv1Var.l6)) {
            MediaController.z().t0(cv1Var.d6(false), cv1Var.L8, cv1Var.J8, true);
        }
        id2 id2Var = cv1Var.na;
        if (id2Var != null) {
            id2Var.G.I();
            vl vlVar = id2Var.l0;
            if (vlVar != null && (yq1Var = id2Var.b0) != null) {
                vlVar.b(yq1Var);
            }
            ep7.f(id2Var.f0).b(id2Var, 2);
        }
        cv1Var.Va.i();
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        yq1 yq1Var;
        super.onDetachedFromWindow();
        this.I.d();
        cv1 cv1Var = this.x0;
        id2 id2Var = cv1Var.na;
        if (id2Var != null) {
            ep7.f(id2Var.f0).n(id2Var, 2);
            id2Var.G.K();
            vl vlVar = id2Var.l0;
            if (vlVar != null && (yq1Var = id2Var.b0) != null) {
                vlVar.o(yq1Var);
            }
            id2Var.R = 0.0f;
            id2Var.Q = 0L;
            cv1Var.na = null;
        }
        cv1Var.Va.j();
        gl.d3(new jc((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        cv1 cv1Var;
        b81 b81Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (b81Var = (cv1Var = this.x0).N2) == null || !b81Var.a() || cv1Var.N2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.zd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        cv1 cv1Var = this.x0;
        tq1 tq1Var = cv1Var.w;
        int i12 = (measuredWidth - cv1Var.Db) - cv1Var.Eb;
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
                int i15 = i14 & ep7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    g = km8.g(i12, measuredWidth2, 2, cv1Var.Db) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = cv1Var.Db + layoutParams.leftMargin;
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
                            if (childAt != cv1Var.ka && childAt != cv1Var.va && childAt != cv1Var.U && !(childAt instanceof kh5) && childAt != cv1Var.n0) {
                                if (childAt instanceof bpb) {
                                    i10 = cv1Var.Ya;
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
                                    if (!gl.E) {
                                        z2 = ((e) cv1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = cv1Var.a0.getBottom();
                                        }
                                    }
                                    i9 = cv1Var.a0.getTop() - childAt.getMeasuredHeight();
                                    M = gl.M(1.0f);
                                    i9 += M;
                                } else {
                                    pr1 pr1Var = cv1Var.a0;
                                    if (pr1Var != null && (childAt == pr1Var.D2 || childAt == pr1Var.C2)) {
                                        i9 = km8.B(7.0f, tq1Var.e(), i9);
                                        i6 -= gl.M(3.0f);
                                    } else if (childAt == cv1Var.L2) {
                                        i9 = km8.B(7.0f, tq1Var.e(), i9);
                                    } else if (pr1Var != null && childAt == pr1Var.f1) {
                                        i9 = km8.B(9.0f, tq1Var.e(), i9);
                                    } else if (childAt == cv1Var.A0 || childAt == cv1Var.y0 || childAt == cv1Var.m3 || childAt == cv1Var.n3 || childAt == cv1Var.o3) {
                                        i10 = cv1Var.Ya;
                                    } else if (childAt != cv1Var.R) {
                                        aVar = ((e) cv1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (cv1Var.isInPreviewMode()) {
                                                M = gl.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == cv1Var.J8) {
                                            aVar2 = ((e) cv1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != cv1Var.q3 && childAt != cv1Var.r3 && childAt != cv1Var.x0) {
                                            if (childAt instanceof z67) {
                                                i9 = gl.m;
                                            } else if (childAt != cv1Var.V) {
                                                if (childAt != cv1Var.c4) {
                                                }
                                            }
                                        }
                                    } else if (pr1Var.a1()) {
                                        i9 -= gl.M(48.0f);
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
                    g = (measuredWidth - cv1Var.Eb) - measuredWidth2;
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
        cv1Var.N7();
        cv1Var.P7();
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
        cv1 cv1Var = this.x0;
        tq1 tq1Var = cv1Var.w;
        int i7 = (size - cv1Var.Db) - cv1Var.Eb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        j05 j05Var = cv1Var.N.a;
        if (j05Var instanceof k05) {
            ((k05) j05Var).b(i7, size2);
        }
        int i8 = 0;
        if (this.i0 != i7) {
            cv1Var.T4 = false;
            this.i0 = makeMeasureSpec;
            z4 = ((e) cv1Var).inPreviewMode;
            if (z4 || (user = cv1Var.f) == null || !user.self) {
                cv1Var.ia = false;
            } else {
                qoa titleTextView = cv1Var.p1.getTitleTextView();
                if (i7 - gl.M(152.0f) > gl.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !cv1Var.ja;
                    cv1Var.ia = z5;
                    if (!z5 || cv1Var.ja || cec.x(cv1Var.f)) {
                        sq1Var = cv1Var.p1;
                        if (sq1Var != null && sq1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) cv1Var.p1.getLayoutParams()).rightMargin = gl.M(cv1Var.g4 != 3 && ((r7Var = cv1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        sq1 sq1Var2 = cv1Var.p1;
                        if (sq1Var2 != null && sq1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) cv1Var.p1.getLayoutParams()).rightMargin = gl.M(52.0f);
                        }
                    }
                    if (cv1Var.ia) {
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
                        q6Var.e((cv1Var.ja || cv1Var.ia) ? 8 : 0);
                    }
                    r7Var2 = cv1Var.j0;
                    if (r7Var2 != null) {
                        TLRPC.UserFull userFull = cv1Var.s8;
                        if (cv1Var.ja) {
                            r7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            r7Var2.S(32);
                        }
                    }
                    cv1Var.T4 = false;
                } else {
                    cv1Var.ia = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            sq1Var = cv1Var.p1;
            if (sq1Var != null) {
                ((ViewGroup.MarginLayoutParams) cv1Var.p1.getLayoutParams()).rightMargin = gl.M(cv1Var.g4 != 3 && ((r7Var = cv1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (cv1Var.ia) {
            }
            aVar7 = ((e) cv1Var).actionBar;
            if (!aVar7.o0) {
                q6Var.e((cv1Var.ja || cv1Var.ia) ? 8 : 0);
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
        boolean z6 = this.f + cv1Var.Ma >= gl.M(20.0f);
        if (this.h0 != size2) {
            Q();
        }
        int keyboardHeight = getKeyboardHeight();
        if (cv1Var.Na > 0 && keyboardHeight <= gl.M(20.0f)) {
            i3 = cv1Var.Na;
            cv1Var.Ma = i3;
        } else if (keyboardHeight <= gl.M(20.0f)) {
            i3 = cv1Var.a0.U0() ? cv1Var.a0.getEmojiPadding() : 0;
            cv1Var.Ma = i3;
        } else {
            cv1Var.Ma = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + cv1Var.Ma >= gl.M(20.0f);
        if (MediaController.z().v0 != null && MediaController.z().v0.g4() && z6 != z7) {
            for (int i9 = 0; i9 < cv1Var.A0.getChildCount(); i9++) {
                View childAt = cv1Var.A0.getChildAt(i9);
                if (childAt instanceof ec2) {
                    y57 messageObject = ((ec2) childAt).getMessageObject();
                    if (messageObject.g4() && MediaController.z().H(messageObject)) {
                        cv1Var.A0.getClass();
                        int S = RecyclerView.S(childAt);
                        if (S >= 0) {
                            cv1Var.C0.h1(S, (int) (((((cv1Var.A0.getMeasuredHeight() - cv1Var.Q9) - cv1Var.Za) + ((this.f + cv1Var.Ma) - r1)) - (z7 ? gl.u : gl.c3(cv1Var.e8(), cv1Var.T7()))) / 2.0f), false);
                            cv1Var.D0.g(S);
                            this.I.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(cv1Var.a0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) cv1Var).inPreviewMode;
                            if (!z || cv1Var.nb) {
                                this.g0 = 0;
                            } else {
                                this.g0 = cv1Var.a0.getMeasuredHeight();
                            }
                            cv1Var.Ya = 0;
                            cv1Var.Za = 0;
                            if (kha.f() && !cv1Var.nb && cv1Var.H != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = cv1Var.I;
                                cv1Var.Ya = i11;
                                cv1Var.Za = i11;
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
                                        } else if (childAt2 == cv1Var.A0 || childAt2 == cv1Var.y0 || (childAt2 instanceof bpb)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), cv1Var.Ya + size2 + cv1Var.Za), TLObject.FLAG_30));
                                        } else if (childAt2 == cv1Var.R) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = gl.M(10.0f);
                                            int i13 = i10 - this.g0;
                                            z3 = ((e) cv1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, gl.M((cv1Var.a0.a1() ? 48 : i8) + 2) + (i13 - (z3 ? gl.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == cv1Var.q3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            cv1Var.q3.setInternalPadding(gl.M(12.0f) + tq1Var.e() + ((int) cv1Var.qd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == cv1Var.r3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - tq1Var.e()) - ((int) cv1Var.qd)) - gl.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == cv1Var.f1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (cv1Var.a0.V0(childAt2)) {
                                            my1 my1Var = cv1Var.a0.w2;
                                            if (childAt2 == my1Var && my1Var != null) {
                                                i12 = my1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) cv1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.g0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, gl.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (gl.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.g0) + measuredHeight) - gl.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, gl.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            hr1 hr1Var = cv1Var.X1;
                                            if (childAt2 == hr1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hr1Var.getLayoutParams();
                                                v27 adapter = cv1Var.X1.getAdapter();
                                                if (adapter.x0 == null || adapter.i0) {
                                                    cv1Var.X1.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    cv1Var.X1.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == cv1Var.v9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + cv1Var.Ya;
                                                if (keyboardHeight <= gl.M(20.0f) || getLayoutParams().height >= 0 || cv1Var.nb) {
                                                    rt1 rt1Var = cv1Var.v9;
                                                    rt1Var.d0 = 0;
                                                    rt1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    rt1 rt1Var2 = cv1Var.v9;
                                                    rt1Var2.d0 = keyboardHeight;
                                                    rt1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof z67) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - gl.m) - gl.n, TLObject.FLAG_30));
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
                                cv1Var.N7();
                                cv1Var.P7();
                                cv1Var.S4 = false;
                                yq1 yq1Var = cv1Var.A0;
                                yq1Var.measure(View.MeasureSpec.makeMeasureSpec(yq1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cv1Var.A0.getMeasuredHeight(), TLObject.FLAG_30));
                                cv1Var.T4 = false;
                            }
                            i5 = cv1Var.N4;
                            if (i5 != -1) {
                                gl.d3(new yd((Object) this, i5, (byte) 20));
                                cv1Var.N4 = -1;
                            }
                            w21Var = w21.x;
                            if (w21Var != null && cv1Var.Tc != null) {
                                w21Var.l();
                            }
                            cv1Var.d5();
                            this.h0 = size2;
                        }
                    }
                }
            }
        }
        gx1 gx1Var = cv1Var.a0.M4;
        gl.r(gx1Var);
        gx1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(cv1Var.a0, makeMeasureSpec, 0, i2, 0);
        z = ((e) cv1Var).inPreviewMode;
        if (z) {
        }
        this.g0 = 0;
        cv1Var.Ya = 0;
        cv1Var.Za = 0;
        if (kha.f()) {
            int i112 = cv1Var.I;
            cv1Var.Ya = i112;
            cv1Var.Za = i112;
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
        this.h0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        cv1 cv1Var = this.x0;
        uk0.c(cv1Var.Q8, cv1Var.fragmentView);
        cv1Var.R8.d();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.x0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        cv1 cv1Var = this.x0;
        cv1Var.T9 = i2;
        cv1Var.N7();
        cv1Var.P7();
    }

    @Override // jpa
    public final void L() {
    }

    @Override // jpa
    public final void V() {
    }

    @Override // jpa
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
