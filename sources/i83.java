// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i83 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {eve.Qj, eve.Rj, eve.Uj, eve.Tj, eve.Sj, eve.Yj, eve.Zj};
    public static final int[] w = {R.drawable.msg_filled_data_videos, R.drawable.msg_filled_data_files, R.drawable.msg_filled_data_photos, R.drawable.msg_filled_data_messages, R.drawable.msg_filled_data_music, R.drawable.msg_filled_data_voice, R.drawable.msg_filled_data_calls};
    public static final int[] x = {2131748365, 2131748404, 2131748399, 2131748050, 2131748401, 2131748411, 2131752538};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public srf a;
    public rrf b;
    public FrameLayout c;
    public View d;
    public final l99 e;
    public boolean f;
    public int h;
    public int n;

    public i83() {
        super(null);
        this.e = new l99(0, false);
    }

    public final void F0() {
        View currentView = this.a.getCurrentView();
        if (currentView instanceof f83) {
            f83 f83Var = (f83) currentView;
            f83Var.k1(new b83(f83Var));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131747899, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 12));
        c6 c6Var = new c6(context, (byte) 12);
        fwe.h(eve.U6, null, c6Var);
        srf srfVar = new srf(context, null);
        this.a = srfVar;
        srfVar.setAdapter(new zl2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.m(-2, true);
        c6Var.addView(this.a, f2i.e(-1, -1, jq7.D1));
        View view = new View(context);
        this.d = view;
        c6Var.addView(view, f2i.e(-1, 0, 48));
        this.d.getLayoutParams().height = pm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(wh0.h(this.h) - pm.M(9.66f));
        this.c.addView(this.b, f2i.c(48.0f, -1));
        this.c.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        FrameLayout frameLayout = this.c;
        zm0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(n3h.m(this.resourceProvider));
        c.r(pm.M(9.66f));
        c.s(pm.M(18.0f));
        frameLayout.setBackground(c);
        wh0 baseSimpleGlass = getBaseSimpleGlass();
        srf srfVar2 = this.a;
        sja sjaVar = this.simpleActionBar;
        ave aveVar = this.resourceProvider;
        baseSimpleGlass.n = c6Var;
        baseSimpleGlass.o = srfVar2;
        baseSimpleGlass.a.c(srfVar2);
        baseSimpleGlass.l(c6Var, sjaVar, aveVar);
        getBaseSimpleGlass().p = new vh0(this, c6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        c6Var.addView(this.c, f2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = c6Var;
        return c6Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.f ? super.isLightStatusBar() : pm.B(eve.v0(null, eve.q8, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getY() <= pm.M(48.0f) + a.getCurrentActionBarHeight()) {
                return true;
            }
        }
        return this.a.getCurrentPosition() == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h = i2;
        this.n = i4;
        this.c.setTranslationY(wh0.h(i2) - pm.M(9.66f));
        this.d.getLayoutParams().height = pm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            f83 f83Var = (f83) it.next();
            i83 i83Var = f83Var.z3;
            wh0.i(f83Var, i83Var.h, i83Var.n, pm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            jq7.e().k(jq7.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
