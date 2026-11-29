// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ia3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {brb.Yj, brb.Zj, brb.ck, brb.bk, brb.ak, brb.gk, brb.hk};
    public static final int[] w = {R.drawable.msg_filled_data_videos, R.drawable.msg_filled_data_files, R.drawable.msg_filled_data_photos, R.drawable.msg_filled_data_messages, R.drawable.msg_filled_data_music, R.drawable.msg_filled_data_voice, R.drawable.msg_filled_data_calls};
    public static final int[] x = {2131748481, 2131748490, 2131748485, 2131748171, 2131748487, 2131748497, 2131752544};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public xlc a;
    public wlc b;
    public FrameLayout c;
    public View d;
    public final jb9 e;
    public boolean f;
    public int h;
    public int n;

    public ia3() {
        super(null);
        this.e = new jb9(0, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(nd6.M0(2131748020, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 10);
        asb.h(brb.a7, null, b6Var);
        xlc xlcVar = new xlc(context, null);
        this.a = xlcVar;
        xlcVar.setAdapter(new tn2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.l(-2, true);
        b6Var.addView(this.a, dve.e(-1, -1, op7.D1));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, dve.e(-1, 0, 48));
        this.d.getLayoutParams().height = hm.L(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(fh0.f(this.h) - hm.L(9.66f));
        this.c.addView(this.b, dve.c(48.0f, -1));
        this.c.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        FrameLayout frameLayout = this.c;
        jm0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(swd.l(this.resourceProvider));
        c.r(hm.L(9.66f));
        c.s(hm.L(18.0f));
        frameLayout.setBackground(c);
        fh0 baseSimpleGlass = getBaseSimpleGlass();
        xlc xlcVar2 = this.a;
        eoa eoaVar = this.simpleActionBar;
        wqb wqbVar = this.resourceProvider;
        baseSimpleGlass.m = b6Var;
        baseSimpleGlass.n = xlcVar2;
        baseSimpleGlass.a.c(xlcVar2);
        baseSimpleGlass.j(b6Var, eoaVar, wqbVar);
        getBaseSimpleGlass().o = new eh0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().n = null;
        b6Var.addView(this.c, dve.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().a(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wqb getResourceProvider() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.f ? super.isLightStatusBar() : hm.B(brb.w0(null, brb.w8, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getY() <= hm.L(48.0f) + a.getCurrentActionBarHeight()) {
                return true;
            }
        }
        return this.a.getCurrentPosition() == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h = i2;
        this.n = i4;
        this.c.setTranslationY(fh0.f(i2) - hm.L(9.66f));
        this.d.getLayoutParams().height = hm.L(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            fa3 fa3Var = (fa3) it.next();
            ia3 ia3Var = fa3Var.w3;
            fh0.g(fa3Var, ia3Var.h, ia3Var.n, hm.L(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            op7.e().k(op7.u4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0() {
        View currentView = this.a.getCurrentView();
        if (currentView instanceof fa3) {
            fa3 fa3Var = (fa3) currentView;
            fa3Var.h1(new ba3(fa3Var), 700, true);
        }
    }
}
