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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nu1 extends oya {
    public int U;
    public int V;
    public int W;
    public final ArrayList a0;
    public final ArrayList b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public Paint e0;
    public int f0;
    public final lu1 g0;
    public final lu1 h0;
    public final RectF i0;
    public float j0;
    public float k0;
    public long l0;
    public boolean m0;
    public ColorDrawable n0;
    public final /* synthetic */ zv1 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [lu1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [lu1] */
    public nu1(zv1 zv1Var, Context context, tr5 tr5Var) {
        super(context, tr5Var);
        this.o0 = zv1Var;
        final byte b = 0;
        this.U = 0;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.g0 = new vp5(this) { // from class: lu1
            public final /* synthetic */ nu1 b;

            {
                this.b = this;
            }

            @Override // vp5
            public final void a(erb erbVar, RectF rectF) {
                byte b2 = b;
                erbVar.b = true;
            }

            @Override // vp5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zv1 zv1Var2 = this.b.o0;
                        if (zv1Var2.B0.f1() && zv1Var2.B0.getOverScrollMode() != 2) {
                            zv1Var2.B0.e(canvas, rectF);
                            break;
                        } else {
                            zv1Var2.B0.H1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = zv1Var2.B0.getChildCount();
                                yr1 yr1Var = zv1Var2.B0;
                                if (i >= childCount) {
                                    yr1Var.I1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = yr1Var.getChildAt(i);
                                    if (!zv1Var2.Wa(childAt, rectF)) {
                                        if (childAt instanceof yd2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            yd2 yd2Var = (yd2) childAt;
                                            if (yd2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, yd2Var.W);
                                                yd2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            zv1Var2.B0.drawChild(canvas, childAt, uptimeMillis);
                                            if (yd2Var.s2()) {
                                                canvas.save();
                                                canvas.translate(yd2Var.getX(), yd2Var.getY());
                                                yd2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof im1;
                                            yr1 yr1Var2 = zv1Var2.B0;
                                            if (z) {
                                                yr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((im1) childAt).K(canvas);
                                                canvas.restore();
                                            } else {
                                                yr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        nu1 nu1Var = this.b;
                        zv1 zv1Var3 = nu1Var.o0;
                        RectF rectF2 = nu1Var.i0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nu1Var.getWidth(), nu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zv1Var3.Jd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, p0c.k0(p0c.p1(f * 0.85f, zv1Var3.getThemedColor(p0c.X5))));
                            }
                            dm0.b(nu1Var.g0, canvas, rectF, zv1Var3.B0, nu1Var, i2);
                            cv cvVar = zv1Var3.b4;
                            if (cvVar != null) {
                                dm0.b(cvVar, canvas, rectF, cvVar, nu1Var, i3);
                            }
                            ks1 ks1Var = zv1Var3.G1;
                            if (ks1Var != null && ks1Var.getVisibility() == 0) {
                                int childCount2 = zv1Var3.G1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zv1Var3.G1.getChildAt(i4);
                                    if ((childAt2 instanceof iw1) && childAt2.getVisibility() == 0) {
                                        nu1 nu1Var2 = ((iw1) childAt2).a.n1;
                                        dm0.a(nu1Var2.h0, canvas, rectF, nu1Var2, nu1Var);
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
        this.h0 = new vp5(this) { // from class: lu1
            public final /* synthetic */ nu1 b;

            {
                this.b = this;
            }

            @Override // vp5
            public final void a(erb erbVar, RectF rectF) {
                byte b22 = b2;
                erbVar.b = true;
            }

            @Override // vp5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zv1 zv1Var2 = this.b.o0;
                        if (zv1Var2.B0.f1() && zv1Var2.B0.getOverScrollMode() != 2) {
                            zv1Var2.B0.e(canvas, rectF);
                            break;
                        } else {
                            zv1Var2.B0.H1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = zv1Var2.B0.getChildCount();
                                yr1 yr1Var = zv1Var2.B0;
                                if (i >= childCount) {
                                    yr1Var.I1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = yr1Var.getChildAt(i);
                                    if (!zv1Var2.Wa(childAt, rectF)) {
                                        if (childAt instanceof yd2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            yd2 yd2Var = (yd2) childAt;
                                            if (yd2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, yd2Var.W);
                                                yd2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            zv1Var2.B0.drawChild(canvas, childAt, uptimeMillis);
                                            if (yd2Var.s2()) {
                                                canvas.save();
                                                canvas.translate(yd2Var.getX(), yd2Var.getY());
                                                yd2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof im1;
                                            yr1 yr1Var2 = zv1Var2.B0;
                                            if (z) {
                                                yr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((im1) childAt).K(canvas);
                                                canvas.restore();
                                            } else {
                                                yr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        nu1 nu1Var = this.b;
                        zv1 zv1Var3 = nu1Var.o0;
                        RectF rectF2 = nu1Var.i0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nu1Var.getWidth(), nu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zv1Var3.Jd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, p0c.k0(p0c.p1(f * 0.85f, zv1Var3.getThemedColor(p0c.X5))));
                            }
                            dm0.b(nu1Var.g0, canvas, rectF, zv1Var3.B0, nu1Var, i2);
                            cv cvVar = zv1Var3.b4;
                            if (cvVar != null) {
                                dm0.b(cvVar, canvas, rectF, cvVar, nu1Var, i3);
                            }
                            ks1 ks1Var = zv1Var3.G1;
                            if (ks1Var != null && ks1Var.getVisibility() == 0) {
                                int childCount2 = zv1Var3.G1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zv1Var3.G1.getChildAt(i4);
                                    if ((childAt2 instanceof iw1) && childAt2.getVisibility() == 0) {
                                        nu1 nu1Var2 = ((iw1) childAt2).a.n1;
                                        dm0.a(nu1Var2.h0, canvas, rectF, nu1Var2, nu1Var);
                                    }
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.i0 = new RectF();
        this.I = new mu1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        zv1 zv1Var = this.o0;
        zv1Var.n1.setTranslationY(f);
        aVar = ((e) zv1Var).actionBar;
        aVar.setTranslationY(0.0f);
        gt1 gt1Var = zv1Var.bc;
        if (gt1Var != null) {
            gt1Var.setTranslationY(zv1Var.E1 != null ? r2.getCurrentHeight() : 0);
        }
        in5 in5Var = zv1Var.M1;
        if (in5Var != null) {
            in5Var.setTranslationY(0.0f);
        }
        in5 in5Var2 = zv1Var.L1;
        if (in5Var2 != null) {
            in5Var2.setTranslationY(0.0f);
        }
        zv1Var.g1.setTranslationY(0.0f);
        zv1Var.S.setTranslationY(0.0f);
        zv1Var.X9 = 0.0f;
        zv1Var.n1.setBackgroundTranslation(0);
        r rVar = zv1Var.r3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        k91 k91Var = zv1Var.O2;
        if (k91Var != null) {
            fm0 fm0Var = (fm0) k91Var.b;
            fm0Var.u = 0.0f;
            fm0Var.d.invalidate();
        }
        zv1Var.setFragmentPanTranslationOffset(0);
        zv1Var.L7();
    }

    @Override // oya
    public final boolean H() {
        return false;
    }

    @Override // oya
    public final boolean I() {
        return false;
    }

    @Override // oya
    public final int J() {
        l51 l51Var = this.o0.Z1;
        if (l51Var == null || !l51Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // oya
    public final void N(Drawable drawable) {
        zv1 zv1Var = this.o0;
        j9d j9dVar = zv1Var.Z;
        p55 c = j9dVar.c(drawable);
        float B = bm.B(j9dVar.b(c));
        float B2 = bm.B(j9dVar.a(c));
        zv1Var.Hc = B <= 0.721f;
        zv1Var.Ic = B2 <= 0.9f;
        zv1Var.O.a = c;
        y55 y55Var = zv1Var.K;
        if (y55Var != null) {
            Iterator it = y55Var.w.iterator();
            while (it.hasNext()) {
                om0 om0Var = ((qm0) it.next()).h0;
                if (om0Var != null) {
                    om0Var.h = true;
                }
            }
        }
        y55 y55Var2 = zv1Var.L;
        if (y55Var2 != null) {
            Iterator it2 = y55Var2.w.iterator();
            while (it2.hasNext()) {
                om0 om0Var2 = ((qm0) it2.next()).h0;
                if (om0Var2 != null) {
                    om0Var2.h = true;
                }
            }
        }
        j02 j02Var = zv1Var.a0;
        if (j02Var != null) {
            j02Var.setOverlayColor(zv1Var.R7() ? zv1Var.getThemedColor(p0c.pa) : 0);
            zv1Var.a0.invalidate();
        }
        zb2 zb2Var = zv1Var.V;
        if (zb2Var != null) {
            zb2Var.invalidate();
        }
        zv1Var.n1.invalidate();
        Iterator it3 = zv1Var.G.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        zv1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, yd2 yd2Var, int i) {
        int save = canvas.save();
        zv1 zv1Var = this.o0;
        float x = yd2Var.getX() + zv1Var.B0.getLeft();
        float y = yd2Var.getY() + zv1Var.B0.getY() + yd2Var.getPaddingTop();
        float alpha = yd2Var.a() ? yd2Var.getAlpha() : 1.0f;
        canvas.clipRect(zv1Var.B0.getLeft(), f, zv1Var.B0.getRight(), ((((zv1Var.B0.getY() + zv1Var.B0.getMeasuredHeight()) - zv1Var.fb) - zv1Var.w.e()) - zv1Var.Dd) - bm.M(9.0f));
        canvas.translate(x, y);
        yd2Var.setInvalidatesParent(true);
        if (i == 0) {
            yd2Var.z1(alpha, canvas, true);
        } else if (i == 1) {
            yd2Var.h1(canvas, alpha);
        } else if (i == 2) {
            yd2Var.Q0(alpha, canvas, yd2Var.getCurrentPosition() != null && (yd2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = yd2Var.getCurrentPosition() != null && (yd2Var.getCurrentPosition().l & 1) == 0;
            yd2Var.V0(canvas, alpha);
            if (!z) {
                yd2Var.q1(canvas, alpha, null);
            }
        } else if (i == 4 && ((yd2Var.getCurrentPosition() == null || (yd2Var.getCurrentPosition().l & 1) != 0) && zv1Var.g9 != null)) {
            float f2 = (zv1Var.b9 * zv1Var.e9) / 0.2f;
            canvas.save();
            yd2Var.u1(canvas, zv1Var.g9, f2, zv1Var.c9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            yd2Var.v1(this, canvas, zv1Var.h9, zv1Var.g9, f2);
            canvas.restore();
        }
        yd2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x007f, code lost:
    
        if (r11 != r0.e1) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00a2, code lost:
    
        if (r11 != r0.B0) goto L64;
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
        k91 k91Var;
        a aVar;
        fc7 fc7Var;
        boolean z;
        boolean z2;
        ss1 ss1Var;
        fc7 fc7Var2;
        r rVar;
        a aVar2;
        a aVar3;
        zv1 zv1Var = this.o0;
        boolean z3 = false;
        if ((zv1Var.d9 == null && zv1Var.qa.a.size() <= 0) || (view != zv1Var.z1 && view != zv1Var.n3 && view != zv1Var.o3 && view != zv1Var.N9 && view != zv1Var.Ba && view != zv1Var.u2 && view != null && view != zv1Var.O3 && view != zv1Var.P3)) {
            if ((view != zv1Var.O3 || !PhotoViewer.s0().W0()) && (!zv1Var.wa || view != zv1Var.B0)) {
                if (zv1Var.Oa) {
                    aVar3 = ((e) zv1Var).actionBar;
                }
                if (view != zv1Var.r3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (k91Var = zv1Var.O2) != null && k91Var.a() && zv1Var.O2.getTag() != null) {
                            aVar = ((e) zv1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        fc7Var = MediaController.y().v0;
                        if (fc7Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == zv1Var.M8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) zv1Var).actionBar;
                    } else {
                        if (view != zv1Var.B0) {
                            if (view != zv1Var.V) {
                            }
                        }
                        fc7Var = MediaController.y().v0;
                        if (fc7Var == null && fc7Var.T == 0) {
                            z = fc7Var.q4();
                            if (z || fc7.V4(fc7Var.k)) {
                                z2 = true;
                                if (view == zv1Var.M8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-zv1Var.ra) - (zv1Var.ya != 0.0f ? (zv1Var.B0.getMeasuredHeight() - zv1Var.ra) * zv1Var.ya : 0.0f));
                                    if (fc7Var != null && fc7Var.D == 5) {
                                        if (p0c.e3 != null && zv1Var.O8.d) {
                                            int x = ((int) view.getX()) - bm.M(3.0f);
                                            int y = ((int) view.getY()) - bm.M(2.0f);
                                            canvas.save();
                                            canvas.scale(zv1Var.M8.getScaleX(), zv1Var.M8.getScaleY(), view.getX(), view.getY());
                                            p0c.e3.setAlpha(xw7.d4);
                                            p0c.e3.setBounds(x, y, bm.M(6.0f) + bm.f3(zv1Var.d8(), zv1Var.R7()) + x, bm.M(6.0f) + bm.f3(zv1Var.d8(), zv1Var.R7()) + y);
                                            p0c.e3.draw(canvas);
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-bm.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == zv1Var.V && (rVar = zv1Var.r3) != null && rVar.getVisibility() == 0) {
                                    super.drawChild(canvas, zv1Var.r3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == zv1Var.B0 && fc7Var.D != 5 && (ss1Var = zv1Var.M8) != null && ss1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-zv1Var.ra) - (zv1Var.ya != 0.0f ? (zv1Var.B0.getMeasuredHeight() - zv1Var.ra) * zv1Var.ya : 0.0f)) + zv1Var.sa);
                                    super.drawChild(canvas, zv1Var.M8, j);
                                    if (zv1Var.N8 != null) {
                                        canvas.save();
                                        canvas.translate(zv1Var.N8.getX(), zv1Var.B0.getY() + zv1Var.N8.getTop());
                                        yd2 yd2Var = zv1Var.N8;
                                        if (z) {
                                            yd2Var.t1(canvas);
                                            invalidate();
                                            zv1Var.N8.invalidate();
                                        } else {
                                            yd2Var.j1(canvas);
                                            yd2 yd2Var2 = zv1Var.N8;
                                            if (!yd2Var2.Y9 && ((fc7Var2 = yd2Var2.T5) == null || fc7Var2.D != 27)) {
                                                yd2Var2.z1(yd2Var2.getAlpha(), canvas, true);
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
                        if (view == zv1Var.M8) {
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
        zv1 zv1Var = this.o0;
        return view == zv1Var.O2 || view == zv1Var.G1 || view == zv1Var.N9 || view == zv1Var.a0 || view == zv1Var.a4 || view == zv1Var.o0 || (view instanceof mxa);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        zv1 zv1Var = this.o0;
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var == null || view != ps1Var.n0) {
            super.addView(view, i, layoutParams);
        } else {
            j02 j02Var = zv1Var.a0;
            int indexOfChild = j02Var != null ? indexOfChild(j02Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        ps1 ps1Var2 = zv1Var.b0;
        if (ps1Var2 != null && view == ps1Var2.n0) {
            hq0 hq0Var = (hq0) view;
            hq0Var.setBackgroundDrawable(zv1Var.M.c(hq0Var.c, zv1Var.F, false));
        }
        ps1 ps1Var3 = zv1Var.b0;
        if (ps1Var3 == null || view != (lVar = ps1Var3.D2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(zv1Var.M);
    }

    /* JADX WARN: Code restructure failed: missing block: B:300:0x0727, code lost:
    
        if (r0.getTransitionParams().x0 != false) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x076c, code lost:
    
        if ((r5 & 1) != 0) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x0734, code lost:
    
        if (r5.c != 0) goto L258;
     */
    /* JADX WARN: Removed duplicated region for block: B:241:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0777 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x088e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x08f5  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0998  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0aca  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        float f;
        float f2;
        int i2;
        Canvas canvas3;
        nu1 nu1Var;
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
        int i3;
        im1 im1Var;
        ac7 ac7Var;
        yd2 yd2Var;
        xb7 xb7Var;
        ac7 ac7Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        yd2 yd2Var2;
        ArrayList arrayList6;
        zy zyVar;
        float f6;
        float f7;
        boolean z;
        hs1 hs1Var;
        float f8;
        float f9;
        ps1 ps1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        float f14;
        float f15;
        View view2;
        float f16;
        xb7 xb7Var2;
        Integer num;
        int i6;
        nu1 nu1Var2;
        float f17;
        im1 im1Var2;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        Canvas canvas5;
        float f24;
        float f25;
        float f26;
        float f27;
        float f28;
        float f29;
        float f30;
        ry1 ry1Var;
        yd2 yd2Var3;
        boolean z2;
        a aVar6;
        float f31;
        float f32;
        a aVar7;
        int i7;
        a aVar8;
        a aVar9;
        boolean z3;
        a aVar10;
        as1 as1Var;
        nu1 nu1Var3 = this;
        zv1 zv1Var = nu1Var3.o0;
        zy zyVar2 = zv1Var.w;
        ArrayList arrayList7 = zv1Var.G6;
        zv1Var.b0.W2();
        zv1Var.Uc();
        if (zv1Var.Va || ((as1Var = zv1Var.C0) != null && as1Var.k())) {
            zv1Var.Va = false;
            zv1Var.hd();
        }
        zv1Var.Ad(false, false);
        zv1Var.jd();
        in5 in5Var = zv1Var.w2;
        if (in5Var != null && in5Var.W) {
            in5Var.A();
        }
        in5 in5Var2 = zv1Var.y2;
        if (in5Var2 != null && in5Var2.W) {
            in5Var2.A();
        }
        float f33 = 0.2f;
        float f34 = 2.0f;
        if (zv1Var.Oa) {
            aVar10 = ((e) zv1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), nu1Var3.getMeasuredWidth(), nu1Var3.getMeasuredHeight(), (int) (zv1Var.Pa * 255.0f), 31);
            float f35 = (zv1Var.Pa * 0.2f) + 0.8f;
            canvas2.scale(f35, f35, nu1Var3.getMeasuredWidth() / 2.0f, nu1Var3.getMeasuredHeight() / 2.0f);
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
            i2 = 1;
            if (i9 >= size) {
                break;
            }
            yd2 yd2Var4 = (yd2) arrayList7.get(i9);
            bc7 bc7Var = yd2Var4.getMessageObject().N1;
            if (bc7Var != null) {
                canvas2.save();
                aVar7 = ((e) zv1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) zv1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) zv1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    at1 at1Var = zv1Var.E1;
                    int currentHeight = measuredHeight + (at1Var != null ? at1Var.getCurrentHeight() : 0);
                    ns1 ns1Var = zv1Var.F1;
                    int currentHeight2 = currentHeight + (ns1Var != null ? ns1Var.getCurrentHeight() : 0);
                    z3 = ((e) zv1Var).inPreviewMode;
                    i7 = currentHeight2 + (z3 ? bm.m : 0);
                } else {
                    i7 = 0;
                }
                f31 = f34;
                f32 = f33;
                canvas2.clipRect(0.0f, i7 + zv1Var.U9, nu1Var3.getWidth(), nu1Var3.getHeight());
                ImageReceiver photoImage = yd2Var4.getPhotoImage();
                yd2Var4.getLocationInWindow(bm.R);
                int topViewEnterProgress = (int) ((zv1Var.b0.getTopViewEnterProgress() * bm.M(48.0f)) + ((int) j47.z(1.0f, bc7Var.g, yd2Var4.getTranslationY(), r9[1])));
                boolean z4 = bc7Var.h;
                float f36 = bc7Var.e;
                float f37 = bc7Var.b;
                float f38 = topViewEnterProgress;
                if (z4) {
                    canvas2.translate(f36, bm.V1(f37, f38, bc7Var.g));
                } else {
                    canvas2.translate(f36, bm.V1(f37, photoImage.r() + f38, bc7Var.g));
                }
                float f39 = bc7Var.d;
                canvas2.scale(f39, f39);
                if (!bc7Var.h) {
                    canvas2.translate(-photoImage.q(), -photoImage.r());
                }
                yd2Var4.setTimeAlpha(bc7Var.f);
                yd2Var4.draw(canvas2);
                canvas2.restore();
            } else {
                f31 = f34;
                f32 = f33;
            }
            i9++;
            f34 = f31;
            f33 = f32;
        }
        float f40 = f34;
        float f41 = f33;
        if (zv1Var.g9 == null || zv1Var.d9 == null) {
            if (zv1Var.X8 != null) {
                zv1Var.Y8.reset();
                float measuredWidth = nu1Var3.getMeasuredWidth() / zv1Var.V8.getWidth();
                zv1Var.Y8.postScale(measuredWidth, measuredWidth);
                zv1Var.W8.setLocalMatrix(zv1Var.Y8);
                zv1Var.X8.setAlpha((int) (zv1Var.f9 * 255.0f));
                if (zv1Var.X8.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, nu1Var3.getMeasuredWidth(), nu1Var3.getMeasuredHeight(), zv1Var.X8);
                }
            } else {
                zv1Var.Z8.setAlpha((int) (zv1Var.b9 * 255.0f * (zv1Var.d9 != null ? zv1Var.e9 : 1.0f)));
                if (zv1Var.Z8.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, nu1Var3.getMeasuredWidth(), nu1Var3.getMeasuredHeight(), zv1Var.Z8);
                }
            }
        }
        if (zv1Var.g9 != null && zv1Var.i9) {
            nu1Var3.invalidate();
        }
        View view3 = zv1Var.d9;
        if (view3 != null) {
            if (view3 == zv1Var.z1) {
                float f42 = zv1Var.e9;
                if (f42 < 1.0f) {
                    zv1Var.Z8.setAlpha((int) ((1.0f - f42) * zv1Var.b9 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, nu1Var3.getMeasuredWidth(), nu1Var3.getMeasuredHeight(), zv1Var.Z8);
                } else {
                    canvas3 = canvas;
                }
            } else if (view3 instanceof ImageView) {
                int save = canvas.save();
                if (zv1Var.e9 < 1.0f) {
                    canvas3 = canvas;
                    canvas3.saveLayerAlpha(zv1Var.d9.getLeft(), zv1Var.d9.getTop(), zv1Var.d9.getRight(), zv1Var.d9.getBottom(), (int) (zv1Var.e9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                }
                canvas3.translate(zv1Var.d9.getLeft(), zv1Var.d9.getTop());
                View view4 = zv1Var.d9;
                aVar6 = ((e) zv1Var).actionBar;
                if (view4 == aVar6.getBackButton()) {
                    canvas3.translate(zv1Var.d9.getX() - zv1Var.d9.getLeft(), 0.0f);
                    float measuredWidth2 = zv1Var.d9.getMeasuredWidth() / f40;
                    float measuredHeight2 = zv1Var.d9.getMeasuredHeight() / f40;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, zv1Var.a9);
                }
                zv1Var.d9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f43 = zv1Var.e9;
                if (f43 < 1.0f) {
                    zv1Var.Z8.setAlpha((int) ((1.0f - f43) * zv1Var.b9 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, nu1Var3.getMeasuredWidth(), nu1Var3.getMeasuredHeight(), zv1Var.Z8);
                }
            } else {
                canvas3 = canvas;
                float y = ((zv1Var.B0.getY() + zv1Var.T9) - zv1Var.V9) - bm.M(4.0f);
                View view5 = zv1Var.d9;
                ac7 currentMessagesGroup = view5 instanceof yd2 ? ((yd2) view5).getCurrentMessagesGroup() : null;
                int childCount = zv1Var.B0.getChildCount();
                int i10 = 0;
                boolean z5 = false;
                while (true) {
                    arrayList = nu1Var3.c0;
                    f4 = 20.0f;
                    arrayList2 = nu1Var3.b0;
                    arrayList3 = nu1Var3.a0;
                    f3 = f2;
                    arrayList4 = nu1Var3.d0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = zv1Var.B0.getChildAt(i10);
                    if (childAt instanceof yd2) {
                        yd2Var = (yd2) childAt;
                        ac7Var = yd2Var.getCurrentMessagesGroup();
                        xb7Var = yd2Var.getCurrentPosition();
                        im1Var = null;
                    } else {
                        im1Var = childAt instanceof im1 ? (im1) childAt : null;
                        ac7Var = null;
                        yd2Var = null;
                        xb7Var = null;
                    }
                    float f44 = y;
                    if ((childAt == zv1Var.d9 || (currentMessagesGroup != null && currentMessagesGroup == ac7Var)) && childAt.getAlpha() != f3) {
                        if (z5 || yd2Var == null || currentMessagesGroup == null) {
                            ac7Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            yd2Var2 = yd2Var;
                            arrayList6 = arrayList4;
                            zyVar = zyVar2;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            zb7 zb7Var = currentMessagesGroup.m;
                            ac7Var2 = currentMessagesGroup;
                            yd2 yd2Var5 = zb7Var.m;
                            i4 = childCount;
                            if (yd2Var5 != null) {
                                float W1 = yd2Var5.W1(true);
                                float f45 = zb7Var.a + W1 + zb7Var.e;
                                float f46 = zb7Var.b + zb7Var.f;
                                float f47 = zb7Var.c + W1 + zb7Var.g;
                                float f48 = f46;
                                float f49 = zb7Var.d + zb7Var.h;
                                if (!zb7Var.j) {
                                    f48 = zb7Var.m.getTranslationY() + f48;
                                    f49 = zb7Var.m.getTranslationY() + f49;
                                }
                                float M = f48 < (zv1Var.T9 - ((float) zv1Var.V9)) - ((float) bm.M(20.0f)) ? (zv1Var.T9 - zv1Var.V9) - bm.M(20.0f) : f48;
                                view = childAt;
                                float M2 = f49 > ((float) (bm.M(20.0f) + zv1Var.B0.getMeasuredHeight())) ? bm.M(20.0f) + zv1Var.B0.getMeasuredHeight() : f49;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        yd2Var3 = yd2Var;
                                        z2 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    fc7 fc7Var = (fc7) arrayList8.get(i11);
                                    ArrayList arrayList9 = arrayList8;
                                    int i13 = i11;
                                    if (zv1Var.p6[fc7.E0(fc7Var.k) == zv1Var.m6 ? (char) 0 : (char) 1].indexOfKey(fc7Var.i1()) < 0) {
                                        yd2Var3 = yd2Var;
                                        z2 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        arrayList8 = arrayList9;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - zyVar2.e()) - zv1Var.Dd) - bm.M(9.0f);
                                hs1 hs1Var2 = zv1Var.Y1;
                                float d = measuredHeight3 - (hs1Var2 != null ? hs1Var2.d() : f3);
                                hs1 hs1Var3 = zv1Var.Y1;
                                canvas3.clipRect(f3, f44 + (hs1Var3 != null ? hs1Var3.e() : f3), getMeasuredWidth(), d);
                                canvas3.translate(f3, zv1Var.B0.getY());
                                boolean z6 = zb7Var.k;
                                boolean z7 = zb7Var.l;
                                arrayList6 = arrayList4;
                                zyVar = zyVar2;
                                yd2Var2 = yd2Var3;
                                f6 = 1.0f;
                                zb7Var.m.K0(canvas, (int) f45, (int) M, (int) f47, (int) M2, z6, z7, z2, 0);
                                canvas.restore();
                                z = true;
                                if (yd2Var2 != null && yd2Var2.getPhotoImage().E()) {
                                    invalidate();
                                }
                                float left = zv1Var.B0.getLeft();
                                float right = zv1Var.B0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - zyVar.e()) - zv1Var.Dd) - zv1Var.r7(gec.c)) - bm.M(f7);
                                hs1Var = zv1Var.Y1;
                                if (hs1Var == null) {
                                    float max = Math.max(0.0f, hs1Var.e());
                                    f9 = Math.max(0.0f, zv1Var.Y1.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                ps1Var = zv1Var.b0;
                                if (ps1Var != null && (ry1Var = ps1Var.n0) != null) {
                                    f9 = Math.max(f9, !ry1Var.f ? 0.0f : Math.max(0.0f, ry1Var.getMeasuredHeight() - (ry1Var.c.getTranslationY() + ry1Var.e)));
                                }
                                float f50 = f44 + f8;
                                float f51 = measuredHeight4 - f9;
                                if (yd2Var2 != null || !yd2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + zv1Var.B0.getLeft());
                                    f50 = Math.max(f50, view.getY() + zv1Var.B0.getY());
                                    right = Math.min(right, view.getX() + zv1Var.B0.getLeft() + view.getMeasuredWidth());
                                    f51 = Math.min(f51, view.getY() + zv1Var.B0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f51;
                                f11 = f50;
                                float f52 = right;
                                float max2 = Math.max(left, zv1Var.m7());
                                if (f11 >= f10) {
                                    if (view.getAlpha() != f6) {
                                        canvas4 = canvas;
                                        canvas4.saveLayerAlpha(max2, f11, f52, f10, (int) (view.getAlpha() * 255.0f), 31);
                                        f13 = f11;
                                        f15 = f10;
                                        f27 = max2;
                                        f28 = f52;
                                    } else {
                                        canvas4 = canvas;
                                        f13 = f11;
                                        f15 = f10;
                                        f27 = max2;
                                        f28 = f52;
                                        canvas4.save();
                                    }
                                    if (yd2Var2 != null) {
                                        yd2Var2.setInvalidatesParent(true);
                                        yd2Var2.setScrimReaction(zv1Var.g9);
                                    } else if (im1Var != null) {
                                        im1Var.setInvalidatesParent(true);
                                        im1Var.setScrimReaction(zv1Var.g9);
                                    }
                                    canvas4.clipRect(f27, f13, f28, f15);
                                    canvas4.translate(view.getX() + zv1Var.B0.getLeft(), view.getY() + zv1Var.B0.getY());
                                    if (yd2Var2 != null && ac7Var2 == null && yd2Var2.L0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, yd2Var2.getPaddingTop());
                                        yd2Var2.M0(canvas4, true, false);
                                        canvas4.restore();
                                    }
                                    if (yd2Var2 != null && ac7Var2 == null) {
                                        float f53 = zv1Var.f9;
                                        if (yd2Var2.B2()) {
                                            f29 = 0.0f;
                                            f30 = Math.max(0.0f, f53);
                                        } else {
                                            f29 = 0.0f;
                                            f30 = 0.0f;
                                        }
                                        yd2Var2.se = f30;
                                        if (yd2Var2.B2() && yd2Var2.T5 != null && f53 > f29) {
                                            if (yd2Var2.ie == null) {
                                                yd2Var2.ie = new Paint(1);
                                            }
                                            RectF rectF = bm.P;
                                            f14 = f28;
                                            f12 = f27;
                                            rectF.set(0.0f, yd2Var2.getPaddingTop() - yd2Var2.getCompactMessageSpacing(), yd2Var2.getMeasuredWidth(), yd2Var2.getMeasuredHeight());
                                            yd2Var2.ie.setColor(fp2.l(p0c.p1(0.83f, p0c.u0(p0c.sd, yd2Var2.ic)), p0c.u0(p0c.oa, yd2Var2.ic)));
                                            yd2Var2.ie.setAlpha((int) (r3.getAlpha() * f53));
                                            canvas4.drawRect(rectF, yd2Var2.ie);
                                            view2 = view;
                                            view2.draw(canvas4);
                                            if (yd2Var2 == null && yd2Var2.s2()) {
                                                canvas4.save();
                                                f16 = 0.0f;
                                                canvas4.translate(0.0f, yd2Var2.getPaddingTop());
                                                yd2Var2.i1(canvas4);
                                                canvas4.restore();
                                            } else {
                                                f16 = 0.0f;
                                            }
                                            if (im1Var != null) {
                                                im1Var.K(canvas4);
                                            }
                                            canvas4.restore();
                                            if (yd2Var2 == null) {
                                                yd2Var2.setInvalidatesParent(false);
                                                yd2Var2.setScrimReaction(null);
                                            } else if (im1Var != null) {
                                                im1Var.setInvalidatesParent(false);
                                                im1Var.setScrimReaction(null);
                                            }
                                        }
                                    }
                                    f14 = f28;
                                    f12 = f27;
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (yd2Var2 == null) {
                                    }
                                    f16 = 0.0f;
                                    if (im1Var != null) {
                                    }
                                    canvas4.restore();
                                    if (yd2Var2 == null) {
                                    }
                                } else {
                                    canvas4 = canvas;
                                    f12 = max2;
                                    f13 = f11;
                                    f14 = f52;
                                    f15 = f10;
                                    view2 = view;
                                    f16 = 0.0f;
                                }
                                xb7Var2 = xb7Var;
                                if (xb7Var2 != null) {
                                    if (yd2Var2 != null) {
                                    }
                                    num = zv1Var.g9;
                                    if (num == null && yd2Var2 != null && ac7Var2 == null) {
                                        if (zv1Var.X8 != null) {
                                            zv1Var.Y8.reset();
                                            float measuredWidth3 = getMeasuredWidth() / zv1Var.V8.getWidth();
                                            zv1Var.Y8.postScale(measuredWidth3, measuredWidth3);
                                            zv1Var.W8.setLocalMatrix(zv1Var.Y8);
                                            zv1Var.X8.setAlpha((int) (zv1Var.f9 * 255.0f));
                                            f22 = f16;
                                            f23 = f12;
                                            i6 = 1;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), zv1Var.X8);
                                        } else {
                                            f22 = f16;
                                            f23 = f12;
                                            i6 = 1;
                                            zv1Var.Z8.setAlpha((int) (zv1Var.b9 * 255.0f * zv1Var.e9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), zv1Var.Z8);
                                        }
                                        if (f11 < f10) {
                                            float f54 = (zv1Var.b9 * zv1Var.e9) / f41;
                                            float alpha = view2.getAlpha() * zv1Var.e9;
                                            if (alpha < f6) {
                                                int i14 = (int) (alpha * 255.0f);
                                                float f55 = f13;
                                                canvas5 = canvas;
                                                float f56 = f23;
                                                f24 = f15;
                                                float f57 = f14;
                                                canvas5.saveLayerAlpha(f56, f55, f57, f24, i14, 31);
                                                f26 = f56;
                                                f13 = f55;
                                                f25 = f57;
                                            } else {
                                                canvas5 = canvas;
                                                f24 = f15;
                                                f25 = f14;
                                                f26 = f23;
                                                canvas5.save();
                                            }
                                            canvas5.clipRect(f26, f13, f25, f24);
                                            canvas5.translate(view2.getX() + zv1Var.B0.getLeft(), view2.getY() + zv1Var.B0.getY() + view2.getPaddingTop());
                                            yd2Var2.u1(canvas5, zv1Var.g9, f54, zv1Var.c9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view2.getX() + zv1Var.B0.getLeft(), view2.getY() + zv1Var.B0.getY() + view2.getPaddingTop());
                                            f17 = f22;
                                            yd2Var2.v1(this, canvas5, zv1Var.h9, zv1Var.g9, f54);
                                            nu1Var2 = this;
                                            canvas.restore();
                                            canvas3 = canvas;
                                            f18 = f17;
                                            z5 = z;
                                        } else {
                                            nu1Var2 = this;
                                            canvas3 = canvas;
                                            f18 = f22;
                                            z5 = z;
                                        }
                                    } else {
                                        i6 = 1;
                                        nu1Var2 = this;
                                        f17 = f16;
                                        float f58 = f15;
                                        float f59 = f14;
                                        float f60 = f12;
                                        if (num != null && im1Var != null) {
                                            if (zv1Var.X8 == null) {
                                                zv1Var.Y8.reset();
                                                float measuredWidth4 = nu1Var2.getMeasuredWidth() / zv1Var.V8.getWidth();
                                                zv1Var.Y8.postScale(measuredWidth4, measuredWidth4);
                                                zv1Var.W8.setLocalMatrix(zv1Var.Y8);
                                                zv1Var.X8.setAlpha((int) (zv1Var.f9 * 255.0f));
                                                im1Var2 = im1Var;
                                                canvas.drawRect(0.0f, 0.0f, nu1Var2.getMeasuredWidth(), nu1Var2.getMeasuredHeight(), zv1Var.X8);
                                            } else {
                                                im1Var2 = im1Var;
                                                zv1Var.Z8.setAlpha((int) (zv1Var.b9 * 255.0f * zv1Var.e9));
                                                canvas.drawRect(0.0f, 0.0f, nu1Var2.getMeasuredWidth(), nu1Var2.getMeasuredHeight(), zv1Var.Z8);
                                            }
                                            if (f11 >= f10) {
                                                float f61 = (zv1Var.b9 * zv1Var.e9) / f41;
                                                float alpha2 = view2.getAlpha() * zv1Var.e9;
                                                if (alpha2 < f6) {
                                                    f19 = f59;
                                                    float f62 = f13;
                                                    f21 = f60;
                                                    canvas.saveLayerAlpha(f21, f62, f19, f58, (int) (alpha2 * 255.0f), 31);
                                                    f58 = f58;
                                                    f20 = f62;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f19 = f59;
                                                    f20 = f13;
                                                    f21 = f60;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f21, f20, f19, f58);
                                                canvas3.translate(view2.getX() + zv1Var.B0.getLeft(), view2.getY() + zv1Var.B0.getY() + view2.getPaddingTop());
                                                Integer num2 = zv1Var.g9;
                                                boolean z8 = zv1Var.c9;
                                                wf9 wf9Var = im1Var2.a0;
                                                wf9Var.getClass();
                                                im1Var2.e0(0.0f, 0.0f);
                                                wf9Var.A = f61;
                                                wf9Var.B = z8;
                                                wf9Var.d(canvas3, im1Var2.x0.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view2.getX() + zv1Var.B0.getLeft(), view2.getY() + zv1Var.B0.getY() + view2.getPaddingTop());
                                                int i15 = zv1Var.h9;
                                                Integer num3 = zv1Var.g9;
                                                wf9 wf9Var2 = im1Var2.a0;
                                                wf9Var2.getClass();
                                                f18 = 0.0f;
                                                im1Var2.e0(0.0f, 0.0f);
                                                wf9Var2.A = f61;
                                                wf9Var2.f(nu1Var2, canvas3, i15, num3);
                                                canvas3.restore();
                                            } else {
                                                canvas3 = canvas;
                                                f18 = 0.0f;
                                            }
                                            z5 = z;
                                        }
                                        canvas3 = canvas;
                                        f18 = f17;
                                        z5 = z;
                                    }
                                } else if (!xb7Var2.h) {
                                    if (xb7Var2.a == 0) {
                                    }
                                    if (xb7Var2 != null || (xb7Var2.l & yd2Var2.B()) != 0) {
                                        arrayList5.add(yd2Var2);
                                    }
                                    if (xb7Var2 != null) {
                                        int i16 = xb7Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = zv1Var.g9;
                                        if (num == null) {
                                        }
                                        i6 = 1;
                                        nu1Var2 = this;
                                        f17 = f16;
                                        float f582 = f15;
                                        float f592 = f14;
                                        float f602 = f12;
                                        if (num != null) {
                                            if (zv1Var.X8 == null) {
                                            }
                                            if (f11 >= f10) {
                                            }
                                            z5 = z;
                                        }
                                        canvas3 = canvas;
                                        f18 = f17;
                                        z5 = z;
                                    }
                                    arrayList6.add(yd2Var2);
                                    num = zv1Var.g9;
                                    if (num == null) {
                                    }
                                    i6 = 1;
                                    nu1Var2 = this;
                                    f17 = f16;
                                    float f5822 = f15;
                                    float f5922 = f14;
                                    float f6022 = f12;
                                    if (num != null) {
                                    }
                                    canvas3 = canvas;
                                    f18 = f17;
                                    z5 = z;
                                }
                                if (xb7Var2 != null || xb7Var2.h) {
                                    arrayList3.add(yd2Var2);
                                }
                                if (xb7Var2 != null || (xb7Var2.a == 0 && xb7Var2.c == 0 && yd2Var2.r2())) {
                                    arrayList2.add(yd2Var2);
                                }
                                if (xb7Var2 != null) {
                                }
                                arrayList5.add(yd2Var2);
                                if (xb7Var2 != null) {
                                }
                                arrayList6.add(yd2Var2);
                                num = zv1Var.g9;
                                if (num == null) {
                                }
                                i6 = 1;
                                nu1Var2 = this;
                                f17 = f16;
                                float f58222 = f15;
                                float f59222 = f14;
                                float f60222 = f12;
                                if (num != null) {
                                }
                                canvas3 = canvas;
                                f18 = f17;
                                z5 = z;
                            } else {
                                view = childAt;
                                i5 = i10;
                                arrayList5 = arrayList;
                                yd2Var2 = yd2Var;
                                arrayList6 = arrayList4;
                                zyVar = zyVar2;
                                f6 = 1.0f;
                            }
                        }
                        z = z5;
                        if (yd2Var2 != null) {
                            invalidate();
                        }
                        float left2 = zv1Var.B0.getLeft();
                        float right2 = zv1Var.B0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - zyVar.e()) - zv1Var.Dd) - zv1Var.r7(gec.c)) - bm.M(f7);
                        hs1Var = zv1Var.Y1;
                        if (hs1Var == null) {
                        }
                        ps1Var = zv1Var.b0;
                        if (ps1Var != null) {
                            f9 = Math.max(f9, !ry1Var.f ? 0.0f : Math.max(0.0f, ry1Var.getMeasuredHeight() - (ry1Var.c.getTranslationY() + ry1Var.e)));
                        }
                        float f502 = f44 + f8;
                        float f512 = measuredHeight42 - f9;
                        if (yd2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + zv1Var.B0.getLeft());
                        f502 = Math.max(f502, view.getY() + zv1Var.B0.getY());
                        right2 = Math.min(right2, view.getX() + zv1Var.B0.getLeft() + view.getMeasuredWidth());
                        f512 = Math.min(f512, view.getY() + zv1Var.B0.getY() + view.getMeasuredHeight());
                        f10 = f512;
                        f11 = f502;
                        float f522 = right2;
                        float max22 = Math.max(left2, zv1Var.m7());
                        if (f11 >= f10) {
                        }
                        xb7Var2 = xb7Var;
                        if (xb7Var2 != null) {
                        }
                        if (xb7Var2 != null) {
                        }
                        arrayList3.add(yd2Var2);
                        if (xb7Var2 != null) {
                        }
                        arrayList2.add(yd2Var2);
                        if (xb7Var2 != null) {
                        }
                        arrayList5.add(yd2Var2);
                        if (xb7Var2 != null) {
                        }
                        arrayList6.add(yd2Var2);
                        num = zv1Var.g9;
                        if (num == null) {
                        }
                        i6 = 1;
                        nu1Var2 = this;
                        f17 = f16;
                        float f582222 = f15;
                        float f592222 = f14;
                        float f602222 = f12;
                        if (num != null) {
                        }
                        canvas3 = canvas;
                        f18 = f17;
                        z5 = z;
                    } else {
                        f6 = 1.0f;
                        i6 = 1;
                        nu1Var2 = this;
                        ac7Var2 = currentMessagesGroup;
                        i4 = childCount;
                        i5 = i10;
                        zyVar = zyVar2;
                        f18 = f3;
                    }
                    i10 = i5 + 1;
                    f2 = f18;
                    nu1Var3 = nu1Var2;
                    zyVar2 = zyVar;
                    f = f6;
                    y = f44;
                    currentMessagesGroup = ac7Var2;
                    childCount = i4;
                    i2 = i6;
                }
                ac7 ac7Var3 = currentMessagesGroup;
                int i17 = i2;
                f5 = f;
                float f63 = y;
                nu1Var = nu1Var3;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i18 = 0; i18 < size3; i18++) {
                        nu1Var.S(canvas3, f63, (yd2) arrayList3.get(i18), 0);
                    }
                    i3 = 0;
                    arrayList3.clear();
                } else {
                    i3 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i19 = i3; i19 < size4; i19++) {
                        nu1Var.S(canvas3, f63, (yd2) arrayList2.get(i19), i17);
                    }
                    arrayList2.clear();
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i20 = i3; i20 < size5; i20++) {
                        yd2 yd2Var6 = (yd2) arrayList.get(i20);
                        if (yd2Var6.getCurrentPosition() != null || yd2Var6.getTransitionParams().x0) {
                            nu1Var.S(canvas3, f63, yd2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i21 = i3; i21 < size6; i21++) {
                        yd2 yd2Var7 = (yd2) arrayList4.get(i21);
                        if (yd2Var7.getCurrentPosition() != null || yd2Var7.getTransitionParams().x0) {
                            nu1Var.S(canvas3, f63, yd2Var7, 3);
                        }
                    }
                }
                if (zv1Var.g9 != null && ac7Var3 != null) {
                    if (zv1Var.X8 != null) {
                        zv1Var.Y8.reset();
                        float measuredWidth5 = nu1Var.getMeasuredWidth() / zv1Var.V8.getWidth();
                        zv1Var.Y8.postScale(measuredWidth5, measuredWidth5);
                        zv1Var.W8.setLocalMatrix(zv1Var.Y8);
                        zv1Var.X8.setAlpha((int) (zv1Var.f9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), zv1Var.X8);
                        canvas3 = canvas;
                    } else {
                        zv1Var.Z8.setAlpha((int) (zv1Var.b9 * 255.0f * zv1Var.e9));
                        canvas.drawRect(0.0f, 0.0f, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), zv1Var.Z8);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i22 = i3; i22 < size7; i22++) {
                        yd2 yd2Var8 = (yd2) arrayList4.get(i22);
                        if (yd2Var8.getCurrentPosition() != null || yd2Var8.getTransitionParams().x0) {
                            nu1Var.S(canvas3, f63, yd2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
                if (zv1Var.g9 == null) {
                    float f64 = zv1Var.e9;
                    if (f64 < f5) {
                        if (zv1Var.X8 != null) {
                            zv1Var.Y8.reset();
                            float measuredWidth6 = nu1Var.getMeasuredWidth() / zv1Var.V8.getWidth();
                            zv1Var.Y8.postScale(measuredWidth6, measuredWidth6);
                            zv1Var.W8.setLocalMatrix(zv1Var.Y8);
                            zv1Var.X8.setAlpha((int) (zv1Var.f9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), zv1Var.X8);
                            canvas3 = canvas;
                        } else {
                            zv1Var.Z8.setAlpha((int) ((f5 - f64) * zv1Var.b9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), zv1Var.Z8);
                            canvas3 = canvas;
                        }
                    }
                }
            }
            nu1Var = nu1Var3;
            f5 = 1.0f;
            f3 = 0.0f;
            f4 = 20.0f;
            if (zv1Var.g9 == null) {
            }
        } else {
            canvas3 = canvas;
            nu1Var = nu1Var3;
            f3 = 0.0f;
            f4 = 20.0f;
        }
        if (zv1Var.d9 != null || zv1Var.qa.a.size() > 0) {
            hs1 hs1Var4 = zv1Var.Y1;
            if (hs1Var4 == null || hs1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, zv1Var.z1, SystemClock.uptimeMillis());
            }
            gs1 gs1Var = zv1Var.n3;
            if (gs1Var != null && gs1Var.getTag() != null) {
                super.drawChild(canvas3, zv1Var.n3, SystemClock.uptimeMillis());
            }
            fs1 fs1Var = zv1Var.o3;
            if (fs1Var != null && fs1Var.getTag() != null) {
                super.drawChild(canvas3, zv1Var.o3, SystemClock.uptimeMillis());
            }
            on4 on4Var = zv1Var.N9;
            if (on4Var != null) {
                super.drawChild(canvas3, on4Var, SystemClock.uptimeMillis());
            }
            jc9 jc9Var = zv1Var.Ba;
            if (jc9Var != null) {
                super.drawChild(canvas3, jc9Var, SystemClock.uptimeMillis());
            }
            in5 in5Var3 = zv1Var.u2;
            if (in5Var3 != null) {
                super.drawChild(canvas3, in5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = zv1Var.O3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, zv1Var.O3, SystemClock.uptimeMillis());
            }
            lt1 lt1Var = zv1Var.P3;
            if (lt1Var != null && lt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, zv1Var.P3, SystemClock.uptimeMillis());
            }
            in5 in5Var4 = zv1Var.N1;
            if (in5Var4 != null && in5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, zv1Var.N1, SystemClock.uptimeMillis());
            }
            yt1 yt1Var = zv1Var.R1;
            if (yt1Var != null && yt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, zv1Var.R1, SystemClock.uptimeMillis());
            }
            in5 in5Var5 = zv1Var.P1;
            if (in5Var5 != null && in5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, zv1Var.P1, SystemClock.uptimeMillis());
            }
            ps1 ps1Var2 = zv1Var.b0;
            if (ps1Var2 != null && ps1Var2.M != null) {
                canvas3.save();
                canvas3.translate(zv1Var.b0.M.getX() + zv1Var.b0.getX(), zv1Var.b0.M.getY() + zv1Var.b0.getY());
                zv1Var.b0.M.draw(canvas3);
                canvas3.restore();
            }
        }
        if (zv1Var.Ta > 0 && nu1Var.f < bm.M(f4)) {
            int themedColor = zv1Var.getThemedColor(p0c.X5);
            Paint paint = nu1Var.e0;
            if (paint == null) {
                paint = new Paint();
                nu1Var.e0 = paint;
            }
            if (nu1Var.f0 != themedColor) {
                nu1Var.f0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, nu1Var.getMeasuredHeight() - zv1Var.Ta, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), nu1Var.e0);
            canvas3 = canvas6;
        }
        hf2 hf2Var = zv1Var.ta;
        if (hf2Var != null && hf2Var.d()) {
            int inputBubbleTop = (int) zv1Var.V.getInputBubbleTop();
            int inputBubbleBottom = (int) zv1Var.V.getInputBubbleBottom();
            zv1 zv1Var2 = zv1Var.xa;
            int i23 = inputBubbleTop - ((int) ((zv1Var2 == null ? f3 : zv1Var2.sa) * zv1Var.ya));
            hf2 hf2Var2 = zv1Var.ta;
            nu1Var.getMeasuredWidth();
            hf2Var2.b(canvas3, i23, inputBubbleBottom);
        }
        if (zv1Var.xa != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), (int) (zv1Var.ya * 255.0f), 31);
            canvas3 = canvas;
            zv1Var.xa.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        zv1Var.bb.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (zv1Var.Oa) {
            canvas3.save();
            aVar = ((e) zv1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) zv1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) zv1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) zv1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (zv1Var.Pa * 255.0f), 31);
            aVar5 = ((e) zv1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        zv1 zv1Var = this.o0;
        if (zv1Var.d4 != null && motionEvent.getActionMasked() == 8) {
            zv1Var.d4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        kt1 kt1Var;
        zv1 zv1Var = this.o0;
        s02 s02Var = zv1Var.d4;
        if (s02Var != null) {
            s02Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (kt1Var = zv1Var.jb) == null || !kt1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        kt1Var.a(true);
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
        tr5 tr5Var;
        tr5 tr5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        zv1 zv1Var = this.o0;
        s02 s02Var = zv1Var.d4;
        if (s02Var != null) {
            s02Var.f();
        }
        if (bm.E || zv1Var.isInBubbleMode()) {
            n54 emojiView = zv1Var.b0.getEmojiView();
            ps1 ps1Var = zv1Var.b0;
            y = emojiView != null ? ps1Var.getEmojiView().getY() : ps1Var.getY();
        } else {
            y = zv1Var.b0.getY();
        }
        View view = zv1Var.d9;
        if (view != null) {
            aVar = ((e) zv1Var).actionBar;
        }
        ps1 ps1Var2 = zv1Var.b0;
        if (ps1Var2 == null || !ps1Var2.o4 || motionEvent.getY() >= y) {
            zv1Var.K9 = motionEvent.getY();
            bzb m = zv1Var.y9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!zv1Var.y9.w() || !zv1Var.y9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                ks1 ks1Var = zv1Var.G1;
                if (ks1Var != null) {
                    if (zv1Var.K3 != null) {
                        z = ks1Var.B(motionEvent);
                        if (zv1Var.G1.I) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !zv1Var.y9.w() || (motionEvent.getY() >= zv1Var.B0.getTop() && motionEvent.getY() <= zv1Var.B0.getBottom())) {
                            xs1Var = zv1Var.ab;
                            if (!xs1Var.n) {
                                return xs1Var.h(motionEvent);
                            }
                            sl4 sl4Var = sl4.f;
                            if (sl4Var == null || !sl4Var.a) {
                                if (zv1Var.isInPreviewMode() && zv1Var.na) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (zv1Var.z1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                b57 b57Var = zv1Var.z1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (b57Var != null) {
                                                    ((dw1) b57Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = bm.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], bm.M(56.0f) + i4, bm.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        sr1 sr1Var = zv1Var.q1;
                                        if (sr1Var != null) {
                                            sr1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = bm.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], zv1Var.q1.getMeasuredWidth() + i5, zv1Var.q1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.j0 = motionEvent.getX();
                                                    this.k0 = motionEvent.getY();
                                                    this.l0 = SystemClock.elapsedRealtime();
                                                    this.m0 = z3;
                                                    sr1 sr1Var2 = zv1Var.q1;
                                                    if (sr1Var2 != null) {
                                                        sr1Var2.i0.c(z3);
                                                    }
                                                    z = true;
                                                } else {
                                                    this.l0 = -1L;
                                                }
                                            }
                                        }
                                        z3 = false;
                                        if (z2) {
                                        }
                                    } else if (motionEvent.getAction() == 1) {
                                        sr1 sr1Var3 = zv1Var.q1;
                                        if (sr1Var3 != null) {
                                            sr1Var3.i0.c(false);
                                        }
                                        if (this.m0 || (s7f.a(this.j0, this.k0, motionEvent.getX(), motionEvent.getY()) < bm.M(6.0f) && SystemClock.elapsedRealtime() - this.l0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.m0) {
                                                tr5Var2 = ((e) zv1Var).parentLayout;
                                                zv1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) tr5Var2).R(ProfileActivity.d3(zv1Var.m6));
                                            } else {
                                                tr5Var = ((e) zv1Var).parentLayout;
                                                ((ActionBarLayout) tr5Var).o();
                                            }
                                            motionEvent.setAction(3);
                                        }
                                        this.l0 = -1L;
                                    } else if (motionEvent.getAction() == 3) {
                                        this.l0 = -1L;
                                    }
                                }
                                if (super.dispatchTouchEvent(motionEvent) || z) {
                                }
                            } else {
                                cd0 cd0Var = (cd0) sl4.t().d;
                                if (cd0Var != null) {
                                    cd0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (zv1Var.y9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = ks1Var.e;
                        if (ks1Var.I) {
                            ks1Var.J = true;
                            ks1Var.I = false;
                            ks1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                ks1Var.F(view2, ks1Var.E ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            ks1Var.d = 0;
                            ks1Var.c = 1.0f;
                            ewc ewcVar = ks1Var.N;
                            if (ewcVar != null) {
                                ewcVar.g(1.0f, 0, ks1Var.b);
                            }
                            ks1Var.x(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                xs1Var = zv1Var.ab;
                if (!xs1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zv1 zv1Var = this.o0;
        ldc ldcVar = zv1Var.o0;
        float progress = (view == ldcVar || (view != null && (view == this.M || view == this.N)) || view == zv1Var.a0 || (view instanceof mxa) || ldcVar == null) ? 0.0f : ldcVar.getProgress() * zv1Var.o0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public zv1 getChatActivity() {
        return this.o0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.o0.getThemedColor(p0c.oa);
        ColorDrawable colorDrawable = this.n0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.n0 = new ColorDrawable(themedColor);
        }
        return this.n0;
    }

    @Override // oya
    public int getKeyboardHeight() {
        if (this.o0.tb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // oya
    public Drawable getNewDrawable() {
        zv1 zv1Var = this.o0;
        if (zv1Var.R7()) {
            return getCompactBackground();
        }
        Drawable l = zv1Var.Ia.l();
        return l != null ? l : super.getNewDrawable();
    }

    @Override // oya
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.o0.Ia.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        tr5 tr5Var;
        tr5 tr5Var2;
        tr5 tr5Var3;
        yr1 yr1Var;
        super.onAttachedToWindow();
        zv1 zv1Var = this.o0;
        if (zv1Var.tb) {
            this.I.b = zv1Var.n1;
        } else {
            tr5Var = ((e) zv1Var).parentLayout;
            if (tr5Var != null) {
                tr5Var2 = ((e) zv1Var).parentLayout;
                if (((ActionBarLayout) tr5Var2).b) {
                    kb kbVar = this.I;
                    tr5Var3 = ((e) zv1Var).parentLayout;
                    kbVar.b = (FrameLayout) tr5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.I.c();
        zv1Var.b0.setAdjustPanLayoutHelper(this.I);
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null && ((fc7Var.q4() || fc7.V4(fc7Var.k)) && fc7Var.T == 0 && fc7.E0(fc7Var.k) == zv1Var.m6)) {
            MediaController.y().o0(zv1Var.d6(false), zv1Var.O8, zv1Var.M8, true);
        }
        hf2 hf2Var = zv1Var.ta;
        if (hf2Var != null) {
            hf2Var.G.H();
            qm qmVar = hf2Var.m0;
            if (qmVar != null && (yr1Var = hf2Var.b0) != null) {
                qmVar.b(yr1Var);
            }
            xw7.f(hf2Var.f0).b(hf2Var, 2);
        }
        zv1Var.bb.i();
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        yr1 yr1Var;
        super.onDetachedFromWindow();
        this.I.d();
        zv1 zv1Var = this.o0;
        hf2 hf2Var = zv1Var.ta;
        if (hf2Var != null) {
            xw7.f(hf2Var.f0).n(hf2Var, 2);
            hf2Var.G.J();
            qm qmVar = hf2Var.m0;
            if (qmVar != null && (yr1Var = hf2Var.b0) != null) {
                qmVar.o(yr1Var);
            }
            hf2Var.R = 0.0f;
            hf2Var.Q = 0L;
            zv1Var.ta = null;
        }
        zv1Var.bb.j();
        bm.g3(new vc((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        zv1 zv1Var;
        k91 k91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (k91Var = (zv1Var = this.o0).O2) == null || !k91Var.a() || zv1Var.O2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Qd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        zv1 zv1Var = this.o0;
        zy zyVar = zv1Var.w;
        int i12 = (measuredWidth - zv1Var.Qb) - zv1Var.Rb;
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
                int i15 = i14 & xw7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    h = vu8.h(i12, measuredWidth2, 2, zv1Var.Qb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = zv1Var.Qb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) zv1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) zv1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) zv1Var).actionBar;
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
                            if (childAt != zv1Var.qa && childAt != zv1Var.Ba && childAt != zv1Var.V && !(childAt instanceof jn5) && childAt != zv1Var.o0) {
                                if (childAt instanceof bzb) {
                                    i10 = zv1Var.eb;
                                } else if (childAt == zv1Var.g1) {
                                    aVar3 = ((e) zv1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) zv1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (zv1Var.b0.V0(childAt)) {
                                    if (!bm.E) {
                                        z2 = ((e) zv1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = zv1Var.b0.getBottom();
                                        }
                                    }
                                    i9 = zv1Var.b0.getTop() - childAt.getMeasuredHeight();
                                    M = bm.M(1.0f);
                                    i9 += M;
                                } else {
                                    ps1 ps1Var = zv1Var.b0;
                                    if (ps1Var != null && (childAt == ps1Var.D2 || childAt == ps1Var.C2)) {
                                        i9 = vu8.C(7.0f, zyVar.e(), i9);
                                        i6 -= bm.M(3.0f);
                                    } else if (childAt == zv1Var.M2) {
                                        i9 = vu8.C(7.0f, zyVar.e(), i9);
                                    } else if (ps1Var != null && childAt == ps1Var.f1) {
                                        i9 = vu8.C(9.0f, zyVar.e(), i9);
                                    } else if (childAt == zv1Var.B0 || childAt == zv1Var.z0 || childAt == zv1Var.n3 || childAt == zv1Var.o3 || childAt == zv1Var.p3) {
                                        i10 = zv1Var.eb;
                                    } else if (childAt != zv1Var.S) {
                                        aVar = ((e) zv1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (zv1Var.isInPreviewMode()) {
                                                M = bm.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == zv1Var.M8) {
                                            aVar2 = ((e) zv1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != zv1Var.r3 && childAt != zv1Var.s3 && childAt != zv1Var.y0) {
                                            if (childAt instanceof hd7) {
                                                i9 = bm.m;
                                            } else if (childAt != zv1Var.W) {
                                                if (childAt != zv1Var.d4) {
                                                }
                                            }
                                        }
                                    } else if (ps1Var.a1()) {
                                        i9 -= bm.M(48.0f);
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
                    h = (measuredWidth - zv1Var.Rb) - measuredWidth2;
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
        zv1Var.L7();
        zv1Var.N7();
        zv1Var.Ad(false, false);
        K();
        zv1Var.E5();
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
        b41 b41Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        sr1 sr1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        r6 r6Var;
        a aVar8;
        t7 t7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        zv1 zv1Var = this.o0;
        zy zyVar = zv1Var.w;
        int i7 = (size - zv1Var.Qb) - zv1Var.Rb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        p55 p55Var = zv1Var.O.a;
        if (p55Var instanceof t55) {
            t55 t55Var = (t55) p55Var;
            t55Var.h = i7;
            t55Var.n = size2;
        }
        int i8 = 0;
        if (this.W != i7) {
            zv1Var.U4 = false;
            this.W = makeMeasureSpec;
            z4 = ((e) zv1Var).inPreviewMode;
            if (z4 || (user = zv1Var.f) == null || !user.self) {
                zv1Var.oa = false;
            } else {
                xxa titleTextView = zv1Var.q1.getTitleTextView();
                if (i7 - bm.M(152.0f) > bm.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !zv1Var.pa;
                    zv1Var.oa = z5;
                    if (!z5 || zv1Var.pa || moc.x(zv1Var.f)) {
                        sr1Var = zv1Var.q1;
                        if (sr1Var != null && sr1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) zv1Var.q1.getLayoutParams()).rightMargin = bm.M(zv1Var.h4 != 3 && ((t7Var = zv1Var.n0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        sr1 sr1Var2 = zv1Var.q1;
                        if (sr1Var2 != null && sr1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) zv1Var.q1.getLayoutParams()).rightMargin = bm.M(52.0f);
                        }
                    }
                    if (zv1Var.oa) {
                        t7 t7Var4 = zv1Var.k0;
                        if (t7Var4 != null) {
                            t7Var4.S(40);
                        }
                        t7 t7Var5 = zv1Var.q0;
                        if (t7Var5 != null) {
                            t7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) zv1Var).actionBar;
                        if (!aVar8.o0 && (t7Var3 = zv1Var.q0) != null) {
                            t7Var3.setVisibility(0);
                        }
                        t7 t7Var6 = zv1Var.k0;
                        if (t7Var6 != null) {
                            t7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) zv1Var).actionBar;
                    if (!aVar7.o0 && (r6Var = zv1Var.r0) != null) {
                        r6Var.e((zv1Var.pa || zv1Var.oa) ? 8 : 0);
                    }
                    t7Var2 = zv1Var.k0;
                    if (t7Var2 != null) {
                        TLRPC.UserFull userFull = zv1Var.v8;
                        if (zv1Var.pa) {
                            t7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            t7Var2.S(32);
                        }
                    }
                    zv1Var.U4 = false;
                } else {
                    zv1Var.oa = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            sr1Var = zv1Var.q1;
            if (sr1Var != null) {
                ((ViewGroup.MarginLayoutParams) zv1Var.q1.getLayoutParams()).rightMargin = bm.M(zv1Var.h4 != 3 && ((t7Var = zv1Var.n0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (zv1Var.oa) {
            }
            aVar7 = ((e) zv1Var).actionBar;
            if (!aVar7.o0) {
                r6Var.e((zv1Var.pa || zv1Var.oa) ? 8 : 0);
            }
            t7Var2 = zv1Var.k0;
            if (t7Var2 != null) {
            }
            zv1Var.U4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) zv1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) zv1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) zv1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + zv1Var.Sa >= bm.M(20.0f);
        if (this.V != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (zv1Var.Ta > 0 && keyboardHeight <= bm.M(20.0f)) {
            i3 = zv1Var.Ta;
            zv1Var.Sa = i3;
        } else if (keyboardHeight <= bm.M(20.0f)) {
            i3 = zv1Var.b0.U0() ? zv1Var.b0.getEmojiPadding() : 0;
            zv1Var.Sa = i3;
        } else {
            zv1Var.Sa = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + zv1Var.Sa >= bm.M(20.0f);
        if (MediaController.y().v0 != null && MediaController.y().v0.q4() && z6 != z7) {
            for (int i9 = 0; i9 < zv1Var.B0.getChildCount(); i9++) {
                View childAt = zv1Var.B0.getChildAt(i9);
                if (childAt instanceof yd2) {
                    fc7 messageObject = ((yd2) childAt).getMessageObject();
                    if (messageObject.q4() && MediaController.y().H(messageObject)) {
                        zv1Var.B0.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0) {
                            zv1Var.D0.h1(U, (int) (((((zv1Var.B0.getMeasuredHeight() - zv1Var.T9) - zv1Var.fb) + ((this.f + zv1Var.Sa) - r1)) - (z7 ? bm.u : bm.f3(zv1Var.d8(), zv1Var.R7()))) / 2.0f), false);
                            zv1Var.E0.g(U);
                            this.I.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(zv1Var.b0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) zv1Var).inPreviewMode;
                            if (!z || zv1Var.tb) {
                                this.U = 0;
                            } else {
                                this.U = zv1Var.b0.getMeasuredHeight();
                            }
                            zv1Var.eb = 0;
                            zv1Var.fb = 0;
                            if (hqa.f() && !zv1Var.tb && zv1Var.I != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = zv1Var.J;
                                zv1Var.eb = i11;
                                zv1Var.fb = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != zv1Var.b0) {
                                    aVar4 = ((e) zv1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == zv1Var.B0 || childAt2 == zv1Var.z0 || (childAt2 instanceof bzb)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), zv1Var.eb + size2 + zv1Var.fb), TLObject.FLAG_30));
                                        } else if (childAt2 == zv1Var.S) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = bm.M(10.0f);
                                            int i13 = i10 - this.U;
                                            z3 = ((e) zv1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, bm.M((zv1Var.b0.a1() ? 48 : i8) + 2) + (i13 - (z3 ? bm.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == zv1Var.r3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            zv1Var.r3.setInternalPadding(bm.M(12.0f) + zyVar.e() + ((int) zv1Var.Ed));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == zv1Var.s3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - zyVar.e()) - ((int) zv1Var.Ed)) - bm.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == zv1Var.g1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (zv1Var.b0.V0(childAt2)) {
                                            jz1 jz1Var = zv1Var.b0.w2;
                                            if (childAt2 == jz1Var && jz1Var != null) {
                                                i12 = jz1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) zv1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.U) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, bm.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (bm.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.U) + measuredHeight) - bm.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, bm.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            hs1 hs1Var = zv1Var.Y1;
                                            if (childAt2 == hs1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hs1Var.getLayoutParams();
                                                b97 adapter = zv1Var.Y1.getAdapter();
                                                if (adapter.x0 == null || adapter.i0) {
                                                    zv1Var.Y1.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    zv1Var.Y1.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == zv1Var.y9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + zv1Var.eb;
                                                if (keyboardHeight <= bm.M(20.0f) || getLayoutParams().height >= 0 || zv1Var.tb) {
                                                    ou1 ou1Var = zv1Var.y9;
                                                    ou1Var.d0 = 0;
                                                    ou1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    ou1 ou1Var2 = zv1Var.y9;
                                                    ou1Var2.d0 = keyboardHeight;
                                                    ou1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof hd7) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - bm.m) - bm.n, TLObject.FLAG_30));
                                            } else if (childAt2 == zv1Var.h2) {
                                                aVar5 = ((e) zv1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) zv1Var).actionBar;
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
                            if (zv1Var.T4) {
                                zv1Var.U4 = true;
                                zv1Var.L7();
                                zv1Var.N7();
                                zv1Var.T4 = false;
                                yr1 yr1Var = zv1Var.B0;
                                yr1Var.measure(View.MeasureSpec.makeMeasureSpec(yr1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zv1Var.B0.getMeasuredHeight(), TLObject.FLAG_30));
                                zv1Var.U4 = false;
                            }
                            i5 = zv1Var.O4;
                            if (i5 != -1) {
                                bm.g3(new be((Object) this, i5, (byte) 21));
                                zv1Var.O4 = -1;
                            }
                            b41Var = b41.x;
                            if (b41Var != null && zv1Var.hd != null) {
                                b41Var.l();
                            }
                            zv1Var.d5();
                            this.V = size2;
                        }
                    }
                }
            }
        }
        ey1 ey1Var = zv1Var.b0.M4;
        bm.r(ey1Var);
        ey1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(zv1Var.b0, makeMeasureSpec, 0, i2, 0);
        z = ((e) zv1Var).inPreviewMode;
        if (z) {
        }
        this.U = 0;
        zv1Var.eb = 0;
        zv1Var.fb = 0;
        if (hqa.f()) {
            int i112 = zv1Var.J;
            zv1Var.eb = i112;
            zv1Var.fb = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (zv1Var.T4) {
        }
        i5 = zv1Var.O4;
        if (i5 != -1) {
        }
        b41Var = b41.x;
        if (b41Var != null) {
            b41Var.l();
        }
        zv1Var.d5();
        this.V = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        zv1 zv1Var = this.o0;
        dm0.d(zv1Var.T8, zv1Var.fragmentView);
        zv1Var.U8.d();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.o0.U4) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        zv1 zv1Var = this.o0;
        zv1Var.W9 = i2;
        zv1Var.L7();
        zv1Var.N7();
    }
}
