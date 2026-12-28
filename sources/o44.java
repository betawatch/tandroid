// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o44 extends p38 {
    public final /* synthetic */ t54 c;

    public o44(t54 t54Var) {
        this.c = t54Var;
    }

    @Override // p38
    public final void a(dff dffVar, Object obj) {
        dffVar.removeView((View) obj);
    }

    @Override // p38
    public final int b() {
        return this.c.e.size();
    }

    @Override // p38
    public final CharSequence d(int i) {
        if (i == 0) {
            return ki6.M0(2131751119, null);
        }
        if (i == 1) {
            return ki6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return ki6.M0(2131754751, null);
    }

    @Override // p38
    public final Object e(dff dffVar, int i) {
        FrameLayout frameLayout = ((p54) this.c.e.get(i)).b;
        dffVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // p38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
