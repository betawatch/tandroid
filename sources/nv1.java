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
import org.telegram.ui.Components.s;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nv1 extends l4b {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final lv1 j0;
    public final lv1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public final /* synthetic */ zw1 r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [lv1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [lv1] */
    public nv1(zw1 zw1Var, Context context, aw5 aw5Var) {
        super(context, aw5Var);
        this.r0 = zw1Var;
        final byte b = 0;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new cu5(this) { // from class: lv1
            public final /* synthetic */ nv1 b;

            {
                this.b = this;
            }

            @Override // cu5
            public final void a(xwb xwbVar, RectF rectF) {
                byte b2 = b;
                xwbVar.b = true;
            }

            @Override // cu5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zw1 zw1Var2 = this.b.r0;
                        if (zw1Var2.D0.e1() && zw1Var2.D0.getOverScrollMode() != 2) {
                            zw1Var2.D0.e(canvas, rectF);
                            break;
                        } else {
                            zw1Var2.D0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = zw1Var2.D0.getChildCount();
                                xs1 xs1Var = zw1Var2.D0;
                                if (i >= childCount) {
                                    xs1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = xs1Var.getChildAt(i);
                                    if (!zw1Var2.bb(childAt, rectF)) {
                                        if (childAt instanceof bf2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            bf2 bf2Var = (bf2) childAt;
                                            if (bf2Var.K0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, bf2Var.c0);
                                                bf2Var.L0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            zw1Var2.D0.drawChild(canvas, childAt, uptimeMillis);
                                            if (bf2Var.n2()) {
                                                canvas.save();
                                                canvas.translate(bf2Var.getX(), bf2Var.getY());
                                                bf2Var.h1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof hn1;
                                            xs1 xs1Var2 = zw1Var2.D0;
                                            if (z) {
                                                xs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((hn1) childAt).J(canvas);
                                                canvas.restore();
                                            } else {
                                                xs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        nv1 nv1Var = this.b;
                        zw1 zw1Var3 = nv1Var.r0;
                        RectF rectF2 = nv1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nv1Var.getWidth(), nv1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zw1Var3.Kd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, j6c.j0(j6c.p1(f * 0.85f, zw1Var3.getThemedColor(j6c.X5))));
                            }
                            um0.b(nv1Var.j0, canvas, rectF, zw1Var3.D0, nv1Var, i2);
                            ev evVar = zw1Var3.d4;
                            if (evVar != null) {
                                um0.b(evVar, canvas, rectF, evVar, nv1Var, i3);
                            }
                            jt1 jt1Var = zw1Var3.I1;
                            if (jt1Var != null && jt1Var.getVisibility() == 0) {
                                int childCount2 = zw1Var3.I1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zw1Var3.I1.getChildAt(i4);
                                    if ((childAt2 instanceof ix1) && childAt2.getVisibility() == 0) {
                                        nv1 nv1Var2 = ((ix1) childAt2).a.p1;
                                        um0.a(nv1Var2.k0, canvas, rectF, nv1Var2, nv1Var);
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
        this.k0 = new cu5(this) { // from class: lv1
            public final /* synthetic */ nv1 b;

            {
                this.b = this;
            }

            @Override // cu5
            public final void a(xwb xwbVar, RectF rectF) {
                byte b22 = b2;
                xwbVar.b = true;
            }

            @Override // cu5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zw1 zw1Var2 = this.b.r0;
                        if (zw1Var2.D0.e1() && zw1Var2.D0.getOverScrollMode() != 2) {
                            zw1Var2.D0.e(canvas, rectF);
                            break;
                        } else {
                            zw1Var2.D0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = zw1Var2.D0.getChildCount();
                                xs1 xs1Var = zw1Var2.D0;
                                if (i >= childCount) {
                                    xs1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = xs1Var.getChildAt(i);
                                    if (!zw1Var2.bb(childAt, rectF)) {
                                        if (childAt instanceof bf2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            bf2 bf2Var = (bf2) childAt;
                                            if (bf2Var.K0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, bf2Var.c0);
                                                bf2Var.L0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            zw1Var2.D0.drawChild(canvas, childAt, uptimeMillis);
                                            if (bf2Var.n2()) {
                                                canvas.save();
                                                canvas.translate(bf2Var.getX(), bf2Var.getY());
                                                bf2Var.h1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof hn1;
                                            xs1 xs1Var2 = zw1Var2.D0;
                                            if (z) {
                                                xs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((hn1) childAt).J(canvas);
                                                canvas.restore();
                                            } else {
                                                xs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        nv1 nv1Var = this.b;
                        zw1 zw1Var3 = nv1Var.r0;
                        RectF rectF2 = nv1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nv1Var.getWidth(), nv1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zw1Var3.Kd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, j6c.j0(j6c.p1(f * 0.85f, zw1Var3.getThemedColor(j6c.X5))));
                            }
                            um0.b(nv1Var.j0, canvas, rectF, zw1Var3.D0, nv1Var, i2);
                            ev evVar = zw1Var3.d4;
                            if (evVar != null) {
                                um0.b(evVar, canvas, rectF, evVar, nv1Var, i3);
                            }
                            jt1 jt1Var = zw1Var3.I1;
                            if (jt1Var != null && jt1Var.getVisibility() == 0) {
                                int childCount2 = zw1Var3.I1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zw1Var3.I1.getChildAt(i4);
                                    if ((childAt2 instanceof ix1) && childAt2.getVisibility() == 0) {
                                        nv1 nv1Var2 = ((ix1) childAt2).a.p1;
                                        um0.a(nv1Var2.k0, canvas, rectF, nv1Var2, nv1Var);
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
        this.L = new mv1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        zw1 zw1Var = this.r0;
        zw1Var.p1.setTranslationY(f);
        aVar = ((e) zw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        fu1 fu1Var = zw1Var.cc;
        if (fu1Var != null) {
            fu1Var.setTranslationY(zw1Var.G1 != null ? r2.getCurrentHeight() : 0);
        }
        pr5 pr5Var = zw1Var.O1;
        if (pr5Var != null) {
            pr5Var.setTranslationY(0.0f);
        }
        pr5 pr5Var2 = zw1Var.N1;
        if (pr5Var2 != null) {
            pr5Var2.setTranslationY(0.0f);
        }
        zw1Var.i1.setTranslationY(0.0f);
        zw1Var.U.setTranslationY(0.0f);
        zw1Var.Z9 = 0.0f;
        zw1Var.p1.setBackgroundTranslation(0);
        s sVar = zw1Var.t3;
        if (sVar != null) {
            sVar.A0 = 0.0f;
            sVar.c0();
        }
        ea1 ea1Var = zw1Var.Q2;
        if (ea1Var != null) {
            wm0 wm0Var = (wm0) ea1Var.b;
            wm0Var.u = 0.0f;
            wm0Var.d.invalidate();
        }
        zw1Var.setFragmentPanTranslationOffset(0);
        zw1Var.R7();
    }

    @Override // l4b
    public final boolean H() {
        return false;
    }

    @Override // l4b
    public final boolean I() {
        return false;
    }

    @Override // l4b
    public final int J() {
        f61 f61Var = this.r0.b2;
        if (f61Var == null || !f61Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // l4b
    public final void M(Drawable drawable) {
        zw1 zw1Var = this.r0;
        kgd kgdVar = zw1Var.b0;
        t95 c = kgdVar.c(drawable);
        float B = cm.B(kgdVar.b(c));
        float B2 = cm.B(kgdVar.a(c));
        zw1Var.Ic = B <= 0.721f;
        zw1Var.Jc = B2 <= 0.9f;
        zw1Var.Q.a = c;
        ca5 ca5Var = zw1Var.M;
        if (ca5Var != null) {
            Iterator it = ca5Var.w.iterator();
            while (it.hasNext()) {
                fn0 fn0Var = ((hn0) it.next()).m0;
                if (fn0Var != null) {
                    fn0Var.h = true;
                }
            }
        }
        ca5 ca5Var2 = zw1Var.N;
        if (ca5Var2 != null) {
            Iterator it2 = ca5Var2.w.iterator();
            while (it2.hasNext()) {
                fn0 fn0Var2 = ((hn0) it2.next()).m0;
                if (fn0Var2 != null) {
                    fn0Var2.h = true;
                }
            }
        }
        s12 s12Var = zw1Var.c0;
        if (s12Var != null) {
            s12Var.setOverlayColor(zw1Var.X7() ? zw1Var.getThemedColor(j6c.pa) : 0);
            zw1Var.c0.invalidate();
        }
        dd2 dd2Var = zw1Var.X;
        if (dd2Var != null) {
            dd2Var.invalidate();
        }
        zw1Var.p1.invalidate();
        Iterator it3 = zw1Var.I.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        zw1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, bf2 bf2Var, int i) {
        int save = canvas.save();
        zw1 zw1Var = this.r0;
        float x = bf2Var.getX() + zw1Var.D0.getLeft();
        float y = bf2Var.getY() + zw1Var.D0.getY() + bf2Var.getPaddingTop();
        float alpha = bf2Var.a() ? bf2Var.getAlpha() : 1.0f;
        canvas.clipRect(zw1Var.D0.getLeft(), f, zw1Var.D0.getRight(), ((((zw1Var.D0.getY() + zw1Var.D0.getMeasuredHeight()) - zw1Var.hb) - zw1Var.w.e()) - zw1Var.Ed) - cm.M(9.0f));
        canvas.translate(x, y);
        bf2Var.setInvalidatesParent(true);
        if (i == 0) {
            bf2Var.z1(alpha, canvas, true);
        } else if (i == 1) {
            bf2Var.g1(canvas, alpha);
        } else if (i == 2) {
            bf2Var.P0(alpha, canvas, bf2Var.getCurrentPosition() != null && (bf2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = bf2Var.getCurrentPosition() != null && (bf2Var.getCurrentPosition().l & 1) == 0;
            bf2Var.U0(canvas, alpha);
            if (!z) {
                bf2Var.p1(canvas, alpha, null);
            }
        } else if (i == 4 && ((bf2Var.getCurrentPosition() == null || (bf2Var.getCurrentPosition().l & 1) != 0) && zw1Var.i9 != null)) {
            float f2 = (zw1Var.d9 * zw1Var.g9) / 0.2f;
            canvas.save();
            bf2Var.u1(canvas, zw1Var.i9, f2, zw1Var.e9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            bf2Var.v1(this, canvas, zw1Var.j9, zw1Var.i9, f2);
            canvas.restore();
        }
        bf2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x007f, code lost:
    
        if (r13 != r0.g1) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x00a2, code lost:
    
        if (r13 != r0.D0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r13 != r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (r13 == r1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean T(Canvas canvas, View view, long j) {
        ea1 ea1Var;
        a aVar;
        ug7 ug7Var;
        boolean z;
        boolean z2;
        rt1 rt1Var;
        ug7 ug7Var2;
        s sVar;
        a aVar2;
        a aVar3;
        zw1 zw1Var = this.r0;
        boolean z3 = false;
        if ((zw1Var.f9 == null && zw1Var.sa.a.size() <= 0) || (view != zw1Var.B1 && view != zw1Var.p3 && view != zw1Var.q3 && view != zw1Var.P9 && view != zw1Var.Da && view != zw1Var.w2 && view != null && view != zw1Var.Q3 && view != zw1Var.R3)) {
            if ((view != zw1Var.Q3 || !PhotoViewer.q0().V0()) && (!zw1Var.ya || view != zw1Var.D0)) {
                if (zw1Var.Qa) {
                    aVar3 = ((e) zw1Var).actionBar;
                }
                if (view != zw1Var.t3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (ea1Var = zw1Var.Q2) != null && ea1Var.a() && zw1Var.Q2.getTag() != null) {
                            aVar = ((e) zw1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        ug7Var = MediaController.x().y0;
                        if (ug7Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == zw1Var.N8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) zw1Var).actionBar;
                    } else {
                        if (view != zw1Var.D0) {
                            if (view != zw1Var.X) {
                            }
                        }
                        ug7Var = MediaController.x().y0;
                        if (ug7Var == null && ug7Var.T == 0) {
                            z = ug7Var.l4();
                            if (z || ug7.Q4(ug7Var.k)) {
                                z2 = true;
                                if (view == zw1Var.N8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-zw1Var.ta) - (zw1Var.Aa != 0.0f ? (zw1Var.D0.getMeasuredHeight() - zw1Var.ta) * zw1Var.Aa : 0.0f));
                                    if (ug7Var != null && ug7Var.D == 5) {
                                        if (j6c.e3 != null && zw1Var.P8.d) {
                                            int e3 = cm.e3(zw1Var.i8(), zw1Var.X7());
                                            int x = ((int) view.getX()) - cm.M(3.0f);
                                            int y = ((int) view.getY()) - cm.M(2.0f);
                                            canvas.save();
                                            canvas.scale(zw1Var.N8.getScaleX(), zw1Var.N8.getScaleY(), view.getX(), view.getY());
                                            j6c.e3.setAlpha(v18.d4);
                                            TLRPC.Document F0 = ug7Var.F0();
                                            z5a R1 = F0 != null ? ug7Var.R1(y5a.a(F0.id)) : null;
                                            if (R1 != null) {
                                                a5a a5aVar = zw1Var.Q8;
                                                if (a5aVar == null) {
                                                    a5aVar = new a5a();
                                                    zw1Var.Q8 = a5aVar;
                                                }
                                                a5aVar.f(R1, Math.max(0L, MediaController.x().A(ug7Var)));
                                                j6c.e3.a(canvas, zw1Var.Q8.d(view.getX(), view.getY(), e3, cm.M(1.0f)));
                                            } else {
                                                j6c.e3.setBounds(x, y, cm.M(6.0f) + x + e3, cm.M(6.0f) + e3 + y);
                                                j6c.e3.draw(canvas);
                                            }
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-cm.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == zw1Var.X && (sVar = zw1Var.t3) != null && sVar.getVisibility() == 0) {
                                    super.drawChild(canvas, zw1Var.t3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == zw1Var.D0 && ug7Var.D != 5 && (rt1Var = zw1Var.N8) != null && rt1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-zw1Var.ta) - (zw1Var.Aa != 0.0f ? (zw1Var.D0.getMeasuredHeight() - zw1Var.ta) * zw1Var.Aa : 0.0f)) + zw1Var.ua);
                                    super.drawChild(canvas, zw1Var.N8, j);
                                    if (zw1Var.O8 != null) {
                                        canvas.save();
                                        canvas.translate(zw1Var.O8.getX(), zw1Var.D0.getY() + zw1Var.O8.getTop());
                                        bf2 bf2Var = zw1Var.O8;
                                        if (z) {
                                            bf2Var.s1(canvas);
                                            invalidate();
                                            zw1Var.O8.invalidate();
                                        } else {
                                            bf2Var.i1(canvas);
                                            bf2 bf2Var2 = zw1Var.O8;
                                            if (!bf2Var2.ba && ((ug7Var2 = bf2Var2.W5) == null || ug7Var2.D != 27)) {
                                                bf2Var2.z1(bf2Var2.getAlpha(), canvas, true);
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
                        if (view == zw1Var.N8) {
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
        zw1 zw1Var = this.r0;
        return view == zw1Var.Q2 || view == zw1Var.I1 || view == zw1Var.P9 || view == zw1Var.c0 || view == zw1Var.c4 || view == zw1Var.q0 || (view instanceof i3b);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        zw1 zw1Var = this.r0;
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var == null || view != ot1Var.q0) {
            super.addView(view, i, layoutParams);
        } else {
            s12 s12Var = zw1Var.c0;
            int indexOfChild = s12Var != null ? indexOfChild(s12Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        ot1 ot1Var2 = zw1Var.d0;
        if (ot1Var2 != null && view == ot1Var2.q0) {
            zq0 zq0Var = (zq0) view;
            zq0Var.setBackgroundDrawable(zw1Var.O.c(zq0Var.c, zw1Var.H, false));
        }
        ot1 ot1Var3 = zw1Var.d0;
        if (ot1Var3 == null || view != (lVar = ot1Var3.G2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(zw1Var.O);
    }

    /* JADX WARN: Code restructure failed: missing block: B:289:0x06ae, code lost:
    
        if (r0.getTransitionParams().x0 != false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x06f3, code lost:
    
        if ((r5 & 1) != 0) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x06bb, code lost:
    
        if (r7.c != 0) goto L242;
     */
    /* JADX WARN: Removed duplicated region for block: B:243:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06fe A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x080e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0a4d  */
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
        nv1 nv1Var;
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
        hn1 hn1Var;
        pg7 pg7Var;
        bf2 bf2Var;
        mg7 mg7Var;
        pg7 pg7Var2;
        int i3;
        View view;
        int i4;
        ArrayList arrayList5;
        bf2 bf2Var2;
        ArrayList arrayList6;
        ez ezVar;
        Integer num;
        float f6;
        float f7;
        boolean z;
        gt1 gt1Var;
        float f8;
        float f9;
        ot1 ot1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        View view2;
        float f14;
        float f15;
        float f16;
        mg7 mg7Var2;
        Integer num2;
        float f17;
        float f18;
        nv1 nv1Var2;
        wk9 wk9Var;
        hn1 hn1Var2;
        float f19;
        float f20;
        float f21;
        View view3;
        Canvas canvas5;
        float f22;
        float f23;
        float f24;
        float f25;
        wz1 wz1Var;
        bf2 bf2Var3;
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
        zs1 zs1Var;
        nv1 nv1Var3 = this;
        zw1 zw1Var = nv1Var3.r0;
        ez ezVar2 = zw1Var.w;
        ArrayList arrayList7 = zw1Var.I6;
        zw1Var.d0.u3();
        zw1Var.Xc();
        if (zw1Var.Xa || ((zs1Var = zw1Var.E0) != null && zs1Var.k())) {
            zw1Var.Xa = false;
            zw1Var.kd();
        }
        zw1Var.Dd(false, false);
        zw1Var.md();
        pr5 pr5Var = zw1Var.y2;
        if (pr5Var != null && pr5Var.c0) {
            pr5Var.A();
        }
        pr5 pr5Var2 = zw1Var.A2;
        if (pr5Var2 != null && pr5Var2.c0) {
            pr5Var2.A();
        }
        float f28 = 0.2f;
        float f29 = 2.0f;
        if (zw1Var.Qa) {
            aVar10 = ((e) zw1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), nv1Var3.getMeasuredWidth(), nv1Var3.getMeasuredHeight(), (int) (zw1Var.Ra * 255.0f), 31);
            float f30 = (zw1Var.Ra * 0.2f) + 0.8f;
            canvas2.scale(f30, f30, nv1Var3.getMeasuredWidth() / 2.0f, nv1Var3.getMeasuredHeight() / 2.0f);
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
            bf2 bf2Var4 = (bf2) arrayList7.get(i7);
            qg7 qg7Var = bf2Var4.getMessageObject().N1;
            if (qg7Var != null) {
                canvas2.save();
                aVar7 = ((e) zw1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) zw1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) zw1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    zt1 zt1Var = zw1Var.G1;
                    int currentHeight = measuredHeight + (zt1Var != null ? zt1Var.getCurrentHeight() : 0);
                    lt1 lt1Var = zw1Var.H1;
                    int currentHeight2 = currentHeight + (lt1Var != null ? lt1Var.getCurrentHeight() : 0);
                    z3 = ((e) zw1Var).inPreviewMode;
                    i5 = currentHeight2 + (z3 ? cm.m : 0);
                } else {
                    i5 = 0;
                }
                f26 = f29;
                f27 = f28;
                canvas2.clipRect(0.0f, i5 + zw1Var.W9, nv1Var3.getWidth(), nv1Var3.getHeight());
                ImageReceiver photoImage = bf2Var4.getPhotoImage();
                bf2Var4.getLocationInWindow(cm.R);
                int topViewEnterProgress = (int) ((zw1Var.d0.getTopViewEnterProgress() * cm.M(48.0f)) + ((int) le9.e(1.0f, qg7Var.g, bf2Var4.getTranslationY(), r9[1])));
                boolean z4 = qg7Var.h;
                float f31 = qg7Var.e;
                float f32 = qg7Var.b;
                float f33 = topViewEnterProgress;
                if (z4) {
                    canvas2.translate(f31, cm.U1(f32, f33, qg7Var.g));
                } else {
                    canvas2.translate(f31, cm.U1(f32, photoImage.r() + f33, qg7Var.g));
                }
                float f34 = qg7Var.d;
                canvas2.scale(f34, f34);
                if (!qg7Var.h) {
                    canvas2.translate(-photoImage.q(), -photoImage.r());
                }
                bf2Var4.setTimeAlpha(qg7Var.f);
                bf2Var4.draw(canvas2);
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
        if (zw1Var.i9 == null || zw1Var.f9 == null) {
            if (zw1Var.Z8 != null) {
                zw1Var.a9.reset();
                float measuredWidth = nv1Var3.getMeasuredWidth() / zw1Var.X8.getWidth();
                zw1Var.a9.postScale(measuredWidth, measuredWidth);
                zw1Var.Y8.setLocalMatrix(zw1Var.a9);
                zw1Var.Z8.setAlpha((int) (zw1Var.h9 * 255.0f));
                if (zw1Var.Z8.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, nv1Var3.getMeasuredWidth(), nv1Var3.getMeasuredHeight(), zw1Var.Z8);
                }
            } else {
                zw1Var.b9.setAlpha((int) (zw1Var.d9 * 255.0f * (zw1Var.f9 != null ? zw1Var.g9 : 1.0f)));
                if (zw1Var.b9.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, nv1Var3.getMeasuredWidth(), nv1Var3.getMeasuredHeight(), zw1Var.b9);
                }
            }
        }
        if (zw1Var.i9 != null && zw1Var.k9) {
            nv1Var3.invalidate();
        }
        View view4 = zw1Var.f9;
        if (view4 != null) {
            if (view4 == zw1Var.B1) {
                float f37 = zw1Var.g9;
                if (f37 < 1.0f) {
                    zw1Var.b9.setAlpha((int) ((1.0f - f37) * zw1Var.d9 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, nv1Var3.getMeasuredWidth(), nv1Var3.getMeasuredHeight(), zw1Var.b9);
                } else {
                    canvas3 = canvas;
                }
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (zw1Var.g9 < 1.0f) {
                    canvas3 = canvas;
                    canvas3.saveLayerAlpha(zw1Var.f9.getLeft(), zw1Var.f9.getTop(), zw1Var.f9.getRight(), zw1Var.f9.getBottom(), (int) (zw1Var.g9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                }
                canvas3.translate(zw1Var.f9.getLeft(), zw1Var.f9.getTop());
                View view5 = zw1Var.f9;
                aVar6 = ((e) zw1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(zw1Var.f9.getX() - zw1Var.f9.getLeft(), 0.0f);
                    float measuredWidth2 = zw1Var.f9.getMeasuredWidth() / f35;
                    float measuredHeight2 = zw1Var.f9.getMeasuredHeight() / f35;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, zw1Var.c9);
                }
                zw1Var.f9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f38 = zw1Var.g9;
                if (f38 < 1.0f) {
                    zw1Var.b9.setAlpha((int) ((1.0f - f38) * zw1Var.d9 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, nv1Var3.getMeasuredWidth(), nv1Var3.getMeasuredHeight(), zw1Var.b9);
                }
            } else {
                canvas3 = canvas;
                float y = ((zw1Var.D0.getY() + zw1Var.V9) - zw1Var.X9) - cm.M(4.0f);
                View view6 = zw1Var.f9;
                pg7 currentMessagesGroup = view6 instanceof bf2 ? ((bf2) view6).getCurrentMessagesGroup() : null;
                int childCount = zw1Var.D0.getChildCount();
                int i8 = 0;
                boolean z5 = false;
                while (true) {
                    arrayList = nv1Var3.f0;
                    f4 = 20.0f;
                    arrayList2 = nv1Var3.e0;
                    arrayList3 = nv1Var3.d0;
                    f3 = f2;
                    arrayList4 = nv1Var3.g0;
                    if (i8 >= childCount) {
                        break;
                    }
                    View childAt = zw1Var.D0.getChildAt(i8);
                    if (childAt instanceof bf2) {
                        bf2Var = (bf2) childAt;
                        pg7Var = bf2Var.getCurrentMessagesGroup();
                        mg7Var = bf2Var.getCurrentPosition();
                        hn1Var = null;
                    } else {
                        hn1Var = childAt instanceof hn1 ? (hn1) childAt : null;
                        pg7Var = null;
                        bf2Var = null;
                        mg7Var = null;
                    }
                    float f39 = y;
                    if ((childAt == zw1Var.f9 || (currentMessagesGroup != null && currentMessagesGroup == pg7Var)) && childAt.getAlpha() != f3) {
                        if (z5 || bf2Var == null || currentMessagesGroup == null) {
                            pg7Var2 = currentMessagesGroup;
                            i3 = childCount;
                            view = childAt;
                            i4 = i8;
                            arrayList5 = arrayList;
                            bf2Var2 = bf2Var;
                            arrayList6 = arrayList4;
                            ezVar = ezVar2;
                            num = null;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            og7 og7Var = currentMessagesGroup.m;
                            pg7Var2 = currentMessagesGroup;
                            bf2 bf2Var5 = og7Var.m;
                            i3 = childCount;
                            if (bf2Var5 != null) {
                                float U1 = bf2Var5.U1(true);
                                float f40 = og7Var.a + U1 + og7Var.e;
                                float f41 = og7Var.b + og7Var.f;
                                float f42 = og7Var.c + U1 + og7Var.g;
                                float f43 = f41;
                                float f44 = og7Var.d + og7Var.h;
                                if (!og7Var.j) {
                                    f43 = og7Var.m.getTranslationY() + f43;
                                    f44 = og7Var.m.getTranslationY() + f44;
                                }
                                float M = f43 < (zw1Var.V9 - ((float) zw1Var.X9)) - ((float) cm.M(20.0f)) ? (zw1Var.V9 - zw1Var.X9) - cm.M(20.0f) : f43;
                                view = childAt;
                                float M2 = f44 > ((float) (cm.M(20.0f) + zw1Var.D0.getMeasuredHeight())) ? cm.M(20.0f) + zw1Var.D0.getMeasuredHeight() : f44;
                                i4 = i8;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= size2) {
                                        bf2Var3 = bf2Var;
                                        z2 = true;
                                        break;
                                    }
                                    int i10 = size2;
                                    ug7 ug7Var = (ug7) arrayList8.get(i9);
                                    ArrayList arrayList9 = arrayList8;
                                    int i11 = i9;
                                    if (zw1Var.r6[ug7.B0(ug7Var.k) == zw1Var.o6 ? (char) 0 : (char) 1].indexOfKey(ug7Var.f1()) < 0) {
                                        bf2Var3 = bf2Var;
                                        z2 = false;
                                        break;
                                    } else {
                                        i9 = i11 + 1;
                                        arrayList8 = arrayList9;
                                        size2 = i10;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - ezVar2.e()) - zw1Var.Ed) - cm.M(9.0f);
                                gt1 gt1Var2 = zw1Var.a2;
                                float d = measuredHeight3 - (gt1Var2 != null ? gt1Var2.d() : f3);
                                gt1 gt1Var3 = zw1Var.a2;
                                canvas3.clipRect(f3, f39 + (gt1Var3 != null ? gt1Var3.e() : f3), getMeasuredWidth(), d);
                                canvas3.translate(f3, zw1Var.D0.getY());
                                boolean z6 = og7Var.k;
                                boolean z7 = og7Var.l;
                                arrayList6 = arrayList4;
                                ezVar = ezVar2;
                                bf2Var2 = bf2Var3;
                                num = null;
                                f6 = 1.0f;
                                og7Var.m.J0(canvas, (int) f40, (int) M, (int) f42, (int) M2, z6, z7, z2, 0);
                                canvas.restore();
                                z = true;
                                if (bf2Var2 != null && bf2Var2.getPhotoImage().E()) {
                                    invalidate();
                                }
                                float left = zw1Var.D0.getLeft();
                                float right = zw1Var.D0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - ezVar.e()) - zw1Var.Ed) - zw1Var.x7(akc.c)) - cm.M(f7);
                                gt1Var = zw1Var.a2;
                                if (gt1Var == null) {
                                    float max = Math.max(0.0f, gt1Var.e());
                                    f9 = Math.max(0.0f, zw1Var.a2.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                ot1Var = zw1Var.d0;
                                if (ot1Var != null && (wz1Var = ot1Var.q0) != null) {
                                    f9 = Math.max(f9, !wz1Var.f ? 0.0f : Math.max(0.0f, wz1Var.getMeasuredHeight() - (wz1Var.c.getTranslationY() + wz1Var.e)));
                                }
                                float f45 = f39 + f8;
                                float f46 = measuredHeight4 - f9;
                                if (bf2Var2 != null || !bf2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + zw1Var.D0.getLeft());
                                    f45 = Math.max(f45, view.getY() + zw1Var.D0.getY());
                                    right = Math.min(right, view.getX() + zw1Var.D0.getLeft() + view.getMeasuredWidth());
                                    f46 = Math.min(f46, view.getY() + zw1Var.D0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f46;
                                f11 = f45;
                                float f47 = right;
                                float max2 = Math.max(left, zw1Var.s7());
                                if (f11 >= f10) {
                                    if (view.getAlpha() != f6) {
                                        canvas4 = canvas;
                                        canvas4.saveLayerAlpha(max2, f11, f47, f10, (int) (view.getAlpha() * 255.0f), 31);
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
                                    if (bf2Var2 != null) {
                                        bf2Var2.setInvalidatesParent(true);
                                        bf2Var2.setScrimReaction(zw1Var.i9);
                                    } else if (hn1Var != null) {
                                        hn1Var.setInvalidatesParent(true);
                                        hn1Var.setScrimReaction(zw1Var.i9);
                                    }
                                    canvas4.clipRect(f15, f25, f16, f13);
                                    canvas4.translate(view.getX() + zw1Var.D0.getLeft(), view.getY() + zw1Var.D0.getY());
                                    if (bf2Var2 != null && pg7Var2 == null && bf2Var2.K0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, bf2Var2.getPaddingTop());
                                        bf2Var2.L0(canvas4, true, false);
                                        canvas4.restore();
                                    }
                                    if (bf2Var2 != null && pg7Var2 == null) {
                                        bf2Var2.a1(canvas4, zw1Var.h9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (bf2Var2 == null || !bf2Var2.n2()) {
                                        f12 = f25;
                                        f14 = 0.0f;
                                    } else {
                                        canvas4.save();
                                        f12 = f25;
                                        f14 = 0.0f;
                                        canvas4.translate(0.0f, bf2Var2.getPaddingTop());
                                        bf2Var2.h1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (hn1Var != null) {
                                        hn1Var.J(canvas4);
                                    }
                                    canvas4.restore();
                                    if (bf2Var2 != null) {
                                        bf2Var2.setInvalidatesParent(false);
                                        bf2Var2.setScrimReaction(num);
                                    } else if (hn1Var != null) {
                                        hn1Var.setInvalidatesParent(false);
                                        hn1Var.setScrimReaction(num);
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
                                mg7Var2 = mg7Var;
                                if (mg7Var2 != null) {
                                    if (bf2Var2 != null) {
                                    }
                                    num2 = zw1Var.i9;
                                    if (num2 == null && bf2Var2 != null && pg7Var2 == null) {
                                        if (zw1Var.Z8 != null) {
                                            zw1Var.a9.reset();
                                            float measuredWidth3 = getMeasuredWidth() / zw1Var.X8.getWidth();
                                            zw1Var.a9.postScale(measuredWidth3, measuredWidth3);
                                            zw1Var.Y8.setLocalMatrix(zw1Var.a9);
                                            zw1Var.Z8.setAlpha((int) (zw1Var.h9 * 255.0f));
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), zw1Var.Z8);
                                        } else {
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            zw1Var.b9.setAlpha((int) (zw1Var.d9 * 255.0f * zw1Var.g9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), zw1Var.b9);
                                        }
                                        if (f11 < f10) {
                                            float f48 = (zw1Var.d9 * zw1Var.g9) / f36;
                                            float alpha = view3.getAlpha() * zw1Var.g9;
                                            if (alpha < f6) {
                                                int i12 = (int) (alpha * 255.0f);
                                                f22 = f14;
                                                canvas5 = canvas;
                                                f23 = f13;
                                                float f49 = f12;
                                                canvas5.saveLayerAlpha(f21, f49, f20, f23, i12, 31);
                                                f24 = f49;
                                            } else {
                                                canvas5 = canvas;
                                                f22 = f14;
                                                f23 = f13;
                                                f24 = f12;
                                                canvas5.save();
                                            }
                                            canvas5.clipRect(f21, f24, f20, f23);
                                            canvas5.translate(view3.getX() + zw1Var.D0.getLeft(), view3.getY() + zw1Var.D0.getY() + view3.getPaddingTop());
                                            bf2Var2.u1(canvas5, zw1Var.i9, f48, zw1Var.e9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + zw1Var.D0.getLeft(), view3.getY() + zw1Var.D0.getY() + view3.getPaddingTop());
                                            f17 = f22;
                                            f18 = f39;
                                            bf2Var2.v1(this, canvas5, zw1Var.j9, zw1Var.i9, f48);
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
                                        if (num2 != null && hn1Var != null) {
                                            wk9 wk9Var2 = hn1Var.d0;
                                            if (zw1Var.Z8 == null) {
                                                zw1Var.a9.reset();
                                                float measuredWidth4 = getMeasuredWidth() / zw1Var.X8.getWidth();
                                                zw1Var.a9.postScale(measuredWidth4, measuredWidth4);
                                                zw1Var.Y8.setLocalMatrix(zw1Var.a9);
                                                zw1Var.Z8.setAlpha((int) (zw1Var.h9 * 255.0f));
                                                nv1Var2 = this;
                                                hn1Var2 = hn1Var;
                                                wk9Var = wk9Var2;
                                                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), zw1Var.Z8);
                                            } else {
                                                nv1Var2 = this;
                                                wk9Var = wk9Var2;
                                                hn1Var2 = hn1Var;
                                                zw1Var.b9.setAlpha((int) (zw1Var.d9 * 255.0f * zw1Var.g9));
                                                canvas.drawRect(0.0f, 0.0f, nv1Var2.getMeasuredWidth(), nv1Var2.getMeasuredHeight(), zw1Var.b9);
                                            }
                                            if (f11 < f10) {
                                                float f54 = (zw1Var.d9 * zw1Var.g9) / f36;
                                                float alpha2 = view7.getAlpha() * zw1Var.g9;
                                                if (alpha2 < f6) {
                                                    canvas.saveLayerAlpha(f51, f53, f50, f52, (int) (alpha2 * 255.0f), 31);
                                                    f52 = f52;
                                                    f19 = f53;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f19 = f53;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f51, f19, f50, f52);
                                                canvas3.translate(view7.getX() + zw1Var.D0.getLeft(), view7.getY() + zw1Var.D0.getY() + view7.getPaddingTop());
                                                Integer num3 = zw1Var.i9;
                                                boolean z8 = zw1Var.e9;
                                                wk9Var.getClass();
                                                hn1 hn1Var3 = hn1Var2;
                                                hn1Var3.e0(f17, f17);
                                                wk9 wk9Var3 = wk9Var;
                                                wk9Var3.A = f54;
                                                wk9Var3.B = z8;
                                                wk9Var3.d(canvas3, hn1Var3.A0.c, num3);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + zw1Var.D0.getLeft(), view7.getY() + zw1Var.D0.getY() + view7.getPaddingTop());
                                                int i13 = zw1Var.j9;
                                                Integer num4 = zw1Var.i9;
                                                wk9Var3.getClass();
                                                hn1Var3.e0(f17, f17);
                                                wk9Var3.A = f54;
                                                wk9Var3.f(nv1Var2, canvas3, i13, num4);
                                                canvas3.restore();
                                            }
                                            canvas3 = canvas;
                                        }
                                    }
                                    nv1Var2 = this;
                                    canvas3 = canvas;
                                } else if (!mg7Var2.h) {
                                    if (mg7Var2.a == 0) {
                                    }
                                    if (mg7Var2 != null || (mg7Var2.l & bf2Var2.z()) != 0) {
                                        arrayList5.add(bf2Var2);
                                    }
                                    if (mg7Var2 != null) {
                                        int i14 = mg7Var2.l;
                                        if ((i14 & 8) != 0) {
                                        }
                                        num2 = zw1Var.i9;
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
                                            wk9 wk9Var22 = hn1Var.d0;
                                            if (zw1Var.Z8 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                            canvas3 = canvas;
                                        }
                                        nv1Var2 = this;
                                        canvas3 = canvas;
                                    }
                                    arrayList6.add(bf2Var2);
                                    num2 = zw1Var.i9;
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
                                    nv1Var2 = this;
                                    canvas3 = canvas;
                                }
                                if (mg7Var2 != null || mg7Var2.h) {
                                    arrayList3.add(bf2Var2);
                                }
                                if (mg7Var2 != null || (mg7Var2.a == 0 && mg7Var2.c == 0 && bf2Var2.m2())) {
                                    arrayList2.add(bf2Var2);
                                }
                                if (mg7Var2 != null) {
                                }
                                arrayList5.add(bf2Var2);
                                if (mg7Var2 != null) {
                                }
                                arrayList6.add(bf2Var2);
                                num2 = zw1Var.i9;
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
                                nv1Var2 = this;
                                canvas3 = canvas;
                            } else {
                                view = childAt;
                                i4 = i8;
                                arrayList5 = arrayList;
                                bf2Var2 = bf2Var;
                                arrayList6 = arrayList4;
                                ezVar = ezVar2;
                                num = null;
                                f6 = 1.0f;
                            }
                        }
                        z = z5;
                        if (bf2Var2 != null) {
                            invalidate();
                        }
                        float left2 = zw1Var.D0.getLeft();
                        float right2 = zw1Var.D0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - ezVar.e()) - zw1Var.Ed) - zw1Var.x7(akc.c)) - cm.M(f7);
                        gt1Var = zw1Var.a2;
                        if (gt1Var == null) {
                        }
                        ot1Var = zw1Var.d0;
                        if (ot1Var != null) {
                            f9 = Math.max(f9, !wz1Var.f ? 0.0f : Math.max(0.0f, wz1Var.getMeasuredHeight() - (wz1Var.c.getTranslationY() + wz1Var.e)));
                        }
                        float f452 = f39 + f8;
                        float f462 = measuredHeight42 - f9;
                        if (bf2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + zw1Var.D0.getLeft());
                        f452 = Math.max(f452, view.getY() + zw1Var.D0.getY());
                        right2 = Math.min(right2, view.getX() + zw1Var.D0.getLeft() + view.getMeasuredWidth());
                        f462 = Math.min(f462, view.getY() + zw1Var.D0.getY() + view.getMeasuredHeight());
                        f10 = f462;
                        f11 = f452;
                        float f472 = right2;
                        float max22 = Math.max(left2, zw1Var.s7());
                        if (f11 >= f10) {
                        }
                        mg7Var2 = mg7Var;
                        if (mg7Var2 != null) {
                        }
                        if (mg7Var2 != null) {
                        }
                        arrayList3.add(bf2Var2);
                        if (mg7Var2 != null) {
                        }
                        arrayList2.add(bf2Var2);
                        if (mg7Var2 != null) {
                        }
                        arrayList5.add(bf2Var2);
                        if (mg7Var2 != null) {
                        }
                        arrayList6.add(bf2Var2);
                        num2 = zw1Var.i9;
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
                        nv1Var2 = this;
                        canvas3 = canvas;
                    } else {
                        f6 = 1.0f;
                        pg7Var2 = currentMessagesGroup;
                        i3 = childCount;
                        i4 = i8;
                        z = z5;
                        ezVar = ezVar2;
                        f17 = f3;
                        f18 = f39;
                        nv1Var2 = this;
                    }
                    i8 = i4 + 1;
                    y = f18;
                    nv1Var3 = nv1Var2;
                    ezVar2 = ezVar;
                    f = f6;
                    currentMessagesGroup = pg7Var2;
                    childCount = i3;
                    f2 = f17;
                    z5 = z;
                }
                nv1Var = nv1Var3;
                pg7 pg7Var3 = currentMessagesGroup;
                f5 = f;
                float f55 = y;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i15 = 0; i15 < size3; i15++) {
                        nv1Var.S(canvas3, f55, (bf2) arrayList3.get(i15), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i16 = i2; i16 < size4; i16++) {
                        nv1Var.S(canvas3, f55, (bf2) arrayList2.get(i16), 1);
                    }
                    arrayList2.clear();
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i17 = i2; i17 < size5; i17++) {
                        bf2 bf2Var6 = (bf2) arrayList.get(i17);
                        if (bf2Var6.getCurrentPosition() != null || bf2Var6.getTransitionParams().x0) {
                            nv1Var.S(canvas3, f55, bf2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i18 = i2; i18 < size6; i18++) {
                        bf2 bf2Var7 = (bf2) arrayList4.get(i18);
                        if (bf2Var7.getCurrentPosition() != null || bf2Var7.getTransitionParams().x0) {
                            nv1Var.S(canvas3, f55, bf2Var7, 3);
                        }
                    }
                }
                if (zw1Var.i9 != null && pg7Var3 != null) {
                    if (zw1Var.Z8 != null) {
                        zw1Var.a9.reset();
                        float measuredWidth5 = nv1Var.getMeasuredWidth() / zw1Var.X8.getWidth();
                        zw1Var.a9.postScale(measuredWidth5, measuredWidth5);
                        zw1Var.Y8.setLocalMatrix(zw1Var.a9);
                        zw1Var.Z8.setAlpha((int) (zw1Var.h9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, nv1Var.getMeasuredWidth(), nv1Var.getMeasuredHeight(), zw1Var.Z8);
                        canvas3 = canvas;
                    } else {
                        zw1Var.b9.setAlpha((int) (zw1Var.d9 * 255.0f * zw1Var.g9));
                        canvas.drawRect(0.0f, 0.0f, nv1Var.getMeasuredWidth(), nv1Var.getMeasuredHeight(), zw1Var.b9);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i19 = i2; i19 < size7; i19++) {
                        bf2 bf2Var8 = (bf2) arrayList4.get(i19);
                        if (bf2Var8.getCurrentPosition() != null || bf2Var8.getTransitionParams().x0) {
                            nv1Var.S(canvas3, f55, bf2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
                if (zw1Var.i9 == null) {
                    float f56 = zw1Var.g9;
                    if (f56 < f5) {
                        if (zw1Var.Z8 != null) {
                            zw1Var.a9.reset();
                            float measuredWidth6 = nv1Var.getMeasuredWidth() / zw1Var.X8.getWidth();
                            zw1Var.a9.postScale(measuredWidth6, measuredWidth6);
                            zw1Var.Y8.setLocalMatrix(zw1Var.a9);
                            zw1Var.Z8.setAlpha((int) (zw1Var.h9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, nv1Var.getMeasuredWidth(), nv1Var.getMeasuredHeight(), zw1Var.Z8);
                            canvas3 = canvas;
                        } else {
                            zw1Var.b9.setAlpha((int) ((f5 - f56) * zw1Var.d9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, nv1Var.getMeasuredWidth(), nv1Var.getMeasuredHeight(), zw1Var.b9);
                            canvas3 = canvas;
                        }
                    }
                }
            }
            nv1Var = nv1Var3;
            f5 = 1.0f;
            f3 = 0.0f;
            f4 = 20.0f;
            if (zw1Var.i9 == null) {
            }
        } else {
            canvas3 = canvas;
            nv1Var = nv1Var3;
            f3 = 0.0f;
            f4 = 20.0f;
        }
        if (zw1Var.f9 != null || zw1Var.sa.a.size() > 0) {
            gt1 gt1Var4 = zw1Var.a2;
            if (gt1Var4 == null || gt1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, zw1Var.B1, SystemClock.uptimeMillis());
            }
            ft1 ft1Var = zw1Var.p3;
            if (ft1Var != null && ft1Var.getTag() != null) {
                super.drawChild(canvas3, zw1Var.p3, SystemClock.uptimeMillis());
            }
            et1 et1Var = zw1Var.q3;
            if (et1Var != null && et1Var.getTag() != null) {
                super.drawChild(canvas3, zw1Var.q3, SystemClock.uptimeMillis());
            }
            jr4 jr4Var = zw1Var.P9;
            if (jr4Var != null) {
                super.drawChild(canvas3, jr4Var, SystemClock.uptimeMillis());
            }
            jh9 jh9Var = zw1Var.Da;
            if (jh9Var != null) {
                super.drawChild(canvas3, jh9Var, SystemClock.uptimeMillis());
            }
            pr5 pr5Var3 = zw1Var.w2;
            if (pr5Var3 != null) {
                super.drawChild(canvas3, pr5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = zw1Var.Q3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, zw1Var.Q3, SystemClock.uptimeMillis());
            }
            ku1 ku1Var = zw1Var.R3;
            if (ku1Var != null && ku1Var.getVisibility() == 0) {
                super.drawChild(canvas3, zw1Var.R3, SystemClock.uptimeMillis());
            }
            pr5 pr5Var4 = zw1Var.P1;
            if (pr5Var4 != null && pr5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, zw1Var.P1, SystemClock.uptimeMillis());
            }
            xu1 xu1Var = zw1Var.T1;
            if (xu1Var != null && xu1Var.getVisibility() == 0) {
                super.drawChild(canvas3, zw1Var.T1, SystemClock.uptimeMillis());
            }
            pr5 pr5Var5 = zw1Var.R1;
            if (pr5Var5 != null && pr5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, zw1Var.R1, SystemClock.uptimeMillis());
            }
            ot1 ot1Var2 = zw1Var.d0;
            if (ot1Var2 != null && ot1Var2.P != null) {
                canvas3.save();
                canvas3.translate(zw1Var.d0.P.getX() + zw1Var.d0.getX(), zw1Var.d0.P.getY() + zw1Var.d0.getY());
                zw1Var.d0.P.draw(canvas3);
                canvas3.restore();
            }
        }
        if (zw1Var.Va > 0 && nv1Var.f < cm.M(f4)) {
            int themedColor = zw1Var.getThemedColor(j6c.X5);
            Paint paint = nv1Var.h0;
            if (paint == null) {
                paint = new Paint();
                nv1Var.h0 = paint;
            }
            if (nv1Var.i0 != themedColor) {
                nv1Var.i0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, nv1Var.getMeasuredHeight() - zw1Var.Va, nv1Var.getMeasuredWidth(), nv1Var.getMeasuredHeight(), nv1Var.h0);
            canvas3 = canvas6;
        }
        jg2 jg2Var = zw1Var.va;
        if (jg2Var != null && jg2Var.W > f3 && !jg2Var.V) {
            int inputBubbleTop = (int) zw1Var.X.getInputBubbleTop();
            int inputBubbleBottom = (int) zw1Var.X.getInputBubbleBottom();
            zw1 zw1Var2 = zw1Var.za;
            int i20 = inputBubbleTop - ((int) ((zw1Var2 == null ? f3 : zw1Var2.ua) * zw1Var.Aa));
            jg2 jg2Var2 = zw1Var.va;
            nv1Var.getMeasuredWidth();
            jg2Var2.b(canvas3, i20, inputBubbleBottom);
        }
        if (zw1Var.za != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, nv1Var.getMeasuredWidth(), nv1Var.getMeasuredHeight(), (int) (zw1Var.Aa * 255.0f), 31);
            canvas3 = canvas;
            zw1Var.za.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        zw1Var.db.e(canvas3);
        if (i6 >= 0) {
            canvas3.restore();
        }
        if (zw1Var.Qa) {
            canvas3.save();
            aVar = ((e) zw1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) zw1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) zw1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) zw1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (zw1Var.Ra * 255.0f), 31);
            aVar5 = ((e) zw1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        zw1 zw1Var = this.r0;
        if (zw1Var.f4 != null && motionEvent.getActionMasked() == 8) {
            zw1Var.f4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ju1 ju1Var;
        zw1 zw1Var = this.r0;
        b22 b22Var = zw1Var.f4;
        if (b22Var != null) {
            b22Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (ju1Var = zw1Var.lb) == null || !ju1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        ju1Var.a(true);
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
        wt1 wt1Var;
        aw5 aw5Var;
        aw5 aw5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        zw1 zw1Var = this.r0;
        b22 b22Var = zw1Var.f4;
        if (b22Var != null) {
            b22Var.f();
        }
        if (cm.E || zw1Var.isInBubbleMode()) {
            i84 emojiView = zw1Var.d0.getEmojiView();
            ot1 ot1Var = zw1Var.d0;
            y = emojiView != null ? ot1Var.getEmojiView().getY() : ot1Var.getY();
        } else {
            y = zw1Var.d0.getY();
        }
        View view = zw1Var.f9;
        if (view != null) {
            aVar = ((e) zw1Var).actionBar;
        }
        ot1 ot1Var2 = zw1Var.d0;
        if (ot1Var2 == null || !ot1Var2.r4 || motionEvent.getY() >= y) {
            zw1Var.M9 = motionEvent.getY();
            v4c m = zw1Var.A9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!zw1Var.A9.w() || !zw1Var.A9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                jt1 jt1Var = zw1Var.I1;
                if (jt1Var != null) {
                    if (zw1Var.M3 != null) {
                        z = jt1Var.B(motionEvent);
                        if (zw1Var.I1.L) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !zw1Var.A9.w() || (motionEvent.getY() >= zw1Var.D0.getTop() && motionEvent.getY() <= zw1Var.D0.getBottom())) {
                            wt1Var = zw1Var.cb;
                            if (!wt1Var.n) {
                                return wt1Var.h(motionEvent);
                            }
                            pp4 pp4Var = pp4.f;
                            if (pp4Var == null || !pp4Var.a) {
                                if (zw1Var.isInPreviewMode() && zw1Var.pa) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (zw1Var.B1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                p97 p97Var = zw1Var.B1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (p97Var != null) {
                                                    ((dx1) p97Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = cm.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], cm.M(56.0f) + i4, cm.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        ss1 ss1Var = zw1Var.s1;
                                        if (ss1Var != null) {
                                            ss1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = cm.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], zw1Var.s1.getMeasuredWidth() + i5, zw1Var.s1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.m0 = motionEvent.getX();
                                                    this.n0 = motionEvent.getY();
                                                    this.o0 = SystemClock.elapsedRealtime();
                                                    this.p0 = z3;
                                                    ss1 ss1Var2 = zw1Var.s1;
                                                    if (ss1Var2 != null) {
                                                        ss1Var2.l0.c(z3);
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
                                        ss1 ss1Var3 = zw1Var.s1;
                                        if (ss1Var3 != null) {
                                            ss1Var3.l0.c(false);
                                        }
                                        if (this.p0 || (cff.a(this.m0, this.n0, motionEvent.getX(), motionEvent.getY()) < cm.M(6.0f) && SystemClock.elapsedRealtime() - this.o0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.p0) {
                                                aw5Var2 = ((e) zw1Var).parentLayout;
                                                zw1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) aw5Var2).R(ProfileActivity.i3(zw1Var.o6));
                                            } else {
                                                aw5Var = ((e) zw1Var).parentLayout;
                                                ((ActionBarLayout) aw5Var).o();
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
                                nd0 nd0Var = (nd0) pp4.p().d;
                                if (nd0Var != null) {
                                    nd0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (zw1Var.A9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = jt1Var.e;
                        if (jt1Var.L) {
                            jt1Var.M = true;
                            jt1Var.L = false;
                            jt1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                jt1Var.F(view2, jt1Var.H ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            jt1Var.d = 0;
                            jt1Var.c = 1.0f;
                            f3d f3dVar = jt1Var.Q;
                            if (f3dVar != null) {
                                f3dVar.g(1.0f, 0, jt1Var.b);
                            }
                            jt1Var.x(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                wt1Var = zw1Var.cb;
                if (!wt1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zw1 zw1Var = this.r0;
        fjc fjcVar = zw1Var.q0;
        float progress = (view == fjcVar || (view != null && (view == this.P || view == this.Q)) || view == zw1Var.c0 || (view instanceof i3b) || fjcVar == null) ? 0.0f : fjcVar.getProgress() * zw1Var.q0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public zw1 getChatActivity() {
        return this.r0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.r0.getThemedColor(j6c.oa);
        ColorDrawable colorDrawable = this.q0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.q0 = new ColorDrawable(themedColor);
        }
        return this.q0;
    }

    @Override // l4b
    public int getKeyboardHeight() {
        if (this.r0.vb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // l4b
    public Drawable getNewDrawable() {
        zw1 zw1Var = this.r0;
        if (zw1Var.X7()) {
            return getCompactBackground();
        }
        Drawable m = zw1Var.Ka.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // l4b
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.r0.Ka.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        aw5 aw5Var;
        aw5 aw5Var2;
        aw5 aw5Var3;
        xs1 xs1Var;
        super.onAttachedToWindow();
        zw1 zw1Var = this.r0;
        if (zw1Var.vb) {
            this.L.b = zw1Var.p1;
        } else {
            aw5Var = ((e) zw1Var).parentLayout;
            if (aw5Var != null) {
                aw5Var2 = ((e) zw1Var).parentLayout;
                if (((ActionBarLayout) aw5Var2).b) {
                    kb kbVar = this.L;
                    aw5Var3 = ((e) zw1Var).parentLayout;
                    kbVar.b = (FrameLayout) aw5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.L.c();
        zw1Var.d0.setAdjustPanLayoutHelper(this.L);
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null && ((ug7Var.l4() || ug7.Q4(ug7Var.k)) && ug7Var.T == 0 && ug7.B0(ug7Var.k) == zw1Var.o6)) {
            MediaController.x().o0(zw1Var.k6(false), zw1Var.P8, zw1Var.N8, true);
        }
        jg2 jg2Var = zw1Var.va;
        if (jg2Var != null) {
            jg2Var.J.H();
            rm rmVar = jg2Var.p0;
            if (rmVar != null && (xs1Var = jg2Var.e0) != null) {
                rmVar.b(xs1Var);
            }
            v18.f(jg2Var.i0).b(jg2Var, 2);
        }
        zw1Var.db.i();
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        xs1 xs1Var;
        super.onDetachedFromWindow();
        this.L.d();
        zw1 zw1Var = this.r0;
        jg2 jg2Var = zw1Var.va;
        if (jg2Var != null) {
            v18.f(jg2Var.i0).n(jg2Var, 2);
            jg2Var.J.J();
            rm rmVar = jg2Var.p0;
            if (rmVar != null && (xs1Var = jg2Var.e0) != null) {
                rmVar.o(xs1Var);
            }
            jg2Var.U = 0.0f;
            jg2Var.T = 0L;
            zw1Var.va = null;
        }
        zw1Var.db.j();
        cm.f3(new vc((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        zw1 zw1Var;
        ea1 ea1Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (ea1Var = (zw1Var = this.r0).Q2) == null || !ea1Var.a() || zw1Var.Q2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Rd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        zw1 zw1Var = this.r0;
        ez ezVar = zw1Var.w;
        int i12 = (measuredWidth - zw1Var.Sb) - zw1Var.Tb;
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
                int i15 = i14 & v18.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    g = wz8.g(i12, measuredWidth2, 2, zw1Var.Sb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = zw1Var.Sb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) zw1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) zw1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) zw1Var).actionBar;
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
                            if (childAt != zw1Var.sa && childAt != zw1Var.Da && childAt != zw1Var.X && !(childAt instanceof qr5) && childAt != zw1Var.q0) {
                                if (childAt instanceof v4c) {
                                    i10 = zw1Var.gb;
                                } else if (childAt == zw1Var.i1) {
                                    aVar3 = ((e) zw1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) zw1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (zw1Var.d0.X0(childAt)) {
                                    if (!cm.E) {
                                        z2 = ((e) zw1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = zw1Var.d0.getBottom();
                                        }
                                    }
                                    i9 = zw1Var.d0.getTop() - childAt.getMeasuredHeight();
                                    M = cm.M(1.0f);
                                    i9 += M;
                                } else {
                                    ot1 ot1Var = zw1Var.d0;
                                    if (ot1Var != null && (childAt == ot1Var.G2 || childAt == ot1Var.F2)) {
                                        i9 = wz8.C(7.0f, ezVar.e(), i9);
                                        i6 -= cm.M(3.0f);
                                    } else if (childAt == zw1Var.O2) {
                                        i9 = wz8.C(7.0f, ezVar.e(), i9);
                                    } else if (ot1Var != null && childAt == ot1Var.i1) {
                                        i9 = wz8.C(9.0f, ezVar.e(), i9);
                                    } else if (childAt == zw1Var.D0 || childAt == zw1Var.B0 || childAt == zw1Var.p3 || childAt == zw1Var.q3 || childAt == zw1Var.r3) {
                                        i10 = zw1Var.gb;
                                    } else if (childAt != zw1Var.U) {
                                        aVar = ((e) zw1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (zw1Var.isInPreviewMode()) {
                                                M = cm.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == zw1Var.N8) {
                                            aVar2 = ((e) zw1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != zw1Var.t3 && childAt != zw1Var.u3 && childAt != zw1Var.A0) {
                                            if (childAt instanceof vh7) {
                                                i9 = cm.m;
                                            } else if (childAt != zw1Var.Y) {
                                                if (childAt != zw1Var.f4) {
                                                }
                                            }
                                        }
                                    } else if (ot1Var.c1()) {
                                        i9 -= cm.M(48.0f);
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
                    g = (measuredWidth - zw1Var.Tb) - measuredWidth2;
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
        zw1Var.R7();
        zw1Var.T7();
        zw1Var.Dd(false, false);
        K();
        zw1Var.L5();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04f3 A[EDGE_INSN: B:246:0x04f3->B:247:0x04f3 BREAK  A[LOOP:1: B:135:0x028d->B:149:0x04ee], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0522  */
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
        w41 w41Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ss1 ss1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        r6 r6Var;
        a aVar8;
        t7 t7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        zw1 zw1Var = this.r0;
        ez ezVar = zw1Var.w;
        int i7 = (size - zw1Var.Sb) - zw1Var.Tb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        t95 t95Var = zw1Var.Q.a;
        if (t95Var instanceof x95) {
            x95 x95Var = (x95) t95Var;
            x95Var.h = i7;
            x95Var.n = size2;
        }
        int i8 = 0;
        if (this.c0 != i7) {
            zw1Var.W4 = false;
            this.c0 = makeMeasureSpec;
            z4 = ((e) zw1Var).inPreviewMode;
            if (z4 || (user = zw1Var.f) == null || !user.self) {
                zw1Var.qa = false;
            } else {
                t3b titleTextView = zw1Var.s1.getTitleTextView();
                if (i7 - cm.M(152.0f) > cm.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !zw1Var.ra;
                    zw1Var.qa = z5;
                    if (!z5 || zw1Var.ra || muc.x(zw1Var.f)) {
                        ss1Var = zw1Var.s1;
                        if (ss1Var != null && ss1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) zw1Var.s1.getLayoutParams()).rightMargin = cm.M(zw1Var.j4 != 3 && ((t7Var = zw1Var.p0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        ss1 ss1Var2 = zw1Var.s1;
                        if (ss1Var2 != null && ss1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) zw1Var.s1.getLayoutParams()).rightMargin = cm.M(52.0f);
                        }
                    }
                    if (zw1Var.qa) {
                        t7 t7Var4 = zw1Var.m0;
                        if (t7Var4 != null) {
                            t7Var4.S(40);
                        }
                        t7 t7Var5 = zw1Var.s0;
                        if (t7Var5 != null) {
                            t7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) zw1Var).actionBar;
                        if (!aVar8.r0 && (t7Var3 = zw1Var.s0) != null) {
                            t7Var3.setVisibility(0);
                        }
                        t7 t7Var6 = zw1Var.m0;
                        if (t7Var6 != null) {
                            t7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) zw1Var).actionBar;
                    if (!aVar7.r0 && (r6Var = zw1Var.t0) != null) {
                        r6Var.e((zw1Var.ra || zw1Var.qa) ? 8 : 0);
                    }
                    t7Var2 = zw1Var.m0;
                    if (t7Var2 != null) {
                        TLRPC.UserFull userFull = zw1Var.w8;
                        if (zw1Var.ra) {
                            t7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            t7Var2.S(32);
                        }
                    }
                    zw1Var.W4 = false;
                } else {
                    zw1Var.qa = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            ss1Var = zw1Var.s1;
            if (ss1Var != null) {
                ((ViewGroup.MarginLayoutParams) zw1Var.s1.getLayoutParams()).rightMargin = cm.M(zw1Var.j4 != 3 && ((t7Var = zw1Var.p0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (zw1Var.qa) {
            }
            aVar7 = ((e) zw1Var).actionBar;
            if (!aVar7.r0) {
                r6Var.e((zw1Var.ra || zw1Var.qa) ? 8 : 0);
            }
            t7Var2 = zw1Var.m0;
            if (t7Var2 != null) {
            }
            zw1Var.W4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) zw1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) zw1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) zw1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + zw1Var.Ua >= cm.M(20.0f);
        if (this.b0 != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (zw1Var.Va > 0 && keyboardHeight <= cm.M(20.0f)) {
            i3 = zw1Var.Va;
            zw1Var.Ua = i3;
        } else if (keyboardHeight <= cm.M(20.0f)) {
            i3 = zw1Var.d0.W0() ? zw1Var.d0.getEmojiPadding() : 0;
            zw1Var.Ua = i3;
        } else {
            zw1Var.Ua = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + zw1Var.Ua >= cm.M(20.0f);
        if (MediaController.x().y0 != null && MediaController.x().y0.l4() && z6 != z7) {
            for (int i9 = 0; i9 < zw1Var.D0.getChildCount(); i9++) {
                View childAt = zw1Var.D0.getChildAt(i9);
                if (childAt instanceof bf2) {
                    ug7 messageObject = ((bf2) childAt).getMessageObject();
                    if (messageObject.l4() && MediaController.x().H(messageObject)) {
                        zw1Var.D0.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0) {
                            zw1Var.F0.h1(U, (int) (((((zw1Var.D0.getMeasuredHeight() - zw1Var.V9) - zw1Var.hb) + ((this.f + zw1Var.Ua) - r1)) - (z7 ? cm.u : cm.e3(zw1Var.i8(), zw1Var.X7()))) / 2.0f), false);
                            zw1Var.G0.g(U);
                            this.L.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(zw1Var.d0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) zw1Var).inPreviewMode;
                            if (!z || zw1Var.vb) {
                                this.a0 = 0;
                            } else {
                                this.a0 = zw1Var.d0.getMeasuredHeight();
                            }
                            zw1Var.gb = 0;
                            zw1Var.hb = 0;
                            if (hwa.f() && !zw1Var.vb && zw1Var.K != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = zw1Var.L;
                                zw1Var.gb = i11;
                                zw1Var.hb = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != zw1Var.d0) {
                                    aVar4 = ((e) zw1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == zw1Var.D0 || childAt2 == zw1Var.B0 || (childAt2 instanceof v4c)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(cm.M(10.0f), zw1Var.gb + size2 + zw1Var.hb), TLObject.FLAG_30));
                                        } else if (childAt2 == zw1Var.U) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = cm.M(10.0f);
                                            int i13 = i10 - this.a0;
                                            z3 = ((e) zw1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, cm.M((zw1Var.d0.c1() ? 48 : i8) + 2) + (i13 - (z3 ? cm.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == zw1Var.t3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            zw1Var.t3.setInternalPadding(cm.M(12.0f) + ezVar.e() + ((int) zw1Var.Fd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == zw1Var.u3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - ezVar.e()) - ((int) zw1Var.Fd)) - cm.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == zw1Var.i1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (zw1Var.d0.X0(childAt2)) {
                                            p02 p02Var = zw1Var.d0.z2;
                                            if (childAt2 == p02Var && p02Var != null) {
                                                i12 = p02Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) zw1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.a0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, cm.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (cm.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.a0) + measuredHeight) - cm.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, cm.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            gt1 gt1Var = zw1Var.a2;
                                            if (childAt2 == gt1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gt1Var.getLayoutParams();
                                                pd7 adapter = zw1Var.a2.getAdapter();
                                                if (adapter.A0 == null || adapter.l0) {
                                                    zw1Var.a2.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    zw1Var.a2.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == zw1Var.A9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + zw1Var.gb;
                                                if (keyboardHeight <= cm.M(20.0f) || getLayoutParams().height >= 0 || zw1Var.vb) {
                                                    ov1 ov1Var = zw1Var.A9;
                                                    ov1Var.d0 = 0;
                                                    ov1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    ov1 ov1Var2 = zw1Var.A9;
                                                    ov1Var2.d0 = keyboardHeight;
                                                    ov1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof vh7) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - cm.m) - cm.n, TLObject.FLAG_30));
                                            } else if (childAt2 == zw1Var.j2) {
                                                aVar5 = ((e) zw1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) zw1Var).actionBar;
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
                            if (zw1Var.V4) {
                                zw1Var.W4 = true;
                                zw1Var.R7();
                                zw1Var.T7();
                                zw1Var.V4 = false;
                                xs1 xs1Var = zw1Var.D0;
                                xs1Var.measure(View.MeasureSpec.makeMeasureSpec(xs1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zw1Var.D0.getMeasuredHeight(), TLObject.FLAG_30));
                                zw1Var.W4 = false;
                            }
                            i5 = zw1Var.Q4;
                            if (i5 != -1) {
                                cm.f3(new ce((Object) this, i5, (byte) 21));
                                zw1Var.Q4 = -1;
                            }
                            w41Var = w41.x;
                            if (w41Var != null && zw1Var.id != null) {
                                w41Var.l();
                            }
                            zw1Var.k5();
                            this.b0 = size2;
                        }
                    }
                }
            }
        }
        iz1 iz1Var = zw1Var.d0.P4;
        cm.r(iz1Var);
        iz1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(zw1Var.d0, makeMeasureSpec, 0, i2, 0);
        z = ((e) zw1Var).inPreviewMode;
        if (z) {
        }
        this.a0 = 0;
        zw1Var.gb = 0;
        zw1Var.hb = 0;
        if (hwa.f()) {
            int i112 = zw1Var.L;
            zw1Var.gb = i112;
            zw1Var.hb = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (zw1Var.V4) {
        }
        i5 = zw1Var.Q4;
        if (i5 != -1) {
        }
        w41Var = w41.x;
        if (w41Var != null) {
            w41Var.l();
        }
        zw1Var.k5();
        this.b0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        zw1 zw1Var = this.r0;
        um0.d(zw1Var.V8, zw1Var.fragmentView);
        zw1Var.W8.d();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.r0.W4) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        zw1 zw1Var = this.r0;
        zw1Var.Y9 = i2;
        zw1Var.R7();
        zw1Var.T7();
    }
}
