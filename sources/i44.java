// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i44 extends g38 {
    public final /* synthetic */ o54 c;

    public i44(o54 o54Var) {
        this.c = o54Var;
    }

    @Override // g38
    public final void a(nsc nscVar, Object obj) {
        nscVar.removeView((View) obj);
    }

    @Override // g38
    public final int b() {
        return this.c.e.size();
    }

    @Override // g38
    public final CharSequence d(int i) {
        if (i == 0) {
            return hi6.M0(2131751155, null);
        }
        if (i == 1) {
            return hi6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return hi6.M0(2131754751, null);
    }

    @Override // g38
    public final Object e(nsc nscVar, int i) {
        FrameLayout frameLayout = ((k54) this.c.e.get(i)).b;
        nscVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // g38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
