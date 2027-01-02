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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nj8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, xue {
    public final int[] H;
    public final Rect I;
    public ViewTreeObserver J;
    public int K;
    public final wn0 L;
    public final wn0 M;
    public final k00 a;
    public final bd b;
    public final oj8 c;
    public final ku1 d;
    public final FrameLayout.LayoutParams e;
    public final nka f;
    public pj8 h;
    public nb2 n;
    public int r;
    public sn1 s;
    public final eg8 w;
    public final eg8 x;
    public final int y;

    public nj8(ku1 ku1Var, ave aveVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.H = new int[2];
        this.I = new Rect();
        byte b = 18;
        ws7 ws7Var = new ws7(this, b);
        q33 q33Var = q33.h;
        this.L = new wn0(0, ws7Var, q33Var, 380L, false);
        this.M = new wn0(0, new ws7(this, b), q33Var, 380L, false);
        this.d = ku1Var;
        this.y = ku1Var.getMessagesController().r4.a0.f();
        k00 k00Var = new k00(this, activity, aveVar, (byte) 1);
        this.a = k00Var;
        k00Var.setAllowTextEntitiesIntersection(true);
        fwe.X(k00Var, eve.A6, aveVar);
        fwe.G(k00Var, eve.Rc, aveVar);
        fwe.D(k00Var, eve.B6, aveVar);
        k00Var.setHint(md6.M0(2131746714, null));
        k00Var.setTextSize(1, 15.0f);
        k00Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        k00Var.setBackground(null);
        k00Var.setImeOptions(268435462);
        k00Var.setInputType(k00Var.getInputType() | TLObject.FLAG_14);
        k00Var.addTextChangedListener(new jx4(this, (byte) 19));
        bd bdVar = new bd(activity, (byte) 8);
        this.b = bdVar;
        int i = eve.Ei;
        km9 d0 = eve.d0(eve.u0(i, aveVar), 1, -1);
        bwe M = fwe.M(i);
        bdVar.setBackground(d0);
        fwe.j(bdVar, d0, null, M, aveVar);
        bai.a(bdVar);
        oj8 oj8Var = new oj8(getContext(), 36);
        this.c = oj8Var;
        km9 d02 = eve.d0(eve.u0(i, aveVar), 1, -1);
        bwe M2 = fwe.M(i);
        oj8Var.setBackground(d02);
        fwe.j(oj8Var, d02, null, M2, aveVar);
        oj8Var.setOnClickListener(new iv5(this, ku1Var, (byte) 25));
        bai.a(oj8Var);
        nka nkaVar = new nka(getContext());
        this.f = nkaVar;
        nkaVar.setTextSize(13);
        nkaVar.setGravity(17);
        nkaVar.setTranslationY(pm.M(44.0f));
        nkaVar.setVisibility(8);
        eg8 eg8Var = new eg8(activity, (byte) 2);
        this.x = eg8Var;
        addView(eg8Var, layoutParams);
        eg8 eg8Var2 = new eg8(activity, (byte) 1);
        this.w = eg8Var2;
        eg8Var.addView(eg8Var2, f2i.c(-2.0f, -1));
        eg8Var2.addView(nkaVar, f2i.e(54, 24, 53));
        eg8Var2.addView(bdVar, f2i.e(44, 44, 51));
        eg8Var2.addView(oj8Var, f2i.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        eg8Var2.addView(k00Var, f2i.d(-1, -2.0f, jq7.D1, 39.0f, 0.0f, 47.0f, 0.0f));
        k00Var.setPadding(pm.M(5.0f), pm.M(11.0f), pm.M(5.0f), pm.M(11.0f));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.j7));
    }

    public pj8 getAttachedMedia() {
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
        sb2 sb2Var;
        mj8 mj8Var;
        nb2 nb2Var = this.n;
        if (nb2Var != null) {
            int j1 = nb2Var.getMessageObject().j1();
            if (this.n.isAttachedToWindow() && this.r == j1 && (sb2Var = this.n.A2) != null && (mj8Var = sb2Var.l) != null && sb2Var.s) {
                Rect bounds = mj8Var.getBounds();
                Rect rect = this.I;
                rect.set(bounds);
                nb2 nb2Var2 = this.n;
                int[] iArr = this.H;
                nb2Var2.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                getLocationInWindow(iArr);
                rect.offset(i - iArr[0], i2 - iArr[1]);
                int width = rect.width();
                FrameLayout.LayoutParams layoutParams = this.e;
                int i3 = layoutParams.width;
                eg8 eg8Var = this.x;
                if (i3 != width) {
                    layoutParams.width = width;
                    eg8Var.setLayoutParams(layoutParams);
                }
                eg8Var.setTranslationX(rect.left);
                eg8Var.setTranslationY(pm.M(0.66f) + rect.top);
                return true;
            }
            sn1 sn1Var = this.s;
            if (sn1Var != null) {
                sn1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(nb2 nb2Var) {
        this.n = nb2Var;
        this.r = nb2Var.getMessageObject().j1();
    }

    public void setColor(int i) {
        if (this.K != i) {
            this.K = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            bd bdVar = this.b;
            ((Drawable) bdVar.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) bdVar.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            k00 k00Var = this.a;
            k00Var.setCursorColor(i);
            k00Var.setHandlesColor(i);
            k00Var.setHintTextColor(i);
        }
    }

    @Override // xue
    public final void updateColors() {
        ku1 ku1Var;
        try {
            nka nkaVar = this.f;
            if (nkaVar == null || (ku1Var = this.d) == null) {
                return;
            }
            nkaVar.setTextColor(im2.f(this.M.e, eve.u0(eve.u6, ku1Var.getResourceProvider()), eve.u0(eve.j7, ku1Var.getResourceProvider())));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
