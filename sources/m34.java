// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m34 extends tz7 {
    public final /* synthetic */ s44 c;

    public m34(s44 s44Var) {
        this.c = s44Var;
    }

    @Override // tz7
    public final void a(goc gocVar, Object obj) {
        gocVar.removeView((View) obj);
    }

    @Override // tz7
    public final int b() {
        return this.c.e.size();
    }

    @Override // tz7
    public final CharSequence d(int i) {
        if (i == 0) {
            return qf6.M0(2131751153, null);
        }
        if (i == 1) {
            return qf6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return qf6.M0(2131754751, null);
    }

    @Override // tz7
    public final Object e(goc gocVar, int i) {
        FrameLayout frameLayout = ((o44) this.c.e.get(i)).b;
        gocVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // tz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
