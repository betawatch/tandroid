// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga1 implements vkc, wkc, ty7 {
    public final /* synthetic */ ta1 a;

    public /* synthetic */ ga1(ta1 ta1Var) {
        this.a = ta1Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        return this.a.onInsetsInternal(view, kbdVar);
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = ggcVar.H;
        if (obj instanceof qa1) {
            this.a.b0(((qa1) obj).c, (pa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.k0((ggc) obj, (View) obj2);
    }
}
