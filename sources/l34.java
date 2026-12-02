// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class l34 extends tz7 {
    public final /* synthetic */ r44 c;

    public l34(r44 r44Var) {
        this.c = r44Var;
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
            return pf6.M0(2131751153, null);
        }
        if (i == 1) {
            return pf6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return pf6.M0(2131754751, null);
    }

    @Override // tz7
    public final Object e(goc gocVar, int i) {
        FrameLayout frameLayout = ((n44) this.c.e.get(i)).b;
        gocVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // tz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
