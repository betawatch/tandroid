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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uu1 extends kua {
    public int T;
    public int U;
    public int V;
    public final ArrayList W;
    public final ArrayList a0;
    public final ArrayList b0;
    public final ArrayList c0;
    public Paint d0;
    public int e0;
    public final su1 f0;
    public final su1 g0;
    public final RectF h0;
    public float i0;
    public float j0;
    public long k0;
    public boolean l0;
    public ColorDrawable m0;
    public final /* synthetic */ gw1 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [su1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [su1] */
    public uu1(gw1 gw1Var, Context context, fp5 fp5Var) {
        super(context, fp5Var);
        this.n0 = gw1Var;
        final byte b = 0;
        this.T = 0;
        this.W = new ArrayList();
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.f0 = new hn5(this) { // from class: su1
            public final /* synthetic */ uu1 b;

            {
                this.b = this;
            }

            @Override // hn5
            public final void a(imb imbVar, RectF rectF) {
                byte b2 = b;
                imbVar.b = true;
            }

            @Override // hn5
            public final void f(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        gw1 gw1Var2 = this.b.n0;
                        if (gw1Var2.A0.e1() && gw1Var2.A0.getOverScrollMode() != 2) {
                            gw1Var2.A0.f(canvas, rectF);
                            break;
                        } else {
                            gw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = gw1Var2.A0.getChildCount();
                                cs1 cs1Var = gw1Var2.A0;
                                if (i >= childCount) {
                                    cs1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = cs1Var.getChildAt(i);
                                    if (!gw1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof qd2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            qd2 qd2Var = (qd2) childAt;
                                            if (qd2Var.K0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, qd2Var.V);
                                                qd2Var.L0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            gw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (qd2Var.k2()) {
                                                canvas.save();
                                                canvas.translate(qd2Var.getX(), qd2Var.getY());
                                                qd2Var.h1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof km1;
                                            cs1 cs1Var2 = gw1Var2.A0;
                                            if (z) {
                                                cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((km1) childAt).K(canvas);
                                                canvas.restore();
                                            } else {
                                                cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        uu1 uu1Var = this.b;
                        gw1 gw1Var3 = uu1Var.n0;
                        RectF rectF2 = uu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, uu1Var.getWidth(), uu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = gw1Var3.Dd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, svb.l0(svb.r1(f * 0.85f, gw1Var3.getThemedColor(svb.d6))));
                            }
                            yl0.b(uu1Var.f0, canvas, rectF, gw1Var3.A0, uu1Var, i2);
                            xu xuVar = gw1Var3.a4;
                            if (xuVar != null) {
                                yl0.b(xuVar, canvas, rectF, xuVar, uu1Var, i3);
                            }
                            os1 os1Var = gw1Var3.F1;
                            if (os1Var != null && os1Var.getVisibility() == 0) {
                                int childCount2 = gw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = gw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof ow1) && childAt2.getVisibility() == 0) {
                                        uu1 uu1Var2 = ((ow1) childAt2).a.m1;
                                        yl0.a(uu1Var2.g0, canvas, rectF, uu1Var2, uu1Var);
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
        this.g0 = new hn5(this) { // from class: su1
            public final /* synthetic */ uu1 b;

            {
                this.b = this;
            }

            @Override // hn5
            public final void a(imb imbVar, RectF rectF) {
                byte b22 = b2;
                imbVar.b = true;
            }

            @Override // hn5
            public final void f(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        gw1 gw1Var2 = this.b.n0;
                        if (gw1Var2.A0.e1() && gw1Var2.A0.getOverScrollMode() != 2) {
                            gw1Var2.A0.f(canvas, rectF);
                            break;
                        } else {
                            gw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = gw1Var2.A0.getChildCount();
                                cs1 cs1Var = gw1Var2.A0;
                                if (i >= childCount) {
                                    cs1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = cs1Var.getChildAt(i);
                                    if (!gw1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof qd2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            qd2 qd2Var = (qd2) childAt;
                                            if (qd2Var.K0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, qd2Var.V);
                                                qd2Var.L0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            gw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (qd2Var.k2()) {
                                                canvas.save();
                                                canvas.translate(qd2Var.getX(), qd2Var.getY());
                                                qd2Var.h1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof km1;
                                            cs1 cs1Var2 = gw1Var2.A0;
                                            if (z) {
                                                cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((km1) childAt).K(canvas);
                                                canvas.restore();
                                            } else {
                                                cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        uu1 uu1Var = this.b;
                        gw1 gw1Var3 = uu1Var.n0;
                        RectF rectF2 = uu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, uu1Var.getWidth(), uu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = gw1Var3.Dd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, svb.l0(svb.r1(f * 0.85f, gw1Var3.getThemedColor(svb.d6))));
                            }
                            yl0.b(uu1Var.f0, canvas, rectF, gw1Var3.A0, uu1Var, i2);
                            xu xuVar = gw1Var3.a4;
                            if (xuVar != null) {
                                yl0.b(xuVar, canvas, rectF, xuVar, uu1Var, i3);
                            }
                            os1 os1Var = gw1Var3.F1;
                            if (os1Var != null && os1Var.getVisibility() == 0) {
                                int childCount2 = gw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = gw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof ow1) && childAt2.getVisibility() == 0) {
                                        uu1 uu1Var2 = ((ow1) childAt2).a.m1;
                                        yl0.a(uu1Var2.g0, canvas, rectF, uu1Var2, uu1Var);
                                    }
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.h0 = new RectF();
        this.I = new tu1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        gw1 gw1Var = this.n0;
        gw1Var.m1.setTranslationY(f);
        aVar = ((e) gw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        mt1 mt1Var = gw1Var.Vb;
        if (mt1Var != null) {
            mt1Var.setTranslationY(gw1Var.D1 != null ? r2.getCurrentHeight() : 0);
        }
        uk5 uk5Var = gw1Var.L1;
        if (uk5Var != null) {
            uk5Var.setTranslationY(0.0f);
        }
        uk5 uk5Var2 = gw1Var.K1;
        if (uk5Var2 != null) {
            uk5Var2.setTranslationY(0.0f);
        }
        gw1Var.f1.setTranslationY(0.0f);
        gw1Var.R.setTranslationY(0.0f);
        gw1Var.V9 = 0.0f;
        gw1Var.W9 = 0.0f;
        gw1Var.m1.setBackgroundTranslation(0);
        r rVar = gw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        e91 e91Var = gw1Var.N2;
        if (e91Var != null) {
            am0 am0Var = (am0) e91Var.b;
            am0Var.u = 0.0f;
            am0Var.d.invalidate();
        }
        gw1Var.setFragmentPanTranslationOffset(0);
        gw1Var.N7();
    }

    @Override // kua
    public final boolean H() {
        return false;
    }

    @Override // kua
    public final boolean I() {
        return false;
    }

    @Override // kua
    public final int J() {
        j51 j51Var = this.n0.Y1;
        if (j51Var == null || !j51Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // kua
    public final void N(Drawable drawable) {
        gw1 gw1Var = this.n0;
        k3d k3dVar = gw1Var.Y;
        l35 c = k3dVar.c(drawable);
        float B = ul.B(k3dVar.b(c));
        float B2 = ul.B(k3dVar.a(c));
        gw1Var.Bc = B <= 0.721f;
        gw1Var.Cc = B2 <= 0.9f;
        gw1Var.N.a = c;
        q35 q35Var = gw1Var.J;
        if (q35Var != null) {
            Iterator it = q35Var.w.iterator();
            while (it.hasNext()) {
                jm0 jm0Var = ((lm0) it.next()).j0;
                if (jm0Var != null) {
                    jm0Var.h = true;
                }
            }
        }
        q35 q35Var2 = gw1Var.K;
        if (q35Var2 != null) {
            Iterator it2 = q35Var2.w.iterator();
            while (it2.hasNext()) {
                jm0 jm0Var2 = ((lm0) it2.next()).j0;
                if (jm0Var2 != null) {
                    jm0Var2.h = true;
                }
            }
        }
        p02 p02Var = gw1Var.Z;
        if (p02Var != null) {
            p02Var.setOverlayColor(gw1Var.T7() ? gw1Var.getThemedColor(svb.va) : 0);
            gw1Var.Z.invalidate();
        }
        tb2 tb2Var = gw1Var.U;
        if (tb2Var != null) {
            tb2Var.invalidate();
        }
        gw1Var.m1.invalidate();
        Iterator it3 = gw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        gw1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, qd2 qd2Var, int i) {
        int save = canvas.save();
        gw1 gw1Var = this.n0;
        float x = qd2Var.getX() + gw1Var.A0.getLeft();
        float y = qd2Var.getY() + gw1Var.A0.getY() + qd2Var.getPaddingTop();
        float alpha = qd2Var.a() ? qd2Var.getAlpha() : 1.0f;
        canvas.clipRect(gw1Var.A0.getLeft(), f, gw1Var.A0.getRight(), ((((gw1Var.A0.getY() + gw1Var.A0.getMeasuredHeight()) - gw1Var.ab) - gw1Var.w.e()) - gw1Var.xd) - ul.M(9.0f));
        canvas.translate(x, y);
        qd2Var.setInvalidatesParent(true);
        if (i == 0) {
            qd2Var.z1(alpha, canvas, true);
        } else if (i == 1) {
            qd2Var.g1(canvas, alpha);
        } else if (i == 2) {
            qd2Var.P0(alpha, canvas, qd2Var.getCurrentPosition() != null && (qd2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = qd2Var.getCurrentPosition() != null && (qd2Var.getCurrentPosition().l & 1) == 0;
            qd2Var.U0(canvas, alpha);
            if (!z) {
                qd2Var.p1(canvas, alpha, null);
            }
        } else if (i == 4 && ((qd2Var.getCurrentPosition() == null || (qd2Var.getCurrentPosition().l & 1) != 0) && gw1Var.e9 != null)) {
            float f2 = (gw1Var.Z8 * gw1Var.c9) / 0.2f;
            canvas.save();
            qd2Var.t1(canvas, gw1Var.e9, f2, gw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            qd2Var.u1(this, canvas, gw1Var.f9, gw1Var.e9, f2);
            canvas.restore();
        }
        qd2Var.setInvalidatesParent(false);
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
    public final boolean T(Canvas canvas, View view, long j) {
        e91 e91Var;
        a aVar;
        k97 k97Var;
        boolean z;
        boolean z2;
        ws1 ws1Var;
        k97 k97Var2;
        r rVar;
        a aVar2;
        a aVar3;
        gw1 gw1Var = this.n0;
        boolean z3 = false;
        if ((gw1Var.b9 == null && gw1Var.la.a.size() <= 0) || (view != gw1Var.y1 && view != gw1Var.m3 && view != gw1Var.n3 && view != gw1Var.L9 && view != gw1Var.wa && view != gw1Var.t2 && view != null && view != gw1Var.N3 && view != gw1Var.O3)) {
            if ((view != gw1Var.N3 || !PhotoViewer.r0().V0()) && (!gw1Var.ra || view != gw1Var.A0)) {
                if (gw1Var.Ja) {
                    aVar3 = ((e) gw1Var).actionBar;
                }
                if (view != gw1Var.q3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (e91Var = gw1Var.N2) != null && e91Var.a() && gw1Var.N2.getTag() != null) {
                            aVar = ((e) gw1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        k97Var = MediaController.z().v0;
                        if (k97Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == gw1Var.K8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) gw1Var).actionBar;
                    } else {
                        if (view != gw1Var.A0) {
                            if (view != gw1Var.U) {
                            }
                        }
                        k97Var = MediaController.z().v0;
                        if (k97Var == null && k97Var.T == 0) {
                            z = k97Var.h4();
                            if (z || k97.L4(k97Var.k)) {
                                z2 = true;
                                if (view == gw1Var.K8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-gw1Var.ma) - (gw1Var.ta != 0.0f ? (gw1Var.A0.getMeasuredHeight() - gw1Var.ma) * gw1Var.ta : 0.0f));
                                    if (k97Var != null && k97Var.D == 5) {
                                        if (svb.k3 != null && gw1Var.M8.d) {
                                            int x = ((int) view.getX()) - ul.M(3.0f);
                                            int y = ((int) view.getY()) - ul.M(2.0f);
                                            canvas.save();
                                            canvas.scale(gw1Var.K8.getScaleX(), gw1Var.K8.getScaleY(), view.getX(), view.getY());
                                            svb.k3.setAlpha(yt7.d4);
                                            svb.k3.setBounds(x, y, ul.M(6.0f) + ul.d3(gw1Var.e8(), gw1Var.T7()) + x, ul.M(6.0f) + ul.d3(gw1Var.e8(), gw1Var.T7()) + y);
                                            svb.k3.draw(canvas);
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-ul.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == gw1Var.U && (rVar = gw1Var.q3) != null && rVar.getVisibility() == 0) {
                                    super.drawChild(canvas, gw1Var.q3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == gw1Var.A0 && k97Var.D != 5 && (ws1Var = gw1Var.K8) != null && ws1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-gw1Var.ma) - (gw1Var.ta != 0.0f ? (gw1Var.A0.getMeasuredHeight() - gw1Var.ma) * gw1Var.ta : 0.0f)) + gw1Var.na);
                                    super.drawChild(canvas, gw1Var.K8, j);
                                    if (gw1Var.L8 != null) {
                                        canvas.save();
                                        canvas.translate(gw1Var.L8.getX(), gw1Var.A0.getY() + gw1Var.L8.getTop());
                                        qd2 qd2Var = gw1Var.L8;
                                        if (z) {
                                            qd2Var.s1(canvas);
                                            invalidate();
                                            gw1Var.L8.invalidate();
                                        } else {
                                            qd2Var.i1(canvas);
                                            qd2 qd2Var2 = gw1Var.L8;
                                            if (!qd2Var2.V9 && ((k97Var2 = qd2Var2.S5) == null || k97Var2.D != 27)) {
                                                qd2Var2.z1(qd2Var2.getAlpha(), canvas, true);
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
                        if (view == gw1Var.K8) {
                        }
                    }
                }
            }
            return true;
        }
        return z3;
    }

    public final boolean U(View view) {
        if (view == this.M) {
            return true;
        }
        gw1 gw1Var = this.n0;
        return view == gw1Var.N2 || view == gw1Var.F1 || view == gw1Var.L9 || view == gw1Var.Z || view == gw1Var.Z3 || view == gw1Var.n0 || (view instanceof jta);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        gw1 gw1Var = this.n0;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var == null || view != ts1Var.n0) {
            super.addView(view, i, layoutParams);
        } else {
            p02 p02Var = gw1Var.Z;
            int indexOfChild = p02Var != null ? indexOfChild(p02Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        ts1 ts1Var2 = gw1Var.a0;
        if (ts1Var2 != null && view == ts1Var2.n0) {
            dq0 dq0Var = (dq0) view;
            dq0Var.setBackgroundDrawable(gw1Var.L.c(dq0Var.c, gw1Var.E, false));
        }
        ts1 ts1Var3 = gw1Var.a0;
        if (ts1Var3 == null || view != (lVar = ts1Var3.D2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(gw1Var.L);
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
        uu1 uu1Var;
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
        km1 km1Var;
        f97 f97Var;
        qd2 qd2Var;
        c97 c97Var;
        f97 f97Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        qd2 qd2Var2;
        ArrayList arrayList6;
        uy uyVar;
        boolean z;
        float f6;
        float f7;
        boolean z2;
        ls1 ls1Var;
        float f8;
        float f9;
        ts1 ts1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        float f14;
        float f15;
        View view2;
        c97 c97Var2;
        Integer num;
        float f16;
        uu1 uu1Var2;
        xb9 xb9Var;
        km1 km1Var2;
        float f17;
        nvb nvbVar;
        float f18;
        km1 km1Var3;
        float f19;
        float f20;
        View view3;
        Canvas canvas5;
        xy1 xy1Var;
        qd2 qd2Var3;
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
        es1 es1Var;
        uu1 uu1Var3 = this;
        gw1 gw1Var = uu1Var3.n0;
        uy uyVar2 = gw1Var.w;
        ArrayList arrayList7 = gw1Var.F6;
        gw1Var.a0.U2();
        gw1Var.Sc();
        if (gw1Var.Qa || ((es1Var = gw1Var.B0) != null && es1Var.k())) {
            gw1Var.Qa = false;
            gw1Var.ed();
        }
        gw1Var.xd(false, false);
        gw1Var.gd();
        uk5 uk5Var = gw1Var.v2;
        if (uk5Var != null && uk5Var.W) {
            uk5Var.z();
        }
        uk5 uk5Var2 = gw1Var.x2;
        if (uk5Var2 != null && uk5Var2.W) {
            uk5Var2.z();
        }
        float f22 = 0.2f;
        float f23 = 2.0f;
        if (gw1Var.Ja) {
            aVar10 = ((e) gw1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), uu1Var3.getMeasuredWidth(), uu1Var3.getMeasuredHeight(), (int) (gw1Var.Ka * 255.0f), 31);
            float f24 = (gw1Var.Ka * 0.2f) + 0.8f;
            canvas2.scale(f24, f24, uu1Var3.getMeasuredWidth() / 2.0f, uu1Var3.getMeasuredHeight() / 2.0f);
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
            qd2 qd2Var4 = (qd2) arrayList7.get(i9);
            g97 g97Var = qd2Var4.getMessageObject().N1;
            if (g97Var != null) {
                canvas2.save();
                aVar7 = ((e) gw1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) gw1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) gw1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    ft1 ft1Var = gw1Var.D1;
                    int currentHeight = measuredHeight + (ft1Var != null ? ft1Var.getCurrentHeight() : 0);
                    qs1 qs1Var = gw1Var.E1;
                    int currentHeight2 = currentHeight + (qs1Var != null ? qs1Var.getCurrentHeight() : 0);
                    z4 = ((e) gw1Var).inPreviewMode;
                    i7 = currentHeight2 + (z4 ? ul.m : 0);
                } else {
                    i7 = 0;
                }
                f21 = f23;
                canvas2.clipRect(0.0f, i7 + gw1Var.S9, uu1Var3.getWidth(), uu1Var3.getHeight());
                ImageReceiver photoImage = qd2Var4.getPhotoImage();
                qd2Var4.getLocationInWindow(ul.R);
                int topViewEnterProgress = (int) ((gw1Var.a0.getTopViewEnterProgress() * ul.M(48.0f)) + ((int) ez6.B(1.0f, g97Var.g, qd2Var4.getTranslationY(), r8[1])));
                boolean z5 = g97Var.h;
                float f25 = g97Var.e;
                float f26 = g97Var.b;
                float f27 = topViewEnterProgress;
                if (z5) {
                    canvas2.translate(f25, ul.T1(f26, f27, g97Var.g));
                } else {
                    canvas2.translate(f25, ul.T1(f26, photoImage.s() + f27, g97Var.g));
                }
                float f28 = g97Var.d;
                canvas2.scale(f28, f28);
                if (!g97Var.h) {
                    canvas2.translate(-photoImage.r(), -photoImage.s());
                }
                qd2Var4.setTimeAlpha(g97Var.f);
                qd2Var4.draw(canvas2);
                canvas2.restore();
            } else {
                f21 = f23;
            }
            i9++;
            f23 = f21;
        }
        float f29 = f23;
        if (gw1Var.e9 == null || gw1Var.b9 == null) {
            if (gw1Var.V8 != null) {
                gw1Var.W8.reset();
                float measuredWidth = uu1Var3.getMeasuredWidth() / gw1Var.T8.getWidth();
                gw1Var.W8.postScale(measuredWidth, measuredWidth);
                gw1Var.U8.setLocalMatrix(gw1Var.W8);
                gw1Var.V8.setAlpha((int) (gw1Var.d9 * 255.0f));
                if (gw1Var.V8.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, uu1Var3.getMeasuredWidth(), uu1Var3.getMeasuredHeight(), gw1Var.V8);
                }
            } else {
                gw1Var.X8.setAlpha((int) (gw1Var.Z8 * 255.0f * (gw1Var.b9 != null ? gw1Var.c9 : 1.0f)));
                if (gw1Var.X8.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, uu1Var3.getMeasuredWidth(), uu1Var3.getMeasuredHeight(), gw1Var.X8);
                }
            }
        }
        if (gw1Var.e9 != null && gw1Var.g9) {
            uu1Var3.invalidate();
        }
        View view4 = gw1Var.b9;
        if (view4 != null) {
            if (view4 == gw1Var.y1) {
                float f30 = gw1Var.c9;
                if (f30 < 1.0f) {
                    gw1Var.X8.setAlpha((int) ((1.0f - f30) * gw1Var.Z8 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, uu1Var3.getMeasuredWidth(), uu1Var3.getMeasuredHeight(), gw1Var.X8);
                } else {
                    canvas3 = canvas;
                }
                uu1Var = uu1Var3;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
                i3 = 1;
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (gw1Var.c9 < 1.0f) {
                    canvas3 = canvas;
                    i6 = 1;
                    canvas3.saveLayerAlpha(gw1Var.b9.getLeft(), gw1Var.b9.getTop(), gw1Var.b9.getRight(), gw1Var.b9.getBottom(), (int) (gw1Var.c9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                    i6 = 1;
                }
                canvas3.translate(gw1Var.b9.getLeft(), gw1Var.b9.getTop());
                View view5 = gw1Var.b9;
                aVar6 = ((e) gw1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(gw1Var.b9.getX() - gw1Var.b9.getLeft(), 0.0f);
                    float measuredWidth2 = gw1Var.b9.getMeasuredWidth() / f29;
                    float measuredHeight2 = gw1Var.b9.getMeasuredHeight() / f29;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, gw1Var.Y8);
                }
                gw1Var.b9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f31 = gw1Var.c9;
                if (f31 < 1.0f) {
                    gw1Var.X8.setAlpha((int) ((1.0f - f31) * gw1Var.Z8 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, uu1Var3.getMeasuredWidth(), uu1Var3.getMeasuredHeight(), gw1Var.X8);
                }
                uu1Var = uu1Var3;
                i3 = i6;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
            } else {
                canvas3 = canvas;
                float y = ((gw1Var.A0.getY() + gw1Var.R9) - gw1Var.T9) - ul.M(4.0f);
                View view6 = gw1Var.b9;
                f97 currentMessagesGroup = view6 instanceof qd2 ? ((qd2) view6).getCurrentMessagesGroup() : null;
                int childCount = gw1Var.A0.getChildCount();
                int i10 = 0;
                boolean z6 = false;
                while (true) {
                    arrayList = uu1Var3.b0;
                    float f32 = f22;
                    arrayList2 = uu1Var3.a0;
                    arrayList3 = uu1Var3.W;
                    f4 = f2;
                    arrayList4 = uu1Var3.c0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = gw1Var.A0.getChildAt(i10);
                    if (childAt instanceof qd2) {
                        qd2Var = (qd2) childAt;
                        f97Var = qd2Var.getCurrentMessagesGroup();
                        c97Var = qd2Var.getCurrentPosition();
                        km1Var = null;
                    } else {
                        km1Var = childAt instanceof km1 ? (km1) childAt : null;
                        f97Var = null;
                        qd2Var = null;
                        c97Var = null;
                    }
                    float f33 = y;
                    if ((childAt == gw1Var.b9 || (currentMessagesGroup != null && currentMessagesGroup == f97Var)) && childAt.getAlpha() != f4) {
                        if (z6 || qd2Var == null || currentMessagesGroup == null) {
                            f97Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            qd2Var2 = qd2Var;
                            arrayList6 = arrayList4;
                            uyVar = uyVar2;
                            z = true;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            e97 e97Var = currentMessagesGroup.m;
                            f97Var2 = currentMessagesGroup;
                            qd2 qd2Var5 = e97Var.m;
                            i4 = childCount;
                            if (qd2Var5 != null) {
                                float T1 = qd2Var5.T1(true);
                                float f34 = e97Var.a + T1 + e97Var.e;
                                float f35 = e97Var.b + e97Var.f;
                                float f36 = e97Var.c + T1 + e97Var.g;
                                float f37 = f35;
                                float f38 = e97Var.d + e97Var.h;
                                if (!e97Var.j) {
                                    f37 = e97Var.m.getTranslationY() + f37;
                                    f38 = e97Var.m.getTranslationY() + f38;
                                }
                                float M = f37 < (gw1Var.R9 - ((float) gw1Var.T9)) - ((float) ul.M(20.0f)) ? (gw1Var.R9 - gw1Var.T9) - ul.M(20.0f) : f37;
                                view = childAt;
                                float M2 = f38 > ((float) (ul.M(20.0f) + gw1Var.A0.getMeasuredHeight())) ? ul.M(20.0f) + gw1Var.A0.getMeasuredHeight() : f38;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        qd2Var3 = qd2Var;
                                        z3 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    k97 k97Var = (k97) arrayList8.get(i11);
                                    int i13 = i11;
                                    if (gw1Var.o6[k97.B0(k97Var.k) == gw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(k97Var.f1()) < 0) {
                                        qd2Var3 = qd2Var;
                                        z3 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - uyVar2.e()) - gw1Var.xd) - ul.M(9.0f);
                                ls1 ls1Var2 = gw1Var.X1;
                                float d = measuredHeight3 - (ls1Var2 != null ? ls1Var2.d() : f4);
                                ls1 ls1Var3 = gw1Var.X1;
                                canvas3.clipRect(f4, f33 + (ls1Var3 != null ? ls1Var3.e() : f4), getMeasuredWidth(), d);
                                canvas3.translate(f4, gw1Var.A0.getY());
                                boolean z7 = e97Var.k;
                                boolean z8 = e97Var.l;
                                arrayList6 = arrayList4;
                                uyVar = uyVar2;
                                qd2Var2 = qd2Var3;
                                z = true;
                                f6 = 1.0f;
                                e97Var.m.J0(canvas, (int) f34, (int) M, (int) f36, (int) M2, z7, z8, z3, 0);
                                canvas.restore();
                                z2 = true;
                                if (qd2Var2 != null && qd2Var2.getPhotoImage().F()) {
                                    invalidate();
                                }
                                float left = gw1Var.A0.getLeft();
                                float right = gw1Var.A0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - uyVar.e()) - gw1Var.xd) - gw1Var.t7(z8c.c)) - ul.M(f7);
                                ls1Var = gw1Var.X1;
                                if (ls1Var == null) {
                                    float max = Math.max(0.0f, ls1Var.e());
                                    f9 = Math.max(0.0f, gw1Var.X1.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                ts1Var = gw1Var.a0;
                                if (ts1Var != null && (xy1Var = ts1Var.n0) != null) {
                                    f9 = Math.max(f9, !xy1Var.f ? 0.0f : Math.max(0.0f, xy1Var.getMeasuredHeight() - (xy1Var.c.getTranslationY() + xy1Var.e)));
                                }
                                float f39 = f33 + f8;
                                float f40 = measuredHeight4 - f9;
                                if (qd2Var2 != null || !qd2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + gw1Var.A0.getLeft());
                                    f39 = Math.max(f39, view.getY() + gw1Var.A0.getY());
                                    right = Math.min(right, view.getX() + gw1Var.A0.getLeft() + view.getMeasuredWidth());
                                    f40 = Math.min(f40, view.getY() + gw1Var.A0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f40;
                                f11 = f39;
                                float f41 = right;
                                float max2 = Math.max(left, gw1Var.n7());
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
                                    if (qd2Var2 != null) {
                                        qd2Var2.setInvalidatesParent(z);
                                        qd2Var2.setScrimReaction(gw1Var.e9);
                                    } else if (km1Var != null) {
                                        km1Var.setInvalidatesParent(z);
                                        km1Var.setScrimReaction(gw1Var.e9);
                                    }
                                    canvas4.clipRect(f14, f12, f15, f13);
                                    canvas4.translate(view.getX() + gw1Var.A0.getLeft(), view.getY() + gw1Var.A0.getY());
                                    if (qd2Var2 != null && f97Var2 == null && qd2Var2.K0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, qd2Var2.getPaddingTop());
                                        qd2Var2.L0(canvas4, z, false);
                                        canvas4.restore();
                                    }
                                    if (qd2Var2 != null && f97Var2 == null) {
                                        qd2Var2.a1(canvas4, gw1Var.d9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (qd2Var2 != null && qd2Var2.k2()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, qd2Var2.getPaddingTop());
                                        qd2Var2.h1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (km1Var != null) {
                                        km1Var.K(canvas4);
                                    }
                                    canvas4.restore();
                                    if (qd2Var2 != null) {
                                        qd2Var2.setInvalidatesParent(false);
                                        qd2Var2.setScrimReaction(null);
                                    } else if (km1Var != null) {
                                        km1Var.setInvalidatesParent(false);
                                        km1Var.setScrimReaction(null);
                                    }
                                } else {
                                    canvas4 = canvas;
                                    f12 = f11;
                                    f13 = f10;
                                    f14 = max2;
                                    f15 = f41;
                                    view2 = view;
                                }
                                c97Var2 = c97Var;
                                if (c97Var2 != null) {
                                    if (qd2Var2 != null) {
                                    }
                                    num = gw1Var.e9;
                                    if (num == null && qd2Var2 != null && f97Var2 == null) {
                                        if (gw1Var.V8 != null) {
                                            gw1Var.W8.reset();
                                            float measuredWidth3 = getMeasuredWidth() / gw1Var.T8.getWidth();
                                            gw1Var.W8.postScale(measuredWidth3, measuredWidth3);
                                            gw1Var.U8.setLocalMatrix(gw1Var.W8);
                                            gw1Var.V8.setAlpha((int) (gw1Var.d9 * 255.0f));
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), gw1Var.V8);
                                        } else {
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            gw1Var.X8.setAlpha((int) (gw1Var.Z8 * 255.0f * gw1Var.c9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), gw1Var.X8);
                                        }
                                        if (f11 < f10) {
                                            float f42 = (gw1Var.Z8 * gw1Var.c9) / f32;
                                            float alpha = view3.getAlpha() * gw1Var.c9;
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
                                            canvas5.translate(view3.getX() + gw1Var.A0.getLeft(), view3.getY() + gw1Var.A0.getY() + view3.getPaddingTop());
                                            qd2Var2.t1(canvas5, gw1Var.e9, f42, gw1Var.a9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + gw1Var.A0.getLeft(), view3.getY() + gw1Var.A0.getY() + view3.getPaddingTop());
                                            qd2Var2.u1(this, canvas5, gw1Var.f9, gw1Var.e9, f42);
                                            uu1Var2 = this;
                                            canvas.restore();
                                        } else {
                                            uu1Var2 = this;
                                        }
                                    } else {
                                        f16 = 0.0f;
                                        uu1Var2 = this;
                                        float f44 = f15;
                                        float f45 = f14;
                                        View view7 = view2;
                                        if (num != null && km1Var != null) {
                                            nvb nvbVar2 = km1Var.g1;
                                            xb9 xb9Var2 = km1Var.E0;
                                            if (gw1Var.V8 == null) {
                                                gw1Var.W8.reset();
                                                float measuredWidth4 = uu1Var2.getMeasuredWidth() / gw1Var.T8.getWidth();
                                                gw1Var.W8.postScale(measuredWidth4, measuredWidth4);
                                                gw1Var.U8.setLocalMatrix(gw1Var.W8);
                                                gw1Var.V8.setAlpha((int) (gw1Var.d9 * 255.0f));
                                                km1Var2 = km1Var;
                                                xb9Var = xb9Var2;
                                                canvas.drawRect(0.0f, 0.0f, uu1Var2.getMeasuredWidth(), uu1Var2.getMeasuredHeight(), gw1Var.V8);
                                            } else {
                                                xb9Var = xb9Var2;
                                                km1Var2 = km1Var;
                                                gw1Var.X8.setAlpha((int) (gw1Var.Z8 * 255.0f * gw1Var.c9));
                                                canvas.drawRect(0.0f, 0.0f, uu1Var2.getMeasuredWidth(), uu1Var2.getMeasuredHeight(), gw1Var.X8);
                                            }
                                            if (f11 < f10) {
                                                float f46 = (gw1Var.Z8 * gw1Var.c9) / f32;
                                                float alpha2 = view7.getAlpha() * gw1Var.c9;
                                                if (alpha2 < f6) {
                                                    float f47 = f12;
                                                    float f48 = f13;
                                                    nvbVar = nvbVar2;
                                                    canvas.saveLayerAlpha(f45, f47, f44, f48, (int) (alpha2 * 255.0f), 31);
                                                    f18 = f48;
                                                    f17 = f47;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f17 = f12;
                                                    nvbVar = nvbVar2;
                                                    f18 = f13;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f45, f17, f44, f18);
                                                canvas3.translate(view7.getX() + gw1Var.A0.getLeft(), view7.getY() + gw1Var.A0.getY() + view7.getPaddingTop());
                                                Integer num2 = gw1Var.e9;
                                                boolean z9 = gw1Var.a9;
                                                xb9Var.getClass();
                                                if (nvbVar != null) {
                                                    km1Var3 = km1Var2;
                                                    nvbVar.c(km1Var3.u0, km1Var3.t0 + ul.M(4.0f), km1Var2.getMeasuredWidth(), km1Var3.v0);
                                                } else {
                                                    km1Var3 = km1Var2;
                                                    svb.q(km1Var3.u0, km1Var3.t0 + ul.M(4.0f), km1Var3.getMeasuredWidth(), km1Var3.v0);
                                                }
                                                xb9 xb9Var3 = xb9Var;
                                                xb9Var3.A = f46;
                                                xb9Var3.B = z9;
                                                xb9Var3.d(canvas3, km1Var3.w2.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + gw1Var.A0.getLeft(), view7.getY() + gw1Var.A0.getY() + view7.getPaddingTop());
                                                int i15 = gw1Var.f9;
                                                Integer num3 = gw1Var.e9;
                                                xb9Var3.getClass();
                                                if (nvbVar != null) {
                                                    nvbVar.c(km1Var3.u0, km1Var3.t0 + ul.M(4.0f), km1Var3.getMeasuredWidth(), km1Var3.v0);
                                                } else {
                                                    svb.q(km1Var3.u0, km1Var3.t0 + ul.M(4.0f), km1Var3.getMeasuredWidth(), km1Var3.v0);
                                                }
                                                xb9Var3.A = f46;
                                                xb9Var3.f(uu1Var2, canvas3, i15, num3);
                                                canvas3.restore();
                                                z6 = z2;
                                            }
                                        }
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                } else if (!c97Var2.h) {
                                    if (c97Var2.a == 0) {
                                    }
                                    if (c97Var2 != null || (c97Var2.l & qd2Var2.F()) != 0) {
                                        arrayList5.add(qd2Var2);
                                    }
                                    if (c97Var2 != null) {
                                        int i16 = c97Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = gw1Var.e9;
                                        if (num == null) {
                                        }
                                        f16 = 0.0f;
                                        uu1Var2 = this;
                                        float f442 = f15;
                                        float f452 = f14;
                                        View view72 = view2;
                                        if (num != null) {
                                            nvb nvbVar22 = km1Var.g1;
                                            xb9 xb9Var22 = km1Var.E0;
                                            if (gw1Var.V8 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                        }
                                        canvas3 = canvas;
                                        z6 = z2;
                                    }
                                    arrayList6.add(qd2Var2);
                                    num = gw1Var.e9;
                                    if (num == null) {
                                    }
                                    f16 = 0.0f;
                                    uu1Var2 = this;
                                    float f4422 = f15;
                                    float f4522 = f14;
                                    View view722 = view2;
                                    if (num != null) {
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                }
                                if (c97Var2 != null || c97Var2.h) {
                                    arrayList3.add(qd2Var2);
                                }
                                if (c97Var2 != null || (c97Var2.a == 0 && c97Var2.c == 0 && qd2Var2.j2())) {
                                    arrayList2.add(qd2Var2);
                                }
                                if (c97Var2 != null) {
                                }
                                arrayList5.add(qd2Var2);
                                if (c97Var2 != null) {
                                }
                                arrayList6.add(qd2Var2);
                                num = gw1Var.e9;
                                if (num == null) {
                                }
                                f16 = 0.0f;
                                uu1Var2 = this;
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
                                qd2Var2 = qd2Var;
                                arrayList6 = arrayList4;
                                uyVar = uyVar2;
                                z = true;
                                f6 = 1.0f;
                            }
                        }
                        z2 = z6;
                        if (qd2Var2 != null) {
                            invalidate();
                        }
                        float left2 = gw1Var.A0.getLeft();
                        float right2 = gw1Var.A0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - uyVar.e()) - gw1Var.xd) - gw1Var.t7(z8c.c)) - ul.M(f7);
                        ls1Var = gw1Var.X1;
                        if (ls1Var == null) {
                        }
                        ts1Var = gw1Var.a0;
                        if (ts1Var != null) {
                            f9 = Math.max(f9, !xy1Var.f ? 0.0f : Math.max(0.0f, xy1Var.getMeasuredHeight() - (xy1Var.c.getTranslationY() + xy1Var.e)));
                        }
                        float f392 = f33 + f8;
                        float f402 = measuredHeight42 - f9;
                        if (qd2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + gw1Var.A0.getLeft());
                        f392 = Math.max(f392, view.getY() + gw1Var.A0.getY());
                        right2 = Math.min(right2, view.getX() + gw1Var.A0.getLeft() + view.getMeasuredWidth());
                        f402 = Math.min(f402, view.getY() + gw1Var.A0.getY() + view.getMeasuredHeight());
                        f10 = f402;
                        f11 = f392;
                        float f412 = right2;
                        float max22 = Math.max(left2, gw1Var.n7());
                        if (f11 >= f10) {
                        }
                        c97Var2 = c97Var;
                        if (c97Var2 != null) {
                        }
                        if (c97Var2 != null) {
                        }
                        arrayList3.add(qd2Var2);
                        if (c97Var2 != null) {
                        }
                        arrayList2.add(qd2Var2);
                        if (c97Var2 != null) {
                        }
                        arrayList5.add(qd2Var2);
                        if (c97Var2 != null) {
                        }
                        arrayList6.add(qd2Var2);
                        num = gw1Var.e9;
                        if (num == null) {
                        }
                        f16 = 0.0f;
                        uu1Var2 = this;
                        float f442222 = f15;
                        float f452222 = f14;
                        View view72222 = view2;
                        if (num != null) {
                        }
                        canvas3 = canvas;
                        z6 = z2;
                    } else {
                        f6 = 1.0f;
                        uu1Var2 = this;
                        f97Var2 = currentMessagesGroup;
                        i4 = childCount;
                        i5 = i10;
                        uyVar = uyVar2;
                        f16 = f4;
                    }
                    i10 = i5 + 1;
                    uu1Var3 = uu1Var2;
                    f22 = f32;
                    uyVar2 = uyVar;
                    f = f6;
                    f2 = f16;
                    y = f33;
                    currentMessagesGroup = f97Var2;
                    childCount = i4;
                }
                float f49 = y;
                uu1Var = uu1Var3;
                f97 f97Var3 = currentMessagesGroup;
                f5 = f;
                f3 = f4;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i17 = 0; i17 < size3; i17++) {
                        uu1Var.S(canvas3, f49, (qd2) arrayList3.get(i17), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i18 = i2; i18 < size4; i18++) {
                        uu1Var.S(canvas3, f49, (qd2) arrayList2.get(i18), 1);
                    }
                    i3 = 1;
                    arrayList2.clear();
                } else {
                    i3 = 1;
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i19 = i2; i19 < size5; i19++) {
                        qd2 qd2Var6 = (qd2) arrayList.get(i19);
                        if (qd2Var6.getCurrentPosition() != null || qd2Var6.getTransitionParams().x0) {
                            uu1Var.S(canvas3, f49, qd2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i20 = i2; i20 < size6; i20++) {
                        qd2 qd2Var7 = (qd2) arrayList4.get(i20);
                        if (qd2Var7.getCurrentPosition() != null || qd2Var7.getTransitionParams().x0) {
                            uu1Var.S(canvas3, f49, qd2Var7, 3);
                        }
                    }
                }
                if (gw1Var.e9 != null && f97Var3 != null) {
                    if (gw1Var.V8 != null) {
                        gw1Var.W8.reset();
                        float measuredWidth5 = uu1Var.getMeasuredWidth() / gw1Var.T8.getWidth();
                        gw1Var.W8.postScale(measuredWidth5, measuredWidth5);
                        gw1Var.U8.setLocalMatrix(gw1Var.W8);
                        gw1Var.V8.setAlpha((int) (gw1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, uu1Var.getMeasuredWidth(), uu1Var.getMeasuredHeight(), gw1Var.V8);
                        canvas3 = canvas;
                    } else {
                        gw1Var.X8.setAlpha((int) (gw1Var.Z8 * 255.0f * gw1Var.c9));
                        canvas.drawRect(0.0f, 0.0f, uu1Var.getMeasuredWidth(), uu1Var.getMeasuredHeight(), gw1Var.X8);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i21 = i2; i21 < size7; i21++) {
                        qd2 qd2Var8 = (qd2) arrayList4.get(i21);
                        if (qd2Var8.getCurrentPosition() != null || qd2Var8.getTransitionParams().x0) {
                            uu1Var.S(canvas3, f49, qd2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
            }
            if (gw1Var.e9 == null) {
                float f50 = gw1Var.c9;
                if (f50 < f5) {
                    if (gw1Var.V8 != null) {
                        gw1Var.W8.reset();
                        float measuredWidth6 = uu1Var.getMeasuredWidth() / gw1Var.T8.getWidth();
                        gw1Var.W8.postScale(measuredWidth6, measuredWidth6);
                        gw1Var.U8.setLocalMatrix(gw1Var.W8);
                        gw1Var.V8.setAlpha((int) (gw1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, uu1Var.getMeasuredWidth(), uu1Var.getMeasuredHeight(), gw1Var.V8);
                        canvas3 = canvas;
                    } else {
                        gw1Var.X8.setAlpha((int) ((f5 - f50) * gw1Var.Z8 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, uu1Var.getMeasuredWidth(), uu1Var.getMeasuredHeight(), gw1Var.X8);
                        canvas3 = canvas;
                    }
                }
            }
        } else {
            canvas3 = canvas;
            uu1Var = uu1Var3;
            f3 = 0.0f;
            i2 = 0;
            i3 = 1;
        }
        if (gw1Var.b9 != null || gw1Var.la.a.size() > 0) {
            ls1 ls1Var4 = gw1Var.X1;
            if (ls1Var4 == null || ls1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, gw1Var.y1, SystemClock.uptimeMillis());
            }
            ks1 ks1Var = gw1Var.m3;
            if (ks1Var != null && ks1Var.getTag() != null) {
                super.drawChild(canvas3, gw1Var.m3, SystemClock.uptimeMillis());
            }
            js1 js1Var = gw1Var.n3;
            if (js1Var != null && js1Var.getTag() != null) {
                super.drawChild(canvas3, gw1Var.n3, SystemClock.uptimeMillis());
            }
            xm4 xm4Var = gw1Var.L9;
            if (xm4Var != null) {
                super.drawChild(canvas3, xm4Var, SystemClock.uptimeMillis());
            }
            l89 l89Var = gw1Var.wa;
            if (l89Var != null) {
                super.drawChild(canvas3, l89Var, SystemClock.uptimeMillis());
            }
            uk5 uk5Var3 = gw1Var.t2;
            if (uk5Var3 != null) {
                super.drawChild(canvas3, uk5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = gw1Var.N3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, gw1Var.N3, SystemClock.uptimeMillis());
            }
            rt1 rt1Var = gw1Var.O3;
            if (rt1Var != null && rt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, gw1Var.O3, SystemClock.uptimeMillis());
            }
            uk5 uk5Var4 = gw1Var.M1;
            if (uk5Var4 != null && uk5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, gw1Var.M1, SystemClock.uptimeMillis());
            }
            eu1 eu1Var = gw1Var.Q1;
            if (eu1Var != null && eu1Var.getVisibility() == 0) {
                super.drawChild(canvas3, gw1Var.Q1, SystemClock.uptimeMillis());
            }
            uk5 uk5Var5 = gw1Var.O1;
            if (uk5Var5 != null && uk5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, gw1Var.O1, SystemClock.uptimeMillis());
            }
            ts1 ts1Var2 = gw1Var.a0;
            if (ts1Var2 != null && ts1Var2.M != null) {
                canvas3.save();
                canvas3.translate(gw1Var.a0.M.getX() + gw1Var.a0.getX(), gw1Var.a0.M.getY() + gw1Var.a0.getY());
                gw1Var.a0.M.draw(canvas3);
                canvas3.restore();
            }
        }
        if (gw1Var.Oa > 0 && uu1Var.f < ul.M(20.0f)) {
            int themedColor = gw1Var.getThemedColor(svb.d6);
            Paint paint = uu1Var.d0;
            if (paint == null) {
                paint = new Paint();
                uu1Var.d0 = paint;
            }
            if (uu1Var.e0 != themedColor) {
                uu1Var.e0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, uu1Var.getMeasuredHeight() - gw1Var.Oa, uu1Var.getMeasuredWidth(), uu1Var.getMeasuredHeight(), uu1Var.d0);
            canvas3 = canvas6;
        }
        ve2 ve2Var = gw1Var.oa;
        if (ve2Var != null) {
            if (((ve2Var.T <= f3 || ve2Var.S) ? i2 : i3) != 0) {
                int inputBubbleTop = (int) gw1Var.U.getInputBubbleTop();
                int inputBubbleBottom = (int) gw1Var.U.getInputBubbleBottom();
                gw1 gw1Var2 = gw1Var.sa;
                int i22 = inputBubbleTop - ((int) ((gw1Var2 == null ? f3 : gw1Var2.na) * gw1Var.ta));
                ve2 ve2Var2 = gw1Var.oa;
                uu1Var.getMeasuredWidth();
                ve2Var2.b(canvas3, i22, inputBubbleBottom);
            }
        }
        if (gw1Var.sa != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, uu1Var.getMeasuredWidth(), uu1Var.getMeasuredHeight(), (int) (gw1Var.ta * 255.0f), 31);
            canvas3 = canvas;
            gw1Var.sa.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        gw1Var.Wa.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (gw1Var.Ja) {
            canvas3.save();
            aVar = ((e) gw1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) gw1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) gw1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) gw1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (gw1Var.Ka * 255.0f), 31);
            aVar5 = ((e) gw1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        gw1 gw1Var = this.n0;
        if (gw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            gw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        qt1 qt1Var;
        gw1 gw1Var = this.n0;
        y02 y02Var = gw1Var.c4;
        if (y02Var != null) {
            y02Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (qt1Var = gw1Var.eb) == null || !qt1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        qt1Var.a(true);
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
        ct1 ct1Var;
        fp5 fp5Var;
        fp5 fp5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        gw1 gw1Var = this.n0;
        y02 y02Var = gw1Var.c4;
        if (y02Var != null) {
            y02Var.f();
        }
        if (ul.E || gw1Var.isInBubbleMode()) {
            w44 emojiView = gw1Var.a0.getEmojiView();
            ts1 ts1Var = gw1Var.a0;
            y = emojiView != null ? ts1Var.getEmojiView().getY() : ts1Var.getY();
        } else {
            y = gw1Var.a0.getY();
        }
        View view = gw1Var.b9;
        if (view != null) {
            aVar = ((e) gw1Var).actionBar;
        }
        ts1 ts1Var2 = gw1Var.a0;
        if (ts1Var2 == null || !ts1Var2.o4 || motionEvent.getY() >= y) {
            gw1Var.I9 = motionEvent.getY();
            eub m = gw1Var.w9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!gw1Var.w9.w() || !gw1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                os1 os1Var = gw1Var.F1;
                if (os1Var != null) {
                    if (gw1Var.J3 != null) {
                        z = os1Var.B(motionEvent);
                        if (gw1Var.F1.I) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !gw1Var.w9.w() || (motionEvent.getY() >= gw1Var.A0.getTop() && motionEvent.getY() <= gw1Var.A0.getBottom())) {
                            ct1Var = gw1Var.Va;
                            if (!ct1Var.n) {
                                return ct1Var.h(motionEvent);
                            }
                            dl4 dl4Var = dl4.f;
                            if (dl4Var == null || !dl4Var.a) {
                                if (gw1Var.isInPreviewMode() && gw1Var.ia) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (gw1Var.y1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                f27 f27Var = gw1Var.y1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (f27Var != null) {
                                                    ((jw1) f27Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = ul.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], ul.M(56.0f) + i4, ul.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        xr1 xr1Var = gw1Var.p1;
                                        if (xr1Var != null) {
                                            xr1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = ul.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], gw1Var.p1.getMeasuredWidth() + i5, gw1Var.p1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.i0 = motionEvent.getX();
                                                    this.j0 = motionEvent.getY();
                                                    this.k0 = SystemClock.elapsedRealtime();
                                                    this.l0 = z3;
                                                    xr1 xr1Var2 = gw1Var.p1;
                                                    if (xr1Var2 != null) {
                                                        xr1Var2.i0.c(z3);
                                                    }
                                                    z = true;
                                                } else {
                                                    this.k0 = -1L;
                                                }
                                            }
                                        }
                                        z3 = false;
                                        if (z2) {
                                        }
                                    } else if (motionEvent.getAction() == 1) {
                                        xr1 xr1Var3 = gw1Var.p1;
                                        if (xr1Var3 != null) {
                                            xr1Var3.i0.c(false);
                                        }
                                        if (this.l0 || (s1f.a(this.i0, this.j0, motionEvent.getX(), motionEvent.getY()) < ul.M(6.0f) && SystemClock.elapsedRealtime() - this.k0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.l0) {
                                                fp5Var2 = ((e) gw1Var).parentLayout;
                                                gw1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) fp5Var2).S(ProfileActivity.a3(gw1Var.l6));
                                            } else {
                                                fp5Var = ((e) gw1Var).parentLayout;
                                                ((ActionBarLayout) fp5Var).p();
                                            }
                                            motionEvent.setAction(3);
                                        }
                                        this.k0 = -1L;
                                    } else if (motionEvent.getAction() == 3) {
                                        this.k0 = -1L;
                                    }
                                }
                                if (super.dispatchTouchEvent(motionEvent) || z) {
                                }
                            } else {
                                wc0 wc0Var = (wc0) dl4.t().d;
                                if (wc0Var != null) {
                                    wc0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (gw1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = os1Var.e;
                        if (os1Var.I) {
                            os1Var.J = true;
                            os1Var.I = false;
                            os1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                os1Var.F(view2, os1Var.E ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            os1Var.d = 0;
                            os1Var.c = 1.0f;
                            iqc iqcVar = os1Var.N;
                            if (iqcVar != null) {
                                iqcVar.f(1.0f, 0, os1Var.b);
                            }
                            os1Var.x(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                ct1Var = gw1Var.Va;
                if (!ct1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gw1 gw1Var = this.n0;
        f8c f8cVar = gw1Var.n0;
        float progress = (view == f8cVar || (view != null && (view == this.M || view == this.N)) || view == gw1Var.Z || (view instanceof jta) || f8cVar == null) ? 0.0f : f8cVar.getProgress() * gw1Var.n0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public gw1 getChatActivity() {
        return this.n0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.n0.getThemedColor(svb.ua);
        ColorDrawable colorDrawable = this.m0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.m0 = new ColorDrawable(themedColor);
        }
        return this.m0;
    }

    @Override // kua
    public int getKeyboardHeight() {
        if (this.n0.ob) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // kua
    public Drawable getNewDrawable() {
        gw1 gw1Var = this.n0;
        if (gw1Var.T7()) {
            return getCompactBackground();
        }
        Drawable m = gw1Var.Da.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // kua
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.n0.Da.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        fp5 fp5Var;
        fp5 fp5Var2;
        fp5 fp5Var3;
        cs1 cs1Var;
        super.onAttachedToWindow();
        gw1 gw1Var = this.n0;
        if (gw1Var.ob) {
            this.I.b = gw1Var.m1;
        } else {
            fp5Var = ((e) gw1Var).parentLayout;
            if (fp5Var != null) {
                fp5Var2 = ((e) gw1Var).parentLayout;
                if (((ActionBarLayout) fp5Var2).b) {
                    jb jbVar = this.I;
                    fp5Var3 = ((e) gw1Var).parentLayout;
                    jbVar.b = (FrameLayout) fp5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.I.c();
        gw1Var.a0.setAdjustPanLayoutHelper(this.I);
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null && ((k97Var.h4() || k97.L4(k97Var.k)) && k97Var.T == 0 && k97.B0(k97Var.k) == gw1Var.l6)) {
            MediaController.z().s0(gw1Var.e6(false), gw1Var.M8, gw1Var.K8, true);
        }
        ve2 ve2Var = gw1Var.oa;
        if (ve2Var != null) {
            ve2Var.G.I();
            jm jmVar = ve2Var.l0;
            if (jmVar != null && (cs1Var = ve2Var.b0) != null) {
                jmVar.b(cs1Var);
            }
            yt7.f(ve2Var.f0).b(ve2Var, 2);
        }
        gw1Var.Wa.i();
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        cs1 cs1Var;
        super.onDetachedFromWindow();
        this.I.d();
        gw1 gw1Var = this.n0;
        ve2 ve2Var = gw1Var.oa;
        if (ve2Var != null) {
            yt7.f(ve2Var.f0).n(ve2Var, 2);
            ve2Var.G.K();
            jm jmVar = ve2Var.l0;
            if (jmVar != null && (cs1Var = ve2Var.b0) != null) {
                jmVar.o(cs1Var);
            }
            ve2Var.R = 0.0f;
            ve2Var.Q = 0L;
            gw1Var.oa = null;
        }
        gw1Var.Wa.j();
        ul.e3(new uc((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        gw1 gw1Var;
        e91 e91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (e91Var = (gw1Var = this.n0).N2) == null || !e91Var.a() || gw1Var.N2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Kd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        gw1 gw1Var = this.n0;
        uy uyVar = gw1Var.w;
        int i12 = (measuredWidth - gw1Var.Lb) - gw1Var.Mb;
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
                int i15 = i14 & yt7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    g = er8.g(i12, measuredWidth2, 2, gw1Var.Lb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = gw1Var.Lb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) gw1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) gw1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) gw1Var).actionBar;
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
                            if (childAt != gw1Var.la && childAt != gw1Var.wa && childAt != gw1Var.U && !(childAt instanceof vk5) && childAt != gw1Var.n0) {
                                if (childAt instanceof eub) {
                                    i10 = gw1Var.Za;
                                } else if (childAt == gw1Var.f1) {
                                    aVar3 = ((e) gw1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) gw1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (gw1Var.a0.U0(childAt)) {
                                    if (!ul.E) {
                                        z2 = ((e) gw1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = gw1Var.a0.getBottom();
                                        }
                                    }
                                    i9 = gw1Var.a0.getTop() - childAt.getMeasuredHeight();
                                    M = ul.M(1.0f);
                                    i9 += M;
                                } else {
                                    ts1 ts1Var = gw1Var.a0;
                                    if (ts1Var != null && (childAt == ts1Var.D2 || childAt == ts1Var.C2)) {
                                        i9 = er8.D(7.0f, uyVar.e(), i9);
                                        i6 -= ul.M(3.0f);
                                    } else if (childAt == gw1Var.L2) {
                                        i9 = er8.D(7.0f, uyVar.e(), i9);
                                    } else if (ts1Var != null && childAt == ts1Var.f1) {
                                        i9 = er8.D(9.0f, uyVar.e(), i9);
                                    } else if (childAt == gw1Var.A0 || childAt == gw1Var.y0 || childAt == gw1Var.m3 || childAt == gw1Var.n3 || childAt == gw1Var.o3) {
                                        i10 = gw1Var.Za;
                                    } else if (childAt != gw1Var.R) {
                                        aVar = ((e) gw1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (gw1Var.isInPreviewMode()) {
                                                M = ul.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == gw1Var.K8) {
                                            aVar2 = ((e) gw1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != gw1Var.q3 && childAt != gw1Var.r3 && childAt != gw1Var.x0) {
                                            if (childAt instanceof ma7) {
                                                i9 = ul.m;
                                            } else if (childAt != gw1Var.V) {
                                                if (childAt != gw1Var.c4) {
                                                }
                                            }
                                        }
                                    } else if (ts1Var.Z0()) {
                                        i9 -= ul.M(48.0f);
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
                    g = (measuredWidth - gw1Var.Mb) - measuredWidth2;
                    i5 = layoutParams.rightMargin;
                }
                i6 = g - i5;
                if (i15 == 16) {
                }
                i9 = i7 - i8;
                if (U(childAt)) {
                }
                childAt.layout(i6, i9, measuredWidth2 + i6, measuredHeight + i9);
            }
        }
        js1 js1Var = gw1Var.n3;
        if (js1Var != null) {
            js1Var.setBackgroundHeight(getMeasuredHeight());
        }
        gw1Var.N7();
        gw1Var.P7();
        gw1Var.xd(false, false);
        K();
        gw1Var.F5();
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
        z31 z31Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        xr1 xr1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        r6 r6Var;
        a aVar8;
        t7 t7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        gw1 gw1Var = this.n0;
        uy uyVar = gw1Var.w;
        int i7 = (size - gw1Var.Lb) - gw1Var.Mb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        l35 l35Var = gw1Var.N.a;
        if (l35Var instanceof m35) {
            ((m35) l35Var).c(i7, size2);
        }
        int i8 = 0;
        if (this.V != i7) {
            gw1Var.T4 = false;
            this.V = makeMeasureSpec;
            z4 = ((e) gw1Var).inPreviewMode;
            if (z4 || (user = gw1Var.f) == null || !user.self) {
                gw1Var.ja = false;
            } else {
                tta titleTextView = gw1Var.p1.getTitleTextView();
                if (i7 - ul.M(152.0f) > ul.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !gw1Var.ka;
                    gw1Var.ja = z5;
                    if (!z5 || gw1Var.ka || ijc.x(gw1Var.f)) {
                        xr1Var = gw1Var.p1;
                        if (xr1Var != null && xr1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) gw1Var.p1.getLayoutParams()).rightMargin = ul.M(gw1Var.g4 != 3 && ((t7Var = gw1Var.m0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        xr1 xr1Var2 = gw1Var.p1;
                        if (xr1Var2 != null && xr1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) gw1Var.p1.getLayoutParams()).rightMargin = ul.M(52.0f);
                        }
                    }
                    if (gw1Var.ja) {
                        t7 t7Var4 = gw1Var.j0;
                        if (t7Var4 != null) {
                            t7Var4.S(40);
                        }
                        t7 t7Var5 = gw1Var.p0;
                        if (t7Var5 != null) {
                            t7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) gw1Var).actionBar;
                        if (!aVar8.o0 && (t7Var3 = gw1Var.p0) != null) {
                            t7Var3.setVisibility(0);
                        }
                        t7 t7Var6 = gw1Var.j0;
                        if (t7Var6 != null) {
                            t7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) gw1Var).actionBar;
                    if (!aVar7.o0 && (r6Var = gw1Var.q0) != null) {
                        r6Var.e((gw1Var.ka || gw1Var.ja) ? 8 : 0);
                    }
                    t7Var2 = gw1Var.j0;
                    if (t7Var2 != null) {
                        TLRPC.UserFull userFull = gw1Var.t8;
                        if (gw1Var.ka) {
                            t7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            t7Var2.S(32);
                        }
                    }
                    gw1Var.T4 = false;
                } else {
                    gw1Var.ja = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            xr1Var = gw1Var.p1;
            if (xr1Var != null) {
                ((ViewGroup.MarginLayoutParams) gw1Var.p1.getLayoutParams()).rightMargin = ul.M(gw1Var.g4 != 3 && ((t7Var = gw1Var.m0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (gw1Var.ja) {
            }
            aVar7 = ((e) gw1Var).actionBar;
            if (!aVar7.o0) {
                r6Var.e((gw1Var.ka || gw1Var.ja) ? 8 : 0);
            }
            t7Var2 = gw1Var.j0;
            if (t7Var2 != null) {
            }
            gw1Var.T4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) gw1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) gw1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) gw1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + gw1Var.Na >= ul.M(20.0f);
        if (this.U != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (gw1Var.Oa > 0 && keyboardHeight <= ul.M(20.0f)) {
            i3 = gw1Var.Oa;
            gw1Var.Na = i3;
        } else if (keyboardHeight <= ul.M(20.0f)) {
            i3 = gw1Var.a0.T0() ? gw1Var.a0.getEmojiPadding() : 0;
            gw1Var.Na = i3;
        } else {
            gw1Var.Na = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + gw1Var.Na >= ul.M(20.0f);
        if (MediaController.z().v0 != null && MediaController.z().v0.h4() && z6 != z7) {
            for (int i9 = 0; i9 < gw1Var.A0.getChildCount(); i9++) {
                View childAt = gw1Var.A0.getChildAt(i9);
                if (childAt instanceof qd2) {
                    k97 messageObject = ((qd2) childAt).getMessageObject();
                    if (messageObject.h4() && MediaController.z().H(messageObject)) {
                        gw1Var.A0.getClass();
                        int S = RecyclerView.S(childAt);
                        if (S >= 0) {
                            gw1Var.C0.h1(S, (int) (((((gw1Var.A0.getMeasuredHeight() - gw1Var.R9) - gw1Var.ab) + ((this.f + gw1Var.Na) - r1)) - (z7 ? ul.u : ul.d3(gw1Var.e8(), gw1Var.T7()))) / 2.0f), false);
                            gw1Var.D0.g(S);
                            this.I.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(gw1Var.a0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) gw1Var).inPreviewMode;
                            if (!z || gw1Var.ob) {
                                this.T = 0;
                            } else {
                                this.T = gw1Var.a0.getMeasuredHeight();
                            }
                            gw1Var.Za = 0;
                            gw1Var.ab = 0;
                            if (fma.f() && !gw1Var.ob && gw1Var.H != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = gw1Var.I;
                                gw1Var.Za = i11;
                                gw1Var.ab = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != gw1Var.a0) {
                                    aVar4 = ((e) gw1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == gw1Var.A0 || childAt2 == gw1Var.y0 || (childAt2 instanceof eub)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(ul.M(10.0f), gw1Var.Za + size2 + gw1Var.ab), TLObject.FLAG_30));
                                        } else if (childAt2 == gw1Var.R) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = ul.M(10.0f);
                                            int i13 = i10 - this.T;
                                            z3 = ((e) gw1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, ul.M((gw1Var.a0.Z0() ? 48 : i8) + 2) + (i13 - (z3 ? ul.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == gw1Var.q3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            gw1Var.q3.setInternalPadding(ul.M(12.0f) + uyVar.e() + ((int) gw1Var.yd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == gw1Var.r3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - uyVar.e()) - ((int) gw1Var.yd)) - ul.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == gw1Var.f1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (gw1Var.a0.U0(childAt2)) {
                                            qz1 qz1Var = gw1Var.a0.w2;
                                            if (childAt2 == qz1Var && qz1Var != null) {
                                                i12 = qz1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) gw1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.T) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, ul.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (ul.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.T) + measuredHeight) - ul.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, ul.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            ls1 ls1Var = gw1Var.X1;
                                            if (childAt2 == ls1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ls1Var.getLayoutParams();
                                                g67 adapter = gw1Var.X1.getAdapter();
                                                if (adapter.x0 == null || adapter.i0) {
                                                    gw1Var.X1.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    gw1Var.X1.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == gw1Var.w9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + gw1Var.Za;
                                                if (keyboardHeight <= ul.M(20.0f) || getLayoutParams().height >= 0 || gw1Var.ob) {
                                                    vu1 vu1Var = gw1Var.w9;
                                                    vu1Var.d0 = 0;
                                                    vu1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    vu1 vu1Var2 = gw1Var.w9;
                                                    vu1Var2.d0 = keyboardHeight;
                                                    vu1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof ma7) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - ul.m) - ul.n, TLObject.FLAG_30));
                                            } else if (childAt2 == gw1Var.g2) {
                                                aVar5 = ((e) gw1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) gw1Var).actionBar;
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
                            if (gw1Var.S4) {
                                gw1Var.T4 = true;
                                gw1Var.N7();
                                gw1Var.P7();
                                gw1Var.S4 = false;
                                cs1 cs1Var = gw1Var.A0;
                                cs1Var.measure(View.MeasureSpec.makeMeasureSpec(cs1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gw1Var.A0.getMeasuredHeight(), TLObject.FLAG_30));
                                gw1Var.T4 = false;
                            }
                            i5 = gw1Var.N4;
                            if (i5 != -1) {
                                ul.e3(new ne((Object) this, i5, (byte) 20));
                                gw1Var.N4 = -1;
                            }
                            z31Var = z31.x;
                            if (z31Var != null && gw1Var.bd != null) {
                                z31Var.l();
                            }
                            gw1Var.e5();
                            this.U = size2;
                        }
                    }
                }
            }
        }
        ky1 ky1Var = gw1Var.a0.M4;
        ul.r(ky1Var);
        ky1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(gw1Var.a0, makeMeasureSpec, 0, i2, 0);
        z = ((e) gw1Var).inPreviewMode;
        if (z) {
        }
        this.T = 0;
        gw1Var.Za = 0;
        gw1Var.ab = 0;
        if (fma.f()) {
            int i112 = gw1Var.I;
            gw1Var.Za = i112;
            gw1Var.ab = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (gw1Var.S4) {
        }
        i5 = gw1Var.N4;
        if (i5 != -1) {
        }
        z31Var = z31.x;
        if (z31Var != null) {
            z31Var.l();
        }
        gw1Var.e5();
        this.U = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        gw1 gw1Var = this.n0;
        yl0.d(gw1Var.R8, gw1Var.fragmentView);
        gw1Var.S8.d();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.n0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        gw1 gw1Var = this.n0;
        gw1Var.U9 = i2;
        gw1Var.N7();
        gw1Var.P7();
    }
}
