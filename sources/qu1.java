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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qu1 extends psa {
    public final ou1 A0;
    public final RectF B0;
    public float C0;
    public float D0;
    public long E0;
    public boolean F0;
    public ColorDrawable G0;
    public final /* synthetic */ cw1 H0;
    public int q0;
    public int r0;
    public int s0;
    public final ArrayList t0;
    public final ArrayList u0;
    public final ArrayList v0;
    public final ArrayList w0;
    public Paint x0;
    public int y0;
    public final ou1 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [ou1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [ou1] */
    public qu1(cw1 cw1Var, Context context, so5 so5Var) {
        super(context, so5Var);
        this.H0 = cw1Var;
        final byte b = 0;
        this.q0 = 0;
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.z0 = new um5(this) { // from class: ou1
            public final /* synthetic */ qu1 b;

            {
                this.b = this;
            }

            @Override // um5
            public final void a(nkb nkbVar, RectF rectF) {
                byte b2 = b;
                nkbVar.b = true;
            }

            @Override // um5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cw1 cw1Var2 = this.b.H0;
                        if (cw1Var2.A0.d1() && cw1Var2.A0.getOverScrollMode() != 2) {
                            cw1Var2.A0.e(canvas, rectF);
                            break;
                        } else {
                            cw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = cw1Var2.A0.getChildCount();
                                xr1 xr1Var = cw1Var2.A0;
                                if (i >= childCount) {
                                    xr1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = xr1Var.getChildAt(i);
                                    if (!cw1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof md2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            md2 md2Var = (md2) childAt;
                                            if (md2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, md2Var.W);
                                                md2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            cw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (md2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(md2Var.getX(), md2Var.getY());
                                                md2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof fm1;
                                            xr1 xr1Var2 = cw1Var2.A0;
                                            if (z) {
                                                xr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((fm1) childAt).L(canvas);
                                                canvas.restore();
                                            } else {
                                                xr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        qu1 qu1Var = this.b;
                        cw1 cw1Var3 = qu1Var.H0;
                        RectF rectF2 = qu1Var.B0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qu1Var.getWidth(), qu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cw1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, wtb.l0(wtb.p1(f * 0.85f, cw1Var3.getThemedColor(wtb.d6))));
                            }
                            sl0.b(qu1Var.z0, canvas, rectF, cw1Var3.A0, qu1Var, i2);
                            su suVar = cw1Var3.a4;
                            if (suVar != null) {
                                sl0.b(suVar, canvas, rectF, suVar, qu1Var, i3);
                            }
                            js1 js1Var = cw1Var3.F1;
                            if (js1Var != null && js1Var.getVisibility() == 0) {
                                int childCount2 = cw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = cw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof kw1) && childAt2.getVisibility() == 0) {
                                        qu1 qu1Var2 = ((kw1) childAt2).a.m1;
                                        sl0.a(qu1Var2.A0, canvas, rectF, qu1Var2, qu1Var);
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
        this.A0 = new um5(this) { // from class: ou1
            public final /* synthetic */ qu1 b;

            {
                this.b = this;
            }

            @Override // um5
            public final void a(nkb nkbVar, RectF rectF) {
                byte b22 = b2;
                nkbVar.b = true;
            }

            @Override // um5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cw1 cw1Var2 = this.b.H0;
                        if (cw1Var2.A0.d1() && cw1Var2.A0.getOverScrollMode() != 2) {
                            cw1Var2.A0.e(canvas, rectF);
                            break;
                        } else {
                            cw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = cw1Var2.A0.getChildCount();
                                xr1 xr1Var = cw1Var2.A0;
                                if (i >= childCount) {
                                    xr1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = xr1Var.getChildAt(i);
                                    if (!cw1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof md2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            md2 md2Var = (md2) childAt;
                                            if (md2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, md2Var.W);
                                                md2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            cw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (md2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(md2Var.getX(), md2Var.getY());
                                                md2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof fm1;
                                            xr1 xr1Var2 = cw1Var2.A0;
                                            if (z) {
                                                xr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((fm1) childAt).L(canvas);
                                                canvas.restore();
                                            } else {
                                                xr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        qu1 qu1Var = this.b;
                        cw1 cw1Var3 = qu1Var.H0;
                        RectF rectF2 = qu1Var.B0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qu1Var.getWidth(), qu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cw1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, wtb.l0(wtb.p1(f * 0.85f, cw1Var3.getThemedColor(wtb.d6))));
                            }
                            sl0.b(qu1Var.z0, canvas, rectF, cw1Var3.A0, qu1Var, i2);
                            su suVar = cw1Var3.a4;
                            if (suVar != null) {
                                sl0.b(suVar, canvas, rectF, suVar, qu1Var, i3);
                            }
                            js1 js1Var = cw1Var3.F1;
                            if (js1Var != null && js1Var.getVisibility() == 0) {
                                int childCount2 = cw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = cw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof kw1) && childAt2.getVisibility() == 0) {
                                        qu1 qu1Var2 = ((kw1) childAt2).a.m1;
                                        sl0.a(qu1Var2.A0, canvas, rectF, qu1Var2, qu1Var);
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
        this.I = new pu1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        cw1 cw1Var = this.H0;
        cw1Var.m1.setTranslationY(f);
        aVar = ((e) cw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        it1 it1Var = cw1Var.Qb;
        if (it1Var != null) {
            it1Var.setTranslationY(cw1Var.D1 != null ? r2.getCurrentHeight() : 0);
        }
        gk5 gk5Var = cw1Var.L1;
        if (gk5Var != null) {
            gk5Var.setTranslationY(0.0f);
        }
        gk5 gk5Var2 = cw1Var.K1;
        if (gk5Var2 != null) {
            gk5Var2.setTranslationY(0.0f);
        }
        cw1Var.f1.setTranslationY(0.0f);
        cw1Var.R.setTranslationY(0.0f);
        cw1Var.V9 = 0.0f;
        cw1Var.W9 = 0.0f;
        cw1Var.m1.setBackgroundTranslation(0);
        r rVar = cw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        z81 z81Var = cw1Var.N2;
        if (z81Var != null) {
            ul0 ul0Var = (ul0) z81Var.b;
            ul0Var.u = 0.0f;
            ul0Var.d.invalidate();
        }
        cw1Var.setFragmentPanTranslationOffset(0);
        cw1Var.N7();
    }

    @Override // psa
    public final boolean P() {
        return false;
    }

    @Override // psa
    public final boolean Q() {
        return false;
    }

    @Override // psa
    public final int R() {
        e51 e51Var = this.H0.Y1;
        if (e51Var == null || !e51Var.isShowing()) {
            return super.R();
        }
        this.f = 0;
        return 0;
    }

    @Override // psa
    public final void U(Drawable drawable) {
        cw1 cw1Var = this.H0;
        n1d n1dVar = cw1Var.Y;
        x25 c = n1dVar.c(drawable);
        float B = pl.B(n1dVar.b(c));
        float B2 = pl.B(n1dVar.a(c));
        cw1Var.wc = B <= 0.721f;
        cw1Var.xc = B2 <= 0.9f;
        cw1Var.N.a = c;
        c35 c35Var = cw1Var.J;
        if (c35Var != null) {
            Iterator it = c35Var.w.iterator();
            while (it.hasNext()) {
                fm0 fm0Var = ((hm0) it.next()).h0;
                if (fm0Var != null) {
                    fm0Var.h = true;
                }
            }
        }
        c35 c35Var2 = cw1Var.K;
        if (c35Var2 != null) {
            Iterator it2 = c35Var2.w.iterator();
            while (it2.hasNext()) {
                fm0 fm0Var2 = ((hm0) it2.next()).h0;
                if (fm0Var2 != null) {
                    fm0Var2.h = true;
                }
            }
        }
        l02 l02Var = cw1Var.Z;
        if (l02Var != null) {
            l02Var.setOverlayColor(cw1Var.T7() ? cw1Var.getThemedColor(wtb.va) : 0);
            cw1Var.Z.invalidate();
        }
        pb2 pb2Var = cw1Var.U;
        if (pb2Var != null) {
            pb2Var.invalidate();
        }
        cw1Var.m1.invalidate();
        Iterator it3 = cw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        cw1Var.checkSystemBarColors();
    }

    public final void a0(Canvas canvas, float f, md2 md2Var, int i) {
        int save = canvas.save();
        cw1 cw1Var = this.H0;
        float x = md2Var.getX() + cw1Var.A0.getLeft();
        float y = md2Var.getY() + cw1Var.A0.getY() + md2Var.getPaddingTop();
        float alpha = md2Var.a() ? md2Var.getAlpha() : 1.0f;
        canvas.clipRect(cw1Var.A0.getLeft(), f, cw1Var.A0.getRight(), ((((cw1Var.A0.getY() + cw1Var.A0.getMeasuredHeight()) - cw1Var.ab) - cw1Var.w.e()) - cw1Var.sd) - pl.M(9.0f));
        canvas.translate(x, y);
        md2Var.setInvalidatesParent(true);
        if (i == 0) {
            md2Var.A1(alpha, canvas, true);
        } else if (i == 1) {
            md2Var.h1(canvas, alpha);
        } else if (i == 2) {
            md2Var.Q0(alpha, canvas, md2Var.getCurrentPosition() != null && (md2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = md2Var.getCurrentPosition() != null && (md2Var.getCurrentPosition().l & 1) == 0;
            md2Var.V0(canvas, alpha);
            if (!z) {
                md2Var.q1(canvas, alpha, null);
            }
        } else if (i == 4 && ((md2Var.getCurrentPosition() == null || (md2Var.getCurrentPosition().l & 1) != 0) && cw1Var.e9 != null)) {
            float f2 = (cw1Var.Z8 * cw1Var.c9) / 0.2f;
            canvas.save();
            md2Var.u1(canvas, cw1Var.e9, f2, cw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            md2Var.v1(this, canvas, cw1Var.f9, cw1Var.e9, f2);
            canvas.restore();
        }
        md2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        cw1 cw1Var = this.H0;
        os1 os1Var = cw1Var.a0;
        if (os1Var == null || view != os1Var.n0) {
            super.addView(view, i, layoutParams);
        } else {
            l02 l02Var = cw1Var.Z;
            int indexOfChild = l02Var != null ? indexOfChild(l02Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        os1 os1Var2 = cw1Var.a0;
        if (os1Var2 != null && view == os1Var2.n0) {
            yp0 yp0Var = (yp0) view;
            yp0Var.setBackgroundDrawable(cw1Var.L.c(yp0Var.c, cw1Var.E, false));
        }
        os1 os1Var3 = cw1Var.a0;
        if (os1Var3 == null || view != (lVar = os1Var3.D2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(cw1Var.L);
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
        z81 z81Var;
        a aVar;
        u87 u87Var;
        boolean z;
        boolean z2;
        rs1 rs1Var;
        u87 u87Var2;
        r rVar;
        a aVar2;
        a aVar3;
        cw1 cw1Var = this.H0;
        boolean z3 = false;
        if ((cw1Var.b9 == null && cw1Var.la.a.size() <= 0) || (view != cw1Var.y1 && view != cw1Var.m3 && view != cw1Var.n3 && view != cw1Var.L9 && view != cw1Var.wa && view != cw1Var.t2 && view != null && view != cw1Var.N3 && view != cw1Var.O3)) {
            if ((view != cw1Var.N3 || !PhotoViewer.r0().V0()) && (!cw1Var.ra || view != cw1Var.A0)) {
                if (cw1Var.Ja) {
                    aVar3 = ((e) cw1Var).actionBar;
                }
                if (view != cw1Var.q3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (z81Var = cw1Var.N2) != null && z81Var.a() && cw1Var.N2.getTag() != null) {
                            aVar = ((e) cw1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        u87Var = MediaController.z().v0;
                        if (u87Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == cw1Var.K8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) cw1Var).actionBar;
                    } else {
                        if (view != cw1Var.A0) {
                            if (view != cw1Var.U) {
                            }
                        }
                        u87Var = MediaController.z().v0;
                        if (u87Var == null && u87Var.T == 0) {
                            z = u87Var.h4();
                            if (z || u87.L4(u87Var.k)) {
                                z2 = true;
                                if (view == cw1Var.K8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-cw1Var.ma) - (cw1Var.ta != 0.0f ? (cw1Var.A0.getMeasuredHeight() - cw1Var.ma) * cw1Var.ta : 0.0f));
                                    if (u87Var != null && u87Var.D == 5) {
                                        if (wtb.k3 != null && cw1Var.M8.d) {
                                            int x = ((int) view.getX()) - pl.M(3.0f);
                                            int y = ((int) view.getY()) - pl.M(2.0f);
                                            canvas.save();
                                            canvas.scale(cw1Var.K8.getScaleX(), cw1Var.K8.getScaleY(), view.getX(), view.getY());
                                            wtb.k3.setAlpha(es7.d4);
                                            wtb.k3.setBounds(x, y, pl.M(6.0f) + pl.d3(cw1Var.e8(), cw1Var.T7()) + x, pl.M(6.0f) + pl.d3(cw1Var.e8(), cw1Var.T7()) + y);
                                            wtb.k3.draw(canvas);
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-pl.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == cw1Var.U && (rVar = cw1Var.q3) != null && rVar.getVisibility() == 0) {
                                    super.drawChild(canvas, cw1Var.q3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == cw1Var.A0 && u87Var.D != 5 && (rs1Var = cw1Var.K8) != null && rs1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-cw1Var.ma) - (cw1Var.ta != 0.0f ? (cw1Var.A0.getMeasuredHeight() - cw1Var.ma) * cw1Var.ta : 0.0f)) + cw1Var.na);
                                    super.drawChild(canvas, cw1Var.K8, j);
                                    if (cw1Var.L8 != null) {
                                        canvas.save();
                                        canvas.translate(cw1Var.L8.getX(), cw1Var.A0.getY() + cw1Var.L8.getTop());
                                        md2 md2Var = cw1Var.L8;
                                        if (z) {
                                            md2Var.t1(canvas);
                                            invalidate();
                                            cw1Var.L8.invalidate();
                                        } else {
                                            md2Var.j1(canvas);
                                            md2 md2Var2 = cw1Var.L8;
                                            if (!md2Var2.W9 && ((u87Var2 = md2Var2.T5) == null || u87Var2.D != 27)) {
                                                md2Var2.A1(md2Var2.getAlpha(), canvas, true);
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
                        if (view == cw1Var.K8) {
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
        cw1 cw1Var = this.H0;
        return view == cw1Var.N2 || view == cw1Var.F1 || view == cw1Var.L9 || view == cw1Var.Z || view == cw1Var.Z3 || view == cw1Var.n0 || (view instanceof kra);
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
    @Override // psa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        float f;
        float f2;
        Canvas canvas3;
        qu1 qu1Var;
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
        fm1 fm1Var;
        p87 p87Var;
        md2 md2Var;
        m87 m87Var;
        p87 p87Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        md2 md2Var2;
        ArrayList arrayList6;
        py pyVar;
        boolean z;
        float f6;
        float f7;
        boolean z2;
        gs1 gs1Var;
        float f8;
        float f9;
        os1 os1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        float f14;
        float f15;
        View view2;
        m87 m87Var2;
        Integer num;
        float f16;
        qu1 qu1Var2;
        ha9 ha9Var;
        fm1 fm1Var2;
        float f17;
        stb stbVar;
        float f18;
        fm1 fm1Var3;
        float f19;
        float f20;
        View view3;
        Canvas canvas5;
        ty1 ty1Var;
        md2 md2Var3;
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
        zr1 zr1Var;
        qu1 qu1Var3 = this;
        cw1 cw1Var = qu1Var3.H0;
        py pyVar2 = cw1Var.w;
        ArrayList arrayList7 = cw1Var.F6;
        cw1Var.a0.V2();
        cw1Var.Qc();
        if (cw1Var.Qa || ((zr1Var = cw1Var.B0) != null && zr1Var.k())) {
            cw1Var.Qa = false;
            cw1Var.cd();
        }
        cw1Var.vd(false, false);
        cw1Var.ed();
        gk5 gk5Var = cw1Var.v2;
        if (gk5Var != null && gk5Var.W) {
            gk5Var.z();
        }
        gk5 gk5Var2 = cw1Var.x2;
        if (gk5Var2 != null && gk5Var2.W) {
            gk5Var2.z();
        }
        float f22 = 0.2f;
        float f23 = 2.0f;
        if (cw1Var.Ja) {
            aVar10 = ((e) cw1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), qu1Var3.getMeasuredWidth(), qu1Var3.getMeasuredHeight(), (int) (cw1Var.Ka * 255.0f), 31);
            float f24 = (cw1Var.Ka * 0.2f) + 0.8f;
            canvas2.scale(f24, f24, qu1Var3.getMeasuredWidth() / 2.0f, qu1Var3.getMeasuredHeight() / 2.0f);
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
            md2 md2Var4 = (md2) arrayList7.get(i9);
            q87 q87Var = md2Var4.getMessageObject().N1;
            if (q87Var != null) {
                canvas2.save();
                aVar7 = ((e) cw1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) cw1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) cw1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    at1 at1Var = cw1Var.D1;
                    int currentHeight = measuredHeight + (at1Var != null ? at1Var.getCurrentHeight() : 0);
                    ls1 ls1Var = cw1Var.E1;
                    int currentHeight2 = currentHeight + (ls1Var != null ? ls1Var.getCurrentHeight() : 0);
                    z4 = ((e) cw1Var).inPreviewMode;
                    i7 = currentHeight2 + (z4 ? pl.m : 0);
                } else {
                    i7 = 0;
                }
                f21 = f23;
                canvas2.clipRect(0.0f, i7 + cw1Var.S9, qu1Var3.getWidth(), qu1Var3.getHeight());
                ImageReceiver photoImage = md2Var4.getPhotoImage();
                md2Var4.getLocationInWindow(pl.R);
                int topViewEnterProgress = (int) ((cw1Var.a0.getTopViewEnterProgress() * pl.M(48.0f)) + ((int) x07.z(1.0f, q87Var.g, md2Var4.getTranslationY(), r8[1])));
                boolean z5 = q87Var.h;
                float f25 = q87Var.e;
                float f26 = q87Var.b;
                float f27 = topViewEnterProgress;
                if (z5) {
                    canvas2.translate(f25, pl.T1(f26, f27, q87Var.g));
                } else {
                    canvas2.translate(f25, pl.T1(f26, photoImage.s() + f27, q87Var.g));
                }
                float f28 = q87Var.d;
                canvas2.scale(f28, f28);
                if (!q87Var.h) {
                    canvas2.translate(-photoImage.r(), -photoImage.s());
                }
                md2Var4.setTimeAlpha(q87Var.f);
                md2Var4.draw(canvas2);
                canvas2.restore();
            } else {
                f21 = f23;
            }
            i9++;
            f23 = f21;
        }
        float f29 = f23;
        if (cw1Var.e9 == null || cw1Var.b9 == null) {
            if (cw1Var.V8 != null) {
                cw1Var.W8.reset();
                float measuredWidth = qu1Var3.getMeasuredWidth() / cw1Var.T8.getWidth();
                cw1Var.W8.postScale(measuredWidth, measuredWidth);
                cw1Var.U8.setLocalMatrix(cw1Var.W8);
                cw1Var.V8.setAlpha((int) (cw1Var.d9 * 255.0f));
                if (cw1Var.V8.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, qu1Var3.getMeasuredWidth(), qu1Var3.getMeasuredHeight(), cw1Var.V8);
                }
            } else {
                cw1Var.X8.setAlpha((int) (cw1Var.Z8 * 255.0f * (cw1Var.b9 != null ? cw1Var.c9 : 1.0f)));
                if (cw1Var.X8.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, qu1Var3.getMeasuredWidth(), qu1Var3.getMeasuredHeight(), cw1Var.X8);
                }
            }
        }
        if (cw1Var.e9 != null && cw1Var.g9) {
            qu1Var3.invalidate();
        }
        View view4 = cw1Var.b9;
        if (view4 != null) {
            if (view4 == cw1Var.y1) {
                float f30 = cw1Var.c9;
                if (f30 < 1.0f) {
                    cw1Var.X8.setAlpha((int) ((1.0f - f30) * cw1Var.Z8 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, qu1Var3.getMeasuredWidth(), qu1Var3.getMeasuredHeight(), cw1Var.X8);
                } else {
                    canvas3 = canvas;
                }
                qu1Var = qu1Var3;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
                i3 = 1;
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (cw1Var.c9 < 1.0f) {
                    canvas3 = canvas;
                    i6 = 1;
                    canvas3.saveLayerAlpha(cw1Var.b9.getLeft(), cw1Var.b9.getTop(), cw1Var.b9.getRight(), cw1Var.b9.getBottom(), (int) (cw1Var.c9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                    i6 = 1;
                }
                canvas3.translate(cw1Var.b9.getLeft(), cw1Var.b9.getTop());
                View view5 = cw1Var.b9;
                aVar6 = ((e) cw1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(cw1Var.b9.getX() - cw1Var.b9.getLeft(), 0.0f);
                    float measuredWidth2 = cw1Var.b9.getMeasuredWidth() / f29;
                    float measuredHeight2 = cw1Var.b9.getMeasuredHeight() / f29;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, cw1Var.Y8);
                }
                cw1Var.b9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f31 = cw1Var.c9;
                if (f31 < 1.0f) {
                    cw1Var.X8.setAlpha((int) ((1.0f - f31) * cw1Var.Z8 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, qu1Var3.getMeasuredWidth(), qu1Var3.getMeasuredHeight(), cw1Var.X8);
                }
                qu1Var = qu1Var3;
                i3 = i6;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
            } else {
                canvas3 = canvas;
                float y = ((cw1Var.A0.getY() + cw1Var.R9) - cw1Var.T9) - pl.M(4.0f);
                View view6 = cw1Var.b9;
                p87 currentMessagesGroup = view6 instanceof md2 ? ((md2) view6).getCurrentMessagesGroup() : null;
                int childCount = cw1Var.A0.getChildCount();
                int i10 = 0;
                boolean z6 = false;
                while (true) {
                    arrayList = qu1Var3.v0;
                    float f32 = f22;
                    arrayList2 = qu1Var3.u0;
                    arrayList3 = qu1Var3.t0;
                    f4 = f2;
                    arrayList4 = qu1Var3.w0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = cw1Var.A0.getChildAt(i10);
                    if (childAt instanceof md2) {
                        md2Var = (md2) childAt;
                        p87Var = md2Var.getCurrentMessagesGroup();
                        m87Var = md2Var.getCurrentPosition();
                        fm1Var = null;
                    } else {
                        fm1Var = childAt instanceof fm1 ? (fm1) childAt : null;
                        p87Var = null;
                        md2Var = null;
                        m87Var = null;
                    }
                    float f33 = y;
                    if ((childAt == cw1Var.b9 || (currentMessagesGroup != null && currentMessagesGroup == p87Var)) && childAt.getAlpha() != f4) {
                        if (z6 || md2Var == null || currentMessagesGroup == null) {
                            p87Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            md2Var2 = md2Var;
                            arrayList6 = arrayList4;
                            pyVar = pyVar2;
                            z = true;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            o87 o87Var = currentMessagesGroup.m;
                            p87Var2 = currentMessagesGroup;
                            md2 md2Var5 = o87Var.m;
                            i4 = childCount;
                            if (md2Var5 != null) {
                                float U1 = md2Var5.U1(true);
                                float f34 = o87Var.a + U1 + o87Var.e;
                                float f35 = o87Var.b + o87Var.f;
                                float f36 = o87Var.c + U1 + o87Var.g;
                                float f37 = f35;
                                float f38 = o87Var.d + o87Var.h;
                                if (!o87Var.j) {
                                    f37 = o87Var.m.getTranslationY() + f37;
                                    f38 = o87Var.m.getTranslationY() + f38;
                                }
                                float M = f37 < (cw1Var.R9 - ((float) cw1Var.T9)) - ((float) pl.M(20.0f)) ? (cw1Var.R9 - cw1Var.T9) - pl.M(20.0f) : f37;
                                view = childAt;
                                float M2 = f38 > ((float) (pl.M(20.0f) + cw1Var.A0.getMeasuredHeight())) ? pl.M(20.0f) + cw1Var.A0.getMeasuredHeight() : f38;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        md2Var3 = md2Var;
                                        z3 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    u87 u87Var = (u87) arrayList8.get(i11);
                                    int i13 = i11;
                                    if (cw1Var.o6[u87.B0(u87Var.k) == cw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(u87Var.f1()) < 0) {
                                        md2Var3 = md2Var;
                                        z3 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - pyVar2.e()) - cw1Var.sd) - pl.M(9.0f);
                                gs1 gs1Var2 = cw1Var.X1;
                                float d = measuredHeight3 - (gs1Var2 != null ? gs1Var2.d() : f4);
                                gs1 gs1Var3 = cw1Var.X1;
                                canvas3.clipRect(f4, f33 + (gs1Var3 != null ? gs1Var3.e() : f4), getMeasuredWidth(), d);
                                canvas3.translate(f4, cw1Var.A0.getY());
                                boolean z7 = o87Var.k;
                                boolean z8 = o87Var.l;
                                arrayList6 = arrayList4;
                                pyVar = pyVar2;
                                md2Var2 = md2Var3;
                                z = true;
                                f6 = 1.0f;
                                o87Var.m.K0(canvas, (int) f34, (int) M, (int) f36, (int) M2, z7, z8, z3, 0);
                                canvas.restore();
                                z2 = true;
                                if (md2Var2 != null && md2Var2.getPhotoImage().F()) {
                                    invalidate();
                                }
                                float left = cw1Var.A0.getLeft();
                                float right = cw1Var.A0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - pyVar.e()) - cw1Var.sd) - cw1Var.t7(f7c.c)) - pl.M(f7);
                                gs1Var = cw1Var.X1;
                                if (gs1Var == null) {
                                    float max = Math.max(0.0f, gs1Var.e());
                                    f9 = Math.max(0.0f, cw1Var.X1.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                os1Var = cw1Var.a0;
                                if (os1Var != null && (ty1Var = os1Var.n0) != null) {
                                    f9 = Math.max(f9, !ty1Var.f ? 0.0f : Math.max(0.0f, ty1Var.getMeasuredHeight() - (ty1Var.c.getTranslationY() + ty1Var.e)));
                                }
                                float f39 = f33 + f8;
                                float f40 = measuredHeight4 - f9;
                                if (md2Var2 != null || !md2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + cw1Var.A0.getLeft());
                                    f39 = Math.max(f39, view.getY() + cw1Var.A0.getY());
                                    right = Math.min(right, view.getX() + cw1Var.A0.getLeft() + view.getMeasuredWidth());
                                    f40 = Math.min(f40, view.getY() + cw1Var.A0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f40;
                                f11 = f39;
                                float f41 = right;
                                float max2 = Math.max(left, cw1Var.n7());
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
                                    if (md2Var2 != null) {
                                        md2Var2.setInvalidatesParent(z);
                                        md2Var2.setScrimReaction(cw1Var.e9);
                                    } else if (fm1Var != null) {
                                        fm1Var.setInvalidatesParent(z);
                                        fm1Var.setScrimReaction(cw1Var.e9);
                                    }
                                    canvas4.clipRect(f14, f12, f15, f13);
                                    canvas4.translate(view.getX() + cw1Var.A0.getLeft(), view.getY() + cw1Var.A0.getY());
                                    if (md2Var2 != null && p87Var2 == null && md2Var2.L0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, md2Var2.getPaddingTop());
                                        md2Var2.M0(canvas4, z, false);
                                        canvas4.restore();
                                    }
                                    if (md2Var2 != null && p87Var2 == null) {
                                        md2Var2.b1(canvas4, cw1Var.d9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (md2Var2 != null && md2Var2.l2()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, md2Var2.getPaddingTop());
                                        md2Var2.i1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (fm1Var != null) {
                                        fm1Var.L(canvas4);
                                    }
                                    canvas4.restore();
                                    if (md2Var2 != null) {
                                        md2Var2.setInvalidatesParent(false);
                                        md2Var2.setScrimReaction(null);
                                    } else if (fm1Var != null) {
                                        fm1Var.setInvalidatesParent(false);
                                        fm1Var.setScrimReaction(null);
                                    }
                                } else {
                                    canvas4 = canvas;
                                    f12 = f11;
                                    f13 = f10;
                                    f14 = max2;
                                    f15 = f41;
                                    view2 = view;
                                }
                                m87Var2 = m87Var;
                                if (m87Var2 != null) {
                                    if (md2Var2 != null) {
                                    }
                                    num = cw1Var.e9;
                                    if (num == null && md2Var2 != null && p87Var2 == null) {
                                        if (cw1Var.V8 != null) {
                                            cw1Var.W8.reset();
                                            float measuredWidth3 = getMeasuredWidth() / cw1Var.T8.getWidth();
                                            cw1Var.W8.postScale(measuredWidth3, measuredWidth3);
                                            cw1Var.U8.setLocalMatrix(cw1Var.W8);
                                            cw1Var.V8.setAlpha((int) (cw1Var.d9 * 255.0f));
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), cw1Var.V8);
                                        } else {
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            cw1Var.X8.setAlpha((int) (cw1Var.Z8 * 255.0f * cw1Var.c9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), cw1Var.X8);
                                        }
                                        if (f11 < f10) {
                                            float f42 = (cw1Var.Z8 * cw1Var.c9) / f32;
                                            float alpha = view3.getAlpha() * cw1Var.c9;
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
                                            canvas5.translate(view3.getX() + cw1Var.A0.getLeft(), view3.getY() + cw1Var.A0.getY() + view3.getPaddingTop());
                                            md2Var2.u1(canvas5, cw1Var.e9, f42, cw1Var.a9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + cw1Var.A0.getLeft(), view3.getY() + cw1Var.A0.getY() + view3.getPaddingTop());
                                            md2Var2.v1(this, canvas5, cw1Var.f9, cw1Var.e9, f42);
                                            qu1Var2 = this;
                                            canvas.restore();
                                        } else {
                                            qu1Var2 = this;
                                        }
                                    } else {
                                        f16 = 0.0f;
                                        qu1Var2 = this;
                                        float f44 = f15;
                                        float f45 = f14;
                                        View view7 = view2;
                                        if (num != null && fm1Var != null) {
                                            stb stbVar2 = fm1Var.h1;
                                            ha9 ha9Var2 = fm1Var.F0;
                                            if (cw1Var.V8 == null) {
                                                cw1Var.W8.reset();
                                                float measuredWidth4 = qu1Var2.getMeasuredWidth() / cw1Var.T8.getWidth();
                                                cw1Var.W8.postScale(measuredWidth4, measuredWidth4);
                                                cw1Var.U8.setLocalMatrix(cw1Var.W8);
                                                cw1Var.V8.setAlpha((int) (cw1Var.d9 * 255.0f));
                                                fm1Var2 = fm1Var;
                                                ha9Var = ha9Var2;
                                                canvas.drawRect(0.0f, 0.0f, qu1Var2.getMeasuredWidth(), qu1Var2.getMeasuredHeight(), cw1Var.V8);
                                            } else {
                                                ha9Var = ha9Var2;
                                                fm1Var2 = fm1Var;
                                                cw1Var.X8.setAlpha((int) (cw1Var.Z8 * 255.0f * cw1Var.c9));
                                                canvas.drawRect(0.0f, 0.0f, qu1Var2.getMeasuredWidth(), qu1Var2.getMeasuredHeight(), cw1Var.X8);
                                            }
                                            if (f11 < f10) {
                                                float f46 = (cw1Var.Z8 * cw1Var.c9) / f32;
                                                float alpha2 = view7.getAlpha() * cw1Var.c9;
                                                if (alpha2 < f6) {
                                                    float f47 = f12;
                                                    float f48 = f13;
                                                    stbVar = stbVar2;
                                                    canvas.saveLayerAlpha(f45, f47, f44, f48, (int) (alpha2 * 255.0f), 31);
                                                    f18 = f48;
                                                    f17 = f47;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f17 = f12;
                                                    stbVar = stbVar2;
                                                    f18 = f13;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f45, f17, f44, f18);
                                                canvas3.translate(view7.getX() + cw1Var.A0.getLeft(), view7.getY() + cw1Var.A0.getY() + view7.getPaddingTop());
                                                Integer num2 = cw1Var.e9;
                                                boolean z9 = cw1Var.a9;
                                                ha9Var.getClass();
                                                if (stbVar != null) {
                                                    fm1Var3 = fm1Var2;
                                                    stbVar.c(fm1Var3.v0, fm1Var3.u0 + pl.M(4.0f), fm1Var2.getMeasuredWidth(), fm1Var3.w0);
                                                } else {
                                                    fm1Var3 = fm1Var2;
                                                    wtb.q(fm1Var3.v0, fm1Var3.u0 + pl.M(4.0f), fm1Var3.getMeasuredWidth(), fm1Var3.w0);
                                                }
                                                ha9 ha9Var3 = ha9Var;
                                                ha9Var3.A = f46;
                                                ha9Var3.B = z9;
                                                ha9Var3.d(canvas3, fm1Var3.x2.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + cw1Var.A0.getLeft(), view7.getY() + cw1Var.A0.getY() + view7.getPaddingTop());
                                                int i15 = cw1Var.f9;
                                                Integer num3 = cw1Var.e9;
                                                ha9Var3.getClass();
                                                if (stbVar != null) {
                                                    stbVar.c(fm1Var3.v0, fm1Var3.u0 + pl.M(4.0f), fm1Var3.getMeasuredWidth(), fm1Var3.w0);
                                                } else {
                                                    wtb.q(fm1Var3.v0, fm1Var3.u0 + pl.M(4.0f), fm1Var3.getMeasuredWidth(), fm1Var3.w0);
                                                }
                                                ha9Var3.A = f46;
                                                ha9Var3.f(qu1Var2, canvas3, i15, num3);
                                                canvas3.restore();
                                                z6 = z2;
                                            }
                                        }
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                } else if (!m87Var2.h) {
                                    if (m87Var2.a == 0) {
                                    }
                                    if (m87Var2 != null || (m87Var2.l & md2Var2.F()) != 0) {
                                        arrayList5.add(md2Var2);
                                    }
                                    if (m87Var2 != null) {
                                        int i16 = m87Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = cw1Var.e9;
                                        if (num == null) {
                                        }
                                        f16 = 0.0f;
                                        qu1Var2 = this;
                                        float f442 = f15;
                                        float f452 = f14;
                                        View view72 = view2;
                                        if (num != null) {
                                            stb stbVar22 = fm1Var.h1;
                                            ha9 ha9Var22 = fm1Var.F0;
                                            if (cw1Var.V8 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                        }
                                        canvas3 = canvas;
                                        z6 = z2;
                                    }
                                    arrayList6.add(md2Var2);
                                    num = cw1Var.e9;
                                    if (num == null) {
                                    }
                                    f16 = 0.0f;
                                    qu1Var2 = this;
                                    float f4422 = f15;
                                    float f4522 = f14;
                                    View view722 = view2;
                                    if (num != null) {
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                }
                                if (m87Var2 != null || m87Var2.h) {
                                    arrayList3.add(md2Var2);
                                }
                                if (m87Var2 != null || (m87Var2.a == 0 && m87Var2.c == 0 && md2Var2.k2())) {
                                    arrayList2.add(md2Var2);
                                }
                                if (m87Var2 != null) {
                                }
                                arrayList5.add(md2Var2);
                                if (m87Var2 != null) {
                                }
                                arrayList6.add(md2Var2);
                                num = cw1Var.e9;
                                if (num == null) {
                                }
                                f16 = 0.0f;
                                qu1Var2 = this;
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
                                md2Var2 = md2Var;
                                arrayList6 = arrayList4;
                                pyVar = pyVar2;
                                z = true;
                                f6 = 1.0f;
                            }
                        }
                        z2 = z6;
                        if (md2Var2 != null) {
                            invalidate();
                        }
                        float left2 = cw1Var.A0.getLeft();
                        float right2 = cw1Var.A0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - pyVar.e()) - cw1Var.sd) - cw1Var.t7(f7c.c)) - pl.M(f7);
                        gs1Var = cw1Var.X1;
                        if (gs1Var == null) {
                        }
                        os1Var = cw1Var.a0;
                        if (os1Var != null) {
                            f9 = Math.max(f9, !ty1Var.f ? 0.0f : Math.max(0.0f, ty1Var.getMeasuredHeight() - (ty1Var.c.getTranslationY() + ty1Var.e)));
                        }
                        float f392 = f33 + f8;
                        float f402 = measuredHeight42 - f9;
                        if (md2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + cw1Var.A0.getLeft());
                        f392 = Math.max(f392, view.getY() + cw1Var.A0.getY());
                        right2 = Math.min(right2, view.getX() + cw1Var.A0.getLeft() + view.getMeasuredWidth());
                        f402 = Math.min(f402, view.getY() + cw1Var.A0.getY() + view.getMeasuredHeight());
                        f10 = f402;
                        f11 = f392;
                        float f412 = right2;
                        float max22 = Math.max(left2, cw1Var.n7());
                        if (f11 >= f10) {
                        }
                        m87Var2 = m87Var;
                        if (m87Var2 != null) {
                        }
                        if (m87Var2 != null) {
                        }
                        arrayList3.add(md2Var2);
                        if (m87Var2 != null) {
                        }
                        arrayList2.add(md2Var2);
                        if (m87Var2 != null) {
                        }
                        arrayList5.add(md2Var2);
                        if (m87Var2 != null) {
                        }
                        arrayList6.add(md2Var2);
                        num = cw1Var.e9;
                        if (num == null) {
                        }
                        f16 = 0.0f;
                        qu1Var2 = this;
                        float f442222 = f15;
                        float f452222 = f14;
                        View view72222 = view2;
                        if (num != null) {
                        }
                        canvas3 = canvas;
                        z6 = z2;
                    } else {
                        f6 = 1.0f;
                        qu1Var2 = this;
                        p87Var2 = currentMessagesGroup;
                        i4 = childCount;
                        i5 = i10;
                        pyVar = pyVar2;
                        f16 = f4;
                    }
                    i10 = i5 + 1;
                    qu1Var3 = qu1Var2;
                    f22 = f32;
                    pyVar2 = pyVar;
                    f = f6;
                    f2 = f16;
                    y = f33;
                    currentMessagesGroup = p87Var2;
                    childCount = i4;
                }
                float f49 = y;
                qu1Var = qu1Var3;
                p87 p87Var3 = currentMessagesGroup;
                f5 = f;
                f3 = f4;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i17 = 0; i17 < size3; i17++) {
                        qu1Var.a0(canvas3, f49, (md2) arrayList3.get(i17), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i18 = i2; i18 < size4; i18++) {
                        qu1Var.a0(canvas3, f49, (md2) arrayList2.get(i18), 1);
                    }
                    i3 = 1;
                    arrayList2.clear();
                } else {
                    i3 = 1;
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i19 = i2; i19 < size5; i19++) {
                        md2 md2Var6 = (md2) arrayList.get(i19);
                        if (md2Var6.getCurrentPosition() != null || md2Var6.getTransitionParams().x0) {
                            qu1Var.a0(canvas3, f49, md2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i20 = i2; i20 < size6; i20++) {
                        md2 md2Var7 = (md2) arrayList4.get(i20);
                        if (md2Var7.getCurrentPosition() != null || md2Var7.getTransitionParams().x0) {
                            qu1Var.a0(canvas3, f49, md2Var7, 3);
                        }
                    }
                }
                if (cw1Var.e9 != null && p87Var3 != null) {
                    if (cw1Var.V8 != null) {
                        cw1Var.W8.reset();
                        float measuredWidth5 = qu1Var.getMeasuredWidth() / cw1Var.T8.getWidth();
                        cw1Var.W8.postScale(measuredWidth5, measuredWidth5);
                        cw1Var.U8.setLocalMatrix(cw1Var.W8);
                        cw1Var.V8.setAlpha((int) (cw1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, qu1Var.getMeasuredWidth(), qu1Var.getMeasuredHeight(), cw1Var.V8);
                        canvas3 = canvas;
                    } else {
                        cw1Var.X8.setAlpha((int) (cw1Var.Z8 * 255.0f * cw1Var.c9));
                        canvas.drawRect(0.0f, 0.0f, qu1Var.getMeasuredWidth(), qu1Var.getMeasuredHeight(), cw1Var.X8);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i21 = i2; i21 < size7; i21++) {
                        md2 md2Var8 = (md2) arrayList4.get(i21);
                        if (md2Var8.getCurrentPosition() != null || md2Var8.getTransitionParams().x0) {
                            qu1Var.a0(canvas3, f49, md2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
            }
            if (cw1Var.e9 == null) {
                float f50 = cw1Var.c9;
                if (f50 < f5) {
                    if (cw1Var.V8 != null) {
                        cw1Var.W8.reset();
                        float measuredWidth6 = qu1Var.getMeasuredWidth() / cw1Var.T8.getWidth();
                        cw1Var.W8.postScale(measuredWidth6, measuredWidth6);
                        cw1Var.U8.setLocalMatrix(cw1Var.W8);
                        cw1Var.V8.setAlpha((int) (cw1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, qu1Var.getMeasuredWidth(), qu1Var.getMeasuredHeight(), cw1Var.V8);
                        canvas3 = canvas;
                    } else {
                        cw1Var.X8.setAlpha((int) ((f5 - f50) * cw1Var.Z8 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, qu1Var.getMeasuredWidth(), qu1Var.getMeasuredHeight(), cw1Var.X8);
                        canvas3 = canvas;
                    }
                }
            }
        } else {
            canvas3 = canvas;
            qu1Var = qu1Var3;
            f3 = 0.0f;
            i2 = 0;
            i3 = 1;
        }
        if (cw1Var.b9 != null || cw1Var.la.a.size() > 0) {
            gs1 gs1Var4 = cw1Var.X1;
            if (gs1Var4 == null || gs1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, cw1Var.y1, SystemClock.uptimeMillis());
            }
            fs1 fs1Var = cw1Var.m3;
            if (fs1Var != null && fs1Var.getTag() != null) {
                super.drawChild(canvas3, cw1Var.m3, SystemClock.uptimeMillis());
            }
            es1 es1Var = cw1Var.n3;
            if (es1Var != null && es1Var.getTag() != null) {
                super.drawChild(canvas3, cw1Var.n3, SystemClock.uptimeMillis());
            }
            mm4 mm4Var = cw1Var.L9;
            if (mm4Var != null) {
                super.drawChild(canvas3, mm4Var, SystemClock.uptimeMillis());
            }
            t69 t69Var = cw1Var.wa;
            if (t69Var != null) {
                super.drawChild(canvas3, t69Var, SystemClock.uptimeMillis());
            }
            gk5 gk5Var3 = cw1Var.t2;
            if (gk5Var3 != null) {
                super.drawChild(canvas3, gk5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = cw1Var.N3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, cw1Var.N3, SystemClock.uptimeMillis());
            }
            nt1 nt1Var = cw1Var.O3;
            if (nt1Var != null && nt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, cw1Var.O3, SystemClock.uptimeMillis());
            }
            gk5 gk5Var4 = cw1Var.M1;
            if (gk5Var4 != null && gk5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, cw1Var.M1, SystemClock.uptimeMillis());
            }
            au1 au1Var = cw1Var.Q1;
            if (au1Var != null && au1Var.getVisibility() == 0) {
                super.drawChild(canvas3, cw1Var.Q1, SystemClock.uptimeMillis());
            }
            gk5 gk5Var5 = cw1Var.O1;
            if (gk5Var5 != null && gk5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, cw1Var.O1, SystemClock.uptimeMillis());
            }
            os1 os1Var2 = cw1Var.a0;
            if (os1Var2 != null && os1Var2.M != null) {
                canvas3.save();
                canvas3.translate(cw1Var.a0.M.getX() + cw1Var.a0.getX(), cw1Var.a0.M.getY() + cw1Var.a0.getY());
                cw1Var.a0.M.draw(canvas3);
                canvas3.restore();
            }
        }
        if (cw1Var.Oa > 0 && qu1Var.f < pl.M(20.0f)) {
            int themedColor = cw1Var.getThemedColor(wtb.d6);
            Paint paint = qu1Var.x0;
            if (paint == null) {
                paint = new Paint();
                qu1Var.x0 = paint;
            }
            if (qu1Var.y0 != themedColor) {
                qu1Var.y0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, qu1Var.getMeasuredHeight() - cw1Var.Oa, qu1Var.getMeasuredWidth(), qu1Var.getMeasuredHeight(), qu1Var.x0);
            canvas3 = canvas6;
        }
        re2 re2Var = cw1Var.oa;
        if (re2Var != null) {
            if (((re2Var.T <= f3 || re2Var.S) ? i2 : i3) != 0) {
                int inputBubbleTop = (int) cw1Var.U.getInputBubbleTop();
                int inputBubbleBottom = (int) cw1Var.U.getInputBubbleBottom();
                cw1 cw1Var2 = cw1Var.sa;
                int i22 = inputBubbleTop - ((int) ((cw1Var2 == null ? f3 : cw1Var2.na) * cw1Var.ta));
                re2 re2Var2 = cw1Var.oa;
                qu1Var.getMeasuredWidth();
                re2Var2.b(canvas3, i22, inputBubbleBottom);
            }
        }
        if (cw1Var.sa != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, qu1Var.getMeasuredWidth(), qu1Var.getMeasuredHeight(), (int) (cw1Var.ta * 255.0f), 31);
            canvas3 = canvas;
            cw1Var.sa.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        cw1Var.Wa.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (cw1Var.Ja) {
            canvas3.save();
            aVar = ((e) cw1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) cw1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) cw1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) cw1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (cw1Var.Ka * 255.0f), 31);
            aVar5 = ((e) cw1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        cw1 cw1Var = this.H0;
        if (cw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            cw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        mt1 mt1Var;
        cw1 cw1Var = this.H0;
        u02 u02Var = cw1Var.c4;
        if (u02Var != null) {
            u02Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (mt1Var = cw1Var.eb) == null || !mt1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        mt1Var.a(true);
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
        xs1 xs1Var;
        so5 so5Var;
        so5 so5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        cw1 cw1Var = this.H0;
        u02 u02Var = cw1Var.c4;
        if (u02Var != null) {
            u02Var.f();
        }
        if (pl.E || cw1Var.isInBubbleMode()) {
            s44 emojiView = cw1Var.a0.getEmojiView();
            os1 os1Var = cw1Var.a0;
            y = emojiView != null ? os1Var.getEmojiView().getY() : os1Var.getY();
        } else {
            y = cw1Var.a0.getY();
        }
        View view = cw1Var.b9;
        if (view != null) {
            aVar = ((e) cw1Var).actionBar;
        }
        os1 os1Var2 = cw1Var.a0;
        if (os1Var2 == null || !os1Var2.o4 || motionEvent.getY() >= y) {
            cw1Var.I9 = motionEvent.getY();
            ksb m = cw1Var.w9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!cw1Var.w9.w() || !cw1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                js1 js1Var = cw1Var.F1;
                if (js1Var != null) {
                    if (cw1Var.J3 != null) {
                        z = js1Var.A(motionEvent);
                        if (cw1Var.F1.I) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !cw1Var.w9.w() || (motionEvent.getY() >= cw1Var.A0.getTop() && motionEvent.getY() <= cw1Var.A0.getBottom())) {
                            xs1Var = cw1Var.Va;
                            if (!xs1Var.n) {
                                return xs1Var.h(motionEvent);
                            }
                            qk4 qk4Var = qk4.f;
                            if (qk4Var == null || !qk4Var.a) {
                                if (cw1Var.isInPreviewMode() && cw1Var.ia) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (cw1Var.y1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                p17 p17Var = cw1Var.y1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (p17Var != null) {
                                                    ((fw1) p17Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = pl.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], pl.M(56.0f) + i4, pl.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        sr1 sr1Var = cw1Var.p1;
                                        if (sr1Var != null) {
                                            sr1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = pl.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], cw1Var.p1.getMeasuredWidth() + i5, cw1Var.p1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.C0 = motionEvent.getX();
                                                    this.D0 = motionEvent.getY();
                                                    this.E0 = SystemClock.elapsedRealtime();
                                                    this.F0 = z3;
                                                    sr1 sr1Var2 = cw1Var.p1;
                                                    if (sr1Var2 != null) {
                                                        sr1Var2.i0.c(z3);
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
                                        sr1 sr1Var3 = cw1Var.p1;
                                        if (sr1Var3 != null) {
                                            sr1Var3.i0.c(false);
                                        }
                                        if (this.F0 || (xze.a(this.C0, this.D0, motionEvent.getX(), motionEvent.getY()) < pl.M(6.0f) && SystemClock.elapsedRealtime() - this.E0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.F0) {
                                                so5Var2 = ((e) cw1Var).parentLayout;
                                                cw1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) so5Var2).S(ProfileActivity.Q2(cw1Var.l6));
                                            } else {
                                                so5Var = ((e) cw1Var).parentLayout;
                                                ((ActionBarLayout) so5Var).p();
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
                                rc0 rc0Var = (rc0) qk4.t().d;
                                if (rc0Var != null) {
                                    rc0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (cw1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = js1Var.e;
                        if (js1Var.I) {
                            js1Var.J = true;
                            js1Var.I = false;
                            js1Var.E(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                js1Var.E(view2, js1Var.E ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            js1Var.d = 0;
                            js1Var.c = 1.0f;
                            moc mocVar = js1Var.N;
                            if (mocVar != null) {
                                mocVar.f(1.0f, 0, js1Var.b);
                            }
                            js1Var.w(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                xs1Var = cw1Var.Va;
                if (!xs1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cw1 cw1Var = this.H0;
        l6c l6cVar = cw1Var.n0;
        float progress = (view == l6cVar || (view != null && (view == this.M || view == this.N)) || view == cw1Var.Z || (view instanceof kra) || l6cVar == null) ? 0.0f : l6cVar.getProgress() * cw1Var.n0.getContentWidth();
        if (progress <= 0.0f) {
            return b0(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean b0 = b0(canvas, view, j);
        canvas.restore();
        return b0;
    }

    @Override // psa
    public float getBottomOffset() {
        return this.H0.A0.getBottom();
    }

    public cw1 getChatActivity() {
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

    @Override // psa
    public int getKeyboardHeight() {
        if (this.H0.ob) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // psa
    public float getListTranslationY() {
        return this.H0.A0.getTranslationY();
    }

    @Override // psa
    public Drawable getNewDrawable() {
        cw1 cw1Var = this.H0;
        if (cw1Var.T7()) {
            return getCompactBackground();
        }
        Drawable l = cw1Var.Da.l();
        return l != null ? l : super.getNewDrawable();
    }

    @Override // psa
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.H0.Da.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // psa
    public int getScrollOffset() {
        return this.H0.A0.computeVerticalScrollOffset();
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        so5 so5Var;
        so5 so5Var2;
        so5 so5Var3;
        xr1 xr1Var;
        super.onAttachedToWindow();
        cw1 cw1Var = this.H0;
        if (cw1Var.ob) {
            this.I.b = cw1Var.m1;
        } else {
            so5Var = ((e) cw1Var).parentLayout;
            if (so5Var != null) {
                so5Var2 = ((e) cw1Var).parentLayout;
                if (((ActionBarLayout) so5Var2).b) {
                    hb hbVar = this.I;
                    so5Var3 = ((e) cw1Var).parentLayout;
                    hbVar.b = (FrameLayout) so5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.I.c();
        cw1Var.a0.setAdjustPanLayoutHelper(this.I);
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null && ((u87Var.h4() || u87.L4(u87Var.k)) && u87Var.T == 0 && u87.B0(u87Var.k) == cw1Var.l6)) {
            MediaController.z().s0(cw1Var.e6(false), cw1Var.M8, cw1Var.K8, true);
        }
        re2 re2Var = cw1Var.oa;
        if (re2Var != null) {
            re2Var.G.I();
            em emVar = re2Var.l0;
            if (emVar != null && (xr1Var = re2Var.b0) != null) {
                emVar.b(xr1Var);
            }
            es7.f(re2Var.f0).b(re2Var, 2);
        }
        cw1Var.Wa.i();
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        xr1 xr1Var;
        super.onDetachedFromWindow();
        this.I.d();
        cw1 cw1Var = this.H0;
        re2 re2Var = cw1Var.oa;
        if (re2Var != null) {
            es7.f(re2Var.f0).n(re2Var, 2);
            re2Var.G.K();
            em emVar = re2Var.l0;
            if (emVar != null && (xr1Var = re2Var.b0) != null) {
                emVar.o(xr1Var);
            }
            re2Var.R = 0.0f;
            re2Var.Q = 0L;
            cw1Var.oa = null;
        }
        cw1Var.Wa.j();
        pl.e3(new sc((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        cw1 cw1Var;
        z81 z81Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (z81Var = (cw1Var = this.H0).N2) == null || !z81Var.a() || cw1Var.N2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Fd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        cw1 cw1Var = this.H0;
        py pyVar = cw1Var.w;
        int i12 = (measuredWidth - cw1Var.Gb) - cw1Var.Hb;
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
                int i15 = i14 & es7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    g = op8.g(i12, measuredWidth2, 2, cw1Var.Gb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = cw1Var.Gb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) cw1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) cw1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) cw1Var).actionBar;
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
                            if (childAt != cw1Var.la && childAt != cw1Var.wa && childAt != cw1Var.U && !(childAt instanceof hk5) && childAt != cw1Var.n0) {
                                if (childAt instanceof ksb) {
                                    i10 = cw1Var.Za;
                                } else if (childAt == cw1Var.f1) {
                                    aVar3 = ((e) cw1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) cw1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (cw1Var.a0.U0(childAt)) {
                                    if (!pl.E) {
                                        z2 = ((e) cw1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = cw1Var.a0.getBottom();
                                        }
                                    }
                                    i9 = cw1Var.a0.getTop() - childAt.getMeasuredHeight();
                                    M = pl.M(1.0f);
                                    i9 += M;
                                } else {
                                    os1 os1Var = cw1Var.a0;
                                    if (os1Var != null && (childAt == os1Var.D2 || childAt == os1Var.C2)) {
                                        i9 = op8.B(7.0f, pyVar.e(), i9);
                                        i6 -= pl.M(3.0f);
                                    } else if (childAt == cw1Var.L2) {
                                        i9 = op8.B(7.0f, pyVar.e(), i9);
                                    } else if (os1Var != null && childAt == os1Var.f1) {
                                        i9 = op8.B(9.0f, pyVar.e(), i9);
                                    } else if (childAt == cw1Var.A0 || childAt == cw1Var.y0 || childAt == cw1Var.m3 || childAt == cw1Var.n3 || childAt == cw1Var.o3) {
                                        i10 = cw1Var.Za;
                                    } else if (childAt != cw1Var.R) {
                                        aVar = ((e) cw1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (cw1Var.isInPreviewMode()) {
                                                M = pl.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == cw1Var.K8) {
                                            aVar2 = ((e) cw1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != cw1Var.q3 && childAt != cw1Var.r3 && childAt != cw1Var.x0) {
                                            if (childAt instanceof w97) {
                                                i9 = pl.m;
                                            } else if (childAt != cw1Var.V) {
                                                if (childAt != cw1Var.c4) {
                                                }
                                            }
                                        }
                                    } else if (os1Var.Z0()) {
                                        i9 -= pl.M(48.0f);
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
                    g = (measuredWidth - cw1Var.Hb) - measuredWidth2;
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
        es1 es1Var = cw1Var.n3;
        if (es1Var != null) {
            es1Var.setBackgroundHeight(getMeasuredHeight());
        }
        cw1Var.N7();
        cw1Var.P7();
        cw1Var.vd(false, false);
        S();
        cw1Var.F5();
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
        u31 u31Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        sr1 sr1Var;
        r7 r7Var;
        a aVar7;
        r7 r7Var2;
        q6 q6Var;
        a aVar8;
        r7 r7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        cw1 cw1Var = this.H0;
        py pyVar = cw1Var.w;
        int i7 = (size - cw1Var.Gb) - cw1Var.Hb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        x25 x25Var = cw1Var.N.a;
        if (x25Var instanceof y25) {
            ((y25) x25Var).b(i7, size2);
        }
        int i8 = 0;
        if (this.s0 != i7) {
            cw1Var.T4 = false;
            this.s0 = makeMeasureSpec;
            z4 = ((e) cw1Var).inPreviewMode;
            if (z4 || (user = cw1Var.f) == null || !user.self) {
                cw1Var.ja = false;
            } else {
                ura titleTextView = cw1Var.p1.getTitleTextView();
                if (i7 - pl.M(152.0f) > pl.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !cw1Var.ka;
                    cw1Var.ja = z5;
                    if (!z5 || cw1Var.ka || mhc.x(cw1Var.f)) {
                        sr1Var = cw1Var.p1;
                        if (sr1Var != null && sr1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) cw1Var.p1.getLayoutParams()).rightMargin = pl.M(cw1Var.g4 != 3 && ((r7Var = cw1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        sr1 sr1Var2 = cw1Var.p1;
                        if (sr1Var2 != null && sr1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) cw1Var.p1.getLayoutParams()).rightMargin = pl.M(52.0f);
                        }
                    }
                    if (cw1Var.ja) {
                        r7 r7Var4 = cw1Var.j0;
                        if (r7Var4 != null) {
                            r7Var4.S(40);
                        }
                        r7 r7Var5 = cw1Var.p0;
                        if (r7Var5 != null) {
                            r7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) cw1Var).actionBar;
                        if (!aVar8.o0 && (r7Var3 = cw1Var.p0) != null) {
                            r7Var3.setVisibility(0);
                        }
                        r7 r7Var6 = cw1Var.j0;
                        if (r7Var6 != null) {
                            r7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) cw1Var).actionBar;
                    if (!aVar7.o0 && (q6Var = cw1Var.q0) != null) {
                        q6Var.e((cw1Var.ka || cw1Var.ja) ? 8 : 0);
                    }
                    r7Var2 = cw1Var.j0;
                    if (r7Var2 != null) {
                        TLRPC.UserFull userFull = cw1Var.t8;
                        if (cw1Var.ka) {
                            r7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            r7Var2.S(32);
                        }
                    }
                    cw1Var.T4 = false;
                } else {
                    cw1Var.ja = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            sr1Var = cw1Var.p1;
            if (sr1Var != null) {
                ((ViewGroup.MarginLayoutParams) cw1Var.p1.getLayoutParams()).rightMargin = pl.M(cw1Var.g4 != 3 && ((r7Var = cw1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (cw1Var.ja) {
            }
            aVar7 = ((e) cw1Var).actionBar;
            if (!aVar7.o0) {
                q6Var.e((cw1Var.ka || cw1Var.ja) ? 8 : 0);
            }
            r7Var2 = cw1Var.j0;
            if (r7Var2 != null) {
            }
            cw1Var.T4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) cw1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) cw1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) cw1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + cw1Var.Na >= pl.M(20.0f);
        if (this.r0 != size2) {
            R();
        }
        int keyboardHeight = getKeyboardHeight();
        if (cw1Var.Oa > 0 && keyboardHeight <= pl.M(20.0f)) {
            i3 = cw1Var.Oa;
            cw1Var.Na = i3;
        } else if (keyboardHeight <= pl.M(20.0f)) {
            i3 = cw1Var.a0.T0() ? cw1Var.a0.getEmojiPadding() : 0;
            cw1Var.Na = i3;
        } else {
            cw1Var.Na = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + cw1Var.Na >= pl.M(20.0f);
        if (MediaController.z().v0 != null && MediaController.z().v0.h4() && z6 != z7) {
            for (int i9 = 0; i9 < cw1Var.A0.getChildCount(); i9++) {
                View childAt = cw1Var.A0.getChildAt(i9);
                if (childAt instanceof md2) {
                    u87 messageObject = ((md2) childAt).getMessageObject();
                    if (messageObject.h4() && MediaController.z().H(messageObject)) {
                        cw1Var.A0.getClass();
                        int S = RecyclerView.S(childAt);
                        if (S >= 0) {
                            cw1Var.C0.h1(S, (int) (((((cw1Var.A0.getMeasuredHeight() - cw1Var.R9) - cw1Var.ab) + ((this.f + cw1Var.Na) - r1)) - (z7 ? pl.u : pl.d3(cw1Var.e8(), cw1Var.T7()))) / 2.0f), false);
                            cw1Var.D0.g(S);
                            this.I.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(cw1Var.a0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) cw1Var).inPreviewMode;
                            if (!z || cw1Var.ob) {
                                this.q0 = 0;
                            } else {
                                this.q0 = cw1Var.a0.getMeasuredHeight();
                            }
                            cw1Var.Za = 0;
                            cw1Var.ab = 0;
                            if (mka.f() && !cw1Var.ob && cw1Var.H != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = cw1Var.I;
                                cw1Var.Za = i11;
                                cw1Var.ab = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != cw1Var.a0) {
                                    aVar4 = ((e) cw1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (c0(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == cw1Var.A0 || childAt2 == cw1Var.y0 || (childAt2 instanceof ksb)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(pl.M(10.0f), cw1Var.Za + size2 + cw1Var.ab), TLObject.FLAG_30));
                                        } else if (childAt2 == cw1Var.R) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = pl.M(10.0f);
                                            int i13 = i10 - this.q0;
                                            z3 = ((e) cw1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, pl.M((cw1Var.a0.Z0() ? 48 : i8) + 2) + (i13 - (z3 ? pl.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == cw1Var.q3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            cw1Var.q3.setInternalPadding(pl.M(12.0f) + pyVar.e() + ((int) cw1Var.td));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == cw1Var.r3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - pyVar.e()) - ((int) cw1Var.td)) - pl.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == cw1Var.f1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (cw1Var.a0.U0(childAt2)) {
                                            mz1 mz1Var = cw1Var.a0.w2;
                                            if (childAt2 == mz1Var && mz1Var != null) {
                                                i12 = mz1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) cw1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.q0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, pl.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (pl.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.q0) + measuredHeight) - pl.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, pl.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            gs1 gs1Var = cw1Var.X1;
                                            if (childAt2 == gs1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gs1Var.getLayoutParams();
                                                q57 adapter = cw1Var.X1.getAdapter();
                                                if (adapter.x0 == null || adapter.i0) {
                                                    cw1Var.X1.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    cw1Var.X1.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == cw1Var.w9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + cw1Var.Za;
                                                if (keyboardHeight <= pl.M(20.0f) || getLayoutParams().height >= 0 || cw1Var.ob) {
                                                    ru1 ru1Var = cw1Var.w9;
                                                    ru1Var.d0 = 0;
                                                    ru1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    ru1 ru1Var2 = cw1Var.w9;
                                                    ru1Var2.d0 = keyboardHeight;
                                                    ru1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof w97) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - pl.m) - pl.n, TLObject.FLAG_30));
                                            } else if (childAt2 == cw1Var.g2) {
                                                aVar5 = ((e) cw1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) cw1Var).actionBar;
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
                            if (cw1Var.S4) {
                                cw1Var.T4 = true;
                                cw1Var.N7();
                                cw1Var.P7();
                                cw1Var.S4 = false;
                                xr1 xr1Var = cw1Var.A0;
                                xr1Var.measure(View.MeasureSpec.makeMeasureSpec(xr1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cw1Var.A0.getMeasuredHeight(), TLObject.FLAG_30));
                                cw1Var.T4 = false;
                            }
                            i5 = cw1Var.N4;
                            if (i5 != -1) {
                                pl.e3(new he((Object) this, i5, (byte) 20));
                                cw1Var.N4 = -1;
                            }
                            u31Var = u31.x;
                            if (u31Var != null && cw1Var.Wc != null) {
                                u31Var.l();
                            }
                            cw1Var.e5();
                            this.r0 = size2;
                        }
                    }
                }
            }
        }
        gy1 gy1Var = cw1Var.a0.M4;
        pl.r(gy1Var);
        gy1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(cw1Var.a0, makeMeasureSpec, 0, i2, 0);
        z = ((e) cw1Var).inPreviewMode;
        if (z) {
        }
        this.q0 = 0;
        cw1Var.Za = 0;
        cw1Var.ab = 0;
        if (mka.f()) {
            int i112 = cw1Var.I;
            cw1Var.Za = i112;
            cw1Var.ab = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (cw1Var.S4) {
        }
        i5 = cw1Var.N4;
        if (i5 != -1) {
        }
        u31Var = u31.x;
        if (u31Var != null) {
            u31Var.l();
        }
        cw1Var.e5();
        this.r0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        cw1 cw1Var = this.H0;
        sl0.d(cw1Var.R8, cw1Var.fragmentView);
        cw1Var.S8.d();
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
        cw1 cw1Var = this.H0;
        cw1Var.U9 = i2;
        cw1Var.N7();
        cw1Var.P7();
    }

    @Override // psa
    public final void L() {
    }

    @Override // psa
    public final void X() {
    }

    @Override // psa
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
