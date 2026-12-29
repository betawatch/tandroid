// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p44 extends i58 {
    public final /* synthetic */ u54 c;

    public p44(u54 u54Var) {
        this.c = u54Var;
    }

    @Override // i58
    public final void a(ajf ajfVar, Object obj) {
        ajfVar.removeView((View) obj);
    }

    @Override // i58
    public final int b() {
        return this.c.e.size();
    }

    @Override // i58
    public final CharSequence d(int i) {
        if (i == 0) {
            return fj6.M0(2131751119, null);
        }
        if (i == 1) {
            return fj6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return fj6.M0(2131754751, null);
    }

    @Override // i58
    public final Object e(ajf ajfVar, int i) {
        FrameLayout frameLayout = ((q54) this.c.e.get(i)).b;
        ajfVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // i58
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
