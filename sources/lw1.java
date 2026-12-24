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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lw1 extends i6b {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final jw1 j0;
    public final jw1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final /* synthetic */ yx1 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [jw1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [jw1] */
    public lw1(yx1 yx1Var, Context context, hx5 hx5Var) {
        super(context, hx5Var);
        this.s0 = yx1Var;
        final byte b = 0;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new jv5(this) { // from class: jw1
            public final /* synthetic */ lw1 b;

            {
                this.b = this;
            }

            @Override // jv5
            public final void a(zyb zybVar, RectF rectF) {
                byte b2 = b;
                zybVar.b = true;
            }

            @Override // jv5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        yx1 yx1Var2 = this.b.s0;
                        if (yx1Var2.E0.f1() && yx1Var2.E0.getOverScrollMode() != 2) {
                            yx1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            yx1Var2.E0.H1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = yx1Var2.E0.getChildCount();
                                vt1 vt1Var = yx1Var2.E0;
                                if (i >= childCount) {
                                    vt1Var.I1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = vt1Var.getChildAt(i);
                                    if (!yx1Var2.eb(childAt, rectF)) {
                                        if (childAt instanceof eg2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            eg2 eg2Var = (eg2) childAt;
                                            if (eg2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, eg2Var.c0);
                                                eg2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            yx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (eg2Var.s2()) {
                                                canvas.save();
                                                canvas.translate(eg2Var.getX(), eg2Var.getY());
                                                eg2Var.j1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof fo1;
                                            vt1 vt1Var2 = yx1Var2.E0;
                                            if (z) {
                                                vt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((fo1) childAt).I(canvas);
                                                canvas.restore();
                                            } else {
                                                vt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        lw1 lw1Var = this.b;
                        yx1 yx1Var3 = lw1Var.s0;
                        RectF rectF2 = lw1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, lw1Var.getWidth(), lw1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = yx1Var3.Od.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, l8c.k0(l8c.q1(f * 0.85f, yx1Var3.getThemedColor(l8c.X5))));
                            }
                            vn0.b(lw1Var.j0, canvas, rectF, yx1Var3.E0, lw1Var, i2);
                            ew ewVar = yx1Var3.e4;
                            if (ewVar != null) {
                                vn0.b(ewVar, canvas, rectF, ewVar, lw1Var, i3);
                            }
                            gu1 gu1Var = yx1Var3.J1;
                            if (gu1Var != null && gu1Var.getVisibility() == 0) {
                                int childCount2 = yx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = yx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof hy1) && childAt2.getVisibility() == 0) {
                                        lw1 lw1Var2 = ((hy1) childAt2).a.q1;
                                        vn0.a(lw1Var2.k0, canvas, rectF, lw1Var2, lw1Var);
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
        this.k0 = new jv5(this) { // from class: jw1
            public final /* synthetic */ lw1 b;

            {
                this.b = this;
            }

            @Override // jv5
            public final void a(zyb zybVar, RectF rectF) {
                byte b22 = b2;
                zybVar.b = true;
            }

            @Override // jv5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        yx1 yx1Var2 = this.b.s0;
                        if (yx1Var2.E0.f1() && yx1Var2.E0.getOverScrollMode() != 2) {
                            yx1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            yx1Var2.E0.H1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = yx1Var2.E0.getChildCount();
                                vt1 vt1Var = yx1Var2.E0;
                                if (i >= childCount) {
                                    vt1Var.I1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = vt1Var.getChildAt(i);
                                    if (!yx1Var2.eb(childAt, rectF)) {
                                        if (childAt instanceof eg2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            eg2 eg2Var = (eg2) childAt;
                                            if (eg2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, eg2Var.c0);
                                                eg2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            yx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (eg2Var.s2()) {
                                                canvas.save();
                                                canvas.translate(eg2Var.getX(), eg2Var.getY());
                                                eg2Var.j1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof fo1;
                                            vt1 vt1Var2 = yx1Var2.E0;
                                            if (z) {
                                                vt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((fo1) childAt).I(canvas);
                                                canvas.restore();
                                            } else {
                                                vt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        lw1 lw1Var = this.b;
                        yx1 yx1Var3 = lw1Var.s0;
                        RectF rectF2 = lw1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, lw1Var.getWidth(), lw1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = yx1Var3.Od.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, l8c.k0(l8c.q1(f * 0.85f, yx1Var3.getThemedColor(l8c.X5))));
                            }
                            vn0.b(lw1Var.j0, canvas, rectF, yx1Var3.E0, lw1Var, i2);
                            ew ewVar = yx1Var3.e4;
                            if (ewVar != null) {
                                vn0.b(ewVar, canvas, rectF, ewVar, lw1Var, i3);
                            }
                            gu1 gu1Var = yx1Var3.J1;
                            if (gu1Var != null && gu1Var.getVisibility() == 0) {
                                int childCount2 = yx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = yx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof hy1) && childAt2.getVisibility() == 0) {
                                        lw1 lw1Var2 = ((hy1) childAt2).a.q1;
                                        vn0.a(lw1Var2.k0, canvas, rectF, lw1Var2, lw1Var);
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
        this.L = new kw1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        yx1 yx1Var = this.s0;
        yx1Var.q1.setTranslationY(f);
        aVar = ((e) yx1Var).actionBar;
        aVar.setTranslationY(0.0f);
        dv1 dv1Var = yx1Var.ec;
        if (dv1Var != null) {
            dv1Var.setTranslationY(yx1Var.H1 != null ? r2.getCurrentHeight() : 0);
        }
        ws5 ws5Var = yx1Var.P1;
        if (ws5Var != null) {
            ws5Var.setTranslationY(0.0f);
        }
        ws5 ws5Var2 = yx1Var.O1;
        if (ws5Var2 != null) {
            ws5Var2.setTranslationY(0.0f);
        }
        yx1Var.j1.setTranslationY(0.0f);
        yx1Var.V.setTranslationY(0.0f);
        yx1Var.ba = 0.0f;
        yx1Var.q1.setBackgroundTranslation(0);
        s sVar = yx1Var.u3;
        if (sVar != null) {
            sVar.A0 = 0.0f;
            sVar.c0();
        }
        eb1 eb1Var = yx1Var.R2;
        if (eb1Var != null) {
            xn0 xn0Var = (xn0) eb1Var.b;
            xn0Var.u = 0.0f;
            xn0Var.d.invalidate();
        }
        yx1Var.setFragmentPanTranslationOffset(0);
        yx1Var.T7();
    }

    @Override // i6b
    public final boolean H() {
        return false;
    }

    @Override // i6b
    public final boolean I() {
        return false;
    }

    @Override // i6b
    public final int J() {
        f71 f71Var = this.s0.c2;
        if (f71Var == null || !f71Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // i6b
    public final void M(Drawable drawable) {
        yx1 yx1Var = this.s0;
        zid zidVar = yx1Var.c0;
        cb5 c = zidVar.c(drawable);
        float B = cn.B(zidVar.b(c));
        float B2 = cn.B(zidVar.a(c));
        yx1Var.Mc = B <= 0.721f;
        yx1Var.Nc = B2 <= 0.9f;
        yx1Var.R.a = c;
        lb5 lb5Var = yx1Var.N;
        if (lb5Var != null) {
            Iterator it = lb5Var.w.iterator();
            while (it.hasNext()) {
                go0 go0Var = ((io0) it.next()).k0;
                if (go0Var != null) {
                    go0Var.h = true;
                }
            }
        }
        lb5 lb5Var2 = yx1Var.O;
        if (lb5Var2 != null) {
            Iterator it2 = lb5Var2.w.iterator();
            while (it2.hasNext()) {
                go0 go0Var2 = ((io0) it2.next()).k0;
                if (go0Var2 != null) {
                    go0Var2.h = true;
                }
            }
        }
        p22 p22Var = yx1Var.d0;
        if (p22Var != null) {
            p22Var.setOverlayColor(yxa.B0 ? yx1Var.getThemedColor(l8c.pa) : 0);
            yx1Var.d0.invalidate();
        }
        ee2 ee2Var = yx1Var.Y;
        if (ee2Var != null) {
            ee2Var.invalidate();
        }
        yx1Var.q1.invalidate();
        Iterator it3 = yx1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        yx1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, eg2 eg2Var, int i) {
        int save = canvas.save();
        yx1 yx1Var = this.s0;
        float x = eg2Var.getX() + yx1Var.E0.getLeft();
        float y = eg2Var.getY() + yx1Var.E0.getY() + eg2Var.getPaddingTop();
        float alpha = eg2Var.a() ? eg2Var.getAlpha() : 1.0f;
        canvas.clipRect(yx1Var.E0.getLeft(), f, yx1Var.E0.getRight(), ((((yx1Var.E0.getY() + yx1Var.E0.getMeasuredHeight()) - yx1Var.jb) - yx1Var.w.e()) - yx1Var.Id) - cn.M(9.0f));
        canvas.translate(x, y);
        eg2Var.setInvalidatesParent(true);
        if (i == 0) {
            eg2Var.B1(alpha, canvas, true);
        } else if (i == 1) {
            eg2Var.i1(canvas, alpha);
        } else if (i == 2) {
            eg2Var.R0(alpha, canvas, eg2Var.getCurrentPosition() != null && (eg2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = eg2Var.getCurrentPosition() != null && (eg2Var.getCurrentPosition().l & 1) == 0;
            eg2Var.W0(canvas, alpha);
            if (!z) {
                eg2Var.r1(canvas, alpha, null);
            }
        } else if (i == 4 && ((eg2Var.getCurrentPosition() == null || (eg2Var.getCurrentPosition().l & 1) != 0) && yx1Var.k9 != null)) {
            float f2 = (yx1Var.f9 * yx1Var.i9) / 0.2f;
            canvas.save();
            eg2Var.w1(canvas, yx1Var.k9, f2, yx1Var.g9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            eg2Var.x1(this, canvas, yx1Var.l9, yx1Var.k9, f2);
            canvas.restore();
        }
        eg2Var.setInvalidatesParent(false);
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
        eb1 eb1Var;
        a aVar;
        fi7 fi7Var;
        boolean z;
        boolean z2;
        ou1 ou1Var;
        fi7 fi7Var2;
        s sVar;
        a aVar2;
        a aVar3;
        yx1 yx1Var = this.s0;
        boolean z3 = false;
        if ((yx1Var.h9 == null && yx1Var.ua.a.size() <= 0) || (view != yx1Var.C1 && view != yx1Var.q3 && view != yx1Var.r3 && view != yx1Var.R9 && view != yx1Var.Fa && view != yx1Var.x2 && view != null && view != yx1Var.R3 && view != yx1Var.S3)) {
            if ((view != yx1Var.R3 || !PhotoViewer.r0().W0()) && (!yx1Var.Aa || view != yx1Var.E0)) {
                if (yx1Var.Sa) {
                    aVar3 = ((e) yx1Var).actionBar;
                }
                if (view != yx1Var.u3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (eb1Var = yx1Var.R2) != null && eb1Var.a() && yx1Var.R2.getTag() != null) {
                            aVar = ((e) yx1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        fi7Var = MediaController.x().y0;
                        if (fi7Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == yx1Var.P8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) yx1Var).actionBar;
                    } else {
                        if (view != yx1Var.E0) {
                            if (view != yx1Var.Y) {
                            }
                        }
                        fi7Var = MediaController.x().y0;
                        if (fi7Var == null && fi7Var.T == 0) {
                            z = fi7Var.s4();
                            if (z || fi7.X4(fi7Var.k)) {
                                z2 = true;
                                if (view == yx1Var.P8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-yx1Var.va) - (yx1Var.Ca != 0.0f ? (yx1Var.E0.getMeasuredHeight() - yx1Var.va) * yx1Var.Ca : 0.0f));
                                    if (fi7Var != null && fi7Var.D == 5) {
                                        if (l8c.e3 != null && yx1Var.R8.d) {
                                            int f3 = cn.f3(yx1Var.l8(), yxa.B0);
                                            int x = ((int) view.getX()) - cn.M(3.0f);
                                            int y = ((int) view.getY()) - cn.M(2.0f);
                                            canvas.save();
                                            canvas.scale(yx1Var.P8.getScaleX(), yx1Var.P8.getScaleY(), view.getX(), view.getY());
                                            l8c.e3.setAlpha(j38.d4);
                                            TLRPC.Document I0 = fi7Var.I0();
                                            n7a V1 = I0 != null ? fi7Var.V1(m7a.a(I0.id)) : null;
                                            if (V1 != null) {
                                                p6a p6aVar = yx1Var.S8;
                                                if (p6aVar == null) {
                                                    p6aVar = new p6a();
                                                    yx1Var.S8 = p6aVar;
                                                }
                                                p6aVar.f(V1, Math.max(0L, MediaController.x().A(fi7Var)));
                                                l8c.e3.a(canvas, yx1Var.S8.d(view.getX(), view.getY(), f3, cn.M(1.0f)));
                                            } else {
                                                l8c.e3.setBounds(x, y, cn.M(6.0f) + x + f3, cn.M(6.0f) + f3 + y);
                                                l8c.e3.draw(canvas);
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
                                if (view == yx1Var.Y && (sVar = yx1Var.u3) != null && sVar.getVisibility() == 0) {
                                    super.drawChild(canvas, yx1Var.u3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == yx1Var.E0 && fi7Var.D != 5 && (ou1Var = yx1Var.P8) != null && ou1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-yx1Var.va) - (yx1Var.Ca != 0.0f ? (yx1Var.E0.getMeasuredHeight() - yx1Var.va) * yx1Var.Ca : 0.0f)) + yx1Var.wa);
                                    super.drawChild(canvas, yx1Var.P8, j);
                                    if (yx1Var.Q8 != null) {
                                        canvas.save();
                                        canvas.translate(yx1Var.Q8.getX(), yx1Var.E0.getY() + yx1Var.Q8.getTop());
                                        eg2 eg2Var = yx1Var.Q8;
                                        if (z) {
                                            eg2Var.u1(canvas);
                                            invalidate();
                                            yx1Var.Q8.invalidate();
                                        } else {
                                            eg2Var.k1(canvas);
                                            eg2 eg2Var2 = yx1Var.Q8;
                                            if (!eg2Var2.ba && ((fi7Var2 = eg2Var2.W5) == null || fi7Var2.D != 27)) {
                                                eg2Var2.B1(eg2Var2.getAlpha(), canvas, true);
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
                        if (view == yx1Var.P8) {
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
        yx1 yx1Var = this.s0;
        return view == yx1Var.R2 || view == yx1Var.J1 || view == yx1Var.R9 || view == yx1Var.d0 || view == yx1Var.d4 || view == yx1Var.r0 || (view instanceof e5b);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        yx1 yx1Var = this.s0;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var == null || view != lu1Var.q0) {
            super.addView(view, i, layoutParams);
        } else {
            p22 p22Var = yx1Var.d0;
            int indexOfChild = p22Var != null ? indexOfChild(p22Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        lu1 lu1Var2 = yx1Var.e0;
        if (lu1Var2 != null && view == lu1Var2.q0) {
            zr0 zr0Var = (zr0) view;
            zr0Var.setBackgroundDrawable(yx1Var.P.c(zr0Var.c, yx1Var.I, false));
        }
        lu1 lu1Var3 = yx1Var.e0;
        if (lu1Var3 == null || view != (lVar = lu1Var3.G2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(yx1Var.P);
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
        lw1 lw1Var;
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
        fo1 fo1Var;
        ai7 ai7Var;
        eg2 eg2Var;
        xh7 xh7Var;
        ai7 ai7Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        eg2 eg2Var2;
        ArrayList arrayList6;
        f00 f00Var;
        float f6;
        float f7;
        boolean z;
        du1 du1Var;
        float f8;
        float f9;
        lu1 lu1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        float f14;
        float f15;
        View view2;
        float f16;
        xh7 xh7Var2;
        Integer num;
        int i6;
        lw1 lw1Var2;
        float f17;
        fo1 fo1Var2;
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
        u02 u02Var;
        eg2 eg2Var3;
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
        xt1 xt1Var;
        lw1 lw1Var3 = this;
        yx1 yx1Var = lw1Var3.s0;
        f00 f00Var2 = yx1Var.w;
        ArrayList arrayList7 = yx1Var.J6;
        yx1Var.e0.A3();
        yx1Var.dd();
        if (yx1Var.Za || ((xt1Var = yx1Var.F0) != null && xt1Var.k())) {
            yx1Var.Za = false;
            yx1Var.qd();
        }
        yx1Var.Jd(false, false);
        yx1Var.sd();
        ws5 ws5Var = yx1Var.z2;
        if (ws5Var != null && ws5Var.c0) {
            ws5Var.B();
        }
        ws5 ws5Var2 = yx1Var.B2;
        if (ws5Var2 != null && ws5Var2.c0) {
            ws5Var2.B();
        }
        float f33 = 0.2f;
        float f34 = 2.0f;
        if (yx1Var.Sa) {
            aVar10 = ((e) yx1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), lw1Var3.getMeasuredWidth(), lw1Var3.getMeasuredHeight(), (int) (yx1Var.Ta * 255.0f), 31);
            float f35 = (yx1Var.Ta * 0.2f) + 0.8f;
            canvas2.scale(f35, f35, lw1Var3.getMeasuredWidth() / 2.0f, lw1Var3.getMeasuredHeight() / 2.0f);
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
            eg2 eg2Var4 = (eg2) arrayList7.get(i9);
            bi7 bi7Var = eg2Var4.getMessageObject().N1;
            if (bi7Var != null) {
                canvas2.save();
                aVar7 = ((e) yx1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) yx1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) yx1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    wu1 wu1Var = yx1Var.H1;
                    int currentHeight = measuredHeight + (wu1Var != null ? wu1Var.getCurrentHeight() : 0);
                    ju1 ju1Var = yx1Var.I1;
                    int currentHeight2 = currentHeight + (ju1Var != null ? ju1Var.getCurrentHeight() : 0);
                    z3 = ((e) yx1Var).inPreviewMode;
                    i7 = currentHeight2 + (z3 ? cn.m : 0);
                } else {
                    i7 = 0;
                }
                f31 = f34;
                f32 = f33;
                canvas2.clipRect(0.0f, i7 + yx1Var.Y9, lw1Var3.getWidth(), lw1Var3.getHeight());
                ImageReceiver photoImage = eg2Var4.getPhotoImage();
                eg2Var4.getLocationInWindow(cn.R);
                int topViewEnterProgress = (int) ((yx1Var.e0.getTopViewEnterProgress() * cn.M(48.0f)) + ((int) dg9.d(1.0f, bi7Var.g, eg2Var4.getTranslationY(), r9[1])));
                boolean z4 = bi7Var.h;
                float f36 = bi7Var.e;
                float f37 = bi7Var.b;
                float f38 = topViewEnterProgress;
                if (z4) {
                    canvas2.translate(f36, cn.V1(f37, f38, bi7Var.g));
                } else {
                    canvas2.translate(f36, cn.V1(f37, photoImage.r() + f38, bi7Var.g));
                }
                float f39 = bi7Var.d;
                canvas2.scale(f39, f39);
                if (!bi7Var.h) {
                    canvas2.translate(-photoImage.q(), -photoImage.r());
                }
                eg2Var4.setTimeAlpha(bi7Var.f);
                eg2Var4.draw(canvas2);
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
        if (yx1Var.k9 == null || yx1Var.h9 == null) {
            if (yx1Var.b9 != null) {
                yx1Var.c9.reset();
                float measuredWidth = lw1Var3.getMeasuredWidth() / yx1Var.Z8.getWidth();
                yx1Var.c9.postScale(measuredWidth, measuredWidth);
                yx1Var.a9.setLocalMatrix(yx1Var.c9);
                yx1Var.b9.setAlpha((int) (yx1Var.j9 * 255.0f));
                if (yx1Var.b9.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, lw1Var3.getMeasuredWidth(), lw1Var3.getMeasuredHeight(), yx1Var.b9);
                }
            } else {
                yx1Var.d9.setAlpha((int) (yx1Var.f9 * 255.0f * (yx1Var.h9 != null ? yx1Var.i9 : 1.0f)));
                if (yx1Var.d9.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, lw1Var3.getMeasuredWidth(), lw1Var3.getMeasuredHeight(), yx1Var.d9);
                }
            }
        }
        if (yx1Var.k9 != null && yx1Var.m9) {
            lw1Var3.invalidate();
        }
        View view3 = yx1Var.h9;
        if (view3 != null) {
            if (view3 == yx1Var.C1) {
                float f42 = yx1Var.i9;
                if (f42 < 1.0f) {
                    yx1Var.d9.setAlpha((int) ((1.0f - f42) * yx1Var.f9 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, lw1Var3.getMeasuredWidth(), lw1Var3.getMeasuredHeight(), yx1Var.d9);
                } else {
                    canvas3 = canvas;
                }
            } else if (view3 instanceof ImageView) {
                int save = canvas.save();
                if (yx1Var.i9 < 1.0f) {
                    canvas3 = canvas;
                    canvas3.saveLayerAlpha(yx1Var.h9.getLeft(), yx1Var.h9.getTop(), yx1Var.h9.getRight(), yx1Var.h9.getBottom(), (int) (yx1Var.i9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                }
                canvas3.translate(yx1Var.h9.getLeft(), yx1Var.h9.getTop());
                View view4 = yx1Var.h9;
                aVar6 = ((e) yx1Var).actionBar;
                if (view4 == aVar6.getBackButton()) {
                    canvas3.translate(yx1Var.h9.getX() - yx1Var.h9.getLeft(), 0.0f);
                    float measuredWidth2 = yx1Var.h9.getMeasuredWidth() / f40;
                    float measuredHeight2 = yx1Var.h9.getMeasuredHeight() / f40;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, yx1Var.e9);
                }
                yx1Var.h9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f43 = yx1Var.i9;
                if (f43 < 1.0f) {
                    yx1Var.d9.setAlpha((int) ((1.0f - f43) * yx1Var.f9 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, lw1Var3.getMeasuredWidth(), lw1Var3.getMeasuredHeight(), yx1Var.d9);
                }
            } else {
                canvas3 = canvas;
                float y = ((yx1Var.E0.getY() + yx1Var.X9) - yx1Var.Z9) - cn.M(4.0f);
                View view5 = yx1Var.h9;
                ai7 currentMessagesGroup = view5 instanceof eg2 ? ((eg2) view5).getCurrentMessagesGroup() : null;
                int childCount = yx1Var.E0.getChildCount();
                int i10 = 0;
                boolean z5 = false;
                while (true) {
                    arrayList = lw1Var3.f0;
                    f4 = 20.0f;
                    arrayList2 = lw1Var3.e0;
                    arrayList3 = lw1Var3.d0;
                    f3 = f2;
                    arrayList4 = lw1Var3.g0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = yx1Var.E0.getChildAt(i10);
                    if (childAt instanceof eg2) {
                        eg2Var = (eg2) childAt;
                        ai7Var = eg2Var.getCurrentMessagesGroup();
                        xh7Var = eg2Var.getCurrentPosition();
                        fo1Var = null;
                    } else {
                        fo1Var = childAt instanceof fo1 ? (fo1) childAt : null;
                        ai7Var = null;
                        eg2Var = null;
                        xh7Var = null;
                    }
                    float f44 = y;
                    if ((childAt == yx1Var.h9 || (currentMessagesGroup != null && currentMessagesGroup == ai7Var)) && childAt.getAlpha() != f3) {
                        if (z5 || eg2Var == null || currentMessagesGroup == null) {
                            ai7Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            eg2Var2 = eg2Var;
                            arrayList6 = arrayList4;
                            f00Var = f00Var2;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            zh7 zh7Var = currentMessagesGroup.m;
                            ai7Var2 = currentMessagesGroup;
                            eg2 eg2Var5 = zh7Var.m;
                            i4 = childCount;
                            if (eg2Var5 != null) {
                                float X1 = eg2Var5.X1(true);
                                float f45 = zh7Var.a + X1 + zh7Var.e;
                                float f46 = zh7Var.b + zh7Var.f;
                                float f47 = zh7Var.c + X1 + zh7Var.g;
                                float f48 = f46;
                                float f49 = zh7Var.d + zh7Var.h;
                                if (!zh7Var.j) {
                                    f48 = zh7Var.m.getTranslationY() + f48;
                                    f49 = zh7Var.m.getTranslationY() + f49;
                                }
                                float M = f48 < (yx1Var.X9 - ((float) yx1Var.Z9)) - ((float) cn.M(20.0f)) ? (yx1Var.X9 - yx1Var.Z9) - cn.M(20.0f) : f48;
                                view = childAt;
                                float M2 = f49 > ((float) (cn.M(20.0f) + yx1Var.E0.getMeasuredHeight())) ? cn.M(20.0f) + yx1Var.E0.getMeasuredHeight() : f49;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        eg2Var3 = eg2Var;
                                        z2 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    fi7 fi7Var = (fi7) arrayList8.get(i11);
                                    ArrayList arrayList9 = arrayList8;
                                    int i13 = i11;
                                    if (yx1Var.s6[fi7.E0(fi7Var.k) == yx1Var.p6 ? (char) 0 : (char) 1].indexOfKey(fi7Var.i1()) < 0) {
                                        eg2Var3 = eg2Var;
                                        z2 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        arrayList8 = arrayList9;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - f00Var2.e()) - yx1Var.Id) - cn.M(9.0f);
                                du1 du1Var2 = yx1Var.b2;
                                float d = measuredHeight3 - (du1Var2 != null ? du1Var2.d() : f3);
                                du1 du1Var3 = yx1Var.b2;
                                canvas3.clipRect(f3, f44 + (du1Var3 != null ? du1Var3.e() : f3), getMeasuredWidth(), d);
                                canvas3.translate(f3, yx1Var.E0.getY());
                                boolean z6 = zh7Var.k;
                                boolean z7 = zh7Var.l;
                                arrayList6 = arrayList4;
                                f00Var = f00Var2;
                                eg2Var2 = eg2Var3;
                                f6 = 1.0f;
                                zh7Var.m.L0(canvas, (int) f45, (int) M, (int) f47, (int) M2, z6, z7, z2, 0);
                                canvas.restore();
                                z = true;
                                if (eg2Var2 != null && eg2Var2.getPhotoImage().E()) {
                                    invalidate();
                                }
                                float left = yx1Var.E0.getLeft();
                                float right = yx1Var.E0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - f00Var.e()) - yx1Var.Id) - yx1Var.z7(emc.c)) - cn.M(f7);
                                du1Var = yx1Var.b2;
                                if (du1Var == null) {
                                    float max = Math.max(0.0f, du1Var.e());
                                    f9 = Math.max(0.0f, yx1Var.b2.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                lu1Var = yx1Var.e0;
                                if (lu1Var != null && (u02Var = lu1Var.q0) != null) {
                                    f9 = Math.max(f9, !u02Var.f ? 0.0f : Math.max(0.0f, u02Var.getMeasuredHeight() - (u02Var.c.getTranslationY() + u02Var.e)));
                                }
                                float f50 = f44 + f8;
                                float f51 = measuredHeight4 - f9;
                                if (eg2Var2 != null || !eg2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + yx1Var.E0.getLeft());
                                    f50 = Math.max(f50, view.getY() + yx1Var.E0.getY());
                                    right = Math.min(right, view.getX() + yx1Var.E0.getLeft() + view.getMeasuredWidth());
                                    f51 = Math.min(f51, view.getY() + yx1Var.E0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f51;
                                f11 = f50;
                                float f52 = right;
                                float max2 = Math.max(left, yx1Var.u7());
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
                                    if (eg2Var2 != null) {
                                        eg2Var2.setInvalidatesParent(true);
                                        eg2Var2.setScrimReaction(yx1Var.k9);
                                    } else if (fo1Var != null) {
                                        fo1Var.setInvalidatesParent(true);
                                        fo1Var.setScrimReaction(yx1Var.k9);
                                    }
                                    canvas4.clipRect(f27, f13, f28, f15);
                                    canvas4.translate(view.getX() + yx1Var.E0.getLeft(), view.getY() + yx1Var.E0.getY());
                                    if (eg2Var2 != null && ai7Var2 == null && eg2Var2.M0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, eg2Var2.getPaddingTop());
                                        eg2Var2.N0(canvas4, true, false);
                                        canvas4.restore();
                                    }
                                    if (eg2Var2 != null && ai7Var2 == null) {
                                        float f53 = yx1Var.j9;
                                        if (eg2Var2.B2()) {
                                            f29 = 0.0f;
                                            f30 = Math.max(0.0f, f53);
                                        } else {
                                            f29 = 0.0f;
                                            f30 = 0.0f;
                                        }
                                        eg2Var2.Be = f30;
                                        if (eg2Var2.B2() && eg2Var2.W5 != null && f53 > f29) {
                                            if (eg2Var2.re == null) {
                                                eg2Var2.re = new Paint(1);
                                            }
                                            RectF rectF = cn.P;
                                            f14 = f28;
                                            f12 = f27;
                                            rectF.set(0.0f, eg2Var2.getPaddingTop() - eg2Var2.getCompactMessageSpacing(), eg2Var2.getMeasuredWidth(), eg2Var2.getMeasuredHeight());
                                            eg2Var2.re.setColor(or2.l(l8c.q1(0.83f, l8c.u0(l8c.sd, eg2Var2.pc)), l8c.u0(l8c.oa, eg2Var2.pc)));
                                            eg2Var2.re.setAlpha((int) (r3.getAlpha() * f53));
                                            canvas4.drawRect(rectF, eg2Var2.re);
                                            view2 = view;
                                            view2.draw(canvas4);
                                            if (eg2Var2 == null && eg2Var2.s2()) {
                                                canvas4.save();
                                                f16 = 0.0f;
                                                canvas4.translate(0.0f, eg2Var2.getPaddingTop());
                                                eg2Var2.j1(canvas4);
                                                canvas4.restore();
                                            } else {
                                                f16 = 0.0f;
                                            }
                                            if (fo1Var != null) {
                                                fo1Var.I(canvas4);
                                            }
                                            canvas4.restore();
                                            if (eg2Var2 == null) {
                                                eg2Var2.setInvalidatesParent(false);
                                                eg2Var2.setScrimReaction(null);
                                            } else if (fo1Var != null) {
                                                fo1Var.setInvalidatesParent(false);
                                                fo1Var.setScrimReaction(null);
                                            }
                                        }
                                    }
                                    f14 = f28;
                                    f12 = f27;
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (eg2Var2 == null) {
                                    }
                                    f16 = 0.0f;
                                    if (fo1Var != null) {
                                    }
                                    canvas4.restore();
                                    if (eg2Var2 == null) {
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
                                xh7Var2 = xh7Var;
                                if (xh7Var2 != null) {
                                    if (eg2Var2 != null) {
                                    }
                                    num = yx1Var.k9;
                                    if (num == null && eg2Var2 != null && ai7Var2 == null) {
                                        if (yx1Var.b9 != null) {
                                            yx1Var.c9.reset();
                                            float measuredWidth3 = getMeasuredWidth() / yx1Var.Z8.getWidth();
                                            yx1Var.c9.postScale(measuredWidth3, measuredWidth3);
                                            yx1Var.a9.setLocalMatrix(yx1Var.c9);
                                            yx1Var.b9.setAlpha((int) (yx1Var.j9 * 255.0f));
                                            f22 = f16;
                                            f23 = f12;
                                            i6 = 1;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yx1Var.b9);
                                        } else {
                                            f22 = f16;
                                            f23 = f12;
                                            i6 = 1;
                                            yx1Var.d9.setAlpha((int) (yx1Var.f9 * 255.0f * yx1Var.i9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yx1Var.d9);
                                        }
                                        if (f11 < f10) {
                                            float f54 = (yx1Var.f9 * yx1Var.i9) / f41;
                                            float alpha = view2.getAlpha() * yx1Var.i9;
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
                                            canvas5.translate(view2.getX() + yx1Var.E0.getLeft(), view2.getY() + yx1Var.E0.getY() + view2.getPaddingTop());
                                            eg2Var2.w1(canvas5, yx1Var.k9, f54, yx1Var.g9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view2.getX() + yx1Var.E0.getLeft(), view2.getY() + yx1Var.E0.getY() + view2.getPaddingTop());
                                            f17 = f22;
                                            eg2Var2.x1(this, canvas5, yx1Var.l9, yx1Var.k9, f54);
                                            lw1Var2 = this;
                                            canvas.restore();
                                            canvas3 = canvas;
                                            f18 = f17;
                                            z5 = z;
                                        } else {
                                            lw1Var2 = this;
                                            canvas3 = canvas;
                                            f18 = f22;
                                            z5 = z;
                                        }
                                    } else {
                                        i6 = 1;
                                        lw1Var2 = this;
                                        f17 = f16;
                                        float f58 = f15;
                                        float f59 = f14;
                                        float f60 = f12;
                                        if (num != null && fo1Var != null) {
                                            if (yx1Var.b9 == null) {
                                                yx1Var.c9.reset();
                                                float measuredWidth4 = lw1Var2.getMeasuredWidth() / yx1Var.Z8.getWidth();
                                                yx1Var.c9.postScale(measuredWidth4, measuredWidth4);
                                                yx1Var.a9.setLocalMatrix(yx1Var.c9);
                                                yx1Var.b9.setAlpha((int) (yx1Var.j9 * 255.0f));
                                                fo1Var2 = fo1Var;
                                                canvas.drawRect(0.0f, 0.0f, lw1Var2.getMeasuredWidth(), lw1Var2.getMeasuredHeight(), yx1Var.b9);
                                            } else {
                                                fo1Var2 = fo1Var;
                                                yx1Var.d9.setAlpha((int) (yx1Var.f9 * 255.0f * yx1Var.i9));
                                                canvas.drawRect(0.0f, 0.0f, lw1Var2.getMeasuredWidth(), lw1Var2.getMeasuredHeight(), yx1Var.d9);
                                            }
                                            if (f11 >= f10) {
                                                float f61 = (yx1Var.f9 * yx1Var.i9) / f41;
                                                float alpha2 = view2.getAlpha() * yx1Var.i9;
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
                                                canvas3.translate(view2.getX() + yx1Var.E0.getLeft(), view2.getY() + yx1Var.E0.getY() + view2.getPaddingTop());
                                                Integer num2 = yx1Var.k9;
                                                boolean z8 = yx1Var.g9;
                                                qm9 qm9Var = fo1Var2.d0;
                                                qm9Var.getClass();
                                                fo1Var2.d0(0.0f, 0.0f);
                                                qm9Var.A = f61;
                                                qm9Var.B = z8;
                                                qm9Var.d(canvas3, fo1Var2.A0.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view2.getX() + yx1Var.E0.getLeft(), view2.getY() + yx1Var.E0.getY() + view2.getPaddingTop());
                                                int i15 = yx1Var.l9;
                                                Integer num3 = yx1Var.k9;
                                                qm9 qm9Var2 = fo1Var2.d0;
                                                qm9Var2.getClass();
                                                f18 = 0.0f;
                                                fo1Var2.d0(0.0f, 0.0f);
                                                qm9Var2.A = f61;
                                                qm9Var2.f(lw1Var2, canvas3, i15, num3);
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
                                } else if (!xh7Var2.h) {
                                    if (xh7Var2.a == 0) {
                                    }
                                    if (xh7Var2 != null || (xh7Var2.l & eg2Var2.z()) != 0) {
                                        arrayList5.add(eg2Var2);
                                    }
                                    if (xh7Var2 != null) {
                                        int i16 = xh7Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = yx1Var.k9;
                                        if (num == null) {
                                        }
                                        i6 = 1;
                                        lw1Var2 = this;
                                        f17 = f16;
                                        float f582 = f15;
                                        float f592 = f14;
                                        float f602 = f12;
                                        if (num != null) {
                                            if (yx1Var.b9 == null) {
                                            }
                                            if (f11 >= f10) {
                                            }
                                            z5 = z;
                                        }
                                        canvas3 = canvas;
                                        f18 = f17;
                                        z5 = z;
                                    }
                                    arrayList6.add(eg2Var2);
                                    num = yx1Var.k9;
                                    if (num == null) {
                                    }
                                    i6 = 1;
                                    lw1Var2 = this;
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
                                if (xh7Var2 != null || xh7Var2.h) {
                                    arrayList3.add(eg2Var2);
                                }
                                if (xh7Var2 != null || (xh7Var2.a == 0 && xh7Var2.c == 0 && eg2Var2.r2())) {
                                    arrayList2.add(eg2Var2);
                                }
                                if (xh7Var2 != null) {
                                }
                                arrayList5.add(eg2Var2);
                                if (xh7Var2 != null) {
                                }
                                arrayList6.add(eg2Var2);
                                num = yx1Var.k9;
                                if (num == null) {
                                }
                                i6 = 1;
                                lw1Var2 = this;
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
                                eg2Var2 = eg2Var;
                                arrayList6 = arrayList4;
                                f00Var = f00Var2;
                                f6 = 1.0f;
                            }
                        }
                        z = z5;
                        if (eg2Var2 != null) {
                            invalidate();
                        }
                        float left2 = yx1Var.E0.getLeft();
                        float right2 = yx1Var.E0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - f00Var.e()) - yx1Var.Id) - yx1Var.z7(emc.c)) - cn.M(f7);
                        du1Var = yx1Var.b2;
                        if (du1Var == null) {
                        }
                        lu1Var = yx1Var.e0;
                        if (lu1Var != null) {
                            f9 = Math.max(f9, !u02Var.f ? 0.0f : Math.max(0.0f, u02Var.getMeasuredHeight() - (u02Var.c.getTranslationY() + u02Var.e)));
                        }
                        float f502 = f44 + f8;
                        float f512 = measuredHeight42 - f9;
                        if (eg2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + yx1Var.E0.getLeft());
                        f502 = Math.max(f502, view.getY() + yx1Var.E0.getY());
                        right2 = Math.min(right2, view.getX() + yx1Var.E0.getLeft() + view.getMeasuredWidth());
                        f512 = Math.min(f512, view.getY() + yx1Var.E0.getY() + view.getMeasuredHeight());
                        f10 = f512;
                        f11 = f502;
                        float f522 = right2;
                        float max22 = Math.max(left2, yx1Var.u7());
                        if (f11 >= f10) {
                        }
                        xh7Var2 = xh7Var;
                        if (xh7Var2 != null) {
                        }
                        if (xh7Var2 != null) {
                        }
                        arrayList3.add(eg2Var2);
                        if (xh7Var2 != null) {
                        }
                        arrayList2.add(eg2Var2);
                        if (xh7Var2 != null) {
                        }
                        arrayList5.add(eg2Var2);
                        if (xh7Var2 != null) {
                        }
                        arrayList6.add(eg2Var2);
                        num = yx1Var.k9;
                        if (num == null) {
                        }
                        i6 = 1;
                        lw1Var2 = this;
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
                        lw1Var2 = this;
                        ai7Var2 = currentMessagesGroup;
                        i4 = childCount;
                        i5 = i10;
                        f00Var = f00Var2;
                        f18 = f3;
                    }
                    i10 = i5 + 1;
                    f2 = f18;
                    lw1Var3 = lw1Var2;
                    f00Var2 = f00Var;
                    f = f6;
                    y = f44;
                    currentMessagesGroup = ai7Var2;
                    childCount = i4;
                    i2 = i6;
                }
                ai7 ai7Var3 = currentMessagesGroup;
                int i17 = i2;
                f5 = f;
                float f63 = y;
                lw1Var = lw1Var3;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i18 = 0; i18 < size3; i18++) {
                        lw1Var.S(canvas3, f63, (eg2) arrayList3.get(i18), 0);
                    }
                    i3 = 0;
                    arrayList3.clear();
                } else {
                    i3 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i19 = i3; i19 < size4; i19++) {
                        lw1Var.S(canvas3, f63, (eg2) arrayList2.get(i19), i17);
                    }
                    arrayList2.clear();
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i20 = i3; i20 < size5; i20++) {
                        eg2 eg2Var6 = (eg2) arrayList.get(i20);
                        if (eg2Var6.getCurrentPosition() != null || eg2Var6.getTransitionParams().x0) {
                            lw1Var.S(canvas3, f63, eg2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i21 = i3; i21 < size6; i21++) {
                        eg2 eg2Var7 = (eg2) arrayList4.get(i21);
                        if (eg2Var7.getCurrentPosition() != null || eg2Var7.getTransitionParams().x0) {
                            lw1Var.S(canvas3, f63, eg2Var7, 3);
                        }
                    }
                }
                if (yx1Var.k9 != null && ai7Var3 != null) {
                    if (yx1Var.b9 != null) {
                        yx1Var.c9.reset();
                        float measuredWidth5 = lw1Var.getMeasuredWidth() / yx1Var.Z8.getWidth();
                        yx1Var.c9.postScale(measuredWidth5, measuredWidth5);
                        yx1Var.a9.setLocalMatrix(yx1Var.c9);
                        yx1Var.b9.setAlpha((int) (yx1Var.j9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, lw1Var.getMeasuredWidth(), lw1Var.getMeasuredHeight(), yx1Var.b9);
                        canvas3 = canvas;
                    } else {
                        yx1Var.d9.setAlpha((int) (yx1Var.f9 * 255.0f * yx1Var.i9));
                        canvas.drawRect(0.0f, 0.0f, lw1Var.getMeasuredWidth(), lw1Var.getMeasuredHeight(), yx1Var.d9);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i22 = i3; i22 < size7; i22++) {
                        eg2 eg2Var8 = (eg2) arrayList4.get(i22);
                        if (eg2Var8.getCurrentPosition() != null || eg2Var8.getTransitionParams().x0) {
                            lw1Var.S(canvas3, f63, eg2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
                if (yx1Var.k9 == null) {
                    float f64 = yx1Var.i9;
                    if (f64 < f5) {
                        if (yx1Var.b9 != null) {
                            yx1Var.c9.reset();
                            float measuredWidth6 = lw1Var.getMeasuredWidth() / yx1Var.Z8.getWidth();
                            yx1Var.c9.postScale(measuredWidth6, measuredWidth6);
                            yx1Var.a9.setLocalMatrix(yx1Var.c9);
                            yx1Var.b9.setAlpha((int) (yx1Var.j9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, lw1Var.getMeasuredWidth(), lw1Var.getMeasuredHeight(), yx1Var.b9);
                            canvas3 = canvas;
                        } else {
                            yx1Var.d9.setAlpha((int) ((f5 - f64) * yx1Var.f9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, lw1Var.getMeasuredWidth(), lw1Var.getMeasuredHeight(), yx1Var.d9);
                            canvas3 = canvas;
                        }
                    }
                }
            }
            lw1Var = lw1Var3;
            f5 = 1.0f;
            f3 = 0.0f;
            f4 = 20.0f;
            if (yx1Var.k9 == null) {
            }
        } else {
            canvas3 = canvas;
            lw1Var = lw1Var3;
            f3 = 0.0f;
            f4 = 20.0f;
        }
        if (yx1Var.h9 != null || yx1Var.ua.a.size() > 0) {
            du1 du1Var4 = yx1Var.b2;
            if (du1Var4 == null || du1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, yx1Var.C1, SystemClock.uptimeMillis());
            }
            cu1 cu1Var = yx1Var.q3;
            if (cu1Var != null && cu1Var.getTag() != null) {
                super.drawChild(canvas3, yx1Var.q3, SystemClock.uptimeMillis());
            }
            bu1 bu1Var = yx1Var.r3;
            if (bu1Var != null && bu1Var.getTag() != null) {
                super.drawChild(canvas3, yx1Var.r3, SystemClock.uptimeMillis());
            }
            ps4 ps4Var = yx1Var.R9;
            if (ps4Var != null) {
                super.drawChild(canvas3, ps4Var, SystemClock.uptimeMillis());
            }
            dj9 dj9Var = yx1Var.Fa;
            if (dj9Var != null) {
                super.drawChild(canvas3, dj9Var, SystemClock.uptimeMillis());
            }
            ws5 ws5Var3 = yx1Var.x2;
            if (ws5Var3 != null) {
                super.drawChild(canvas3, ws5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = yx1Var.R3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, yx1Var.R3, SystemClock.uptimeMillis());
            }
            iv1 iv1Var = yx1Var.S3;
            if (iv1Var != null && iv1Var.getVisibility() == 0) {
                super.drawChild(canvas3, yx1Var.S3, SystemClock.uptimeMillis());
            }
            ws5 ws5Var4 = yx1Var.Q1;
            if (ws5Var4 != null && ws5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, yx1Var.Q1, SystemClock.uptimeMillis());
            }
            vv1 vv1Var = yx1Var.U1;
            if (vv1Var != null && vv1Var.getVisibility() == 0) {
                super.drawChild(canvas3, yx1Var.U1, SystemClock.uptimeMillis());
            }
            ws5 ws5Var5 = yx1Var.S1;
            if (ws5Var5 != null && ws5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, yx1Var.S1, SystemClock.uptimeMillis());
            }
            lu1 lu1Var2 = yx1Var.e0;
            if (lu1Var2 != null && lu1Var2.P != null) {
                canvas3.save();
                canvas3.translate(yx1Var.e0.P.getX() + yx1Var.e0.getX(), yx1Var.e0.P.getY() + yx1Var.e0.getY());
                yx1Var.e0.P.draw(canvas3);
                canvas3.restore();
            }
        }
        if (yx1Var.Xa > 0 && lw1Var.f < cn.M(f4)) {
            int themedColor = yx1Var.getThemedColor(l8c.X5);
            Paint paint = lw1Var.h0;
            if (paint == null) {
                paint = new Paint();
                lw1Var.h0 = paint;
            }
            if (lw1Var.i0 != themedColor) {
                lw1Var.i0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, lw1Var.getMeasuredHeight() - yx1Var.Xa, lw1Var.getMeasuredWidth(), lw1Var.getMeasuredHeight(), lw1Var.h0);
            canvas3 = canvas6;
        }
        nh2 nh2Var = yx1Var.xa;
        if (nh2Var != null && nh2Var.d()) {
            int inputBubbleTop = (int) yx1Var.Y.getInputBubbleTop();
            int inputBubbleBottom = (int) yx1Var.Y.getInputBubbleBottom();
            yx1 yx1Var2 = yx1Var.Ba;
            int i23 = inputBubbleTop - ((int) ((yx1Var2 == null ? f3 : yx1Var2.wa) * yx1Var.Ca));
            nh2 nh2Var2 = yx1Var.xa;
            lw1Var.getMeasuredWidth();
            nh2Var2.b(canvas3, i23, inputBubbleBottom);
        }
        if (yx1Var.Ba != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, lw1Var.getMeasuredWidth(), lw1Var.getMeasuredHeight(), (int) (yx1Var.Ca * 255.0f), 31);
            canvas3 = canvas;
            yx1Var.Ba.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        yx1Var.fb.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (yx1Var.Sa) {
            canvas3.save();
            aVar = ((e) yx1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) yx1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) yx1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) yx1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (yx1Var.Ta * 255.0f), 31);
            aVar5 = ((e) yx1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        yx1 yx1Var = this.s0;
        if (yx1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            yx1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        hv1 hv1Var;
        yx1 yx1Var = this.s0;
        y22 y22Var = yx1Var.g4;
        if (y22Var != null) {
            y22Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (hv1Var = yx1Var.nb) == null || !hv1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        hv1Var.a(true);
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
        tu1 tu1Var;
        hx5 hx5Var;
        hx5 hx5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        yx1 yx1Var = this.s0;
        y22 y22Var = yx1Var.g4;
        if (y22Var != null) {
            y22Var.f();
        }
        if (cn.E || yx1Var.isInBubbleMode()) {
            p94 emojiView = yx1Var.e0.getEmojiView();
            lu1 lu1Var = yx1Var.e0;
            y = emojiView != null ? lu1Var.getEmojiView().getY() : lu1Var.getY();
        } else {
            y = yx1Var.e0.getY();
        }
        View view = yx1Var.h9;
        if (view != null) {
            aVar = ((e) yx1Var).actionBar;
        }
        lu1 lu1Var2 = yx1Var.e0;
        if (lu1Var2 == null || !lu1Var2.r4 || motionEvent.getY() >= y) {
            yx1Var.O9 = motionEvent.getY();
            x6c m = yx1Var.C9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!yx1Var.C9.w() || !yx1Var.C9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                gu1 gu1Var = yx1Var.J1;
                if (gu1Var != null) {
                    if (yx1Var.N3 != null) {
                        z = gu1Var.B(motionEvent);
                        if (yx1Var.J1.L) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !yx1Var.C9.w() || (motionEvent.getY() >= yx1Var.E0.getTop() && motionEvent.getY() <= yx1Var.E0.getBottom())) {
                            tu1Var = yx1Var.eb;
                            if (!tu1Var.n) {
                                return tu1Var.h(motionEvent);
                            }
                            vq4 vq4Var = vq4.f;
                            if (vq4Var == null || !vq4Var.a) {
                                if (yx1Var.isInPreviewMode() && yx1Var.ra) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (yx1Var.C1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                bb7 bb7Var = yx1Var.C1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (bb7Var != null) {
                                                    ((cy1) bb7Var.b).getLocationInWindow(iArr2);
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
                                        qt1 qt1Var = yx1Var.t1;
                                        if (qt1Var != null) {
                                            qt1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = cn.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], yx1Var.t1.getMeasuredWidth() + i5, yx1Var.t1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.m0 = motionEvent.getX();
                                                    this.n0 = motionEvent.getY();
                                                    this.o0 = SystemClock.elapsedRealtime();
                                                    this.p0 = z3;
                                                    qt1 qt1Var2 = yx1Var.t1;
                                                    if (qt1Var2 != null) {
                                                        qt1Var2.l0.c(z3);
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
                                        qt1 qt1Var3 = yx1Var.t1;
                                        if (qt1Var3 != null) {
                                            qt1Var3.l0.c(false);
                                        }
                                        if (this.p0 || (phf.a(this.m0, this.n0, motionEvent.getX(), motionEvent.getY()) < cn.M(6.0f) && SystemClock.elapsedRealtime() - this.o0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.p0) {
                                                hx5Var2 = ((e) yx1Var).parentLayout;
                                                yx1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) hx5Var2).S(ProfileActivity.m3(yx1Var.p6));
                                            } else {
                                                hx5Var = ((e) yx1Var).parentLayout;
                                                ((ActionBarLayout) hx5Var).p();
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
                                ne0 ne0Var = (ne0) vq4.q().d;
                                if (ne0Var != null) {
                                    ne0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (yx1Var.C9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = gu1Var.e;
                        if (gu1Var.L) {
                            gu1Var.M = true;
                            gu1Var.L = false;
                            gu1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                gu1Var.F(view2, gu1Var.H ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            gu1Var.d = 0;
                            gu1Var.c = 1.0f;
                            p5d p5dVar = gu1Var.Q;
                            if (p5dVar != null) {
                                p5dVar.g(1.0f, 0, gu1Var.b);
                            }
                            gu1Var.x(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                tu1Var = yx1Var.eb;
                if (!tu1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yx1 yx1Var = this.s0;
        jlc jlcVar = yx1Var.r0;
        float progress = (view == jlcVar || (view != null && (view == this.P || view == this.Q)) || view == yx1Var.d0 || (view instanceof e5b) || jlcVar == null) ? 0.0f : jlcVar.getProgress() * yx1Var.r0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public yx1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(l8c.oa);
        ColorDrawable colorDrawable = this.q0;
        if (colorDrawable != null && this.r0 == themedColor) {
            return colorDrawable;
        }
        ColorDrawable colorDrawable2 = new ColorDrawable(themedColor);
        this.q0 = colorDrawable2;
        this.r0 = themedColor;
        return colorDrawable2;
    }

    @Override // i6b
    public int getKeyboardHeight() {
        if (this.s0.xb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // i6b
    public Drawable getNewDrawable() {
        if (yxa.B0) {
            return getCompactBackground();
        }
        Drawable m = this.s0.Ma.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // i6b
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.s0.Ma.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        hx5 hx5Var;
        hx5 hx5Var2;
        hx5 hx5Var3;
        vt1 vt1Var;
        super.onAttachedToWindow();
        yx1 yx1Var = this.s0;
        if (yx1Var.xb) {
            this.L.b = yx1Var.q1;
        } else {
            hx5Var = ((e) yx1Var).parentLayout;
            if (hx5Var != null) {
                hx5Var2 = ((e) yx1Var).parentLayout;
                if (((ActionBarLayout) hx5Var2).b) {
                    kb kbVar = this.L;
                    hx5Var3 = ((e) yx1Var).parentLayout;
                    kbVar.b = (FrameLayout) hx5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.L.c();
        yx1Var.e0.setAdjustPanLayoutHelper(this.L);
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null && ((fi7Var.s4() || fi7.X4(fi7Var.k)) && fi7Var.T == 0 && fi7.E0(fi7Var.k) == yx1Var.p6)) {
            MediaController.x().o0(yx1Var.k6(false), yx1Var.R8, yx1Var.P8, true);
        }
        nh2 nh2Var = yx1Var.xa;
        if (nh2Var != null) {
            nh2Var.J.H();
            rn rnVar = nh2Var.p0;
            if (rnVar != null && (vt1Var = nh2Var.e0) != null) {
                rnVar.b(vt1Var);
            }
            j38.f(nh2Var.i0).b(nh2Var, 2);
        }
        yx1Var.fb.i();
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        vt1 vt1Var;
        super.onDetachedFromWindow();
        this.L.d();
        yx1 yx1Var = this.s0;
        nh2 nh2Var = yx1Var.xa;
        if (nh2Var != null) {
            j38.f(nh2Var.i0).n(nh2Var, 2);
            nh2Var.J.J();
            rn rnVar = nh2Var.p0;
            if (rnVar != null && (vt1Var = nh2Var.e0) != null) {
                rnVar.o(vt1Var);
            }
            nh2Var.U = 0.0f;
            nh2Var.T = 0L;
            yx1Var.xa = null;
        }
        yx1Var.fb.j();
        cn.g3(new wd((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        yx1 yx1Var;
        eb1 eb1Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (eb1Var = (yx1Var = this.s0).R2) == null || !eb1Var.a() || yx1Var.R2.getTag() == null) {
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
    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        yx1 yx1Var = this.s0;
        f00 f00Var = yx1Var.w;
        int i12 = (measuredWidth - yx1Var.Ub) - yx1Var.Vb;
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
                int i15 = i14 & j38.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    h = j19.h(i12, measuredWidth2, 2, yx1Var.Ub) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = yx1Var.Ub + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) yx1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) yx1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) yx1Var).actionBar;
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
                            if (childAt != yx1Var.ua && childAt != yx1Var.Fa && childAt != yx1Var.Y && !(childAt instanceof xs5) && childAt != yx1Var.r0) {
                                if (childAt instanceof x6c) {
                                    i10 = yx1Var.ib;
                                } else if (childAt == yx1Var.j1) {
                                    aVar3 = ((e) yx1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) yx1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (yx1Var.e0.a1(childAt)) {
                                    if (!cn.E) {
                                        z2 = ((e) yx1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = yx1Var.e0.getBottom();
                                        }
                                    }
                                    i9 = yx1Var.e0.getTop() - childAt.getMeasuredHeight();
                                    M = cn.M(1.0f);
                                    i9 += M;
                                } else {
                                    lu1 lu1Var = yx1Var.e0;
                                    if (lu1Var != null && (childAt == lu1Var.G2 || childAt == lu1Var.F2)) {
                                        i9 = j19.C(7.0f, f00Var.e(), i9);
                                        i6 -= cn.M(3.0f);
                                    } else if (childAt == yx1Var.P2) {
                                        i9 = j19.C(7.0f, f00Var.e(), i9);
                                    } else if (lu1Var != null && childAt == lu1Var.i1) {
                                        i9 = j19.C(9.0f, f00Var.e(), i9);
                                    } else if (childAt == yx1Var.E0 || childAt == yx1Var.C0 || childAt == yx1Var.q3 || childAt == yx1Var.r3 || childAt == yx1Var.s3) {
                                        i10 = yx1Var.ib;
                                    } else if (childAt != yx1Var.V) {
                                        aVar = ((e) yx1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (yx1Var.isInPreviewMode()) {
                                                M = cn.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == yx1Var.P8) {
                                            aVar2 = ((e) yx1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != yx1Var.u3 && childAt != yx1Var.v3 && childAt != yx1Var.B0) {
                                            if (childAt instanceof gj7) {
                                                i9 = cn.m;
                                            } else if (childAt != yx1Var.Z) {
                                                if (childAt != yx1Var.g4) {
                                                }
                                            }
                                        }
                                    } else if (lu1Var.g1()) {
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
                    h = (measuredWidth - yx1Var.Vb) - measuredWidth2;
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
        yx1Var.T7();
        yx1Var.V7();
        yx1Var.Jd(false, false);
        K();
        yx1Var.L5();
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
        w51 w51Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        qt1 qt1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        r6 r6Var;
        a aVar8;
        t7 t7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        yx1 yx1Var = this.s0;
        f00 f00Var = yx1Var.w;
        int i7 = (size - yx1Var.Ub) - yx1Var.Vb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        cb5 cb5Var = yx1Var.R.a;
        if (cb5Var instanceof gb5) {
            gb5 gb5Var = (gb5) cb5Var;
            gb5Var.h = i7;
            gb5Var.n = size2;
        }
        int i8 = 0;
        if (this.c0 != i7) {
            yx1Var.X4 = false;
            this.c0 = makeMeasureSpec;
            z4 = ((e) yx1Var).inPreviewMode;
            if (z4 || (user = yx1Var.f) == null || !user.self) {
                yx1Var.sa = false;
            } else {
                p5b titleTextView = yx1Var.t1.getTitleTextView();
                if (i7 - cn.M(152.0f) > cn.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !yx1Var.ta;
                    yx1Var.sa = z5;
                    if (!z5 || yx1Var.ta || uwc.x(yx1Var.f)) {
                        qt1Var = yx1Var.t1;
                        if (qt1Var != null && qt1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) yx1Var.t1.getLayoutParams()).rightMargin = cn.M(yx1Var.k4 != 3 && ((t7Var = yx1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        qt1 qt1Var2 = yx1Var.t1;
                        if (qt1Var2 != null && qt1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) yx1Var.t1.getLayoutParams()).rightMargin = cn.M(52.0f);
                        }
                    }
                    if (yx1Var.sa) {
                        t7 t7Var4 = yx1Var.n0;
                        if (t7Var4 != null) {
                            t7Var4.S(40);
                        }
                        t7 t7Var5 = yx1Var.t0;
                        if (t7Var5 != null) {
                            t7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) yx1Var).actionBar;
                        if (!aVar8.r0 && (t7Var3 = yx1Var.t0) != null) {
                            t7Var3.setVisibility(0);
                        }
                        t7 t7Var6 = yx1Var.n0;
                        if (t7Var6 != null) {
                            t7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) yx1Var).actionBar;
                    if (!aVar7.r0 && (r6Var = yx1Var.u0) != null) {
                        r6Var.e((yx1Var.ta || yx1Var.sa) ? 8 : 0);
                    }
                    t7Var2 = yx1Var.n0;
                    if (t7Var2 != null) {
                        TLRPC.UserFull userFull = yx1Var.y8;
                        if (yx1Var.ta) {
                            t7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            t7Var2.S(32);
                        }
                    }
                    yx1Var.X4 = false;
                } else {
                    yx1Var.sa = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            qt1Var = yx1Var.t1;
            if (qt1Var != null) {
                ((ViewGroup.MarginLayoutParams) yx1Var.t1.getLayoutParams()).rightMargin = cn.M(yx1Var.k4 != 3 && ((t7Var = yx1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (yx1Var.sa) {
            }
            aVar7 = ((e) yx1Var).actionBar;
            if (!aVar7.r0) {
                r6Var.e((yx1Var.ta || yx1Var.sa) ? 8 : 0);
            }
            t7Var2 = yx1Var.n0;
            if (t7Var2 != null) {
            }
            yx1Var.X4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) yx1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) yx1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) yx1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + yx1Var.Wa >= cn.M(20.0f);
        if (this.b0 != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (yx1Var.Xa > 0 && keyboardHeight <= cn.M(20.0f)) {
            i3 = yx1Var.Xa;
            yx1Var.Wa = i3;
        } else if (keyboardHeight <= cn.M(20.0f)) {
            i3 = yx1Var.e0.Z0() ? yx1Var.e0.getEmojiPadding() : 0;
            yx1Var.Wa = i3;
        } else {
            yx1Var.Wa = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + yx1Var.Wa >= cn.M(20.0f);
        if (MediaController.x().y0 != null && MediaController.x().y0.s4() && z6 != z7) {
            for (int i9 = 0; i9 < yx1Var.E0.getChildCount(); i9++) {
                View childAt = yx1Var.E0.getChildAt(i9);
                if (childAt instanceof eg2) {
                    fi7 messageObject = ((eg2) childAt).getMessageObject();
                    if (messageObject.s4() && MediaController.x().H(messageObject)) {
                        yx1Var.E0.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0) {
                            yx1Var.G0.h1(U, (int) (((((yx1Var.E0.getMeasuredHeight() - yx1Var.X9) - yx1Var.jb) + ((this.f + yx1Var.Wa) - r1)) - (z7 ? cn.u : cn.f3(yx1Var.l8(), yxa.B0))) / 2.0f), false);
                            yx1Var.H0.g(U);
                            this.L.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(yx1Var.e0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) yx1Var).inPreviewMode;
                            if (!z || yx1Var.xb) {
                                this.a0 = 0;
                            } else {
                                this.a0 = yx1Var.e0.getMeasuredHeight();
                            }
                            yx1Var.ib = 0;
                            yx1Var.jb = 0;
                            if (yxa.f() && !yx1Var.xb && yx1Var.L != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = yx1Var.M;
                                yx1Var.ib = i11;
                                yx1Var.jb = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != yx1Var.e0) {
                                    aVar4 = ((e) yx1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == yx1Var.E0 || childAt2 == yx1Var.C0 || (childAt2 instanceof x6c)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(10.0f), yx1Var.ib + size2 + yx1Var.jb), TLObject.FLAG_30));
                                        } else if (childAt2 == yx1Var.V) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = cn.M(10.0f);
                                            int i13 = i10 - this.a0;
                                            z3 = ((e) yx1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, cn.M((yx1Var.e0.g1() ? 48 : i8) + 2) + (i13 - (z3 ? cn.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == yx1Var.u3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            yx1Var.u3.setInternalPadding(cn.M(12.0f) + f00Var.e() + ((int) yx1Var.Jd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == yx1Var.v3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - f00Var.e()) - ((int) yx1Var.Jd)) - cn.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == yx1Var.j1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (yx1Var.e0.a1(childAt2)) {
                                            n12 n12Var = yx1Var.e0.z2;
                                            if (childAt2 == n12Var && n12Var != null) {
                                                i12 = n12Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) yx1Var).inBubbleMode;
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
                                            du1 du1Var = yx1Var.b2;
                                            if (childAt2 == du1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) du1Var.getLayoutParams();
                                                cf7 adapter = yx1Var.b2.getAdapter();
                                                if (adapter.A0 == null || adapter.l0) {
                                                    yx1Var.b2.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    yx1Var.b2.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == yx1Var.C9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + yx1Var.ib;
                                                if (keyboardHeight <= cn.M(20.0f) || getLayoutParams().height >= 0 || yx1Var.xb) {
                                                    mw1 mw1Var = yx1Var.C9;
                                                    mw1Var.d0 = 0;
                                                    mw1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    mw1 mw1Var2 = yx1Var.C9;
                                                    mw1Var2.d0 = keyboardHeight;
                                                    mw1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof gj7) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - cn.m) - cn.n, TLObject.FLAG_30));
                                            } else if (childAt2 == yx1Var.k2) {
                                                aVar5 = ((e) yx1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) yx1Var).actionBar;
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
                            if (yx1Var.W4) {
                                yx1Var.X4 = true;
                                yx1Var.T7();
                                yx1Var.V7();
                                yx1Var.W4 = false;
                                vt1 vt1Var = yx1Var.E0;
                                vt1Var.measure(View.MeasureSpec.makeMeasureSpec(vt1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(yx1Var.E0.getMeasuredHeight(), TLObject.FLAG_30));
                                yx1Var.X4 = false;
                            }
                            i5 = yx1Var.R4;
                            if (i5 != -1) {
                                cn.g3(new cf((Object) this, i5, (byte) 21));
                                yx1Var.R4 = -1;
                            }
                            w51Var = w51.x;
                            if (w51Var != null && yx1Var.md != null) {
                                w51Var.l();
                            }
                            yx1Var.k5();
                            this.b0 = size2;
                        }
                    }
                }
            }
        }
        g02 g02Var = yx1Var.e0.P4;
        cn.r(g02Var);
        g02Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(yx1Var.e0, makeMeasureSpec, 0, i2, 0);
        z = ((e) yx1Var).inPreviewMode;
        if (z) {
        }
        this.a0 = 0;
        yx1Var.ib = 0;
        yx1Var.jb = 0;
        if (yxa.f()) {
            int i112 = yx1Var.M;
            yx1Var.ib = i112;
            yx1Var.jb = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (yx1Var.W4) {
        }
        i5 = yx1Var.R4;
        if (i5 != -1) {
        }
        w51Var = w51.x;
        if (w51Var != null) {
            w51Var.l();
        }
        yx1Var.k5();
        this.b0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        yx1 yx1Var = this.s0;
        vn0.d(yx1Var.X8, yx1Var.fragmentView);
        yx1Var.Y8.d();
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
        yx1 yx1Var = this.s0;
        yx1Var.aa = i2;
        yx1Var.T7();
        yx1Var.V7();
    }
}
