// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j84 extends mb8 {
    public final /* synthetic */ p94 c;

    public j84(p94 p94Var) {
        this.c = p94Var;
    }

    @Override // mb8
    public final void a(j5d j5dVar, Object obj) {
        j5dVar.removeView((View) obj);
    }

    @Override // mb8
    public final int b() {
        return this.c.e.size();
    }

    @Override // mb8
    public final CharSequence d(int i) {
        if (i == 0) {
            return xo6.M0(2131751119, null);
        }
        if (i == 1) {
            return xo6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return xo6.M0(2131754751, null);
    }

    @Override // mb8
    public final Object e(j5d j5dVar, int i) {
        FrameLayout frameLayout = ((l94) this.c.e.get(i)).b;
        j5dVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // mb8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
