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
import org.telegram.messenger.Utilities;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dw1 extends c5b {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final bw1 j0;
    public final bw1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final /* synthetic */ qx1 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [bw1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [bw1] */
    public dw1(qx1 qx1Var, Context context, ww5 ww5Var) {
        super(context, ww5Var);
        this.s0 = qx1Var;
        final byte b = 0;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new yu5(this) { // from class: bw1
            public final /* synthetic */ dw1 b;

            {
                this.b = this;
            }

            @Override // yu5
            public final void a(mxb mxbVar, RectF rectF) {
                byte b2 = b;
                mxbVar.b = true;
            }

            @Override // yu5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        qx1 qx1Var2 = this.b.s0;
                        if (qx1Var2.E0.f1() && qx1Var2.E0.getOverScrollMode() != 2) {
                            qx1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            qx1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = qx1Var2.E0.getChildCount();
                                ot1 ot1Var = qx1Var2.E0;
                                if (i >= childCount) {
                                    ot1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = ot1Var.getChildAt(i);
                                    if (!qx1Var2.ib(childAt, rectF)) {
                                        if (childAt instanceof vf2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            vf2 vf2Var = (vf2) childAt;
                                            if (vf2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, vf2Var.c0);
                                                vf2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            qx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (vf2Var.t2()) {
                                                canvas.save();
                                                canvas.translate(vf2Var.getX(), vf2Var.getY());
                                                vf2Var.k1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof yn1;
                                            ot1 ot1Var2 = qx1Var2.E0;
                                            if (z) {
                                                ot1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((yn1) childAt).G(canvas);
                                                canvas.restore();
                                            } else {
                                                ot1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        dw1 dw1Var = this.b;
                        qx1 qx1Var3 = dw1Var.s0;
                        RectF rectF2 = dw1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, dw1Var.getWidth(), dw1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = qx1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, fqd.k0(fqd.q1(f * 0.85f, qx1Var3.getThemedColor(fqd.X5))));
                            }
                            rn0.b(dw1Var.j0, canvas, rectF, qx1Var3.E0, dw1Var, i2);
                            cw cwVar = qx1Var3.e4;
                            if (cwVar != null) {
                                rn0.b(cwVar, canvas, rectF, cwVar, dw1Var, i3);
                            }
                            yt1 yt1Var = qx1Var3.J1;
                            if (yt1Var != null && yt1Var.getVisibility() == 0) {
                                int childCount2 = qx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = qx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof zx1) && childAt2.getVisibility() == 0) {
                                        dw1 dw1Var2 = ((zx1) childAt2).a.q1;
                                        rn0.a(dw1Var2.k0, canvas, rectF, dw1Var2, dw1Var);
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
        this.k0 = new yu5(this) { // from class: bw1
            public final /* synthetic */ dw1 b;

            {
                this.b = this;
            }

            @Override // yu5
            public final void a(mxb mxbVar, RectF rectF) {
                byte b22 = b2;
                mxbVar.b = true;
            }

            @Override // yu5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        qx1 qx1Var2 = this.b.s0;
                        if (qx1Var2.E0.f1() && qx1Var2.E0.getOverScrollMode() != 2) {
                            qx1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            qx1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = qx1Var2.E0.getChildCount();
                                ot1 ot1Var = qx1Var2.E0;
                                if (i >= childCount) {
                                    ot1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = ot1Var.getChildAt(i);
                                    if (!qx1Var2.ib(childAt, rectF)) {
                                        if (childAt instanceof vf2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            vf2 vf2Var = (vf2) childAt;
                                            if (vf2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, vf2Var.c0);
                                                vf2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            qx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (vf2Var.t2()) {
                                                canvas.save();
                                                canvas.translate(vf2Var.getX(), vf2Var.getY());
                                                vf2Var.k1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof yn1;
                                            ot1 ot1Var2 = qx1Var2.E0;
                                            if (z) {
                                                ot1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((yn1) childAt).G(canvas);
                                                canvas.restore();
                                            } else {
                                                ot1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        dw1 dw1Var = this.b;
                        qx1 qx1Var3 = dw1Var.s0;
                        RectF rectF2 = dw1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, dw1Var.getWidth(), dw1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = qx1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, fqd.k0(fqd.q1(f * 0.85f, qx1Var3.getThemedColor(fqd.X5))));
                            }
                            rn0.b(dw1Var.j0, canvas, rectF, qx1Var3.E0, dw1Var, i2);
                            cw cwVar = qx1Var3.e4;
                            if (cwVar != null) {
                                rn0.b(cwVar, canvas, rectF, cwVar, dw1Var, i3);
                            }
                            yt1 yt1Var = qx1Var3.J1;
                            if (yt1Var != null && yt1Var.getVisibility() == 0) {
                                int childCount2 = qx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = qx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof zx1) && childAt2.getVisibility() == 0) {
                                        dw1 dw1Var2 = ((zx1) childAt2).a.q1;
                                        rn0.a(dw1Var2.k0, canvas, rectF, dw1Var2, dw1Var);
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
        this.L = new cw1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        qx1 qx1Var = this.s0;
        qx1Var.q1.setTranslationY(f);
        aVar = ((e) qx1Var).actionBar;
        aVar.setTranslationY(0.0f);
        vu1 vu1Var = qx1Var.fc;
        if (vu1Var != null) {
            vu1Var.setTranslationY(qx1Var.H1 != null ? r2.getCurrentHeight() : 0);
        }
        ls5 ls5Var = qx1Var.P1;
        if (ls5Var != null) {
            ls5Var.setTranslationY(0.0f);
        }
        ls5 ls5Var2 = qx1Var.O1;
        if (ls5Var2 != null) {
            ls5Var2.setTranslationY(0.0f);
        }
        qx1Var.j1.setTranslationY(0.0f);
        qx1Var.V.setTranslationY(0.0f);
        qx1Var.ca = 0.0f;
        qx1Var.q1.setBackgroundTranslation(0);
        s sVar = qx1Var.u3;
        if (sVar != null) {
            sVar.A0 = 0.0f;
            sVar.f0();
        }
        xa1 xa1Var = qx1Var.R2;
        if (xa1Var != null) {
            tn0 tn0Var = (tn0) xa1Var.b;
            tn0Var.u = 0.0f;
            tn0Var.d.invalidate();
        }
        qx1Var.setFragmentPanTranslationOffset(0);
        qx1Var.W7();
    }

    @Override // c5b
    public final boolean H() {
        return false;
    }

    @Override // c5b
    public final boolean I() {
        return false;
    }

    @Override // c5b
    public final int J() {
        y61 y61Var = this.s0.c2;
        if (y61Var == null || !y61Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // c5b
    public final void M(Drawable drawable) {
        qx1 qx1Var = this.s0;
        r0f r0fVar = qx1Var.c0;
        va5 c = r0fVar.c(drawable);
        float B = an.B(r0fVar.b(c));
        float B2 = an.B(r0fVar.a(c));
        qx1Var.Nc = B <= 0.721f;
        qx1Var.Oc = B2 <= 0.9f;
        qx1Var.R.a = c;
        eb5 eb5Var = qx1Var.N;
        if (eb5Var != null) {
            Iterator it = eb5Var.w.iterator();
            while (it.hasNext()) {
                co0 co0Var = ((eo0) it.next()).k0;
                if (co0Var != null) {
                    co0Var.h = true;
                }
            }
        }
        eb5 eb5Var2 = qx1Var.O;
        if (eb5Var2 != null) {
            Iterator it2 = eb5Var2.w.iterator();
            while (it2.hasNext()) {
                co0 co0Var2 = ((eo0) it2.next()).k0;
                if (co0Var2 != null) {
                    co0Var2.h = true;
                }
            }
        }
        h22 h22Var = qx1Var.d0;
        if (h22Var != null) {
            h22Var.setOverlayColor(pwa.B0 ? qx1Var.getThemedColor(fqd.pa) : 0);
            qx1Var.d0.invalidate();
        }
        vd2 vd2Var = qx1Var.Y;
        if (vd2Var != null) {
            vd2Var.invalidate();
        }
        qx1Var.q1.invalidate();
        Iterator it3 = qx1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        qx1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, vf2 vf2Var, int i) {
        int save = canvas.save();
        qx1 qx1Var = this.s0;
        float x = vf2Var.getX() + qx1Var.E0.getLeft();
        float y = vf2Var.getY() + qx1Var.E0.getY() + vf2Var.getPaddingTop();
        float alpha = vf2Var.a() ? vf2Var.getAlpha() : 1.0f;
        canvas.clipRect(qx1Var.E0.getLeft(), f, qx1Var.E0.getRight(), ((((qx1Var.E0.getY() + qx1Var.E0.getMeasuredHeight()) - qx1Var.kb) - qx1Var.w.e()) - qx1Var.Jd) - an.M(9.0f));
        canvas.translate(x, y);
        vf2Var.setInvalidatesParent(true);
        if (i == 0) {
            vf2Var.C1(alpha, canvas, true);
        } else if (i == 1) {
            vf2Var.j1(canvas, alpha);
        } else if (i == 2) {
            vf2Var.R0(alpha, canvas, vf2Var.getCurrentPosition() != null && (vf2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = vf2Var.getCurrentPosition() != null && (vf2Var.getCurrentPosition().l & 1) == 0;
            vf2Var.W0(canvas, alpha);
            if (!z) {
                vf2Var.s1(canvas, alpha, null);
            }
        } else if (i == 4 && ((vf2Var.getCurrentPosition() == null || (vf2Var.getCurrentPosition().l & 1) != 0) && qx1Var.l9 != null)) {
            float f2 = (qx1Var.g9 * qx1Var.j9) / 0.2f;
            canvas.save();
            vf2Var.x1(canvas, qx1Var.l9, f2, qx1Var.h9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            vf2Var.y1(this, canvas, qx1Var.m9, qx1Var.l9, f2);
            canvas.restore();
        }
        vf2Var.setInvalidatesParent(false);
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
        xa1 xa1Var;
        a aVar;
        hh7 hh7Var;
        boolean z;
        boolean z2;
        gu1 gu1Var;
        hh7 hh7Var2;
        s sVar;
        a aVar2;
        a aVar3;
        qx1 qx1Var = this.s0;
        boolean z3 = false;
        if ((qx1Var.i9 == null && qx1Var.va.a.size() <= 0) || (view != qx1Var.C1 && view != qx1Var.q3 && view != qx1Var.r3 && view != qx1Var.S9 && view != qx1Var.Ga && view != qx1Var.x2 && view != null && view != qx1Var.R3 && view != qx1Var.S3)) {
            if ((view != qx1Var.R3 || !PhotoViewer.s0().W0()) && (!qx1Var.Ba || view != qx1Var.E0)) {
                if (qx1Var.Ta) {
                    aVar3 = ((e) qx1Var).actionBar;
                }
                if (view != qx1Var.u3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (xa1Var = qx1Var.R2) != null && xa1Var.a() && qx1Var.R2.getTag() != null) {
                            aVar = ((e) qx1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        hh7Var = MediaController.x().y0;
                        if (hh7Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == qx1Var.Q8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) qx1Var).actionBar;
                    } else {
                        if (view != qx1Var.E0) {
                            if (view != qx1Var.Y) {
                            }
                        }
                        hh7Var = MediaController.x().y0;
                        if (hh7Var == null && hh7Var.T == 0) {
                            z = hh7Var.s4();
                            if (z || hh7.X4(hh7Var.k)) {
                                z2 = true;
                                if (view == qx1Var.Q8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-qx1Var.wa) - (qx1Var.Da != 0.0f ? (qx1Var.E0.getMeasuredHeight() - qx1Var.wa) * qx1Var.Da : 0.0f));
                                    if (hh7Var != null && hh7Var.D == 5) {
                                        if (fqd.e3 != null && qx1Var.S8.d) {
                                            int g3 = an.g3(qx1Var.p8(), pwa.B0);
                                            int x = ((int) view.getX()) - an.M(3.0f);
                                            int y = ((int) view.getY()) - an.M(2.0f);
                                            canvas.save();
                                            canvas.scale(qx1Var.Q8.getScaleX(), qx1Var.Q8.getScaleY(), view.getX(), view.getY());
                                            fqd.e3.setAlpha(q28.d4);
                                            TLRPC.Document I0 = hh7Var.I0();
                                            h6a V1 = I0 != null ? hh7Var.V1(g6a.a(I0.id)) : null;
                                            if (V1 != null) {
                                                h5a h5aVar = qx1Var.T8;
                                                if (h5aVar == null) {
                                                    h5aVar = new h5a();
                                                    qx1Var.T8 = h5aVar;
                                                }
                                                h5aVar.f(V1, Math.max(0L, MediaController.x().A(hh7Var)));
                                                fqd.e3.a(canvas, qx1Var.T8.d(view.getX(), view.getY(), g3, an.M(1.0f)));
                                            } else {
                                                fqd.e3.setBounds(x, y, an.M(6.0f) + x + g3, an.M(6.0f) + g3 + y);
                                                fqd.e3.draw(canvas);
                                            }
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-an.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == qx1Var.Y && (sVar = qx1Var.u3) != null && sVar.getVisibility() == 0) {
                                    super.drawChild(canvas, qx1Var.u3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == qx1Var.E0 && hh7Var.D != 5 && (gu1Var = qx1Var.Q8) != null && gu1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-qx1Var.wa) - (qx1Var.Da != 0.0f ? (qx1Var.E0.getMeasuredHeight() - qx1Var.wa) * qx1Var.Da : 0.0f)) + qx1Var.xa);
                                    super.drawChild(canvas, qx1Var.Q8, j);
                                    if (qx1Var.R8 != null) {
                                        canvas.save();
                                        canvas.translate(qx1Var.R8.getX(), qx1Var.E0.getY() + qx1Var.R8.getTop());
                                        vf2 vf2Var = qx1Var.R8;
                                        if (z) {
                                            vf2Var.v1(canvas);
                                            invalidate();
                                            qx1Var.R8.invalidate();
                                        } else {
                                            vf2Var.l1(canvas);
                                            vf2 vf2Var2 = qx1Var.R8;
                                            if (!vf2Var2.ba && ((hh7Var2 = vf2Var2.W5) == null || hh7Var2.D != 27)) {
                                                vf2Var2.C1(vf2Var2.getAlpha(), canvas, true);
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
                        if (view == qx1Var.Q8) {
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
        qx1 qx1Var = this.s0;
        return view == qx1Var.R2 || view == qx1Var.J1 || view == qx1Var.S9 || view == qx1Var.d0 || view == qx1Var.d4 || view == qx1Var.r0 || (view instanceof x3b);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        qx1 qx1Var = this.s0;
        du1 du1Var = qx1Var.e0;
        if (du1Var == null || view != du1Var.q0) {
            super.addView(view, i, layoutParams);
        } else {
            h22 h22Var = qx1Var.d0;
            int indexOfChild = h22Var != null ? indexOfChild(h22Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        du1 du1Var2 = qx1Var.e0;
        if (du1Var2 != null && view == du1Var2.q0) {
            ur0 ur0Var = (ur0) view;
            ur0Var.setBackgroundDrawable(qx1Var.P.c(ur0Var.c, qx1Var.I, false));
        }
        du1 du1Var3 = qx1Var.e0;
        if (du1Var3 == null || view != (lVar = du1Var3.G2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(qx1Var.P);
    }

    /* JADX WARN: Code restructure failed: missing block: B:295:0x06bb, code lost:
    
        if (r0.getTransitionParams().x0 != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0700, code lost:
    
        if ((r5 & 1) != 0) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x06c8, code lost:
    
        if (r7.c != 0) goto L248;
     */
    /* JADX WARN: Removed duplicated region for block: B:243:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x070b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x081b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0a5a  */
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
        dw1 dw1Var;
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
        yn1 yn1Var;
        ch7 ch7Var;
        vf2 vf2Var;
        zg7 zg7Var;
        ch7 ch7Var2;
        int i3;
        View view;
        int i4;
        ArrayList arrayList5;
        vf2 vf2Var2;
        ArrayList arrayList6;
        d00 d00Var;
        Integer num;
        float f6;
        float f7;
        boolean z;
        vt1 vt1Var;
        float f8;
        float f9;
        du1 du1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        View view2;
        float f14;
        float f15;
        float f16;
        zg7 zg7Var2;
        Integer num2;
        float f17;
        float f18;
        dw1 dw1Var2;
        ll9 ll9Var;
        yn1 yn1Var2;
        float f19;
        float f20;
        float f21;
        View view3;
        Canvas canvas5;
        float f22;
        float f23;
        float f24;
        float f25;
        m02 m02Var;
        vf2 vf2Var3;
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
        qt1 qt1Var;
        dw1 dw1Var3 = this;
        qx1 qx1Var = dw1Var3.s0;
        d00 d00Var2 = qx1Var.w;
        ArrayList arrayList7 = qx1Var.K6;
        qx1Var.e0.A3();
        qx1Var.hd();
        if (qx1Var.ab || ((qt1Var = qx1Var.F0) != null && qt1Var.k())) {
            qx1Var.ab = false;
            qx1Var.vd();
        }
        qx1Var.Od(false, false);
        qx1Var.xd();
        ls5 ls5Var = qx1Var.z2;
        if (ls5Var != null && ls5Var.c0) {
            ls5Var.B();
        }
        ls5 ls5Var2 = qx1Var.B2;
        if (ls5Var2 != null && ls5Var2.c0) {
            ls5Var2.B();
        }
        float f28 = 0.2f;
        float f29 = 2.0f;
        if (qx1Var.Ta) {
            aVar10 = ((e) qx1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), dw1Var3.getMeasuredWidth(), dw1Var3.getMeasuredHeight(), (int) (qx1Var.Ua * 255.0f), 31);
            float f30 = (qx1Var.Ua * 0.2f) + 0.8f;
            canvas2.scale(f30, f30, dw1Var3.getMeasuredWidth() / 2.0f, dw1Var3.getMeasuredHeight() / 2.0f);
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
            vf2 vf2Var4 = (vf2) arrayList7.get(i7);
            dh7 dh7Var = vf2Var4.getMessageObject().N1;
            if (dh7Var != null) {
                canvas2.save();
                aVar7 = ((e) qx1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) qx1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) qx1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    ou1 ou1Var = qx1Var.H1;
                    int currentHeight = measuredHeight + (ou1Var != null ? ou1Var.getCurrentHeight() : 0);
                    bu1 bu1Var = qx1Var.I1;
                    int currentHeight2 = currentHeight + (bu1Var != null ? bu1Var.getCurrentHeight() : 0);
                    z3 = ((e) qx1Var).inPreviewMode;
                    i5 = currentHeight2 + (z3 ? an.m : 0);
                } else {
                    i5 = 0;
                }
                f26 = f29;
                f27 = f28;
                canvas2.clipRect(0.0f, i5 + qx1Var.Z9, dw1Var3.getWidth(), dw1Var3.getHeight());
                ImageReceiver photoImage = vf2Var4.getPhotoImage();
                vf2Var4.getLocationInWindow(an.R);
                int topViewEnterProgress = (int) ((qx1Var.e0.getTopViewEnterProgress() * an.M(48.0f)) + ((int) dd9.d(1.0f, dh7Var.g, vf2Var4.getTranslationY(), r9[1])));
                boolean z4 = dh7Var.h;
                float f31 = dh7Var.e;
                float f32 = dh7Var.b;
                float f33 = topViewEnterProgress;
                if (z4) {
                    canvas2.translate(f31, an.V1(f32, f33, dh7Var.g));
                } else {
                    canvas2.translate(f31, an.V1(f32, photoImage.r() + f33, dh7Var.g));
                }
                float f34 = dh7Var.d;
                canvas2.scale(f34, f34);
                if (!dh7Var.h) {
                    canvas2.translate(-photoImage.q(), -photoImage.r());
                }
                vf2Var4.setTimeAlpha(dh7Var.f);
                vf2Var4.draw(canvas2);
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
        if (qx1Var.l9 == null || qx1Var.i9 == null) {
            if (qx1Var.c9 != null) {
                qx1Var.d9.reset();
                float measuredWidth = dw1Var3.getMeasuredWidth() / qx1Var.a9.getWidth();
                qx1Var.d9.postScale(measuredWidth, measuredWidth);
                qx1Var.b9.setLocalMatrix(qx1Var.d9);
                qx1Var.c9.setAlpha((int) (qx1Var.k9 * 255.0f));
                if (qx1Var.c9.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, dw1Var3.getMeasuredWidth(), dw1Var3.getMeasuredHeight(), qx1Var.c9);
                }
            } else {
                qx1Var.e9.setAlpha((int) (qx1Var.g9 * 255.0f * (qx1Var.i9 != null ? qx1Var.j9 : 1.0f)));
                if (qx1Var.e9.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, dw1Var3.getMeasuredWidth(), dw1Var3.getMeasuredHeight(), qx1Var.e9);
                }
            }
        }
        if (qx1Var.l9 != null && qx1Var.n9) {
            dw1Var3.invalidate();
        }
        View view4 = qx1Var.i9;
        if (view4 != null) {
            if (view4 == qx1Var.C1) {
                float f37 = qx1Var.j9;
                if (f37 < 1.0f) {
                    qx1Var.e9.setAlpha((int) ((1.0f - f37) * qx1Var.g9 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, dw1Var3.getMeasuredWidth(), dw1Var3.getMeasuredHeight(), qx1Var.e9);
                } else {
                    canvas3 = canvas;
                }
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (qx1Var.j9 < 1.0f) {
                    canvas3 = canvas;
                    canvas3.saveLayerAlpha(qx1Var.i9.getLeft(), qx1Var.i9.getTop(), qx1Var.i9.getRight(), qx1Var.i9.getBottom(), (int) (qx1Var.j9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                }
                canvas3.translate(qx1Var.i9.getLeft(), qx1Var.i9.getTop());
                View view5 = qx1Var.i9;
                aVar6 = ((e) qx1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(qx1Var.i9.getX() - qx1Var.i9.getLeft(), 0.0f);
                    float measuredWidth2 = qx1Var.i9.getMeasuredWidth() / f35;
                    float measuredHeight2 = qx1Var.i9.getMeasuredHeight() / f35;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, qx1Var.f9);
                }
                qx1Var.i9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f38 = qx1Var.j9;
                if (f38 < 1.0f) {
                    qx1Var.e9.setAlpha((int) ((1.0f - f38) * qx1Var.g9 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, dw1Var3.getMeasuredWidth(), dw1Var3.getMeasuredHeight(), qx1Var.e9);
                }
            } else {
                canvas3 = canvas;
                float y = ((qx1Var.E0.getY() + qx1Var.Y9) - qx1Var.aa) - an.M(4.0f);
                View view6 = qx1Var.i9;
                ch7 currentMessagesGroup = view6 instanceof vf2 ? ((vf2) view6).getCurrentMessagesGroup() : null;
                int childCount = qx1Var.E0.getChildCount();
                int i8 = 0;
                boolean z5 = false;
                while (true) {
                    arrayList = dw1Var3.f0;
                    f4 = 20.0f;
                    arrayList2 = dw1Var3.e0;
                    arrayList3 = dw1Var3.d0;
                    f3 = f2;
                    arrayList4 = dw1Var3.g0;
                    if (i8 >= childCount) {
                        break;
                    }
                    View childAt = qx1Var.E0.getChildAt(i8);
                    if (childAt instanceof vf2) {
                        vf2Var = (vf2) childAt;
                        ch7Var = vf2Var.getCurrentMessagesGroup();
                        zg7Var = vf2Var.getCurrentPosition();
                        yn1Var = null;
                    } else {
                        yn1Var = childAt instanceof yn1 ? (yn1) childAt : null;
                        ch7Var = null;
                        vf2Var = null;
                        zg7Var = null;
                    }
                    float f39 = y;
                    if ((childAt == qx1Var.i9 || (currentMessagesGroup != null && currentMessagesGroup == ch7Var)) && childAt.getAlpha() != f3) {
                        if (z5 || vf2Var == null || currentMessagesGroup == null) {
                            ch7Var2 = currentMessagesGroup;
                            i3 = childCount;
                            view = childAt;
                            i4 = i8;
                            arrayList5 = arrayList;
                            vf2Var2 = vf2Var;
                            arrayList6 = arrayList4;
                            d00Var = d00Var2;
                            num = null;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            bh7 bh7Var = currentMessagesGroup.m;
                            ch7Var2 = currentMessagesGroup;
                            vf2 vf2Var5 = bh7Var.m;
                            i3 = childCount;
                            if (vf2Var5 != null) {
                                float Y1 = vf2Var5.Y1(true);
                                float f40 = bh7Var.a + Y1 + bh7Var.e;
                                float f41 = bh7Var.b + bh7Var.f;
                                float f42 = bh7Var.c + Y1 + bh7Var.g;
                                float f43 = f41;
                                float f44 = bh7Var.d + bh7Var.h;
                                if (!bh7Var.j) {
                                    f43 = bh7Var.m.getTranslationY() + f43;
                                    f44 = bh7Var.m.getTranslationY() + f44;
                                }
                                float M = f43 < (qx1Var.Y9 - ((float) qx1Var.aa)) - ((float) an.M(20.0f)) ? (qx1Var.Y9 - qx1Var.aa) - an.M(20.0f) : f43;
                                view = childAt;
                                float M2 = f44 > ((float) (an.M(20.0f) + qx1Var.E0.getMeasuredHeight())) ? an.M(20.0f) + qx1Var.E0.getMeasuredHeight() : f44;
                                i4 = i8;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= size2) {
                                        vf2Var3 = vf2Var;
                                        z2 = true;
                                        break;
                                    }
                                    int i10 = size2;
                                    hh7 hh7Var = (hh7) arrayList8.get(i9);
                                    ArrayList arrayList9 = arrayList8;
                                    int i11 = i9;
                                    if (qx1Var.t6[hh7.E0(hh7Var.k) == qx1Var.q6 ? (char) 0 : (char) 1].indexOfKey(hh7Var.i1()) < 0) {
                                        vf2Var3 = vf2Var;
                                        z2 = false;
                                        break;
                                    } else {
                                        i9 = i11 + 1;
                                        arrayList8 = arrayList9;
                                        size2 = i10;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - d00Var2.e()) - qx1Var.Jd) - an.M(9.0f);
                                vt1 vt1Var2 = qx1Var.b2;
                                float d = measuredHeight3 - (vt1Var2 != null ? vt1Var2.d() : f3);
                                vt1 vt1Var3 = qx1Var.b2;
                                canvas3.clipRect(f3, f39 + (vt1Var3 != null ? vt1Var3.e() : f3), getMeasuredWidth(), d);
                                canvas3.translate(f3, qx1Var.E0.getY());
                                boolean z6 = bh7Var.k;
                                boolean z7 = bh7Var.l;
                                arrayList6 = arrayList4;
                                d00Var = d00Var2;
                                vf2Var2 = vf2Var3;
                                num = null;
                                f6 = 1.0f;
                                bh7Var.m.L0(canvas, (int) f40, (int) M, (int) f42, (int) M2, z6, z7, z2, 0);
                                canvas.restore();
                                z = true;
                                if (vf2Var2 != null && vf2Var2.getPhotoImage().E()) {
                                    invalidate();
                                }
                                float left = qx1Var.E0.getLeft();
                                float right = qx1Var.E0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - d00Var.e()) - qx1Var.Jd) - qx1Var.C7(v3e.c)) - an.M(f7);
                                vt1Var = qx1Var.b2;
                                if (vt1Var == null) {
                                    float max = Math.max(0.0f, vt1Var.e());
                                    f9 = Math.max(0.0f, qx1Var.b2.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                du1Var = qx1Var.e0;
                                if (du1Var != null && (m02Var = du1Var.q0) != null) {
                                    f9 = Math.max(f9, !m02Var.f ? 0.0f : Math.max(0.0f, m02Var.getMeasuredHeight() - (m02Var.c.getTranslationY() + m02Var.e)));
                                }
                                float f45 = f39 + f8;
                                float f46 = measuredHeight4 - f9;
                                if (vf2Var2 != null || !vf2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + qx1Var.E0.getLeft());
                                    f45 = Math.max(f45, view.getY() + qx1Var.E0.getY());
                                    right = Math.min(right, view.getX() + qx1Var.E0.getLeft() + view.getMeasuredWidth());
                                    f46 = Math.min(f46, view.getY() + qx1Var.E0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f46;
                                f11 = f45;
                                float f47 = right;
                                float max2 = Math.max(left, qx1Var.x7());
                                if (f11 >= f10) {
                                    float alpha = view.getAlpha();
                                    if (vf2Var2 != null && ch7Var2 == null && qx1.c8(vf2Var2)) {
                                        alpha *= Utilities.l(qx1Var.k9);
                                    }
                                    if (alpha != f6) {
                                        int i12 = (int) (alpha * 255.0f);
                                        canvas4 = canvas;
                                        canvas4.saveLayerAlpha(max2, f11, f47, f10, i12, 31);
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
                                    if (vf2Var2 != null) {
                                        vf2Var2.setInvalidatesParent(true);
                                        vf2Var2.setScrimReaction(qx1Var.l9);
                                    } else if (yn1Var != null) {
                                        yn1Var.setInvalidatesParent(true);
                                        yn1Var.setScrimReaction(qx1Var.l9);
                                    }
                                    canvas4.clipRect(f15, f25, f16, f13);
                                    canvas4.translate(view.getX() + qx1Var.E0.getLeft(), view.getY() + qx1Var.E0.getY());
                                    if (vf2Var2 != null && ch7Var2 == null && vf2Var2.M0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, vf2Var2.getPaddingTop());
                                        vf2Var2.N0(canvas4, true, false);
                                        canvas4.restore();
                                    }
                                    if (vf2Var2 != null && ch7Var2 == null) {
                                        vf2Var2.d1(canvas4, qx1Var.k9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (vf2Var2 == null || !vf2Var2.t2()) {
                                        f12 = f25;
                                        f14 = 0.0f;
                                    } else {
                                        canvas4.save();
                                        f12 = f25;
                                        f14 = 0.0f;
                                        canvas4.translate(0.0f, vf2Var2.getPaddingTop());
                                        vf2Var2.k1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (yn1Var != null) {
                                        yn1Var.G(canvas4);
                                    }
                                    canvas4.restore();
                                    if (vf2Var2 != null) {
                                        vf2Var2.setInvalidatesParent(false);
                                        vf2Var2.setScrimReaction(num);
                                    } else if (yn1Var != null) {
                                        yn1Var.setInvalidatesParent(false);
                                        yn1Var.setScrimReaction(num);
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
                                zg7Var2 = zg7Var;
                                if (zg7Var2 != null) {
                                    if (vf2Var2 != null) {
                                    }
                                    num2 = qx1Var.l9;
                                    if (num2 == null && vf2Var2 != null && ch7Var2 == null) {
                                        if (qx1Var.c9 != null) {
                                            qx1Var.d9.reset();
                                            float measuredWidth3 = getMeasuredWidth() / qx1Var.a9.getWidth();
                                            qx1Var.d9.postScale(measuredWidth3, measuredWidth3);
                                            qx1Var.b9.setLocalMatrix(qx1Var.d9);
                                            qx1Var.c9.setAlpha((int) (qx1Var.k9 * 255.0f));
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), qx1Var.c9);
                                        } else {
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            qx1Var.e9.setAlpha((int) (qx1Var.g9 * 255.0f * qx1Var.j9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), qx1Var.e9);
                                        }
                                        if (f11 < f10) {
                                            float f48 = (qx1Var.g9 * qx1Var.j9) / f36;
                                            float alpha2 = view3.getAlpha() * qx1Var.j9;
                                            if (alpha2 < f6) {
                                                int i13 = (int) (alpha2 * 255.0f);
                                                f22 = f14;
                                                canvas5 = canvas;
                                                f23 = f13;
                                                float f49 = f12;
                                                canvas5.saveLayerAlpha(f21, f49, f20, f23, i13, 31);
                                                f24 = f49;
                                            } else {
                                                canvas5 = canvas;
                                                f22 = f14;
                                                f23 = f13;
                                                f24 = f12;
                                                canvas5.save();
                                            }
                                            canvas5.clipRect(f21, f24, f20, f23);
                                            canvas5.translate(view3.getX() + qx1Var.E0.getLeft(), view3.getY() + qx1Var.E0.getY() + view3.getPaddingTop());
                                            vf2Var2.x1(canvas5, qx1Var.l9, f48, qx1Var.h9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + qx1Var.E0.getLeft(), view3.getY() + qx1Var.E0.getY() + view3.getPaddingTop());
                                            f17 = f22;
                                            f18 = f39;
                                            vf2Var2.y1(this, canvas5, qx1Var.m9, qx1Var.l9, f48);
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
                                        if (num2 != null && yn1Var != null) {
                                            ll9 ll9Var2 = yn1Var.d0;
                                            if (qx1Var.c9 == null) {
                                                qx1Var.d9.reset();
                                                float measuredWidth4 = getMeasuredWidth() / qx1Var.a9.getWidth();
                                                qx1Var.d9.postScale(measuredWidth4, measuredWidth4);
                                                qx1Var.b9.setLocalMatrix(qx1Var.d9);
                                                qx1Var.c9.setAlpha((int) (qx1Var.k9 * 255.0f));
                                                dw1Var2 = this;
                                                yn1Var2 = yn1Var;
                                                ll9Var = ll9Var2;
                                                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), qx1Var.c9);
                                            } else {
                                                dw1Var2 = this;
                                                ll9Var = ll9Var2;
                                                yn1Var2 = yn1Var;
                                                qx1Var.e9.setAlpha((int) (qx1Var.g9 * 255.0f * qx1Var.j9));
                                                canvas.drawRect(0.0f, 0.0f, dw1Var2.getMeasuredWidth(), dw1Var2.getMeasuredHeight(), qx1Var.e9);
                                            }
                                            if (f11 < f10) {
                                                float f54 = (qx1Var.g9 * qx1Var.j9) / f36;
                                                float alpha3 = view7.getAlpha() * qx1Var.j9;
                                                if (alpha3 < f6) {
                                                    canvas.saveLayerAlpha(f51, f53, f50, f52, (int) (alpha3 * 255.0f), 31);
                                                    f52 = f52;
                                                    f19 = f53;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f19 = f53;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f51, f19, f50, f52);
                                                canvas3.translate(view7.getX() + qx1Var.E0.getLeft(), view7.getY() + qx1Var.E0.getY() + view7.getPaddingTop());
                                                Integer num3 = qx1Var.l9;
                                                boolean z8 = qx1Var.h9;
                                                ll9Var.getClass();
                                                yn1 yn1Var3 = yn1Var2;
                                                yn1Var3.d0(f17, f17);
                                                ll9 ll9Var3 = ll9Var;
                                                ll9Var3.A = f54;
                                                ll9Var3.B = z8;
                                                ll9Var3.d(canvas3, yn1Var3.A0.c, num3);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + qx1Var.E0.getLeft(), view7.getY() + qx1Var.E0.getY() + view7.getPaddingTop());
                                                int i14 = qx1Var.m9;
                                                Integer num4 = qx1Var.l9;
                                                ll9Var3.getClass();
                                                yn1Var3.d0(f17, f17);
                                                ll9Var3.A = f54;
                                                ll9Var3.f(dw1Var2, canvas3, i14, num4);
                                                canvas3.restore();
                                            }
                                            canvas3 = canvas;
                                        }
                                    }
                                    dw1Var2 = this;
                                    canvas3 = canvas;
                                } else if (!zg7Var2.h) {
                                    if (zg7Var2.a == 0) {
                                    }
                                    if (zg7Var2 != null || (zg7Var2.l & vf2Var2.x()) != 0) {
                                        arrayList5.add(vf2Var2);
                                    }
                                    if (zg7Var2 != null) {
                                        int i15 = zg7Var2.l;
                                        if ((i15 & 8) != 0) {
                                        }
                                        num2 = qx1Var.l9;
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
                                            ll9 ll9Var22 = yn1Var.d0;
                                            if (qx1Var.c9 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                            canvas3 = canvas;
                                        }
                                        dw1Var2 = this;
                                        canvas3 = canvas;
                                    }
                                    arrayList6.add(vf2Var2);
                                    num2 = qx1Var.l9;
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
                                    dw1Var2 = this;
                                    canvas3 = canvas;
                                }
                                if (zg7Var2 != null || zg7Var2.h) {
                                    arrayList3.add(vf2Var2);
                                }
                                if (zg7Var2 != null || (zg7Var2.a == 0 && zg7Var2.c == 0 && vf2Var2.s2())) {
                                    arrayList2.add(vf2Var2);
                                }
                                if (zg7Var2 != null) {
                                }
                                arrayList5.add(vf2Var2);
                                if (zg7Var2 != null) {
                                }
                                arrayList6.add(vf2Var2);
                                num2 = qx1Var.l9;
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
                                dw1Var2 = this;
                                canvas3 = canvas;
                            } else {
                                view = childAt;
                                i4 = i8;
                                arrayList5 = arrayList;
                                vf2Var2 = vf2Var;
                                arrayList6 = arrayList4;
                                d00Var = d00Var2;
                                num = null;
                                f6 = 1.0f;
                            }
                        }
                        z = z5;
                        if (vf2Var2 != null) {
                            invalidate();
                        }
                        float left2 = qx1Var.E0.getLeft();
                        float right2 = qx1Var.E0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - d00Var.e()) - qx1Var.Jd) - qx1Var.C7(v3e.c)) - an.M(f7);
                        vt1Var = qx1Var.b2;
                        if (vt1Var == null) {
                        }
                        du1Var = qx1Var.e0;
                        if (du1Var != null) {
                            f9 = Math.max(f9, !m02Var.f ? 0.0f : Math.max(0.0f, m02Var.getMeasuredHeight() - (m02Var.c.getTranslationY() + m02Var.e)));
                        }
                        float f452 = f39 + f8;
                        float f462 = measuredHeight42 - f9;
                        if (vf2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + qx1Var.E0.getLeft());
                        f452 = Math.max(f452, view.getY() + qx1Var.E0.getY());
                        right2 = Math.min(right2, view.getX() + qx1Var.E0.getLeft() + view.getMeasuredWidth());
                        f462 = Math.min(f462, view.getY() + qx1Var.E0.getY() + view.getMeasuredHeight());
                        f10 = f462;
                        f11 = f452;
                        float f472 = right2;
                        float max22 = Math.max(left2, qx1Var.x7());
                        if (f11 >= f10) {
                        }
                        zg7Var2 = zg7Var;
                        if (zg7Var2 != null) {
                        }
                        if (zg7Var2 != null) {
                        }
                        arrayList3.add(vf2Var2);
                        if (zg7Var2 != null) {
                        }
                        arrayList2.add(vf2Var2);
                        if (zg7Var2 != null) {
                        }
                        arrayList5.add(vf2Var2);
                        if (zg7Var2 != null) {
                        }
                        arrayList6.add(vf2Var2);
                        num2 = qx1Var.l9;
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
                        dw1Var2 = this;
                        canvas3 = canvas;
                    } else {
                        f6 = 1.0f;
                        ch7Var2 = currentMessagesGroup;
                        i3 = childCount;
                        i4 = i8;
                        z = z5;
                        d00Var = d00Var2;
                        f17 = f3;
                        f18 = f39;
                        dw1Var2 = this;
                    }
                    i8 = i4 + 1;
                    y = f18;
                    dw1Var3 = dw1Var2;
                    d00Var2 = d00Var;
                    f = f6;
                    currentMessagesGroup = ch7Var2;
                    childCount = i3;
                    f2 = f17;
                    z5 = z;
                }
                dw1Var = dw1Var3;
                ch7 ch7Var3 = currentMessagesGroup;
                f5 = f;
                float f55 = y;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i16 = 0; i16 < size3; i16++) {
                        dw1Var.S(canvas3, f55, (vf2) arrayList3.get(i16), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i17 = i2; i17 < size4; i17++) {
                        dw1Var.S(canvas3, f55, (vf2) arrayList2.get(i17), 1);
                    }
                    arrayList2.clear();
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i18 = i2; i18 < size5; i18++) {
                        vf2 vf2Var6 = (vf2) arrayList.get(i18);
                        if (vf2Var6.getCurrentPosition() != null || vf2Var6.getTransitionParams().x0) {
                            dw1Var.S(canvas3, f55, vf2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i19 = i2; i19 < size6; i19++) {
                        vf2 vf2Var7 = (vf2) arrayList4.get(i19);
                        if (vf2Var7.getCurrentPosition() != null || vf2Var7.getTransitionParams().x0) {
                            dw1Var.S(canvas3, f55, vf2Var7, 3);
                        }
                    }
                }
                if (qx1Var.l9 != null && ch7Var3 != null) {
                    if (qx1Var.c9 != null) {
                        qx1Var.d9.reset();
                        float measuredWidth5 = dw1Var.getMeasuredWidth() / qx1Var.a9.getWidth();
                        qx1Var.d9.postScale(measuredWidth5, measuredWidth5);
                        qx1Var.b9.setLocalMatrix(qx1Var.d9);
                        qx1Var.c9.setAlpha((int) (qx1Var.k9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, dw1Var.getMeasuredWidth(), dw1Var.getMeasuredHeight(), qx1Var.c9);
                        canvas3 = canvas;
                    } else {
                        qx1Var.e9.setAlpha((int) (qx1Var.g9 * 255.0f * qx1Var.j9));
                        canvas.drawRect(0.0f, 0.0f, dw1Var.getMeasuredWidth(), dw1Var.getMeasuredHeight(), qx1Var.e9);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i20 = i2; i20 < size7; i20++) {
                        vf2 vf2Var8 = (vf2) arrayList4.get(i20);
                        if (vf2Var8.getCurrentPosition() != null || vf2Var8.getTransitionParams().x0) {
                            dw1Var.S(canvas3, f55, vf2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
                if (qx1Var.l9 == null) {
                    float f56 = qx1Var.j9;
                    if (f56 < f5) {
                        if (qx1Var.c9 != null) {
                            qx1Var.d9.reset();
                            float measuredWidth6 = dw1Var.getMeasuredWidth() / qx1Var.a9.getWidth();
                            qx1Var.d9.postScale(measuredWidth6, measuredWidth6);
                            qx1Var.b9.setLocalMatrix(qx1Var.d9);
                            qx1Var.c9.setAlpha((int) (qx1Var.k9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, dw1Var.getMeasuredWidth(), dw1Var.getMeasuredHeight(), qx1Var.c9);
                            canvas3 = canvas;
                        } else {
                            qx1Var.e9.setAlpha((int) ((f5 - f56) * qx1Var.g9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, dw1Var.getMeasuredWidth(), dw1Var.getMeasuredHeight(), qx1Var.e9);
                            canvas3 = canvas;
                        }
                    }
                }
            }
            dw1Var = dw1Var3;
            f5 = 1.0f;
            f3 = 0.0f;
            f4 = 20.0f;
            if (qx1Var.l9 == null) {
            }
        } else {
            canvas3 = canvas;
            dw1Var = dw1Var3;
            f3 = 0.0f;
            f4 = 20.0f;
        }
        if (qx1Var.i9 != null || qx1Var.va.a.size() > 0) {
            vt1 vt1Var4 = qx1Var.b2;
            if (vt1Var4 == null || vt1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, qx1Var.C1, SystemClock.uptimeMillis());
            }
            ut1 ut1Var = qx1Var.q3;
            if (ut1Var != null && ut1Var.getTag() != null) {
                super.drawChild(canvas3, qx1Var.q3, SystemClock.uptimeMillis());
            }
            tt1 tt1Var = qx1Var.r3;
            if (tt1Var != null && tt1Var.getTag() != null) {
                super.drawChild(canvas3, qx1Var.r3, SystemClock.uptimeMillis());
            }
            gs4 gs4Var = qx1Var.S9;
            if (gs4Var != null) {
                super.drawChild(canvas3, gs4Var, SystemClock.uptimeMillis());
            }
            yh9 yh9Var = qx1Var.Ga;
            if (yh9Var != null) {
                super.drawChild(canvas3, yh9Var, SystemClock.uptimeMillis());
            }
            ls5 ls5Var3 = qx1Var.x2;
            if (ls5Var3 != null) {
                super.drawChild(canvas3, ls5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = qx1Var.R3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, qx1Var.R3, SystemClock.uptimeMillis());
            }
            av1 av1Var = qx1Var.S3;
            if (av1Var != null && av1Var.getVisibility() == 0) {
                super.drawChild(canvas3, qx1Var.S3, SystemClock.uptimeMillis());
            }
            ls5 ls5Var4 = qx1Var.Q1;
            if (ls5Var4 != null && ls5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, qx1Var.Q1, SystemClock.uptimeMillis());
            }
            nv1 nv1Var = qx1Var.U1;
            if (nv1Var != null && nv1Var.getVisibility() == 0) {
                super.drawChild(canvas3, qx1Var.U1, SystemClock.uptimeMillis());
            }
            ls5 ls5Var5 = qx1Var.S1;
            if (ls5Var5 != null && ls5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, qx1Var.S1, SystemClock.uptimeMillis());
            }
            du1 du1Var2 = qx1Var.e0;
            if (du1Var2 != null && du1Var2.P != null) {
                canvas3.save();
                canvas3.translate(qx1Var.e0.P.getX() + qx1Var.e0.getX(), qx1Var.e0.P.getY() + qx1Var.e0.getY());
                qx1Var.e0.P.draw(canvas3);
                canvas3.restore();
            }
        }
        if (qx1Var.Ya > 0 && dw1Var.f < an.M(f4)) {
            int themedColor = qx1Var.getThemedColor(fqd.X5);
            Paint paint = dw1Var.h0;
            if (paint == null) {
                paint = new Paint();
                dw1Var.h0 = paint;
            }
            if (dw1Var.i0 != themedColor) {
                dw1Var.i0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, dw1Var.getMeasuredHeight() - qx1Var.Ya, dw1Var.getMeasuredWidth(), dw1Var.getMeasuredHeight(), dw1Var.h0);
            canvas3 = canvas6;
        }
        dh2 dh2Var = qx1Var.ya;
        if (dh2Var != null && dh2Var.W > f3 && !dh2Var.V) {
            int inputBubbleTop = (int) qx1Var.Y.getInputBubbleTop();
            int inputBubbleBottom = (int) qx1Var.Y.getInputBubbleBottom();
            qx1 qx1Var2 = qx1Var.Ca;
            int i21 = inputBubbleTop - ((int) ((qx1Var2 == null ? f3 : qx1Var2.xa) * qx1Var.Da));
            dh2 dh2Var2 = qx1Var.ya;
            dw1Var.getMeasuredWidth();
            dh2Var2.b(canvas3, i21, inputBubbleBottom);
        }
        if (qx1Var.Ca != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, dw1Var.getMeasuredWidth(), dw1Var.getMeasuredHeight(), (int) (qx1Var.Da * 255.0f), 31);
            canvas3 = canvas;
            qx1Var.Ca.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        qx1Var.gb.e(canvas3);
        if (i6 >= 0) {
            canvas3.restore();
        }
        if (qx1Var.Ta) {
            canvas3.save();
            aVar = ((e) qx1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) qx1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) qx1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) qx1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (qx1Var.Ua * 255.0f), 31);
            aVar5 = ((e) qx1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        qx1 qx1Var = this.s0;
        if (qx1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            qx1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        zu1 zu1Var;
        qx1 qx1Var = this.s0;
        q22 q22Var = qx1Var.g4;
        if (q22Var != null) {
            q22Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (zu1Var = qx1Var.ob) == null || !zu1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        zu1Var.a(true);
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
        lu1 lu1Var;
        ww5 ww5Var;
        ww5 ww5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        qx1 qx1Var = this.s0;
        q22 q22Var = qx1Var.g4;
        if (q22Var != null) {
            q22Var.f();
        }
        if (an.E || qx1Var.isInBubbleMode()) {
            i94 emojiView = qx1Var.e0.getEmojiView();
            du1 du1Var = qx1Var.e0;
            y = emojiView != null ? du1Var.getEmojiView().getY() : du1Var.getY();
        } else {
            y = qx1Var.e0.getY();
        }
        View view = qx1Var.i9;
        if (view != null) {
            aVar = ((e) qx1Var).actionBar;
        }
        du1 du1Var2 = qx1Var.e0;
        if (du1Var2 == null || !du1Var2.r4 || motionEvent.getY() >= y) {
            qx1Var.P9 = motionEvent.getY();
            sod m = qx1Var.D9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!qx1Var.D9.w() || !qx1Var.D9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                yt1 yt1Var = qx1Var.J1;
                if (yt1Var != null) {
                    if (qx1Var.N3 != null) {
                        z = yt1Var.B(motionEvent);
                        if (qx1Var.J1.L) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !qx1Var.D9.w() || (motionEvent.getY() >= qx1Var.E0.getTop() && motionEvent.getY() <= qx1Var.E0.getBottom())) {
                            lu1Var = qx1Var.fb;
                            if (!lu1Var.n) {
                                return lu1Var.h(motionEvent);
                            }
                            lq4 lq4Var = lq4.f;
                            if (lq4Var == null || !lq4Var.a) {
                                if (qx1Var.isInPreviewMode() && qx1Var.sa) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (qx1Var.C1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                fa7 fa7Var = qx1Var.C1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (fa7Var != null) {
                                                    ((ux1) fa7Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = an.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], an.M(56.0f) + i4, an.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        jt1 jt1Var = qx1Var.t1;
                                        if (jt1Var != null) {
                                            jt1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = an.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], qx1Var.t1.getMeasuredWidth() + i5, qx1Var.t1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.m0 = motionEvent.getX();
                                                    this.n0 = motionEvent.getY();
                                                    this.o0 = SystemClock.elapsedRealtime();
                                                    this.p0 = z3;
                                                    jt1 jt1Var2 = qx1Var.t1;
                                                    if (jt1Var2 != null) {
                                                        jt1Var2.l0.c(z3);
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
                                        jt1 jt1Var3 = qx1Var.t1;
                                        if (jt1Var3 != null) {
                                            jt1Var3.l0.c(false);
                                        }
                                        if (this.p0 || (izg.a(this.m0, this.n0, motionEvent.getX(), motionEvent.getY()) < an.M(6.0f) && SystemClock.elapsedRealtime() - this.o0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.p0) {
                                                ww5Var2 = ((e) qx1Var).parentLayout;
                                                qx1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) ww5Var2).S(ProfileActivity.m3(qx1Var.q6));
                                            } else {
                                                ww5Var = ((e) qx1Var).parentLayout;
                                                ((ActionBarLayout) ww5Var).p();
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
                                le0 le0Var = (le0) lq4.p().d;
                                if (le0Var != null) {
                                    le0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (qx1Var.D9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = yt1Var.e;
                        if (yt1Var.L) {
                            yt1Var.M = true;
                            yt1Var.L = false;
                            yt1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                yt1Var.F(view2, yt1Var.H ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            yt1Var.d = 0;
                            yt1Var.c = 1.0f;
                            gne gneVar = yt1Var.Q;
                            if (gneVar != null) {
                                gneVar.g(1.0f, 0, yt1Var.b);
                            }
                            yt1Var.w(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                lu1Var = qx1Var.fb;
                if (!lu1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qx1 qx1Var = this.s0;
        a3e a3eVar = qx1Var.r0;
        float progress = (view == a3eVar || (view != null && (view == this.P || view == this.Q)) || view == qx1Var.d0 || (view instanceof x3b) || a3eVar == null) ? 0.0f : a3eVar.getProgress() * qx1Var.r0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public qx1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(fqd.oa);
        ColorDrawable colorDrawable = this.q0;
        if (colorDrawable != null && this.r0 == themedColor) {
            return colorDrawable;
        }
        ColorDrawable colorDrawable2 = new ColorDrawable(themedColor);
        this.q0 = colorDrawable2;
        this.r0 = themedColor;
        return colorDrawable2;
    }

    @Override // c5b
    public int getKeyboardHeight() {
        if (this.s0.yb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // c5b
    public Drawable getNewDrawable() {
        if (pwa.B0) {
            return getCompactBackground();
        }
        Drawable m = this.s0.Na.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // c5b
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.s0.Na.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ww5 ww5Var;
        ww5 ww5Var2;
        ww5 ww5Var3;
        ot1 ot1Var;
        super.onAttachedToWindow();
        qx1 qx1Var = this.s0;
        if (qx1Var.yb) {
            this.L.b = qx1Var.q1;
        } else {
            ww5Var = ((e) qx1Var).parentLayout;
            if (ww5Var != null) {
                ww5Var2 = ((e) qx1Var).parentLayout;
                if (((ActionBarLayout) ww5Var2).b) {
                    kb kbVar = this.L;
                    ww5Var3 = ((e) qx1Var).parentLayout;
                    kbVar.b = (FrameLayout) ww5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.L.c();
        qx1Var.e0.setAdjustPanLayoutHelper(this.L);
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var != null && ((hh7Var.s4() || hh7.X4(hh7Var.k)) && hh7Var.T == 0 && hh7.E0(hh7Var.k) == qx1Var.q6)) {
            MediaController.x().o0(qx1Var.l6(false), qx1Var.S8, qx1Var.Q8, true);
        }
        dh2 dh2Var = qx1Var.ya;
        if (dh2Var != null) {
            dh2Var.J.H();
            pn pnVar = dh2Var.p0;
            if (pnVar != null && (ot1Var = dh2Var.e0) != null) {
                pnVar.b(ot1Var);
            }
            q28.f(dh2Var.i0).b(dh2Var, 2);
        }
        qx1Var.gb.i();
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ot1 ot1Var;
        super.onDetachedFromWindow();
        this.L.d();
        qx1 qx1Var = this.s0;
        dh2 dh2Var = qx1Var.ya;
        if (dh2Var != null) {
            q28.f(dh2Var.i0).n(dh2Var, 2);
            dh2Var.J.J();
            pn pnVar = dh2Var.p0;
            if (pnVar != null && (ot1Var = dh2Var.e0) != null) {
                pnVar.o(ot1Var);
            }
            dh2Var.U = 0.0f;
            dh2Var.T = 0L;
            qx1Var.ya = null;
        }
        qx1Var.gb.j();
        an.h3(new wd((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        qx1 qx1Var;
        xa1 xa1Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (xa1Var = (qx1Var = this.s0).R2) == null || !xa1Var.a() || qx1Var.R2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Wd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        qx1 qx1Var = this.s0;
        d00 d00Var = qx1Var.w;
        int i12 = (measuredWidth - qx1Var.Vb) - qx1Var.Wb;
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
                int i15 = i14 & q28.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    h = g09.h(i12, measuredWidth2, 2, qx1Var.Vb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = qx1Var.Vb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) qx1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) qx1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) qx1Var).actionBar;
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
                            if (childAt != qx1Var.va && childAt != qx1Var.Ga && childAt != qx1Var.Y && !(childAt instanceof ms5) && childAt != qx1Var.r0) {
                                if (childAt instanceof sod) {
                                    i10 = qx1Var.jb;
                                } else if (childAt == qx1Var.j1) {
                                    aVar3 = ((e) qx1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) qx1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (qx1Var.e0.a1(childAt)) {
                                    if (!an.E) {
                                        z2 = ((e) qx1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = qx1Var.e0.getBottom();
                                        }
                                    }
                                    i9 = qx1Var.e0.getTop() - childAt.getMeasuredHeight();
                                    M = an.M(1.0f);
                                    i9 += M;
                                } else {
                                    du1 du1Var = qx1Var.e0;
                                    if (du1Var != null && (childAt == du1Var.G2 || childAt == du1Var.F2)) {
                                        i9 = g09.C(7.0f, d00Var.e(), i9);
                                        i6 -= an.M(3.0f);
                                    } else if (childAt == qx1Var.P2) {
                                        i9 = g09.C(7.0f, d00Var.e(), i9);
                                    } else if (du1Var != null && childAt == du1Var.i1) {
                                        i9 = g09.C(9.0f, d00Var.e(), i9);
                                    } else if (childAt == qx1Var.E0 || childAt == qx1Var.C0 || childAt == qx1Var.q3 || childAt == qx1Var.r3 || childAt == qx1Var.s3) {
                                        i10 = qx1Var.jb;
                                    } else if (childAt != qx1Var.V) {
                                        aVar = ((e) qx1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (qx1Var.isInPreviewMode()) {
                                                M = an.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == qx1Var.Q8) {
                                            aVar2 = ((e) qx1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != qx1Var.u3 && childAt != qx1Var.v3 && childAt != qx1Var.B0) {
                                            if (childAt instanceof ji7) {
                                                i9 = an.m;
                                            } else if (childAt != qx1Var.Z) {
                                                if (childAt != qx1Var.g4) {
                                                }
                                            }
                                        }
                                    } else if (du1Var.g1()) {
                                        i9 -= an.M(48.0f);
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
                    h = (measuredWidth - qx1Var.Wb) - measuredWidth2;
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
        qx1Var.W7();
        qx1Var.Y7();
        qx1Var.Od(false, false);
        K();
        qx1Var.M5();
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
        p51 p51Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        jt1 jt1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        r6 r6Var;
        a aVar8;
        t7 t7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        qx1 qx1Var = this.s0;
        d00 d00Var = qx1Var.w;
        int i7 = (size - qx1Var.Vb) - qx1Var.Wb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        va5 va5Var = qx1Var.R.a;
        if (va5Var instanceof za5) {
            za5 za5Var = (za5) va5Var;
            za5Var.h = i7;
            za5Var.n = size2;
        }
        int i8 = 0;
        if (this.c0 != i7) {
            qx1Var.Y4 = false;
            this.c0 = makeMeasureSpec;
            z4 = ((e) qx1Var).inPreviewMode;
            if (z4 || (user = qx1Var.f) == null || !user.self) {
                qx1Var.ta = false;
            } else {
                j4b titleTextView = qx1Var.t1.getTitleTextView();
                if (i7 - an.M(152.0f) > an.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !qx1Var.ua;
                    qx1Var.ta = z5;
                    if (!z5 || qx1Var.ua || nee.x(qx1Var.f)) {
                        jt1Var = qx1Var.t1;
                        if (jt1Var != null && jt1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) qx1Var.t1.getLayoutParams()).rightMargin = an.M(qx1Var.k4 != 3 && ((t7Var = qx1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        jt1 jt1Var2 = qx1Var.t1;
                        if (jt1Var2 != null && jt1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) qx1Var.t1.getLayoutParams()).rightMargin = an.M(52.0f);
                        }
                    }
                    if (qx1Var.ta) {
                        t7 t7Var4 = qx1Var.n0;
                        if (t7Var4 != null) {
                            t7Var4.S(40);
                        }
                        t7 t7Var5 = qx1Var.t0;
                        if (t7Var5 != null) {
                            t7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) qx1Var).actionBar;
                        if (!aVar8.r0 && (t7Var3 = qx1Var.t0) != null) {
                            t7Var3.setVisibility(0);
                        }
                        t7 t7Var6 = qx1Var.n0;
                        if (t7Var6 != null) {
                            t7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) qx1Var).actionBar;
                    if (!aVar7.r0 && (r6Var = qx1Var.u0) != null) {
                        r6Var.e((qx1Var.ua || qx1Var.ta) ? 8 : 0);
                    }
                    t7Var2 = qx1Var.n0;
                    if (t7Var2 != null) {
                        TLRPC.UserFull userFull = qx1Var.z8;
                        if (qx1Var.ua) {
                            t7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            t7Var2.S(32);
                        }
                    }
                    qx1Var.Y4 = false;
                } else {
                    qx1Var.ta = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            jt1Var = qx1Var.t1;
            if (jt1Var != null) {
                ((ViewGroup.MarginLayoutParams) qx1Var.t1.getLayoutParams()).rightMargin = an.M(qx1Var.k4 != 3 && ((t7Var = qx1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (qx1Var.ta) {
            }
            aVar7 = ((e) qx1Var).actionBar;
            if (!aVar7.r0) {
                r6Var.e((qx1Var.ua || qx1Var.ta) ? 8 : 0);
            }
            t7Var2 = qx1Var.n0;
            if (t7Var2 != null) {
            }
            qx1Var.Y4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) qx1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) qx1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) qx1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + qx1Var.Xa >= an.M(20.0f);
        if (this.b0 != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (qx1Var.Ya > 0 && keyboardHeight <= an.M(20.0f)) {
            i3 = qx1Var.Ya;
            qx1Var.Xa = i3;
        } else if (keyboardHeight <= an.M(20.0f)) {
            i3 = qx1Var.e0.Z0() ? qx1Var.e0.getEmojiPadding() : 0;
            qx1Var.Xa = i3;
        } else {
            qx1Var.Xa = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + qx1Var.Xa >= an.M(20.0f);
        if (MediaController.x().y0 != null && MediaController.x().y0.s4() && z6 != z7) {
            for (int i9 = 0; i9 < qx1Var.E0.getChildCount(); i9++) {
                View childAt = qx1Var.E0.getChildAt(i9);
                if (childAt instanceof vf2) {
                    hh7 messageObject = ((vf2) childAt).getMessageObject();
                    if (messageObject.s4() && MediaController.x().H(messageObject)) {
                        qx1Var.E0.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0) {
                            qx1Var.G0.h1(U, (int) (((((qx1Var.E0.getMeasuredHeight() - qx1Var.Y9) - qx1Var.kb) + ((this.f + qx1Var.Xa) - r1)) - (z7 ? an.u : an.g3(qx1Var.p8(), pwa.B0))) / 2.0f), false);
                            qx1Var.H0.g(U);
                            this.L.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(qx1Var.e0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) qx1Var).inPreviewMode;
                            if (!z || qx1Var.yb) {
                                this.a0 = 0;
                            } else {
                                this.a0 = qx1Var.e0.getMeasuredHeight();
                            }
                            qx1Var.jb = 0;
                            qx1Var.kb = 0;
                            if (pwa.f() && !qx1Var.yb && qx1Var.L != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = qx1Var.M;
                                qx1Var.jb = i11;
                                qx1Var.kb = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != qx1Var.e0) {
                                    aVar4 = ((e) qx1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == qx1Var.E0 || childAt2 == qx1Var.C0 || (childAt2 instanceof sod)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(an.M(10.0f), qx1Var.jb + size2 + qx1Var.kb), TLObject.FLAG_30));
                                        } else if (childAt2 == qx1Var.V) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = an.M(10.0f);
                                            int i13 = i10 - this.a0;
                                            z3 = ((e) qx1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, an.M((qx1Var.e0.g1() ? 48 : i8) + 2) + (i13 - (z3 ? an.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == qx1Var.u3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            qx1Var.u3.setInternalPadding(an.M(12.0f) + d00Var.e() + ((int) qx1Var.Kd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == qx1Var.v3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - d00Var.e()) - ((int) qx1Var.Kd)) - an.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == qx1Var.j1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (qx1Var.e0.a1(childAt2)) {
                                            f12 f12Var = qx1Var.e0.z2;
                                            if (childAt2 == f12Var && f12Var != null) {
                                                i12 = f12Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) qx1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.a0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, an.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (an.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.a0) + measuredHeight) - an.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, an.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            vt1 vt1Var = qx1Var.b2;
                                            if (childAt2 == vt1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vt1Var.getLayoutParams();
                                                ge7 adapter = qx1Var.b2.getAdapter();
                                                if (adapter.A0 == null || adapter.l0) {
                                                    qx1Var.b2.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    qx1Var.b2.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == qx1Var.D9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + qx1Var.jb;
                                                if (keyboardHeight <= an.M(20.0f) || getLayoutParams().height >= 0 || qx1Var.yb) {
                                                    ew1 ew1Var = qx1Var.D9;
                                                    ew1Var.d0 = 0;
                                                    ew1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    ew1 ew1Var2 = qx1Var.D9;
                                                    ew1Var2.d0 = keyboardHeight;
                                                    ew1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof ji7) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - an.m) - an.n, TLObject.FLAG_30));
                                            } else if (childAt2 == qx1Var.k2) {
                                                aVar5 = ((e) qx1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) qx1Var).actionBar;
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
                            if (qx1Var.X4) {
                                qx1Var.Y4 = true;
                                qx1Var.W7();
                                qx1Var.Y7();
                                qx1Var.X4 = false;
                                ot1 ot1Var = qx1Var.E0;
                                ot1Var.measure(View.MeasureSpec.makeMeasureSpec(ot1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qx1Var.E0.getMeasuredHeight(), TLObject.FLAG_30));
                                qx1Var.Y4 = false;
                            }
                            i5 = qx1Var.S4;
                            if (i5 != -1) {
                                an.h3(new bf((Object) this, i5, (byte) 21));
                                qx1Var.S4 = -1;
                            }
                            p51Var = p51.x;
                            if (p51Var != null && qx1Var.nd != null) {
                                p51Var.l();
                            }
                            qx1Var.l5();
                            this.b0 = size2;
                        }
                    }
                }
            }
        }
        yz1 yz1Var = qx1Var.e0.P4;
        an.r(yz1Var);
        yz1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(qx1Var.e0, makeMeasureSpec, 0, i2, 0);
        z = ((e) qx1Var).inPreviewMode;
        if (z) {
        }
        this.a0 = 0;
        qx1Var.jb = 0;
        qx1Var.kb = 0;
        if (pwa.f()) {
            int i112 = qx1Var.M;
            qx1Var.jb = i112;
            qx1Var.kb = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (qx1Var.X4) {
        }
        i5 = qx1Var.S4;
        if (i5 != -1) {
        }
        p51Var = p51.x;
        if (p51Var != null) {
            p51Var.l();
        }
        qx1Var.l5();
        this.b0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        qx1 qx1Var = this.s0;
        rn0.d(qx1Var.Y8, qx1Var.fragmentView);
        qx1Var.Z8.d();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.s0.Y4) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        qx1 qx1Var = this.s0;
        qx1Var.ba = i2;
        qx1Var.W7();
        qx1Var.Y7();
    }
}
