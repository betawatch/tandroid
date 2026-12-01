// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class r24 extends cz7 {
    public final /* synthetic */ x34 c;

    public r24(x34 x34Var) {
        this.c = x34Var;
    }

    @Override // cz7
    public final void a(hnc hncVar, Object obj) {
        hncVar.removeView((View) obj);
    }

    @Override // cz7
    public final int b() {
        return this.c.e.size();
    }

    @Override // cz7
    public final CharSequence d(int i) {
        if (i == 0) {
            return ve6.M0(2131751153, null);
        }
        if (i == 1) {
            return ve6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return ve6.M0(2131754751, null);
    }

    @Override // cz7
    public final Object e(hnc hncVar, int i) {
        FrameLayout frameLayout = ((t34) this.c.e.get(i)).b;
        hncVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // cz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
