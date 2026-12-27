// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ad5 extends e {
    public vt0 H;
    public int I;
    public vh6 J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public final Paint O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final xc5 a;
    public final xc5 b;
    public pn9 c;
    public Drawable d;
    public odb e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public zc5 s;
    public float w;
    public final Canvas x;
    public float y;

    public ad5() {
        super(null);
        int i = fqd.yk;
        int i2 = fqd.zk;
        int i3 = fqd.Ak;
        int i4 = fqd.Bk;
        this.a = new xc5(i, i2, i3, i4, null, (byte) 0);
        xc5 xc5Var = new xc5(i, i2, i3, i4, null, (byte) 1);
        this.b = xc5Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.I = -1;
        this.K = true;
        this.O = new Paint();
        xc5Var.n = true;
        this.T = -1;
    }

    public void C0() {
        View view;
        int i;
        pn9 pn9Var = this.c;
        if (pn9Var == null || pn9Var.getChildCount() <= 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= this.c.getChildCount()) {
                view = null;
                i = -1;
                break;
            }
            view = this.c.getChildAt(i2);
            this.c.getClass();
            i = RecyclerView.U(view);
            if (i >= 0 && view.getTop() < Integer.MAX_VALUE) {
                view.getTop();
                break;
            }
            i2++;
        }
        if (view != null) {
            this.T = i;
            this.U = view.getTop();
        }
    }

    public final Paint D0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        xc5 xc5Var = this.b;
        xc5Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return xc5Var.f;
    }

    public final void E0() {
        if (this.s.getMeasuredWidth() == 0 || this.s.getMeasuredHeight() == 0 || this.H == null) {
            return;
        }
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        xc5 xc5Var = this.a;
        xc5Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
        Canvas canvas = this.x;
        canvas.save();
        canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
        canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), xc5Var.f);
        canvas.restore();
    }

    public final void F0() {
        if (this.H != null) {
            if (this.actionBar == null && this.simpleActionBar == null) {
                return;
            }
            this.O.setColor(getThemedColor(fqd.b5));
            if (this.actionBar != null) {
                int v0 = fqd.v0(null, fqd.Ck, false);
                if (v0 != this.R) {
                    this.R = v0;
                    this.actionBar.L(v0, false);
                }
                int p = fr2.p(v0, 60);
                a aVar = this.actionBar;
                if (aVar.t0 != p) {
                    aVar.K(p, false);
                }
            }
            this.e.a.g();
            vt0 vt0Var = this.H;
            if (vt0Var != null) {
                boolean z = this.Q;
                TextView textView = (TextView) vt0Var.b;
                if (z) {
                    int i = fqd.A6;
                    textView.setTextColor(fqd.v0(null, i, false));
                    ((nj6) this.H.c).setTextColor(fqd.v0(null, i, false));
                    ((nj6) this.H.c).setLinkTextColor(fqd.v0(null, fqd.Rc, false));
                } else {
                    int i2 = fqd.Ck;
                    textView.setTextColor(fqd.v0(null, i2, false));
                    ((nj6) this.H.c).setTextColor(fqd.v0(null, i2, false));
                    ((nj6) this.H.c).setLinkTextColor(fqd.v0(null, fqd.Rc, false));
                }
            }
            E0();
        }
    }

    public final void G0(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.e.setPaused(z);
            this.s.invalidate();
        }
    }

    public boolean H0() {
        return this instanceof xhb;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(fqd.b5);
        this.S = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        ww5 ww5Var = this.parentLayout;
        this.M = (ww5Var == null || !((ActionBarLayout) ww5Var).W0) ? an.m : 0;
        this.s = new zc5(this, getParentActivity());
        if (this.simpleActionBar == null) {
            ww5 ww5Var2 = this.parentLayout;
            if (ww5Var2 != null && ((ActionBarLayout) ww5Var2).W0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new pn9(context, null);
        vh6 t0 = t0(context);
        this.J = t0;
        this.c.setLayoutManager(t0);
        vh6 vh6Var = this.J;
        if (vh6Var instanceof em4) {
            ((em4) vh6Var).R = true;
        }
        un9 s0 = s0();
        this.c.setAdapter(s0);
        boolean z = s0 instanceof kce;
        pn9 pn9Var = this.c;
        if (z) {
            u42 u42Var = new u42(this, (byte) 2);
            int M = an.M(12.0f);
            float M2 = an.M(16.0f);
            pn9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new q(pn9Var, u42Var, sparseIntArray, (byte) 3), new u42(sparseIntArray, (byte) 8));
            pn9Var.B1((fge) pair.first, (fge) pair.second, M, M2, true);
        } else {
            pn9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.l(new ss2(this, (byte) 18));
        this.H = new vt0(context);
        zc5 zc5Var = this.s;
        odb u0 = u0();
        this.e = u0;
        zc5Var.addView(u0, hyg.c(-2.0f, -1));
        this.s.addView(this.H, hyg.c(-2.0f, -1));
        q0();
        this.s.addView(x0());
        this.fragmentView = this.s;
        rk2 rk2Var = new rk2(this, (byte) 22);
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar != null) {
            o3bVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(rk2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setActionBarMenuOnItemClick(rk2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        F0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return o5h.a(new k30(this, (byte) 7), fqd.uk, fqd.vk, fqd.wk, fqd.xk, fqd.yk, fqd.zk, fqd.Ak, fqd.Bk, fqd.Ck, fqd.Ek, fqd.Fk, fqd.Dk, fqd.Ik);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return this.Q && !fqd.I.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        G0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onPause() {
        super.onPause();
        odb odbVar = this.e;
        if (odbVar != null) {
            odbVar.setPaused(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onResume() {
        super.onResume();
        this.e.setPaused(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            int themedColor = getThemedColor(fqd.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.S) {
                this.S = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            odb odbVar = this.e;
            if (odbVar == null || odbVar.a == null || this.s == null) {
                return;
            }
            F0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public void p0() {
        pn9 pn9Var = this.c;
        if (pn9Var == null || this.J == null || this.T < 0) {
            return;
        }
        int i = this.U;
        pn9Var.N(0);
        this.J.g1(this.T, i);
        this.T = -1;
    }

    public void q0() {
        this.s.addView(this.c, hyg.c(-1.0f, -1));
    }

    public final void r0(String str, CharSequence charSequence, FrameLayout frameLayout, cr0 cr0Var) {
        vt0 vt0Var = this.H;
        FrameLayout frameLayout2 = (FrameLayout) vt0Var.e;
        ((TextView) vt0Var.b).setText(str);
        nj6 nj6Var = (nj6) vt0Var.c;
        nj6Var.setText(charSequence);
        nj6Var.setMaxWidth(ls5.a(nj6Var.getText(), nj6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) vt0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, hyg.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (cr0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(cr0Var, hyg.e(-1, -2, 1));
            frameLayout2.setClickable(cr0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        vt0Var.requestLayout();
    }

    public abstract un9 s0();

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        G0(showDialog != null);
        return showDialog;
    }

    public vh6 t0(Context context) {
        return this.K ? new em4((an.M(68.0f) + this.M) - an.M(16.0f), this.c) : new vh6();
    }

    public odb u0() {
        return new yb(getParentActivity(), (byte) 3);
    }

    public boolean v0() {
        return !(this instanceof xhb);
    }

    public View w0(Context context) {
        wb wbVar = new wb((byte) 14, (Activity) context, this);
        wbVar.setTag(-33024);
        return wbVar;
    }

    public final FrameLayout x0() {
        o3b o3bVar = this.simpleActionBar;
        return o3bVar != null ? o3bVar : this.actionBar;
    }

    public float y0() {
        return 0.0f;
    }

    public View z0() {
        return this.c;
    }

    public void A0(boolean z) {
    }

    public void B0(float f) {
    }
}
