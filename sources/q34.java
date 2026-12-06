// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q34 extends h18 {
    public final /* synthetic */ w44 c;

    public q34(w44 w44Var) {
        this.c = w44Var;
    }

    @Override // h18
    public final void a(cqc cqcVar, Object obj) {
        cqcVar.removeView((View) obj);
    }

    @Override // h18
    public final int b() {
        return this.c.e.size();
    }

    @Override // h18
    public final CharSequence d(int i) {
        if (i == 0) {
            return fg6.M0(2131751154, null);
        }
        if (i == 1) {
            return fg6.M0(2131754875, null);
        }
        if (i != 2) {
            return null;
        }
        return fg6.M0(2131754751, null);
    }

    @Override // h18
    public final Object e(cqc cqcVar, int i) {
        FrameLayout frameLayout = ((s44) this.c.e.get(i)).b;
        cqcVar.addView(frameLayout);
        return frameLayout;
    }

    @Override // h18
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
