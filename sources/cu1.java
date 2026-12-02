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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class cu1 extends wra {
    public long A0;
    public boolean B0;
    public ColorDrawable C0;
    public final /* synthetic */ ov1 D0;
    public int m0;
    public int n0;
    public int o0;
    public final ArrayList p0;
    public final ArrayList q0;
    public final ArrayList r0;
    public final ArrayList s0;
    public Paint t0;
    public int u0;
    public final au1 v0;
    public final au1 w0;
    public final RectF x0;
    public float y0;
    public float z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [au1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [au1] */
    public cu1(ov1 ov1Var, Context context, wn5 wn5Var) {
        super(context, wn5Var);
        this.D0 = ov1Var;
        final byte b = 0;
        this.m0 = 0;
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.v0 = new yl5(this) { // from class: au1
            public final /* synthetic */ cu1 b;

            {
                this.b = this;
            }

            @Override // yl5
            public final void a(ujb ujbVar, RectF rectF) {
                byte b2 = b;
                ujbVar.b = true;
            }

            @Override // yl5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        ov1 ov1Var2 = this.b.D0;
                        if (ov1Var2.A0.d1() && ov1Var2.A0.getOverScrollMode() != 2) {
                            ov1Var2.A0.e(canvas, rectF);
                            break;
                        } else {
                            ov1Var2.A0.F1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = ov1Var2.A0.getChildCount();
                                jr1 jr1Var = ov1Var2.A0;
                                if (i >= childCount) {
                                    jr1Var.G1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = jr1Var.getChildAt(i);
                                    if (!ov1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof yc2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            yc2 yc2Var = (yc2) childAt;
                                            if (yc2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, yc2Var.W);
                                                yc2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            ov1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (yc2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(yc2Var.getX(), yc2Var.getY());
                                                yc2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof rl1;
                                            jr1 jr1Var2 = ov1Var2.A0;
                                            if (z) {
                                                jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((rl1) childAt).I(canvas);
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
                        cu1 cu1Var = this.b;
                        ov1 ov1Var3 = cu1Var.D0;
                        RectF rectF2 = cu1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, cu1Var.getWidth(), cu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = ov1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, etb.l0(etb.p1(f * 0.85f, ov1Var3.getThemedColor(etb.d6))));
                            }
                            fl0.b(cu1Var.v0, canvas, rectF, ov1Var3.A0, cu1Var, i2);
                            eu euVar = ov1Var3.a4;
                            if (euVar != null) {
                                fl0.b(euVar, canvas, rectF, euVar, cu1Var, i3);
                            }
                            vr1 vr1Var = ov1Var3.F1;
                            if (vr1Var != null && vr1Var.getVisibility() == 0) {
                                int childCount2 = ov1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = ov1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof wv1) && childAt2.getVisibility() == 0) {
                                        cu1 cu1Var2 = ((wv1) childAt2).a.m1;
                                        fl0.a(cu1Var2.w0, canvas, rectF, cu1Var2, cu1Var);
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
        this.w0 = new yl5(this) { // from class: au1
            public final /* synthetic */ cu1 b;

            {
                this.b = this;
            }

            @Override // yl5
            public final void a(ujb ujbVar, RectF rectF) {
                byte b22 = b2;
                ujbVar.b = true;
            }

            @Override // yl5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        ov1 ov1Var2 = this.b.D0;
                        if (ov1Var2.A0.d1() && ov1Var2.A0.getOverScrollMode() != 2) {
                            ov1Var2.A0.e(canvas, rectF);
                            break;
                        } else {
                            ov1Var2.A0.F1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = ov1Var2.A0.getChildCount();
                                jr1 jr1Var = ov1Var2.A0;
                                if (i >= childCount) {
                                    jr1Var.G1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = jr1Var.getChildAt(i);
                                    if (!ov1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof yc2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            yc2 yc2Var = (yc2) childAt;
                                            if (yc2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, yc2Var.W);
                                                yc2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            ov1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (yc2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(yc2Var.getX(), yc2Var.getY());
                                                yc2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof rl1;
                                            jr1 jr1Var2 = ov1Var2.A0;
                                            if (z) {
                                                jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((rl1) childAt).I(canvas);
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
                        cu1 cu1Var = this.b;
                        ov1 ov1Var3 = cu1Var.D0;
                        RectF rectF2 = cu1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, cu1Var.getWidth(), cu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = ov1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, etb.l0(etb.p1(f * 0.85f, ov1Var3.getThemedColor(etb.d6))));
                            }
                            fl0.b(cu1Var.v0, canvas, rectF, ov1Var3.A0, cu1Var, i2);
                            eu euVar = ov1Var3.a4;
                            if (euVar != null) {
                                fl0.b(euVar, canvas, rectF, euVar, cu1Var, i3);
                            }
                            vr1 vr1Var = ov1Var3.F1;
                            if (vr1Var != null && vr1Var.getVisibility() == 0) {
                                int childCount2 = ov1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = ov1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof wv1) && childAt2.getVisibility() == 0) {
                                        cu1 cu1Var2 = ((wv1) childAt2).a.m1;
                                        fl0.a(cu1Var2.w0, canvas, rectF, cu1Var2, cu1Var);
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
        this.I = new bu1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        ov1 ov1Var = this.D0;
        ov1Var.m1.setTranslationY(f);
        aVar = ((e) ov1Var).actionBar;
        aVar.setTranslationY(0.0f);
        us1 us1Var = ov1Var.Qb;
        if (us1Var != null) {
            us1Var.setTranslationY(ov1Var.D1 != null ? r2.getCurrentHeight() : 0);
        }
        kj5 kj5Var = ov1Var.L1;
        if (kj5Var != null) {
            kj5Var.setTranslationY(0.0f);
        }
        kj5 kj5Var2 = ov1Var.K1;
        if (kj5Var2 != null) {
            kj5Var2.setTranslationY(0.0f);
        }
        ov1Var.f1.setTranslationY(0.0f);
        ov1Var.R.setTranslationY(0.0f);
        ov1Var.V9 = 0.0f;
        ov1Var.W9 = 0.0f;
        ov1Var.m1.setBackgroundTranslation(0);
        r rVar = ov1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        m81 m81Var = ov1Var.N2;
        if (m81Var != null) {
            hl0 hl0Var = (hl0) m81Var.b;
            hl0Var.u = 0.0f;
            hl0Var.d.invalidate();
        }
        ov1Var.setFragmentPanTranslationOffset(0);
        ov1Var.N7();
    }

    @Override // wra
    public final boolean O() {
        return false;
    }

    @Override // wra
    public final boolean P() {
        return false;
    }

    @Override // wra
    public final int Q() {
        r41 r41Var = this.D0.Y1;
        if (r41Var == null || !r41Var.isShowing()) {
            return super.Q();
        }
        this.f = 0;
        return 0;
    }

    @Override // wra
    public final void T(Drawable drawable) {
        ov1 ov1Var = this.D0;
        s0d s0dVar = ov1Var.Y;
        if (drawable instanceof tk7) {
            ((tk7) drawable).o();
        }
        b25 c = s0dVar.c(drawable);
        float B = gl.B(s0dVar.b(c));
        float B2 = gl.B(s0dVar.a(c));
        ov1Var.wc = B <= 0.721f;
        ov1Var.xc = B2 <= 0.9f;
        ov1Var.N.a = c;
        g25 g25Var = ov1Var.J;
        if (g25Var != null) {
            Iterator it = g25Var.w.iterator();
            while (it.hasNext()) {
                sl0 sl0Var = ((ul0) it.next()).h0;
                if (sl0Var != null) {
                    sl0Var.h = true;
                }
            }
        }
        g25 g25Var2 = ov1Var.K;
        if (g25Var2 != null) {
            Iterator it2 = g25Var2.w.iterator();
            while (it2.hasNext()) {
                sl0 sl0Var2 = ((ul0) it2.next()).h0;
                if (sl0Var2 != null) {
                    sl0Var2.h = true;
                }
            }
        }
        xz1 xz1Var = ov1Var.Z;
        if (xz1Var != null) {
            xz1Var.setOverlayColor(ov1Var.T7() ? ov1Var.getThemedColor(etb.va) : 0);
            ov1Var.Z.invalidate();
        }
        bb2 bb2Var = ov1Var.U;
        if (bb2Var != null) {
            bb2Var.invalidate();
        }
        ov1Var.m1.invalidate();
        Iterator it3 = ov1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        ov1Var.checkSystemBarColors();
    }

    public final void Y(Canvas canvas, float f, yc2 yc2Var, int i) {
        int save = canvas.save();
        ov1 ov1Var = this.D0;
        float x = yc2Var.getX() + ov1Var.A0.getLeft();
        float y = yc2Var.getY() + ov1Var.A0.getY() + yc2Var.getPaddingTop();
        float alpha = yc2Var.a() ? yc2Var.getAlpha() : 1.0f;
        canvas.clipRect(ov1Var.A0.getLeft(), f, ov1Var.A0.getRight(), ((((ov1Var.A0.getY() + ov1Var.A0.getMeasuredHeight()) - ov1Var.ab) - ov1Var.w.e()) - ov1Var.sd) - gl.M(9.0f));
        canvas.translate(x, y);
        yc2Var.setInvalidatesParent(true);
        if (i == 0) {
            yc2Var.A1(alpha, canvas, true);
        } else if (i == 1) {
            yc2Var.h1(canvas, alpha);
        } else if (i == 2) {
            yc2Var.Q0(alpha, canvas, yc2Var.getCurrentPosition() != null && (yc2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = yc2Var.getCurrentPosition() != null && (yc2Var.getCurrentPosition().l & 1) == 0;
            yc2Var.V0(canvas, alpha);
            if (!z) {
                yc2Var.q1(canvas, alpha, null);
            }
        } else if (i == 4 && ((yc2Var.getCurrentPosition() == null || (yc2Var.getCurrentPosition().l & 1) != 0) && ov1Var.e9 != null)) {
            float f2 = (ov1Var.Z8 * ov1Var.c9) / 0.2f;
            canvas.save();
            yc2Var.u1(canvas, ov1Var.e9, f2, ov1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            yc2Var.v1(this, canvas, ov1Var.f9, ov1Var.e9, f2);
            canvas.restore();
        }
        yc2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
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
    public final boolean Z(Canvas canvas, View view, long j) {
        m81 m81Var;
        a aVar;
        z77 z77Var;
        boolean z;
        boolean z2;
        ds1 ds1Var;
        z77 z77Var2;
        r rVar;
        a aVar2;
        a aVar3;
        ov1 ov1Var = this.D0;
        boolean z3 = false;
        if ((ov1Var.b9 == null && ov1Var.la.a.size() <= 0) || (view != ov1Var.y1 && view != ov1Var.m3 && view != ov1Var.n3 && view != ov1Var.L9 && view != ov1Var.wa && view != ov1Var.t2 && view != null && view != ov1Var.N3 && view != ov1Var.O3)) {
            if ((view != ov1Var.N3 || !PhotoViewer.r0().V0()) && (!ov1Var.ra || view != ov1Var.A0)) {
                if (ov1Var.Ja) {
                    aVar3 = ((e) ov1Var).actionBar;
                }
                if (view != ov1Var.q3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (m81Var = ov1Var.N2) != null && m81Var.a() && ov1Var.N2.getTag() != null) {
                            aVar = ((e) ov1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        z77Var = MediaController.z().v0;
                        if (z77Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == ov1Var.K8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) ov1Var).actionBar;
                    } else {
                        if (view != ov1Var.A0) {
                            if (view != ov1Var.U) {
                            }
                        }
                        z77Var = MediaController.z().v0;
                        if (z77Var == null && z77Var.T == 0) {
                            z = z77Var.g4();
                            if (z || z77.K4(z77Var.k)) {
                                z2 = true;
                                if (view == ov1Var.K8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-ov1Var.ma) - (ov1Var.ta != 0.0f ? (ov1Var.A0.getMeasuredHeight() - ov1Var.ma) * ov1Var.ta : 0.0f));
                                    if (z77Var != null && z77Var.D == 5) {
                                        if (etb.k3 != null && ov1Var.M8.d) {
                                            int x = ((int) view.getX()) - gl.M(3.0f);
                                            int y = ((int) view.getY()) - gl.M(2.0f);
                                            canvas.save();
                                            canvas.scale(ov1Var.K8.getScaleX(), ov1Var.K8.getScaleY(), view.getX(), view.getY());
                                            etb.k3.setAlpha(or7.d4);
                                            etb.k3.setBounds(x, y, gl.M(6.0f) + gl.c3(ov1Var.e8(), ov1Var.T7()) + x, gl.M(6.0f) + gl.c3(ov1Var.e8(), ov1Var.T7()) + y);
                                            etb.k3.draw(canvas);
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
                                if (view == ov1Var.U && (rVar = ov1Var.q3) != null && rVar.getVisibility() == 0) {
                                    super.drawChild(canvas, ov1Var.q3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == ov1Var.A0 && z77Var.D != 5 && (ds1Var = ov1Var.K8) != null && ds1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-ov1Var.ma) - (ov1Var.ta != 0.0f ? (ov1Var.A0.getMeasuredHeight() - ov1Var.ma) * ov1Var.ta : 0.0f)) + ov1Var.na);
                                    super.drawChild(canvas, ov1Var.K8, j);
                                    if (ov1Var.L8 != null) {
                                        canvas.save();
                                        canvas.translate(ov1Var.L8.getX(), ov1Var.A0.getY() + ov1Var.L8.getTop());
                                        yc2 yc2Var = ov1Var.L8;
                                        if (z) {
                                            yc2Var.t1(canvas);
                                            invalidate();
                                            ov1Var.L8.invalidate();
                                        } else {
                                            yc2Var.j1(canvas);
                                            yc2 yc2Var2 = ov1Var.L8;
                                            if (!yc2Var2.T9 && ((z77Var2 = yc2Var2.Q5) == null || z77Var2.D != 27)) {
                                                yc2Var2.A1(yc2Var2.getAlpha(), canvas, true);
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
                        if (view == ov1Var.K8) {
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
        ov1 ov1Var = this.D0;
        return view == ov1Var.N2 || view == ov1Var.F1 || view == ov1Var.L9 || view == ov1Var.Z || view == ov1Var.Z3 || view == ov1Var.n0 || (view instanceof uqa);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        ov1 ov1Var = this.D0;
        as1 as1Var = ov1Var.a0;
        if (as1Var == null || view != as1Var.n0) {
            super.addView(view, i, layoutParams);
        } else {
            xz1 xz1Var = ov1Var.Z;
            int indexOfChild = xz1Var != null ? indexOfChild(xz1Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        as1 as1Var2 = ov1Var.a0;
        if (as1Var2 != null && view == as1Var2.n0) {
            lp0 lp0Var = (lp0) view;
            lp0Var.setBackgroundDrawable(ov1Var.L.c(lp0Var.c, ov1Var.E, false));
        }
        as1 as1Var3 = ov1Var.a0;
        if (as1Var3 == null || view != (lVar = as1Var3.D2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(ov1Var.L);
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
    @Override // wra, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        float f;
        float f2;
        Canvas canvas3;
        cu1 cu1Var;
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
        rl1 rl1Var;
        u77 u77Var;
        yc2 yc2Var;
        r77 r77Var;
        u77 u77Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        yc2 yc2Var2;
        ArrayList arrayList6;
        ay ayVar;
        boolean z;
        float f6;
        float f7;
        boolean z2;
        sr1 sr1Var;
        float f8;
        float f9;
        as1 as1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        float f14;
        float f15;
        View view2;
        r77 r77Var2;
        Integer num;
        float f16;
        cu1 cu1Var2;
        p99 p99Var;
        rl1 rl1Var2;
        float f17;
        atb atbVar;
        float f18;
        rl1 rl1Var3;
        float f19;
        float f20;
        View view3;
        Canvas canvas5;
        fy1 fy1Var;
        yc2 yc2Var3;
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
        lr1 lr1Var;
        cu1 cu1Var3 = this;
        ov1 ov1Var = cu1Var3.D0;
        ay ayVar2 = ov1Var.w;
        ArrayList arrayList7 = ov1Var.F6;
        ov1Var.a0.X2();
        ov1Var.Qc();
        if (ov1Var.Qa || ((lr1Var = ov1Var.B0) != null && lr1Var.k())) {
            ov1Var.Qa = false;
            ov1Var.bd();
        }
        ov1Var.ud(false, false);
        ov1Var.dd();
        kj5 kj5Var = ov1Var.v2;
        if (kj5Var != null && kj5Var.W) {
            kj5Var.z();
        }
        kj5 kj5Var2 = ov1Var.x2;
        if (kj5Var2 != null && kj5Var2.W) {
            kj5Var2.z();
        }
        float f22 = 0.2f;
        float f23 = 2.0f;
        if (ov1Var.Ja) {
            aVar10 = ((e) ov1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), cu1Var3.getMeasuredWidth(), cu1Var3.getMeasuredHeight(), (int) (ov1Var.Ka * 255.0f), 31);
            float f24 = (ov1Var.Ka * 0.2f) + 0.8f;
            canvas2.scale(f24, f24, cu1Var3.getMeasuredWidth() / 2.0f, cu1Var3.getMeasuredHeight() / 2.0f);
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
            yc2 yc2Var4 = (yc2) arrayList7.get(i9);
            v77 v77Var = yc2Var4.getMessageObject().N1;
            if (v77Var != null) {
                canvas2.save();
                aVar7 = ((e) ov1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) ov1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) ov1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    ms1 ms1Var = ov1Var.D1;
                    int currentHeight = measuredHeight + (ms1Var != null ? ms1Var.getCurrentHeight() : 0);
                    xr1 xr1Var = ov1Var.E1;
                    int currentHeight2 = currentHeight + (xr1Var != null ? xr1Var.getCurrentHeight() : 0);
                    z4 = ((e) ov1Var).inPreviewMode;
                    i7 = currentHeight2 + (z4 ? gl.m : 0);
                } else {
                    i7 = 0;
                }
                f21 = f23;
                canvas2.clipRect(0.0f, i7 + ov1Var.S9, cu1Var3.getWidth(), cu1Var3.getHeight());
                ImageReceiver photoImage = yc2Var4.getPhotoImage();
                yc2Var4.getLocationInWindow(gl.R);
                int topViewEnterProgress = (int) ((ov1Var.a0.getTopViewEnterProgress() * gl.M(48.0f)) + ((int) rw6.B(1.0f, v77Var.g, yc2Var4.getTranslationY(), r8[1])));
                boolean z5 = v77Var.h;
                float f25 = v77Var.e;
                float f26 = v77Var.b;
                float f27 = topViewEnterProgress;
                if (z5) {
                    canvas2.translate(f25, gl.S1(f26, f27, v77Var.g));
                } else {
                    canvas2.translate(f25, gl.S1(f26, photoImage.s() + f27, v77Var.g));
                }
                float f28 = v77Var.d;
                canvas2.scale(f28, f28);
                if (!v77Var.h) {
                    canvas2.translate(-photoImage.r(), -photoImage.s());
                }
                yc2Var4.setTimeAlpha(v77Var.f);
                yc2Var4.draw(canvas2);
                canvas2.restore();
            } else {
                f21 = f23;
            }
            i9++;
            f23 = f21;
        }
        float f29 = f23;
        if (ov1Var.e9 == null || ov1Var.b9 == null) {
            if (ov1Var.V8 != null) {
                ov1Var.W8.reset();
                float measuredWidth = cu1Var3.getMeasuredWidth() / ov1Var.T8.getWidth();
                ov1Var.W8.postScale(measuredWidth, measuredWidth);
                ov1Var.U8.setLocalMatrix(ov1Var.W8);
                ov1Var.V8.setAlpha((int) (ov1Var.d9 * 255.0f));
                if (ov1Var.V8.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, cu1Var3.getMeasuredWidth(), cu1Var3.getMeasuredHeight(), ov1Var.V8);
                }
            } else {
                ov1Var.X8.setAlpha((int) (ov1Var.Z8 * 255.0f * (ov1Var.b9 != null ? ov1Var.c9 : 1.0f)));
                if (ov1Var.X8.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, cu1Var3.getMeasuredWidth(), cu1Var3.getMeasuredHeight(), ov1Var.X8);
                }
            }
        }
        if (ov1Var.e9 != null && ov1Var.g9) {
            cu1Var3.invalidate();
        }
        View view4 = ov1Var.b9;
        if (view4 != null) {
            if (view4 == ov1Var.y1) {
                float f30 = ov1Var.c9;
                if (f30 < 1.0f) {
                    ov1Var.X8.setAlpha((int) ((1.0f - f30) * ov1Var.Z8 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, cu1Var3.getMeasuredWidth(), cu1Var3.getMeasuredHeight(), ov1Var.X8);
                } else {
                    canvas3 = canvas;
                }
                cu1Var = cu1Var3;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
                i3 = 1;
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (ov1Var.c9 < 1.0f) {
                    canvas3 = canvas;
                    i6 = 1;
                    canvas3.saveLayerAlpha(ov1Var.b9.getLeft(), ov1Var.b9.getTop(), ov1Var.b9.getRight(), ov1Var.b9.getBottom(), (int) (ov1Var.c9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                    i6 = 1;
                }
                canvas3.translate(ov1Var.b9.getLeft(), ov1Var.b9.getTop());
                View view5 = ov1Var.b9;
                aVar6 = ((e) ov1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(ov1Var.b9.getX() - ov1Var.b9.getLeft(), 0.0f);
                    float measuredWidth2 = ov1Var.b9.getMeasuredWidth() / f29;
                    float measuredHeight2 = ov1Var.b9.getMeasuredHeight() / f29;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, ov1Var.Y8);
                }
                ov1Var.b9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f31 = ov1Var.c9;
                if (f31 < 1.0f) {
                    ov1Var.X8.setAlpha((int) ((1.0f - f31) * ov1Var.Z8 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, cu1Var3.getMeasuredWidth(), cu1Var3.getMeasuredHeight(), ov1Var.X8);
                }
                cu1Var = cu1Var3;
                i3 = i6;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
            } else {
                canvas3 = canvas;
                float y = ((ov1Var.A0.getY() + ov1Var.R9) - ov1Var.T9) - gl.M(4.0f);
                View view6 = ov1Var.b9;
                u77 currentMessagesGroup = view6 instanceof yc2 ? ((yc2) view6).getCurrentMessagesGroup() : null;
                int childCount = ov1Var.A0.getChildCount();
                int i10 = 0;
                boolean z6 = false;
                while (true) {
                    arrayList = cu1Var3.r0;
                    float f32 = f22;
                    arrayList2 = cu1Var3.q0;
                    arrayList3 = cu1Var3.p0;
                    f4 = f2;
                    arrayList4 = cu1Var3.s0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = ov1Var.A0.getChildAt(i10);
                    if (childAt instanceof yc2) {
                        yc2Var = (yc2) childAt;
                        u77Var = yc2Var.getCurrentMessagesGroup();
                        r77Var = yc2Var.getCurrentPosition();
                        rl1Var = null;
                    } else {
                        rl1Var = childAt instanceof rl1 ? (rl1) childAt : null;
                        u77Var = null;
                        yc2Var = null;
                        r77Var = null;
                    }
                    float f33 = y;
                    if ((childAt == ov1Var.b9 || (currentMessagesGroup != null && currentMessagesGroup == u77Var)) && childAt.getAlpha() != f4) {
                        if (z6 || yc2Var == null || currentMessagesGroup == null) {
                            u77Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            yc2Var2 = yc2Var;
                            arrayList6 = arrayList4;
                            ayVar = ayVar2;
                            z = true;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            t77 t77Var = currentMessagesGroup.m;
                            u77Var2 = currentMessagesGroup;
                            yc2 yc2Var5 = t77Var.m;
                            i4 = childCount;
                            if (yc2Var5 != null) {
                                float U1 = yc2Var5.U1(true);
                                float f34 = t77Var.a + U1 + t77Var.e;
                                float f35 = t77Var.b + t77Var.f;
                                float f36 = t77Var.c + U1 + t77Var.g;
                                float f37 = f35;
                                float f38 = t77Var.d + t77Var.h;
                                if (!t77Var.j) {
                                    f37 = t77Var.m.getTranslationY() + f37;
                                    f38 = t77Var.m.getTranslationY() + f38;
                                }
                                float M = f37 < (ov1Var.R9 - ((float) ov1Var.T9)) - ((float) gl.M(20.0f)) ? (ov1Var.R9 - ov1Var.T9) - gl.M(20.0f) : f37;
                                view = childAt;
                                float M2 = f38 > ((float) (gl.M(20.0f) + ov1Var.A0.getMeasuredHeight())) ? gl.M(20.0f) + ov1Var.A0.getMeasuredHeight() : f38;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        yc2Var3 = yc2Var;
                                        z3 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    z77 z77Var = (z77) arrayList8.get(i11);
                                    int i13 = i11;
                                    if (ov1Var.o6[z77.B0(z77Var.k) == ov1Var.l6 ? (char) 0 : (char) 1].indexOfKey(z77Var.e1()) < 0) {
                                        yc2Var3 = yc2Var;
                                        z3 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - ayVar2.e()) - ov1Var.sd) - gl.M(9.0f);
                                sr1 sr1Var2 = ov1Var.X1;
                                float d = measuredHeight3 - (sr1Var2 != null ? sr1Var2.d() : f4);
                                sr1 sr1Var3 = ov1Var.X1;
                                canvas3.clipRect(f4, f33 + (sr1Var3 != null ? sr1Var3.e() : f4), getMeasuredWidth(), d);
                                canvas3.translate(f4, ov1Var.A0.getY());
                                boolean z7 = t77Var.k;
                                boolean z8 = t77Var.l;
                                arrayList6 = arrayList4;
                                ayVar = ayVar2;
                                yc2Var2 = yc2Var3;
                                z = true;
                                f6 = 1.0f;
                                t77Var.m.K0(canvas, (int) f34, (int) M, (int) f36, (int) M2, z7, z8, z3, 0);
                                canvas.restore();
                                z2 = true;
                                if (yc2Var2 != null && yc2Var2.getPhotoImage().F()) {
                                    invalidate();
                                }
                                float left = ov1Var.A0.getLeft();
                                float right = ov1Var.A0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - ayVar.e()) - ov1Var.sd) - ov1Var.t7(m6c.c)) - gl.M(f7);
                                sr1Var = ov1Var.X1;
                                if (sr1Var == null) {
                                    float max = Math.max(0.0f, sr1Var.e());
                                    f9 = Math.max(0.0f, ov1Var.X1.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                as1Var = ov1Var.a0;
                                if (as1Var != null && (fy1Var = as1Var.n0) != null) {
                                    f9 = Math.max(f9, !fy1Var.f ? 0.0f : Math.max(0.0f, fy1Var.getMeasuredHeight() - (fy1Var.c.getTranslationY() + fy1Var.e)));
                                }
                                float f39 = f33 + f8;
                                float f40 = measuredHeight4 - f9;
                                if (yc2Var2 != null || !yc2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + ov1Var.A0.getLeft());
                                    f39 = Math.max(f39, view.getY() + ov1Var.A0.getY());
                                    right = Math.min(right, view.getX() + ov1Var.A0.getLeft() + view.getMeasuredWidth());
                                    f40 = Math.min(f40, view.getY() + ov1Var.A0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f40;
                                f11 = f39;
                                float f41 = right;
                                float max2 = Math.max(left, ov1Var.n7());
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
                                    if (yc2Var2 != null) {
                                        yc2Var2.setInvalidatesParent(z);
                                        yc2Var2.setScrimReaction(ov1Var.e9);
                                    } else if (rl1Var != null) {
                                        rl1Var.setInvalidatesParent(z);
                                        rl1Var.setScrimReaction(ov1Var.e9);
                                    }
                                    canvas4.clipRect(f14, f12, f15, f13);
                                    canvas4.translate(view.getX() + ov1Var.A0.getLeft(), view.getY() + ov1Var.A0.getY());
                                    if (yc2Var2 != null && u77Var2 == null && yc2Var2.L0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, yc2Var2.getPaddingTop());
                                        yc2Var2.M0(canvas4, z, false);
                                        canvas4.restore();
                                    }
                                    if (yc2Var2 != null && u77Var2 == null) {
                                        yc2Var2.b1(canvas4, ov1Var.d9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (yc2Var2 != null && yc2Var2.l2()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, yc2Var2.getPaddingTop());
                                        yc2Var2.i1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (rl1Var != null) {
                                        rl1Var.I(canvas4);
                                    }
                                    canvas4.restore();
                                    if (yc2Var2 != null) {
                                        yc2Var2.setInvalidatesParent(false);
                                        yc2Var2.setScrimReaction(null);
                                    } else if (rl1Var != null) {
                                        rl1Var.setInvalidatesParent(false);
                                        rl1Var.setScrimReaction(null);
                                    }
                                } else {
                                    canvas4 = canvas;
                                    f12 = f11;
                                    f13 = f10;
                                    f14 = max2;
                                    f15 = f41;
                                    view2 = view;
                                }
                                r77Var2 = r77Var;
                                if (r77Var2 != null) {
                                    if (yc2Var2 != null) {
                                    }
                                    num = ov1Var.e9;
                                    if (num == null && yc2Var2 != null && u77Var2 == null) {
                                        if (ov1Var.V8 != null) {
                                            ov1Var.W8.reset();
                                            float measuredWidth3 = getMeasuredWidth() / ov1Var.T8.getWidth();
                                            ov1Var.W8.postScale(measuredWidth3, measuredWidth3);
                                            ov1Var.U8.setLocalMatrix(ov1Var.W8);
                                            ov1Var.V8.setAlpha((int) (ov1Var.d9 * 255.0f));
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ov1Var.V8);
                                        } else {
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            ov1Var.X8.setAlpha((int) (ov1Var.Z8 * 255.0f * ov1Var.c9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ov1Var.X8);
                                        }
                                        if (f11 < f10) {
                                            float f42 = (ov1Var.Z8 * ov1Var.c9) / f32;
                                            float alpha = view3.getAlpha() * ov1Var.c9;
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
                                            canvas5.translate(view3.getX() + ov1Var.A0.getLeft(), view3.getY() + ov1Var.A0.getY() + view3.getPaddingTop());
                                            yc2Var2.u1(canvas5, ov1Var.e9, f42, ov1Var.a9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + ov1Var.A0.getLeft(), view3.getY() + ov1Var.A0.getY() + view3.getPaddingTop());
                                            yc2Var2.v1(this, canvas5, ov1Var.f9, ov1Var.e9, f42);
                                            cu1Var2 = this;
                                            canvas.restore();
                                        } else {
                                            cu1Var2 = this;
                                        }
                                    } else {
                                        f16 = 0.0f;
                                        cu1Var2 = this;
                                        float f44 = f15;
                                        float f45 = f14;
                                        View view7 = view2;
                                        if (num != null && rl1Var != null) {
                                            atb atbVar2 = rl1Var.h1;
                                            p99 p99Var2 = rl1Var.F0;
                                            if (ov1Var.V8 == null) {
                                                ov1Var.W8.reset();
                                                float measuredWidth4 = cu1Var2.getMeasuredWidth() / ov1Var.T8.getWidth();
                                                ov1Var.W8.postScale(measuredWidth4, measuredWidth4);
                                                ov1Var.U8.setLocalMatrix(ov1Var.W8);
                                                ov1Var.V8.setAlpha((int) (ov1Var.d9 * 255.0f));
                                                rl1Var2 = rl1Var;
                                                p99Var = p99Var2;
                                                canvas.drawRect(0.0f, 0.0f, cu1Var2.getMeasuredWidth(), cu1Var2.getMeasuredHeight(), ov1Var.V8);
                                            } else {
                                                p99Var = p99Var2;
                                                rl1Var2 = rl1Var;
                                                ov1Var.X8.setAlpha((int) (ov1Var.Z8 * 255.0f * ov1Var.c9));
                                                canvas.drawRect(0.0f, 0.0f, cu1Var2.getMeasuredWidth(), cu1Var2.getMeasuredHeight(), ov1Var.X8);
                                            }
                                            if (f11 < f10) {
                                                float f46 = (ov1Var.Z8 * ov1Var.c9) / f32;
                                                float alpha2 = view7.getAlpha() * ov1Var.c9;
                                                if (alpha2 < f6) {
                                                    float f47 = f12;
                                                    float f48 = f13;
                                                    atbVar = atbVar2;
                                                    canvas.saveLayerAlpha(f45, f47, f44, f48, (int) (alpha2 * 255.0f), 31);
                                                    f18 = f48;
                                                    f17 = f47;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f17 = f12;
                                                    atbVar = atbVar2;
                                                    f18 = f13;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f45, f17, f44, f18);
                                                canvas3.translate(view7.getX() + ov1Var.A0.getLeft(), view7.getY() + ov1Var.A0.getY() + view7.getPaddingTop());
                                                Integer num2 = ov1Var.e9;
                                                boolean z9 = ov1Var.a9;
                                                p99Var.getClass();
                                                if (atbVar != null) {
                                                    rl1Var3 = rl1Var2;
                                                    atbVar.c(rl1Var3.v0, rl1Var3.u0 + gl.M(4.0f), rl1Var2.getMeasuredWidth(), rl1Var3.w0);
                                                } else {
                                                    rl1Var3 = rl1Var2;
                                                    etb.q(rl1Var3.v0, rl1Var3.u0 + gl.M(4.0f), rl1Var3.getMeasuredWidth(), rl1Var3.w0);
                                                }
                                                p99 p99Var3 = p99Var;
                                                p99Var3.A = f46;
                                                p99Var3.B = z9;
                                                p99Var3.d(canvas3, rl1Var3.x2.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + ov1Var.A0.getLeft(), view7.getY() + ov1Var.A0.getY() + view7.getPaddingTop());
                                                int i15 = ov1Var.f9;
                                                Integer num3 = ov1Var.e9;
                                                p99Var3.getClass();
                                                if (atbVar != null) {
                                                    atbVar.c(rl1Var3.v0, rl1Var3.u0 + gl.M(4.0f), rl1Var3.getMeasuredWidth(), rl1Var3.w0);
                                                } else {
                                                    etb.q(rl1Var3.v0, rl1Var3.u0 + gl.M(4.0f), rl1Var3.getMeasuredWidth(), rl1Var3.w0);
                                                }
                                                p99Var3.A = f46;
                                                p99Var3.f(cu1Var2, canvas3, i15, num3);
                                                canvas3.restore();
                                                z6 = z2;
                                            }
                                        }
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                } else if (!r77Var2.h) {
                                    if (r77Var2.a == 0) {
                                    }
                                    if (r77Var2 != null || (r77Var2.l & yc2Var2.E()) != 0) {
                                        arrayList5.add(yc2Var2);
                                    }
                                    if (r77Var2 != null) {
                                        int i16 = r77Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = ov1Var.e9;
                                        if (num == null) {
                                        }
                                        f16 = 0.0f;
                                        cu1Var2 = this;
                                        float f442 = f15;
                                        float f452 = f14;
                                        View view72 = view2;
                                        if (num != null) {
                                            atb atbVar22 = rl1Var.h1;
                                            p99 p99Var22 = rl1Var.F0;
                                            if (ov1Var.V8 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                        }
                                        canvas3 = canvas;
                                        z6 = z2;
                                    }
                                    arrayList6.add(yc2Var2);
                                    num = ov1Var.e9;
                                    if (num == null) {
                                    }
                                    f16 = 0.0f;
                                    cu1Var2 = this;
                                    float f4422 = f15;
                                    float f4522 = f14;
                                    View view722 = view2;
                                    if (num != null) {
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                }
                                if (r77Var2 != null || r77Var2.h) {
                                    arrayList3.add(yc2Var2);
                                }
                                if (r77Var2 != null || (r77Var2.a == 0 && r77Var2.c == 0 && yc2Var2.k2())) {
                                    arrayList2.add(yc2Var2);
                                }
                                if (r77Var2 != null) {
                                }
                                arrayList5.add(yc2Var2);
                                if (r77Var2 != null) {
                                }
                                arrayList6.add(yc2Var2);
                                num = ov1Var.e9;
                                if (num == null) {
                                }
                                f16 = 0.0f;
                                cu1Var2 = this;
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
                                yc2Var2 = yc2Var;
                                arrayList6 = arrayList4;
                                ayVar = ayVar2;
                                z = true;
                                f6 = 1.0f;
                            }
                        }
                        z2 = z6;
                        if (yc2Var2 != null) {
                            invalidate();
                        }
                        float left2 = ov1Var.A0.getLeft();
                        float right2 = ov1Var.A0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - ayVar.e()) - ov1Var.sd) - ov1Var.t7(m6c.c)) - gl.M(f7);
                        sr1Var = ov1Var.X1;
                        if (sr1Var == null) {
                        }
                        as1Var = ov1Var.a0;
                        if (as1Var != null) {
                            f9 = Math.max(f9, !fy1Var.f ? 0.0f : Math.max(0.0f, fy1Var.getMeasuredHeight() - (fy1Var.c.getTranslationY() + fy1Var.e)));
                        }
                        float f392 = f33 + f8;
                        float f402 = measuredHeight42 - f9;
                        if (yc2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + ov1Var.A0.getLeft());
                        f392 = Math.max(f392, view.getY() + ov1Var.A0.getY());
                        right2 = Math.min(right2, view.getX() + ov1Var.A0.getLeft() + view.getMeasuredWidth());
                        f402 = Math.min(f402, view.getY() + ov1Var.A0.getY() + view.getMeasuredHeight());
                        f10 = f402;
                        f11 = f392;
                        float f412 = right2;
                        float max22 = Math.max(left2, ov1Var.n7());
                        if (f11 >= f10) {
                        }
                        r77Var2 = r77Var;
                        if (r77Var2 != null) {
                        }
                        if (r77Var2 != null) {
                        }
                        arrayList3.add(yc2Var2);
                        if (r77Var2 != null) {
                        }
                        arrayList2.add(yc2Var2);
                        if (r77Var2 != null) {
                        }
                        arrayList5.add(yc2Var2);
                        if (r77Var2 != null) {
                        }
                        arrayList6.add(yc2Var2);
                        num = ov1Var.e9;
                        if (num == null) {
                        }
                        f16 = 0.0f;
                        cu1Var2 = this;
                        float f442222 = f15;
                        float f452222 = f14;
                        View view72222 = view2;
                        if (num != null) {
                        }
                        canvas3 = canvas;
                        z6 = z2;
                    } else {
                        f6 = 1.0f;
                        cu1Var2 = this;
                        u77Var2 = currentMessagesGroup;
                        i4 = childCount;
                        i5 = i10;
                        ayVar = ayVar2;
                        f16 = f4;
                    }
                    i10 = i5 + 1;
                    cu1Var3 = cu1Var2;
                    f22 = f32;
                    ayVar2 = ayVar;
                    f = f6;
                    f2 = f16;
                    y = f33;
                    currentMessagesGroup = u77Var2;
                    childCount = i4;
                }
                float f49 = y;
                cu1Var = cu1Var3;
                u77 u77Var3 = currentMessagesGroup;
                f5 = f;
                f3 = f4;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i17 = 0; i17 < size3; i17++) {
                        cu1Var.Y(canvas3, f49, (yc2) arrayList3.get(i17), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i18 = i2; i18 < size4; i18++) {
                        cu1Var.Y(canvas3, f49, (yc2) arrayList2.get(i18), 1);
                    }
                    i3 = 1;
                    arrayList2.clear();
                } else {
                    i3 = 1;
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i19 = i2; i19 < size5; i19++) {
                        yc2 yc2Var6 = (yc2) arrayList.get(i19);
                        if (yc2Var6.getCurrentPosition() != null || yc2Var6.getTransitionParams().x0) {
                            cu1Var.Y(canvas3, f49, yc2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i20 = i2; i20 < size6; i20++) {
                        yc2 yc2Var7 = (yc2) arrayList4.get(i20);
                        if (yc2Var7.getCurrentPosition() != null || yc2Var7.getTransitionParams().x0) {
                            cu1Var.Y(canvas3, f49, yc2Var7, 3);
                        }
                    }
                }
                if (ov1Var.e9 != null && u77Var3 != null) {
                    if (ov1Var.V8 != null) {
                        ov1Var.W8.reset();
                        float measuredWidth5 = cu1Var.getMeasuredWidth() / ov1Var.T8.getWidth();
                        ov1Var.W8.postScale(measuredWidth5, measuredWidth5);
                        ov1Var.U8.setLocalMatrix(ov1Var.W8);
                        ov1Var.V8.setAlpha((int) (ov1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, cu1Var.getMeasuredWidth(), cu1Var.getMeasuredHeight(), ov1Var.V8);
                        canvas3 = canvas;
                    } else {
                        ov1Var.X8.setAlpha((int) (ov1Var.Z8 * 255.0f * ov1Var.c9));
                        canvas.drawRect(0.0f, 0.0f, cu1Var.getMeasuredWidth(), cu1Var.getMeasuredHeight(), ov1Var.X8);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i21 = i2; i21 < size7; i21++) {
                        yc2 yc2Var8 = (yc2) arrayList4.get(i21);
                        if (yc2Var8.getCurrentPosition() != null || yc2Var8.getTransitionParams().x0) {
                            cu1Var.Y(canvas3, f49, yc2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
            }
            if (ov1Var.e9 == null) {
                float f50 = ov1Var.c9;
                if (f50 < f5) {
                    if (ov1Var.V8 != null) {
                        ov1Var.W8.reset();
                        float measuredWidth6 = cu1Var.getMeasuredWidth() / ov1Var.T8.getWidth();
                        ov1Var.W8.postScale(measuredWidth6, measuredWidth6);
                        ov1Var.U8.setLocalMatrix(ov1Var.W8);
                        ov1Var.V8.setAlpha((int) (ov1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, cu1Var.getMeasuredWidth(), cu1Var.getMeasuredHeight(), ov1Var.V8);
                        canvas3 = canvas;
                    } else {
                        ov1Var.X8.setAlpha((int) ((f5 - f50) * ov1Var.Z8 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, cu1Var.getMeasuredWidth(), cu1Var.getMeasuredHeight(), ov1Var.X8);
                        canvas3 = canvas;
                    }
                }
            }
        } else {
            canvas3 = canvas;
            cu1Var = cu1Var3;
            f3 = 0.0f;
            i2 = 0;
            i3 = 1;
        }
        if (ov1Var.b9 != null || ov1Var.la.a.size() > 0) {
            sr1 sr1Var4 = ov1Var.X1;
            if (sr1Var4 == null || sr1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, ov1Var.y1, SystemClock.uptimeMillis());
            }
            rr1 rr1Var = ov1Var.m3;
            if (rr1Var != null && rr1Var.getTag() != null) {
                super.drawChild(canvas3, ov1Var.m3, SystemClock.uptimeMillis());
            }
            qr1 qr1Var = ov1Var.n3;
            if (qr1Var != null && qr1Var.getTag() != null) {
                super.drawChild(canvas3, ov1Var.n3, SystemClock.uptimeMillis());
            }
            rl4 rl4Var = ov1Var.L9;
            if (rl4Var != null) {
                super.drawChild(canvas3, rl4Var, SystemClock.uptimeMillis());
            }
            b69 b69Var = ov1Var.wa;
            if (b69Var != null) {
                super.drawChild(canvas3, b69Var, SystemClock.uptimeMillis());
            }
            kj5 kj5Var3 = ov1Var.t2;
            if (kj5Var3 != null) {
                super.drawChild(canvas3, kj5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = ov1Var.N3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, ov1Var.N3, SystemClock.uptimeMillis());
            }
            zs1 zs1Var = ov1Var.O3;
            if (zs1Var != null && zs1Var.getVisibility() == 0) {
                super.drawChild(canvas3, ov1Var.O3, SystemClock.uptimeMillis());
            }
            kj5 kj5Var4 = ov1Var.M1;
            if (kj5Var4 != null && kj5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, ov1Var.M1, SystemClock.uptimeMillis());
            }
            mt1 mt1Var = ov1Var.Q1;
            if (mt1Var != null && mt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, ov1Var.Q1, SystemClock.uptimeMillis());
            }
            kj5 kj5Var5 = ov1Var.O1;
            if (kj5Var5 != null && kj5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, ov1Var.O1, SystemClock.uptimeMillis());
            }
            as1 as1Var2 = ov1Var.a0;
            if (as1Var2 != null && as1Var2.M != null) {
                canvas3.save();
                canvas3.translate(ov1Var.a0.M.getX() + ov1Var.a0.getX(), ov1Var.a0.M.getY() + ov1Var.a0.getY());
                ov1Var.a0.M.draw(canvas3);
                canvas3.restore();
            }
        }
        if (ov1Var.Oa > 0 && cu1Var.f < gl.M(20.0f)) {
            int themedColor = ov1Var.getThemedColor(etb.d6);
            Paint paint = cu1Var.t0;
            if (paint == null) {
                paint = new Paint();
                cu1Var.t0 = paint;
            }
            if (cu1Var.u0 != themedColor) {
                cu1Var.u0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, cu1Var.getMeasuredHeight() - ov1Var.Oa, cu1Var.getMeasuredWidth(), cu1Var.getMeasuredHeight(), cu1Var.t0);
            canvas3 = canvas6;
        }
        de2 de2Var = ov1Var.oa;
        if (de2Var != null) {
            if (((de2Var.T <= f3 || de2Var.S) ? i2 : i3) != 0) {
                int inputBubbleTop = (int) ov1Var.U.getInputBubbleTop();
                int inputBubbleBottom = (int) ov1Var.U.getInputBubbleBottom();
                ov1 ov1Var2 = ov1Var.sa;
                int i22 = inputBubbleTop - ((int) ((ov1Var2 == null ? f3 : ov1Var2.na) * ov1Var.ta));
                de2 de2Var2 = ov1Var.oa;
                cu1Var.getMeasuredWidth();
                de2Var2.b(canvas3, i22, inputBubbleBottom);
            }
        }
        if (ov1Var.sa != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, cu1Var.getMeasuredWidth(), cu1Var.getMeasuredHeight(), (int) (ov1Var.ta * 255.0f), 31);
            canvas3 = canvas;
            ov1Var.sa.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        ov1Var.Wa.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (ov1Var.Ja) {
            canvas3.save();
            aVar = ((e) ov1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) ov1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) ov1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) ov1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (ov1Var.Ka * 255.0f), 31);
            aVar5 = ((e) ov1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        ov1 ov1Var = this.D0;
        if (ov1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            ov1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ys1 ys1Var;
        ov1 ov1Var = this.D0;
        g02 g02Var = ov1Var.c4;
        if (g02Var != null) {
            g02Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (ys1Var = ov1Var.eb) == null || !ys1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        ys1Var.a(true);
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
        js1 js1Var;
        wn5 wn5Var;
        wn5 wn5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        ov1 ov1Var = this.D0;
        g02 g02Var = ov1Var.c4;
        if (g02Var != null) {
            g02Var.f();
        }
        if (gl.E || ov1Var.isInBubbleMode()) {
            w34 emojiView = ov1Var.a0.getEmojiView();
            as1 as1Var = ov1Var.a0;
            y = emojiView != null ? as1Var.getEmojiView().getY() : as1Var.getY();
        } else {
            y = ov1Var.a0.getY();
        }
        View view = ov1Var.b9;
        if (view != null) {
            aVar = ((e) ov1Var).actionBar;
        }
        as1 as1Var2 = ov1Var.a0;
        if (as1Var2 == null || !as1Var2.o4 || motionEvent.getY() >= y) {
            ov1Var.I9 = motionEvent.getY();
            rrb m = ov1Var.w9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!ov1Var.w9.w() || !ov1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                vr1 vr1Var = ov1Var.F1;
                if (vr1Var != null) {
                    if (ov1Var.J3 != null) {
                        z = vr1Var.B(motionEvent);
                        if (ov1Var.F1.I) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !ov1Var.w9.w() || (motionEvent.getY() >= ov1Var.A0.getTop() && motionEvent.getY() <= ov1Var.A0.getBottom())) {
                            js1Var = ov1Var.Va;
                            if (!js1Var.n) {
                                return js1Var.h(motionEvent);
                            }
                            wj4 wj4Var = wj4.f;
                            if (wj4Var == null || !wj4Var.a) {
                                if (ov1Var.isInPreviewMode() && ov1Var.ia) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (ov1Var.y1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                u07 u07Var = ov1Var.y1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (u07Var != null) {
                                                    ((rv1) u07Var.b).getLocationInWindow(iArr2);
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
                                        er1 er1Var = ov1Var.p1;
                                        if (er1Var != null) {
                                            er1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = gl.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], ov1Var.p1.getMeasuredWidth() + i5, ov1Var.p1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.y0 = motionEvent.getX();
                                                    this.z0 = motionEvent.getY();
                                                    this.A0 = SystemClock.elapsedRealtime();
                                                    this.B0 = z3;
                                                    er1 er1Var2 = ov1Var.p1;
                                                    if (er1Var2 != null) {
                                                        er1Var2.i0.c(z3);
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
                                        er1 er1Var3 = ov1Var.p1;
                                        if (er1Var3 != null) {
                                            er1Var3.i0.c(false);
                                        }
                                        if (this.B0 || (aze.a(this.y0, this.z0, motionEvent.getX(), motionEvent.getY()) < gl.M(6.0f) && SystemClock.elapsedRealtime() - this.A0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.B0) {
                                                wn5Var2 = ((e) ov1Var).parentLayout;
                                                ov1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) wn5Var2).S(ProfileActivity.Q2(ov1Var.l6));
                                            } else {
                                                wn5Var = ((e) ov1Var).parentLayout;
                                                ((ActionBarLayout) wn5Var).p();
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
                                dc0 dc0Var = (dc0) wj4.t().d;
                                if (dc0Var != null) {
                                    dc0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (ov1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = vr1Var.e;
                        if (vr1Var.I) {
                            vr1Var.J = true;
                            vr1Var.I = false;
                            vr1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                vr1Var.F(view2, vr1Var.E ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            vr1Var.d = 0;
                            vr1Var.c = 1.0f;
                            rnc rncVar = vr1Var.N;
                            if (rncVar != null) {
                                rncVar.f(1.0f, 0, vr1Var.b);
                            }
                            vr1Var.x(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                js1Var = ov1Var.Va;
                if (!js1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ov1 ov1Var = this.D0;
        s5c s5cVar = ov1Var.n0;
        float progress = (view == s5cVar || view == this.M || view == ov1Var.Z || (view instanceof uqa) || s5cVar == null) ? 0.0f : s5cVar.getProgress() * ov1Var.n0.getContentWidth();
        if (progress <= 0.0f) {
            return Z(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean Z = Z(canvas, view, j);
        canvas.restore();
        return Z;
    }

    @Override // wra
    public float getBottomOffset() {
        return this.D0.A0.getBottom();
    }

    public ov1 getChatActivity() {
        return this.D0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.D0.getThemedColor(etb.ua);
        ColorDrawable colorDrawable = this.C0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.C0 = new ColorDrawable(themedColor);
        }
        return this.C0;
    }

    @Override // wra
    public int getKeyboardHeight() {
        if (this.D0.ob) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // wra
    public float getListTranslationY() {
        return this.D0.A0.getTranslationY();
    }

    @Override // wra
    public Drawable getNewDrawable() {
        ov1 ov1Var = this.D0;
        if (ov1Var.T7()) {
            return getCompactBackground();
        }
        Drawable l = ov1Var.Da.l();
        return l != null ? l : super.getNewDrawable();
    }

    @Override // wra
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.D0.Da.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // wra
    public int getScrollOffset() {
        return this.D0.A0.computeVerticalScrollOffset();
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        wn5 wn5Var;
        wn5 wn5Var2;
        wn5 wn5Var3;
        jr1 jr1Var;
        super.onAttachedToWindow();
        ov1 ov1Var = this.D0;
        if (ov1Var.ob) {
            this.I.b = ov1Var.m1;
        } else {
            wn5Var = ((e) ov1Var).parentLayout;
            if (wn5Var != null) {
                wn5Var2 = ((e) ov1Var).parentLayout;
                if (((ActionBarLayout) wn5Var2).b) {
                    gb gbVar = this.I;
                    wn5Var3 = ((e) ov1Var).parentLayout;
                    gbVar.b = (FrameLayout) wn5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.I.c();
        ov1Var.a0.setAdjustPanLayoutHelper(this.I);
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null && ((z77Var.g4() || z77.K4(z77Var.k)) && z77Var.T == 0 && z77.B0(z77Var.k) == ov1Var.l6)) {
            MediaController.z().s0(ov1Var.e6(false), ov1Var.M8, ov1Var.K8, true);
        }
        de2 de2Var = ov1Var.oa;
        if (de2Var != null) {
            de2Var.G.I();
            vl vlVar = de2Var.l0;
            if (vlVar != null && (jr1Var = de2Var.b0) != null) {
                vlVar.b(jr1Var);
            }
            or7.f(de2Var.f0).b(de2Var, 2);
        }
        ov1Var.Wa.i();
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        jr1 jr1Var;
        super.onDetachedFromWindow();
        this.I.d();
        ov1 ov1Var = this.D0;
        de2 de2Var = ov1Var.oa;
        if (de2Var != null) {
            or7.f(de2Var.f0).n(de2Var, 2);
            de2Var.G.K();
            vl vlVar = de2Var.l0;
            if (vlVar != null && (jr1Var = de2Var.b0) != null) {
                vlVar.o(jr1Var);
            }
            de2Var.R = 0.0f;
            de2Var.Q = 0L;
            ov1Var.oa = null;
        }
        ov1Var.Wa.j();
        gl.d3(new jc((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ov1 ov1Var;
        m81 m81Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (m81Var = (ov1Var = this.D0).N2) == null || !m81Var.a() || ov1Var.N2.getTag() == null) {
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
    @Override // wra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        ov1 ov1Var = this.D0;
        ay ayVar = ov1Var.w;
        int i12 = (measuredWidth - ov1Var.Gb) - ov1Var.Hb;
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
                int i15 = i14 & or7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    g = zo8.g(i12, measuredWidth2, 2, ov1Var.Gb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = ov1Var.Gb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) ov1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) ov1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) ov1Var).actionBar;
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
                            if (childAt != ov1Var.la && childAt != ov1Var.wa && childAt != ov1Var.U && !(childAt instanceof lj5) && childAt != ov1Var.n0) {
                                if (childAt instanceof rrb) {
                                    i10 = ov1Var.Za;
                                } else if (childAt == ov1Var.f1) {
                                    aVar3 = ((e) ov1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) ov1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (ov1Var.a0.V0(childAt)) {
                                    if (!gl.E) {
                                        z2 = ((e) ov1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = ov1Var.a0.getBottom();
                                        }
                                    }
                                    i9 = ov1Var.a0.getTop() - childAt.getMeasuredHeight();
                                    M = gl.M(1.0f);
                                    i9 += M;
                                } else {
                                    as1 as1Var = ov1Var.a0;
                                    if (as1Var != null && (childAt == as1Var.D2 || childAt == as1Var.C2)) {
                                        i9 = zo8.B(7.0f, ayVar.e(), i9);
                                        i6 -= gl.M(3.0f);
                                    } else if (childAt == ov1Var.L2) {
                                        i9 = zo8.B(7.0f, ayVar.e(), i9);
                                    } else if (as1Var != null && childAt == as1Var.f1) {
                                        i9 = zo8.B(9.0f, ayVar.e(), i9);
                                    } else if (childAt == ov1Var.A0 || childAt == ov1Var.y0 || childAt == ov1Var.m3 || childAt == ov1Var.n3 || childAt == ov1Var.o3) {
                                        i10 = ov1Var.Za;
                                    } else if (childAt != ov1Var.R) {
                                        aVar = ((e) ov1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (ov1Var.isInPreviewMode()) {
                                                M = gl.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == ov1Var.K8) {
                                            aVar2 = ((e) ov1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != ov1Var.q3 && childAt != ov1Var.r3 && childAt != ov1Var.x0) {
                                            if (childAt instanceof b97) {
                                                i9 = gl.m;
                                            } else if (childAt != ov1Var.V) {
                                                if (childAt != ov1Var.c4) {
                                                }
                                            }
                                        }
                                    } else if (as1Var.a1()) {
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
                    g = (measuredWidth - ov1Var.Hb) - measuredWidth2;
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
        qr1 qr1Var = ov1Var.n3;
        if (qr1Var != null) {
            qr1Var.setBackgroundHeight(getMeasuredHeight());
        }
        ov1Var.N7();
        ov1Var.P7();
        ov1Var.ud(false, false);
        R();
        ov1Var.F5();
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
        h31 h31Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        er1 er1Var;
        r7 r7Var;
        a aVar7;
        r7 r7Var2;
        q6 q6Var;
        a aVar8;
        r7 r7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ov1 ov1Var = this.D0;
        ay ayVar = ov1Var.w;
        int i7 = (size - ov1Var.Gb) - ov1Var.Hb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        b25 b25Var = ov1Var.N.a;
        if (b25Var instanceof c25) {
            ((c25) b25Var).b(i7, size2);
        }
        int i8 = 0;
        if (this.o0 != i7) {
            ov1Var.T4 = false;
            this.o0 = makeMeasureSpec;
            z4 = ((e) ov1Var).inPreviewMode;
            if (z4 || (user = ov1Var.f) == null || !user.self) {
                ov1Var.ja = false;
            } else {
                era titleTextView = ov1Var.p1.getTitleTextView();
                if (i7 - gl.M(152.0f) > gl.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !ov1Var.ka;
                    ov1Var.ja = z5;
                    if (!z5 || ov1Var.ka || rgc.x(ov1Var.f)) {
                        er1Var = ov1Var.p1;
                        if (er1Var != null && er1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) ov1Var.p1.getLayoutParams()).rightMargin = gl.M(ov1Var.g4 != 3 && ((r7Var = ov1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        er1 er1Var2 = ov1Var.p1;
                        if (er1Var2 != null && er1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) ov1Var.p1.getLayoutParams()).rightMargin = gl.M(52.0f);
                        }
                    }
                    if (ov1Var.ja) {
                        r7 r7Var4 = ov1Var.j0;
                        if (r7Var4 != null) {
                            r7Var4.S(40);
                        }
                        r7 r7Var5 = ov1Var.p0;
                        if (r7Var5 != null) {
                            r7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) ov1Var).actionBar;
                        if (!aVar8.o0 && (r7Var3 = ov1Var.p0) != null) {
                            r7Var3.setVisibility(0);
                        }
                        r7 r7Var6 = ov1Var.j0;
                        if (r7Var6 != null) {
                            r7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) ov1Var).actionBar;
                    if (!aVar7.o0 && (q6Var = ov1Var.q0) != null) {
                        q6Var.e((ov1Var.ka || ov1Var.ja) ? 8 : 0);
                    }
                    r7Var2 = ov1Var.j0;
                    if (r7Var2 != null) {
                        TLRPC.UserFull userFull = ov1Var.t8;
                        if (ov1Var.ka) {
                            r7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            r7Var2.S(32);
                        }
                    }
                    ov1Var.T4 = false;
                } else {
                    ov1Var.ja = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            er1Var = ov1Var.p1;
            if (er1Var != null) {
                ((ViewGroup.MarginLayoutParams) ov1Var.p1.getLayoutParams()).rightMargin = gl.M(ov1Var.g4 != 3 && ((r7Var = ov1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (ov1Var.ja) {
            }
            aVar7 = ((e) ov1Var).actionBar;
            if (!aVar7.o0) {
                q6Var.e((ov1Var.ka || ov1Var.ja) ? 8 : 0);
            }
            r7Var2 = ov1Var.j0;
            if (r7Var2 != null) {
            }
            ov1Var.T4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) ov1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) ov1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) ov1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + ov1Var.Na >= gl.M(20.0f);
        if (this.n0 != size2) {
            Q();
        }
        int keyboardHeight = getKeyboardHeight();
        if (ov1Var.Oa > 0 && keyboardHeight <= gl.M(20.0f)) {
            i3 = ov1Var.Oa;
            ov1Var.Na = i3;
        } else if (keyboardHeight <= gl.M(20.0f)) {
            i3 = ov1Var.a0.U0() ? ov1Var.a0.getEmojiPadding() : 0;
            ov1Var.Na = i3;
        } else {
            ov1Var.Na = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + ov1Var.Na >= gl.M(20.0f);
        if (MediaController.z().v0 != null && MediaController.z().v0.g4() && z6 != z7) {
            for (int i9 = 0; i9 < ov1Var.A0.getChildCount(); i9++) {
                View childAt = ov1Var.A0.getChildAt(i9);
                if (childAt instanceof yc2) {
                    z77 messageObject = ((yc2) childAt).getMessageObject();
                    if (messageObject.g4() && MediaController.z().H(messageObject)) {
                        ov1Var.A0.getClass();
                        int S = RecyclerView.S(childAt);
                        if (S >= 0) {
                            ov1Var.C0.h1(S, (int) (((((ov1Var.A0.getMeasuredHeight() - ov1Var.R9) - ov1Var.ab) + ((this.f + ov1Var.Na) - r1)) - (z7 ? gl.u : gl.c3(ov1Var.e8(), ov1Var.T7()))) / 2.0f), false);
                            ov1Var.D0.g(S);
                            this.I.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(ov1Var.a0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) ov1Var).inPreviewMode;
                            if (!z || ov1Var.ob) {
                                this.m0 = 0;
                            } else {
                                this.m0 = ov1Var.a0.getMeasuredHeight();
                            }
                            ov1Var.Za = 0;
                            ov1Var.ab = 0;
                            if (wja.f() && !ov1Var.ob && ov1Var.H != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = ov1Var.I;
                                ov1Var.Za = i11;
                                ov1Var.ab = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != ov1Var.a0) {
                                    aVar4 = ((e) ov1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (a0(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == ov1Var.A0 || childAt2 == ov1Var.y0 || (childAt2 instanceof rrb)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), ov1Var.Za + size2 + ov1Var.ab), TLObject.FLAG_30));
                                        } else if (childAt2 == ov1Var.R) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = gl.M(10.0f);
                                            int i13 = i10 - this.m0;
                                            z3 = ((e) ov1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, gl.M((ov1Var.a0.a1() ? 48 : i8) + 2) + (i13 - (z3 ? gl.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == ov1Var.q3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            ov1Var.q3.setInternalPadding(gl.M(12.0f) + ayVar.e() + ((int) ov1Var.td));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == ov1Var.r3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - ayVar.e()) - ((int) ov1Var.td)) - gl.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == ov1Var.f1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (ov1Var.a0.V0(childAt2)) {
                                            yy1 yy1Var = ov1Var.a0.w2;
                                            if (childAt2 == yy1Var && yy1Var != null) {
                                                i12 = yy1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) ov1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.m0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, gl.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (gl.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.m0) + measuredHeight) - gl.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, gl.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            sr1 sr1Var = ov1Var.X1;
                                            if (childAt2 == sr1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sr1Var.getLayoutParams();
                                                v47 adapter = ov1Var.X1.getAdapter();
                                                if (adapter.x0 == null || adapter.i0) {
                                                    ov1Var.X1.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    ov1Var.X1.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == ov1Var.w9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + ov1Var.Za;
                                                if (keyboardHeight <= gl.M(20.0f) || getLayoutParams().height >= 0 || ov1Var.ob) {
                                                    du1 du1Var = ov1Var.w9;
                                                    du1Var.d0 = 0;
                                                    du1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    du1 du1Var2 = ov1Var.w9;
                                                    du1Var2.d0 = keyboardHeight;
                                                    du1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof b97) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - gl.m) - gl.n, TLObject.FLAG_30));
                                            } else if (childAt2 == ov1Var.g2) {
                                                aVar5 = ((e) ov1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) ov1Var).actionBar;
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
                            if (ov1Var.S4) {
                                ov1Var.T4 = true;
                                ov1Var.N7();
                                ov1Var.P7();
                                ov1Var.S4 = false;
                                jr1 jr1Var = ov1Var.A0;
                                jr1Var.measure(View.MeasureSpec.makeMeasureSpec(jr1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ov1Var.A0.getMeasuredHeight(), TLObject.FLAG_30));
                                ov1Var.T4 = false;
                            }
                            i5 = ov1Var.N4;
                            if (i5 != -1) {
                                gl.d3(new yd((Object) this, i5, (byte) 20));
                                ov1Var.N4 = -1;
                            }
                            h31Var = h31.x;
                            if (h31Var != null && ov1Var.Wc != null) {
                                h31Var.l();
                            }
                            ov1Var.e5();
                            this.n0 = size2;
                        }
                    }
                }
            }
        }
        sx1 sx1Var = ov1Var.a0.M4;
        gl.r(sx1Var);
        sx1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(ov1Var.a0, makeMeasureSpec, 0, i2, 0);
        z = ((e) ov1Var).inPreviewMode;
        if (z) {
        }
        this.m0 = 0;
        ov1Var.Za = 0;
        ov1Var.ab = 0;
        if (wja.f()) {
            int i112 = ov1Var.I;
            ov1Var.Za = i112;
            ov1Var.ab = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (ov1Var.S4) {
        }
        i5 = ov1Var.N4;
        if (i5 != -1) {
        }
        h31Var = h31.x;
        if (h31Var != null) {
            h31Var.l();
        }
        ov1Var.e5();
        this.n0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ov1 ov1Var = this.D0;
        fl0.d(ov1Var.R8, ov1Var.fragmentView);
        ov1Var.S8.d();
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
        ov1 ov1Var = this.D0;
        ov1Var.U9 = i2;
        ov1Var.N7();
        ov1Var.P7();
    }

    @Override // wra
    public final void K() {
    }

    @Override // wra
    public final void V() {
    }

    @Override // wra
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
