// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tw8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, ypd {
    public final int[] H;
    public final Rect I;
    public ViewTreeObserver J;
    public int K;
    public final bp0 L;
    public final bp0 M;
    public final e10 a;
    public final dd b;
    public final uw8 c;
    public final qx1 d;
    public final FrameLayout.LayoutParams e;
    public final j4b f;
    public vw8 h;
    public vf2 n;
    public int r;
    public aq1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public tw8(qx1 qx1Var, bqd bqdVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.H = new int[2];
        this.I = new Rect();
        byte b = 12;
        yb8 yb8Var = new yb8(this, b);
        c93 c93Var = c93.h;
        this.L = new bp0(0, yb8Var, c93Var, 380L, false);
        this.M = new bp0(0, new yb8(this, b), c93Var, 380L, false);
        this.d = qx1Var;
        this.y = qx1Var.getMessagesController().r4.Z.f();
        e10 e10Var = new e10(this, activity, bqdVar, (byte) 1);
        this.a = e10Var;
        e10Var.setAllowTextEntitiesIntersection(true);
        hrd.X(e10Var, fqd.A6, bqdVar);
        hrd.G(e10Var, fqd.Rc, bqdVar);
        hrd.D(e10Var, fqd.B6, bqdVar);
        e10Var.setHint(oo6.M0(2131746747, null));
        e10Var.setTextSize(1, 15.0f);
        e10Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        e10Var.setBackground(null);
        e10Var.setImeOptions(268435462);
        e10Var.setInputType(e10Var.getInputType() | TLObject.FLAG_14);
        e10Var.addTextChangedListener(new gs6(this, (byte) 10));
        dd ddVar = new dd(activity);
        this.b = ddVar;
        int i = fqd.Ei;
        f3a d0 = fqd.d0(fqd.u0(i, bqdVar), 1, -1);
        drd M = hrd.M(i);
        ddVar.setBackground(d0);
        hrd.j(ddVar, d0, null, M, bqdVar);
        y4h.a(ddVar);
        uw8 uw8Var = new uw8(getContext(), 36);
        this.c = uw8Var;
        f3a d02 = fqd.d0(fqd.u0(i, bqdVar), 1, -1);
        drd M2 = hrd.M(i);
        uw8Var.setBackground(d02);
        hrd.j(uw8Var, d02, null, M2, bqdVar);
        uw8Var.setOnClickListener(new h46(this, qx1Var, (byte) 26));
        y4h.a(uw8Var);
        j4b j4bVar = new j4b(getContext());
        this.f = j4bVar;
        j4bVar.setTextSize(13);
        j4bVar.setGravity(17);
        j4bVar.setTranslationY(an.M(44.0f));
        j4bVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 29);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 28);
        this.w = b6Var2;
        b6Var.addView(b6Var2, hyg.c(-2.0f, -1));
        b6Var2.addView(j4bVar, hyg.e(54, 24, 53));
        b6Var2.addView(ddVar, hyg.e(44, 44, 51));
        b6Var2.addView(uw8Var, hyg.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(e10Var, hyg.d(-1, -2.0f, q28.D1, 39.0f, 0.0f, 47.0f, 0.0f));
        e10Var.setPadding(an.M(5.0f), an.M(11.0f), an.M(5.0f), an.M(11.0f));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.j7));
    }

    public vw8 getAttachedMedia() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.J = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.J;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.J.removeOnPreDrawListener(this);
        }
        this.J = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        bg2 bg2Var;
        sw8 sw8Var;
        vf2 vf2Var = this.n;
        if (vf2Var != null) {
            int i1 = vf2Var.getMessageObject().i1();
            if (this.n.isAttachedToWindow() && this.r == i1 && (bg2Var = this.n.A2) != null && (sw8Var = bg2Var.l) != null && bg2Var.s) {
                Rect bounds = sw8Var.getBounds();
                Rect rect = this.I;
                rect.set(bounds);
                vf2 vf2Var2 = this.n;
                int[] iArr = this.H;
                vf2Var2.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                getLocationInWindow(iArr);
                rect.offset(i - iArr[0], i2 - iArr[1]);
                int width = rect.width();
                FrameLayout.LayoutParams layoutParams = this.e;
                int i3 = layoutParams.width;
                b6 b6Var = this.x;
                if (i3 != width) {
                    layoutParams.width = width;
                    b6Var.setLayoutParams(layoutParams);
                }
                b6Var.setTranslationX(rect.left);
                b6Var.setTranslationY(an.M(0.66f) + rect.top);
                return true;
            }
            aq1 aq1Var = this.s;
            if (aq1Var != null) {
                aq1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(vf2 vf2Var) {
        this.n = vf2Var;
        this.r = vf2Var.getMessageObject().i1();
    }

    public void setColor(int i) {
        if (this.K != i) {
            this.K = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            dd ddVar = this.b;
            ((Drawable) ddVar.b).setColorFilter(porterDuffColorFilter);
            ((Drawable) ddVar.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            e10 e10Var = this.a;
            e10Var.setCursorColor(i);
            e10Var.setHandlesColor(i);
            e10Var.setHintTextColor(i);
        }
    }

    @Override // ypd
    public final void updateColors() {
        qx1 qx1Var;
        try {
            j4b j4bVar = this.f;
            if (j4bVar == null || (qx1Var = this.d) == null) {
                return;
            }
            j4bVar.setTextColor(fr2.f(this.M.e, fqd.u0(fqd.u6, qx1Var.getResourceProvider()), fqd.u0(fqd.j7, qx1Var.getResourceProvider())));
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
