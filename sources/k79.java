// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k79 implements dkc, ekc {
    public final /* synthetic */ q79 a;

    public /* synthetic */ k79(q79 q79Var) {
        this.a = q79Var;
    }

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (rfcVar.a == 16) {
            Object obj = rfcVar.H;
            if (!(obj instanceof t79) || !((t79) obj).g) {
                this.a.i0(rfcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.g0((rfc) obj, (View) obj2);
    }
}
