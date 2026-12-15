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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uu1 extends pwa {
    public int U;
    public int V;
    public int W;
    public final ArrayList a0;
    public final ArrayList b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public Paint e0;
    public int f0;
    public final su1 g0;
    public final su1 h0;
    public final RectF i0;
    public float j0;
    public float k0;
    public long l0;
    public boolean m0;
    public ColorDrawable n0;
    public final /* synthetic */ gw1 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [su1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [su1] */
    public uu1(gw1 gw1Var, Context context, ir5 ir5Var) {
        super(context, ir5Var);
        this.o0 = gw1Var;
        final byte b = 0;
        this.U = 0;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.g0 = new kp5(this) { // from class: su1
            public final /* synthetic */ uu1 b;

            {
                this.b = this;
            }

            @Override // kp5
            public final void a(xob xobVar, RectF rectF) {
                byte b2 = b;
                xobVar.b = true;
            }

            @Override // kp5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        gw1 gw1Var2 = this.b.o0;
                        if (gw1Var2.A0.e1() && gw1Var2.A0.getOverScrollMode() != 2) {
                            gw1Var2.A0.e(canvas, rectF);
                            break;
                        } else {
                            gw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = gw1Var2.A0.getChildCount();
                                es1 es1Var = gw1Var2.A0;
                                if (i >= childCount) {
                                    es1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = es1Var.getChildAt(i);
                                    if (!gw1Var2.Ua(childAt, rectF)) {
                                        if (childAt instanceof yd2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            yd2 yd2Var = (yd2) childAt;
                                            if (yd2Var.K0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, yd2Var.W);
                                                yd2Var.L0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            gw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (yd2Var.m2()) {
                                                canvas.save();
                                                canvas.translate(yd2Var.getX(), yd2Var.getY());
                                                yd2Var.h1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof lm1;
                                            es1 es1Var2 = gw1Var2.A0;
                                            if (z) {
                                                es1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((lm1) childAt).L(canvas);
                                                canvas.restore();
                                            } else {
                                                es1Var2.drawChild(canvas, childAt, uptimeMillis);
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
                        gw1 gw1Var3 = uu1Var.o0;
                        RectF rectF2 = uu1Var.i0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, uu1Var.getWidth(), uu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = gw1Var3.Gd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, gyb.j0(gyb.p1(f * 0.85f, gw1Var3.getThemedColor(gyb.X5))));
                            }
                            em0.b(uu1Var.g0, canvas, rectF, gw1Var3.A0, uu1Var, i2);
                            cv cvVar = gw1Var3.a4;
                            if (cvVar != null) {
                                em0.b(cvVar, canvas, rectF, cvVar, uu1Var, i3);
                            }
                            rs1 rs1Var = gw1Var3.F1;
                            if (rs1Var != null && rs1Var.getVisibility() == 0) {
                                int childCount2 = gw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = gw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof pw1) && childAt2.getVisibility() == 0) {
                                        uu1 uu1Var2 = ((pw1) childAt2).a.m1;
                                        em0.a(uu1Var2.h0, canvas, rectF, uu1Var2, uu1Var);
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
        this.h0 = new kp5(this) { // from class: su1
            public final /* synthetic */ uu1 b;

            {
                this.b = this;
            }

            @Override // kp5
            public final void a(xob xobVar, RectF rectF) {
                byte b22 = b2;
                xobVar.b = true;
            }

            @Override // kp5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        gw1 gw1Var2 = this.b.o0;
                        if (gw1Var2.A0.e1() && gw1Var2.A0.getOverScrollMode() != 2) {
                            gw1Var2.A0.e(canvas, rectF);
                            break;
                        } else {
                            gw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = gw1Var2.A0.getChildCount();
                                es1 es1Var = gw1Var2.A0;
                                if (i >= childCount) {
                                    es1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = es1Var.getChildAt(i);
                                    if (!gw1Var2.Ua(childAt, rectF)) {
                                        if (childAt instanceof yd2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            yd2 yd2Var = (yd2) childAt;
                                            if (yd2Var.K0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, yd2Var.W);
                                                yd2Var.L0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            gw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (yd2Var.m2()) {
                                                canvas.save();
                                                canvas.translate(yd2Var.getX(), yd2Var.getY());
                                                yd2Var.h1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof lm1;
                                            es1 es1Var2 = gw1Var2.A0;
                                            if (z) {
                                                es1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((lm1) childAt).L(canvas);
                                                canvas.restore();
                                            } else {
                                                es1Var2.drawChild(canvas, childAt, uptimeMillis);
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
                        gw1 gw1Var3 = uu1Var.o0;
                        RectF rectF2 = uu1Var.i0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, uu1Var.getWidth(), uu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = gw1Var3.Gd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, gyb.j0(gyb.p1(f * 0.85f, gw1Var3.getThemedColor(gyb.X5))));
                            }
                            em0.b(uu1Var.g0, canvas, rectF, gw1Var3.A0, uu1Var, i2);
                            cv cvVar = gw1Var3.a4;
                            if (cvVar != null) {
                                em0.b(cvVar, canvas, rectF, cvVar, uu1Var, i3);
                            }
                            rs1 rs1Var = gw1Var3.F1;
                            if (rs1Var != null && rs1Var.getVisibility() == 0) {
                                int childCount2 = gw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = gw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof pw1) && childAt2.getVisibility() == 0) {
                                        uu1 uu1Var2 = ((pw1) childAt2).a.m1;
                                        em0.a(uu1Var2.h0, canvas, rectF, uu1Var2, uu1Var);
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
        this.I = new tu1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        gw1 gw1Var = this.o0;
        gw1Var.m1.setTranslationY(f);
        aVar = ((e) gw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        nt1 nt1Var = gw1Var.Yb;
        if (nt1Var != null) {
            nt1Var.setTranslationY(gw1Var.D1 != null ? r2.getCurrentHeight() : 0);
        }
        xm5 xm5Var = gw1Var.L1;
        if (xm5Var != null) {
            xm5Var.setTranslationY(0.0f);
        }
        xm5 xm5Var2 = gw1Var.K1;
        if (xm5Var2 != null) {
            xm5Var2.setTranslationY(0.0f);
        }
        gw1Var.f1.setTranslationY(0.0f);
        gw1Var.R.setTranslationY(0.0f);
        gw1Var.V9 = 0.0f;
        gw1Var.m1.setBackgroundTranslation(0);
        r rVar = gw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        n91 n91Var = gw1Var.N2;
        if (n91Var != null) {
            gm0 gm0Var = (gm0) n91Var.b;
            gm0Var.u = 0.0f;
            gm0Var.d.invalidate();
        }
        gw1Var.setFragmentPanTranslationOffset(0);
        gw1Var.K7();
    }

    @Override // pwa
    public final boolean H() {
        return false;
    }

    @Override // pwa
    public final boolean I() {
        return false;
    }

    @Override // pwa
    public final int J() {
        o51 o51Var = this.o0.Y1;
        if (o51Var == null || !o51Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // pwa
    public final void N(Drawable drawable) {
        gw1 gw1Var = this.o0;
        c6d c6dVar = gw1Var.Y;
        g55 c = c6dVar.c(drawable);
        float B = bm.B(c6dVar.b(c));
        float B2 = bm.B(c6dVar.a(c));
        gw1Var.Ec = B <= 0.721f;
        gw1Var.Fc = B2 <= 0.9f;
        gw1Var.N.a = c;
        p55 p55Var = gw1Var.J;
        if (p55Var != null) {
            Iterator it = p55Var.w.iterator();
            while (it.hasNext()) {
                pm0 pm0Var = ((rm0) it.next()).j0;
                if (pm0Var != null) {
                    pm0Var.h = true;
                }
            }
        }
        p55 p55Var2 = gw1Var.K;
        if (p55Var2 != null) {
            Iterator it2 = p55Var2.w.iterator();
            while (it2.hasNext()) {
                pm0 pm0Var2 = ((rm0) it2.next()).j0;
                if (pm0Var2 != null) {
                    pm0Var2.h = true;
                }
            }
        }
        q02 q02Var = gw1Var.Z;
        if (q02Var != null) {
            q02Var.setOverlayColor(gw1Var.Q7() ? gw1Var.getThemedColor(gyb.pa) : 0);
            gw1Var.Z.invalidate();
        }
        ac2 ac2Var = gw1Var.U;
        if (ac2Var != null) {
            ac2Var.invalidate();
        }
        gw1Var.m1.invalidate();
        Iterator it3 = gw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        gw1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, yd2 yd2Var, int i) {
        int save = canvas.save();
        gw1 gw1Var = this.o0;
        float x = yd2Var.getX() + gw1Var.A0.getLeft();
        float y = yd2Var.getY() + gw1Var.A0.getY() + yd2Var.getPaddingTop();
        float alpha = yd2Var.a() ? yd2Var.getAlpha() : 1.0f;
        canvas.clipRect(gw1Var.A0.getLeft(), f, gw1Var.A0.getRight(), ((((gw1Var.A0.getY() + gw1Var.A0.getMeasuredHeight()) - gw1Var.db) - gw1Var.w.e()) - gw1Var.Ad) - bm.M(9.0f));
        canvas.translate(x, y);
        yd2Var.setInvalidatesParent(true);
        if (i == 0) {
            yd2Var.y1(alpha, canvas, true);
        } else if (i == 1) {
            yd2Var.g1(canvas, alpha);
        } else if (i == 2) {
            yd2Var.P0(alpha, canvas, yd2Var.getCurrentPosition() != null && (yd2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = yd2Var.getCurrentPosition() != null && (yd2Var.getCurrentPosition().l & 1) == 0;
            yd2Var.U0(canvas, alpha);
            if (!z) {
                yd2Var.p1(canvas, alpha, null);
            }
        } else if (i == 4 && ((yd2Var.getCurrentPosition() == null || (yd2Var.getCurrentPosition().l & 1) != 0) && gw1Var.e9 != null)) {
            float f2 = (gw1Var.Z8 * gw1Var.c9) / 0.2f;
            canvas.save();
            yd2Var.t1(canvas, gw1Var.e9, f2, gw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            yd2Var.u1(this, canvas, gw1Var.f9, gw1Var.e9, f2);
            canvas.restore();
        }
        yd2Var.setInvalidatesParent(false);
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
        n91 n91Var;
        a aVar;
        db7 db7Var;
        boolean z;
        boolean z2;
        zs1 zs1Var;
        db7 db7Var2;
        r rVar;
        a aVar2;
        a aVar3;
        gw1 gw1Var = this.o0;
        boolean z3 = false;
        if ((gw1Var.b9 == null && gw1Var.oa.a.size() <= 0) || (view != gw1Var.y1 && view != gw1Var.m3 && view != gw1Var.n3 && view != gw1Var.L9 && view != gw1Var.za && view != gw1Var.t2 && view != null && view != gw1Var.N3 && view != gw1Var.O3)) {
            if ((view != gw1Var.N3 || !PhotoViewer.r0().V0()) && (!gw1Var.ua || view != gw1Var.A0)) {
                if (gw1Var.Ma) {
                    aVar3 = ((e) gw1Var).actionBar;
                }
                if (view != gw1Var.q3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (n91Var = gw1Var.N2) != null && n91Var.a() && gw1Var.N2.getTag() != null) {
                            aVar = ((e) gw1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        db7Var = MediaController.y().v0;
                        if (db7Var == null) {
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
                        db7Var = MediaController.y().v0;
                        if (db7Var == null && db7Var.T == 0) {
                            z = db7Var.i4();
                            if (z || db7.N4(db7Var.k)) {
                                z2 = true;
                                if (view == gw1Var.K8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-gw1Var.pa) - (gw1Var.wa != 0.0f ? (gw1Var.A0.getMeasuredHeight() - gw1Var.pa) * gw1Var.wa : 0.0f));
                                    if (db7Var != null && db7Var.D == 5) {
                                        if (gyb.e3 != null && gw1Var.M8.d) {
                                            int x = ((int) view.getX()) - bm.M(3.0f);
                                            int y = ((int) view.getY()) - bm.M(2.0f);
                                            canvas.save();
                                            canvas.scale(gw1Var.K8.getScaleX(), gw1Var.K8.getScaleY(), view.getX(), view.getY());
                                            gyb.e3.setAlpha(uv7.d4);
                                            gyb.e3.setBounds(x, y, bm.M(6.0f) + bm.e3(gw1Var.b8(), gw1Var.Q7()) + x, bm.M(6.0f) + bm.e3(gw1Var.b8(), gw1Var.Q7()) + y);
                                            gyb.e3.draw(canvas);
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
                                if (view == gw1Var.U && (rVar = gw1Var.q3) != null && rVar.getVisibility() == 0) {
                                    super.drawChild(canvas, gw1Var.q3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == gw1Var.A0 && db7Var.D != 5 && (zs1Var = gw1Var.K8) != null && zs1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-gw1Var.pa) - (gw1Var.wa != 0.0f ? (gw1Var.A0.getMeasuredHeight() - gw1Var.pa) * gw1Var.wa : 0.0f)) + gw1Var.qa);
                                    super.drawChild(canvas, gw1Var.K8, j);
                                    if (gw1Var.L8 != null) {
                                        canvas.save();
                                        canvas.translate(gw1Var.L8.getX(), gw1Var.A0.getY() + gw1Var.L8.getTop());
                                        yd2 yd2Var = gw1Var.L8;
                                        if (z) {
                                            yd2Var.s1(canvas);
                                            invalidate();
                                            gw1Var.L8.invalidate();
                                        } else {
                                            yd2Var.i1(canvas);
                                            yd2 yd2Var2 = gw1Var.L8;
                                            if (!yd2Var2.Y9 && ((db7Var2 = yd2Var2.T5) == null || db7Var2.D != 27)) {
                                                yd2Var2.y1(yd2Var2.getAlpha(), canvas, true);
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
        gw1 gw1Var = this.o0;
        return view == gw1Var.N2 || view == gw1Var.F1 || view == gw1Var.L9 || view == gw1Var.Z || view == gw1Var.Z3 || view == gw1Var.n0 || (view instanceof nva);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        gw1 gw1Var = this.o0;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var == null || view != ws1Var.n0) {
            super.addView(view, i, layoutParams);
        } else {
            q02 q02Var = gw1Var.Z;
            int indexOfChild = q02Var != null ? indexOfChild(q02Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        ws1 ws1Var2 = gw1Var.a0;
        if (ws1Var2 != null && view == ws1Var2.n0) {
            jq0 jq0Var = (jq0) view;
            jq0Var.setBackgroundDrawable(gw1Var.L.c(jq0Var.c, gw1Var.E, false));
        }
        ws1 ws1Var3 = gw1Var.a0;
        if (ws1Var3 == null || view != (lVar = ws1Var3.D2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(gw1Var.L);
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
        uu1 uu1Var;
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
        lm1 lm1Var;
        ya7 ya7Var;
        yd2 yd2Var;
        va7 va7Var;
        ya7 ya7Var2;
        int i3;
        View view;
        int i4;
        ArrayList arrayList5;
        yd2 yd2Var2;
        ArrayList arrayList6;
        zy zyVar;
        Integer num;
        float f6;
        float f7;
        boolean z;
        os1 os1Var;
        float f8;
        float f9;
        ws1 ws1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        View view2;
        float f14;
        float f15;
        float f16;
        va7 va7Var2;
        Integer num2;
        float f17;
        float f18;
        uu1 uu1Var2;
        be9 be9Var;
        lm1 lm1Var2;
        float f19;
        float f20;
        float f21;
        View view3;
        Canvas canvas5;
        float f22;
        float f23;
        float f24;
        float f25;
        yy1 yy1Var;
        yd2 yd2Var3;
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
        gs1 gs1Var;
        uu1 uu1Var3 = this;
        gw1 gw1Var = uu1Var3.o0;
        zy zyVar2 = gw1Var.w;
        ArrayList arrayList7 = gw1Var.F6;
        gw1Var.a0.V2();
        gw1Var.Qc();
        if (gw1Var.Ta || ((gs1Var = gw1Var.B0) != null && gs1Var.k())) {
            gw1Var.Ta = false;
            gw1Var.dd();
        }
        gw1Var.wd(false, false);
        gw1Var.fd();
        xm5 xm5Var = gw1Var.v2;
        if (xm5Var != null && xm5Var.W) {
            xm5Var.z();
        }
        xm5 xm5Var2 = gw1Var.x2;
        if (xm5Var2 != null && xm5Var2.W) {
            xm5Var2.z();
        }
        float f28 = 0.2f;
        float f29 = 2.0f;
        if (gw1Var.Ma) {
            aVar10 = ((e) gw1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), uu1Var3.getMeasuredWidth(), uu1Var3.getMeasuredHeight(), (int) (gw1Var.Na * 255.0f), 31);
            float f30 = (gw1Var.Na * 0.2f) + 0.8f;
            canvas2.scale(f30, f30, uu1Var3.getMeasuredWidth() / 2.0f, uu1Var3.getMeasuredHeight() / 2.0f);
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
            yd2 yd2Var4 = (yd2) arrayList7.get(i7);
            za7 za7Var = yd2Var4.getMessageObject().N1;
            if (za7Var != null) {
                canvas2.save();
                aVar7 = ((e) gw1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) gw1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) gw1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    ht1 ht1Var = gw1Var.D1;
                    int currentHeight = measuredHeight + (ht1Var != null ? ht1Var.getCurrentHeight() : 0);
                    ts1 ts1Var = gw1Var.E1;
                    int currentHeight2 = currentHeight + (ts1Var != null ? ts1Var.getCurrentHeight() : 0);
                    z3 = ((e) gw1Var).inPreviewMode;
                    i5 = currentHeight2 + (z3 ? bm.m : 0);
                } else {
                    i5 = 0;
                }
                f26 = f29;
                f27 = f28;
                canvas2.clipRect(0.0f, i5 + gw1Var.S9, uu1Var3.getWidth(), uu1Var3.getHeight());
                ImageReceiver photoImage = yd2Var4.getPhotoImage();
                yd2Var4.getLocationInWindow(bm.R);
                int topViewEnterProgress = (int) ((gw1Var.a0.getTopViewEnterProgress() * bm.M(48.0f)) + ((int) g37.z(1.0f, za7Var.g, yd2Var4.getTranslationY(), r9[1])));
                boolean z4 = za7Var.h;
                float f31 = za7Var.e;
                float f32 = za7Var.b;
                float f33 = topViewEnterProgress;
                if (z4) {
                    canvas2.translate(f31, bm.U1(f32, f33, za7Var.g));
                } else {
                    canvas2.translate(f31, bm.U1(f32, photoImage.s() + f33, za7Var.g));
                }
                float f34 = za7Var.d;
                canvas2.scale(f34, f34);
                if (!za7Var.h) {
                    canvas2.translate(-photoImage.r(), -photoImage.s());
                }
                yd2Var4.setTimeAlpha(za7Var.f);
                yd2Var4.draw(canvas2);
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
                float f37 = gw1Var.c9;
                if (f37 < 1.0f) {
                    gw1Var.X8.setAlpha((int) ((1.0f - f37) * gw1Var.Z8 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, uu1Var3.getMeasuredWidth(), uu1Var3.getMeasuredHeight(), gw1Var.X8);
                } else {
                    canvas3 = canvas;
                }
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (gw1Var.c9 < 1.0f) {
                    canvas3 = canvas;
                    canvas3.saveLayerAlpha(gw1Var.b9.getLeft(), gw1Var.b9.getTop(), gw1Var.b9.getRight(), gw1Var.b9.getBottom(), (int) (gw1Var.c9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                }
                canvas3.translate(gw1Var.b9.getLeft(), gw1Var.b9.getTop());
                View view5 = gw1Var.b9;
                aVar6 = ((e) gw1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(gw1Var.b9.getX() - gw1Var.b9.getLeft(), 0.0f);
                    float measuredWidth2 = gw1Var.b9.getMeasuredWidth() / f35;
                    float measuredHeight2 = gw1Var.b9.getMeasuredHeight() / f35;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, gw1Var.Y8);
                }
                gw1Var.b9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f38 = gw1Var.c9;
                if (f38 < 1.0f) {
                    gw1Var.X8.setAlpha((int) ((1.0f - f38) * gw1Var.Z8 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, uu1Var3.getMeasuredWidth(), uu1Var3.getMeasuredHeight(), gw1Var.X8);
                }
            } else {
                canvas3 = canvas;
                float y = ((gw1Var.A0.getY() + gw1Var.R9) - gw1Var.T9) - bm.M(4.0f);
                View view6 = gw1Var.b9;
                ya7 currentMessagesGroup = view6 instanceof yd2 ? ((yd2) view6).getCurrentMessagesGroup() : null;
                int childCount = gw1Var.A0.getChildCount();
                int i8 = 0;
                boolean z5 = false;
                while (true) {
                    arrayList = uu1Var3.c0;
                    f4 = 20.0f;
                    arrayList2 = uu1Var3.b0;
                    arrayList3 = uu1Var3.a0;
                    f3 = f2;
                    arrayList4 = uu1Var3.d0;
                    if (i8 >= childCount) {
                        break;
                    }
                    View childAt = gw1Var.A0.getChildAt(i8);
                    if (childAt instanceof yd2) {
                        yd2Var = (yd2) childAt;
                        ya7Var = yd2Var.getCurrentMessagesGroup();
                        va7Var = yd2Var.getCurrentPosition();
                        lm1Var = null;
                    } else {
                        lm1Var = childAt instanceof lm1 ? (lm1) childAt : null;
                        ya7Var = null;
                        yd2Var = null;
                        va7Var = null;
                    }
                    float f39 = y;
                    if ((childAt == gw1Var.b9 || (currentMessagesGroup != null && currentMessagesGroup == ya7Var)) && childAt.getAlpha() != f3) {
                        if (z5 || yd2Var == null || currentMessagesGroup == null) {
                            ya7Var2 = currentMessagesGroup;
                            i3 = childCount;
                            view = childAt;
                            i4 = i8;
                            arrayList5 = arrayList;
                            yd2Var2 = yd2Var;
                            arrayList6 = arrayList4;
                            zyVar = zyVar2;
                            num = null;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            xa7 xa7Var = currentMessagesGroup.m;
                            ya7Var2 = currentMessagesGroup;
                            yd2 yd2Var5 = xa7Var.m;
                            i3 = childCount;
                            if (yd2Var5 != null) {
                                float T1 = yd2Var5.T1(true);
                                float f40 = xa7Var.a + T1 + xa7Var.e;
                                float f41 = xa7Var.b + xa7Var.f;
                                float f42 = xa7Var.c + T1 + xa7Var.g;
                                float f43 = f41;
                                float f44 = xa7Var.d + xa7Var.h;
                                if (!xa7Var.j) {
                                    f43 = xa7Var.m.getTranslationY() + f43;
                                    f44 = xa7Var.m.getTranslationY() + f44;
                                }
                                float M = f43 < (gw1Var.R9 - ((float) gw1Var.T9)) - ((float) bm.M(20.0f)) ? (gw1Var.R9 - gw1Var.T9) - bm.M(20.0f) : f43;
                                view = childAt;
                                float M2 = f44 > ((float) (bm.M(20.0f) + gw1Var.A0.getMeasuredHeight())) ? bm.M(20.0f) + gw1Var.A0.getMeasuredHeight() : f44;
                                i4 = i8;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= size2) {
                                        yd2Var3 = yd2Var;
                                        z2 = true;
                                        break;
                                    }
                                    int i10 = size2;
                                    db7 db7Var = (db7) arrayList8.get(i9);
                                    ArrayList arrayList9 = arrayList8;
                                    int i11 = i9;
                                    if (gw1Var.o6[db7.B0(db7Var.k) == gw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(db7Var.f1()) < 0) {
                                        yd2Var3 = yd2Var;
                                        z2 = false;
                                        break;
                                    } else {
                                        i9 = i11 + 1;
                                        arrayList8 = arrayList9;
                                        size2 = i10;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - zyVar2.e()) - gw1Var.Ad) - bm.M(9.0f);
                                os1 os1Var2 = gw1Var.X1;
                                float d = measuredHeight3 - (os1Var2 != null ? os1Var2.d() : f3);
                                os1 os1Var3 = gw1Var.X1;
                                canvas3.clipRect(f3, f39 + (os1Var3 != null ? os1Var3.e() : f3), getMeasuredWidth(), d);
                                canvas3.translate(f3, gw1Var.A0.getY());
                                boolean z6 = xa7Var.k;
                                boolean z7 = xa7Var.l;
                                arrayList6 = arrayList4;
                                zyVar = zyVar2;
                                yd2Var2 = yd2Var3;
                                num = null;
                                f6 = 1.0f;
                                xa7Var.m.J0(canvas, (int) f40, (int) M, (int) f42, (int) M2, z6, z7, z2, 0);
                                canvas.restore();
                                z = true;
                                if (yd2Var2 != null && yd2Var2.getPhotoImage().F()) {
                                    invalidate();
                                }
                                float left = gw1Var.A0.getLeft();
                                float right = gw1Var.A0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - zyVar.e()) - gw1Var.Ad) - gw1Var.q7(rbc.c)) - bm.M(f7);
                                os1Var = gw1Var.X1;
                                if (os1Var == null) {
                                    float max = Math.max(0.0f, os1Var.e());
                                    f9 = Math.max(0.0f, gw1Var.X1.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                ws1Var = gw1Var.a0;
                                if (ws1Var != null && (yy1Var = ws1Var.n0) != null) {
                                    f9 = Math.max(f9, !yy1Var.f ? 0.0f : Math.max(0.0f, yy1Var.getMeasuredHeight() - (yy1Var.c.getTranslationY() + yy1Var.e)));
                                }
                                float f45 = f39 + f8;
                                float f46 = measuredHeight4 - f9;
                                if (yd2Var2 != null || !yd2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + gw1Var.A0.getLeft());
                                    f45 = Math.max(f45, view.getY() + gw1Var.A0.getY());
                                    right = Math.min(right, view.getX() + gw1Var.A0.getLeft() + view.getMeasuredWidth());
                                    f46 = Math.min(f46, view.getY() + gw1Var.A0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f46;
                                f11 = f45;
                                float f47 = right;
                                float max2 = Math.max(left, gw1Var.l7());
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
                                    if (yd2Var2 != null) {
                                        yd2Var2.setInvalidatesParent(true);
                                        yd2Var2.setScrimReaction(gw1Var.e9);
                                    } else if (lm1Var != null) {
                                        lm1Var.setInvalidatesParent(true);
                                        lm1Var.setScrimReaction(gw1Var.e9);
                                    }
                                    canvas4.clipRect(f15, f25, f16, f13);
                                    canvas4.translate(view.getX() + gw1Var.A0.getLeft(), view.getY() + gw1Var.A0.getY());
                                    if (yd2Var2 != null && ya7Var2 == null && yd2Var2.K0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, yd2Var2.getPaddingTop());
                                        yd2Var2.L0(canvas4, true, false);
                                        canvas4.restore();
                                    }
                                    if (yd2Var2 != null && ya7Var2 == null) {
                                        yd2Var2.a1(canvas4, gw1Var.d9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (yd2Var2 == null || !yd2Var2.m2()) {
                                        f12 = f25;
                                        f14 = 0.0f;
                                    } else {
                                        canvas4.save();
                                        f12 = f25;
                                        f14 = 0.0f;
                                        canvas4.translate(0.0f, yd2Var2.getPaddingTop());
                                        yd2Var2.h1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (lm1Var != null) {
                                        lm1Var.L(canvas4);
                                    }
                                    canvas4.restore();
                                    if (yd2Var2 != null) {
                                        yd2Var2.setInvalidatesParent(false);
                                        yd2Var2.setScrimReaction(num);
                                    } else if (lm1Var != null) {
                                        lm1Var.setInvalidatesParent(false);
                                        lm1Var.setScrimReaction(num);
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
                                va7Var2 = va7Var;
                                if (va7Var2 != null) {
                                    if (yd2Var2 != null) {
                                    }
                                    num2 = gw1Var.e9;
                                    if (num2 == null && yd2Var2 != null && ya7Var2 == null) {
                                        if (gw1Var.V8 != null) {
                                            gw1Var.W8.reset();
                                            float measuredWidth3 = getMeasuredWidth() / gw1Var.T8.getWidth();
                                            gw1Var.W8.postScale(measuredWidth3, measuredWidth3);
                                            gw1Var.U8.setLocalMatrix(gw1Var.W8);
                                            gw1Var.V8.setAlpha((int) (gw1Var.d9 * 255.0f));
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), gw1Var.V8);
                                        } else {
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            gw1Var.X8.setAlpha((int) (gw1Var.Z8 * 255.0f * gw1Var.c9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), gw1Var.X8);
                                        }
                                        if (f11 < f10) {
                                            float f48 = (gw1Var.Z8 * gw1Var.c9) / f36;
                                            float alpha = view3.getAlpha() * gw1Var.c9;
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
                                            canvas5.translate(view3.getX() + gw1Var.A0.getLeft(), view3.getY() + gw1Var.A0.getY() + view3.getPaddingTop());
                                            yd2Var2.t1(canvas5, gw1Var.e9, f48, gw1Var.a9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + gw1Var.A0.getLeft(), view3.getY() + gw1Var.A0.getY() + view3.getPaddingTop());
                                            f17 = f22;
                                            f18 = f39;
                                            yd2Var2.u1(this, canvas5, gw1Var.f9, gw1Var.e9, f48);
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
                                        if (num2 != null && lm1Var != null) {
                                            be9 be9Var2 = lm1Var.a0;
                                            if (gw1Var.V8 == null) {
                                                gw1Var.W8.reset();
                                                float measuredWidth4 = getMeasuredWidth() / gw1Var.T8.getWidth();
                                                gw1Var.W8.postScale(measuredWidth4, measuredWidth4);
                                                gw1Var.U8.setLocalMatrix(gw1Var.W8);
                                                gw1Var.V8.setAlpha((int) (gw1Var.d9 * 255.0f));
                                                uu1Var2 = this;
                                                lm1Var2 = lm1Var;
                                                be9Var = be9Var2;
                                                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), gw1Var.V8);
                                            } else {
                                                uu1Var2 = this;
                                                be9Var = be9Var2;
                                                lm1Var2 = lm1Var;
                                                gw1Var.X8.setAlpha((int) (gw1Var.Z8 * 255.0f * gw1Var.c9));
                                                canvas.drawRect(0.0f, 0.0f, uu1Var2.getMeasuredWidth(), uu1Var2.getMeasuredHeight(), gw1Var.X8);
                                            }
                                            if (f11 < f10) {
                                                float f54 = (gw1Var.Z8 * gw1Var.c9) / f36;
                                                float alpha2 = view7.getAlpha() * gw1Var.c9;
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
                                                canvas3.translate(view7.getX() + gw1Var.A0.getLeft(), view7.getY() + gw1Var.A0.getY() + view7.getPaddingTop());
                                                Integer num3 = gw1Var.e9;
                                                boolean z8 = gw1Var.a9;
                                                be9Var.getClass();
                                                lm1 lm1Var3 = lm1Var2;
                                                lm1Var3.f0(f17, f17);
                                                be9 be9Var3 = be9Var;
                                                be9Var3.A = f54;
                                                be9Var3.B = z8;
                                                be9Var3.d(canvas3, lm1Var3.x0.c, num3);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + gw1Var.A0.getLeft(), view7.getY() + gw1Var.A0.getY() + view7.getPaddingTop());
                                                int i13 = gw1Var.f9;
                                                Integer num4 = gw1Var.e9;
                                                be9Var3.getClass();
                                                lm1Var3.f0(f17, f17);
                                                be9Var3.A = f54;
                                                be9Var3.f(uu1Var2, canvas3, i13, num4);
                                                canvas3.restore();
                                            }
                                            canvas3 = canvas;
                                        }
                                    }
                                    uu1Var2 = this;
                                    canvas3 = canvas;
                                } else if (!va7Var2.h) {
                                    if (va7Var2.a == 0) {
                                    }
                                    if (va7Var2 != null || (va7Var2.l & yd2Var2.B()) != 0) {
                                        arrayList5.add(yd2Var2);
                                    }
                                    if (va7Var2 != null) {
                                        int i14 = va7Var2.l;
                                        if ((i14 & 8) != 0) {
                                        }
                                        num2 = gw1Var.e9;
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
                                            be9 be9Var22 = lm1Var.a0;
                                            if (gw1Var.V8 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                            canvas3 = canvas;
                                        }
                                        uu1Var2 = this;
                                        canvas3 = canvas;
                                    }
                                    arrayList6.add(yd2Var2);
                                    num2 = gw1Var.e9;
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
                                    uu1Var2 = this;
                                    canvas3 = canvas;
                                }
                                if (va7Var2 != null || va7Var2.h) {
                                    arrayList3.add(yd2Var2);
                                }
                                if (va7Var2 != null || (va7Var2.a == 0 && va7Var2.c == 0 && yd2Var2.l2())) {
                                    arrayList2.add(yd2Var2);
                                }
                                if (va7Var2 != null) {
                                }
                                arrayList5.add(yd2Var2);
                                if (va7Var2 != null) {
                                }
                                arrayList6.add(yd2Var2);
                                num2 = gw1Var.e9;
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
                                uu1Var2 = this;
                                canvas3 = canvas;
                            } else {
                                view = childAt;
                                i4 = i8;
                                arrayList5 = arrayList;
                                yd2Var2 = yd2Var;
                                arrayList6 = arrayList4;
                                zyVar = zyVar2;
                                num = null;
                                f6 = 1.0f;
                            }
                        }
                        z = z5;
                        if (yd2Var2 != null) {
                            invalidate();
                        }
                        float left2 = gw1Var.A0.getLeft();
                        float right2 = gw1Var.A0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - zyVar.e()) - gw1Var.Ad) - gw1Var.q7(rbc.c)) - bm.M(f7);
                        os1Var = gw1Var.X1;
                        if (os1Var == null) {
                        }
                        ws1Var = gw1Var.a0;
                        if (ws1Var != null) {
                            f9 = Math.max(f9, !yy1Var.f ? 0.0f : Math.max(0.0f, yy1Var.getMeasuredHeight() - (yy1Var.c.getTranslationY() + yy1Var.e)));
                        }
                        float f452 = f39 + f8;
                        float f462 = measuredHeight42 - f9;
                        if (yd2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + gw1Var.A0.getLeft());
                        f452 = Math.max(f452, view.getY() + gw1Var.A0.getY());
                        right2 = Math.min(right2, view.getX() + gw1Var.A0.getLeft() + view.getMeasuredWidth());
                        f462 = Math.min(f462, view.getY() + gw1Var.A0.getY() + view.getMeasuredHeight());
                        f10 = f462;
                        f11 = f452;
                        float f472 = right2;
                        float max22 = Math.max(left2, gw1Var.l7());
                        if (f11 >= f10) {
                        }
                        va7Var2 = va7Var;
                        if (va7Var2 != null) {
                        }
                        if (va7Var2 != null) {
                        }
                        arrayList3.add(yd2Var2);
                        if (va7Var2 != null) {
                        }
                        arrayList2.add(yd2Var2);
                        if (va7Var2 != null) {
                        }
                        arrayList5.add(yd2Var2);
                        if (va7Var2 != null) {
                        }
                        arrayList6.add(yd2Var2);
                        num2 = gw1Var.e9;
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
                        uu1Var2 = this;
                        canvas3 = canvas;
                    } else {
                        f6 = 1.0f;
                        ya7Var2 = currentMessagesGroup;
                        i3 = childCount;
                        i4 = i8;
                        z = z5;
                        zyVar = zyVar2;
                        f17 = f3;
                        f18 = f39;
                        uu1Var2 = this;
                    }
                    i8 = i4 + 1;
                    y = f18;
                    uu1Var3 = uu1Var2;
                    zyVar2 = zyVar;
                    f = f6;
                    currentMessagesGroup = ya7Var2;
                    childCount = i3;
                    f2 = f17;
                    z5 = z;
                }
                uu1Var = uu1Var3;
                ya7 ya7Var3 = currentMessagesGroup;
                f5 = f;
                float f55 = y;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i15 = 0; i15 < size3; i15++) {
                        uu1Var.S(canvas3, f55, (yd2) arrayList3.get(i15), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i16 = i2; i16 < size4; i16++) {
                        uu1Var.S(canvas3, f55, (yd2) arrayList2.get(i16), 1);
                    }
                    arrayList2.clear();
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i17 = i2; i17 < size5; i17++) {
                        yd2 yd2Var6 = (yd2) arrayList.get(i17);
                        if (yd2Var6.getCurrentPosition() != null || yd2Var6.getTransitionParams().x0) {
                            uu1Var.S(canvas3, f55, yd2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i18 = i2; i18 < size6; i18++) {
                        yd2 yd2Var7 = (yd2) arrayList4.get(i18);
                        if (yd2Var7.getCurrentPosition() != null || yd2Var7.getTransitionParams().x0) {
                            uu1Var.S(canvas3, f55, yd2Var7, 3);
                        }
                    }
                }
                if (gw1Var.e9 != null && ya7Var3 != null) {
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
                    for (int i19 = i2; i19 < size7; i19++) {
                        yd2 yd2Var8 = (yd2) arrayList4.get(i19);
                        if (yd2Var8.getCurrentPosition() != null || yd2Var8.getTransitionParams().x0) {
                            uu1Var.S(canvas3, f55, yd2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
                if (gw1Var.e9 == null) {
                    float f56 = gw1Var.c9;
                    if (f56 < f5) {
                        if (gw1Var.V8 != null) {
                            gw1Var.W8.reset();
                            float measuredWidth6 = uu1Var.getMeasuredWidth() / gw1Var.T8.getWidth();
                            gw1Var.W8.postScale(measuredWidth6, measuredWidth6);
                            gw1Var.U8.setLocalMatrix(gw1Var.W8);
                            gw1Var.V8.setAlpha((int) (gw1Var.d9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, uu1Var.getMeasuredWidth(), uu1Var.getMeasuredHeight(), gw1Var.V8);
                            canvas3 = canvas;
                        } else {
                            gw1Var.X8.setAlpha((int) ((f5 - f56) * gw1Var.Z8 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, uu1Var.getMeasuredWidth(), uu1Var.getMeasuredHeight(), gw1Var.X8);
                            canvas3 = canvas;
                        }
                    }
                }
            }
            uu1Var = uu1Var3;
            f5 = 1.0f;
            f3 = 0.0f;
            f4 = 20.0f;
            if (gw1Var.e9 == null) {
            }
        } else {
            canvas3 = canvas;
            uu1Var = uu1Var3;
            f3 = 0.0f;
            f4 = 20.0f;
        }
        if (gw1Var.b9 != null || gw1Var.oa.a.size() > 0) {
            os1 os1Var4 = gw1Var.X1;
            if (os1Var4 == null || os1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, gw1Var.y1, SystemClock.uptimeMillis());
            }
            ns1 ns1Var = gw1Var.m3;
            if (ns1Var != null && ns1Var.getTag() != null) {
                super.drawChild(canvas3, gw1Var.m3, SystemClock.uptimeMillis());
            }
            ms1 ms1Var = gw1Var.n3;
            if (ms1Var != null && ms1Var.getTag() != null) {
                super.drawChild(canvas3, gw1Var.n3, SystemClock.uptimeMillis());
            }
            rn4 rn4Var = gw1Var.L9;
            if (rn4Var != null) {
                super.drawChild(canvas3, rn4Var, SystemClock.uptimeMillis());
            }
            oa9 oa9Var = gw1Var.za;
            if (oa9Var != null) {
                super.drawChild(canvas3, oa9Var, SystemClock.uptimeMillis());
            }
            xm5 xm5Var3 = gw1Var.t2;
            if (xm5Var3 != null) {
                super.drawChild(canvas3, xm5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = gw1Var.N3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, gw1Var.N3, SystemClock.uptimeMillis());
            }
            st1 st1Var = gw1Var.O3;
            if (st1Var != null && st1Var.getVisibility() == 0) {
                super.drawChild(canvas3, gw1Var.O3, SystemClock.uptimeMillis());
            }
            xm5 xm5Var4 = gw1Var.M1;
            if (xm5Var4 != null && xm5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, gw1Var.M1, SystemClock.uptimeMillis());
            }
            fu1 fu1Var = gw1Var.Q1;
            if (fu1Var != null && fu1Var.getVisibility() == 0) {
                super.drawChild(canvas3, gw1Var.Q1, SystemClock.uptimeMillis());
            }
            xm5 xm5Var5 = gw1Var.O1;
            if (xm5Var5 != null && xm5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, gw1Var.O1, SystemClock.uptimeMillis());
            }
            ws1 ws1Var2 = gw1Var.a0;
            if (ws1Var2 != null && ws1Var2.M != null) {
                canvas3.save();
                canvas3.translate(gw1Var.a0.M.getX() + gw1Var.a0.getX(), gw1Var.a0.M.getY() + gw1Var.a0.getY());
                gw1Var.a0.M.draw(canvas3);
                canvas3.restore();
            }
        }
        if (gw1Var.Ra > 0 && uu1Var.f < bm.M(f4)) {
            int themedColor = gw1Var.getThemedColor(gyb.X5);
            Paint paint = uu1Var.e0;
            if (paint == null) {
                paint = new Paint();
                uu1Var.e0 = paint;
            }
            if (uu1Var.f0 != themedColor) {
                uu1Var.f0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, uu1Var.getMeasuredHeight() - gw1Var.Ra, uu1Var.getMeasuredWidth(), uu1Var.getMeasuredHeight(), uu1Var.e0);
            canvas3 = canvas6;
        }
        hf2 hf2Var = gw1Var.ra;
        if (hf2Var != null && hf2Var.T > f3 && !hf2Var.S) {
            int inputBubbleTop = (int) gw1Var.U.getInputBubbleTop();
            int inputBubbleBottom = (int) gw1Var.U.getInputBubbleBottom();
            gw1 gw1Var2 = gw1Var.va;
            int i20 = inputBubbleTop - ((int) ((gw1Var2 == null ? f3 : gw1Var2.qa) * gw1Var.wa));
            hf2 hf2Var2 = gw1Var.ra;
            uu1Var.getMeasuredWidth();
            hf2Var2.b(canvas3, i20, inputBubbleBottom);
        }
        if (gw1Var.va != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, uu1Var.getMeasuredWidth(), uu1Var.getMeasuredHeight(), (int) (gw1Var.wa * 255.0f), 31);
            canvas3 = canvas;
            gw1Var.va.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        gw1Var.Za.e(canvas3);
        if (i6 >= 0) {
            canvas3.restore();
        }
        if (gw1Var.Ma) {
            canvas3.save();
            aVar = ((e) gw1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) gw1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) gw1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) gw1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (gw1Var.Na * 255.0f), 31);
            aVar5 = ((e) gw1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        gw1 gw1Var = this.o0;
        if (gw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            gw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        rt1 rt1Var;
        gw1 gw1Var = this.o0;
        z02 z02Var = gw1Var.c4;
        if (z02Var != null) {
            z02Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (rt1Var = gw1Var.hb) == null || !rt1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        rt1Var.a(true);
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
        et1 et1Var;
        ir5 ir5Var;
        ir5 ir5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        gw1 gw1Var = this.o0;
        z02 z02Var = gw1Var.c4;
        if (z02Var != null) {
            z02Var.f();
        }
        if (bm.E || gw1Var.isInBubbleMode()) {
            p54 emojiView = gw1Var.a0.getEmojiView();
            ws1 ws1Var = gw1Var.a0;
            y = emojiView != null ? ws1Var.getEmojiView().getY() : ws1Var.getY();
        } else {
            y = gw1Var.a0.getY();
        }
        View view = gw1Var.b9;
        if (view != null) {
            aVar = ((e) gw1Var).actionBar;
        }
        ws1 ws1Var2 = gw1Var.a0;
        if (ws1Var2 == null || !ws1Var2.o4 || motionEvent.getY() >= y) {
            gw1Var.I9 = motionEvent.getY();
            uwb m = gw1Var.w9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!gw1Var.w9.w() || !gw1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                rs1 rs1Var = gw1Var.F1;
                if (rs1Var != null) {
                    if (gw1Var.J3 != null) {
                        z = rs1Var.B(motionEvent);
                        if (gw1Var.F1.I) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !gw1Var.w9.w() || (motionEvent.getY() >= gw1Var.A0.getTop() && motionEvent.getY() <= gw1Var.A0.getBottom())) {
                            et1Var = gw1Var.Ya;
                            if (!et1Var.n) {
                                return et1Var.h(motionEvent);
                            }
                            wl4 wl4Var = wl4.f;
                            if (wl4Var == null || !wl4Var.a) {
                                if (gw1Var.isInPreviewMode() && gw1Var.la) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (gw1Var.y1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                y37 y37Var = gw1Var.y1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (y37Var != null) {
                                                    ((kw1) y37Var.b).getLocationInWindow(iArr2);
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
                                        yr1 yr1Var = gw1Var.p1;
                                        if (yr1Var != null) {
                                            yr1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = bm.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], gw1Var.p1.getMeasuredWidth() + i5, gw1Var.p1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.j0 = motionEvent.getX();
                                                    this.k0 = motionEvent.getY();
                                                    this.l0 = SystemClock.elapsedRealtime();
                                                    this.m0 = z3;
                                                    yr1 yr1Var2 = gw1Var.p1;
                                                    if (yr1Var2 != null) {
                                                        yr1Var2.i0.c(z3);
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
                                        yr1 yr1Var3 = gw1Var.p1;
                                        if (yr1Var3 != null) {
                                            yr1Var3.i0.c(false);
                                        }
                                        if (this.m0 || (p4f.a(this.j0, this.k0, motionEvent.getX(), motionEvent.getY()) < bm.M(6.0f) && SystemClock.elapsedRealtime() - this.l0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.m0) {
                                                ir5Var2 = ((e) gw1Var).parentLayout;
                                                gw1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) ir5Var2).R(ProfileActivity.b3(gw1Var.l6));
                                            } else {
                                                ir5Var = ((e) gw1Var).parentLayout;
                                                ((ActionBarLayout) ir5Var).o();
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
                                cd0 cd0Var = (cd0) wl4.t().d;
                                if (cd0Var != null) {
                                    cd0Var.onTouchEvent(motionEvent);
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
                        View[] viewArr = rs1Var.e;
                        if (rs1Var.I) {
                            rs1Var.J = true;
                            rs1Var.I = false;
                            rs1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                rs1Var.F(view2, rs1Var.E ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            rs1Var.d = 0;
                            rs1Var.c = 1.0f;
                            xsc xscVar = rs1Var.N;
                            if (xscVar != null) {
                                xscVar.g(1.0f, 0, rs1Var.b);
                            }
                            rs1Var.x(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                et1Var = gw1Var.Ya;
                if (!et1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gw1 gw1Var = this.o0;
        wac wacVar = gw1Var.n0;
        float progress = (view == wacVar || (view != null && (view == this.M || view == this.N)) || view == gw1Var.Z || (view instanceof nva) || wacVar == null) ? 0.0f : wacVar.getProgress() * gw1Var.n0.getContentWidth();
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
        return this.o0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.o0.getThemedColor(gyb.oa);
        ColorDrawable colorDrawable = this.n0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.n0 = new ColorDrawable(themedColor);
        }
        return this.n0;
    }

    @Override // pwa
    public int getKeyboardHeight() {
        if (this.o0.rb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // pwa
    public Drawable getNewDrawable() {
        gw1 gw1Var = this.o0;
        if (gw1Var.Q7()) {
            return getCompactBackground();
        }
        Drawable m = gw1Var.Ga.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // pwa
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.o0.Ga.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ir5 ir5Var;
        ir5 ir5Var2;
        ir5 ir5Var3;
        es1 es1Var;
        super.onAttachedToWindow();
        gw1 gw1Var = this.o0;
        if (gw1Var.rb) {
            this.I.b = gw1Var.m1;
        } else {
            ir5Var = ((e) gw1Var).parentLayout;
            if (ir5Var != null) {
                ir5Var2 = ((e) gw1Var).parentLayout;
                if (((ActionBarLayout) ir5Var2).b) {
                    kb kbVar = this.I;
                    ir5Var3 = ((e) gw1Var).parentLayout;
                    kbVar.b = (FrameLayout) ir5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.I.c();
        gw1Var.a0.setAdjustPanLayoutHelper(this.I);
        db7 db7Var = MediaController.y().v0;
        if (db7Var != null && ((db7Var.i4() || db7.N4(db7Var.k)) && db7Var.T == 0 && db7.B0(db7Var.k) == gw1Var.l6)) {
            MediaController.y().o0(gw1Var.d6(false), gw1Var.M8, gw1Var.K8, true);
        }
        hf2 hf2Var = gw1Var.ra;
        if (hf2Var != null) {
            hf2Var.G.I();
            qm qmVar = hf2Var.m0;
            if (qmVar != null && (es1Var = hf2Var.b0) != null) {
                qmVar.b(es1Var);
            }
            uv7.f(hf2Var.f0).b(hf2Var, 2);
        }
        gw1Var.Za.i();
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        es1 es1Var;
        super.onDetachedFromWindow();
        this.I.d();
        gw1 gw1Var = this.o0;
        hf2 hf2Var = gw1Var.ra;
        if (hf2Var != null) {
            uv7.f(hf2Var.f0).n(hf2Var, 2);
            hf2Var.G.K();
            qm qmVar = hf2Var.m0;
            if (qmVar != null && (es1Var = hf2Var.b0) != null) {
                qmVar.o(es1Var);
            }
            hf2Var.R = 0.0f;
            hf2Var.Q = 0L;
            gw1Var.ra = null;
        }
        gw1Var.Za.j();
        bm.f3(new vc((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        gw1 gw1Var;
        n91 n91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (n91Var = (gw1Var = this.o0).N2) == null || !n91Var.a() || gw1Var.N2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Nd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // pwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        gw1 gw1Var = this.o0;
        zy zyVar = gw1Var.w;
        int i12 = (measuredWidth - gw1Var.Ob) - gw1Var.Pb;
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
                int i15 = i14 & uv7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    g = ft8.g(i12, measuredWidth2, 2, gw1Var.Ob) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = gw1Var.Ob + layoutParams.leftMargin;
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
                            if (childAt != gw1Var.oa && childAt != gw1Var.za && childAt != gw1Var.U && !(childAt instanceof ym5) && childAt != gw1Var.n0) {
                                if (childAt instanceof uwb) {
                                    i10 = gw1Var.cb;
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
                                    if (!bm.E) {
                                        z2 = ((e) gw1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = gw1Var.a0.getBottom();
                                        }
                                    }
                                    i9 = gw1Var.a0.getTop() - childAt.getMeasuredHeight();
                                    M = bm.M(1.0f);
                                    i9 += M;
                                } else {
                                    ws1 ws1Var = gw1Var.a0;
                                    if (ws1Var != null && (childAt == ws1Var.D2 || childAt == ws1Var.C2)) {
                                        i9 = ft8.C(7.0f, zyVar.e(), i9);
                                        i6 -= bm.M(3.0f);
                                    } else if (childAt == gw1Var.L2) {
                                        i9 = ft8.C(7.0f, zyVar.e(), i9);
                                    } else if (ws1Var != null && childAt == ws1Var.f1) {
                                        i9 = ft8.C(9.0f, zyVar.e(), i9);
                                    } else if (childAt == gw1Var.A0 || childAt == gw1Var.y0 || childAt == gw1Var.m3 || childAt == gw1Var.n3 || childAt == gw1Var.o3) {
                                        i10 = gw1Var.cb;
                                    } else if (childAt != gw1Var.R) {
                                        aVar = ((e) gw1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (gw1Var.isInPreviewMode()) {
                                                M = bm.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == gw1Var.K8) {
                                            aVar2 = ((e) gw1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != gw1Var.q3 && childAt != gw1Var.r3 && childAt != gw1Var.x0) {
                                            if (childAt instanceof fc7) {
                                                i9 = bm.m;
                                            } else if (childAt != gw1Var.V) {
                                                if (childAt != gw1Var.c4) {
                                                }
                                            }
                                        }
                                    } else if (ws1Var.Z0()) {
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
                    g = (measuredWidth - gw1Var.Pb) - measuredWidth2;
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
        ms1 ms1Var = gw1Var.n3;
        if (ms1Var != null) {
            ms1Var.setBackgroundHeight(getMeasuredHeight());
        }
        gw1Var.K7();
        gw1Var.M7();
        gw1Var.wd(false, false);
        K();
        gw1Var.E5();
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
        e41 e41Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        yr1 yr1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        r6 r6Var;
        a aVar8;
        t7 t7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        gw1 gw1Var = this.o0;
        zy zyVar = gw1Var.w;
        int i7 = (size - gw1Var.Ob) - gw1Var.Pb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        g55 g55Var = gw1Var.N.a;
        if (g55Var instanceof k55) {
            k55 k55Var = (k55) g55Var;
            k55Var.h = i7;
            k55Var.n = size2;
        }
        int i8 = 0;
        if (this.W != i7) {
            gw1Var.T4 = false;
            this.W = makeMeasureSpec;
            z4 = ((e) gw1Var).inPreviewMode;
            if (z4 || (user = gw1Var.f) == null || !user.self) {
                gw1Var.ma = false;
            } else {
                yva titleTextView = gw1Var.p1.getTitleTextView();
                if (i7 - bm.M(152.0f) > bm.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !gw1Var.na;
                    gw1Var.ma = z5;
                    if (!z5 || gw1Var.na || wlc.x(gw1Var.f)) {
                        yr1Var = gw1Var.p1;
                        if (yr1Var != null && yr1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) gw1Var.p1.getLayoutParams()).rightMargin = bm.M(gw1Var.g4 != 3 && ((t7Var = gw1Var.m0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        yr1 yr1Var2 = gw1Var.p1;
                        if (yr1Var2 != null && yr1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) gw1Var.p1.getLayoutParams()).rightMargin = bm.M(52.0f);
                        }
                    }
                    if (gw1Var.ma) {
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
                        r6Var.e((gw1Var.na || gw1Var.ma) ? 8 : 0);
                    }
                    t7Var2 = gw1Var.j0;
                    if (t7Var2 != null) {
                        TLRPC.UserFull userFull = gw1Var.t8;
                        if (gw1Var.na) {
                            t7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            t7Var2.S(32);
                        }
                    }
                    gw1Var.T4 = false;
                } else {
                    gw1Var.ma = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            yr1Var = gw1Var.p1;
            if (yr1Var != null) {
                ((ViewGroup.MarginLayoutParams) gw1Var.p1.getLayoutParams()).rightMargin = bm.M(gw1Var.g4 != 3 && ((t7Var = gw1Var.m0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (gw1Var.ma) {
            }
            aVar7 = ((e) gw1Var).actionBar;
            if (!aVar7.o0) {
                r6Var.e((gw1Var.na || gw1Var.ma) ? 8 : 0);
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
        boolean z6 = this.f + gw1Var.Qa >= bm.M(20.0f);
        if (this.V != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (gw1Var.Ra > 0 && keyboardHeight <= bm.M(20.0f)) {
            i3 = gw1Var.Ra;
            gw1Var.Qa = i3;
        } else if (keyboardHeight <= bm.M(20.0f)) {
            i3 = gw1Var.a0.T0() ? gw1Var.a0.getEmojiPadding() : 0;
            gw1Var.Qa = i3;
        } else {
            gw1Var.Qa = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + gw1Var.Qa >= bm.M(20.0f);
        if (MediaController.y().v0 != null && MediaController.y().v0.i4() && z6 != z7) {
            for (int i9 = 0; i9 < gw1Var.A0.getChildCount(); i9++) {
                View childAt = gw1Var.A0.getChildAt(i9);
                if (childAt instanceof yd2) {
                    db7 messageObject = ((yd2) childAt).getMessageObject();
                    if (messageObject.i4() && MediaController.y().H(messageObject)) {
                        gw1Var.A0.getClass();
                        int T = RecyclerView.T(childAt);
                        if (T >= 0) {
                            gw1Var.C0.h1(T, (int) (((((gw1Var.A0.getMeasuredHeight() - gw1Var.R9) - gw1Var.db) + ((this.f + gw1Var.Qa) - r1)) - (z7 ? bm.u : bm.e3(gw1Var.b8(), gw1Var.Q7()))) / 2.0f), false);
                            gw1Var.D0.g(T);
                            this.I.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(gw1Var.a0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) gw1Var).inPreviewMode;
                            if (!z || gw1Var.rb) {
                                this.U = 0;
                            } else {
                                this.U = gw1Var.a0.getMeasuredHeight();
                            }
                            gw1Var.cb = 0;
                            gw1Var.db = 0;
                            if (joa.f() && !gw1Var.rb && gw1Var.H != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = gw1Var.I;
                                gw1Var.cb = i11;
                                gw1Var.db = i11;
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
                                        } else if (childAt2 == gw1Var.A0 || childAt2 == gw1Var.y0 || (childAt2 instanceof uwb)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), gw1Var.cb + size2 + gw1Var.db), TLObject.FLAG_30));
                                        } else if (childAt2 == gw1Var.R) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = bm.M(10.0f);
                                            int i13 = i10 - this.U;
                                            z3 = ((e) gw1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, bm.M((gw1Var.a0.Z0() ? 48 : i8) + 2) + (i13 - (z3 ? bm.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == gw1Var.q3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            gw1Var.q3.setInternalPadding(bm.M(12.0f) + zyVar.e() + ((int) gw1Var.Bd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == gw1Var.r3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - zyVar.e()) - ((int) gw1Var.Bd)) - bm.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == gw1Var.f1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (gw1Var.a0.U0(childAt2)) {
                                            qz1 qz1Var = gw1Var.a0.w2;
                                            if (childAt2 == qz1Var && qz1Var != null) {
                                                i12 = qz1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) gw1Var).inBubbleMode;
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
                                            os1 os1Var = gw1Var.X1;
                                            if (childAt2 == os1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) os1Var.getLayoutParams();
                                                z77 adapter = gw1Var.X1.getAdapter();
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
                                                int i14 = i10 + gw1Var.cb;
                                                if (keyboardHeight <= bm.M(20.0f) || getLayoutParams().height >= 0 || gw1Var.rb) {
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
                                            } else if (childAt2 instanceof fc7) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - bm.m) - bm.n, TLObject.FLAG_30));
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
                                gw1Var.K7();
                                gw1Var.M7();
                                gw1Var.S4 = false;
                                es1 es1Var = gw1Var.A0;
                                es1Var.measure(View.MeasureSpec.makeMeasureSpec(es1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gw1Var.A0.getMeasuredHeight(), TLObject.FLAG_30));
                                gw1Var.T4 = false;
                            }
                            i5 = gw1Var.N4;
                            if (i5 != -1) {
                                bm.f3(new be((Object) this, i5, (byte) 21));
                                gw1Var.N4 = -1;
                            }
                            e41Var = e41.x;
                            if (e41Var != null && gw1Var.ed != null) {
                                e41Var.l();
                            }
                            gw1Var.d5();
                            this.V = size2;
                        }
                    }
                }
            }
        }
        ly1 ly1Var = gw1Var.a0.M4;
        bm.r(ly1Var);
        ly1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(gw1Var.a0, makeMeasureSpec, 0, i2, 0);
        z = ((e) gw1Var).inPreviewMode;
        if (z) {
        }
        this.U = 0;
        gw1Var.cb = 0;
        gw1Var.db = 0;
        if (joa.f()) {
            int i112 = gw1Var.I;
            gw1Var.cb = i112;
            gw1Var.db = i112;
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
        e41Var = e41.x;
        if (e41Var != null) {
            e41Var.l();
        }
        gw1Var.d5();
        this.V = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        gw1 gw1Var = this.o0;
        em0.d(gw1Var.R8, gw1Var.fragmentView);
        gw1Var.S8.d();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.o0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        gw1 gw1Var = this.o0;
        gw1Var.U9 = i2;
        gw1Var.K7();
        gw1Var.M7();
    }
}
