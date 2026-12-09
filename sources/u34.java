// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u34 extends m28 {
    public final /* synthetic */ a54 c;

    public u34(a54 a54Var) {
        this.c = a54Var;
    }

    @Override // m28
    public final void a(wqc wqcVar, Object obj) {
        wqcVar.removeView((View) obj);
    }

    @Override // m28
    public final int b() {
        return this.c.e.size();
    }

    @Override // m28
    public final CharSequence d(int i) {
        if (i == 0) {
            return kh6.M0(2131751154, null);
        }
        if (i == 1) {
            return kh6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return kh6.M0(2131754751, null);
    }

    @Override // m28
    public final Object e(wqc wqcVar, int i) {
        FrameLayout frameLayout = ((w44) this.c.e.get(i)).b;
        wqcVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // m28
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
