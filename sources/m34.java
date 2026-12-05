// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class m34 extends a18 {
    public final /* synthetic */ s44 c;

    public m34(s44 s44Var) {
        this.c = s44Var;
    }

    @Override // a18
    public final void a(vpc vpcVar, Object obj) {
        vpcVar.removeView((View) obj);
    }

    @Override // a18
    public final int b() {
        return this.c.e.size();
    }

    @Override // a18
    public final CharSequence d(int i) {
        if (i == 0) {
            return ag6.M0(2131751153, null);
        }
        if (i == 1) {
            return ag6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return ag6.M0(2131754751, null);
    }

    @Override // a18
    public final Object e(vpc vpcVar, int i) {
        FrameLayout frameLayout = ((o44) this.c.e.get(i)).b;
        vpcVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // a18
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
