// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h84 extends na8 {
    public final /* synthetic */ n94 c;

    public h84(n94 n94Var) {
        this.c = n94Var;
    }

    @Override // na8
    public final void a(y3d y3dVar, Object obj) {
        y3dVar.removeView((View) obj);
    }

    @Override // na8
    public final int b() {
        return this.c.e.size();
    }

    @Override // na8
    public final CharSequence d(int i) {
        if (i == 0) {
            return uo6.M0(2131751119, null);
        }
        if (i == 1) {
            return uo6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return uo6.M0(2131754751, null);
    }

    @Override // na8
    public final Object e(y3d y3dVar, int i) {
        FrameLayout frameLayout = ((j94) this.c.e.get(i)).b;
        y3dVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // na8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
