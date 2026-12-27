// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c84 extends ia8 {
    public final /* synthetic */ i94 c;

    public c84(i94 i94Var) {
        this.c = i94Var;
    }

    @Override // ia8
    public final void a(ane aneVar, Object obj) {
        aneVar.removeView((View) obj);
    }

    @Override // ia8
    public final int b() {
        return this.c.e.size();
    }

    @Override // ia8
    public final CharSequence d(int i) {
        if (i == 0) {
            return oo6.M0(2131751119, null);
        }
        if (i == 1) {
            return oo6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return oo6.M0(2131754751, null);
    }

    @Override // ia8
    public final Object e(ane aneVar, int i) {
        FrameLayout frameLayout = ((e94) this.c.e.get(i)).b;
        aneVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // ia8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
