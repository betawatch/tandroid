// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d84 extends ib8 {
    public final /* synthetic */ j94 c;

    public d84(j94 j94Var) {
        this.c = j94Var;
    }

    @Override // ib8
    public final void a(poe poeVar, Object obj) {
        poeVar.removeView((View) obj);
    }

    @Override // ib8
    public final int b() {
        return this.c.e.size();
    }

    @Override // ib8
    public final CharSequence d(int i) {
        if (i == 0) {
            return qo6.M0(2131751119, null);
        }
        if (i == 1) {
            return qo6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return qo6.M0(2131754751, null);
    }

    @Override // ib8
    public final Object e(poe poeVar, int i) {
        FrameLayout frameLayout = ((f94) this.c.e.get(i)).b;
        poeVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // ib8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
