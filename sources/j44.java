// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j44 extends k38 {
    public final /* synthetic */ p54 c;

    public j44(p54 p54Var) {
        this.c = p54Var;
    }

    @Override // k38
    public final void a(rsc rscVar, Object obj) {
        rscVar.removeView((View) obj);
    }

    @Override // k38
    public final int b() {
        return this.c.e.size();
    }

    @Override // k38
    public final CharSequence d(int i) {
        if (i == 0) {
            return ki6.M0(2131751155, null);
        }
        if (i == 1) {
            return ki6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return ki6.M0(2131754751, null);
    }

    @Override // k38
    public final Object e(rsc rscVar, int i) {
        FrameLayout frameLayout = ((l54) this.c.e.get(i)).b;
        rscVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // k38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
