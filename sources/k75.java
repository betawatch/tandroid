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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class k75 extends e {
    public ms0 E;
    public int F;
    public qb6 G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public final Paint L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public final h75 a;
    public final h75 b;
    public gg9 c;
    public Drawable d;
    public c5b e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public j75 s;
    public float w;
    public final Canvas x;
    public float y;

    public k75() {
        super(null);
        int i = gyb.yk;
        int i2 = gyb.zk;
        int i3 = gyb.Ak;
        int i4 = gyb.Bk;
        this.a = new h75(i, i2, i3, i4, null, (byte) 0);
        h75 h75Var = new h75(i, i2, i3, i4, null, (byte) 1);
        this.b = h75Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.F = -1;
        this.H = true;
        this.L = new Paint();
        h75Var.n = true;
        this.Q = -1;
    }

    public boolean A0() {
        return this instanceof m9b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(gyb.b5);
        this.P = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        ir5 ir5Var = this.parentLayout;
        this.J = (ir5Var == null || !((ActionBarLayout) ir5Var).T0) ? bm.m : 0;
        this.s = new j75(this, getParentActivity());
        if (this.simpleActionBar == null) {
            ir5 ir5Var2 = this.parentLayout;
            if (ir5Var2 != null && ((ActionBarLayout) ir5Var2).T0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new gg9(context, null);
        qb6 m0 = m0(context);
        this.G = m0;
        this.c.setLayoutManager(m0);
        qb6 qb6Var = this.G;
        if (qb6Var instanceof th4) {
            ((th4) qb6Var).R = true;
        }
        lg9 l0 = l0();
        this.c.setAdapter(l0);
        boolean z = l0 instanceof vjc;
        gg9 gg9Var = this.c;
        if (z) {
            d32 d32Var = new d32(this, (byte) 2);
            int M = bm.M(12.0f);
            float M2 = bm.M(16.0f);
            gg9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new r(gg9Var, d32Var, sparseIntArray, (byte) 3), new d32(sparseIntArray, (byte) 8));
            gg9Var.A1((dnc) pair.first, (dnc) pair.second, M, M2, true);
        } else {
            gg9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.k(new br2(this, (byte) 17));
        this.E = new ms0(context);
        j75 j75Var = this.s;
        c5b n0 = n0();
        this.e = n0;
        j75Var.addView(n0, l3f.c(-2.0f, -1));
        this.s.addView(this.E, l3f.c(-2.0f, -1));
        j0();
        this.s.addView(q0());
        this.fragmentView = this.s;
        ui2 ui2Var = new ui2(this, (byte) 22);
        eva evaVar = this.simpleActionBar;
        if (evaVar != null) {
            evaVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(ui2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setActionBarMenuOnItemClick(ui2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        y0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return naf.a(new b20(this, (byte) 7), gyb.uk, gyb.vk, gyb.wk, gyb.xk, gyb.yk, gyb.zk, gyb.Ak, gyb.Bk, gyb.Ck, gyb.Ek, gyb.Fk, gyb.Dk, gyb.Ik);
    }

    public void i0() {
        gg9 gg9Var = this.c;
        if (gg9Var == null || this.G == null || this.Q < 0) {
            return;
        }
        int i = this.R;
        gg9Var.M(0);
        this.G.g1(this.Q, i);
        this.Q = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return this.N && !gyb.I.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public void j0() {
        this.s.addView(this.c, l3f.c(-1.0f, -1));
    }

    public final void k0(String str, CharSequence charSequence, FrameLayout frameLayout, rp0 rp0Var) {
        ms0 ms0Var = this.E;
        FrameLayout frameLayout2 = (FrameLayout) ms0Var.e;
        ((TextView) ms0Var.b).setText(str);
        id6 id6Var = (id6) ms0Var.c;
        id6Var.setText(charSequence);
        id6Var.setMaxWidth(xm5.a(id6Var.getText(), id6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) ms0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, l3f.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (rp0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(rp0Var, l3f.e(-1, -2, 1));
            frameLayout2.setClickable(rp0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        ms0Var.requestLayout();
    }

    public abstract lg9 l0();

    public qb6 m0(Context context) {
        return this.H ? new th4((bm.M(68.0f) + this.J) - bm.M(16.0f), this.c) : new qb6();
    }

    public c5b n0() {
        return new yb(getParentActivity(), (byte) 3);
    }

    public boolean o0() {
        return !(this instanceof m9b);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        z0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onPause() {
        super.onPause();
        c5b c5bVar = this.e;
        if (c5bVar != null) {
            c5bVar.setPaused(true);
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
            int themedColor = getThemedColor(gyb.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.P) {
                this.P = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            c5b c5bVar = this.e;
            if (c5bVar == null || c5bVar.a == null || this.s == null) {
                return;
            }
            y0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public View p0(Context context) {
        wb wbVar = new wb((byte) 14, (Activity) context, this);
        wbVar.setTag(-33024);
        return wbVar;
    }

    public final FrameLayout q0() {
        eva evaVar = this.simpleActionBar;
        return evaVar != null ? evaVar : this.actionBar;
    }

    public float r0() {
        return 0.0f;
    }

    public View s0() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        Dialog showDialog = super.showDialog(dialog);
        z0(showDialog != null);
        return showDialog;
    }

    public void v0() {
        View view;
        int i;
        gg9 gg9Var = this.c;
        if (gg9Var == null || gg9Var.getChildCount() <= 0) {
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
            i = RecyclerView.T(view);
            if (i >= 0 && view.getTop() < Integer.MAX_VALUE) {
                view.getTop();
                break;
            }
            i2++;
        }
        if (view != null) {
            this.Q = i;
            this.R = view.getTop();
        }
    }

    public final Paint w0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        h75 h75Var = this.b;
        h75Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return h75Var.f;
    }

    public final void x0() {
        if (this.s.getMeasuredWidth() == 0 || this.s.getMeasuredHeight() == 0 || this.E == null) {
            return;
        }
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        h75 h75Var = this.a;
        h75Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
        Canvas canvas = this.x;
        canvas.save();
        canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
        canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), h75Var.f);
        canvas.restore();
    }

    public final void y0() {
        if (this.E != null) {
            if (this.actionBar == null && this.simpleActionBar == null) {
                return;
            }
            this.L.setColor(getThemedColor(gyb.b5));
            if (this.actionBar != null) {
                int v0 = gyb.v0(null, gyb.Ck, false);
                if (v0 != this.O) {
                    this.O = v0;
                    this.actionBar.L(v0, false);
                }
                int o = hp2.o(v0, 60);
                a aVar = this.actionBar;
                if (aVar.q0 != o) {
                    aVar.K(o, false);
                }
            }
            this.e.a.g();
            ms0 ms0Var = this.E;
            if (ms0Var != null) {
                boolean z = this.N;
                TextView textView = (TextView) ms0Var.b;
                if (z) {
                    int i = gyb.A6;
                    textView.setTextColor(gyb.v0(null, i, false));
                    ((id6) this.E.c).setTextColor(gyb.v0(null, i, false));
                    ((id6) this.E.c).setLinkTextColor(gyb.v0(null, gyb.Rc, false));
                } else {
                    int i2 = gyb.Ck;
                    textView.setTextColor(gyb.v0(null, i2, false));
                    ((id6) this.E.c).setTextColor(gyb.v0(null, i2, false));
                    ((id6) this.E.c).setLinkTextColor(gyb.v0(null, gyb.Rc, false));
                }
            }
            x0();
        }
    }

    public final void z0(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.e.setPaused(z);
            this.s.invalidate();
        }
    }

    public void t0(boolean z) {
    }

    public void u0(float f) {
    }
}
