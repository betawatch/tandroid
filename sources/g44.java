// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g44 extends c38 {
    public final /* synthetic */ m54 c;

    public g44(m54 m54Var) {
        this.c = m54Var;
    }

    @Override // c38
    public final void a(fsc fscVar, Object obj) {
        fscVar.removeView((View) obj);
    }

    @Override // c38
    public final int b() {
        return this.c.e.size();
    }

    @Override // c38
    public final CharSequence d(int i) {
        if (i == 0) {
            return fi6.M0(2131751155, null);
        }
        if (i == 1) {
            return fi6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return fi6.M0(2131754751, null);
    }

    @Override // c38
    public final Object e(fsc fscVar, int i) {
        FrameLayout frameLayout = ((i54) this.c.e.get(i)).b;
        fscVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // c38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
