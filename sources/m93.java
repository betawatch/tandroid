// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m93 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {xrb.Yj, xrb.Zj, xrb.ck, xrb.bk, xrb.ak, xrb.gk, xrb.hk};
    public static final int[] w = {R.drawable.msg_filled_data_videos, R.drawable.msg_filled_data_files, R.drawable.msg_filled_data_photos, R.drawable.msg_filled_data_messages, R.drawable.msg_filled_data_music, R.drawable.msg_filled_data_voice, R.drawable.msg_filled_data_calls};
    public static final int[] x = {2131748505, 2131748514, 2131748509, 2131748195, 2131748511, 2131748521, 2131752568};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public umc a;
    public tmc b;
    public FrameLayout c;
    public View d;
    public final gc9 e;
    public boolean f;
    public int h;
    public int n;

    public m93() {
        super(null);
        this.e = new gc9(0, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(xd6.M0(2131748044, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 10);
        vsb.h(xrb.a7, null, b6Var);
        umc umcVar = new umc(context, null);
        this.a = umcVar;
        umcVar.setAdapter(new wm2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.l(-2, true);
        b6Var.addView(this.a, rwe.e(-1, -1, lq7.D1));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, rwe.e(-1, 0, 48));
        this.d.getLayoutParams().height = hl.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(eg0.f(this.h) - hl.M(9.66f));
        this.c.addView(this.b, rwe.c(48.0f, -1));
        this.c.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        FrameLayout frameLayout = this.c;
        jl0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(cyd.l(this.resourceProvider));
        c.r(hl.M(9.66f));
        c.s(hl.M(18.0f));
        frameLayout.setBackground(c);
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        umc umcVar2 = this.a;
        cpa cpaVar = this.simpleActionBar;
        trb trbVar = this.resourceProvider;
        baseSimpleGlass.m = b6Var;
        baseSimpleGlass.n = umcVar2;
        baseSimpleGlass.a.c(umcVar2);
        baseSimpleGlass.j(b6Var, cpaVar, trbVar);
        getBaseSimpleGlass().o = new dg0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().n = null;
        b6Var.addView(this.c, rwe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().a(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final trb getResourceProvider() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.f ? super.isLightStatusBar() : hl.B(xrb.w0(null, xrb.w8, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getY() <= hl.M(48.0f) + a.getCurrentActionBarHeight()) {
                return true;
            }
        }
        return this.a.getCurrentPosition() == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h = i2;
        this.n = i4;
        this.c.setTranslationY(eg0.f(i2) - hl.M(9.66f));
        this.d.getLayoutParams().height = hl.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            j93 j93Var = (j93) it.next();
            m93 m93Var = j93Var.w3;
            eg0.g(j93Var, m93Var.h, m93Var.n, hl.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            lq7.e().k(lq7.u4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        View currentView = this.a.getCurrentView();
        if (currentView instanceof j93) {
            j93 j93Var = (j93) currentView;
            j93Var.i1(new f93(j93Var), 700, true);
        }
    }
}
