// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja1 implements anc, bnc, yz7 {
    public final /* synthetic */ wa1 a;

    public /* synthetic */ ja1(wa1 wa1Var) {
        this.a = wa1Var;
    }

    @Override // bnc
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = kicVar.H;
        if (obj instanceof ta1) {
            this.a.b0(((ta1) obj).c, (sa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.k0((kic) obj, (View) obj2);
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        return this.a.onInsetsInternal(view, rddVar);
    }
}
