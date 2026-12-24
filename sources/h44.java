// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class h44 extends y48 {
    public final /* synthetic */ n54 c;

    public h44(n54 n54Var) {
        this.c = n54Var;
    }

    @Override // y48
    public final void a(yvc yvcVar, Object obj) {
        yvcVar.removeView((View) obj);
    }

    @Override // y48
    public final int b() {
        return this.c.e.size();
    }

    @Override // y48
    public final CharSequence d(int i) {
        if (i == 0) {
            return wi6.M0(2131751152, null);
        }
        if (i == 1) {
            return wi6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return wi6.M0(2131754751, null);
    }

    @Override // y48
    public final Object e(yvc yvcVar, int i) {
        FrameLayout frameLayout = ((j54) this.c.e.get(i)).b;
        yvcVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // y48
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
