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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jw1 extends j5b {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final hw1 j0;
    public final hw1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final /* synthetic */ wx1 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [hw1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [hw1] */
    public jw1(wx1 wx1Var, Context context, dx5 dx5Var) {
        super(context, dx5Var);
        this.s0 = wx1Var;
        final byte b = 0;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new fv5(this) { // from class: hw1
            public final /* synthetic */ jw1 b;

            {
                this.b = this;
            }

            @Override // fv5
            public final void a(txb txbVar, RectF rectF) {
                byte b2 = b;
                txbVar.b = true;
            }

            @Override // fv5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        wx1 wx1Var2 = this.b.s0;
                        if (wx1Var2.E0.f1() && wx1Var2.E0.getOverScrollMode() != 2) {
                            wx1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            wx1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = wx1Var2.E0.getChildCount();
                                tt1 tt1Var = wx1Var2.E0;
                                if (i >= childCount) {
                                    tt1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = tt1Var.getChildAt(i);
                                    if (!wx1Var2.fb(childAt, rectF)) {
                                        if (childAt instanceof dg2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            dg2 dg2Var = (dg2) childAt;
                                            if (dg2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, dg2Var.c0);
                                                dg2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            wx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (dg2Var.s2()) {
                                                canvas.save();
                                                canvas.translate(dg2Var.getX(), dg2Var.getY());
                                                dg2Var.j1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof do1;
                                            tt1 tt1Var2 = wx1Var2.E0;
                                            if (z) {
                                                tt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((do1) childAt).I(canvas);
                                                canvas.restore();
                                            } else {
                                                tt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        jw1 jw1Var = this.b;
                        wx1 wx1Var3 = jw1Var.s0;
                        RectF rectF2 = jw1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, jw1Var.getWidth(), jw1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = wx1Var3.Od.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, d7c.k0(d7c.q1(f * 0.85f, wx1Var3.getThemedColor(d7c.X5))));
                            }
                            un0.b(jw1Var.j0, canvas, rectF, wx1Var3.E0, jw1Var, i2);
                            ew ewVar = wx1Var3.e4;
                            if (ewVar != null) {
                                un0.b(ewVar, canvas, rectF, ewVar, jw1Var, i3);
                            }
                            eu1 eu1Var = wx1Var3.J1;
                            if (eu1Var != null && eu1Var.getVisibility() == 0) {
                                int childCount2 = wx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = wx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof fy1) && childAt2.getVisibility() == 0) {
                                        jw1 jw1Var2 = ((fy1) childAt2).a.q1;
                                        un0.a(jw1Var2.k0, canvas, rectF, jw1Var2, jw1Var);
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
        this.k0 = new fv5(this) { // from class: hw1
            public final /* synthetic */ jw1 b;

            {
                this.b = this;
            }

            @Override // fv5
            public final void a(txb txbVar, RectF rectF) {
                byte b22 = b2;
                txbVar.b = true;
            }

            @Override // fv5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        wx1 wx1Var2 = this.b.s0;
                        if (wx1Var2.E0.f1() && wx1Var2.E0.getOverScrollMode() != 2) {
                            wx1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            wx1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = wx1Var2.E0.getChildCount();
                                tt1 tt1Var = wx1Var2.E0;
                                if (i >= childCount) {
                                    tt1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = tt1Var.getChildAt(i);
                                    if (!wx1Var2.fb(childAt, rectF)) {
                                        if (childAt instanceof dg2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            dg2 dg2Var = (dg2) childAt;
                                            if (dg2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, dg2Var.c0);
                                                dg2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            wx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (dg2Var.s2()) {
                                                canvas.save();
                                                canvas.translate(dg2Var.getX(), dg2Var.getY());
                                                dg2Var.j1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof do1;
                                            tt1 tt1Var2 = wx1Var2.E0;
                                            if (z) {
                                                tt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((do1) childAt).I(canvas);
                                                canvas.restore();
                                            } else {
                                                tt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        jw1 jw1Var = this.b;
                        wx1 wx1Var3 = jw1Var.s0;
                        RectF rectF2 = jw1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, jw1Var.getWidth(), jw1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = wx1Var3.Od.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, d7c.k0(d7c.q1(f * 0.85f, wx1Var3.getThemedColor(d7c.X5))));
                            }
                            un0.b(jw1Var.j0, canvas, rectF, wx1Var3.E0, jw1Var, i2);
                            ew ewVar = wx1Var3.e4;
                            if (ewVar != null) {
                                un0.b(ewVar, canvas, rectF, ewVar, jw1Var, i3);
                            }
                            eu1 eu1Var = wx1Var3.J1;
                            if (eu1Var != null && eu1Var.getVisibility() == 0) {
                                int childCount2 = wx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = wx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof fy1) && childAt2.getVisibility() == 0) {
                                        jw1 jw1Var2 = ((fy1) childAt2).a.q1;
                                        un0.a(jw1Var2.k0, canvas, rectF, jw1Var2, jw1Var);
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
        this.L = new iw1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        wx1 wx1Var = this.s0;
        wx1Var.q1.setTranslationY(f);
        aVar = ((e) wx1Var).actionBar;
        aVar.setTranslationY(0.0f);
        bv1 bv1Var = wx1Var.ec;
        if (bv1Var != null) {
            bv1Var.setTranslationY(wx1Var.H1 != null ? r2.getCurrentHeight() : 0);
        }
        ss5 ss5Var = wx1Var.P1;
        if (ss5Var != null) {
            ss5Var.setTranslationY(0.0f);
        }
        ss5 ss5Var2 = wx1Var.O1;
        if (ss5Var2 != null) {
            ss5Var2.setTranslationY(0.0f);
        }
        wx1Var.j1.setTranslationY(0.0f);
        wx1Var.V.setTranslationY(0.0f);
        wx1Var.ba = 0.0f;
        wx1Var.q1.setBackgroundTranslation(0);
        s sVar = wx1Var.u3;
        if (sVar != null) {
            sVar.A0 = 0.0f;
            sVar.f0();
        }
        cb1 cb1Var = wx1Var.R2;
        if (cb1Var != null) {
            wn0 wn0Var = (wn0) cb1Var.b;
            wn0Var.u = 0.0f;
            wn0Var.d.invalidate();
        }
        wx1Var.setFragmentPanTranslationOffset(0);
        wx1Var.T7();
    }

    @Override // j5b
    public final boolean H() {
        return false;
    }

    @Override // j5b
    public final boolean I() {
        return false;
    }

    @Override // j5b
    public final int J() {
        d71 d71Var = this.s0.c2;
        if (d71Var == null || !d71Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // j5b
    public final void M(Drawable drawable) {
        wx1 wx1Var = this.s0;
        phd phdVar = wx1Var.c0;
        ab5 c = phdVar.c(drawable);
        float B = cn.B(phdVar.b(c));
        float B2 = cn.B(phdVar.a(c));
        wx1Var.Mc = B <= 0.721f;
        wx1Var.Nc = B2 <= 0.9f;
        wx1Var.R.a = c;
        jb5 jb5Var = wx1Var.N;
        if (jb5Var != null) {
            Iterator it = jb5Var.w.iterator();
            while (it.hasNext()) {
                fo0 fo0Var = ((ho0) it.next()).k0;
                if (fo0Var != null) {
                    fo0Var.h = true;
                }
            }
        }
        jb5 jb5Var2 = wx1Var.O;
        if (jb5Var2 != null) {
            Iterator it2 = jb5Var2.w.iterator();
            while (it2.hasNext()) {
                fo0 fo0Var2 = ((ho0) it2.next()).k0;
                if (fo0Var2 != null) {
                    fo0Var2.h = true;
                }
            }
        }
        n22 n22Var = wx1Var.d0;
        if (n22Var != null) {
            n22Var.setOverlayColor(xwa.B0 ? wx1Var.getThemedColor(d7c.pa) : 0);
            wx1Var.d0.invalidate();
        }
        de2 de2Var = wx1Var.Y;
        if (de2Var != null) {
            de2Var.invalidate();
        }
        wx1Var.q1.invalidate();
        Iterator it3 = wx1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        wx1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, dg2 dg2Var, int i) {
        int save = canvas.save();
        wx1 wx1Var = this.s0;
        float x = dg2Var.getX() + wx1Var.E0.getLeft();
        float y = dg2Var.getY() + wx1Var.E0.getY() + dg2Var.getPaddingTop();
        float alpha = dg2Var.a() ? dg2Var.getAlpha() : 1.0f;
        canvas.clipRect(wx1Var.E0.getLeft(), f, wx1Var.E0.getRight(), ((((wx1Var.E0.getY() + wx1Var.E0.getMeasuredHeight()) - wx1Var.jb) - wx1Var.w.e()) - wx1Var.Id) - cn.M(9.0f));
        canvas.translate(x, y);
        dg2Var.setInvalidatesParent(true);
        if (i == 0) {
            dg2Var.B1(alpha, canvas, true);
        } else if (i == 1) {
            dg2Var.i1(canvas, alpha);
        } else if (i == 2) {
            dg2Var.R0(alpha, canvas, dg2Var.getCurrentPosition() != null && (dg2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = dg2Var.getCurrentPosition() != null && (dg2Var.getCurrentPosition().l & 1) == 0;
            dg2Var.W0(canvas, alpha);
            if (!z) {
                dg2Var.r1(canvas, alpha, null);
            }
        } else if (i == 4 && ((dg2Var.getCurrentPosition() == null || (dg2Var.getCurrentPosition().l & 1) != 0) && wx1Var.k9 != null)) {
            float f2 = (wx1Var.f9 * wx1Var.i9) / 0.2f;
            canvas.save();
            dg2Var.w1(canvas, wx1Var.k9, f2, wx1Var.g9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            dg2Var.x1(this, canvas, wx1Var.l9, wx1Var.k9, f2);
            canvas.restore();
        }
        dg2Var.setInvalidatesParent(false);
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
        cb1 cb1Var;
        a aVar;
        qh7 qh7Var;
        boolean z;
        boolean z2;
        mu1 mu1Var;
        qh7 qh7Var2;
        s sVar;
        a aVar2;
        a aVar3;
        wx1 wx1Var = this.s0;
        boolean z3 = false;
        if ((wx1Var.h9 == null && wx1Var.ua.a.size() <= 0) || (view != wx1Var.C1 && view != wx1Var.q3 && view != wx1Var.r3 && view != wx1Var.R9 && view != wx1Var.Fa && view != wx1Var.x2 && view != null && view != wx1Var.R3 && view != wx1Var.S3)) {
            if ((view != wx1Var.R3 || !PhotoViewer.r0().W0()) && (!wx1Var.Aa || view != wx1Var.E0)) {
                if (wx1Var.Sa) {
                    aVar3 = ((e) wx1Var).actionBar;
                }
                if (view != wx1Var.u3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (cb1Var = wx1Var.R2) != null && cb1Var.a() && wx1Var.R2.getTag() != null) {
                            aVar = ((e) wx1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        qh7Var = MediaController.x().y0;
                        if (qh7Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == wx1Var.P8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) wx1Var).actionBar;
                    } else {
                        if (view != wx1Var.E0) {
                            if (view != wx1Var.Y) {
                            }
                        }
                        qh7Var = MediaController.x().y0;
                        if (qh7Var == null && qh7Var.T == 0) {
                            z = qh7Var.s4();
                            if (z || qh7.X4(qh7Var.k)) {
                                z2 = true;
                                if (view == wx1Var.P8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-wx1Var.va) - (wx1Var.Ca != 0.0f ? (wx1Var.E0.getMeasuredHeight() - wx1Var.va) * wx1Var.Ca : 0.0f));
                                    if (qh7Var != null && qh7Var.D == 5) {
                                        if (d7c.e3 != null && wx1Var.R8.d) {
                                            int f3 = cn.f3(wx1Var.m8(), xwa.B0);
                                            int x = ((int) view.getX()) - cn.M(3.0f);
                                            int y = ((int) view.getY()) - cn.M(2.0f);
                                            canvas.save();
                                            canvas.scale(wx1Var.P8.getScaleX(), wx1Var.P8.getScaleY(), view.getX(), view.getY());
                                            d7c.e3.setAlpha(v28.d4);
                                            TLRPC.Document I0 = qh7Var.I0();
                                            n6a V1 = I0 != null ? qh7Var.V1(m6a.a(I0.id)) : null;
                                            if (V1 != null) {
                                                o5a o5aVar = wx1Var.S8;
                                                if (o5aVar == null) {
                                                    o5aVar = new o5a();
                                                    wx1Var.S8 = o5aVar;
                                                }
                                                o5aVar.f(V1, Math.max(0L, MediaController.x().A(qh7Var)));
                                                d7c.e3.a(canvas, wx1Var.S8.d(view.getX(), view.getY(), f3, cn.M(1.0f)));
                                            } else {
                                                d7c.e3.setBounds(x, y, cn.M(6.0f) + x + f3, cn.M(6.0f) + f3 + y);
                                                d7c.e3.draw(canvas);
                                            }
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-cn.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == wx1Var.Y && (sVar = wx1Var.u3) != null && sVar.getVisibility() == 0) {
                                    super.drawChild(canvas, wx1Var.u3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == wx1Var.E0 && qh7Var.D != 5 && (mu1Var = wx1Var.P8) != null && mu1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-wx1Var.va) - (wx1Var.Ca != 0.0f ? (wx1Var.E0.getMeasuredHeight() - wx1Var.va) * wx1Var.Ca : 0.0f)) + wx1Var.wa);
                                    super.drawChild(canvas, wx1Var.P8, j);
                                    if (wx1Var.Q8 != null) {
                                        canvas.save();
                                        canvas.translate(wx1Var.Q8.getX(), wx1Var.E0.getY() + wx1Var.Q8.getTop());
                                        dg2 dg2Var = wx1Var.Q8;
                                        if (z) {
                                            dg2Var.u1(canvas);
                                            invalidate();
                                            wx1Var.Q8.invalidate();
                                        } else {
                                            dg2Var.k1(canvas);
                                            dg2 dg2Var2 = wx1Var.Q8;
                                            if (!dg2Var2.ba && ((qh7Var2 = dg2Var2.W5) == null || qh7Var2.D != 27)) {
                                                dg2Var2.B1(dg2Var2.getAlpha(), canvas, true);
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
                        if (view == wx1Var.P8) {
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
        wx1 wx1Var = this.s0;
        return view == wx1Var.R2 || view == wx1Var.J1 || view == wx1Var.R9 || view == wx1Var.d0 || view == wx1Var.d4 || view == wx1Var.r0 || (view instanceof e4b);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        wx1 wx1Var = this.s0;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var == null || view != ju1Var.q0) {
            super.addView(view, i, layoutParams);
        } else {
            n22 n22Var = wx1Var.d0;
            int indexOfChild = n22Var != null ? indexOfChild(n22Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        ju1 ju1Var2 = wx1Var.e0;
        if (ju1Var2 != null && view == ju1Var2.q0) {
            yr0 yr0Var = (yr0) view;
            yr0Var.setBackgroundDrawable(wx1Var.P.c(yr0Var.c, wx1Var.I, false));
        }
        ju1 ju1Var3 = wx1Var.e0;
        if (ju1Var3 == null || view != (lVar = ju1Var3.G2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(wx1Var.P);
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
        jw1 jw1Var;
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
        do1 do1Var;
        lh7 lh7Var;
        dg2 dg2Var;
        ih7 ih7Var;
        lh7 lh7Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        dg2 dg2Var2;
        ArrayList arrayList6;
        f00 f00Var;
        float f6;
        float f7;
        boolean z;
        bu1 bu1Var;
        float f8;
        float f9;
        ju1 ju1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        float f14;
        float f15;
        View view2;
        float f16;
        ih7 ih7Var2;
        Integer num;
        int i6;
        jw1 jw1Var2;
        float f17;
        do1 do1Var2;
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
        s02 s02Var;
        dg2 dg2Var3;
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
        vt1 vt1Var;
        jw1 jw1Var3 = this;
        wx1 wx1Var = jw1Var3.s0;
        f00 f00Var2 = wx1Var.w;
        ArrayList arrayList7 = wx1Var.J6;
        wx1Var.e0.B3();
        wx1Var.ed();
        if (wx1Var.Za || ((vt1Var = wx1Var.F0) != null && vt1Var.k())) {
            wx1Var.Za = false;
            wx1Var.rd();
        }
        wx1Var.Kd(false, false);
        wx1Var.td();
        ss5 ss5Var = wx1Var.z2;
        if (ss5Var != null && ss5Var.c0) {
            ss5Var.B();
        }
        ss5 ss5Var2 = wx1Var.B2;
        if (ss5Var2 != null && ss5Var2.c0) {
            ss5Var2.B();
        }
        float f33 = 0.2f;
        float f34 = 2.0f;
        if (wx1Var.Sa) {
            aVar10 = ((e) wx1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), jw1Var3.getMeasuredWidth(), jw1Var3.getMeasuredHeight(), (int) (wx1Var.Ta * 255.0f), 31);
            float f35 = (wx1Var.Ta * 0.2f) + 0.8f;
            canvas2.scale(f35, f35, jw1Var3.getMeasuredWidth() / 2.0f, jw1Var3.getMeasuredHeight() / 2.0f);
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
            dg2 dg2Var4 = (dg2) arrayList7.get(i9);
            mh7 mh7Var = dg2Var4.getMessageObject().N1;
            if (mh7Var != null) {
                canvas2.save();
                aVar7 = ((e) wx1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) wx1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) wx1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    uu1 uu1Var = wx1Var.H1;
                    int currentHeight = measuredHeight + (uu1Var != null ? uu1Var.getCurrentHeight() : 0);
                    hu1 hu1Var = wx1Var.I1;
                    int currentHeight2 = currentHeight + (hu1Var != null ? hu1Var.getCurrentHeight() : 0);
                    z3 = ((e) wx1Var).inPreviewMode;
                    i7 = currentHeight2 + (z3 ? cn.m : 0);
                } else {
                    i7 = 0;
                }
                f31 = f34;
                f32 = f33;
                canvas2.clipRect(0.0f, i7 + wx1Var.Y9, jw1Var3.getWidth(), jw1Var3.getHeight());
                ImageReceiver photoImage = dg2Var4.getPhotoImage();
                dg2Var4.getLocationInWindow(cn.R);
                int topViewEnterProgress = (int) ((wx1Var.e0.getTopViewEnterProgress() * cn.M(48.0f)) + ((int) hd9.d(1.0f, mh7Var.g, dg2Var4.getTranslationY(), r9[1])));
                boolean z4 = mh7Var.h;
                float f36 = mh7Var.e;
                float f37 = mh7Var.b;
                float f38 = topViewEnterProgress;
                if (z4) {
                    canvas2.translate(f36, cn.V1(f37, f38, mh7Var.g));
                } else {
                    canvas2.translate(f36, cn.V1(f37, photoImage.r() + f38, mh7Var.g));
                }
                float f39 = mh7Var.d;
                canvas2.scale(f39, f39);
                if (!mh7Var.h) {
                    canvas2.translate(-photoImage.q(), -photoImage.r());
                }
                dg2Var4.setTimeAlpha(mh7Var.f);
                dg2Var4.draw(canvas2);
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
        if (wx1Var.k9 == null || wx1Var.h9 == null) {
            if (wx1Var.b9 != null) {
                wx1Var.c9.reset();
                float measuredWidth = jw1Var3.getMeasuredWidth() / wx1Var.Z8.getWidth();
                wx1Var.c9.postScale(measuredWidth, measuredWidth);
                wx1Var.a9.setLocalMatrix(wx1Var.c9);
                wx1Var.b9.setAlpha((int) (wx1Var.j9 * 255.0f));
                if (wx1Var.b9.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, jw1Var3.getMeasuredWidth(), jw1Var3.getMeasuredHeight(), wx1Var.b9);
                }
            } else {
                wx1Var.d9.setAlpha((int) (wx1Var.f9 * 255.0f * (wx1Var.h9 != null ? wx1Var.i9 : 1.0f)));
                if (wx1Var.d9.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, jw1Var3.getMeasuredWidth(), jw1Var3.getMeasuredHeight(), wx1Var.d9);
                }
            }
        }
        if (wx1Var.k9 != null && wx1Var.m9) {
            jw1Var3.invalidate();
        }
        View view3 = wx1Var.h9;
        if (view3 != null) {
            if (view3 == wx1Var.C1) {
                float f42 = wx1Var.i9;
                if (f42 < 1.0f) {
                    wx1Var.d9.setAlpha((int) ((1.0f - f42) * wx1Var.f9 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, jw1Var3.getMeasuredWidth(), jw1Var3.getMeasuredHeight(), wx1Var.d9);
                } else {
                    canvas3 = canvas;
                }
            } else if (view3 instanceof ImageView) {
                int save = canvas.save();
                if (wx1Var.i9 < 1.0f) {
                    canvas3 = canvas;
                    canvas3.saveLayerAlpha(wx1Var.h9.getLeft(), wx1Var.h9.getTop(), wx1Var.h9.getRight(), wx1Var.h9.getBottom(), (int) (wx1Var.i9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                }
                canvas3.translate(wx1Var.h9.getLeft(), wx1Var.h9.getTop());
                View view4 = wx1Var.h9;
                aVar6 = ((e) wx1Var).actionBar;
                if (view4 == aVar6.getBackButton()) {
                    canvas3.translate(wx1Var.h9.getX() - wx1Var.h9.getLeft(), 0.0f);
                    float measuredWidth2 = wx1Var.h9.getMeasuredWidth() / f40;
                    float measuredHeight2 = wx1Var.h9.getMeasuredHeight() / f40;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, wx1Var.e9);
                }
                wx1Var.h9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f43 = wx1Var.i9;
                if (f43 < 1.0f) {
                    wx1Var.d9.setAlpha((int) ((1.0f - f43) * wx1Var.f9 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, jw1Var3.getMeasuredWidth(), jw1Var3.getMeasuredHeight(), wx1Var.d9);
                }
            } else {
                canvas3 = canvas;
                float y = ((wx1Var.E0.getY() + wx1Var.X9) - wx1Var.Z9) - cn.M(4.0f);
                View view5 = wx1Var.h9;
                lh7 currentMessagesGroup = view5 instanceof dg2 ? ((dg2) view5).getCurrentMessagesGroup() : null;
                int childCount = wx1Var.E0.getChildCount();
                int i10 = 0;
                boolean z5 = false;
                while (true) {
                    arrayList = jw1Var3.f0;
                    f4 = 20.0f;
                    arrayList2 = jw1Var3.e0;
                    arrayList3 = jw1Var3.d0;
                    f3 = f2;
                    arrayList4 = jw1Var3.g0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = wx1Var.E0.getChildAt(i10);
                    if (childAt instanceof dg2) {
                        dg2Var = (dg2) childAt;
                        lh7Var = dg2Var.getCurrentMessagesGroup();
                        ih7Var = dg2Var.getCurrentPosition();
                        do1Var = null;
                    } else {
                        do1Var = childAt instanceof do1 ? (do1) childAt : null;
                        lh7Var = null;
                        dg2Var = null;
                        ih7Var = null;
                    }
                    float f44 = y;
                    if ((childAt == wx1Var.h9 || (currentMessagesGroup != null && currentMessagesGroup == lh7Var)) && childAt.getAlpha() != f3) {
                        if (z5 || dg2Var == null || currentMessagesGroup == null) {
                            lh7Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            dg2Var2 = dg2Var;
                            arrayList6 = arrayList4;
                            f00Var = f00Var2;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            kh7 kh7Var = currentMessagesGroup.m;
                            lh7Var2 = currentMessagesGroup;
                            dg2 dg2Var5 = kh7Var.m;
                            i4 = childCount;
                            if (dg2Var5 != null) {
                                float X1 = dg2Var5.X1(true);
                                float f45 = kh7Var.a + X1 + kh7Var.e;
                                float f46 = kh7Var.b + kh7Var.f;
                                float f47 = kh7Var.c + X1 + kh7Var.g;
                                float f48 = f46;
                                float f49 = kh7Var.d + kh7Var.h;
                                if (!kh7Var.j) {
                                    f48 = kh7Var.m.getTranslationY() + f48;
                                    f49 = kh7Var.m.getTranslationY() + f49;
                                }
                                float M = f48 < (wx1Var.X9 - ((float) wx1Var.Z9)) - ((float) cn.M(20.0f)) ? (wx1Var.X9 - wx1Var.Z9) - cn.M(20.0f) : f48;
                                view = childAt;
                                float M2 = f49 > ((float) (cn.M(20.0f) + wx1Var.E0.getMeasuredHeight())) ? cn.M(20.0f) + wx1Var.E0.getMeasuredHeight() : f49;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        dg2Var3 = dg2Var;
                                        z2 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    qh7 qh7Var = (qh7) arrayList8.get(i11);
                                    ArrayList arrayList9 = arrayList8;
                                    int i13 = i11;
                                    if (wx1Var.s6[qh7.E0(qh7Var.k) == wx1Var.p6 ? (char) 0 : (char) 1].indexOfKey(qh7Var.i1()) < 0) {
                                        dg2Var3 = dg2Var;
                                        z2 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        arrayList8 = arrayList9;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - f00Var2.e()) - wx1Var.Id) - cn.M(9.0f);
                                bu1 bu1Var2 = wx1Var.b2;
                                float d = measuredHeight3 - (bu1Var2 != null ? bu1Var2.d() : f3);
                                bu1 bu1Var3 = wx1Var.b2;
                                canvas3.clipRect(f3, f44 + (bu1Var3 != null ? bu1Var3.e() : f3), getMeasuredWidth(), d);
                                canvas3.translate(f3, wx1Var.E0.getY());
                                boolean z6 = kh7Var.k;
                                boolean z7 = kh7Var.l;
                                arrayList6 = arrayList4;
                                f00Var = f00Var2;
                                dg2Var2 = dg2Var3;
                                f6 = 1.0f;
                                kh7Var.m.L0(canvas, (int) f45, (int) M, (int) f47, (int) M2, z6, z7, z2, 0);
                                canvas.restore();
                                z = true;
                                if (dg2Var2 != null && dg2Var2.getPhotoImage().E()) {
                                    invalidate();
                                }
                                float left = wx1Var.E0.getLeft();
                                float right = wx1Var.E0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - f00Var.e()) - wx1Var.Id) - wx1Var.z7(ukc.c)) - cn.M(f7);
                                bu1Var = wx1Var.b2;
                                if (bu1Var == null) {
                                    float max = Math.max(0.0f, bu1Var.e());
                                    f9 = Math.max(0.0f, wx1Var.b2.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                ju1Var = wx1Var.e0;
                                if (ju1Var != null && (s02Var = ju1Var.q0) != null) {
                                    f9 = Math.max(f9, !s02Var.f ? 0.0f : Math.max(0.0f, s02Var.getMeasuredHeight() - (s02Var.c.getTranslationY() + s02Var.e)));
                                }
                                float f50 = f44 + f8;
                                float f51 = measuredHeight4 - f9;
                                if (dg2Var2 != null || !dg2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + wx1Var.E0.getLeft());
                                    f50 = Math.max(f50, view.getY() + wx1Var.E0.getY());
                                    right = Math.min(right, view.getX() + wx1Var.E0.getLeft() + view.getMeasuredWidth());
                                    f51 = Math.min(f51, view.getY() + wx1Var.E0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f51;
                                f11 = f50;
                                float f52 = right;
                                float max2 = Math.max(left, wx1Var.u7());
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
                                    if (dg2Var2 != null) {
                                        dg2Var2.setInvalidatesParent(true);
                                        dg2Var2.setScrimReaction(wx1Var.k9);
                                    } else if (do1Var != null) {
                                        do1Var.setInvalidatesParent(true);
                                        do1Var.setScrimReaction(wx1Var.k9);
                                    }
                                    canvas4.clipRect(f27, f13, f28, f15);
                                    canvas4.translate(view.getX() + wx1Var.E0.getLeft(), view.getY() + wx1Var.E0.getY());
                                    if (dg2Var2 != null && lh7Var2 == null && dg2Var2.M0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, dg2Var2.getPaddingTop());
                                        dg2Var2.N0(canvas4, true, false);
                                        canvas4.restore();
                                    }
                                    if (dg2Var2 != null && lh7Var2 == null) {
                                        float f53 = wx1Var.j9;
                                        if (dg2Var2.B2()) {
                                            f29 = 0.0f;
                                            f30 = Math.max(0.0f, f53);
                                        } else {
                                            f29 = 0.0f;
                                            f30 = 0.0f;
                                        }
                                        dg2Var2.Be = f30;
                                        if (dg2Var2.B2() && dg2Var2.W5 != null && f53 > f29) {
                                            if (dg2Var2.re == null) {
                                                dg2Var2.re = new Paint(1);
                                            }
                                            RectF rectF = cn.P;
                                            f14 = f28;
                                            f12 = f27;
                                            rectF.set(0.0f, dg2Var2.getPaddingTop() - dg2Var2.getCompactMessageSpacing(), dg2Var2.getMeasuredWidth(), dg2Var2.getMeasuredHeight());
                                            dg2Var2.re.setColor(mr2.l(d7c.q1(0.83f, d7c.u0(d7c.sd, dg2Var2.pc)), d7c.u0(d7c.oa, dg2Var2.pc)));
                                            dg2Var2.re.setAlpha((int) (r3.getAlpha() * f53));
                                            canvas4.drawRect(rectF, dg2Var2.re);
                                            view2 = view;
                                            view2.draw(canvas4);
                                            if (dg2Var2 == null && dg2Var2.s2()) {
                                                canvas4.save();
                                                f16 = 0.0f;
                                                canvas4.translate(0.0f, dg2Var2.getPaddingTop());
                                                dg2Var2.j1(canvas4);
                                                canvas4.restore();
                                            } else {
                                                f16 = 0.0f;
                                            }
                                            if (do1Var != null) {
                                                do1Var.I(canvas4);
                                            }
                                            canvas4.restore();
                                            if (dg2Var2 == null) {
                                                dg2Var2.setInvalidatesParent(false);
                                                dg2Var2.setScrimReaction(null);
                                            } else if (do1Var != null) {
                                                do1Var.setInvalidatesParent(false);
                                                do1Var.setScrimReaction(null);
                                            }
                                        }
                                    }
                                    f14 = f28;
                                    f12 = f27;
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (dg2Var2 == null) {
                                    }
                                    f16 = 0.0f;
                                    if (do1Var != null) {
                                    }
                                    canvas4.restore();
                                    if (dg2Var2 == null) {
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
                                ih7Var2 = ih7Var;
                                if (ih7Var2 != null) {
                                    if (dg2Var2 != null) {
                                    }
                                    num = wx1Var.k9;
                                    if (num == null && dg2Var2 != null && lh7Var2 == null) {
                                        if (wx1Var.b9 != null) {
                                            wx1Var.c9.reset();
                                            float measuredWidth3 = getMeasuredWidth() / wx1Var.Z8.getWidth();
                                            wx1Var.c9.postScale(measuredWidth3, measuredWidth3);
                                            wx1Var.a9.setLocalMatrix(wx1Var.c9);
                                            wx1Var.b9.setAlpha((int) (wx1Var.j9 * 255.0f));
                                            f22 = f16;
                                            f23 = f12;
                                            i6 = 1;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), wx1Var.b9);
                                        } else {
                                            f22 = f16;
                                            f23 = f12;
                                            i6 = 1;
                                            wx1Var.d9.setAlpha((int) (wx1Var.f9 * 255.0f * wx1Var.i9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), wx1Var.d9);
                                        }
                                        if (f11 < f10) {
                                            float f54 = (wx1Var.f9 * wx1Var.i9) / f41;
                                            float alpha = view2.getAlpha() * wx1Var.i9;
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
                                            canvas5.translate(view2.getX() + wx1Var.E0.getLeft(), view2.getY() + wx1Var.E0.getY() + view2.getPaddingTop());
                                            dg2Var2.w1(canvas5, wx1Var.k9, f54, wx1Var.g9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view2.getX() + wx1Var.E0.getLeft(), view2.getY() + wx1Var.E0.getY() + view2.getPaddingTop());
                                            f17 = f22;
                                            dg2Var2.x1(this, canvas5, wx1Var.l9, wx1Var.k9, f54);
                                            jw1Var2 = this;
                                            canvas.restore();
                                            canvas3 = canvas;
                                            f18 = f17;
                                            z5 = z;
                                        } else {
                                            jw1Var2 = this;
                                            canvas3 = canvas;
                                            f18 = f22;
                                            z5 = z;
                                        }
                                    } else {
                                        i6 = 1;
                                        jw1Var2 = this;
                                        f17 = f16;
                                        float f58 = f15;
                                        float f59 = f14;
                                        float f60 = f12;
                                        if (num != null && do1Var != null) {
                                            if (wx1Var.b9 == null) {
                                                wx1Var.c9.reset();
                                                float measuredWidth4 = jw1Var2.getMeasuredWidth() / wx1Var.Z8.getWidth();
                                                wx1Var.c9.postScale(measuredWidth4, measuredWidth4);
                                                wx1Var.a9.setLocalMatrix(wx1Var.c9);
                                                wx1Var.b9.setAlpha((int) (wx1Var.j9 * 255.0f));
                                                do1Var2 = do1Var;
                                                canvas.drawRect(0.0f, 0.0f, jw1Var2.getMeasuredWidth(), jw1Var2.getMeasuredHeight(), wx1Var.b9);
                                            } else {
                                                do1Var2 = do1Var;
                                                wx1Var.d9.setAlpha((int) (wx1Var.f9 * 255.0f * wx1Var.i9));
                                                canvas.drawRect(0.0f, 0.0f, jw1Var2.getMeasuredWidth(), jw1Var2.getMeasuredHeight(), wx1Var.d9);
                                            }
                                            if (f11 >= f10) {
                                                float f61 = (wx1Var.f9 * wx1Var.i9) / f41;
                                                float alpha2 = view2.getAlpha() * wx1Var.i9;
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
                                                canvas3.translate(view2.getX() + wx1Var.E0.getLeft(), view2.getY() + wx1Var.E0.getY() + view2.getPaddingTop());
                                                Integer num2 = wx1Var.k9;
                                                boolean z8 = wx1Var.g9;
                                                ql9 ql9Var = do1Var2.d0;
                                                ql9Var.getClass();
                                                do1Var2.d0(0.0f, 0.0f);
                                                ql9Var.A = f61;
                                                ql9Var.B = z8;
                                                ql9Var.d(canvas3, do1Var2.A0.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view2.getX() + wx1Var.E0.getLeft(), view2.getY() + wx1Var.E0.getY() + view2.getPaddingTop());
                                                int i15 = wx1Var.l9;
                                                Integer num3 = wx1Var.k9;
                                                ql9 ql9Var2 = do1Var2.d0;
                                                ql9Var2.getClass();
                                                f18 = 0.0f;
                                                do1Var2.d0(0.0f, 0.0f);
                                                ql9Var2.A = f61;
                                                ql9Var2.f(jw1Var2, canvas3, i15, num3);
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
                                } else if (!ih7Var2.h) {
                                    if (ih7Var2.a == 0) {
                                    }
                                    if (ih7Var2 != null || (ih7Var2.l & dg2Var2.z()) != 0) {
                                        arrayList5.add(dg2Var2);
                                    }
                                    if (ih7Var2 != null) {
                                        int i16 = ih7Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = wx1Var.k9;
                                        if (num == null) {
                                        }
                                        i6 = 1;
                                        jw1Var2 = this;
                                        f17 = f16;
                                        float f582 = f15;
                                        float f592 = f14;
                                        float f602 = f12;
                                        if (num != null) {
                                            if (wx1Var.b9 == null) {
                                            }
                                            if (f11 >= f10) {
                                            }
                                            z5 = z;
                                        }
                                        canvas3 = canvas;
                                        f18 = f17;
                                        z5 = z;
                                    }
                                    arrayList6.add(dg2Var2);
                                    num = wx1Var.k9;
                                    if (num == null) {
                                    }
                                    i6 = 1;
                                    jw1Var2 = this;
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
                                if (ih7Var2 != null || ih7Var2.h) {
                                    arrayList3.add(dg2Var2);
                                }
                                if (ih7Var2 != null || (ih7Var2.a == 0 && ih7Var2.c == 0 && dg2Var2.r2())) {
                                    arrayList2.add(dg2Var2);
                                }
                                if (ih7Var2 != null) {
                                }
                                arrayList5.add(dg2Var2);
                                if (ih7Var2 != null) {
                                }
                                arrayList6.add(dg2Var2);
                                num = wx1Var.k9;
                                if (num == null) {
                                }
                                i6 = 1;
                                jw1Var2 = this;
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
                                dg2Var2 = dg2Var;
                                arrayList6 = arrayList4;
                                f00Var = f00Var2;
                                f6 = 1.0f;
                            }
                        }
                        z = z5;
                        if (dg2Var2 != null) {
                            invalidate();
                        }
                        float left2 = wx1Var.E0.getLeft();
                        float right2 = wx1Var.E0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - f00Var.e()) - wx1Var.Id) - wx1Var.z7(ukc.c)) - cn.M(f7);
                        bu1Var = wx1Var.b2;
                        if (bu1Var == null) {
                        }
                        ju1Var = wx1Var.e0;
                        if (ju1Var != null) {
                            f9 = Math.max(f9, !s02Var.f ? 0.0f : Math.max(0.0f, s02Var.getMeasuredHeight() - (s02Var.c.getTranslationY() + s02Var.e)));
                        }
                        float f502 = f44 + f8;
                        float f512 = measuredHeight42 - f9;
                        if (dg2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + wx1Var.E0.getLeft());
                        f502 = Math.max(f502, view.getY() + wx1Var.E0.getY());
                        right2 = Math.min(right2, view.getX() + wx1Var.E0.getLeft() + view.getMeasuredWidth());
                        f512 = Math.min(f512, view.getY() + wx1Var.E0.getY() + view.getMeasuredHeight());
                        f10 = f512;
                        f11 = f502;
                        float f522 = right2;
                        float max22 = Math.max(left2, wx1Var.u7());
                        if (f11 >= f10) {
                        }
                        ih7Var2 = ih7Var;
                        if (ih7Var2 != null) {
                        }
                        if (ih7Var2 != null) {
                        }
                        arrayList3.add(dg2Var2);
                        if (ih7Var2 != null) {
                        }
                        arrayList2.add(dg2Var2);
                        if (ih7Var2 != null) {
                        }
                        arrayList5.add(dg2Var2);
                        if (ih7Var2 != null) {
                        }
                        arrayList6.add(dg2Var2);
                        num = wx1Var.k9;
                        if (num == null) {
                        }
                        i6 = 1;
                        jw1Var2 = this;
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
                        jw1Var2 = this;
                        lh7Var2 = currentMessagesGroup;
                        i4 = childCount;
                        i5 = i10;
                        f00Var = f00Var2;
                        f18 = f3;
                    }
                    i10 = i5 + 1;
                    f2 = f18;
                    jw1Var3 = jw1Var2;
                    f00Var2 = f00Var;
                    f = f6;
                    y = f44;
                    currentMessagesGroup = lh7Var2;
                    childCount = i4;
                    i2 = i6;
                }
                lh7 lh7Var3 = currentMessagesGroup;
                int i17 = i2;
                f5 = f;
                float f63 = y;
                jw1Var = jw1Var3;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i18 = 0; i18 < size3; i18++) {
                        jw1Var.S(canvas3, f63, (dg2) arrayList3.get(i18), 0);
                    }
                    i3 = 0;
                    arrayList3.clear();
                } else {
                    i3 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i19 = i3; i19 < size4; i19++) {
                        jw1Var.S(canvas3, f63, (dg2) arrayList2.get(i19), i17);
                    }
                    arrayList2.clear();
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i20 = i3; i20 < size5; i20++) {
                        dg2 dg2Var6 = (dg2) arrayList.get(i20);
                        if (dg2Var6.getCurrentPosition() != null || dg2Var6.getTransitionParams().x0) {
                            jw1Var.S(canvas3, f63, dg2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i21 = i3; i21 < size6; i21++) {
                        dg2 dg2Var7 = (dg2) arrayList4.get(i21);
                        if (dg2Var7.getCurrentPosition() != null || dg2Var7.getTransitionParams().x0) {
                            jw1Var.S(canvas3, f63, dg2Var7, 3);
                        }
                    }
                }
                if (wx1Var.k9 != null && lh7Var3 != null) {
                    if (wx1Var.b9 != null) {
                        wx1Var.c9.reset();
                        float measuredWidth5 = jw1Var.getMeasuredWidth() / wx1Var.Z8.getWidth();
                        wx1Var.c9.postScale(measuredWidth5, measuredWidth5);
                        wx1Var.a9.setLocalMatrix(wx1Var.c9);
                        wx1Var.b9.setAlpha((int) (wx1Var.j9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, jw1Var.getMeasuredWidth(), jw1Var.getMeasuredHeight(), wx1Var.b9);
                        canvas3 = canvas;
                    } else {
                        wx1Var.d9.setAlpha((int) (wx1Var.f9 * 255.0f * wx1Var.i9));
                        canvas.drawRect(0.0f, 0.0f, jw1Var.getMeasuredWidth(), jw1Var.getMeasuredHeight(), wx1Var.d9);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i22 = i3; i22 < size7; i22++) {
                        dg2 dg2Var8 = (dg2) arrayList4.get(i22);
                        if (dg2Var8.getCurrentPosition() != null || dg2Var8.getTransitionParams().x0) {
                            jw1Var.S(canvas3, f63, dg2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
                if (wx1Var.k9 == null) {
                    float f64 = wx1Var.i9;
                    if (f64 < f5) {
                        if (wx1Var.b9 != null) {
                            wx1Var.c9.reset();
                            float measuredWidth6 = jw1Var.getMeasuredWidth() / wx1Var.Z8.getWidth();
                            wx1Var.c9.postScale(measuredWidth6, measuredWidth6);
                            wx1Var.a9.setLocalMatrix(wx1Var.c9);
                            wx1Var.b9.setAlpha((int) (wx1Var.j9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, jw1Var.getMeasuredWidth(), jw1Var.getMeasuredHeight(), wx1Var.b9);
                            canvas3 = canvas;
                        } else {
                            wx1Var.d9.setAlpha((int) ((f5 - f64) * wx1Var.f9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, jw1Var.getMeasuredWidth(), jw1Var.getMeasuredHeight(), wx1Var.d9);
                            canvas3 = canvas;
                        }
                    }
                }
            }
            jw1Var = jw1Var3;
            f5 = 1.0f;
            f3 = 0.0f;
            f4 = 20.0f;
            if (wx1Var.k9 == null) {
            }
        } else {
            canvas3 = canvas;
            jw1Var = jw1Var3;
            f3 = 0.0f;
            f4 = 20.0f;
        }
        if (wx1Var.h9 != null || wx1Var.ua.a.size() > 0) {
            bu1 bu1Var4 = wx1Var.b2;
            if (bu1Var4 == null || bu1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, wx1Var.C1, SystemClock.uptimeMillis());
            }
            au1 au1Var = wx1Var.q3;
            if (au1Var != null && au1Var.getTag() != null) {
                super.drawChild(canvas3, wx1Var.q3, SystemClock.uptimeMillis());
            }
            zt1 zt1Var = wx1Var.r3;
            if (zt1Var != null && zt1Var.getTag() != null) {
                super.drawChild(canvas3, wx1Var.r3, SystemClock.uptimeMillis());
            }
            ns4 ns4Var = wx1Var.R9;
            if (ns4Var != null) {
                super.drawChild(canvas3, ns4Var, SystemClock.uptimeMillis());
            }
            di9 di9Var = wx1Var.Fa;
            if (di9Var != null) {
                super.drawChild(canvas3, di9Var, SystemClock.uptimeMillis());
            }
            ss5 ss5Var3 = wx1Var.x2;
            if (ss5Var3 != null) {
                super.drawChild(canvas3, ss5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = wx1Var.R3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, wx1Var.R3, SystemClock.uptimeMillis());
            }
            gv1 gv1Var = wx1Var.S3;
            if (gv1Var != null && gv1Var.getVisibility() == 0) {
                super.drawChild(canvas3, wx1Var.S3, SystemClock.uptimeMillis());
            }
            ss5 ss5Var4 = wx1Var.Q1;
            if (ss5Var4 != null && ss5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, wx1Var.Q1, SystemClock.uptimeMillis());
            }
            tv1 tv1Var = wx1Var.U1;
            if (tv1Var != null && tv1Var.getVisibility() == 0) {
                super.drawChild(canvas3, wx1Var.U1, SystemClock.uptimeMillis());
            }
            ss5 ss5Var5 = wx1Var.S1;
            if (ss5Var5 != null && ss5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, wx1Var.S1, SystemClock.uptimeMillis());
            }
            ju1 ju1Var2 = wx1Var.e0;
            if (ju1Var2 != null && ju1Var2.P != null) {
                canvas3.save();
                canvas3.translate(wx1Var.e0.P.getX() + wx1Var.e0.getX(), wx1Var.e0.P.getY() + wx1Var.e0.getY());
                wx1Var.e0.P.draw(canvas3);
                canvas3.restore();
            }
        }
        if (wx1Var.Xa > 0 && jw1Var.f < cn.M(f4)) {
            int themedColor = wx1Var.getThemedColor(d7c.X5);
            Paint paint = jw1Var.h0;
            if (paint == null) {
                paint = new Paint();
                jw1Var.h0 = paint;
            }
            if (jw1Var.i0 != themedColor) {
                jw1Var.i0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, jw1Var.getMeasuredHeight() - wx1Var.Xa, jw1Var.getMeasuredWidth(), jw1Var.getMeasuredHeight(), jw1Var.h0);
            canvas3 = canvas6;
        }
        lh2 lh2Var = wx1Var.xa;
        if (lh2Var != null && lh2Var.d()) {
            int inputBubbleTop = (int) wx1Var.Y.getInputBubbleTop();
            int inputBubbleBottom = (int) wx1Var.Y.getInputBubbleBottom();
            wx1 wx1Var2 = wx1Var.Ba;
            int i23 = inputBubbleTop - ((int) ((wx1Var2 == null ? f3 : wx1Var2.wa) * wx1Var.Ca));
            lh2 lh2Var2 = wx1Var.xa;
            jw1Var.getMeasuredWidth();
            lh2Var2.b(canvas3, i23, inputBubbleBottom);
        }
        if (wx1Var.Ba != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, jw1Var.getMeasuredWidth(), jw1Var.getMeasuredHeight(), (int) (wx1Var.Ca * 255.0f), 31);
            canvas3 = canvas;
            wx1Var.Ba.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        wx1Var.fb.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (wx1Var.Sa) {
            canvas3.save();
            aVar = ((e) wx1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) wx1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) wx1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) wx1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (wx1Var.Ta * 255.0f), 31);
            aVar5 = ((e) wx1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        wx1 wx1Var = this.s0;
        if (wx1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            wx1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        fv1 fv1Var;
        wx1 wx1Var = this.s0;
        w22 w22Var = wx1Var.g4;
        if (w22Var != null) {
            w22Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (fv1Var = wx1Var.nb) == null || !fv1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        fv1Var.a(true);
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
        ru1 ru1Var;
        dx5 dx5Var;
        dx5 dx5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        wx1 wx1Var = this.s0;
        w22 w22Var = wx1Var.g4;
        if (w22Var != null) {
            w22Var.f();
        }
        if (cn.E || wx1Var.isInBubbleMode()) {
            n94 emojiView = wx1Var.e0.getEmojiView();
            ju1 ju1Var = wx1Var.e0;
            y = emojiView != null ? ju1Var.getEmojiView().getY() : ju1Var.getY();
        } else {
            y = wx1Var.e0.getY();
        }
        View view = wx1Var.h9;
        if (view != null) {
            aVar = ((e) wx1Var).actionBar;
        }
        ju1 ju1Var2 = wx1Var.e0;
        if (ju1Var2 == null || !ju1Var2.r4 || motionEvent.getY() >= y) {
            wx1Var.O9 = motionEvent.getY();
            q5c m = wx1Var.C9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!wx1Var.C9.w() || !wx1Var.C9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                eu1 eu1Var = wx1Var.J1;
                if (eu1Var != null) {
                    if (wx1Var.N3 != null) {
                        z = eu1Var.B(motionEvent);
                        if (wx1Var.J1.L) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !wx1Var.C9.w() || (motionEvent.getY() >= wx1Var.E0.getTop() && motionEvent.getY() <= wx1Var.E0.getBottom())) {
                            ru1Var = wx1Var.eb;
                            if (!ru1Var.n) {
                                return ru1Var.h(motionEvent);
                            }
                            tq4 tq4Var = tq4.f;
                            if (tq4Var == null || !tq4Var.a) {
                                if (wx1Var.isInPreviewMode() && wx1Var.ra) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (wx1Var.C1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                ma7 ma7Var = wx1Var.C1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (ma7Var != null) {
                                                    ((ay1) ma7Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = cn.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], cn.M(56.0f) + i4, cn.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        ot1 ot1Var = wx1Var.t1;
                                        if (ot1Var != null) {
                                            ot1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = cn.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], wx1Var.t1.getMeasuredWidth() + i5, wx1Var.t1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.m0 = motionEvent.getX();
                                                    this.n0 = motionEvent.getY();
                                                    this.o0 = SystemClock.elapsedRealtime();
                                                    this.p0 = z3;
                                                    ot1 ot1Var2 = wx1Var.t1;
                                                    if (ot1Var2 != null) {
                                                        ot1Var2.l0.c(z3);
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
                                        ot1 ot1Var3 = wx1Var.t1;
                                        if (ot1Var3 != null) {
                                            ot1Var3.l0.c(false);
                                        }
                                        if (this.p0 || (hgf.a(this.m0, this.n0, motionEvent.getX(), motionEvent.getY()) < cn.M(6.0f) && SystemClock.elapsedRealtime() - this.o0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.p0) {
                                                dx5Var2 = ((e) wx1Var).parentLayout;
                                                wx1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) dx5Var2).S(ProfileActivity.m3(wx1Var.p6));
                                            } else {
                                                dx5Var = ((e) wx1Var).parentLayout;
                                                ((ActionBarLayout) dx5Var).p();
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
                                ne0 ne0Var = (ne0) tq4.q().d;
                                if (ne0Var != null) {
                                    ne0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (wx1Var.C9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = eu1Var.e;
                        if (eu1Var.L) {
                            eu1Var.M = true;
                            eu1Var.L = false;
                            eu1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                eu1Var.F(view2, eu1Var.H ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            eu1Var.d = 0;
                            eu1Var.c = 1.0f;
                            e4d e4dVar = eu1Var.Q;
                            if (e4dVar != null) {
                                e4dVar.g(1.0f, 0, eu1Var.b);
                            }
                            eu1Var.x(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                ru1Var = wx1Var.eb;
                if (!ru1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wx1 wx1Var = this.s0;
        zjc zjcVar = wx1Var.r0;
        float progress = (view == zjcVar || (view != null && (view == this.P || view == this.Q)) || view == wx1Var.d0 || (view instanceof e4b) || zjcVar == null) ? 0.0f : zjcVar.getProgress() * wx1Var.r0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public wx1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(d7c.oa);
        ColorDrawable colorDrawable = this.q0;
        if (colorDrawable != null && this.r0 == themedColor) {
            return colorDrawable;
        }
        ColorDrawable colorDrawable2 = new ColorDrawable(themedColor);
        this.q0 = colorDrawable2;
        this.r0 = themedColor;
        return colorDrawable2;
    }

    @Override // j5b
    public int getKeyboardHeight() {
        if (this.s0.xb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // j5b
    public Drawable getNewDrawable() {
        if (xwa.B0) {
            return getCompactBackground();
        }
        Drawable m = this.s0.Ma.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // j5b
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.s0.Ma.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        dx5 dx5Var;
        dx5 dx5Var2;
        dx5 dx5Var3;
        tt1 tt1Var;
        super.onAttachedToWindow();
        wx1 wx1Var = this.s0;
        if (wx1Var.xb) {
            this.L.b = wx1Var.q1;
        } else {
            dx5Var = ((e) wx1Var).parentLayout;
            if (dx5Var != null) {
                dx5Var2 = ((e) wx1Var).parentLayout;
                if (((ActionBarLayout) dx5Var2).b) {
                    kb kbVar = this.L;
                    dx5Var3 = ((e) wx1Var).parentLayout;
                    kbVar.b = (FrameLayout) dx5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.L.c();
        wx1Var.e0.setAdjustPanLayoutHelper(this.L);
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && ((qh7Var.s4() || qh7.X4(qh7Var.k)) && qh7Var.T == 0 && qh7.E0(qh7Var.k) == wx1Var.p6)) {
            MediaController.x().o0(wx1Var.k6(false), wx1Var.R8, wx1Var.P8, true);
        }
        lh2 lh2Var = wx1Var.xa;
        if (lh2Var != null) {
            lh2Var.J.H();
            rn rnVar = lh2Var.p0;
            if (rnVar != null && (tt1Var = lh2Var.e0) != null) {
                rnVar.b(tt1Var);
            }
            v28.f(lh2Var.i0).b(lh2Var, 2);
        }
        wx1Var.fb.i();
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        tt1 tt1Var;
        super.onDetachedFromWindow();
        this.L.d();
        wx1 wx1Var = this.s0;
        lh2 lh2Var = wx1Var.xa;
        if (lh2Var != null) {
            v28.f(lh2Var.i0).n(lh2Var, 2);
            lh2Var.J.J();
            rn rnVar = lh2Var.p0;
            if (rnVar != null && (tt1Var = lh2Var.e0) != null) {
                rnVar.o(tt1Var);
            }
            lh2Var.U = 0.0f;
            lh2Var.T = 0L;
            wx1Var.xa = null;
        }
        wx1Var.fb.j();
        cn.g3(new wd((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wx1 wx1Var;
        cb1 cb1Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (cb1Var = (wx1Var = this.s0).R2) == null || !cb1Var.a() || wx1Var.R2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Vd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        wx1 wx1Var = this.s0;
        f00 f00Var = wx1Var.w;
        int i12 = (measuredWidth - wx1Var.Ub) - wx1Var.Vb;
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
                int i15 = i14 & v28.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    h = k09.h(i12, measuredWidth2, 2, wx1Var.Ub) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = wx1Var.Ub + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) wx1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) wx1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) wx1Var).actionBar;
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
                            if (childAt != wx1Var.ua && childAt != wx1Var.Fa && childAt != wx1Var.Y && !(childAt instanceof ts5) && childAt != wx1Var.r0) {
                                if (childAt instanceof q5c) {
                                    i10 = wx1Var.ib;
                                } else if (childAt == wx1Var.j1) {
                                    aVar3 = ((e) wx1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) wx1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (wx1Var.e0.a1(childAt)) {
                                    if (!cn.E) {
                                        z2 = ((e) wx1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = wx1Var.e0.getBottom();
                                        }
                                    }
                                    i9 = wx1Var.e0.getTop() - childAt.getMeasuredHeight();
                                    M = cn.M(1.0f);
                                    i9 += M;
                                } else {
                                    ju1 ju1Var = wx1Var.e0;
                                    if (ju1Var != null && (childAt == ju1Var.G2 || childAt == ju1Var.F2)) {
                                        i9 = k09.C(7.0f, f00Var.e(), i9);
                                        i6 -= cn.M(3.0f);
                                    } else if (childAt == wx1Var.P2) {
                                        i9 = k09.C(7.0f, f00Var.e(), i9);
                                    } else if (ju1Var != null && childAt == ju1Var.i1) {
                                        i9 = k09.C(9.0f, f00Var.e(), i9);
                                    } else if (childAt == wx1Var.E0 || childAt == wx1Var.C0 || childAt == wx1Var.q3 || childAt == wx1Var.r3 || childAt == wx1Var.s3) {
                                        i10 = wx1Var.ib;
                                    } else if (childAt != wx1Var.V) {
                                        aVar = ((e) wx1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (wx1Var.isInPreviewMode()) {
                                                M = cn.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == wx1Var.P8) {
                                            aVar2 = ((e) wx1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != wx1Var.u3 && childAt != wx1Var.v3 && childAt != wx1Var.B0) {
                                            if (childAt instanceof si7) {
                                                i9 = cn.m;
                                            } else if (childAt != wx1Var.Z) {
                                                if (childAt != wx1Var.g4) {
                                                }
                                            }
                                        }
                                    } else if (ju1Var.g1()) {
                                        i9 -= cn.M(48.0f);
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
                    h = (measuredWidth - wx1Var.Vb) - measuredWidth2;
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
        wx1Var.T7();
        wx1Var.V7();
        wx1Var.Kd(false, false);
        K();
        wx1Var.L5();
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
        u51 u51Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ot1 ot1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        r6 r6Var;
        a aVar8;
        t7 t7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        wx1 wx1Var = this.s0;
        f00 f00Var = wx1Var.w;
        int i7 = (size - wx1Var.Ub) - wx1Var.Vb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        ab5 ab5Var = wx1Var.R.a;
        if (ab5Var instanceof eb5) {
            eb5 eb5Var = (eb5) ab5Var;
            eb5Var.h = i7;
            eb5Var.n = size2;
        }
        int i8 = 0;
        if (this.c0 != i7) {
            wx1Var.X4 = false;
            this.c0 = makeMeasureSpec;
            z4 = ((e) wx1Var).inPreviewMode;
            if (z4 || (user = wx1Var.f) == null || !user.self) {
                wx1Var.sa = false;
            } else {
                q4b titleTextView = wx1Var.t1.getTitleTextView();
                if (i7 - cn.M(152.0f) > cn.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !wx1Var.ta;
                    wx1Var.sa = z5;
                    if (!z5 || wx1Var.ta || lvc.x(wx1Var.f)) {
                        ot1Var = wx1Var.t1;
                        if (ot1Var != null && ot1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) wx1Var.t1.getLayoutParams()).rightMargin = cn.M(wx1Var.k4 != 3 && ((t7Var = wx1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        ot1 ot1Var2 = wx1Var.t1;
                        if (ot1Var2 != null && ot1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) wx1Var.t1.getLayoutParams()).rightMargin = cn.M(52.0f);
                        }
                    }
                    if (wx1Var.sa) {
                        t7 t7Var4 = wx1Var.n0;
                        if (t7Var4 != null) {
                            t7Var4.S(40);
                        }
                        t7 t7Var5 = wx1Var.t0;
                        if (t7Var5 != null) {
                            t7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) wx1Var).actionBar;
                        if (!aVar8.r0 && (t7Var3 = wx1Var.t0) != null) {
                            t7Var3.setVisibility(0);
                        }
                        t7 t7Var6 = wx1Var.n0;
                        if (t7Var6 != null) {
                            t7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) wx1Var).actionBar;
                    if (!aVar7.r0 && (r6Var = wx1Var.u0) != null) {
                        r6Var.e((wx1Var.ta || wx1Var.sa) ? 8 : 0);
                    }
                    t7Var2 = wx1Var.n0;
                    if (t7Var2 != null) {
                        TLRPC.UserFull userFull = wx1Var.y8;
                        if (wx1Var.ta) {
                            t7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            t7Var2.S(32);
                        }
                    }
                    wx1Var.X4 = false;
                } else {
                    wx1Var.sa = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            ot1Var = wx1Var.t1;
            if (ot1Var != null) {
                ((ViewGroup.MarginLayoutParams) wx1Var.t1.getLayoutParams()).rightMargin = cn.M(wx1Var.k4 != 3 && ((t7Var = wx1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (wx1Var.sa) {
            }
            aVar7 = ((e) wx1Var).actionBar;
            if (!aVar7.r0) {
                r6Var.e((wx1Var.ta || wx1Var.sa) ? 8 : 0);
            }
            t7Var2 = wx1Var.n0;
            if (t7Var2 != null) {
            }
            wx1Var.X4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) wx1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) wx1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) wx1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + wx1Var.Wa >= cn.M(20.0f);
        if (this.b0 != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (wx1Var.Xa > 0 && keyboardHeight <= cn.M(20.0f)) {
            i3 = wx1Var.Xa;
            wx1Var.Wa = i3;
        } else if (keyboardHeight <= cn.M(20.0f)) {
            i3 = wx1Var.e0.Z0() ? wx1Var.e0.getEmojiPadding() : 0;
            wx1Var.Wa = i3;
        } else {
            wx1Var.Wa = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + wx1Var.Wa >= cn.M(20.0f);
        if (MediaController.x().y0 != null && MediaController.x().y0.s4() && z6 != z7) {
            for (int i9 = 0; i9 < wx1Var.E0.getChildCount(); i9++) {
                View childAt = wx1Var.E0.getChildAt(i9);
                if (childAt instanceof dg2) {
                    qh7 messageObject = ((dg2) childAt).getMessageObject();
                    if (messageObject.s4() && MediaController.x().H(messageObject)) {
                        wx1Var.E0.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0) {
                            wx1Var.G0.h1(U, (int) (((((wx1Var.E0.getMeasuredHeight() - wx1Var.X9) - wx1Var.jb) + ((this.f + wx1Var.Wa) - r1)) - (z7 ? cn.u : cn.f3(wx1Var.m8(), xwa.B0))) / 2.0f), false);
                            wx1Var.H0.g(U);
                            this.L.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(wx1Var.e0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) wx1Var).inPreviewMode;
                            if (!z || wx1Var.xb) {
                                this.a0 = 0;
                            } else {
                                this.a0 = wx1Var.e0.getMeasuredHeight();
                            }
                            wx1Var.ib = 0;
                            wx1Var.jb = 0;
                            if (xwa.f() && !wx1Var.xb && wx1Var.L != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = wx1Var.M;
                                wx1Var.ib = i11;
                                wx1Var.jb = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != wx1Var.e0) {
                                    aVar4 = ((e) wx1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == wx1Var.E0 || childAt2 == wx1Var.C0 || (childAt2 instanceof q5c)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(10.0f), wx1Var.ib + size2 + wx1Var.jb), TLObject.FLAG_30));
                                        } else if (childAt2 == wx1Var.V) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = cn.M(10.0f);
                                            int i13 = i10 - this.a0;
                                            z3 = ((e) wx1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, cn.M((wx1Var.e0.g1() ? 48 : i8) + 2) + (i13 - (z3 ? cn.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == wx1Var.u3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            wx1Var.u3.setInternalPadding(cn.M(12.0f) + f00Var.e() + ((int) wx1Var.Jd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == wx1Var.v3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - f00Var.e()) - ((int) wx1Var.Jd)) - cn.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == wx1Var.j1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (wx1Var.e0.a1(childAt2)) {
                                            l12 l12Var = wx1Var.e0.z2;
                                            if (childAt2 == l12Var && l12Var != null) {
                                                i12 = l12Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) wx1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.a0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, cn.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (cn.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.a0) + measuredHeight) - cn.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, cn.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            bu1 bu1Var = wx1Var.b2;
                                            if (childAt2 == bu1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bu1Var.getLayoutParams();
                                                ne7 adapter = wx1Var.b2.getAdapter();
                                                if (adapter.A0 == null || adapter.l0) {
                                                    wx1Var.b2.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    wx1Var.b2.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == wx1Var.C9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + wx1Var.ib;
                                                if (keyboardHeight <= cn.M(20.0f) || getLayoutParams().height >= 0 || wx1Var.xb) {
                                                    kw1 kw1Var = wx1Var.C9;
                                                    kw1Var.d0 = 0;
                                                    kw1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    kw1 kw1Var2 = wx1Var.C9;
                                                    kw1Var2.d0 = keyboardHeight;
                                                    kw1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof si7) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - cn.m) - cn.n, TLObject.FLAG_30));
                                            } else if (childAt2 == wx1Var.k2) {
                                                aVar5 = ((e) wx1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) wx1Var).actionBar;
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
                            if (wx1Var.W4) {
                                wx1Var.X4 = true;
                                wx1Var.T7();
                                wx1Var.V7();
                                wx1Var.W4 = false;
                                tt1 tt1Var = wx1Var.E0;
                                tt1Var.measure(View.MeasureSpec.makeMeasureSpec(tt1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(wx1Var.E0.getMeasuredHeight(), TLObject.FLAG_30));
                                wx1Var.X4 = false;
                            }
                            i5 = wx1Var.R4;
                            if (i5 != -1) {
                                cn.g3(new cf((Object) this, i5, (byte) 21));
                                wx1Var.R4 = -1;
                            }
                            u51Var = u51.x;
                            if (u51Var != null && wx1Var.md != null) {
                                u51Var.l();
                            }
                            wx1Var.k5();
                            this.b0 = size2;
                        }
                    }
                }
            }
        }
        e02 e02Var = wx1Var.e0.P4;
        cn.r(e02Var);
        e02Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(wx1Var.e0, makeMeasureSpec, 0, i2, 0);
        z = ((e) wx1Var).inPreviewMode;
        if (z) {
        }
        this.a0 = 0;
        wx1Var.ib = 0;
        wx1Var.jb = 0;
        if (xwa.f()) {
            int i112 = wx1Var.M;
            wx1Var.ib = i112;
            wx1Var.jb = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (wx1Var.W4) {
        }
        i5 = wx1Var.R4;
        if (i5 != -1) {
        }
        u51Var = u51.x;
        if (u51Var != null) {
            u51Var.l();
        }
        wx1Var.k5();
        this.b0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        wx1 wx1Var = this.s0;
        un0.d(wx1Var.X8, wx1Var.fragmentView);
        wx1Var.Y8.d();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.s0.X4) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        wx1 wx1Var = this.s0;
        wx1Var.aa = i2;
        wx1Var.T7();
        wx1Var.V7();
    }
}
