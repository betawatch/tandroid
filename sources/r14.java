// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r14 extends rw7 {
    public final /* synthetic */ x24 c;

    public r14(x24 x24Var) {
        this.c = x24Var;
    }

    @Override // rw7
    public final void a(wkc wkcVar, Object obj) {
        wkcVar.removeView((View) obj);
    }

    @Override // rw7
    public final int b() {
        return this.c.e.size();
    }

    @Override // rw7
    public final CharSequence d(int i) {
        if (i == 0) {
            return sc6.M0(2131751153, null);
        }
        if (i == 1) {
            return sc6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return sc6.M0(2131754751, null);
    }

    @Override // rw7
    public final Object e(wkc wkcVar, int i) {
        FrameLayout frameLayout = ((t24) this.c.e.get(i)).b;
        wkcVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // rw7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
