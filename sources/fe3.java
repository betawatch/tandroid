// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fe3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {l8c.Qj, l8c.Rj, l8c.Uj, l8c.Tj, l8c.Sj, l8c.Yj, l8c.Zj};
    public static final int[] w = {R.drawable.msg_filled_data_videos, R.drawable.msg_filled_data_files, R.drawable.msg_filled_data_photos, R.drawable.msg_filled_data_messages, R.drawable.msg_filled_data_music, R.drawable.msg_filled_data_voice, R.drawable.msg_filled_data_calls};
    public static final int[] x = {2131748395, 2131748404, 2131748399, 2131748080, 2131748401, 2131748411, 2131752538};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public z5d a;
    public y5d b;
    public FrameLayout c;
    public View d;
    public final hq9 e;
    public boolean f;
    public int h;
    public int n;

    public fe3() {
        super(null);
        this.e = new hq9(0, false);
    }

    public final void F0() {
        View currentView = this.a.getCurrentView();
        if (currentView instanceof ce3) {
            ce3 ce3Var = (ce3) currentView;
            ce3Var.k1(new yd3(ce3Var));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(xo6.M0(2131747929, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 10);
        n9c.h(l8c.U6, null, b6Var);
        z5d z5dVar = new z5d(context, null);
        this.a = z5dVar;
        z5dVar.setAdapter(new fr2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.m(-2, true);
        b6Var.addView(this.a, mgf.e(-1, -1, j38.D1));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, mgf.e(-1, 0, 48));
        this.d.getLayoutParams().height = cn.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(zi0.h(this.h) - cn.M(9.66f));
        this.c.addView(this.b, mgf.c(48.0f, -1));
        this.c.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        FrameLayout frameLayout = this.c;
        io0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(fie.m(this.resourceProvider));
        c.r(cn.M(9.66f));
        c.s(cn.M(18.0f));
        frameLayout.setBackground(c);
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        z5d z5dVar2 = this.a;
        v4b v4bVar = this.simpleActionBar;
        h8c h8cVar = this.resourceProvider;
        baseSimpleGlass.n = b6Var;
        baseSimpleGlass.o = z5dVar2;
        baseSimpleGlass.a.c(z5dVar2);
        baseSimpleGlass.l(b6Var, v4bVar, h8cVar);
        getBaseSimpleGlass().p = new yi0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        b6Var.addView(this.c, mgf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h8c getResourceProvider() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.f ? super.isLightStatusBar() : cn.B(l8c.v0(null, l8c.q8, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getY() <= cn.M(48.0f) + a.getCurrentActionBarHeight()) {
                return true;
            }
        }
        return this.a.getCurrentPosition() == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h = i2;
        this.n = i4;
        this.c.setTranslationY(zi0.h(i2) - cn.M(9.66f));
        this.d.getLayoutParams().height = cn.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ce3 ce3Var = (ce3) it.next();
            fe3 fe3Var = ce3Var.z3;
            zi0.i(ce3Var, fe3Var.h, fe3Var.n, cn.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            j38.e().k(j38.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
