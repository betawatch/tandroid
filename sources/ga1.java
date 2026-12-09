// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga1 implements elc, flc, gz7 {
    public final /* synthetic */ ta1 a;

    public /* synthetic */ ga1(ta1 ta1Var) {
        this.a = ta1Var;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        return this.a.onInsetsInternal(view, sbdVar);
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((sgc) obj, (View) obj2);
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = sgcVar.H;
        if (obj instanceof qa1) {
            this.a.a0(((qa1) obj).c, (pa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
