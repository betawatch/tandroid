// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d14 extends iy7 {
    public final /* synthetic */ d24 c;

    public d14(d24 d24Var) {
        this.c = d24Var;
    }

    @Override // iy7
    public final void a(drf drfVar, Object obj) {
        drfVar.removeView((View) obj);
    }

    @Override // iy7
    public final int b() {
        return this.c.e.size();
    }

    @Override // iy7
    public final CharSequence d(int i) {
        if (i == 0) {
            return md6.M0(2131751119, null);
        }
        if (i == 1) {
            return md6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return md6.M0(2131754751, null);
    }

    @Override // iy7
    public final Object e(drf drfVar, int i) {
        FrameLayout frameLayout = ((a24) this.c.e.get(i)).b;
        drfVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // iy7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
