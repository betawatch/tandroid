// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh9 implements axc, bxc {
    public final /* synthetic */ rh9 a;

    public /* synthetic */ mh9(rh9 rh9Var) {
        this.a = rh9Var;
    }

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (yrcVar.a == 16) {
            Object obj = yrcVar.H;
            if (!(obj instanceof uh9) || !((uh9) obj).g) {
                this.a.p0(yrcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.n0((yrc) obj, (View) obj2);
    }
}
