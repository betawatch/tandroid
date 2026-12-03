// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp2 implements oic, pic, lw7, gj7 {
    public final /* synthetic */ np2 a;

    public /* synthetic */ kp2(np2 np2Var) {
        this.a = np2Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(cecVar, view));
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((cec) obj);
    }

    @Override // gj7
    public final void i(boolean z) {
        np2 np2Var = this.a;
        np2Var.finishFragment();
        np2Var.getNotificationCenter().k(es7.J2, Long.valueOf(-np2Var.c), null, np2Var.J, Boolean.valueOf(z));
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        fu5 f = e9dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return e9d.b;
    }
}
