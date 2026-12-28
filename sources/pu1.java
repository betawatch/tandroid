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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pu1 extends zua {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final nu1 j0;
    public final nu1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final /* synthetic */ yv1 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [nu1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [nu1] */
    public pu1(yv1 yv1Var, Context context, jr5 jr5Var) {
        super(context, jr5Var);
        this.s0 = yv1Var;
        final byte b = 0;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new lp5(this) { // from class: nu1
            public final /* synthetic */ pu1 b;

            {
                this.b = this;
            }

            @Override // lp5
            public final void a(wmb wmbVar, RectF rectF) {
                byte b2 = b;
                wmbVar.b = true;
            }

            @Override // lp5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        yv1 yv1Var2 = this.b.s0;
                        if (yv1Var2.E0.f1() && yv1Var2.E0.getOverScrollMode() != 2) {
                            yv1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            yv1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = yv1Var2.E0.getChildCount();
                                cs1 cs1Var = yv1Var2.E0;
                                if (i >= childCount) {
                                    cs1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = cs1Var.getChildAt(i);
                                    if (!yv1Var2.ib(childAt, rectF)) {
                                        if (childAt instanceof od2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            od2 od2Var = (od2) childAt;
                                            if (od2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, od2Var.c0);
                                                od2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            yv1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (od2Var.t2()) {
                                                canvas.save();
                                                canvas.translate(od2Var.getX(), od2Var.getY());
                                                od2Var.k1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof om1;
                                            cs1 cs1Var2 = yv1Var2.E0;
                                            if (z) {
                                                cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((om1) childAt).K(canvas);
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
                        pu1 pu1Var = this.b;
                        yv1 yv1Var3 = pu1Var.s0;
                        RectF rectF2 = pu1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, pu1Var.getWidth(), pu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = yv1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, aje.k0(aje.q1(f * 0.85f, yv1Var3.getThemedColor(aje.X5))));
                            }
                            vm0.b(pu1Var.j0, canvas, rectF, yv1Var3.E0, pu1Var, i2);
                            ov ovVar = yv1Var3.e4;
                            if (ovVar != null) {
                                vm0.b(ovVar, canvas, rectF, ovVar, pu1Var, i3);
                            }
                            ms1 ms1Var = yv1Var3.J1;
                            if (ms1Var != null && ms1Var.getVisibility() == 0) {
                                int childCount2 = yv1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = yv1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof gw1) && childAt2.getVisibility() == 0) {
                                        pu1 pu1Var2 = ((gw1) childAt2).a.q1;
                                        vm0.a(pu1Var2.k0, canvas, rectF, pu1Var2, pu1Var);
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
        this.k0 = new lp5(this) { // from class: nu1
            public final /* synthetic */ pu1 b;

            {
                this.b = this;
            }

            @Override // lp5
            public final void a(wmb wmbVar, RectF rectF) {
                byte b22 = b2;
                wmbVar.b = true;
            }

            @Override // lp5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        yv1 yv1Var2 = this.b.s0;
                        if (yv1Var2.E0.f1() && yv1Var2.E0.getOverScrollMode() != 2) {
                            yv1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            yv1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = yv1Var2.E0.getChildCount();
                                cs1 cs1Var = yv1Var2.E0;
                                if (i >= childCount) {
                                    cs1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = cs1Var.getChildAt(i);
                                    if (!yv1Var2.ib(childAt, rectF)) {
                                        if (childAt instanceof od2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            od2 od2Var = (od2) childAt;
                                            if (od2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, od2Var.c0);
                                                od2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            yv1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (od2Var.t2()) {
                                                canvas.save();
                                                canvas.translate(od2Var.getX(), od2Var.getY());
                                                od2Var.k1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof om1;
                                            cs1 cs1Var2 = yv1Var2.E0;
                                            if (z) {
                                                cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((om1) childAt).K(canvas);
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
                        pu1 pu1Var = this.b;
                        yv1 yv1Var3 = pu1Var.s0;
                        RectF rectF2 = pu1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, pu1Var.getWidth(), pu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = yv1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, aje.k0(aje.q1(f * 0.85f, yv1Var3.getThemedColor(aje.X5))));
                            }
                            vm0.b(pu1Var.j0, canvas, rectF, yv1Var3.E0, pu1Var, i2);
                            ov ovVar = yv1Var3.e4;
                            if (ovVar != null) {
                                vm0.b(ovVar, canvas, rectF, ovVar, pu1Var, i3);
                            }
                            ms1 ms1Var = yv1Var3.J1;
                            if (ms1Var != null && ms1Var.getVisibility() == 0) {
                                int childCount2 = yv1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = yv1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof gw1) && childAt2.getVisibility() == 0) {
                                        pu1 pu1Var2 = ((gw1) childAt2).a.q1;
                                        vm0.a(pu1Var2.k0, canvas, rectF, pu1Var2, pu1Var);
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
        this.L = new ou1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        yv1 yv1Var = this.s0;
        yv1Var.q1.setTranslationY(f);
        aVar = ((e) yv1Var).actionBar;
        aVar.setTranslationY(0.0f);
        it1 it1Var = yv1Var.fc;
        if (it1Var != null) {
            it1Var.setTranslationY(yv1Var.H1 != null ? r2.getCurrentHeight() : 0);
        }
        ym5 ym5Var = yv1Var.P1;
        if (ym5Var != null) {
            ym5Var.setTranslationY(0.0f);
        }
        ym5 ym5Var2 = yv1Var.O1;
        if (ym5Var2 != null) {
            ym5Var2.setTranslationY(0.0f);
        }
        yv1Var.j1.setTranslationY(0.0f);
        yv1Var.V.setTranslationY(0.0f);
        yv1Var.ca = 0.0f;
        yv1Var.q1.setBackgroundTranslation(0);
        s sVar = yv1Var.u3;
        if (sVar != null) {
            sVar.A0 = 0.0f;
            sVar.f0();
        }
        t91 t91Var = yv1Var.R2;
        if (t91Var != null) {
            xm0 xm0Var = (xm0) t91Var.b;
            xm0Var.u = 0.0f;
            xm0Var.d.invalidate();
        }
        yv1Var.setFragmentPanTranslationOffset(0);
        yv1Var.W7();
    }

    @Override // zua
    public final boolean H() {
        return false;
    }

    @Override // zua
    public final boolean I() {
        return false;
    }

    @Override // zua
    public final int J() {
        w51 w51Var = this.s0.c2;
        if (w51Var == null || !w51Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // zua
    public final void M(Drawable drawable) {
        yv1 yv1Var = this.s0;
        rsf rsfVar = yv1Var.c0;
        u65 c = rsfVar.c(drawable);
        float B = nm.B(rsfVar.b(c));
        float B2 = nm.B(rsfVar.a(c));
        yv1Var.Nc = B <= 0.721f;
        yv1Var.Oc = B2 <= 0.9f;
        yv1Var.R.a = c;
        d75 d75Var = yv1Var.N;
        if (d75Var != null) {
            Iterator it = d75Var.w.iterator();
            while (it.hasNext()) {
                gn0 gn0Var = ((in0) it.next()).k0;
                if (gn0Var != null) {
                    gn0Var.h = true;
                }
            }
        }
        d75 d75Var2 = yv1Var.O;
        if (d75Var2 != null) {
            Iterator it2 = d75Var2.w.iterator();
            while (it2.hasNext()) {
                gn0 gn0Var2 = ((in0) it2.next()).k0;
                if (gn0Var2 != null) {
                    gn0Var2.h = true;
                }
            }
        }
        n02 n02Var = yv1Var.d0;
        if (n02Var != null) {
            n02Var.setOverlayColor(fna.B0 ? yv1Var.getThemedColor(aje.pa) : 0);
            yv1Var.d0.invalidate();
        }
        tb2 tb2Var = yv1Var.Y;
        if (tb2Var != null) {
            tb2Var.invalidate();
        }
        yv1Var.q1.invalidate();
        Iterator it3 = yv1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        yv1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, od2 od2Var, int i) {
        int save = canvas.save();
        yv1 yv1Var = this.s0;
        float x = od2Var.getX() + yv1Var.E0.getLeft();
        float y = od2Var.getY() + yv1Var.E0.getY() + od2Var.getPaddingTop();
        float alpha = od2Var.a() ? od2Var.getAlpha() : 1.0f;
        canvas.clipRect(yv1Var.E0.getLeft(), f, yv1Var.E0.getRight(), ((((yv1Var.E0.getY() + yv1Var.E0.getMeasuredHeight()) - yv1Var.kb) - yv1Var.w.e()) - yv1Var.Jd) - nm.M(9.0f));
        canvas.translate(x, y);
        od2Var.setInvalidatesParent(true);
        if (i == 0) {
            od2Var.C1(alpha, canvas, true);
        } else if (i == 1) {
            od2Var.j1(canvas, alpha);
        } else if (i == 2) {
            od2Var.R0(alpha, canvas, od2Var.getCurrentPosition() != null && (od2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = od2Var.getCurrentPosition() != null && (od2Var.getCurrentPosition().l & 1) == 0;
            od2Var.W0(canvas, alpha);
            if (!z) {
                od2Var.s1(canvas, alpha, null);
            }
        } else if (i == 4 && ((od2Var.getCurrentPosition() == null || (od2Var.getCurrentPosition().l & 1) != 0) && yv1Var.l9 != null)) {
            float f2 = (yv1Var.g9 * yv1Var.j9) / 0.2f;
            canvas.save();
            od2Var.x1(canvas, yv1Var.l9, f2, yv1Var.h9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            od2Var.y1(this, canvas, yv1Var.m9, yv1Var.l9, f2);
            canvas.restore();
        }
        od2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0081, code lost:
    
        if (r13 != r0.h1) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x00a4, code lost:
    
        if (r13 != r0.E0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r13 != r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        if (r13 == r1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean T(Canvas canvas, View view, long j) {
        t91 t91Var;
        a aVar;
        xa7 xa7Var;
        boolean z;
        boolean z2;
        us1 us1Var;
        xa7 xa7Var2;
        s sVar;
        a aVar2;
        a aVar3;
        yv1 yv1Var = this.s0;
        boolean z3 = false;
        if ((yv1Var.i9 == null && ((ArrayList) yv1Var.va.c).size() <= 0) || (view != yv1Var.C1 && view != yv1Var.q3 && view != yv1Var.r3 && view != yv1Var.S9 && view != yv1Var.Ga && view != yv1Var.x2 && view != null && view != yv1Var.R3 && view != yv1Var.S3)) {
            if ((view != yv1Var.R3 || !PhotoViewer.s0().W0()) && (!yv1Var.Ba || view != yv1Var.E0)) {
                if (yv1Var.Ta) {
                    aVar3 = ((e) yv1Var).actionBar;
                }
                if (view != yv1Var.u3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (t91Var = yv1Var.R2) != null && t91Var.a() && yv1Var.R2.getTag() != null) {
                            aVar = ((e) yv1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        xa7Var = MediaController.x().y0;
                        if (xa7Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == yv1Var.Q8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) yv1Var).actionBar;
                    } else {
                        if (view != yv1Var.E0) {
                            if (view != yv1Var.Y) {
                            }
                        }
                        xa7Var = MediaController.x().y0;
                        if (xa7Var == null && xa7Var.T == 0) {
                            z = xa7Var.t4();
                            if (z || xa7.Y4(xa7Var.k)) {
                                z2 = true;
                                if (view == yv1Var.Q8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-yv1Var.wa) - (yv1Var.Da != 0.0f ? (yv1Var.E0.getMeasuredHeight() - yv1Var.wa) * yv1Var.Da : 0.0f));
                                    if (xa7Var != null && xa7Var.D == 5) {
                                        if (aje.e3 != null && yv1Var.S8.d) {
                                            int g3 = nm.g3(yv1Var.p8(), fna.B0);
                                            int x = ((int) view.getX()) - nm.M(3.0f);
                                            int y = ((int) view.getY()) - nm.M(2.0f);
                                            canvas.save();
                                            canvas.scale(yv1Var.Q8.getScaleX(), yv1Var.Q8.getScaleY(), view.getX(), view.getY());
                                            aje.e3.setAlpha(yv7.d4);
                                            TLRPC.Document I0 = xa7Var.I0();
                                            xx9 W1 = I0 != null ? xa7Var.W1(wx9.a(I0.id)) : null;
                                            if (W1 != null) {
                                                yw9 yw9Var = yv1Var.T8;
                                                if (yw9Var == null) {
                                                    yw9Var = new yw9();
                                                    yv1Var.T8 = yw9Var;
                                                }
                                                yw9Var.f(W1, Math.max(0L, MediaController.x().A(xa7Var)));
                                                aje.e3.a(canvas, yv1Var.T8.d(view.getX(), view.getY(), g3, nm.M(1.0f)));
                                            } else {
                                                aje.e3.setBounds(x, y, nm.M(6.0f) + x + g3, nm.M(6.0f) + g3 + y);
                                                aje.e3.draw(canvas);
                                            }
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-nm.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == yv1Var.Y && (sVar = yv1Var.u3) != null && sVar.getVisibility() == 0) {
                                    super.drawChild(canvas, yv1Var.u3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == yv1Var.E0 && xa7Var.D != 5 && (us1Var = yv1Var.Q8) != null && us1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-yv1Var.wa) - (yv1Var.Da != 0.0f ? (yv1Var.E0.getMeasuredHeight() - yv1Var.wa) * yv1Var.Da : 0.0f)) + yv1Var.xa);
                                    super.drawChild(canvas, yv1Var.Q8, j);
                                    if (yv1Var.R8 != null) {
                                        canvas.save();
                                        canvas.translate(yv1Var.R8.getX(), yv1Var.E0.getY() + yv1Var.R8.getTop());
                                        od2 od2Var = yv1Var.R8;
                                        if (z) {
                                            od2Var.v1(canvas);
                                            invalidate();
                                            yv1Var.R8.invalidate();
                                        } else {
                                            od2Var.l1(canvas);
                                            od2 od2Var2 = yv1Var.R8;
                                            if (!od2Var2.ba && ((xa7Var2 = od2Var2.W5) == null || xa7Var2.D != 27)) {
                                                od2Var2.C1(od2Var2.getAlpha(), canvas, true);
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
                        if (view == yv1Var.Q8) {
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
        yv1 yv1Var = this.s0;
        return view == yv1Var.R2 || view == yv1Var.J1 || view == yv1Var.S9 || view == yv1Var.d0 || view == yv1Var.d4 || view == yv1Var.r0 || (view instanceof vta);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        yv1 yv1Var = this.s0;
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var == null || view != rs1Var.q0) {
            super.addView(view, i, layoutParams);
        } else {
            n02 n02Var = yv1Var.d0;
            int indexOfChild = n02Var != null ? indexOfChild(n02Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        rs1 rs1Var2 = yv1Var.e0;
        if (rs1Var2 != null && view == rs1Var2.q0) {
            wq0 wq0Var = (wq0) view;
            wq0Var.setBackgroundDrawable(yv1Var.P.c(wq0Var.c, yv1Var.I, false));
        }
        rs1 rs1Var3 = yv1Var.e0;
        if (rs1Var3 == null || view != (lVar = rs1Var3.G2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(yv1Var.P);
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
        pu1 pu1Var;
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
        om1 om1Var;
        ra7 ra7Var;
        od2 od2Var;
        oa7 oa7Var;
        ra7 ra7Var2;
        int i3;
        View view;
        int i4;
        ArrayList arrayList5;
        od2 od2Var2;
        ArrayList arrayList6;
        oz ozVar;
        Integer num;
        float f6;
        float f7;
        boolean z;
        js1 js1Var;
        float f8;
        float f9;
        rs1 rs1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        View view2;
        float f14;
        float f15;
        float f16;
        oa7 oa7Var2;
        Integer num2;
        float f17;
        float f18;
        pu1 pu1Var2;
        jd9 jd9Var;
        om1 om1Var2;
        float f19;
        float f20;
        float f21;
        View view3;
        Canvas canvas5;
        float f22;
        float f23;
        float f24;
        float f25;
        sy1 sy1Var;
        od2 od2Var3;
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
        es1 es1Var;
        pu1 pu1Var3 = this;
        yv1 yv1Var = pu1Var3.s0;
        oz ozVar2 = yv1Var.w;
        ArrayList arrayList7 = yv1Var.K6;
        yv1Var.e0.A3();
        yv1Var.hd();
        if (yv1Var.ab || ((es1Var = yv1Var.F0) != null && es1Var.k())) {
            yv1Var.ab = false;
            yv1Var.vd();
        }
        yv1Var.Od(false, false);
        yv1Var.xd();
        ym5 ym5Var = yv1Var.z2;
        if (ym5Var != null && ym5Var.c0) {
            ym5Var.B();
        }
        ym5 ym5Var2 = yv1Var.B2;
        if (ym5Var2 != null && ym5Var2.c0) {
            ym5Var2.B();
        }
        float f28 = 0.2f;
        float f29 = 2.0f;
        if (yv1Var.Ta) {
            aVar10 = ((e) yv1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), pu1Var3.getMeasuredWidth(), pu1Var3.getMeasuredHeight(), (int) (yv1Var.Ua * 255.0f), 31);
            float f30 = (yv1Var.Ua * 0.2f) + 0.8f;
            canvas2.scale(f30, f30, pu1Var3.getMeasuredWidth() / 2.0f, pu1Var3.getMeasuredHeight() / 2.0f);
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
            od2 od2Var4 = (od2) arrayList7.get(i7);
            sa7 sa7Var = od2Var4.getMessageObject().N1;
            if (sa7Var != null) {
                canvas2.save();
                aVar7 = ((e) yv1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) yv1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) yv1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    bt1 bt1Var = yv1Var.H1;
                    int currentHeight = measuredHeight + (bt1Var != null ? bt1Var.getCurrentHeight() : 0);
                    ps1 ps1Var = yv1Var.I1;
                    int currentHeight2 = currentHeight + (ps1Var != null ? ps1Var.getCurrentHeight() : 0);
                    z3 = ((e) yv1Var).inPreviewMode;
                    i5 = currentHeight2 + (z3 ? nm.m : 0);
                } else {
                    i5 = 0;
                }
                f26 = f29;
                f27 = f28;
                canvas2.clipRect(0.0f, i5 + yv1Var.Z9, pu1Var3.getWidth(), pu1Var3.getHeight());
                ImageReceiver photoImage = od2Var4.getPhotoImage();
                od2Var4.getLocationInWindow(nm.R);
                int topViewEnterProgress = (int) ((yv1Var.e0.getTopViewEnterProgress() * nm.M(48.0f)) + ((int) g59.d(1.0f, sa7Var.g, od2Var4.getTranslationY(), r9[1])));
                boolean z4 = sa7Var.h;
                float f31 = sa7Var.e;
                float f32 = sa7Var.b;
                float f33 = topViewEnterProgress;
                if (z4) {
                    canvas2.translate(f31, nm.V1(f32, f33, sa7Var.g));
                } else {
                    canvas2.translate(f31, nm.V1(f32, photoImage.r() + f33, sa7Var.g));
                }
                float f34 = sa7Var.d;
                canvas2.scale(f34, f34);
                if (!sa7Var.h) {
                    canvas2.translate(-photoImage.q(), -photoImage.r());
                }
                od2Var4.setTimeAlpha(sa7Var.f);
                od2Var4.draw(canvas2);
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
        if (yv1Var.l9 == null || yv1Var.i9 == null) {
            if (yv1Var.c9 != null) {
                yv1Var.d9.reset();
                float measuredWidth = pu1Var3.getMeasuredWidth() / yv1Var.a9.getWidth();
                yv1Var.d9.postScale(measuredWidth, measuredWidth);
                yv1Var.b9.setLocalMatrix(yv1Var.d9);
                yv1Var.c9.setAlpha((int) (yv1Var.k9 * 255.0f));
                if (yv1Var.c9.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, pu1Var3.getMeasuredWidth(), pu1Var3.getMeasuredHeight(), yv1Var.c9);
                }
            } else {
                yv1Var.e9.setAlpha((int) (yv1Var.g9 * 255.0f * (yv1Var.i9 != null ? yv1Var.j9 : 1.0f)));
                if (yv1Var.e9.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, pu1Var3.getMeasuredWidth(), pu1Var3.getMeasuredHeight(), yv1Var.e9);
                }
            }
        }
        if (yv1Var.l9 != null && yv1Var.n9) {
            pu1Var3.invalidate();
        }
        View view4 = yv1Var.i9;
        if (view4 != null) {
            if (view4 == yv1Var.C1) {
                float f37 = yv1Var.j9;
                if (f37 < 1.0f) {
                    yv1Var.e9.setAlpha((int) ((1.0f - f37) * yv1Var.g9 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, pu1Var3.getMeasuredWidth(), pu1Var3.getMeasuredHeight(), yv1Var.e9);
                } else {
                    canvas3 = canvas;
                }
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (yv1Var.j9 < 1.0f) {
                    canvas3 = canvas;
                    canvas3.saveLayerAlpha(yv1Var.i9.getLeft(), yv1Var.i9.getTop(), yv1Var.i9.getRight(), yv1Var.i9.getBottom(), (int) (yv1Var.j9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                }
                canvas3.translate(yv1Var.i9.getLeft(), yv1Var.i9.getTop());
                View view5 = yv1Var.i9;
                aVar6 = ((e) yv1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(yv1Var.i9.getX() - yv1Var.i9.getLeft(), 0.0f);
                    float measuredWidth2 = yv1Var.i9.getMeasuredWidth() / f35;
                    float measuredHeight2 = yv1Var.i9.getMeasuredHeight() / f35;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, yv1Var.f9);
                }
                yv1Var.i9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f38 = yv1Var.j9;
                if (f38 < 1.0f) {
                    yv1Var.e9.setAlpha((int) ((1.0f - f38) * yv1Var.g9 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, pu1Var3.getMeasuredWidth(), pu1Var3.getMeasuredHeight(), yv1Var.e9);
                }
            } else {
                canvas3 = canvas;
                float y = ((yv1Var.E0.getY() + yv1Var.Y9) - yv1Var.aa) - nm.M(4.0f);
                View view6 = yv1Var.i9;
                ra7 currentMessagesGroup = view6 instanceof od2 ? ((od2) view6).getCurrentMessagesGroup() : null;
                int childCount = yv1Var.E0.getChildCount();
                int i8 = 0;
                boolean z5 = false;
                while (true) {
                    arrayList = pu1Var3.f0;
                    f4 = 20.0f;
                    arrayList2 = pu1Var3.e0;
                    arrayList3 = pu1Var3.d0;
                    f3 = f2;
                    arrayList4 = pu1Var3.g0;
                    if (i8 >= childCount) {
                        break;
                    }
                    View childAt = yv1Var.E0.getChildAt(i8);
                    if (childAt instanceof od2) {
                        od2Var = (od2) childAt;
                        ra7Var = od2Var.getCurrentMessagesGroup();
                        oa7Var = od2Var.getCurrentPosition();
                        om1Var = null;
                    } else {
                        om1Var = childAt instanceof om1 ? (om1) childAt : null;
                        ra7Var = null;
                        od2Var = null;
                        oa7Var = null;
                    }
                    float f39 = y;
                    if ((childAt == yv1Var.i9 || (currentMessagesGroup != null && currentMessagesGroup == ra7Var)) && childAt.getAlpha() != f3) {
                        if (z5 || od2Var == null || currentMessagesGroup == null) {
                            ra7Var2 = currentMessagesGroup;
                            i3 = childCount;
                            view = childAt;
                            i4 = i8;
                            arrayList5 = arrayList;
                            od2Var2 = od2Var;
                            arrayList6 = arrayList4;
                            ozVar = ozVar2;
                            num = null;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            qa7 qa7Var = currentMessagesGroup.m;
                            ra7Var2 = currentMessagesGroup;
                            od2 od2Var5 = qa7Var.m;
                            i3 = childCount;
                            if (od2Var5 != null) {
                                float Y1 = od2Var5.Y1(true);
                                float f40 = qa7Var.a + Y1 + qa7Var.e;
                                float f41 = qa7Var.b + qa7Var.f;
                                float f42 = qa7Var.c + Y1 + qa7Var.g;
                                float f43 = f41;
                                float f44 = qa7Var.d + qa7Var.h;
                                if (!qa7Var.j) {
                                    f43 = qa7Var.m.getTranslationY() + f43;
                                    f44 = qa7Var.m.getTranslationY() + f44;
                                }
                                float M = f43 < (yv1Var.Y9 - ((float) yv1Var.aa)) - ((float) nm.M(20.0f)) ? (yv1Var.Y9 - yv1Var.aa) - nm.M(20.0f) : f43;
                                view = childAt;
                                float M2 = f44 > ((float) (nm.M(20.0f) + yv1Var.E0.getMeasuredHeight())) ? nm.M(20.0f) + yv1Var.E0.getMeasuredHeight() : f44;
                                i4 = i8;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= size2) {
                                        od2Var3 = od2Var;
                                        z2 = true;
                                        break;
                                    }
                                    int i10 = size2;
                                    xa7 xa7Var = (xa7) arrayList8.get(i9);
                                    ArrayList arrayList9 = arrayList8;
                                    int i11 = i9;
                                    if (yv1Var.t6[xa7.E0(xa7Var.k) == yv1Var.q6 ? (char) 0 : (char) 1].indexOfKey(xa7Var.j1()) < 0) {
                                        od2Var3 = od2Var;
                                        z2 = false;
                                        break;
                                    } else {
                                        i9 = i11 + 1;
                                        arrayList8 = arrayList9;
                                        size2 = i10;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - ozVar2.e()) - yv1Var.Jd) - nm.M(9.0f);
                                js1 js1Var2 = yv1Var.b2;
                                float d = measuredHeight3 - (js1Var2 != null ? js1Var2.d() : f3);
                                js1 js1Var3 = yv1Var.b2;
                                canvas3.clipRect(f3, f39 + (js1Var3 != null ? js1Var3.e() : f3), getMeasuredWidth(), d);
                                canvas3.translate(f3, yv1Var.E0.getY());
                                boolean z6 = qa7Var.k;
                                boolean z7 = qa7Var.l;
                                arrayList6 = arrayList4;
                                ozVar = ozVar2;
                                od2Var2 = od2Var3;
                                num = null;
                                f6 = 1.0f;
                                qa7Var.m.L0(canvas, (int) f40, (int) M, (int) f42, (int) M2, z6, z7, z2, 0);
                                canvas.restore();
                                z = true;
                                if (od2Var2 != null && od2Var2.getPhotoImage().E()) {
                                    invalidate();
                                }
                                float left = yv1Var.E0.getLeft();
                                float right = yv1Var.E0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - ozVar.e()) - yv1Var.Jd) - yv1Var.C7(jwe.c)) - nm.M(f7);
                                js1Var = yv1Var.b2;
                                if (js1Var == null) {
                                    float max = Math.max(0.0f, js1Var.e());
                                    f9 = Math.max(0.0f, yv1Var.b2.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                rs1Var = yv1Var.e0;
                                if (rs1Var != null && (sy1Var = rs1Var.q0) != null) {
                                    f9 = Math.max(f9, !sy1Var.f ? 0.0f : Math.max(0.0f, sy1Var.getMeasuredHeight() - (sy1Var.c.getTranslationY() + sy1Var.e)));
                                }
                                float f45 = f39 + f8;
                                float f46 = measuredHeight4 - f9;
                                if (od2Var2 != null || !od2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + yv1Var.E0.getLeft());
                                    f45 = Math.max(f45, view.getY() + yv1Var.E0.getY());
                                    right = Math.min(right, view.getX() + yv1Var.E0.getLeft() + view.getMeasuredWidth());
                                    f46 = Math.min(f46, view.getY() + yv1Var.E0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f46;
                                f11 = f45;
                                float f47 = right;
                                float max2 = Math.max(left, yv1Var.x7());
                                if (f11 >= f10) {
                                    float alpha = view.getAlpha();
                                    if (od2Var2 != null && ra7Var2 == null && yv1.c8(od2Var2)) {
                                        alpha *= Utilities.l(yv1Var.k9);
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
                                    if (od2Var2 != null) {
                                        od2Var2.setInvalidatesParent(true);
                                        od2Var2.setScrimReaction(yv1Var.l9);
                                    } else if (om1Var != null) {
                                        om1Var.setInvalidatesParent(true);
                                        om1Var.setScrimReaction(yv1Var.l9);
                                    }
                                    canvas4.clipRect(f15, f25, f16, f13);
                                    canvas4.translate(view.getX() + yv1Var.E0.getLeft(), view.getY() + yv1Var.E0.getY());
                                    if (od2Var2 != null && ra7Var2 == null && od2Var2.M0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, od2Var2.getPaddingTop());
                                        od2Var2.N0(canvas4, true, false);
                                        canvas4.restore();
                                    }
                                    if (od2Var2 != null && ra7Var2 == null) {
                                        od2Var2.d1(canvas4, yv1Var.k9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (od2Var2 == null || !od2Var2.t2()) {
                                        f12 = f25;
                                        f14 = 0.0f;
                                    } else {
                                        canvas4.save();
                                        f12 = f25;
                                        f14 = 0.0f;
                                        canvas4.translate(0.0f, od2Var2.getPaddingTop());
                                        od2Var2.k1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (om1Var != null) {
                                        om1Var.K(canvas4);
                                    }
                                    canvas4.restore();
                                    if (od2Var2 != null) {
                                        od2Var2.setInvalidatesParent(false);
                                        od2Var2.setScrimReaction(num);
                                    } else if (om1Var != null) {
                                        om1Var.setInvalidatesParent(false);
                                        om1Var.setScrimReaction(num);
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
                                oa7Var2 = oa7Var;
                                if (oa7Var2 != null) {
                                    if (od2Var2 != null) {
                                    }
                                    num2 = yv1Var.l9;
                                    if (num2 == null && od2Var2 != null && ra7Var2 == null) {
                                        if (yv1Var.c9 != null) {
                                            yv1Var.d9.reset();
                                            float measuredWidth3 = getMeasuredWidth() / yv1Var.a9.getWidth();
                                            yv1Var.d9.postScale(measuredWidth3, measuredWidth3);
                                            yv1Var.b9.setLocalMatrix(yv1Var.d9);
                                            yv1Var.c9.setAlpha((int) (yv1Var.k9 * 255.0f));
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yv1Var.c9);
                                        } else {
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            yv1Var.e9.setAlpha((int) (yv1Var.g9 * 255.0f * yv1Var.j9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yv1Var.e9);
                                        }
                                        if (f11 < f10) {
                                            float f48 = (yv1Var.g9 * yv1Var.j9) / f36;
                                            float alpha2 = view3.getAlpha() * yv1Var.j9;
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
                                            canvas5.translate(view3.getX() + yv1Var.E0.getLeft(), view3.getY() + yv1Var.E0.getY() + view3.getPaddingTop());
                                            od2Var2.x1(canvas5, yv1Var.l9, f48, yv1Var.h9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + yv1Var.E0.getLeft(), view3.getY() + yv1Var.E0.getY() + view3.getPaddingTop());
                                            f17 = f22;
                                            f18 = f39;
                                            od2Var2.y1(this, canvas5, yv1Var.m9, yv1Var.l9, f48);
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
                                        if (num2 != null && om1Var != null) {
                                            jd9 jd9Var2 = om1Var.d0;
                                            if (yv1Var.c9 == null) {
                                                yv1Var.d9.reset();
                                                float measuredWidth4 = getMeasuredWidth() / yv1Var.a9.getWidth();
                                                yv1Var.d9.postScale(measuredWidth4, measuredWidth4);
                                                yv1Var.b9.setLocalMatrix(yv1Var.d9);
                                                yv1Var.c9.setAlpha((int) (yv1Var.k9 * 255.0f));
                                                pu1Var2 = this;
                                                om1Var2 = om1Var;
                                                jd9Var = jd9Var2;
                                                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yv1Var.c9);
                                            } else {
                                                pu1Var2 = this;
                                                jd9Var = jd9Var2;
                                                om1Var2 = om1Var;
                                                yv1Var.e9.setAlpha((int) (yv1Var.g9 * 255.0f * yv1Var.j9));
                                                canvas.drawRect(0.0f, 0.0f, pu1Var2.getMeasuredWidth(), pu1Var2.getMeasuredHeight(), yv1Var.e9);
                                            }
                                            if (f11 < f10) {
                                                float f54 = (yv1Var.g9 * yv1Var.j9) / f36;
                                                float alpha3 = view7.getAlpha() * yv1Var.j9;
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
                                                canvas3.translate(view7.getX() + yv1Var.E0.getLeft(), view7.getY() + yv1Var.E0.getY() + view7.getPaddingTop());
                                                Integer num3 = yv1Var.l9;
                                                boolean z8 = yv1Var.h9;
                                                jd9Var.getClass();
                                                om1 om1Var3 = om1Var2;
                                                om1Var3.f0(f17, f17);
                                                jd9 jd9Var3 = jd9Var;
                                                jd9Var3.A = f54;
                                                jd9Var3.B = z8;
                                                jd9Var3.d(canvas3, om1Var3.A0.c, num3);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + yv1Var.E0.getLeft(), view7.getY() + yv1Var.E0.getY() + view7.getPaddingTop());
                                                int i14 = yv1Var.m9;
                                                Integer num4 = yv1Var.l9;
                                                jd9Var3.getClass();
                                                om1Var3.f0(f17, f17);
                                                jd9Var3.A = f54;
                                                jd9Var3.f(pu1Var2, canvas3, i14, num4);
                                                canvas3.restore();
                                            }
                                            canvas3 = canvas;
                                        }
                                    }
                                    pu1Var2 = this;
                                    canvas3 = canvas;
                                } else if (!oa7Var2.h) {
                                    if (oa7Var2.a == 0) {
                                    }
                                    if (oa7Var2 != null || (oa7Var2.l & od2Var2.z()) != 0) {
                                        arrayList5.add(od2Var2);
                                    }
                                    if (oa7Var2 != null) {
                                        int i15 = oa7Var2.l;
                                        if ((i15 & 8) != 0) {
                                        }
                                        num2 = yv1Var.l9;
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
                                            jd9 jd9Var22 = om1Var.d0;
                                            if (yv1Var.c9 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                            canvas3 = canvas;
                                        }
                                        pu1Var2 = this;
                                        canvas3 = canvas;
                                    }
                                    arrayList6.add(od2Var2);
                                    num2 = yv1Var.l9;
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
                                    pu1Var2 = this;
                                    canvas3 = canvas;
                                }
                                if (oa7Var2 != null || oa7Var2.h) {
                                    arrayList3.add(od2Var2);
                                }
                                if (oa7Var2 != null || (oa7Var2.a == 0 && oa7Var2.c == 0 && od2Var2.s2())) {
                                    arrayList2.add(od2Var2);
                                }
                                if (oa7Var2 != null) {
                                }
                                arrayList5.add(od2Var2);
                                if (oa7Var2 != null) {
                                }
                                arrayList6.add(od2Var2);
                                num2 = yv1Var.l9;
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
                                pu1Var2 = this;
                                canvas3 = canvas;
                            } else {
                                view = childAt;
                                i4 = i8;
                                arrayList5 = arrayList;
                                od2Var2 = od2Var;
                                arrayList6 = arrayList4;
                                ozVar = ozVar2;
                                num = null;
                                f6 = 1.0f;
                            }
                        }
                        z = z5;
                        if (od2Var2 != null) {
                            invalidate();
                        }
                        float left2 = yv1Var.E0.getLeft();
                        float right2 = yv1Var.E0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - ozVar.e()) - yv1Var.Jd) - yv1Var.C7(jwe.c)) - nm.M(f7);
                        js1Var = yv1Var.b2;
                        if (js1Var == null) {
                        }
                        rs1Var = yv1Var.e0;
                        if (rs1Var != null) {
                            f9 = Math.max(f9, !sy1Var.f ? 0.0f : Math.max(0.0f, sy1Var.getMeasuredHeight() - (sy1Var.c.getTranslationY() + sy1Var.e)));
                        }
                        float f452 = f39 + f8;
                        float f462 = measuredHeight42 - f9;
                        if (od2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + yv1Var.E0.getLeft());
                        f452 = Math.max(f452, view.getY() + yv1Var.E0.getY());
                        right2 = Math.min(right2, view.getX() + yv1Var.E0.getLeft() + view.getMeasuredWidth());
                        f462 = Math.min(f462, view.getY() + yv1Var.E0.getY() + view.getMeasuredHeight());
                        f10 = f462;
                        f11 = f452;
                        float f472 = right2;
                        float max22 = Math.max(left2, yv1Var.x7());
                        if (f11 >= f10) {
                        }
                        oa7Var2 = oa7Var;
                        if (oa7Var2 != null) {
                        }
                        if (oa7Var2 != null) {
                        }
                        arrayList3.add(od2Var2);
                        if (oa7Var2 != null) {
                        }
                        arrayList2.add(od2Var2);
                        if (oa7Var2 != null) {
                        }
                        arrayList5.add(od2Var2);
                        if (oa7Var2 != null) {
                        }
                        arrayList6.add(od2Var2);
                        num2 = yv1Var.l9;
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
                        pu1Var2 = this;
                        canvas3 = canvas;
                    } else {
                        f6 = 1.0f;
                        ra7Var2 = currentMessagesGroup;
                        i3 = childCount;
                        i4 = i8;
                        z = z5;
                        ozVar = ozVar2;
                        f17 = f3;
                        f18 = f39;
                        pu1Var2 = this;
                    }
                    i8 = i4 + 1;
                    y = f18;
                    pu1Var3 = pu1Var2;
                    ozVar2 = ozVar;
                    f = f6;
                    currentMessagesGroup = ra7Var2;
                    childCount = i3;
                    f2 = f17;
                    z5 = z;
                }
                pu1Var = pu1Var3;
                ra7 ra7Var3 = currentMessagesGroup;
                f5 = f;
                float f55 = y;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i16 = 0; i16 < size3; i16++) {
                        pu1Var.S(canvas3, f55, (od2) arrayList3.get(i16), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i17 = i2; i17 < size4; i17++) {
                        pu1Var.S(canvas3, f55, (od2) arrayList2.get(i17), 1);
                    }
                    arrayList2.clear();
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i18 = i2; i18 < size5; i18++) {
                        od2 od2Var6 = (od2) arrayList.get(i18);
                        if (od2Var6.getCurrentPosition() != null || od2Var6.getTransitionParams().x0) {
                            pu1Var.S(canvas3, f55, od2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i19 = i2; i19 < size6; i19++) {
                        od2 od2Var7 = (od2) arrayList4.get(i19);
                        if (od2Var7.getCurrentPosition() != null || od2Var7.getTransitionParams().x0) {
                            pu1Var.S(canvas3, f55, od2Var7, 3);
                        }
                    }
                }
                if (yv1Var.l9 != null && ra7Var3 != null) {
                    if (yv1Var.c9 != null) {
                        yv1Var.d9.reset();
                        float measuredWidth5 = pu1Var.getMeasuredWidth() / yv1Var.a9.getWidth();
                        yv1Var.d9.postScale(measuredWidth5, measuredWidth5);
                        yv1Var.b9.setLocalMatrix(yv1Var.d9);
                        yv1Var.c9.setAlpha((int) (yv1Var.k9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), yv1Var.c9);
                        canvas3 = canvas;
                    } else {
                        yv1Var.e9.setAlpha((int) (yv1Var.g9 * 255.0f * yv1Var.j9));
                        canvas.drawRect(0.0f, 0.0f, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), yv1Var.e9);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i20 = i2; i20 < size7; i20++) {
                        od2 od2Var8 = (od2) arrayList4.get(i20);
                        if (od2Var8.getCurrentPosition() != null || od2Var8.getTransitionParams().x0) {
                            pu1Var.S(canvas3, f55, od2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
                if (yv1Var.l9 == null) {
                    float f56 = yv1Var.j9;
                    if (f56 < f5) {
                        if (yv1Var.c9 != null) {
                            yv1Var.d9.reset();
                            float measuredWidth6 = pu1Var.getMeasuredWidth() / yv1Var.a9.getWidth();
                            yv1Var.d9.postScale(measuredWidth6, measuredWidth6);
                            yv1Var.b9.setLocalMatrix(yv1Var.d9);
                            yv1Var.c9.setAlpha((int) (yv1Var.k9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), yv1Var.c9);
                            canvas3 = canvas;
                        } else {
                            yv1Var.e9.setAlpha((int) ((f5 - f56) * yv1Var.g9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), yv1Var.e9);
                            canvas3 = canvas;
                        }
                    }
                }
            }
            pu1Var = pu1Var3;
            f5 = 1.0f;
            f3 = 0.0f;
            f4 = 20.0f;
            if (yv1Var.l9 == null) {
            }
        } else {
            canvas3 = canvas;
            pu1Var = pu1Var3;
            f3 = 0.0f;
            f4 = 20.0f;
        }
        if (yv1Var.i9 != null || ((ArrayList) yv1Var.va.c).size() > 0) {
            js1 js1Var4 = yv1Var.b2;
            if (js1Var4 == null || js1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, yv1Var.C1, SystemClock.uptimeMillis());
            }
            is1 is1Var = yv1Var.q3;
            if (is1Var != null && is1Var.getTag() != null) {
                super.drawChild(canvas3, yv1Var.q3, SystemClock.uptimeMillis());
            }
            hs1 hs1Var = yv1Var.r3;
            if (hs1Var != null && hs1Var.getTag() != null) {
                super.drawChild(canvas3, yv1Var.r3, SystemClock.uptimeMillis());
            }
            lo4 lo4Var = yv1Var.S9;
            if (lo4Var != null) {
                super.drawChild(canvas3, lo4Var, SystemClock.uptimeMillis());
            }
            x99 x99Var = yv1Var.Ga;
            if (x99Var != null) {
                super.drawChild(canvas3, x99Var, SystemClock.uptimeMillis());
            }
            ym5 ym5Var3 = yv1Var.x2;
            if (ym5Var3 != null) {
                super.drawChild(canvas3, ym5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = yv1Var.R3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, yv1Var.R3, SystemClock.uptimeMillis());
            }
            nt1 nt1Var = yv1Var.S3;
            if (nt1Var != null && nt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, yv1Var.S3, SystemClock.uptimeMillis());
            }
            ym5 ym5Var4 = yv1Var.Q1;
            if (ym5Var4 != null && ym5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, yv1Var.Q1, SystemClock.uptimeMillis());
            }
            zt1 zt1Var = yv1Var.U1;
            if (zt1Var != null && zt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, yv1Var.U1, SystemClock.uptimeMillis());
            }
            ym5 ym5Var5 = yv1Var.S1;
            if (ym5Var5 != null && ym5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, yv1Var.S1, SystemClock.uptimeMillis());
            }
            rs1 rs1Var2 = yv1Var.e0;
            if (rs1Var2 != null && rs1Var2.P != null) {
                canvas3.save();
                canvas3.translate(yv1Var.e0.P.getX() + yv1Var.e0.getX(), yv1Var.e0.P.getY() + yv1Var.e0.getY());
                yv1Var.e0.P.draw(canvas3);
                canvas3.restore();
            }
        }
        if (yv1Var.Ya > 0 && pu1Var.f < nm.M(f4)) {
            int themedColor = yv1Var.getThemedColor(aje.X5);
            Paint paint = pu1Var.h0;
            if (paint == null) {
                paint = new Paint();
                pu1Var.h0 = paint;
            }
            if (pu1Var.i0 != themedColor) {
                pu1Var.i0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, pu1Var.getMeasuredHeight() - yv1Var.Ya, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), pu1Var.h0);
            canvas3 = canvas6;
        }
        ve2 ve2Var = yv1Var.ya;
        if (ve2Var != null && ve2Var.W > f3 && !ve2Var.V) {
            int inputBubbleTop = (int) yv1Var.Y.getInputBubbleTop();
            int inputBubbleBottom = (int) yv1Var.Y.getInputBubbleBottom();
            yv1 yv1Var2 = yv1Var.Ca;
            int i21 = inputBubbleTop - ((int) ((yv1Var2 == null ? f3 : yv1Var2.xa) * yv1Var.Da));
            ve2 ve2Var2 = yv1Var.ya;
            pu1Var.getMeasuredWidth();
            ve2Var2.b(canvas3, i21, inputBubbleBottom);
        }
        if (yv1Var.Ca != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, pu1Var.getMeasuredWidth(), pu1Var.getMeasuredHeight(), (int) (yv1Var.Da * 255.0f), 31);
            canvas3 = canvas;
            yv1Var.Ca.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        yv1Var.gb.e(canvas3);
        if (i6 >= 0) {
            canvas3.restore();
        }
        if (yv1Var.Ta) {
            canvas3.save();
            aVar = ((e) yv1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) yv1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) yv1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) yv1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (yv1Var.Ua * 255.0f), 31);
            aVar5 = ((e) yv1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        yv1 yv1Var = this.s0;
        if (yv1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            yv1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        mt1 mt1Var;
        yv1 yv1Var = this.s0;
        w02 w02Var = yv1Var.g4;
        if (w02Var != null) {
            w02Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (mt1Var = yv1Var.ob) == null || !mt1Var.s) {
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
        zs1 zs1Var;
        jr5 jr5Var;
        jr5 jr5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        yv1 yv1Var = this.s0;
        w02 w02Var = yv1Var.g4;
        if (w02Var != null) {
            w02Var.f();
        }
        if (nm.E || yv1Var.isInBubbleMode()) {
            t54 emojiView = yv1Var.e0.getEmojiView();
            rs1 rs1Var = yv1Var.e0;
            y = emojiView != null ? rs1Var.getEmojiView().getY() : rs1Var.getY();
        } else {
            y = yv1Var.e0.getY();
        }
        View view = yv1Var.i9;
        if (view != null) {
            aVar = ((e) yv1Var).actionBar;
        }
        rs1 rs1Var2 = yv1Var.e0;
        if (rs1Var2 == null || !rs1Var2.r4 || motionEvent.getY() >= y) {
            yv1Var.P9 = motionEvent.getY();
            nhe m = yv1Var.D9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!yv1Var.D9.w() || !yv1Var.D9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                ms1 ms1Var = yv1Var.J1;
                if (ms1Var != null) {
                    if (yv1Var.N3 != null) {
                        z = ms1Var.B(motionEvent);
                        if (yv1Var.J1.L) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !yv1Var.D9.w() || (motionEvent.getY() >= yv1Var.E0.getTop() && motionEvent.getY() <= yv1Var.E0.getBottom())) {
                            zs1Var = yv1Var.fb;
                            if (!zs1Var.n) {
                                return zs1Var.h(motionEvent);
                            }
                            sm4 sm4Var = sm4.h;
                            if (sm4Var == null || !sm4Var.b) {
                                if (yv1Var.isInPreviewMode() && yv1Var.sa) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (yv1Var.C1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                w37 w37Var = yv1Var.C1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (w37Var != null) {
                                                    ((cw1) w37Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = nm.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], nm.M(56.0f) + i4, nm.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        xr1 xr1Var = yv1Var.t1;
                                        if (xr1Var != null) {
                                            xr1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = nm.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], yv1Var.t1.getMeasuredWidth() + i5, yv1Var.t1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.m0 = motionEvent.getX();
                                                    this.n0 = motionEvent.getY();
                                                    this.o0 = SystemClock.elapsedRealtime();
                                                    this.p0 = z3;
                                                    xr1 xr1Var2 = yv1Var.t1;
                                                    if (xr1Var2 != null) {
                                                        xr1Var2.l0.c(z3);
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
                                        xr1 xr1Var3 = yv1Var.t1;
                                        if (xr1Var3 != null) {
                                            xr1Var3.l0.c(false);
                                        }
                                        if (this.p0 || (srh.a(this.m0, this.n0, motionEvent.getX(), motionEvent.getY()) < nm.M(6.0f) && SystemClock.elapsedRealtime() - this.o0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.p0) {
                                                jr5Var2 = ((e) yv1Var).parentLayout;
                                                yv1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) jr5Var2).S(ProfileActivity.m3(yv1Var.q6));
                                            } else {
                                                jr5Var = ((e) yv1Var).parentLayout;
                                                ((ActionBarLayout) jr5Var).p();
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
                                ud0 ud0Var = (ud0) sm4.t().e;
                                if (ud0Var != null) {
                                    ud0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (yv1Var.D9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = ms1Var.e;
                        if (ms1Var.L) {
                            ms1Var.M = true;
                            ms1Var.L = false;
                            ms1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                ms1Var.F(view2, ms1Var.H ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            ms1Var.d = 0;
                            ms1Var.c = 1.0f;
                            jff jffVar = ms1Var.Q;
                            if (jffVar != null) {
                                jffVar.g(1.0f, 0, ms1Var.b);
                            }
                            ms1Var.x(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                zs1Var = yv1Var.fb;
                if (!zs1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yv1 yv1Var = this.s0;
        nve nveVar = yv1Var.r0;
        float progress = (view == nveVar || (view != null && (view == this.P || view == this.Q)) || view == yv1Var.d0 || (view instanceof vta) || nveVar == null) ? 0.0f : nveVar.getProgress() * yv1Var.r0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public yv1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(aje.oa);
        ColorDrawable colorDrawable = this.q0;
        if (colorDrawable != null && this.r0 == themedColor) {
            return colorDrawable;
        }
        ColorDrawable colorDrawable2 = new ColorDrawable(themedColor);
        this.q0 = colorDrawable2;
        this.r0 = themedColor;
        return colorDrawable2;
    }

    @Override // zua
    public int getKeyboardHeight() {
        if (this.s0.yb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // zua
    public Drawable getNewDrawable() {
        if (fna.B0) {
            return getCompactBackground();
        }
        Drawable m = this.s0.Na.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // zua
    public boolean getNewDrawableMotion() {
        s1d s1dVar = this.s0.Na.g;
        if (s1dVar == null) {
            return super.getNewDrawableMotion();
        }
        t1d t1dVar = s1dVar.settings;
        return t1dVar != null && t1dVar.motion;
    }

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        jr5 jr5Var;
        jr5 jr5Var2;
        jr5 jr5Var3;
        cs1 cs1Var;
        super.onAttachedToWindow();
        yv1 yv1Var = this.s0;
        if (yv1Var.yb) {
            this.L.b = yv1Var.q1;
        } else {
            jr5Var = ((e) yv1Var).parentLayout;
            if (jr5Var != null) {
                jr5Var2 = ((e) yv1Var).parentLayout;
                if (((ActionBarLayout) jr5Var2).b) {
                    ib ibVar = this.L;
                    jr5Var3 = ((e) yv1Var).parentLayout;
                    ibVar.b = (FrameLayout) jr5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.L.c();
        yv1Var.e0.setAdjustPanLayoutHelper(this.L);
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null && ((xa7Var.t4() || xa7.Y4(xa7Var.k)) && xa7Var.T == 0 && xa7.E0(xa7Var.k) == yv1Var.q6)) {
            MediaController.x().o0(yv1Var.l6(false), yv1Var.S8, yv1Var.Q8, true);
        }
        ve2 ve2Var = yv1Var.ya;
        if (ve2Var != null) {
            ve2Var.J.H();
            cn cnVar = ve2Var.p0;
            if (cnVar != null && (cs1Var = ve2Var.e0) != null) {
                cnVar.b(cs1Var);
            }
            yv7.f(ve2Var.i0).b(ve2Var, 2);
        }
        yv1Var.gb.i();
    }

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        cs1 cs1Var;
        super.onDetachedFromWindow();
        this.L.d();
        yv1 yv1Var = this.s0;
        ve2 ve2Var = yv1Var.ya;
        if (ve2Var != null) {
            yv7.f(ve2Var.i0).n(ve2Var, 2);
            ve2Var.J.J();
            cn cnVar = ve2Var.p0;
            if (cnVar != null && (cs1Var = ve2Var.e0) != null) {
                cnVar.o(cs1Var);
            }
            ve2Var.U = 0.0f;
            ve2Var.T = 0L;
            yv1Var.ya = null;
        }
        yv1Var.gb.j();
        nm.h3(new sd((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        yv1 yv1Var;
        t91 t91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (t91Var = (yv1Var = this.s0).R2) == null || !t91Var.a() || yv1Var.R2.getTag() == null) {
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
    @Override // zua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        yv1 yv1Var = this.s0;
        oz ozVar = yv1Var.w;
        int i12 = (measuredWidth - yv1Var.Vb) - yv1Var.Wb;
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
                int i15 = i14 & yv7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    h = vs8.h(i12, measuredWidth2, 2, yv1Var.Vb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = yv1Var.Vb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) yv1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) yv1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) yv1Var).actionBar;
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
                            if (childAt != yv1Var.va && childAt != yv1Var.Ga && childAt != yv1Var.Y && !(childAt instanceof zm5) && childAt != yv1Var.r0) {
                                if (childAt instanceof nhe) {
                                    i10 = yv1Var.jb;
                                } else if (childAt == yv1Var.j1) {
                                    aVar3 = ((e) yv1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) yv1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (yv1Var.e0.a1(childAt)) {
                                    if (!nm.E) {
                                        z2 = ((e) yv1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = yv1Var.e0.getBottom();
                                        }
                                    }
                                    i9 = yv1Var.e0.getTop() - childAt.getMeasuredHeight();
                                    M = nm.M(1.0f);
                                    i9 += M;
                                } else {
                                    rs1 rs1Var = yv1Var.e0;
                                    if (rs1Var != null && (childAt == rs1Var.G2 || childAt == rs1Var.F2)) {
                                        i9 = vs8.C(7.0f, ozVar.e(), i9);
                                        i6 -= nm.M(3.0f);
                                    } else if (childAt == yv1Var.P2) {
                                        i9 = vs8.C(7.0f, ozVar.e(), i9);
                                    } else if (rs1Var != null && childAt == rs1Var.i1) {
                                        i9 = vs8.C(9.0f, ozVar.e(), i9);
                                    } else if (childAt == yv1Var.E0 || childAt == yv1Var.C0 || childAt == yv1Var.q3 || childAt == yv1Var.r3 || childAt == yv1Var.s3) {
                                        i10 = yv1Var.jb;
                                    } else if (childAt != yv1Var.V) {
                                        aVar = ((e) yv1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (yv1Var.isInPreviewMode()) {
                                                M = nm.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == yv1Var.Q8) {
                                            aVar2 = ((e) yv1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != yv1Var.u3 && childAt != yv1Var.v3 && childAt != yv1Var.B0) {
                                            if (childAt instanceof wb7) {
                                                i9 = nm.m;
                                            } else if (childAt != yv1Var.Z) {
                                                if (childAt != yv1Var.g4) {
                                                }
                                            }
                                        }
                                    } else if (rs1Var.g1()) {
                                        i9 -= nm.M(48.0f);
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
                    h = (measuredWidth - yv1Var.Wb) - measuredWidth2;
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
        yv1Var.W7();
        yv1Var.Y7();
        yv1Var.Od(false, false);
        K();
        yv1Var.M5();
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
        n41 n41Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        xr1 xr1Var;
        r7 r7Var;
        a aVar7;
        r7 r7Var2;
        q6 q6Var;
        a aVar8;
        r7 r7Var3;
        qzc qzcVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        yv1 yv1Var = this.s0;
        oz ozVar = yv1Var.w;
        int i7 = (size - yv1Var.Vb) - yv1Var.Wb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        u65 u65Var = yv1Var.R.a;
        if (u65Var instanceof y65) {
            y65 y65Var = (y65) u65Var;
            y65Var.h = i7;
            y65Var.n = size2;
        }
        int i8 = 0;
        if (this.c0 != i7) {
            yv1Var.Y4 = false;
            this.c0 = makeMeasureSpec;
            z4 = ((e) yv1Var).inPreviewMode;
            if (z4 || (qzcVar = yv1Var.f) == null || !qzcVar.self) {
                yv1Var.ta = false;
            } else {
                hua titleTextView = yv1Var.t1.getTitleTextView();
                if (i7 - nm.M(152.0f) > nm.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !yv1Var.ua;
                    yv1Var.ta = z5;
                    if (!z5 || yv1Var.ua || n6f.x(yv1Var.f)) {
                        xr1Var = yv1Var.t1;
                        if (xr1Var != null && xr1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) yv1Var.t1.getLayoutParams()).rightMargin = nm.M(yv1Var.k4 != 3 && ((r7Var = yv1Var.q0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        xr1 xr1Var2 = yv1Var.t1;
                        if (xr1Var2 != null && xr1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) yv1Var.t1.getLayoutParams()).rightMargin = nm.M(52.0f);
                        }
                    }
                    if (yv1Var.ta) {
                        r7 r7Var4 = yv1Var.n0;
                        if (r7Var4 != null) {
                            r7Var4.S(40);
                        }
                        r7 r7Var5 = yv1Var.t0;
                        if (r7Var5 != null) {
                            r7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) yv1Var).actionBar;
                        if (!aVar8.r0 && (r7Var3 = yv1Var.t0) != null) {
                            r7Var3.setVisibility(0);
                        }
                        r7 r7Var6 = yv1Var.n0;
                        if (r7Var6 != null) {
                            r7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) yv1Var).actionBar;
                    if (!aVar7.r0 && (q6Var = yv1Var.u0) != null) {
                        q6Var.e((yv1Var.ua || yv1Var.ta) ? 8 : 0);
                    }
                    r7Var2 = yv1Var.n0;
                    if (r7Var2 != null) {
                        rzc rzcVar = yv1Var.z8;
                        if (yv1Var.ua) {
                            r7Var2.u(32);
                        } else if (rzcVar != null && rzcVar.phone_calls_available) {
                            r7Var2.S(32);
                        }
                    }
                    yv1Var.Y4 = false;
                } else {
                    yv1Var.ta = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            xr1Var = yv1Var.t1;
            if (xr1Var != null) {
                ((ViewGroup.MarginLayoutParams) yv1Var.t1.getLayoutParams()).rightMargin = nm.M(yv1Var.k4 != 3 && ((r7Var = yv1Var.q0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (yv1Var.ta) {
            }
            aVar7 = ((e) yv1Var).actionBar;
            if (!aVar7.r0) {
                q6Var.e((yv1Var.ua || yv1Var.ta) ? 8 : 0);
            }
            r7Var2 = yv1Var.n0;
            if (r7Var2 != null) {
            }
            yv1Var.Y4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) yv1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) yv1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) yv1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + yv1Var.Xa >= nm.M(20.0f);
        if (this.b0 != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (yv1Var.Ya > 0 && keyboardHeight <= nm.M(20.0f)) {
            i3 = yv1Var.Ya;
            yv1Var.Xa = i3;
        } else if (keyboardHeight <= nm.M(20.0f)) {
            i3 = yv1Var.e0.Z0() ? yv1Var.e0.getEmojiPadding() : 0;
            yv1Var.Xa = i3;
        } else {
            yv1Var.Xa = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + yv1Var.Xa >= nm.M(20.0f);
        if (MediaController.x().y0 != null && MediaController.x().y0.t4() && z6 != z7) {
            for (int i9 = 0; i9 < yv1Var.E0.getChildCount(); i9++) {
                View childAt = yv1Var.E0.getChildAt(i9);
                if (childAt instanceof od2) {
                    xa7 messageObject = ((od2) childAt).getMessageObject();
                    if (messageObject.t4() && MediaController.x().H(messageObject)) {
                        yv1Var.E0.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0) {
                            yv1Var.G0.h1(U, (int) (((((yv1Var.E0.getMeasuredHeight() - yv1Var.Y9) - yv1Var.kb) + ((this.f + yv1Var.Xa) - r1)) - (z7 ? nm.u : nm.g3(yv1Var.p8(), fna.B0))) / 2.0f), false);
                            yv1Var.H0.g(U);
                            this.L.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(yv1Var.e0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) yv1Var).inPreviewMode;
                            if (!z || yv1Var.yb) {
                                this.a0 = 0;
                            } else {
                                this.a0 = yv1Var.e0.getMeasuredHeight();
                            }
                            yv1Var.jb = 0;
                            yv1Var.kb = 0;
                            if (fna.f() && !yv1Var.yb && yv1Var.L != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = yv1Var.M;
                                yv1Var.jb = i11;
                                yv1Var.kb = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != yv1Var.e0) {
                                    aVar4 = ((e) yv1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == yv1Var.E0 || childAt2 == yv1Var.C0 || (childAt2 instanceof nhe)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(10.0f), yv1Var.jb + size2 + yv1Var.kb), TLObject.FLAG_30));
                                        } else if (childAt2 == yv1Var.V) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = nm.M(10.0f);
                                            int i13 = i10 - this.a0;
                                            z3 = ((e) yv1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, nm.M((yv1Var.e0.g1() ? 48 : i8) + 2) + (i13 - (z3 ? nm.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == yv1Var.u3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            yv1Var.u3.setInternalPadding(nm.M(12.0f) + ozVar.e() + ((int) yv1Var.Kd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == yv1Var.v3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - ozVar.e()) - ((int) yv1Var.Kd)) - nm.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == yv1Var.j1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (yv1Var.e0.a1(childAt2)) {
                                            lz1 lz1Var = yv1Var.e0.z2;
                                            if (childAt2 == lz1Var && lz1Var != null) {
                                                i12 = lz1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) yv1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.a0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, nm.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (nm.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.a0) + measuredHeight) - nm.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, nm.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            js1 js1Var = yv1Var.b2;
                                            if (childAt2 == js1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) js1Var.getLayoutParams();
                                                x77 adapter = yv1Var.b2.getAdapter();
                                                if (adapter.A0 == null || adapter.l0) {
                                                    yv1Var.b2.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    yv1Var.b2.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == yv1Var.D9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + yv1Var.jb;
                                                if (keyboardHeight <= nm.M(20.0f) || getLayoutParams().height >= 0 || yv1Var.yb) {
                                                    qu1 qu1Var = yv1Var.D9;
                                                    qu1Var.d0 = 0;
                                                    qu1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    qu1 qu1Var2 = yv1Var.D9;
                                                    qu1Var2.d0 = keyboardHeight;
                                                    qu1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof wb7) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - nm.m) - nm.n, TLObject.FLAG_30));
                                            } else if (childAt2 == yv1Var.k2) {
                                                aVar5 = ((e) yv1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) yv1Var).actionBar;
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
                            if (yv1Var.X4) {
                                yv1Var.Y4 = true;
                                yv1Var.W7();
                                yv1Var.Y7();
                                yv1Var.X4 = false;
                                cs1 cs1Var = yv1Var.E0;
                                cs1Var.measure(View.MeasureSpec.makeMeasureSpec(cs1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(yv1Var.E0.getMeasuredHeight(), TLObject.FLAG_30));
                                yv1Var.Y4 = false;
                            }
                            i5 = yv1Var.S4;
                            if (i5 != -1) {
                                nm.h3(new xe((Object) this, i5, (byte) 21));
                                yv1Var.S4 = -1;
                            }
                            n41Var = n41.x;
                            if (n41Var != null && yv1Var.nd != null) {
                                n41Var.l();
                            }
                            yv1Var.l5();
                            this.b0 = size2;
                        }
                    }
                }
            }
        }
        ey1 ey1Var = yv1Var.e0.P4;
        nm.r(ey1Var);
        ey1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(yv1Var.e0, makeMeasureSpec, 0, i2, 0);
        z = ((e) yv1Var).inPreviewMode;
        if (z) {
        }
        this.a0 = 0;
        yv1Var.jb = 0;
        yv1Var.kb = 0;
        if (fna.f()) {
            int i112 = yv1Var.M;
            yv1Var.jb = i112;
            yv1Var.kb = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (yv1Var.X4) {
        }
        i5 = yv1Var.S4;
        if (i5 != -1) {
        }
        n41Var = n41.x;
        if (n41Var != null) {
            n41Var.l();
        }
        yv1Var.l5();
        this.b0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        yv1 yv1Var = this.s0;
        vm0.d(yv1Var.Y8, yv1Var.fragmentView);
        yv1Var.Z8.d();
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
        yv1 yv1Var = this.s0;
        yv1Var.ba = i2;
        yv1Var.W7();
        yv1Var.Y7();
    }
}
