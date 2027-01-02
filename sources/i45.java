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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class i45 extends e {
    public ls0 H;
    public int I;
    public h66 J;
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
    public final f45 a;
    public final f45 b;
    public a89 c;
    public Drawable d;
    public ita e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public h45 s;
    public float w;
    public final Canvas x;
    public float y;

    public i45() {
        super(null);
        int i = eve.yk;
        int i2 = eve.zk;
        int i3 = eve.Ak;
        int i4 = eve.Bk;
        this.a = new f45(i, i2, i3, i4, null, (byte) 0);
        f45 f45Var = new f45(i, i2, i3, i4, null, (byte) 1);
        this.b = f45Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.I = -1;
        this.K = true;
        this.O = new Paint();
        f45Var.n = true;
        this.T = -1;
    }

    public void C0() {
        View view;
        int i;
        a89 a89Var = this.c;
        if (a89Var == null || a89Var.getChildCount() <= 0) {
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
        f45 f45Var = this.b;
        f45Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return f45Var.f;
    }

    public final void E0() {
        if (this.s.getMeasuredWidth() == 0 || this.s.getMeasuredHeight() == 0 || this.H == null) {
            return;
        }
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        f45 f45Var = this.a;
        f45Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
        Canvas canvas = this.x;
        canvas.save();
        canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
        canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), f45Var.f);
        canvas.restore();
    }

    public final void F0() {
        if (this.H != null) {
            if (this.actionBar == null && this.simpleActionBar == null) {
                return;
            }
            this.O.setColor(getThemedColor(eve.b5));
            if (this.actionBar != null) {
                int v0 = eve.v0(null, eve.Ck, false);
                if (v0 != this.R) {
                    this.R = v0;
                    this.actionBar.M(v0, false);
                }
                int p = im2.p(v0, 60);
                a aVar = this.actionBar;
                if (aVar.t0 != p) {
                    aVar.L(p, false);
                }
            }
            this.e.a.g();
            ls0 ls0Var = this.H;
            if (ls0Var != null) {
                boolean z = this.Q;
                TextView textView = (TextView) ls0Var.b;
                if (z) {
                    int i = eve.A6;
                    textView.setTextColor(eve.v0(null, i, false));
                    ((x76) this.H.c).setTextColor(eve.v0(null, i, false));
                    ((x76) this.H.c).setLinkTextColor(eve.v0(null, eve.Rc, false));
                } else {
                    int i2 = eve.Ck;
                    textView.setTextColor(eve.v0(null, i2, false));
                    ((x76) this.H.c).setTextColor(eve.v0(null, i2, false));
                    ((x76) this.H.c).setLinkTextColor(eve.v0(null, eve.Rc, false));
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
        return this instanceof oxa;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(eve.b5);
        this.S = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        hm5 hm5Var = this.parentLayout;
        this.M = (hm5Var == null || !((ActionBarLayout) hm5Var).W0) ? pm.m : 0;
        this.s = new h45(this, getParentActivity());
        if (this.simpleActionBar == null) {
            hm5 hm5Var2 = this.parentLayout;
            if (hm5Var2 != null && ((ActionBarLayout) hm5Var2).W0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new a89(context, null);
        h66 t0 = t0(context);
        this.J = t0;
        this.c.setLayoutManager(t0);
        h66 h66Var = this.J;
        if (h66Var instanceof qe4) {
            ((qe4) h66Var).R = true;
        }
        d89 s0 = s0();
        this.c.setAdapter(s0);
        boolean z = s0 instanceof jgf;
        a89 a89Var = this.c;
        if (z) {
            h12 h12Var = new h12(this, (byte) 2);
            int M = pm.M(12.0f);
            float M2 = pm.M(16.0f);
            a89Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new q(a89Var, h12Var, sparseIntArray, (byte) 3), new h12(sparseIntArray, (byte) 8));
            a89Var.B1((yjf) pair.first, (yjf) pair.second, M, M2, true);
        } else {
            a89Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.l(new un2(this, (byte) 19));
        this.H = new ls0(context);
        h45 h45Var = this.s;
        ita u0 = u0();
        this.e = u0;
        h45Var.addView(u0, f2i.c(-2.0f, -1));
        this.s.addView(this.H, f2i.c(-2.0f, -1));
        p0();
        this.s.addView(x0());
        this.fragmentView = this.s;
        yf2 yf2Var = new yf2(this, (byte) 23);
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            sjaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(yf2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setActionBarMenuOnItemClick(yf2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        F0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return dbi.a(new p20(this, (byte) 7), eve.uk, eve.vk, eve.wk, eve.xk, eve.yk, eve.zk, eve.Ak, eve.Bk, eve.Ck, eve.Ek, eve.Fk, eve.Dk, eve.Ik);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return this.Q && !eve.I.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public void n0() {
        a89 a89Var = this.c;
        if (a89Var == null || this.J == null || this.T < 0) {
            return;
        }
        int i = this.U;
        a89Var.N(0);
        this.J.g1(this.T, i);
        this.T = -1;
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
        ita itaVar = this.e;
        if (itaVar != null) {
            itaVar.setPaused(true);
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
            int themedColor = getThemedColor(eve.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.S) {
                this.S = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            ita itaVar = this.e;
            if (itaVar == null || itaVar.a == null || this.s == null) {
                return;
            }
            F0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public void p0() {
        this.s.addView(this.c, f2i.c(-1.0f, -1));
    }

    public final void r0(String str, CharSequence charSequence, FrameLayout frameLayout, ke keVar) {
        ls0 ls0Var = this.H;
        FrameLayout frameLayout2 = (FrameLayout) ls0Var.e;
        ((TextView) ls0Var.b).setText(str);
        x76 x76Var = (x76) ls0Var.c;
        x76Var.setText(charSequence);
        x76Var.setMaxWidth(yh5.a(x76Var.getText(), x76Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) ls0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, f2i.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (keVar != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(keVar, f2i.e(-1, -2, 1));
            frameLayout2.setClickable(keVar.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        ls0Var.requestLayout();
    }

    public abstract d89 s0();

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        G0(showDialog != null);
        return showDialog;
    }

    public h66 t0(Context context) {
        return this.K ? new qe4((pm.M(68.0f) + this.M) - pm.M(16.0f), this.c) : new h66();
    }

    public ita u0() {
        return new yb(getParentActivity(), (byte) 3);
    }

    public boolean v0() {
        return !(this instanceof oxa);
    }

    public View w0(Context context) {
        wb wbVar = new wb((byte) 15, (Activity) context, this);
        wbVar.setTag(-33024);
        return wbVar;
    }

    public final FrameLayout x0() {
        sja sjaVar = this.simpleActionBar;
        return sjaVar != null ? sjaVar : this.actionBar;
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
