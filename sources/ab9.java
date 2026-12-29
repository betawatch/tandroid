// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab9 implements sbf, tbf {
    public final /* synthetic */ fb9 a;

    public /* synthetic */ ab9(fb9 fb9Var) {
        this.a = fb9Var;
    }

    @Override // tbf
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (v6fVar.a == 16) {
            Object obj = v6fVar.H;
            if (!(obj instanceof ib9) || !((ib9) obj).g) {
                this.a.q0(v6fVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.o0((v6f) obj, (View) obj2);
    }
}
