// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s34 extends b28 {
    public final /* synthetic */ y44 c;

    public s34(y44 y44Var) {
        this.c = y44Var;
    }

    @Override // b28
    public final void a(mqc mqcVar, Object obj) {
        mqcVar.removeView((View) obj);
    }

    @Override // b28
    public final int b() {
        return this.c.e.size();
    }

    @Override // b28
    public final CharSequence d(int i) {
        if (i == 0) {
            return jh6.M0(2131751155, null);
        }
        if (i == 1) {
            return jh6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return jh6.M0(2131754751, null);
    }

    @Override // b28
    public final Object e(mqc mqcVar, int i) {
        FrameLayout frameLayout = ((u44) this.c.e.get(i)).b;
        mqcVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // b28
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
