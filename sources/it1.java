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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.l;
import org.telegram.ui.Components.s;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class it1 extends gla {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final gt1 j0;
    public final gt1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final /* synthetic */ ku1 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [gt1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [gt1] */
    public it1(ku1 ku1Var, Context context, hm5 hm5Var) {
        super(context, hm5Var);
        this.s0 = ku1Var;
        final byte b = 0;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new jk5(this) { // from class: gt1
            public final /* synthetic */ it1 b;

            {
                this.b = this;
            }

            @Override // jk5
            public final void b(lcb lcbVar, RectF rectF) {
                byte b2 = b;
                lcbVar.b = true;
            }

            @Override // jk5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        ku1 ku1Var2 = this.b.s0;
                        if (ku1Var2.E0.f1() && ku1Var2.E0.getOverScrollMode() != 2) {
                            ku1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            ku1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = ku1Var2.E0.getChildCount();
                                cr1 cr1Var = ku1Var2.E0;
                                if (i >= childCount) {
                                    cr1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = cr1Var.getChildAt(i);
                                    if (!ku1Var2.ib(childAt, rectF)) {
                                        if (childAt instanceof nb2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            nb2 nb2Var = (nb2) childAt;
                                            if (nb2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, nb2Var.c0);
                                                nb2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            ku1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (nb2Var.v2()) {
                                                canvas.save();
                                                canvas.translate(nb2Var.getX(), nb2Var.getY());
                                                nb2Var.k1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof pl1;
                                            cr1 cr1Var2 = ku1Var2.E0;
                                            if (z) {
                                                cr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((pl1) childAt).G(canvas);
                                                canvas.restore();
                                            } else {
                                                cr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        it1 it1Var = this.b;
                        ku1 ku1Var3 = it1Var.s0;
                        RectF rectF2 = it1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, it1Var.getWidth(), it1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = ku1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, eve.k0(eve.q1(f * 0.85f, ku1Var3.getThemedColor(eve.X5))));
                            }
                            mm0.b(it1Var.j0, canvas, rectF, ku1Var3.E0, it1Var, i2);
                            pv pvVar = ku1Var3.e4;
                            if (pvVar != null) {
                                mm0.b(pvVar, canvas, rectF, pvVar, it1Var, i3);
                            }
                            lr1 lr1Var = ku1Var3.J1;
                            if (lr1Var != null && lr1Var.getVisibility() == 0) {
                                int childCount2 = ku1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = ku1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof su1) && childAt2.getVisibility() == 0) {
                                        it1 it1Var2 = ((su1) childAt2).a.q1;
                                        mm0.a(it1Var2.k0, canvas, rectF, it1Var2, it1Var);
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
        this.k0 = new jk5(this) { // from class: gt1
            public final /* synthetic */ it1 b;

            {
                this.b = this;
            }

            @Override // jk5
            public final void b(lcb lcbVar, RectF rectF) {
                byte b22 = b2;
                lcbVar.b = true;
            }

            @Override // jk5
            public final void e(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        ku1 ku1Var2 = this.b.s0;
                        if (ku1Var2.E0.f1() && ku1Var2.E0.getOverScrollMode() != 2) {
                            ku1Var2.E0.e(canvas, rectF);
                            break;
                        } else {
                            ku1Var2.E0.I1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = ku1Var2.E0.getChildCount();
                                cr1 cr1Var = ku1Var2.E0;
                                if (i >= childCount) {
                                    cr1Var.J1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = cr1Var.getChildAt(i);
                                    if (!ku1Var2.ib(childAt, rectF)) {
                                        if (childAt instanceof nb2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            nb2 nb2Var = (nb2) childAt;
                                            if (nb2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, nb2Var.c0);
                                                nb2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            ku1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                            if (nb2Var.v2()) {
                                                canvas.save();
                                                canvas.translate(nb2Var.getX(), nb2Var.getY());
                                                nb2Var.k1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof pl1;
                                            cr1 cr1Var2 = ku1Var2.E0;
                                            if (z) {
                                                cr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((pl1) childAt).G(canvas);
                                                canvas.restore();
                                            } else {
                                                cr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        it1 it1Var = this.b;
                        ku1 ku1Var3 = it1Var.s0;
                        RectF rectF2 = it1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, it1Var.getWidth(), it1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = ku1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, eve.k0(eve.q1(f * 0.85f, ku1Var3.getThemedColor(eve.X5))));
                            }
                            mm0.b(it1Var.j0, canvas, rectF, ku1Var3.E0, it1Var, i2);
                            pv pvVar = ku1Var3.e4;
                            if (pvVar != null) {
                                mm0.b(pvVar, canvas, rectF, pvVar, it1Var, i3);
                            }
                            lr1 lr1Var = ku1Var3.J1;
                            if (lr1Var != null && lr1Var.getVisibility() == 0) {
                                int childCount2 = ku1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = ku1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof su1) && childAt2.getVisibility() == 0) {
                                        it1 it1Var2 = ((su1) childAt2).a.q1;
                                        mm0.a(it1Var2.k0, canvas, rectF, it1Var2, it1Var);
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
        this.L = new ht1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        ku1 ku1Var = this.s0;
        ku1Var.q1.setTranslationY(f);
        aVar = ((e) ku1Var).actionBar;
        aVar.setTranslationY(0.0f);
        es1 es1Var = ku1Var.fc;
        if (es1Var != null) {
            es1Var.setTranslationY(ku1Var.H1 != null ? r2.getCurrentHeight() : 0);
        }
        yh5 yh5Var = ku1Var.P1;
        if (yh5Var != null) {
            yh5Var.setTranslationY(0.0f);
        }
        yh5 yh5Var2 = ku1Var.O1;
        if (yh5Var2 != null) {
            yh5Var2.setTranslationY(0.0f);
        }
        ku1Var.j1.setTranslationY(0.0f);
        ku1Var.V.setTranslationY(0.0f);
        ku1Var.ca = 0.0f;
        ku1Var.q1.setBackgroundTranslation(0);
        s sVar = ku1Var.u3;
        if (sVar != null) {
            sVar.B0 = 0.0f;
            sVar.f0();
        }
        c91 c91Var = ku1Var.R2;
        if (c91Var != null) {
            om0 om0Var = (om0) c91Var.b;
            om0Var.u = 0.0f;
            om0Var.d.invalidate();
        }
        ku1Var.setFragmentPanTranslationOffset(0);
        ku1Var.W7();
    }

    @Override // gla
    public final boolean H() {
        return false;
    }

    @Override // gla
    public final boolean I() {
        return false;
    }

    @Override // gla
    public final int J() {
        f51 f51Var = this.s0.c2;
        if (f51Var == null || !f51Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // gla
    public final void M(Drawable drawable) {
        ku1 ku1Var = this.s0;
        c4g c4gVar = ku1Var.c0;
        f25 c = c4gVar.c(drawable);
        float B = pm.B(c4gVar.b(c));
        float B2 = pm.B(c4gVar.a(c));
        ku1Var.Nc = B <= 0.721f;
        ku1Var.Oc = B2 <= 0.9f;
        ku1Var.R.a = c;
        o25 o25Var = ku1Var.N;
        if (o25Var != null) {
            Iterator it = o25Var.w.iterator();
            while (it.hasNext()) {
                xm0 xm0Var = ((zm0) it.next()).k0;
                if (xm0Var != null) {
                    xm0Var.h = true;
                }
            }
        }
        o25 o25Var2 = ku1Var.O;
        if (o25Var2 != null) {
            Iterator it2 = o25Var2.w.iterator();
            while (it2.hasNext()) {
                xm0 xm0Var2 = ((zm0) it2.next()).k0;
                if (xm0Var2 != null) {
                    xm0Var2.h = true;
                }
            }
        }
        xy1 xy1Var = ku1Var.d0;
        if (xy1Var != null) {
            xy1Var.setOverlayColor(yda.B0 ? ku1Var.getThemedColor(eve.pa) : 0);
            ku1Var.d0.invalidate();
        }
        r92 r92Var = ku1Var.Y;
        if (r92Var != null) {
            r92Var.invalidate();
        }
        ku1Var.q1.invalidate();
        Iterator it3 = ku1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        ku1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, nb2 nb2Var, int i) {
        int save = canvas.save();
        ku1 ku1Var = this.s0;
        float x = nb2Var.getX() + ku1Var.E0.getLeft();
        float y = nb2Var.getY() + ku1Var.E0.getY() + nb2Var.getPaddingTop();
        float alpha = nb2Var.a() ? nb2Var.getAlpha() : 1.0f;
        canvas.clipRect(ku1Var.E0.getLeft(), f, ku1Var.E0.getRight(), ((((ku1Var.E0.getY() + ku1Var.E0.getMeasuredHeight()) - ku1Var.kb) - ku1Var.w.e()) - ku1Var.Jd) - pm.M(9.0f));
        canvas.translate(x, y);
        nb2Var.setInvalidatesParent(true);
        if (i == 0) {
            nb2Var.D1(alpha, canvas, true);
        } else if (i == 1) {
            nb2Var.j1(canvas, alpha);
        } else if (i == 2) {
            nb2Var.R0(alpha, canvas, nb2Var.getCurrentPosition() != null && (nb2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = nb2Var.getCurrentPosition() != null && (nb2Var.getCurrentPosition().l & 1) == 0;
            nb2Var.W0(canvas, alpha);
            if (!z) {
                nb2Var.s1(canvas, alpha, null);
            }
        } else if (i == 4 && ((nb2Var.getCurrentPosition() == null || (nb2Var.getCurrentPosition().l & 1) != 0) && ku1Var.l9 != null)) {
            float f2 = (ku1Var.g9 * ku1Var.j9) / 0.2f;
            canvas.save();
            nb2Var.x1(canvas, ku1Var.l9, f2, ku1Var.h9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            nb2Var.y1(this, canvas, ku1Var.m9, ku1Var.l9, f2);
            canvas.restore();
        }
        nb2Var.setInvalidatesParent(false);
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
        c91 c91Var;
        a aVar;
        n57 n57Var;
        boolean z;
        boolean z2;
        qq1 qq1Var;
        n57 n57Var2;
        s sVar;
        a aVar2;
        a aVar3;
        ku1 ku1Var = this.s0;
        boolean z3 = false;
        if ((ku1Var.i9 == null && ((ArrayList) ku1Var.va.b).size() <= 0) || (view != ku1Var.C1 && view != ku1Var.q3 && view != ku1Var.r3 && view != ku1Var.S9 && view != ku1Var.Ga && view != ku1Var.x2 && view != null && view != ku1Var.R3 && view != ku1Var.S3)) {
            if ((view != ku1Var.R3 || !PhotoViewer.s0().W0()) && (!ku1Var.Ba || view != ku1Var.E0)) {
                if (ku1Var.Ta) {
                    aVar3 = ((e) ku1Var).actionBar;
                }
                if (view != ku1Var.u3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (c91Var = ku1Var.R2) != null && c91Var.a() && ku1Var.R2.getTag() != null) {
                            aVar = ((e) ku1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        n57Var = MediaController.x().y0;
                        if (n57Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == ku1Var.Q8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) ku1Var).actionBar;
                    } else {
                        if (view != ku1Var.E0) {
                            if (view != ku1Var.Y) {
                            }
                        }
                        n57Var = MediaController.x().y0;
                        if (n57Var == null && n57Var.T == 0) {
                            z = n57Var.u4();
                            if (z || n57.Z4(n57Var.k)) {
                                z2 = true;
                                if (view == ku1Var.Q8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-ku1Var.wa) - (ku1Var.Da != 0.0f ? (ku1Var.E0.getMeasuredHeight() - ku1Var.wa) * ku1Var.Da : 0.0f));
                                    if (n57Var != null && n57Var.D == 5) {
                                        if (eve.e3 != null && ku1Var.S8.d) {
                                            int g3 = pm.g3(ku1Var.p8(), yda.B0);
                                            int x = ((int) view.getX()) - pm.M(3.0f);
                                            int y = ((int) view.getY()) - pm.M(2.0f);
                                            canvas.save();
                                            canvas.scale(ku1Var.Q8.getScaleX(), ku1Var.Q8.getScaleY(), view.getX(), view.getY());
                                            eve.e3.setAlpha(jq7.d4);
                                            dsb I0 = n57Var.I0();
                                            jp9 W1 = I0 != null ? n57Var.W1(ip9.a(I0.id)) : null;
                                            if (W1 != null) {
                                                ko9 ko9Var = ku1Var.T8;
                                                if (ko9Var == null) {
                                                    ko9Var = new ko9();
                                                    ku1Var.T8 = ko9Var;
                                                }
                                                ko9Var.f(W1, Math.max(0L, MediaController.x().A(n57Var)));
                                                eve.e3.a(canvas, ku1Var.T8.d(view.getX(), view.getY(), g3, pm.M(1.0f)));
                                            } else {
                                                eve.e3.setBounds(x, y, pm.M(6.0f) + x + g3, pm.M(6.0f) + g3 + y);
                                                eve.e3.draw(canvas);
                                            }
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-pm.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == ku1Var.Y && (sVar = ku1Var.u3) != null && sVar.getVisibility() == 0) {
                                    super.drawChild(canvas, ku1Var.u3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == ku1Var.E0 && n57Var.D != 5 && (qq1Var = ku1Var.Q8) != null && qq1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-ku1Var.wa) - (ku1Var.Da != 0.0f ? (ku1Var.E0.getMeasuredHeight() - ku1Var.wa) * ku1Var.Da : 0.0f)) + ku1Var.xa);
                                    super.drawChild(canvas, ku1Var.Q8, j);
                                    if (ku1Var.R8 != null) {
                                        canvas.save();
                                        canvas.translate(ku1Var.R8.getX(), ku1Var.E0.getY() + ku1Var.R8.getTop());
                                        nb2 nb2Var = ku1Var.R8;
                                        if (z) {
                                            nb2Var.v1(canvas);
                                            invalidate();
                                            ku1Var.R8.invalidate();
                                        } else {
                                            nb2Var.l1(canvas);
                                            nb2 nb2Var2 = ku1Var.R8;
                                            if (!nb2Var2.oa && ((n57Var2 = nb2Var2.W5) == null || n57Var2.D != 27)) {
                                                nb2Var2.D1(nb2Var2.getAlpha(), canvas, true);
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
                        if (view == ku1Var.Q8) {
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
        ku1 ku1Var = this.s0;
        return view == ku1Var.R2 || view == ku1Var.J1 || view == ku1Var.S9 || view == ku1Var.d0 || view == ku1Var.d4 || view == ku1Var.r0 || (view instanceof bka);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        ku1 ku1Var = this.s0;
        pr1 pr1Var = ku1Var.e0;
        if (pr1Var == null || view != pr1Var.q0) {
            super.addView(view, i, layoutParams);
        } else {
            xy1 xy1Var = ku1Var.d0;
            int indexOfChild = xy1Var != null ? indexOfChild(xy1Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        pr1 pr1Var2 = ku1Var.e0;
        if (pr1Var2 != null && view == pr1Var2.q0) {
            lq0 lq0Var = (lq0) view;
            lq0Var.setBackgroundDrawable(ku1Var.P.c(lq0Var.c, ku1Var.I, false));
        }
        pr1 pr1Var3 = ku1Var.e0;
        if (pr1Var3 == null || view != (lVar = pr1Var3.G2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(ku1Var.P);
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
        it1 it1Var;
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
        pl1 pl1Var;
        i57 i57Var;
        nb2 nb2Var;
        f57 f57Var;
        i57 i57Var2;
        int i3;
        View view;
        int i4;
        ArrayList arrayList5;
        nb2 nb2Var2;
        ArrayList arrayList6;
        jz jzVar;
        Integer num;
        float f6;
        float f7;
        boolean z;
        jr1 jr1Var;
        float f8;
        float f9;
        pr1 pr1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        View view2;
        float f14;
        float f15;
        float f16;
        f57 f57Var2;
        Integer num2;
        float f17;
        float f18;
        it1 it1Var2;
        b69 b69Var;
        pl1 pl1Var2;
        float f19;
        float f20;
        float f21;
        View view3;
        Canvas canvas5;
        float f22;
        float f23;
        float f24;
        float f25;
        gx1 gx1Var;
        nb2 nb2Var3;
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
        er1 er1Var;
        it1 it1Var3 = this;
        ku1 ku1Var = it1Var3.s0;
        jz jzVar2 = ku1Var.w;
        ArrayList arrayList7 = ku1Var.K6;
        ku1Var.e0.C3();
        ku1Var.jd();
        if (ku1Var.ab || ((er1Var = ku1Var.F0) != null && er1Var.k())) {
            ku1Var.ab = false;
            ku1Var.xd();
        }
        ku1Var.Qd(false, false);
        ku1Var.zd();
        yh5 yh5Var = ku1Var.z2;
        if (yh5Var != null && yh5Var.c0) {
            yh5Var.B();
        }
        yh5 yh5Var2 = ku1Var.B2;
        if (yh5Var2 != null && yh5Var2.c0) {
            yh5Var2.B();
        }
        float f28 = 0.2f;
        float f29 = 2.0f;
        if (ku1Var.Ta) {
            aVar10 = ((e) ku1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), it1Var3.getMeasuredWidth(), it1Var3.getMeasuredHeight(), (int) (ku1Var.Ua * 255.0f), 31);
            float f30 = (ku1Var.Ua * 0.2f) + 0.8f;
            canvas2.scale(f30, f30, it1Var3.getMeasuredWidth() / 2.0f, it1Var3.getMeasuredHeight() / 2.0f);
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
            nb2 nb2Var4 = (nb2) arrayList7.get(i7);
            j57 j57Var = nb2Var4.getMessageObject().N1;
            if (j57Var != null) {
                canvas2.save();
                aVar7 = ((e) ku1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) ku1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) ku1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    yr1 yr1Var = ku1Var.H1;
                    int currentHeight = measuredHeight + (yr1Var != null ? yr1Var.getCurrentHeight() : 0);
                    nr1 nr1Var = ku1Var.I1;
                    int currentHeight2 = currentHeight + (nr1Var != null ? nr1Var.getCurrentHeight() : 0);
                    z3 = ((e) ku1Var).inPreviewMode;
                    i5 = currentHeight2 + (z3 ? pm.m : 0);
                } else {
                    i5 = 0;
                }
                f26 = f29;
                f27 = f28;
                canvas2.clipRect(0.0f, i5 + ku1Var.Z9, it1Var3.getWidth(), it1Var3.getHeight());
                ImageReceiver photoImage = nb2Var4.getPhotoImage();
                nb2Var4.getLocationInWindow(pm.R);
                int topViewEnterProgress = (int) ((ku1Var.e0.getTopViewEnterProgress() * pm.M(48.0f)) + ((int) s98.t(1.0f, j57Var.g, nb2Var4.getTranslationY(), r9[1])));
                boolean z4 = j57Var.h;
                float f31 = j57Var.e;
                float f32 = j57Var.b;
                float f33 = topViewEnterProgress;
                if (z4) {
                    canvas2.translate(f31, pm.V1(f32, f33, j57Var.g));
                } else {
                    canvas2.translate(f31, pm.V1(f32, photoImage.r() + f33, j57Var.g));
                }
                float f34 = j57Var.d;
                canvas2.scale(f34, f34);
                if (!j57Var.h) {
                    canvas2.translate(-photoImage.q(), -photoImage.r());
                }
                nb2Var4.setTimeAlpha(j57Var.f);
                nb2Var4.draw(canvas2);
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
        if (ku1Var.l9 == null || ku1Var.i9 == null) {
            if (ku1Var.c9 != null) {
                ku1Var.d9.reset();
                float measuredWidth = it1Var3.getMeasuredWidth() / ku1Var.a9.getWidth();
                ku1Var.d9.postScale(measuredWidth, measuredWidth);
                ku1Var.b9.setLocalMatrix(ku1Var.d9);
                ku1Var.c9.setAlpha((int) (ku1Var.k9 * 255.0f));
                if (ku1Var.c9.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, it1Var3.getMeasuredWidth(), it1Var3.getMeasuredHeight(), ku1Var.c9);
                }
            } else {
                ku1Var.e9.setAlpha((int) (ku1Var.g9 * 255.0f * (ku1Var.i9 != null ? ku1Var.j9 : 1.0f)));
                if (ku1Var.e9.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, it1Var3.getMeasuredWidth(), it1Var3.getMeasuredHeight(), ku1Var.e9);
                }
            }
        }
        if (ku1Var.l9 != null && ku1Var.n9) {
            it1Var3.invalidate();
        }
        View view4 = ku1Var.i9;
        if (view4 != null) {
            if (view4 == ku1Var.C1) {
                float f37 = ku1Var.j9;
                if (f37 < 1.0f) {
                    ku1Var.e9.setAlpha((int) ((1.0f - f37) * ku1Var.g9 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, it1Var3.getMeasuredWidth(), it1Var3.getMeasuredHeight(), ku1Var.e9);
                } else {
                    canvas3 = canvas;
                }
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (ku1Var.j9 < 1.0f) {
                    canvas3 = canvas;
                    canvas3.saveLayerAlpha(ku1Var.i9.getLeft(), ku1Var.i9.getTop(), ku1Var.i9.getRight(), ku1Var.i9.getBottom(), (int) (ku1Var.j9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                }
                canvas3.translate(ku1Var.i9.getLeft(), ku1Var.i9.getTop());
                View view5 = ku1Var.i9;
                aVar6 = ((e) ku1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(ku1Var.i9.getX() - ku1Var.i9.getLeft(), 0.0f);
                    float measuredWidth2 = ku1Var.i9.getMeasuredWidth() / f35;
                    float measuredHeight2 = ku1Var.i9.getMeasuredHeight() / f35;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, ku1Var.f9);
                }
                ku1Var.i9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f38 = ku1Var.j9;
                if (f38 < 1.0f) {
                    ku1Var.e9.setAlpha((int) ((1.0f - f38) * ku1Var.g9 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, it1Var3.getMeasuredWidth(), it1Var3.getMeasuredHeight(), ku1Var.e9);
                }
            } else {
                canvas3 = canvas;
                float y = ((ku1Var.E0.getY() + ku1Var.Y9) - ku1Var.aa) - pm.M(4.0f);
                View view6 = ku1Var.i9;
                i57 currentMessagesGroup = view6 instanceof nb2 ? ((nb2) view6).getCurrentMessagesGroup() : null;
                int childCount = ku1Var.E0.getChildCount();
                int i8 = 0;
                boolean z5 = false;
                while (true) {
                    arrayList = it1Var3.f0;
                    f4 = 20.0f;
                    arrayList2 = it1Var3.e0;
                    arrayList3 = it1Var3.d0;
                    f3 = f2;
                    arrayList4 = it1Var3.g0;
                    if (i8 >= childCount) {
                        break;
                    }
                    View childAt = ku1Var.E0.getChildAt(i8);
                    if (childAt instanceof nb2) {
                        nb2Var = (nb2) childAt;
                        i57Var = nb2Var.getCurrentMessagesGroup();
                        f57Var = nb2Var.getCurrentPosition();
                        pl1Var = null;
                    } else {
                        pl1Var = childAt instanceof pl1 ? (pl1) childAt : null;
                        i57Var = null;
                        nb2Var = null;
                        f57Var = null;
                    }
                    float f39 = y;
                    if ((childAt == ku1Var.i9 || (currentMessagesGroup != null && currentMessagesGroup == i57Var)) && childAt.getAlpha() != f3) {
                        if (z5 || nb2Var == null || currentMessagesGroup == null) {
                            i57Var2 = currentMessagesGroup;
                            i3 = childCount;
                            view = childAt;
                            i4 = i8;
                            arrayList5 = arrayList;
                            nb2Var2 = nb2Var;
                            arrayList6 = arrayList4;
                            jzVar = jzVar2;
                            num = null;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            h57 h57Var = currentMessagesGroup.m;
                            i57Var2 = currentMessagesGroup;
                            nb2 nb2Var5 = h57Var.m;
                            i3 = childCount;
                            if (nb2Var5 != null) {
                                float a2 = nb2Var5.a2(true);
                                float f40 = h57Var.a + a2 + h57Var.e;
                                float f41 = h57Var.b + h57Var.f;
                                float f42 = h57Var.c + a2 + h57Var.g;
                                float f43 = f41;
                                float f44 = h57Var.d + h57Var.h;
                                if (!h57Var.j) {
                                    f43 = h57Var.m.getTranslationY() + f43;
                                    f44 = h57Var.m.getTranslationY() + f44;
                                }
                                float M = f43 < (ku1Var.Y9 - ((float) ku1Var.aa)) - ((float) pm.M(20.0f)) ? (ku1Var.Y9 - ku1Var.aa) - pm.M(20.0f) : f43;
                                view = childAt;
                                float M2 = f44 > ((float) (pm.M(20.0f) + ku1Var.E0.getMeasuredHeight())) ? pm.M(20.0f) + ku1Var.E0.getMeasuredHeight() : f44;
                                i4 = i8;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= size2) {
                                        nb2Var3 = nb2Var;
                                        z2 = true;
                                        break;
                                    }
                                    int i10 = size2;
                                    n57 n57Var = (n57) arrayList8.get(i9);
                                    ArrayList arrayList9 = arrayList8;
                                    int i11 = i9;
                                    if (ku1Var.t6[n57.E0(n57Var.k) == ku1Var.q6 ? (char) 0 : (char) 1].indexOfKey(n57Var.j1()) < 0) {
                                        nb2Var3 = nb2Var;
                                        z2 = false;
                                        break;
                                    } else {
                                        i9 = i11 + 1;
                                        arrayList8 = arrayList9;
                                        size2 = i10;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - jzVar2.e()) - ku1Var.Jd) - pm.M(9.0f);
                                jr1 jr1Var2 = ku1Var.b2;
                                float d = measuredHeight3 - (jr1Var2 != null ? jr1Var2.d() : f3);
                                jr1 jr1Var3 = ku1Var.b2;
                                canvas3.clipRect(f3, f39 + (jr1Var3 != null ? jr1Var3.e() : f3), getMeasuredWidth(), d);
                                canvas3.translate(f3, ku1Var.E0.getY());
                                boolean z6 = h57Var.k;
                                boolean z7 = h57Var.l;
                                arrayList6 = arrayList4;
                                jzVar = jzVar2;
                                nb2Var2 = nb2Var3;
                                num = null;
                                f6 = 1.0f;
                                h57Var.m.K0(canvas, (int) f40, (int) M, (int) f42, (int) M2, z6, z7, z2, 0);
                                canvas.restore();
                                z = true;
                                if (nb2Var2 != null && nb2Var2.getPhotoImage().E()) {
                                    invalidate();
                                }
                                float left = ku1Var.E0.getLeft();
                                float right = ku1Var.E0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - jzVar.e()) - ku1Var.Jd) - ku1Var.C7(y7f.c)) - pm.M(f7);
                                jr1Var = ku1Var.b2;
                                if (jr1Var == null) {
                                    float max = Math.max(0.0f, jr1Var.e());
                                    f9 = Math.max(0.0f, ku1Var.b2.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                pr1Var = ku1Var.e0;
                                if (pr1Var != null && (gx1Var = pr1Var.q0) != null) {
                                    f9 = Math.max(f9, !gx1Var.f ? 0.0f : Math.max(0.0f, gx1Var.getMeasuredHeight() - (gx1Var.c.getTranslationY() + gx1Var.e)));
                                }
                                float f45 = f39 + f8;
                                float f46 = measuredHeight4 - f9;
                                if (nb2Var2 != null || !nb2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + ku1Var.E0.getLeft());
                                    f45 = Math.max(f45, view.getY() + ku1Var.E0.getY());
                                    right = Math.min(right, view.getX() + ku1Var.E0.getLeft() + view.getMeasuredWidth());
                                    f46 = Math.min(f46, view.getY() + ku1Var.E0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f46;
                                f11 = f45;
                                float f47 = right;
                                float max2 = Math.max(left, ku1Var.x7());
                                if (f11 >= f10) {
                                    float alpha = view.getAlpha();
                                    if (nb2Var2 != null && i57Var2 == null && ku1.c8(nb2Var2)) {
                                        alpha *= Utilities.l(ku1Var.k9);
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
                                    if (nb2Var2 != null) {
                                        nb2Var2.setInvalidatesParent(true);
                                        nb2Var2.setScrimReaction(ku1Var.l9);
                                    } else if (pl1Var != null) {
                                        pl1Var.setInvalidatesParent(true);
                                        pl1Var.setScrimReaction(ku1Var.l9);
                                    }
                                    canvas4.clipRect(f15, f25, f16, f13);
                                    canvas4.translate(view.getX() + ku1Var.E0.getLeft(), view.getY() + ku1Var.E0.getY());
                                    if (nb2Var2 != null && i57Var2 == null && nb2Var2.L0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, nb2Var2.getPaddingTop());
                                        nb2Var2.M0(canvas4, true, false);
                                        canvas4.restore();
                                    }
                                    if (nb2Var2 != null && i57Var2 == null) {
                                        nb2Var2.d1(canvas4, ku1Var.k9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (nb2Var2 == null || !nb2Var2.v2()) {
                                        f12 = f25;
                                        f14 = 0.0f;
                                    } else {
                                        canvas4.save();
                                        f12 = f25;
                                        f14 = 0.0f;
                                        canvas4.translate(0.0f, nb2Var2.getPaddingTop());
                                        nb2Var2.k1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (pl1Var != null) {
                                        pl1Var.G(canvas4);
                                    }
                                    canvas4.restore();
                                    if (nb2Var2 != null) {
                                        nb2Var2.setInvalidatesParent(false);
                                        nb2Var2.setScrimReaction(num);
                                    } else if (pl1Var != null) {
                                        pl1Var.setInvalidatesParent(false);
                                        pl1Var.setScrimReaction(num);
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
                                f57Var2 = f57Var;
                                if (f57Var2 != null) {
                                    if (nb2Var2 != null) {
                                    }
                                    num2 = ku1Var.l9;
                                    if (num2 == null && nb2Var2 != null && i57Var2 == null) {
                                        if (ku1Var.c9 != null) {
                                            ku1Var.d9.reset();
                                            float measuredWidth3 = getMeasuredWidth() / ku1Var.a9.getWidth();
                                            ku1Var.d9.postScale(measuredWidth3, measuredWidth3);
                                            ku1Var.b9.setLocalMatrix(ku1Var.d9);
                                            ku1Var.c9.setAlpha((int) (ku1Var.k9 * 255.0f));
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ku1Var.c9);
                                        } else {
                                            f20 = f16;
                                            f21 = f15;
                                            view3 = view2;
                                            ku1Var.e9.setAlpha((int) (ku1Var.g9 * 255.0f * ku1Var.j9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ku1Var.e9);
                                        }
                                        if (f11 < f10) {
                                            float f48 = (ku1Var.g9 * ku1Var.j9) / f36;
                                            float alpha2 = view3.getAlpha() * ku1Var.j9;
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
                                            canvas5.translate(view3.getX() + ku1Var.E0.getLeft(), view3.getY() + ku1Var.E0.getY() + view3.getPaddingTop());
                                            nb2Var2.x1(canvas5, ku1Var.l9, f48, ku1Var.h9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + ku1Var.E0.getLeft(), view3.getY() + ku1Var.E0.getY() + view3.getPaddingTop());
                                            f17 = f22;
                                            f18 = f39;
                                            nb2Var2.y1(this, canvas5, ku1Var.m9, ku1Var.l9, f48);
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
                                        if (num2 != null && pl1Var != null) {
                                            b69 b69Var2 = pl1Var.d0;
                                            if (ku1Var.c9 == null) {
                                                ku1Var.d9.reset();
                                                float measuredWidth4 = getMeasuredWidth() / ku1Var.a9.getWidth();
                                                ku1Var.d9.postScale(measuredWidth4, measuredWidth4);
                                                ku1Var.b9.setLocalMatrix(ku1Var.d9);
                                                ku1Var.c9.setAlpha((int) (ku1Var.k9 * 255.0f));
                                                it1Var2 = this;
                                                pl1Var2 = pl1Var;
                                                b69Var = b69Var2;
                                                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ku1Var.c9);
                                            } else {
                                                it1Var2 = this;
                                                b69Var = b69Var2;
                                                pl1Var2 = pl1Var;
                                                ku1Var.e9.setAlpha((int) (ku1Var.g9 * 255.0f * ku1Var.j9));
                                                canvas.drawRect(0.0f, 0.0f, it1Var2.getMeasuredWidth(), it1Var2.getMeasuredHeight(), ku1Var.e9);
                                            }
                                            if (f11 < f10) {
                                                float f54 = (ku1Var.g9 * ku1Var.j9) / f36;
                                                float alpha3 = view7.getAlpha() * ku1Var.j9;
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
                                                canvas3.translate(view7.getX() + ku1Var.E0.getLeft(), view7.getY() + ku1Var.E0.getY() + view7.getPaddingTop());
                                                Integer num3 = ku1Var.l9;
                                                boolean z8 = ku1Var.h9;
                                                b69Var.getClass();
                                                pl1 pl1Var3 = pl1Var2;
                                                pl1Var3.c0(f17, f17);
                                                b69 b69Var3 = b69Var;
                                                b69Var3.A = f54;
                                                b69Var3.B = z8;
                                                b69Var3.d(canvas3, pl1Var3.A0.c, num3);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + ku1Var.E0.getLeft(), view7.getY() + ku1Var.E0.getY() + view7.getPaddingTop());
                                                int i14 = ku1Var.m9;
                                                Integer num4 = ku1Var.l9;
                                                b69Var3.getClass();
                                                pl1Var3.c0(f17, f17);
                                                b69Var3.A = f54;
                                                b69Var3.f(it1Var2, canvas3, i14, num4);
                                                canvas3.restore();
                                            }
                                            canvas3 = canvas;
                                        }
                                    }
                                    it1Var2 = this;
                                    canvas3 = canvas;
                                } else if (!f57Var2.h) {
                                    if (f57Var2.a == 0) {
                                    }
                                    if (f57Var2 != null || (f57Var2.l & nb2Var2.y()) != 0) {
                                        arrayList5.add(nb2Var2);
                                    }
                                    if (f57Var2 != null) {
                                        int i15 = f57Var2.l;
                                        if ((i15 & 8) != 0) {
                                        }
                                        num2 = ku1Var.l9;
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
                                            b69 b69Var22 = pl1Var.d0;
                                            if (ku1Var.c9 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                            canvas3 = canvas;
                                        }
                                        it1Var2 = this;
                                        canvas3 = canvas;
                                    }
                                    arrayList6.add(nb2Var2);
                                    num2 = ku1Var.l9;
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
                                    it1Var2 = this;
                                    canvas3 = canvas;
                                }
                                if (f57Var2 != null || f57Var2.h) {
                                    arrayList3.add(nb2Var2);
                                }
                                if (f57Var2 != null || (f57Var2.a == 0 && f57Var2.c == 0 && nb2Var2.u2())) {
                                    arrayList2.add(nb2Var2);
                                }
                                if (f57Var2 != null) {
                                }
                                arrayList5.add(nb2Var2);
                                if (f57Var2 != null) {
                                }
                                arrayList6.add(nb2Var2);
                                num2 = ku1Var.l9;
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
                                it1Var2 = this;
                                canvas3 = canvas;
                            } else {
                                view = childAt;
                                i4 = i8;
                                arrayList5 = arrayList;
                                nb2Var2 = nb2Var;
                                arrayList6 = arrayList4;
                                jzVar = jzVar2;
                                num = null;
                                f6 = 1.0f;
                            }
                        }
                        z = z5;
                        if (nb2Var2 != null) {
                            invalidate();
                        }
                        float left2 = ku1Var.E0.getLeft();
                        float right2 = ku1Var.E0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - jzVar.e()) - ku1Var.Jd) - ku1Var.C7(y7f.c)) - pm.M(f7);
                        jr1Var = ku1Var.b2;
                        if (jr1Var == null) {
                        }
                        pr1Var = ku1Var.e0;
                        if (pr1Var != null) {
                            f9 = Math.max(f9, !gx1Var.f ? 0.0f : Math.max(0.0f, gx1Var.getMeasuredHeight() - (gx1Var.c.getTranslationY() + gx1Var.e)));
                        }
                        float f452 = f39 + f8;
                        float f462 = measuredHeight42 - f9;
                        if (nb2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + ku1Var.E0.getLeft());
                        f452 = Math.max(f452, view.getY() + ku1Var.E0.getY());
                        right2 = Math.min(right2, view.getX() + ku1Var.E0.getLeft() + view.getMeasuredWidth());
                        f462 = Math.min(f462, view.getY() + ku1Var.E0.getY() + view.getMeasuredHeight());
                        f10 = f462;
                        f11 = f452;
                        float f472 = right2;
                        float max22 = Math.max(left2, ku1Var.x7());
                        if (f11 >= f10) {
                        }
                        f57Var2 = f57Var;
                        if (f57Var2 != null) {
                        }
                        if (f57Var2 != null) {
                        }
                        arrayList3.add(nb2Var2);
                        if (f57Var2 != null) {
                        }
                        arrayList2.add(nb2Var2);
                        if (f57Var2 != null) {
                        }
                        arrayList5.add(nb2Var2);
                        if (f57Var2 != null) {
                        }
                        arrayList6.add(nb2Var2);
                        num2 = ku1Var.l9;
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
                        it1Var2 = this;
                        canvas3 = canvas;
                    } else {
                        f6 = 1.0f;
                        i57Var2 = currentMessagesGroup;
                        i3 = childCount;
                        i4 = i8;
                        z = z5;
                        jzVar = jzVar2;
                        f17 = f3;
                        f18 = f39;
                        it1Var2 = this;
                    }
                    i8 = i4 + 1;
                    y = f18;
                    it1Var3 = it1Var2;
                    jzVar2 = jzVar;
                    f = f6;
                    currentMessagesGroup = i57Var2;
                    childCount = i3;
                    f2 = f17;
                    z5 = z;
                }
                it1Var = it1Var3;
                i57 i57Var3 = currentMessagesGroup;
                f5 = f;
                float f55 = y;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i16 = 0; i16 < size3; i16++) {
                        it1Var.S(canvas3, f55, (nb2) arrayList3.get(i16), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i17 = i2; i17 < size4; i17++) {
                        it1Var.S(canvas3, f55, (nb2) arrayList2.get(i17), 1);
                    }
                    arrayList2.clear();
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i18 = i2; i18 < size5; i18++) {
                        nb2 nb2Var6 = (nb2) arrayList.get(i18);
                        if (nb2Var6.getCurrentPosition() != null || nb2Var6.getTransitionParams().x0) {
                            it1Var.S(canvas3, f55, nb2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i19 = i2; i19 < size6; i19++) {
                        nb2 nb2Var7 = (nb2) arrayList4.get(i19);
                        if (nb2Var7.getCurrentPosition() != null || nb2Var7.getTransitionParams().x0) {
                            it1Var.S(canvas3, f55, nb2Var7, 3);
                        }
                    }
                }
                if (ku1Var.l9 != null && i57Var3 != null) {
                    if (ku1Var.c9 != null) {
                        ku1Var.d9.reset();
                        float measuredWidth5 = it1Var.getMeasuredWidth() / ku1Var.a9.getWidth();
                        ku1Var.d9.postScale(measuredWidth5, measuredWidth5);
                        ku1Var.b9.setLocalMatrix(ku1Var.d9);
                        ku1Var.c9.setAlpha((int) (ku1Var.k9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, it1Var.getMeasuredWidth(), it1Var.getMeasuredHeight(), ku1Var.c9);
                        canvas3 = canvas;
                    } else {
                        ku1Var.e9.setAlpha((int) (ku1Var.g9 * 255.0f * ku1Var.j9));
                        canvas.drawRect(0.0f, 0.0f, it1Var.getMeasuredWidth(), it1Var.getMeasuredHeight(), ku1Var.e9);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i20 = i2; i20 < size7; i20++) {
                        nb2 nb2Var8 = (nb2) arrayList4.get(i20);
                        if (nb2Var8.getCurrentPosition() != null || nb2Var8.getTransitionParams().x0) {
                            it1Var.S(canvas3, f55, nb2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
                if (ku1Var.l9 == null) {
                    float f56 = ku1Var.j9;
                    if (f56 < f5) {
                        if (ku1Var.c9 != null) {
                            ku1Var.d9.reset();
                            float measuredWidth6 = it1Var.getMeasuredWidth() / ku1Var.a9.getWidth();
                            ku1Var.d9.postScale(measuredWidth6, measuredWidth6);
                            ku1Var.b9.setLocalMatrix(ku1Var.d9);
                            ku1Var.c9.setAlpha((int) (ku1Var.k9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, it1Var.getMeasuredWidth(), it1Var.getMeasuredHeight(), ku1Var.c9);
                            canvas3 = canvas;
                        } else {
                            ku1Var.e9.setAlpha((int) ((f5 - f56) * ku1Var.g9 * 255.0f));
                            canvas.drawRect(0.0f, 0.0f, it1Var.getMeasuredWidth(), it1Var.getMeasuredHeight(), ku1Var.e9);
                            canvas3 = canvas;
                        }
                    }
                }
            }
            it1Var = it1Var3;
            f5 = 1.0f;
            f3 = 0.0f;
            f4 = 20.0f;
            if (ku1Var.l9 == null) {
            }
        } else {
            canvas3 = canvas;
            it1Var = it1Var3;
            f3 = 0.0f;
            f4 = 20.0f;
        }
        if (ku1Var.i9 != null || ((ArrayList) ku1Var.va.b).size() > 0) {
            jr1 jr1Var4 = ku1Var.b2;
            if (jr1Var4 == null || jr1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, ku1Var.C1, SystemClock.uptimeMillis());
            }
            ir1 ir1Var = ku1Var.q3;
            if (ir1Var != null && ir1Var.getTag() != null) {
                super.drawChild(canvas3, ku1Var.q3, SystemClock.uptimeMillis());
            }
            hr1 hr1Var = ku1Var.r3;
            if (hr1Var != null && hr1Var.getTag() != null) {
                super.drawChild(canvas3, ku1Var.r3, SystemClock.uptimeMillis());
            }
            gk4 gk4Var = ku1Var.S9;
            if (gk4Var != null) {
                super.drawChild(canvas3, gk4Var, SystemClock.uptimeMillis());
            }
            s47 s47Var = ku1Var.Ga;
            if (s47Var != null) {
                super.drawChild(canvas3, s47Var, SystemClock.uptimeMillis());
            }
            yh5 yh5Var3 = ku1Var.x2;
            if (yh5Var3 != null) {
                super.drawChild(canvas3, yh5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = ku1Var.R3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, ku1Var.R3, SystemClock.uptimeMillis());
            }
            is1 is1Var = ku1Var.S3;
            if (is1Var != null && is1Var.getVisibility() == 0) {
                super.drawChild(canvas3, ku1Var.S3, SystemClock.uptimeMillis());
            }
            yh5 yh5Var4 = ku1Var.Q1;
            if (yh5Var4 != null && yh5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, ku1Var.Q1, SystemClock.uptimeMillis());
            }
            us1 us1Var = ku1Var.U1;
            if (us1Var != null && us1Var.getVisibility() == 0) {
                super.drawChild(canvas3, ku1Var.U1, SystemClock.uptimeMillis());
            }
            yh5 yh5Var5 = ku1Var.S1;
            if (yh5Var5 != null && yh5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, ku1Var.S1, SystemClock.uptimeMillis());
            }
            pr1 pr1Var2 = ku1Var.e0;
            if (pr1Var2 != null && pr1Var2.P != null) {
                canvas3.save();
                canvas3.translate(ku1Var.e0.P.getX() + ku1Var.e0.getX(), ku1Var.e0.P.getY() + ku1Var.e0.getY());
                ku1Var.e0.P.draw(canvas3);
                canvas3.restore();
            }
        }
        if (ku1Var.Ya > 0 && it1Var.f < pm.M(f4)) {
            int themedColor = ku1Var.getThemedColor(eve.X5);
            Paint paint = it1Var.h0;
            if (paint == null) {
                paint = new Paint();
                it1Var.h0 = paint;
            }
            if (it1Var.i0 != themedColor) {
                it1Var.i0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, it1Var.getMeasuredHeight() - ku1Var.Ya, it1Var.getMeasuredWidth(), it1Var.getMeasuredHeight(), it1Var.h0);
            canvas3 = canvas6;
        }
        rc2 rc2Var = ku1Var.ya;
        if (rc2Var != null && rc2Var.W > f3 && !rc2Var.V) {
            int inputBubbleTop = (int) ku1Var.Y.getInputBubbleTop();
            int inputBubbleBottom = (int) ku1Var.Y.getInputBubbleBottom();
            ku1 ku1Var2 = ku1Var.Ca;
            int i21 = inputBubbleTop - ((int) ((ku1Var2 == null ? f3 : ku1Var2.xa) * ku1Var.Da));
            rc2 rc2Var2 = ku1Var.ya;
            it1Var.getMeasuredWidth();
            rc2Var2.b(canvas3, i21, inputBubbleBottom);
        }
        if (ku1Var.Ca != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, it1Var.getMeasuredWidth(), it1Var.getMeasuredHeight(), (int) (ku1Var.Da * 255.0f), 31);
            canvas3 = canvas;
            ku1Var.Ca.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        ku1Var.gb.e(canvas3);
        if (i6 >= 0) {
            canvas3.restore();
        }
        if (ku1Var.Ta) {
            canvas3.save();
            aVar = ((e) ku1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) ku1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) ku1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) ku1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (ku1Var.Ua * 255.0f), 31);
            aVar5 = ((e) ku1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        ku1 ku1Var = this.s0;
        if (ku1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            ku1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        hs1 hs1Var;
        ku1 ku1Var = this.s0;
        gz1 gz1Var = ku1Var.g4;
        if (gz1Var != null) {
            gz1Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (hs1Var = ku1Var.ob) == null || !hs1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        hs1Var.a(true);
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
        wr1 wr1Var;
        hm5 hm5Var;
        hm5 hm5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        ku1 ku1Var = this.s0;
        gz1 gz1Var = ku1Var.g4;
        if (gz1Var != null) {
            gz1Var.f();
        }
        if (pm.E || ku1Var.isInBubbleMode()) {
            d24 emojiView = ku1Var.e0.getEmojiView();
            pr1 pr1Var = ku1Var.e0;
            y = emojiView != null ? pr1Var.getEmojiView().getY() : pr1Var.getY();
        } else {
            y = ku1Var.e0.getY();
        }
        View view = ku1Var.i9;
        if (view != null) {
            aVar = ((e) ku1Var).actionBar;
        }
        pr1 pr1Var2 = ku1Var.e0;
        if (pr1Var2 == null || !pr1Var2.r4 || motionEvent.getY() >= y) {
            ku1Var.P9 = motionEvent.getY();
            pte m = ku1Var.D9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!ku1Var.D9.w() || !ku1Var.D9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                lr1 lr1Var = ku1Var.J1;
                if (lr1Var != null) {
                    if (ku1Var.N3 != null) {
                        z = lr1Var.B(motionEvent);
                        if (ku1Var.J1.L) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !ku1Var.D9.w() || (motionEvent.getY() >= ku1Var.E0.getTop() && motionEvent.getY() <= ku1Var.E0.getBottom())) {
                            wr1Var = ku1Var.fb;
                            if (!wr1Var.n) {
                                return wr1Var.h(motionEvent);
                            }
                            mi4 mi4Var = mi4.h;
                            if (mi4Var == null || !mi4Var.b) {
                                if (ku1Var.isInPreviewMode() && ku1Var.sa) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (ku1Var.C1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                yy6 yy6Var = ku1Var.C1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (yy6Var != null) {
                                                    ((ou1) yy6Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = pm.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], pm.M(56.0f) + i4, pm.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        yq1 yq1Var = ku1Var.t1;
                                        if (yq1Var != null) {
                                            yq1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = pm.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], ku1Var.t1.getMeasuredWidth() + i5, ku1Var.t1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.m0 = motionEvent.getX();
                                                    this.n0 = motionEvent.getY();
                                                    this.o0 = SystemClock.elapsedRealtime();
                                                    this.p0 = z3;
                                                    yq1 yq1Var2 = ku1Var.t1;
                                                    if (yq1Var2 != null) {
                                                        yq1Var2.l0.c(z3);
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
                                        yq1 yq1Var3 = ku1Var.t1;
                                        if (yq1Var3 != null) {
                                            yq1Var3.l0.c(false);
                                        }
                                        if (this.p0 || (o3i.a(this.m0, this.n0, motionEvent.getX(), motionEvent.getY()) < pm.M(6.0f) && SystemClock.elapsedRealtime() - this.o0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.p0) {
                                                hm5Var2 = ((e) ku1Var).parentLayout;
                                                ku1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) hm5Var2).S(ProfileActivity.m3(ku1Var.q6));
                                            } else {
                                                hm5Var = ((e) ku1Var).parentLayout;
                                                ((ActionBarLayout) hm5Var).p();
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
                                od0 od0Var = (od0) mi4.G().e;
                                if (od0Var != null) {
                                    od0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (ku1Var.D9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = lr1Var.e;
                        if (lr1Var.L) {
                            lr1Var.M = true;
                            lr1Var.L = false;
                            lr1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                lr1Var.F(view2, lr1Var.H ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            lr1Var.d = 0;
                            lr1Var.c = 1.0f;
                            irf irfVar = lr1Var.Q;
                            if (irfVar != null) {
                                irfVar.g(1.0f, 0, lr1Var.b);
                            }
                            lr1Var.x(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                wr1Var = ku1Var.fb;
                if (!wr1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ku1 ku1Var = this.s0;
        d7f d7fVar = ku1Var.r0;
        float progress = (view == d7fVar || (view != null && (view == this.P || view == this.Q)) || view == ku1Var.d0 || (view instanceof bka) || d7fVar == null) ? 0.0f : d7fVar.getProgress() * ku1Var.r0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public ku1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(eve.oa);
        ColorDrawable colorDrawable = this.q0;
        if (colorDrawable != null && this.r0 == themedColor) {
            return colorDrawable;
        }
        ColorDrawable colorDrawable2 = new ColorDrawable(themedColor);
        this.q0 = colorDrawable2;
        this.r0 = themedColor;
        return colorDrawable2;
    }

    @Override // gla
    public int getKeyboardHeight() {
        if (this.s0.yb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // gla
    public Drawable getNewDrawable() {
        if (yda.B0) {
            return getCompactBackground();
        }
        Drawable m = this.s0.Na.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // gla
    public boolean getNewDrawableMotion() {
        mbd mbdVar = this.s0.Na.g;
        if (mbdVar == null) {
            return super.getNewDrawableMotion();
        }
        nbd nbdVar = mbdVar.settings;
        return nbdVar != null && nbdVar.motion;
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        hm5 hm5Var;
        hm5 hm5Var2;
        hm5 hm5Var3;
        View view;
        super.onAttachedToWindow();
        ku1 ku1Var = this.s0;
        if (ku1Var.yb) {
            this.L.b = ku1Var.q1;
        } else {
            hm5Var = ((e) ku1Var).parentLayout;
            if (hm5Var != null) {
                hm5Var2 = ((e) ku1Var).parentLayout;
                if (((ActionBarLayout) hm5Var2).b) {
                    kb kbVar = this.L;
                    hm5Var3 = ((e) ku1Var).parentLayout;
                    kbVar.b = (FrameLayout) hm5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.L.c();
        ku1Var.e0.setAdjustPanLayoutHelper(this.L);
        n57 n57Var = MediaController.x().y0;
        if (n57Var != null && ((n57Var.u4() || n57.Z4(n57Var.k)) && n57Var.T == 0 && n57.E0(n57Var.k) == ku1Var.q6)) {
            MediaController.x().o0(ku1Var.l6(false), ku1Var.S8, ku1Var.Q8, true);
        }
        rc2 rc2Var = ku1Var.ya;
        if (rc2Var != null) {
            rc2Var.J.H();
            en enVar = rc2Var.p0;
            if (enVar != null && (view = rc2Var.e0) != null) {
                enVar.b(view);
            }
            jq7.f(rc2Var.i0).b(rc2Var, 2);
        }
        ku1Var.gb.i();
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        View view;
        super.onDetachedFromWindow();
        this.L.d();
        ku1 ku1Var = this.s0;
        rc2 rc2Var = ku1Var.ya;
        if (rc2Var != null) {
            jq7.f(rc2Var.i0).n(rc2Var, 2);
            rc2Var.J.J();
            en enVar = rc2Var.p0;
            if (enVar != null && (view = rc2Var.e0) != null) {
                enVar.o(view);
            }
            rc2Var.U = 0.0f;
            rc2Var.T = 0L;
            ku1Var.ya = null;
        }
        ku1Var.gb.j();
        pm.h3(new ud((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ku1 ku1Var;
        c91 c91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (c91Var = (ku1Var = this.s0).R2) == null || !c91Var.a() || ku1Var.R2.getTag() == null) {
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
    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        ku1 ku1Var = this.s0;
        jz jzVar = ku1Var.w;
        int i12 = (measuredWidth - ku1Var.Vb) - ku1Var.Wb;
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
                int i15 = i14 & jq7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    h = qm8.h(i12, measuredWidth2, 2, ku1Var.Vb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = ku1Var.Vb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) ku1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) ku1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) ku1Var).actionBar;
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
                            if (childAt != ku1Var.va && childAt != ku1Var.Ga && childAt != ku1Var.Y && !(childAt instanceof zh5) && childAt != ku1Var.r0) {
                                if (childAt instanceof pte) {
                                    i10 = ku1Var.jb;
                                } else if (childAt == ku1Var.j1) {
                                    aVar3 = ((e) ku1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) ku1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (ku1Var.e0.b1(childAt)) {
                                    if (!pm.E) {
                                        z2 = ((e) ku1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = ku1Var.e0.getBottom();
                                        }
                                    }
                                    i9 = ku1Var.e0.getTop() - childAt.getMeasuredHeight();
                                    M = pm.M(1.0f);
                                    i9 += M;
                                } else {
                                    pr1 pr1Var = ku1Var.e0;
                                    if (pr1Var != null && (childAt == pr1Var.G2 || childAt == pr1Var.F2)) {
                                        i9 = qm8.C(7.0f, jzVar.e(), i9);
                                        i6 -= pm.M(3.0f);
                                    } else if (childAt == ku1Var.P2) {
                                        i9 = qm8.C(7.0f, jzVar.e(), i9);
                                    } else if (pr1Var != null && childAt == pr1Var.i1) {
                                        i9 = qm8.C(9.0f, jzVar.e(), i9);
                                    } else if (childAt == ku1Var.E0 || childAt == ku1Var.C0 || childAt == ku1Var.q3 || childAt == ku1Var.r3 || childAt == ku1Var.s3) {
                                        i10 = ku1Var.jb;
                                    } else if (childAt != ku1Var.V) {
                                        aVar = ((e) ku1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (ku1Var.isInPreviewMode()) {
                                                M = pm.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == ku1Var.Q8) {
                                            aVar2 = ((e) ku1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != ku1Var.u3 && childAt != ku1Var.v3 && childAt != ku1Var.B0) {
                                            if (childAt instanceof k67) {
                                                i9 = pm.m;
                                            } else if (childAt != ku1Var.Z) {
                                                if (childAt != ku1Var.g4) {
                                                }
                                            }
                                        }
                                    } else if (pr1Var.h1()) {
                                        i9 -= pm.M(48.0f);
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
                    h = (measuredWidth - ku1Var.Wb) - measuredWidth2;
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
        ku1Var.W7();
        ku1Var.Y7();
        ku1Var.Qd(false, false);
        K();
        ku1Var.M5();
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
        w31 w31Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        yq1 yq1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        s6 s6Var;
        a aVar8;
        t7 t7Var3;
        w8d w8dVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ku1 ku1Var = this.s0;
        jz jzVar = ku1Var.w;
        int i7 = (size - ku1Var.Vb) - ku1Var.Wb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        f25 f25Var = ku1Var.R.a;
        if (f25Var instanceof j25) {
            j25 j25Var = (j25) f25Var;
            j25Var.h = i7;
            j25Var.n = size2;
        }
        int i8 = 0;
        if (this.c0 != i7) {
            ku1Var.Y4 = false;
            this.c0 = makeMeasureSpec;
            z4 = ((e) ku1Var).inPreviewMode;
            if (z4 || (w8dVar = ku1Var.f) == null || !w8dVar.self) {
                ku1Var.ta = false;
            } else {
                nka titleTextView = ku1Var.t1.getTitleTextView();
                if (i7 - pm.M(152.0f) > pm.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !ku1Var.ua;
                    ku1Var.ta = z5;
                    if (!z5 || ku1Var.ua || hif.x(ku1Var.f)) {
                        yq1Var = ku1Var.t1;
                        if (yq1Var != null && yq1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) ku1Var.t1.getLayoutParams()).rightMargin = pm.M(ku1Var.k4 != 3 && ((t7Var = ku1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        yq1 yq1Var2 = ku1Var.t1;
                        if (yq1Var2 != null && yq1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) ku1Var.t1.getLayoutParams()).rightMargin = pm.M(52.0f);
                        }
                    }
                    if (ku1Var.ta) {
                        t7 t7Var4 = ku1Var.n0;
                        if (t7Var4 != null) {
                            t7Var4.T(40);
                        }
                        t7 t7Var5 = ku1Var.t0;
                        if (t7Var5 != null) {
                            t7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) ku1Var).actionBar;
                        if (!aVar8.r0 && (t7Var3 = ku1Var.t0) != null) {
                            t7Var3.setVisibility(0);
                        }
                        t7 t7Var6 = ku1Var.n0;
                        if (t7Var6 != null) {
                            t7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) ku1Var).actionBar;
                    if (!aVar7.r0 && (s6Var = ku1Var.u0) != null) {
                        s6Var.e((ku1Var.ua || ku1Var.ta) ? 8 : 0);
                    }
                    t7Var2 = ku1Var.n0;
                    if (t7Var2 != null) {
                        x8d x8dVar = ku1Var.z8;
                        if (ku1Var.ua) {
                            t7Var2.u(32);
                        } else if (x8dVar != null && x8dVar.phone_calls_available) {
                            t7Var2.T(32);
                        }
                    }
                    ku1Var.Y4 = false;
                } else {
                    ku1Var.ta = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            yq1Var = ku1Var.t1;
            if (yq1Var != null) {
                ((ViewGroup.MarginLayoutParams) ku1Var.t1.getLayoutParams()).rightMargin = pm.M(ku1Var.k4 != 3 && ((t7Var = ku1Var.q0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (ku1Var.ta) {
            }
            aVar7 = ((e) ku1Var).actionBar;
            if (!aVar7.r0) {
                s6Var.e((ku1Var.ua || ku1Var.ta) ? 8 : 0);
            }
            t7Var2 = ku1Var.n0;
            if (t7Var2 != null) {
            }
            ku1Var.Y4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) ku1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) ku1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) ku1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + ku1Var.Xa >= pm.M(20.0f);
        if (this.b0 != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (ku1Var.Ya > 0 && keyboardHeight <= pm.M(20.0f)) {
            i3 = ku1Var.Ya;
            ku1Var.Xa = i3;
        } else if (keyboardHeight <= pm.M(20.0f)) {
            i3 = ku1Var.e0.a1() ? ku1Var.e0.getEmojiPadding() : 0;
            ku1Var.Xa = i3;
        } else {
            ku1Var.Xa = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + ku1Var.Xa >= pm.M(20.0f);
        if (MediaController.x().y0 != null && MediaController.x().y0.u4() && z6 != z7) {
            for (int i9 = 0; i9 < ku1Var.E0.getChildCount(); i9++) {
                View childAt = ku1Var.E0.getChildAt(i9);
                if (childAt instanceof nb2) {
                    n57 messageObject = ((nb2) childAt).getMessageObject();
                    if (messageObject.u4() && MediaController.x().H(messageObject)) {
                        ku1Var.E0.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U >= 0) {
                            ku1Var.G0.h1(U, (int) (((((ku1Var.E0.getMeasuredHeight() - ku1Var.Y9) - ku1Var.kb) + ((this.f + ku1Var.Xa) - r1)) - (z7 ? pm.u : pm.g3(ku1Var.p8(), yda.B0))) / 2.0f), false);
                            ku1Var.H0.g(U);
                            this.L.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(ku1Var.e0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) ku1Var).inPreviewMode;
                            if (!z || ku1Var.yb) {
                                this.a0 = 0;
                            } else {
                                this.a0 = ku1Var.e0.getMeasuredHeight();
                            }
                            ku1Var.jb = 0;
                            ku1Var.kb = 0;
                            if (yda.f() && !ku1Var.yb && ku1Var.L != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = ku1Var.M;
                                ku1Var.jb = i11;
                                ku1Var.kb = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != ku1Var.e0) {
                                    aVar4 = ((e) ku1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == ku1Var.E0 || childAt2 == ku1Var.C0 || (childAt2 instanceof pte)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), ku1Var.jb + size2 + ku1Var.kb), TLObject.FLAG_30));
                                        } else if (childAt2 == ku1Var.V) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = pm.M(10.0f);
                                            int i13 = i10 - this.a0;
                                            z3 = ((e) ku1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, pm.M((ku1Var.e0.h1() ? 48 : i8) + 2) + (i13 - (z3 ? pm.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == ku1Var.u3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            ku1Var.u3.setInternalPadding(pm.M(12.0f) + jzVar.e() + ((int) ku1Var.Kd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == ku1Var.v3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - jzVar.e()) - ((int) ku1Var.Kd)) - pm.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == ku1Var.j1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (ku1Var.e0.b1(childAt2)) {
                                            xx1 xx1Var = ku1Var.e0.z2;
                                            if (childAt2 == xx1Var && xx1Var != null) {
                                                i12 = xx1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) ku1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.a0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, pm.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (pm.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.a0) + measuredHeight) - pm.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, pm.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            jr1 jr1Var = ku1Var.b2;
                                            if (childAt2 == jr1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jr1Var.getLayoutParams();
                                                u27 adapter = ku1Var.b2.getAdapter();
                                                if (adapter.A0 == null || adapter.l0) {
                                                    ku1Var.b2.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    ku1Var.b2.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == ku1Var.D9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + ku1Var.jb;
                                                if (keyboardHeight <= pm.M(20.0f) || getLayoutParams().height >= 0 || ku1Var.yb) {
                                                    jt1 jt1Var = ku1Var.D9;
                                                    jt1Var.d0 = 0;
                                                    jt1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    jt1 jt1Var2 = ku1Var.D9;
                                                    jt1Var2.d0 = keyboardHeight;
                                                    jt1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof k67) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - pm.m) - pm.n, TLObject.FLAG_30));
                                            } else if (childAt2 == ku1Var.k2) {
                                                aVar5 = ((e) ku1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) ku1Var).actionBar;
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
                            if (ku1Var.X4) {
                                ku1Var.Y4 = true;
                                ku1Var.W7();
                                ku1Var.Y7();
                                ku1Var.X4 = false;
                                cr1 cr1Var = ku1Var.E0;
                                cr1Var.measure(View.MeasureSpec.makeMeasureSpec(cr1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ku1Var.E0.getMeasuredHeight(), TLObject.FLAG_30));
                                ku1Var.Y4 = false;
                            }
                            i5 = ku1Var.S4;
                            if (i5 != -1) {
                                pm.h3(new ze((Object) this, i5, (byte) 21));
                                ku1Var.S4 = -1;
                            }
                            w31Var = w31.x;
                            if (w31Var != null && ku1Var.nd != null) {
                                w31Var.l();
                            }
                            ku1Var.l5();
                            this.b0 = size2;
                        }
                    }
                }
            }
        }
        sw1 sw1Var = ku1Var.e0.P4;
        pm.r(sw1Var);
        sw1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(ku1Var.e0, makeMeasureSpec, 0, i2, 0);
        z = ((e) ku1Var).inPreviewMode;
        if (z) {
        }
        this.a0 = 0;
        ku1Var.jb = 0;
        ku1Var.kb = 0;
        if (yda.f()) {
            int i112 = ku1Var.M;
            ku1Var.jb = i112;
            ku1Var.kb = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (ku1Var.X4) {
        }
        i5 = ku1Var.S4;
        if (i5 != -1) {
        }
        w31Var = w31.x;
        if (w31Var != null) {
            w31Var.l();
        }
        ku1Var.l5();
        this.b0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ku1 ku1Var = this.s0;
        mm0.d(ku1Var.Y8, ku1Var.fragmentView);
        ku1Var.Z8.d();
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
        ku1 ku1Var = this.s0;
        ku1Var.ba = i2;
        ku1Var.W7();
        ku1Var.Y7();
    }
}
