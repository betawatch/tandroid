// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bd3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {j6c.Qj, j6c.Rj, j6c.Uj, j6c.Tj, j6c.Sj, j6c.Yj, j6c.Zj};
    public static final int[] w = {R.drawable.msg_filled_data_videos, R.drawable.msg_filled_data_files, R.drawable.msg_filled_data_photos, R.drawable.msg_filled_data_messages, R.drawable.msg_filled_data_music, R.drawable.msg_filled_data_voice, R.drawable.msg_filled_data_calls};
    public static final int[] x = {2131748441, 2131748450, 2131748445, 2131748124, 2131748447, 2131748457, 2131752570};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public p3d a;
    public o3d b;
    public FrameLayout c;
    public View d;
    public final oo9 e;
    public boolean f;
    public int h;
    public int n;

    public bd3() {
        super(null);
        this.e = new oo9(0, false);
    }

    public final void F0() {
        View currentView = this.a.getCurrentView();
        if (currentView instanceof yc3) {
            yc3 yc3Var = (yc3) currentView;
            yc3Var.j1(new uc3(yc3Var));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(on6.M0(2131747973, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 10);
        m7c.h(j6c.U6, null, b6Var);
        p3d p3dVar = new p3d(context, null);
        this.a = p3dVar;
        p3dVar.setAdapter(new cq2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.n(-2, true);
        b6Var.addView(this.a, zdf.e(-1, -1, v18.D1));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, zdf.e(-1, 0, 48));
        this.d.getLayoutParams().height = cm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(zh0.h(this.h) - cm.M(9.66f));
        this.c.addView(this.b, zdf.c(48.0f, -1));
        this.c.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        FrameLayout frameLayout = this.c;
        hn0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(pfe.l(this.resourceProvider));
        c.r(cm.M(9.66f));
        c.s(cm.M(18.0f));
        frameLayout.setBackground(c);
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        p3d p3dVar2 = this.a;
        z2b z2bVar = this.simpleActionBar;
        f6c f6cVar = this.resourceProvider;
        baseSimpleGlass.n = b6Var;
        baseSimpleGlass.o = p3dVar2;
        baseSimpleGlass.a.c(p3dVar2);
        baseSimpleGlass.l(b6Var, z2bVar, f6cVar);
        getBaseSimpleGlass().p = new yh0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        b6Var.addView(this.c, zdf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final f6c getResourceProvider() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return !this.f ? super.isLightStatusBar() : cm.B(j6c.v0(null, j6c.q8, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getY() <= cm.M(48.0f) + a.getCurrentActionBarHeight()) {
                return true;
            }
        }
        return this.a.getCurrentPosition() == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h = i2;
        this.n = i4;
        this.c.setTranslationY(zh0.h(i2) - cm.M(9.66f));
        this.d.getLayoutParams().height = cm.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            yc3 yc3Var = (yc3) it.next();
            bd3 bd3Var = yc3Var.A3;
            zh0.i(yc3Var, bd3Var.h, bd3Var.n, cm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            v18.e().k(v18.w4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
