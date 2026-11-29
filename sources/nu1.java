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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nu1 extends rpa {
    public long A0;
    public boolean B0;
    public ColorDrawable C0;
    public final /* synthetic */ zv1 D0;
    public int m0;
    public int n0;
    public int o0;
    public final ArrayList p0;
    public final ArrayList q0;
    public final ArrayList r0;
    public final ArrayList s0;
    public Paint t0;
    public int u0;
    public final lu1 v0;
    public final lu1 w0;
    public final RectF x0;
    public float y0;
    public float z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [lu1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [lu1] */
    public nu1(zv1 zv1Var, Context context, qm5 qm5Var) {
        super(context, qm5Var);
        this.D0 = zv1Var;
        final byte b = 0;
        this.m0 = 0;
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.v0 = new sk5(this) { // from class: lu1
            public final /* synthetic */ nu1 b;

            {
                this.b = this;
            }

            @Override // sk5
            public final void a(rhb rhbVar, RectF rectF) {
                byte b2 = b;
                rhbVar.b = true;
            }

            @Override // sk5
            public final void g(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zv1 zv1Var2 = this.b.D0;
                        if (zv1Var2.A0.b1() && zv1Var2.A0.getOverScrollMode() != 2) {
                            zv1Var2.A0.g(canvas, rectF);
                            break;
                        } else {
                            zv1Var2.A0.B1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = zv1Var2.A0.getChildCount();
                                wr1 wr1Var = zv1Var2.A0;
                                if (i >= childCount) {
                                    wr1Var.C1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = wr1Var.getChildAt(i);
                                    if (!zv1Var2.Ya(childAt, rectF)) {
                                        if (childAt instanceof bd2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            bd2 bd2Var = (bd2) childAt;
                                            if (bd2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, bd2Var.W);
                                                bd2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            zv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (bd2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(bd2Var.getX(), bd2Var.getY());
                                                bd2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof dm1;
                                            wr1 wr1Var2 = zv1Var2.A0;
                                            if (z) {
                                                wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((dm1) childAt).K(canvas);
                                                canvas.restore();
                                            } else {
                                                wr1Var2.drawChild(canvas, childAt, uptimeMillis);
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
                        zv1 zv1Var3 = nu1Var.D0;
                        RectF rectF2 = nu1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nu1Var.getWidth(), nu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zv1Var3.xd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, brb.l0(brb.p1(f * 0.85f, zv1Var3.getThemedColor(brb.d6))));
                            }
                            ul0.b(nu1Var.v0, canvas, rectF, zv1Var3.A0, nu1Var, i2);
                            fv fvVar = zv1Var3.a4;
                            if (fvVar != null) {
                                ul0.b(fvVar, canvas, rectF, fvVar, nu1Var, i3);
                            }
                            is1 is1Var = zv1Var3.F1;
                            if (is1Var != null && is1Var.getVisibility() == 0) {
                                int childCount2 = zv1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zv1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof hw1) && childAt2.getVisibility() == 0) {
                                        nu1 nu1Var2 = ((hw1) childAt2).a.m1;
                                        ul0.a(nu1Var2.w0, canvas, rectF, nu1Var2, nu1Var);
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
        this.w0 = new sk5(this) { // from class: lu1
            public final /* synthetic */ nu1 b;

            {
                this.b = this;
            }

            @Override // sk5
            public final void a(rhb rhbVar, RectF rectF) {
                byte b22 = b2;
                rhbVar.b = true;
            }

            @Override // sk5
            public final void g(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zv1 zv1Var2 = this.b.D0;
                        if (zv1Var2.A0.b1() && zv1Var2.A0.getOverScrollMode() != 2) {
                            zv1Var2.A0.g(canvas, rectF);
                            break;
                        } else {
                            zv1Var2.A0.B1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = zv1Var2.A0.getChildCount();
                                wr1 wr1Var = zv1Var2.A0;
                                if (i >= childCount) {
                                    wr1Var.C1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = wr1Var.getChildAt(i);
                                    if (!zv1Var2.Ya(childAt, rectF)) {
                                        if (childAt instanceof bd2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            bd2 bd2Var = (bd2) childAt;
                                            if (bd2Var.L0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, bd2Var.W);
                                                bd2Var.M0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            zv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (bd2Var.l2()) {
                                                canvas.save();
                                                canvas.translate(bd2Var.getX(), bd2Var.getY());
                                                bd2Var.i1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof dm1;
                                            wr1 wr1Var2 = zv1Var2.A0;
                                            if (z) {
                                                wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((dm1) childAt).K(canvas);
                                                canvas.restore();
                                            } else {
                                                wr1Var2.drawChild(canvas, childAt, uptimeMillis);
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
                        zv1 zv1Var3 = nu1Var.D0;
                        RectF rectF2 = nu1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nu1Var.getWidth(), nu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zv1Var3.xd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, brb.l0(brb.p1(f * 0.85f, zv1Var3.getThemedColor(brb.d6))));
                            }
                            ul0.b(nu1Var.v0, canvas, rectF, zv1Var3.A0, nu1Var, i2);
                            fv fvVar = zv1Var3.a4;
                            if (fvVar != null) {
                                ul0.b(fvVar, canvas, rectF, fvVar, nu1Var, i3);
                            }
                            is1 is1Var = zv1Var3.F1;
                            if (is1Var != null && is1Var.getVisibility() == 0) {
                                int childCount2 = zv1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zv1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof hw1) && childAt2.getVisibility() == 0) {
                                        nu1 nu1Var2 = ((hw1) childAt2).a.m1;
                                        ul0.a(nu1Var2.w0, canvas, rectF, nu1Var2, nu1Var);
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
        this.I = new mu1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        zv1 zv1Var = this.D0;
        zv1Var.m1.setTranslationY(f);
        aVar = ((e) zv1Var).actionBar;
        aVar.setTranslationY(0.0f);
        gt1 gt1Var = zv1Var.Nb;
        if (gt1Var != null) {
            gt1Var.setTranslationY(zv1Var.D1 != null ? r2.getCurrentHeight() : 0);
        }
        ei5 ei5Var = zv1Var.L1;
        if (ei5Var != null) {
            ei5Var.setTranslationY(0.0f);
        }
        ei5 ei5Var2 = zv1Var.K1;
        if (ei5Var2 != null) {
            ei5Var2.setTranslationY(0.0f);
        }
        zv1Var.f1.setTranslationY(0.0f);
        zv1Var.R.setTranslationY(0.0f);
        zv1Var.U9 = 0.0f;
        zv1Var.V9 = 0.0f;
        zv1Var.m1.setBackgroundTranslation(0);
        r rVar = zv1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        b91 b91Var = zv1Var.N2;
        if (b91Var != null) {
            wl0 wl0Var = (wl0) b91Var.b;
            wl0Var.u = 0.0f;
            wl0Var.d.invalidate();
        }
        zv1Var.setFragmentPanTranslationOffset(0);
        zv1Var.O7();
    }

    @Override // rpa
    public final boolean O() {
        return false;
    }

    @Override // rpa
    public final boolean P() {
        return false;
    }

    @Override // rpa
    public final int Q() {
        f51 f51Var = this.D0.Y1;
        if (f51Var == null || !f51Var.isShowing()) {
            return super.Q();
        }
        this.f = 0;
        return 0;
    }

    @Override // rpa
    public final void T(Drawable drawable) {
        zv1 zv1Var = this.D0;
        gyc gycVar = zv1Var.Y;
        if (drawable instanceof lj7) {
            ((lj7) drawable).o();
        }
        f15 c = gycVar.c(drawable);
        float B = hm.B(gycVar.b(c));
        float B2 = hm.B(gycVar.a(c));
        zv1Var.vc = B <= 0.721f;
        zv1Var.wc = B2 <= 0.9f;
        zv1Var.N.a = c;
        k15 k15Var = zv1Var.J;
        if (k15Var != null) {
            Iterator it = k15Var.w.iterator();
            while (it.hasNext()) {
                hm0 hm0Var = ((jm0) it.next()).h0;
                if (hm0Var != null) {
                    hm0Var.h = true;
                }
            }
        }
        k15 k15Var2 = zv1Var.K;
        if (k15Var2 != null) {
            Iterator it2 = k15Var2.w.iterator();
            while (it2.hasNext()) {
                hm0 hm0Var2 = ((jm0) it2.next()).h0;
                if (hm0Var2 != null) {
                    hm0Var2.h = true;
                }
            }
        }
        i02 i02Var = zv1Var.Z;
        if (i02Var != null) {
            i02Var.setOverlayColor(zv1Var.U7() ? zv1Var.getThemedColor(brb.va) : 0);
            zv1Var.Z.invalidate();
        }
        db2 db2Var = zv1Var.U;
        if (db2Var != null) {
            db2Var.invalidate();
        }
        zv1Var.m1.invalidate();
        Iterator it3 = zv1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        zv1Var.checkSystemBarColors();
    }

    public final void Y(Canvas canvas, float f, bd2 bd2Var, int i) {
        int save = canvas.save();
        zv1 zv1Var = this.D0;
        float x = bd2Var.getX() + zv1Var.A0.getLeft();
        float y = bd2Var.getY() + zv1Var.A0.getY() + bd2Var.getPaddingTop();
        float alpha = bd2Var.a() ? bd2Var.getAlpha() : 1.0f;
        canvas.clipRect(zv1Var.A0.getLeft(), f, zv1Var.A0.getRight(), ((((zv1Var.A0.getY() + zv1Var.A0.getMeasuredHeight()) - zv1Var.Za) - zv1Var.w.e()) - zv1Var.rd) - hm.L(9.0f));
        canvas.translate(x, y);
        bd2Var.setInvalidatesParent(true);
        if (i == 0) {
            bd2Var.A1(alpha, canvas, true);
        } else if (i == 1) {
            bd2Var.h1(canvas, alpha);
        } else if (i == 2) {
            bd2Var.Q0(alpha, canvas, bd2Var.getCurrentPosition() != null && (bd2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = bd2Var.getCurrentPosition() != null && (bd2Var.getCurrentPosition().l & 1) == 0;
            bd2Var.V0(canvas, alpha);
            if (!z) {
                bd2Var.q1(canvas, alpha, null);
            }
        } else if (i == 4 && ((bd2Var.getCurrentPosition() == null || (bd2Var.getCurrentPosition().l & 1) != 0) && zv1Var.d9 != null)) {
            float f2 = (zv1Var.Y8 * zv1Var.b9) / 0.2f;
            canvas.save();
            bd2Var.u1(canvas, zv1Var.d9, f2, zv1Var.Z8);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            bd2Var.v1(this, canvas, zv1Var.e9, zv1Var.d9, f2);
            canvas.restore();
        }
        bd2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0081, code lost:
    
        if (r11 != r0.d1) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00a4, code lost:
    
        if (r11 != r0.A0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r11 != r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        if (r11 == r1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(Canvas canvas, View view, long j) {
        b91 b91Var;
        a aVar;
        s67 s67Var;
        boolean z;
        boolean z2;
        qs1 qs1Var;
        s67 s67Var2;
        r rVar;
        a aVar2;
        a aVar3;
        zv1 zv1Var = this.D0;
        boolean z3 = false;
        if ((zv1Var.a9 == null && ((ArrayList) zv1Var.ka.c).size() <= 0) || (view != zv1Var.y1 && view != zv1Var.m3 && view != zv1Var.n3 && view != zv1Var.K9 && view != zv1Var.va && view != zv1Var.t2 && view != null && view != zv1Var.N3 && view != zv1Var.O3)) {
            if ((view != zv1Var.N3 || !PhotoViewer.r0().V0()) && (!zv1Var.qa || view != zv1Var.A0)) {
                if (zv1Var.Ia) {
                    aVar3 = ((e) zv1Var).actionBar;
                }
                if (view != zv1Var.q3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (b91Var = zv1Var.N2) != null && b91Var.a() && zv1Var.N2.getTag() != null) {
                            aVar = ((e) zv1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        s67Var = MediaController.z().v0;
                        if (s67Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == zv1Var.J8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) zv1Var).actionBar;
                    } else {
                        if (view != zv1Var.A0) {
                            if (view != zv1Var.U) {
                            }
                        }
                        s67Var = MediaController.z().v0;
                        if (s67Var == null && s67Var.T == 0) {
                            z = s67Var.g4();
                            if (z || s67.K4(s67Var.k)) {
                                z2 = true;
                                if (view == zv1Var.J8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-zv1Var.la) - (zv1Var.sa != 0.0f ? (zv1Var.A0.getMeasuredHeight() - zv1Var.la) * zv1Var.sa : 0.0f));
                                    if (s67Var != null && s67Var.D == 5) {
                                        if (brb.k3 != null && zv1Var.L8.d) {
                                            int x = ((int) view.getX()) - hm.L(3.0f);
                                            int y = ((int) view.getY()) - hm.L(2.0f);
                                            canvas.save();
                                            canvas.scale(zv1Var.J8.getScaleX(), zv1Var.J8.getScaleY(), view.getX(), view.getY());
                                            brb.k3.setAlpha(op7.d4);
                                            brb.k3.setBounds(x, y, hm.L(6.0f) + hm.b3(zv1Var.f8(), zv1Var.U7()) + x, hm.L(6.0f) + hm.b3(zv1Var.f8(), zv1Var.U7()) + y);
                                            brb.k3.draw(canvas);
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-hm.L(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == zv1Var.U && (rVar = zv1Var.q3) != null && rVar.getVisibility() == 0) {
                                    super.drawChild(canvas, zv1Var.q3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == zv1Var.A0 && s67Var.D != 5 && (qs1Var = zv1Var.J8) != null && qs1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-zv1Var.la) - (zv1Var.sa != 0.0f ? (zv1Var.A0.getMeasuredHeight() - zv1Var.la) * zv1Var.sa : 0.0f)) + zv1Var.ma);
                                    super.drawChild(canvas, zv1Var.J8, j);
                                    if (zv1Var.K8 != null) {
                                        canvas.save();
                                        canvas.translate(zv1Var.K8.getX(), zv1Var.A0.getY() + zv1Var.K8.getTop());
                                        bd2 bd2Var = zv1Var.K8;
                                        if (z) {
                                            bd2Var.t1(canvas);
                                            invalidate();
                                            zv1Var.K8.invalidate();
                                        } else {
                                            bd2Var.j1(canvas);
                                            bd2 bd2Var2 = zv1Var.K8;
                                            if (!bd2Var2.T9 && ((s67Var2 = bd2Var2.Q5) == null || s67Var2.D != 27)) {
                                                bd2Var2.A1(bd2Var2.getAlpha(), canvas, true);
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
                        if (view == zv1Var.J8) {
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
        zv1 zv1Var = this.D0;
        return view == zv1Var.N2 || view == zv1Var.F1 || view == zv1Var.K9 || view == zv1Var.Z || view == zv1Var.Z3 || view == zv1Var.n0 || (view instanceof ooa);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        zv1 zv1Var = this.D0;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var == null || view != ns1Var.n0) {
            super.addView(view, i, layoutParams);
        } else {
            i02 i02Var = zv1Var.Z;
            int indexOfChild = i02Var != null ? indexOfChild(i02Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        ns1 ns1Var2 = zv1Var.a0;
        if (ns1Var2 != null && view == ns1Var2.n0) {
            aq0 aq0Var = (aq0) view;
            aq0Var.setBackgroundDrawable(zv1Var.L.c(aq0Var.c, zv1Var.E, false));
        }
        ns1 ns1Var3 = zv1Var.a0;
        if (ns1Var3 == null || view != (lVar = ns1Var3.D2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(zv1Var.L);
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
    @Override // rpa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        float f;
        float f2;
        Canvas canvas3;
        nu1 nu1Var;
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
        dm1 dm1Var;
        n67 n67Var;
        bd2 bd2Var;
        k67 k67Var;
        n67 n67Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        bd2 bd2Var2;
        ArrayList arrayList6;
        rr1 rr1Var;
        boolean z;
        float f6;
        float f7;
        boolean z2;
        fs1 fs1Var;
        float f8;
        float f9;
        ns1 ns1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        float f14;
        float f15;
        View view2;
        k67 k67Var2;
        Integer num;
        float f16;
        nu1 nu1Var2;
        m79 m79Var;
        dm1 dm1Var2;
        float f17;
        wqb wqbVar;
        float f18;
        dm1 dm1Var3;
        float f19;
        float f20;
        View view3;
        Canvas canvas5;
        ry1 ry1Var;
        bd2 bd2Var3;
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
        yr1 yr1Var;
        nu1 nu1Var3 = this;
        zv1 zv1Var = nu1Var3.D0;
        rr1 rr1Var2 = zv1Var.w;
        ArrayList arrayList7 = zv1Var.F6;
        zv1Var.a0.b3();
        zv1Var.Sc();
        if (zv1Var.Pa || ((yr1Var = zv1Var.B0) != null && yr1Var.k())) {
            zv1Var.Pa = false;
            zv1Var.dd();
        }
        zv1Var.wd(false, false);
        zv1Var.fd();
        ei5 ei5Var = zv1Var.v2;
        if (ei5Var != null && ei5Var.W) {
            ei5Var.z();
        }
        ei5 ei5Var2 = zv1Var.x2;
        if (ei5Var2 != null && ei5Var2.W) {
            ei5Var2.z();
        }
        float f22 = 0.2f;
        float f23 = 2.0f;
        if (zv1Var.Ia) {
            aVar10 = ((e) zv1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), nu1Var3.getMeasuredWidth(), nu1Var3.getMeasuredHeight(), (int) (zv1Var.Ja * 255.0f), 31);
            float f24 = (zv1Var.Ja * 0.2f) + 0.8f;
            canvas2.scale(f24, f24, nu1Var3.getMeasuredWidth() / 2.0f, nu1Var3.getMeasuredHeight() / 2.0f);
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
            bd2 bd2Var4 = (bd2) arrayList7.get(i9);
            o67 o67Var = bd2Var4.getMessageObject().N1;
            if (o67Var != null) {
                canvas2.save();
                aVar7 = ((e) zv1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) zv1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) zv1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    zs1 zs1Var = zv1Var.D1;
                    int currentHeight = measuredHeight + (zs1Var != null ? zs1Var.getCurrentHeight() : 0);
                    ks1 ks1Var = zv1Var.E1;
                    int currentHeight2 = currentHeight + (ks1Var != null ? ks1Var.getCurrentHeight() : 0);
                    z4 = ((e) zv1Var).inPreviewMode;
                    i7 = currentHeight2 + (z4 ? hm.m : 0);
                } else {
                    i7 = 0;
                }
                f21 = f23;
                canvas2.clipRect(0.0f, i7 + zv1Var.R9, nu1Var3.getWidth(), nu1Var3.getHeight());
                ImageReceiver photoImage = bd2Var4.getPhotoImage();
                bd2Var4.getLocationInWindow(hm.R);
                int topViewEnterProgress = (int) ((zv1Var.a0.getTopViewEnterProgress() * hm.L(48.0f)) + ((int) ow6.B(1.0f, o67Var.g, bd2Var4.getTranslationY(), r8[1])));
                boolean z5 = o67Var.h;
                float f25 = o67Var.e;
                float f26 = o67Var.b;
                float f27 = topViewEnterProgress;
                if (z5) {
                    canvas2.translate(f25, hm.R1(f26, f27, o67Var.g));
                } else {
                    canvas2.translate(f25, hm.R1(f26, photoImage.s() + f27, o67Var.g));
                }
                float f28 = o67Var.d;
                canvas2.scale(f28, f28);
                if (!o67Var.h) {
                    canvas2.translate(-photoImage.r(), -photoImage.s());
                }
                bd2Var4.setTimeAlpha(o67Var.f);
                bd2Var4.draw(canvas2);
                canvas2.restore();
            } else {
                f21 = f23;
            }
            i9++;
            f23 = f21;
        }
        float f29 = f23;
        if (zv1Var.d9 == null || zv1Var.a9 == null) {
            if (zv1Var.U8 != null) {
                zv1Var.V8.reset();
                float measuredWidth = nu1Var3.getMeasuredWidth() / zv1Var.S8.getWidth();
                zv1Var.V8.postScale(measuredWidth, measuredWidth);
                zv1Var.T8.setLocalMatrix(zv1Var.V8);
                zv1Var.U8.setAlpha((int) (zv1Var.c9 * 255.0f));
                if (zv1Var.U8.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, nu1Var3.getMeasuredWidth(), nu1Var3.getMeasuredHeight(), zv1Var.U8);
                }
            } else {
                zv1Var.W8.setAlpha((int) (zv1Var.Y8 * 255.0f * (zv1Var.a9 != null ? zv1Var.b9 : 1.0f)));
                if (zv1Var.W8.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, nu1Var3.getMeasuredWidth(), nu1Var3.getMeasuredHeight(), zv1Var.W8);
                }
            }
        }
        if (zv1Var.d9 != null && zv1Var.f9) {
            nu1Var3.invalidate();
        }
        View view4 = zv1Var.a9;
        if (view4 != null) {
            if (view4 == zv1Var.y1) {
                float f30 = zv1Var.b9;
                if (f30 < 1.0f) {
                    zv1Var.W8.setAlpha((int) ((1.0f - f30) * zv1Var.Y8 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, nu1Var3.getMeasuredWidth(), nu1Var3.getMeasuredHeight(), zv1Var.W8);
                } else {
                    canvas3 = canvas;
                }
                nu1Var = nu1Var3;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
                i3 = 1;
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (zv1Var.b9 < 1.0f) {
                    canvas3 = canvas;
                    i6 = 1;
                    canvas3.saveLayerAlpha(zv1Var.a9.getLeft(), zv1Var.a9.getTop(), zv1Var.a9.getRight(), zv1Var.a9.getBottom(), (int) (zv1Var.b9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                    i6 = 1;
                }
                canvas3.translate(zv1Var.a9.getLeft(), zv1Var.a9.getTop());
                View view5 = zv1Var.a9;
                aVar6 = ((e) zv1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(zv1Var.a9.getX() - zv1Var.a9.getLeft(), 0.0f);
                    float measuredWidth2 = zv1Var.a9.getMeasuredWidth() / f29;
                    float measuredHeight2 = zv1Var.a9.getMeasuredHeight() / f29;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, zv1Var.X8);
                }
                zv1Var.a9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f31 = zv1Var.b9;
                if (f31 < 1.0f) {
                    zv1Var.W8.setAlpha((int) ((1.0f - f31) * zv1Var.Y8 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, nu1Var3.getMeasuredWidth(), nu1Var3.getMeasuredHeight(), zv1Var.W8);
                }
                nu1Var = nu1Var3;
                i3 = i6;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
            } else {
                canvas3 = canvas;
                float y = ((zv1Var.A0.getY() + zv1Var.Q9) - zv1Var.S9) - hm.L(4.0f);
                View view6 = zv1Var.a9;
                n67 currentMessagesGroup = view6 instanceof bd2 ? ((bd2) view6).getCurrentMessagesGroup() : null;
                int childCount = zv1Var.A0.getChildCount();
                int i10 = 0;
                boolean z6 = false;
                while (true) {
                    arrayList = nu1Var3.r0;
                    float f32 = f22;
                    arrayList2 = nu1Var3.q0;
                    arrayList3 = nu1Var3.p0;
                    f4 = f2;
                    arrayList4 = nu1Var3.s0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = zv1Var.A0.getChildAt(i10);
                    if (childAt instanceof bd2) {
                        bd2Var = (bd2) childAt;
                        n67Var = bd2Var.getCurrentMessagesGroup();
                        k67Var = bd2Var.getCurrentPosition();
                        dm1Var = null;
                    } else {
                        dm1Var = childAt instanceof dm1 ? (dm1) childAt : null;
                        n67Var = null;
                        bd2Var = null;
                        k67Var = null;
                    }
                    float f33 = y;
                    if ((childAt == zv1Var.a9 || (currentMessagesGroup != null && currentMessagesGroup == n67Var)) && childAt.getAlpha() != f4) {
                        if (z6 || bd2Var == null || currentMessagesGroup == null) {
                            n67Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            bd2Var2 = bd2Var;
                            arrayList6 = arrayList4;
                            rr1Var = rr1Var2;
                            z = true;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            m67 m67Var = currentMessagesGroup.m;
                            n67Var2 = currentMessagesGroup;
                            bd2 bd2Var5 = m67Var.m;
                            i4 = childCount;
                            if (bd2Var5 != null) {
                                float U1 = bd2Var5.U1(true);
                                float f34 = m67Var.a + U1 + m67Var.e;
                                float f35 = m67Var.b + m67Var.f;
                                float f36 = m67Var.c + U1 + m67Var.g;
                                float f37 = f35;
                                float f38 = m67Var.d + m67Var.h;
                                if (!m67Var.j) {
                                    f37 = m67Var.m.getTranslationY() + f37;
                                    f38 = m67Var.m.getTranslationY() + f38;
                                }
                                float L = f37 < (zv1Var.Q9 - ((float) zv1Var.S9)) - ((float) hm.L(20.0f)) ? (zv1Var.Q9 - zv1Var.S9) - hm.L(20.0f) : f37;
                                view = childAt;
                                float L2 = f38 > ((float) (hm.L(20.0f) + zv1Var.A0.getMeasuredHeight())) ? hm.L(20.0f) + zv1Var.A0.getMeasuredHeight() : f38;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        bd2Var3 = bd2Var;
                                        z3 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    s67 s67Var = (s67) arrayList8.get(i11);
                                    int i13 = i11;
                                    if (zv1Var.o6[s67.B0(s67Var.k) == zv1Var.l6 ? (char) 0 : (char) 1].indexOfKey(s67Var.e1()) < 0) {
                                        bd2Var3 = bd2Var;
                                        z3 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - rr1Var2.e()) - zv1Var.rd) - hm.L(9.0f);
                                fs1 fs1Var2 = zv1Var.X1;
                                float d = measuredHeight3 - (fs1Var2 != null ? fs1Var2.d() : f4);
                                fs1 fs1Var3 = zv1Var.X1;
                                canvas3.clipRect(f4, f33 + (fs1Var3 != null ? fs1Var3.e() : f4), getMeasuredWidth(), d);
                                canvas3.translate(f4, zv1Var.A0.getY());
                                boolean z7 = m67Var.k;
                                boolean z8 = m67Var.l;
                                arrayList6 = arrayList4;
                                rr1Var = rr1Var2;
                                bd2Var2 = bd2Var3;
                                z = true;
                                f6 = 1.0f;
                                m67Var.m.K0(canvas, (int) f34, (int) L, (int) f36, (int) L2, z7, z8, z3, 0);
                                canvas.restore();
                                z2 = true;
                                if (bd2Var2 != null && bd2Var2.getPhotoImage().F()) {
                                    invalidate();
                                }
                                float left = zv1Var.A0.getLeft();
                                float right = zv1Var.A0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - rr1Var.e()) - zv1Var.rd) - zv1Var.u7(i4c.c)) - hm.L(f7);
                                fs1Var = zv1Var.X1;
                                if (fs1Var == null) {
                                    float max = Math.max(0.0f, fs1Var.e());
                                    f9 = Math.max(0.0f, zv1Var.X1.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                ns1Var = zv1Var.a0;
                                if (ns1Var != null && (ry1Var = ns1Var.n0) != null) {
                                    f9 = Math.max(f9, !ry1Var.f ? 0.0f : Math.max(0.0f, ry1Var.getMeasuredHeight() - (ry1Var.c.getTranslationY() + ry1Var.e)));
                                }
                                float f39 = f33 + f8;
                                float f40 = measuredHeight4 - f9;
                                if (bd2Var2 != null || !bd2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + zv1Var.A0.getLeft());
                                    f39 = Math.max(f39, view.getY() + zv1Var.A0.getY());
                                    right = Math.min(right, view.getX() + zv1Var.A0.getLeft() + view.getMeasuredWidth());
                                    f40 = Math.min(f40, view.getY() + zv1Var.A0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f40;
                                f11 = f39;
                                float f41 = right;
                                float max2 = Math.max(left, zv1Var.o7());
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
                                    if (bd2Var2 != null) {
                                        bd2Var2.setInvalidatesParent(z);
                                        bd2Var2.setScrimReaction(zv1Var.d9);
                                    } else if (dm1Var != null) {
                                        dm1Var.setInvalidatesParent(z);
                                        dm1Var.setScrimReaction(zv1Var.d9);
                                    }
                                    canvas4.clipRect(f14, f12, f15, f13);
                                    canvas4.translate(view.getX() + zv1Var.A0.getLeft(), view.getY() + zv1Var.A0.getY());
                                    if (bd2Var2 != null && n67Var2 == null && bd2Var2.L0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, bd2Var2.getPaddingTop());
                                        bd2Var2.M0(canvas4, z, false);
                                        canvas4.restore();
                                    }
                                    if (bd2Var2 != null && n67Var2 == null) {
                                        bd2Var2.b1(canvas4, zv1Var.c9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (bd2Var2 != null && bd2Var2.l2()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, bd2Var2.getPaddingTop());
                                        bd2Var2.i1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (dm1Var != null) {
                                        dm1Var.K(canvas4);
                                    }
                                    canvas4.restore();
                                    if (bd2Var2 != null) {
                                        bd2Var2.setInvalidatesParent(false);
                                        bd2Var2.setScrimReaction(null);
                                    } else if (dm1Var != null) {
                                        dm1Var.setInvalidatesParent(false);
                                        dm1Var.setScrimReaction(null);
                                    }
                                } else {
                                    canvas4 = canvas;
                                    f12 = f11;
                                    f13 = f10;
                                    f14 = max2;
                                    f15 = f41;
                                    view2 = view;
                                }
                                k67Var2 = k67Var;
                                if (k67Var2 != null) {
                                    if (bd2Var2 != null) {
                                    }
                                    num = zv1Var.d9;
                                    if (num == null && bd2Var2 != null && n67Var2 == null) {
                                        if (zv1Var.U8 != null) {
                                            zv1Var.V8.reset();
                                            float measuredWidth3 = getMeasuredWidth() / zv1Var.S8.getWidth();
                                            zv1Var.V8.postScale(measuredWidth3, measuredWidth3);
                                            zv1Var.T8.setLocalMatrix(zv1Var.V8);
                                            zv1Var.U8.setAlpha((int) (zv1Var.c9 * 255.0f));
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), zv1Var.U8);
                                        } else {
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            zv1Var.W8.setAlpha((int) (zv1Var.Y8 * 255.0f * zv1Var.b9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), zv1Var.W8);
                                        }
                                        if (f11 < f10) {
                                            float f42 = (zv1Var.Y8 * zv1Var.b9) / f32;
                                            float alpha = view3.getAlpha() * zv1Var.b9;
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
                                            canvas5.translate(view3.getX() + zv1Var.A0.getLeft(), view3.getY() + zv1Var.A0.getY() + view3.getPaddingTop());
                                            bd2Var2.u1(canvas5, zv1Var.d9, f42, zv1Var.Z8);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + zv1Var.A0.getLeft(), view3.getY() + zv1Var.A0.getY() + view3.getPaddingTop());
                                            bd2Var2.v1(this, canvas5, zv1Var.e9, zv1Var.d9, f42);
                                            nu1Var2 = this;
                                            canvas.restore();
                                        } else {
                                            nu1Var2 = this;
                                        }
                                    } else {
                                        f16 = 0.0f;
                                        nu1Var2 = this;
                                        float f44 = f15;
                                        float f45 = f14;
                                        View view7 = view2;
                                        if (num != null && dm1Var != null) {
                                            wqb wqbVar2 = dm1Var.h1;
                                            m79 m79Var2 = dm1Var.F0;
                                            if (zv1Var.U8 == null) {
                                                zv1Var.V8.reset();
                                                float measuredWidth4 = nu1Var2.getMeasuredWidth() / zv1Var.S8.getWidth();
                                                zv1Var.V8.postScale(measuredWidth4, measuredWidth4);
                                                zv1Var.T8.setLocalMatrix(zv1Var.V8);
                                                zv1Var.U8.setAlpha((int) (zv1Var.c9 * 255.0f));
                                                dm1Var2 = dm1Var;
                                                m79Var = m79Var2;
                                                canvas.drawRect(0.0f, 0.0f, nu1Var2.getMeasuredWidth(), nu1Var2.getMeasuredHeight(), zv1Var.U8);
                                            } else {
                                                m79Var = m79Var2;
                                                dm1Var2 = dm1Var;
                                                zv1Var.W8.setAlpha((int) (zv1Var.Y8 * 255.0f * zv1Var.b9));
                                                canvas.drawRect(0.0f, 0.0f, nu1Var2.getMeasuredWidth(), nu1Var2.getMeasuredHeight(), zv1Var.W8);
                                            }
                                            if (f11 < f10) {
                                                float f46 = (zv1Var.Y8 * zv1Var.b9) / f32;
                                                float alpha2 = view7.getAlpha() * zv1Var.b9;
                                                if (alpha2 < f6) {
                                                    float f47 = f12;
                                                    float f48 = f13;
                                                    wqbVar = wqbVar2;
                                                    canvas.saveLayerAlpha(f45, f47, f44, f48, (int) (alpha2 * 255.0f), 31);
                                                    f18 = f48;
                                                    f17 = f47;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f17 = f12;
                                                    wqbVar = wqbVar2;
                                                    f18 = f13;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f45, f17, f44, f18);
                                                canvas3.translate(view7.getX() + zv1Var.A0.getLeft(), view7.getY() + zv1Var.A0.getY() + view7.getPaddingTop());
                                                Integer num2 = zv1Var.d9;
                                                boolean z9 = zv1Var.Z8;
                                                m79Var.getClass();
                                                if (wqbVar != null) {
                                                    dm1Var3 = dm1Var2;
                                                    wqbVar.b(dm1Var3.v0, dm1Var3.u0 + hm.L(4.0f), dm1Var2.getMeasuredWidth(), dm1Var3.w0);
                                                } else {
                                                    dm1Var3 = dm1Var2;
                                                    brb.q(dm1Var3.v0, dm1Var3.u0 + hm.L(4.0f), dm1Var3.getMeasuredWidth(), dm1Var3.w0);
                                                }
                                                m79 m79Var3 = m79Var;
                                                m79Var3.A = f46;
                                                m79Var3.B = z9;
                                                m79Var3.d(canvas3, dm1Var3.x2.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + zv1Var.A0.getLeft(), view7.getY() + zv1Var.A0.getY() + view7.getPaddingTop());
                                                int i15 = zv1Var.e9;
                                                Integer num3 = zv1Var.d9;
                                                m79Var3.getClass();
                                                if (wqbVar != null) {
                                                    wqbVar.b(dm1Var3.v0, dm1Var3.u0 + hm.L(4.0f), dm1Var3.getMeasuredWidth(), dm1Var3.w0);
                                                } else {
                                                    brb.q(dm1Var3.v0, dm1Var3.u0 + hm.L(4.0f), dm1Var3.getMeasuredWidth(), dm1Var3.w0);
                                                }
                                                m79Var3.A = f46;
                                                m79Var3.f(nu1Var2, canvas3, i15, num3);
                                                canvas3.restore();
                                                z6 = z2;
                                            }
                                        }
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                } else if (!k67Var2.h) {
                                    if (k67Var2.a == 0) {
                                    }
                                    if (k67Var2 != null || (k67Var2.l & bd2Var2.F()) != 0) {
                                        arrayList5.add(bd2Var2);
                                    }
                                    if (k67Var2 != null) {
                                        int i16 = k67Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = zv1Var.d9;
                                        if (num == null) {
                                        }
                                        f16 = 0.0f;
                                        nu1Var2 = this;
                                        float f442 = f15;
                                        float f452 = f14;
                                        View view72 = view2;
                                        if (num != null) {
                                            wqb wqbVar22 = dm1Var.h1;
                                            m79 m79Var22 = dm1Var.F0;
                                            if (zv1Var.U8 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                        }
                                        canvas3 = canvas;
                                        z6 = z2;
                                    }
                                    arrayList6.add(bd2Var2);
                                    num = zv1Var.d9;
                                    if (num == null) {
                                    }
                                    f16 = 0.0f;
                                    nu1Var2 = this;
                                    float f4422 = f15;
                                    float f4522 = f14;
                                    View view722 = view2;
                                    if (num != null) {
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                }
                                if (k67Var2 != null || k67Var2.h) {
                                    arrayList3.add(bd2Var2);
                                }
                                if (k67Var2 != null || (k67Var2.a == 0 && k67Var2.c == 0 && bd2Var2.k2())) {
                                    arrayList2.add(bd2Var2);
                                }
                                if (k67Var2 != null) {
                                }
                                arrayList5.add(bd2Var2);
                                if (k67Var2 != null) {
                                }
                                arrayList6.add(bd2Var2);
                                num = zv1Var.d9;
                                if (num == null) {
                                }
                                f16 = 0.0f;
                                nu1Var2 = this;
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
                                bd2Var2 = bd2Var;
                                arrayList6 = arrayList4;
                                rr1Var = rr1Var2;
                                z = true;
                                f6 = 1.0f;
                            }
                        }
                        z2 = z6;
                        if (bd2Var2 != null) {
                            invalidate();
                        }
                        float left2 = zv1Var.A0.getLeft();
                        float right2 = zv1Var.A0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - rr1Var.e()) - zv1Var.rd) - zv1Var.u7(i4c.c)) - hm.L(f7);
                        fs1Var = zv1Var.X1;
                        if (fs1Var == null) {
                        }
                        ns1Var = zv1Var.a0;
                        if (ns1Var != null) {
                            f9 = Math.max(f9, !ry1Var.f ? 0.0f : Math.max(0.0f, ry1Var.getMeasuredHeight() - (ry1Var.c.getTranslationY() + ry1Var.e)));
                        }
                        float f392 = f33 + f8;
                        float f402 = measuredHeight42 - f9;
                        if (bd2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + zv1Var.A0.getLeft());
                        f392 = Math.max(f392, view.getY() + zv1Var.A0.getY());
                        right2 = Math.min(right2, view.getX() + zv1Var.A0.getLeft() + view.getMeasuredWidth());
                        f402 = Math.min(f402, view.getY() + zv1Var.A0.getY() + view.getMeasuredHeight());
                        f10 = f402;
                        f11 = f392;
                        float f412 = right2;
                        float max22 = Math.max(left2, zv1Var.o7());
                        if (f11 >= f10) {
                        }
                        k67Var2 = k67Var;
                        if (k67Var2 != null) {
                        }
                        if (k67Var2 != null) {
                        }
                        arrayList3.add(bd2Var2);
                        if (k67Var2 != null) {
                        }
                        arrayList2.add(bd2Var2);
                        if (k67Var2 != null) {
                        }
                        arrayList5.add(bd2Var2);
                        if (k67Var2 != null) {
                        }
                        arrayList6.add(bd2Var2);
                        num = zv1Var.d9;
                        if (num == null) {
                        }
                        f16 = 0.0f;
                        nu1Var2 = this;
                        float f442222 = f15;
                        float f452222 = f14;
                        View view72222 = view2;
                        if (num != null) {
                        }
                        canvas3 = canvas;
                        z6 = z2;
                    } else {
                        f6 = 1.0f;
                        nu1Var2 = this;
                        n67Var2 = currentMessagesGroup;
                        i4 = childCount;
                        i5 = i10;
                        rr1Var = rr1Var2;
                        f16 = f4;
                    }
                    i10 = i5 + 1;
                    nu1Var3 = nu1Var2;
                    f22 = f32;
                    rr1Var2 = rr1Var;
                    f = f6;
                    f2 = f16;
                    y = f33;
                    currentMessagesGroup = n67Var2;
                    childCount = i4;
                }
                float f49 = y;
                nu1Var = nu1Var3;
                n67 n67Var3 = currentMessagesGroup;
                f5 = f;
                f3 = f4;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i17 = 0; i17 < size3; i17++) {
                        nu1Var.Y(canvas3, f49, (bd2) arrayList3.get(i17), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i18 = i2; i18 < size4; i18++) {
                        nu1Var.Y(canvas3, f49, (bd2) arrayList2.get(i18), 1);
                    }
                    i3 = 1;
                    arrayList2.clear();
                } else {
                    i3 = 1;
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i19 = i2; i19 < size5; i19++) {
                        bd2 bd2Var6 = (bd2) arrayList.get(i19);
                        if (bd2Var6.getCurrentPosition() != null || bd2Var6.getTransitionParams().x0) {
                            nu1Var.Y(canvas3, f49, bd2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i20 = i2; i20 < size6; i20++) {
                        bd2 bd2Var7 = (bd2) arrayList4.get(i20);
                        if (bd2Var7.getCurrentPosition() != null || bd2Var7.getTransitionParams().x0) {
                            nu1Var.Y(canvas3, f49, bd2Var7, 3);
                        }
                    }
                }
                if (zv1Var.d9 != null && n67Var3 != null) {
                    if (zv1Var.U8 != null) {
                        zv1Var.V8.reset();
                        float measuredWidth5 = nu1Var.getMeasuredWidth() / zv1Var.S8.getWidth();
                        zv1Var.V8.postScale(measuredWidth5, measuredWidth5);
                        zv1Var.T8.setLocalMatrix(zv1Var.V8);
                        zv1Var.U8.setAlpha((int) (zv1Var.c9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), zv1Var.U8);
                        canvas3 = canvas;
                    } else {
                        zv1Var.W8.setAlpha((int) (zv1Var.Y8 * 255.0f * zv1Var.b9));
                        canvas.drawRect(0.0f, 0.0f, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), zv1Var.W8);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i21 = i2; i21 < size7; i21++) {
                        bd2 bd2Var8 = (bd2) arrayList4.get(i21);
                        if (bd2Var8.getCurrentPosition() != null || bd2Var8.getTransitionParams().x0) {
                            nu1Var.Y(canvas3, f49, bd2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
            }
            if (zv1Var.d9 == null) {
                float f50 = zv1Var.b9;
                if (f50 < f5) {
                    if (zv1Var.U8 != null) {
                        zv1Var.V8.reset();
                        float measuredWidth6 = nu1Var.getMeasuredWidth() / zv1Var.S8.getWidth();
                        zv1Var.V8.postScale(measuredWidth6, measuredWidth6);
                        zv1Var.T8.setLocalMatrix(zv1Var.V8);
                        zv1Var.U8.setAlpha((int) (zv1Var.c9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), zv1Var.U8);
                        canvas3 = canvas;
                    } else {
                        zv1Var.W8.setAlpha((int) ((f5 - f50) * zv1Var.Y8 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), zv1Var.W8);
                        canvas3 = canvas;
                    }
                }
            }
        } else {
            canvas3 = canvas;
            nu1Var = nu1Var3;
            f3 = 0.0f;
            i2 = 0;
            i3 = 1;
        }
        if (zv1Var.a9 != null || ((ArrayList) zv1Var.ka.c).size() > 0) {
            fs1 fs1Var4 = zv1Var.X1;
            if (fs1Var4 == null || fs1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, zv1Var.y1, SystemClock.uptimeMillis());
            }
            es1 es1Var = zv1Var.m3;
            if (es1Var != null && es1Var.getTag() != null) {
                super.drawChild(canvas3, zv1Var.m3, SystemClock.uptimeMillis());
            }
            ds1 ds1Var = zv1Var.n3;
            if (ds1Var != null && ds1Var.getTag() != null) {
                super.drawChild(canvas3, zv1Var.n3, SystemClock.uptimeMillis());
            }
            xk4 xk4Var = zv1Var.K9;
            if (xk4Var != null) {
                super.drawChild(canvas3, xk4Var, SystemClock.uptimeMillis());
            }
            y39 y39Var = zv1Var.va;
            if (y39Var != null) {
                super.drawChild(canvas3, y39Var, SystemClock.uptimeMillis());
            }
            ei5 ei5Var3 = zv1Var.t2;
            if (ei5Var3 != null) {
                super.drawChild(canvas3, ei5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = zv1Var.N3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, zv1Var.N3, SystemClock.uptimeMillis());
            }
            lt1 lt1Var = zv1Var.O3;
            if (lt1Var != null && lt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, zv1Var.O3, SystemClock.uptimeMillis());
            }
            ei5 ei5Var4 = zv1Var.M1;
            if (ei5Var4 != null && ei5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, zv1Var.M1, SystemClock.uptimeMillis());
            }
            yt1 yt1Var = zv1Var.Q1;
            if (yt1Var != null && yt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, zv1Var.Q1, SystemClock.uptimeMillis());
            }
            ei5 ei5Var5 = zv1Var.O1;
            if (ei5Var5 != null && ei5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, zv1Var.O1, SystemClock.uptimeMillis());
            }
            ns1 ns1Var2 = zv1Var.a0;
            if (ns1Var2 != null && ns1Var2.M != null) {
                canvas3.save();
                canvas3.translate(zv1Var.a0.M.getX() + zv1Var.a0.getX(), zv1Var.a0.M.getY() + zv1Var.a0.getY());
                zv1Var.a0.M.draw(canvas3);
                canvas3.restore();
            }
        }
        if (zv1Var.Na > 0 && nu1Var.f < hm.L(20.0f)) {
            int themedColor = zv1Var.getThemedColor(brb.d6);
            Paint paint = nu1Var.t0;
            if (paint == null) {
                paint = new Paint();
                nu1Var.t0 = paint;
            }
            if (nu1Var.u0 != themedColor) {
                nu1Var.u0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, nu1Var.getMeasuredHeight() - zv1Var.Na, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), nu1Var.t0);
            canvas3 = canvas6;
        }
        ge2 ge2Var = zv1Var.na;
        if (ge2Var != null) {
            if (((ge2Var.T <= f3 || ge2Var.S) ? i2 : i3) != 0) {
                int inputBubbleTop = (int) zv1Var.U.getInputBubbleTop();
                int inputBubbleBottom = (int) zv1Var.U.getInputBubbleBottom();
                zv1 zv1Var2 = zv1Var.ra;
                int i22 = inputBubbleTop - ((int) ((zv1Var2 == null ? f3 : zv1Var2.ma) * zv1Var.sa));
                ge2 ge2Var2 = zv1Var.na;
                nu1Var.getMeasuredWidth();
                ge2Var2.b(canvas3, i22, inputBubbleBottom);
            }
        }
        if (zv1Var.ra != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, nu1Var.getMeasuredWidth(), nu1Var.getMeasuredHeight(), (int) (zv1Var.sa * 255.0f), 31);
            canvas3 = canvas;
            zv1Var.ra.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        zv1Var.Va.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (zv1Var.Ia) {
            canvas3.save();
            aVar = ((e) zv1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) zv1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) zv1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) zv1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (zv1Var.Ja * 255.0f), 31);
            aVar5 = ((e) zv1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        zv1 zv1Var = this.D0;
        if (zv1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            zv1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        kt1 kt1Var;
        zv1 zv1Var = this.D0;
        r02 r02Var = zv1Var.c4;
        if (r02Var != null) {
            r02Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (kt1Var = zv1Var.db) == null || !kt1Var.s) {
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
        ws1 ws1Var;
        qm5 qm5Var;
        qm5 qm5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        zv1 zv1Var = this.D0;
        r02 r02Var = zv1Var.c4;
        if (r02Var != null) {
            r02Var.f();
        }
        if (hm.E || zv1Var.isInBubbleMode()) {
            t34 emojiView = zv1Var.a0.getEmojiView();
            ns1 ns1Var = zv1Var.a0;
            y = emojiView != null ? ns1Var.getEmojiView().getY() : ns1Var.getY();
        } else {
            y = zv1Var.a0.getY();
        }
        View view = zv1Var.a9;
        if (view != null) {
            aVar = ((e) zv1Var).actionBar;
        }
        ns1 ns1Var2 = zv1Var.a0;
        if (ns1Var2 == null || !ns1Var2.o4 || motionEvent.getY() >= y) {
            zv1Var.H9 = motionEvent.getY();
            npb m = zv1Var.v9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!zv1Var.v9.w() || !zv1Var.v9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                is1 is1Var = zv1Var.F1;
                if (is1Var != null) {
                    if (zv1Var.J3 != null) {
                        z = is1Var.C(motionEvent);
                        if (zv1Var.F1.I) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !zv1Var.v9.w() || (motionEvent.getY() >= zv1Var.A0.getTop() && motionEvent.getY() <= zv1Var.A0.getBottom())) {
                            ws1Var = zv1Var.Ua;
                            if (!ws1Var.n) {
                                return ws1Var.h(motionEvent);
                            }
                            bj4 bj4Var = bj4.f;
                            if (bj4Var == null || !bj4Var.a) {
                                if (zv1Var.isInPreviewMode() && zv1Var.ha) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (zv1Var.y1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                oz6 oz6Var = zv1Var.y1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (oz6Var != null) {
                                                    ((cw1) oz6Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = hm.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], hm.L(56.0f) + i4, hm.L(61.0f) + (iArr2[1] - iArr[1]));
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
                                        qr1 qr1Var = zv1Var.p1;
                                        if (qr1Var != null) {
                                            qr1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = hm.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], zv1Var.p1.getMeasuredWidth() + i5, zv1Var.p1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.y0 = motionEvent.getX();
                                                    this.z0 = motionEvent.getY();
                                                    this.A0 = SystemClock.elapsedRealtime();
                                                    this.B0 = z3;
                                                    qr1 qr1Var2 = zv1Var.p1;
                                                    if (qr1Var2 != null) {
                                                        qr1Var2.i0.c(z3);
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
                                        qr1 qr1Var3 = zv1Var.p1;
                                        if (qr1Var3 != null) {
                                            qr1Var3.i0.c(false);
                                        }
                                        if (this.B0 || (nwe.a(this.y0, this.z0, motionEvent.getX(), motionEvent.getY()) < hm.L(6.0f) && SystemClock.elapsedRealtime() - this.A0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.B0) {
                                                qm5Var2 = ((e) zv1Var).parentLayout;
                                                zv1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) qm5Var2).S(ProfileActivity.S2(zv1Var.l6));
                                            } else {
                                                qm5Var = ((e) zv1Var).parentLayout;
                                                ((ActionBarLayout) qm5Var).p();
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
                                tc0 tc0Var = (tc0) bj4.t().d;
                                if (tc0Var != null) {
                                    tc0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (zv1Var.v9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = is1Var.e;
                        if (is1Var.I) {
                            is1Var.J = true;
                            is1Var.I = false;
                            is1Var.G(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                is1Var.G(view2, is1Var.E ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            is1Var.d = 0;
                            is1Var.c = 1.0f;
                            nlc nlcVar = is1Var.N;
                            if (nlcVar != null) {
                                nlcVar.f(1.0f, 0, is1Var.b);
                            }
                            is1Var.y(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                ws1Var = zv1Var.Ua;
                if (!ws1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zv1 zv1Var = this.D0;
        o3c o3cVar = zv1Var.n0;
        float progress = (view == o3cVar || view == this.M || view == zv1Var.Z || (view instanceof ooa) || o3cVar == null) ? 0.0f : o3cVar.getProgress() * zv1Var.n0.getContentWidth();
        if (progress <= 0.0f) {
            return Z(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean Z = Z(canvas, view, j);
        canvas.restore();
        return Z;
    }

    @Override // rpa
    public float getBottomOffset() {
        return this.D0.A0.getBottom();
    }

    public zv1 getChatActivity() {
        return this.D0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.D0.getThemedColor(brb.ua);
        ColorDrawable colorDrawable = this.C0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.C0 = new ColorDrawable(themedColor);
        }
        return this.C0;
    }

    @Override // rpa
    public int getKeyboardHeight() {
        if (this.D0.nb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // rpa
    public float getListTranslationY() {
        return this.D0.A0.getTranslationY();
    }

    @Override // rpa
    public Drawable getNewDrawable() {
        zv1 zv1Var = this.D0;
        if (zv1Var.U7()) {
            return getCompactBackground();
        }
        Drawable l = zv1Var.Ca.l();
        return l != null ? l : super.getNewDrawable();
    }

    @Override // rpa
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.D0.Ca.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // rpa
    public int getScrollOffset() {
        return this.D0.A0.computeVerticalScrollOffset();
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        qm5 qm5Var;
        qm5 qm5Var2;
        qm5 qm5Var3;
        wr1 wr1Var;
        super.onAttachedToWindow();
        zv1 zv1Var = this.D0;
        if (zv1Var.nb) {
            this.I.b = zv1Var.m1;
        } else {
            qm5Var = ((e) zv1Var).parentLayout;
            if (qm5Var != null) {
                qm5Var2 = ((e) zv1Var).parentLayout;
                if (((ActionBarLayout) qm5Var2).b) {
                    hb hbVar = this.I;
                    qm5Var3 = ((e) zv1Var).parentLayout;
                    hbVar.b = (FrameLayout) qm5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.I.c();
        zv1Var.a0.setAdjustPanLayoutHelper(this.I);
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null && ((s67Var.g4() || s67.K4(s67Var.k)) && s67Var.T == 0 && s67.B0(s67Var.k) == zv1Var.l6)) {
            MediaController.z().s0(zv1Var.e6(false), zv1Var.L8, zv1Var.J8, true);
        }
        ge2 ge2Var = zv1Var.na;
        if (ge2Var != null) {
            ge2Var.G.I();
            wm wmVar = ge2Var.l0;
            if (wmVar != null && (wr1Var = ge2Var.b0) != null) {
                wmVar.b(wr1Var);
            }
            op7.f(ge2Var.f0).b(ge2Var, 2);
        }
        zv1Var.Va.i();
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        wr1 wr1Var;
        super.onDetachedFromWindow();
        this.I.d();
        zv1 zv1Var = this.D0;
        ge2 ge2Var = zv1Var.na;
        if (ge2Var != null) {
            op7.f(ge2Var.f0).n(ge2Var, 2);
            ge2Var.G.K();
            wm wmVar = ge2Var.l0;
            if (wmVar != null && (wr1Var = ge2Var.b0) != null) {
                wmVar.o(wr1Var);
            }
            ge2Var.R = 0.0f;
            ge2Var.Q = 0L;
            zv1Var.na = null;
        }
        zv1Var.Va.j();
        hm.c3(new kd((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        zv1 zv1Var;
        b91 b91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (b91Var = (zv1Var = this.D0).N2) == null || !b91Var.a() || zv1Var.N2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Bd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        int L;
        boolean z2;
        a aVar3;
        int i11;
        a aVar4;
        a aVar5;
        a aVar6;
        a aVar7;
        int childCount = getChildCount();
        int measuredWidth = getMeasuredWidth();
        zv1 zv1Var = this.D0;
        rr1 rr1Var = zv1Var.w;
        int i12 = (measuredWidth - zv1Var.Db) - zv1Var.Eb;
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
                int i15 = i14 & op7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    g = um8.g(i12, measuredWidth2, 2, zv1Var.Db) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = zv1Var.Db + layoutParams.leftMargin;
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
                        if (a0(childAt)) {
                            i9 = 0;
                            i6 = 0;
                        } else {
                            if (childAt != zv1Var.ka && childAt != zv1Var.va && childAt != zv1Var.U && !(childAt instanceof fi5) && childAt != zv1Var.n0) {
                                if (childAt instanceof npb) {
                                    i10 = zv1Var.Ya;
                                } else if (childAt == zv1Var.f1) {
                                    aVar3 = ((e) zv1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) zv1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (zv1Var.a0.W0(childAt)) {
                                    if (!hm.E) {
                                        z2 = ((e) zv1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = zv1Var.a0.getBottom();
                                        }
                                    }
                                    i9 = zv1Var.a0.getTop() - childAt.getMeasuredHeight();
                                    L = hm.L(1.0f);
                                    i9 += L;
                                } else {
                                    ns1 ns1Var = zv1Var.a0;
                                    if (ns1Var != null && (childAt == ns1Var.D2 || childAt == ns1Var.C2)) {
                                        i9 = um8.B(7.0f, rr1Var.e(), i9);
                                        i6 -= hm.L(3.0f);
                                    } else if (childAt == zv1Var.L2) {
                                        i9 = um8.B(7.0f, rr1Var.e(), i9);
                                    } else if (ns1Var != null && childAt == ns1Var.f1) {
                                        i9 = um8.B(9.0f, rr1Var.e(), i9);
                                    } else if (childAt == zv1Var.A0 || childAt == zv1Var.y0 || childAt == zv1Var.m3 || childAt == zv1Var.n3 || childAt == zv1Var.o3) {
                                        i10 = zv1Var.Ya;
                                    } else if (childAt != zv1Var.R) {
                                        aVar = ((e) zv1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (zv1Var.isInPreviewMode()) {
                                                L = hm.L(1.0f);
                                                i9 += L;
                                            }
                                        } else if (childAt == zv1Var.J8) {
                                            aVar2 = ((e) zv1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != zv1Var.q3 && childAt != zv1Var.r3 && childAt != zv1Var.x0) {
                                            if (childAt instanceof t77) {
                                                i9 = hm.m;
                                            } else if (childAt != zv1Var.V) {
                                                if (childAt != zv1Var.c4) {
                                                }
                                            }
                                        }
                                    } else if (ns1Var.c1()) {
                                        i9 -= hm.L(48.0f);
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
                    g = (measuredWidth - zv1Var.Eb) - measuredWidth2;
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
        ds1 ds1Var = zv1Var.n3;
        if (ds1Var != null) {
            ds1Var.setBackgroundHeight(getMeasuredHeight());
        }
        zv1Var.O7();
        zv1Var.Q7();
        zv1Var.wd(false, false);
        R();
        zv1Var.F5();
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
        v31 v31Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        qr1 qr1Var;
        r7 r7Var;
        a aVar7;
        r7 r7Var2;
        q6 q6Var;
        a aVar8;
        r7 r7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        zv1 zv1Var = this.D0;
        rr1 rr1Var = zv1Var.w;
        int i7 = (size - zv1Var.Db) - zv1Var.Eb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        f15 f15Var = zv1Var.N.a;
        if (f15Var instanceof g15) {
            ((g15) f15Var).b(i7, size2);
        }
        int i8 = 0;
        if (this.o0 != i7) {
            zv1Var.T4 = false;
            this.o0 = makeMeasureSpec;
            z4 = ((e) zv1Var).inPreviewMode;
            if (z4 || (user = zv1Var.f) == null || !user.self) {
                zv1Var.ia = false;
            } else {
                yoa titleTextView = zv1Var.p1.getTitleTextView();
                if (i7 - hm.L(152.0f) > hm.L(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !zv1Var.ja;
                    zv1Var.ia = z5;
                    if (!z5 || zv1Var.ja || nec.x(zv1Var.f)) {
                        qr1Var = zv1Var.p1;
                        if (qr1Var != null && qr1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) zv1Var.p1.getLayoutParams()).rightMargin = hm.L(zv1Var.g4 != 3 && ((r7Var = zv1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        qr1 qr1Var2 = zv1Var.p1;
                        if (qr1Var2 != null && qr1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) zv1Var.p1.getLayoutParams()).rightMargin = hm.L(52.0f);
                        }
                    }
                    if (zv1Var.ia) {
                        r7 r7Var4 = zv1Var.j0;
                        if (r7Var4 != null) {
                            r7Var4.S(40);
                        }
                        r7 r7Var5 = zv1Var.p0;
                        if (r7Var5 != null) {
                            r7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) zv1Var).actionBar;
                        if (!aVar8.o0 && (r7Var3 = zv1Var.p0) != null) {
                            r7Var3.setVisibility(0);
                        }
                        r7 r7Var6 = zv1Var.j0;
                        if (r7Var6 != null) {
                            r7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) zv1Var).actionBar;
                    if (!aVar7.o0 && (q6Var = zv1Var.q0) != null) {
                        q6Var.e((zv1Var.ja || zv1Var.ia) ? 8 : 0);
                    }
                    r7Var2 = zv1Var.j0;
                    if (r7Var2 != null) {
                        TLRPC.UserFull userFull = zv1Var.s8;
                        if (zv1Var.ja) {
                            r7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            r7Var2.S(32);
                        }
                    }
                    zv1Var.T4 = false;
                } else {
                    zv1Var.ia = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            qr1Var = zv1Var.p1;
            if (qr1Var != null) {
                ((ViewGroup.MarginLayoutParams) zv1Var.p1.getLayoutParams()).rightMargin = hm.L(zv1Var.g4 != 3 && ((r7Var = zv1Var.m0) == null || r7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (zv1Var.ia) {
            }
            aVar7 = ((e) zv1Var).actionBar;
            if (!aVar7.o0) {
                q6Var.e((zv1Var.ja || zv1Var.ia) ? 8 : 0);
            }
            r7Var2 = zv1Var.j0;
            if (r7Var2 != null) {
            }
            zv1Var.T4 = false;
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
        boolean z6 = this.f + zv1Var.Ma >= hm.L(20.0f);
        if (this.n0 != size2) {
            Q();
        }
        int keyboardHeight = getKeyboardHeight();
        if (zv1Var.Na > 0 && keyboardHeight <= hm.L(20.0f)) {
            i3 = zv1Var.Na;
            zv1Var.Ma = i3;
        } else if (keyboardHeight <= hm.L(20.0f)) {
            i3 = zv1Var.a0.V0() ? zv1Var.a0.getEmojiPadding() : 0;
            zv1Var.Ma = i3;
        } else {
            zv1Var.Ma = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + zv1Var.Ma >= hm.L(20.0f);
        if (MediaController.z().v0 != null && MediaController.z().v0.g4() && z6 != z7) {
            for (int i9 = 0; i9 < zv1Var.A0.getChildCount(); i9++) {
                View childAt = zv1Var.A0.getChildAt(i9);
                if (childAt instanceof bd2) {
                    s67 messageObject = ((bd2) childAt).getMessageObject();
                    if (messageObject.g4() && MediaController.z().H(messageObject)) {
                        zv1Var.A0.getClass();
                        int S = RecyclerView.S(childAt);
                        if (S >= 0) {
                            zv1Var.C0.h1(S, (int) (((((zv1Var.A0.getMeasuredHeight() - zv1Var.Q9) - zv1Var.Za) + ((this.f + zv1Var.Ma) - r1)) - (z7 ? hm.u : hm.b3(zv1Var.f8(), zv1Var.U7()))) / 2.0f), false);
                            zv1Var.D0.g(S);
                            this.I.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(zv1Var.a0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) zv1Var).inPreviewMode;
                            if (!z || zv1Var.nb) {
                                this.m0 = 0;
                            } else {
                                this.m0 = zv1Var.a0.getMeasuredHeight();
                            }
                            zv1Var.Ya = 0;
                            zv1Var.Za = 0;
                            if (rha.f() && !zv1Var.nb && zv1Var.H != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = zv1Var.I;
                                zv1Var.Ya = i11;
                                zv1Var.Za = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != zv1Var.a0) {
                                    aVar4 = ((e) zv1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (a0(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == zv1Var.A0 || childAt2 == zv1Var.y0 || (childAt2 instanceof npb)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(hm.L(10.0f), zv1Var.Ya + size2 + zv1Var.Za), TLObject.FLAG_30));
                                        } else if (childAt2 == zv1Var.R) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int L = hm.L(10.0f);
                                            int i13 = i10 - this.m0;
                                            z3 = ((e) zv1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(L, hm.L((zv1Var.a0.c1() ? 48 : i8) + 2) + (i13 - (z3 ? hm.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == zv1Var.q3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            zv1Var.q3.setInternalPadding(hm.L(12.0f) + rr1Var.e() + ((int) zv1Var.sd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == zv1Var.r3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - rr1Var.e()) - ((int) zv1Var.sd)) - hm.L(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == zv1Var.f1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (zv1Var.a0.W0(childAt2)) {
                                            jz1 jz1Var = zv1Var.a0.w2;
                                            if (childAt2 == jz1Var && jz1Var != null) {
                                                i12 = jz1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) zv1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.m0) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, hm.L(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (hm.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.m0) + measuredHeight) - hm.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, hm.L(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            fs1 fs1Var = zv1Var.X1;
                                            if (childAt2 == fs1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fs1Var.getLayoutParams();
                                                p37 adapter = zv1Var.X1.getAdapter();
                                                if (adapter.x0 == null || adapter.i0) {
                                                    zv1Var.X1.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    zv1Var.X1.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == zv1Var.v9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + zv1Var.Ya;
                                                if (keyboardHeight <= hm.L(20.0f) || getLayoutParams().height >= 0 || zv1Var.nb) {
                                                    ou1 ou1Var = zv1Var.v9;
                                                    ou1Var.d0 = 0;
                                                    ou1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    ou1 ou1Var2 = zv1Var.v9;
                                                    ou1Var2.d0 = keyboardHeight;
                                                    ou1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof t77) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - hm.m) - hm.n, TLObject.FLAG_30));
                                            } else if (childAt2 == zv1Var.g2) {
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
                            if (zv1Var.S4) {
                                zv1Var.T4 = true;
                                zv1Var.O7();
                                zv1Var.Q7();
                                zv1Var.S4 = false;
                                wr1 wr1Var = zv1Var.A0;
                                wr1Var.measure(View.MeasureSpec.makeMeasureSpec(wr1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zv1Var.A0.getMeasuredHeight(), TLObject.FLAG_30));
                                zv1Var.T4 = false;
                            }
                            i5 = zv1Var.N4;
                            if (i5 != -1) {
                                hm.c3(new ze((Object) this, i5, (byte) 20));
                                zv1Var.N4 = -1;
                            }
                            v31Var = v31.x;
                            if (v31Var != null && zv1Var.Vc != null) {
                                v31Var.l();
                            }
                            zv1Var.e5();
                            this.n0 = size2;
                        }
                    }
                }
            }
        }
        ey1 ey1Var = zv1Var.a0.M4;
        hm.r(ey1Var);
        ey1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(zv1Var.a0, makeMeasureSpec, 0, i2, 0);
        z = ((e) zv1Var).inPreviewMode;
        if (z) {
        }
        this.m0 = 0;
        zv1Var.Ya = 0;
        zv1Var.Za = 0;
        if (rha.f()) {
            int i112 = zv1Var.I;
            zv1Var.Ya = i112;
            zv1Var.Za = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (zv1Var.S4) {
        }
        i5 = zv1Var.N4;
        if (i5 != -1) {
        }
        v31Var = v31.x;
        if (v31Var != null) {
            v31Var.l();
        }
        zv1Var.e5();
        this.n0 = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        zv1 zv1Var = this.D0;
        ul0.c(zv1Var.Q8, zv1Var.fragmentView);
        zv1Var.R8.d();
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
        zv1 zv1Var = this.D0;
        zv1Var.T9 = i2;
        zv1Var.O7();
        zv1Var.Q7();
    }

    @Override // rpa
    public final void K() {
    }

    @Override // rpa
    public final void V() {
    }

    @Override // rpa
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
