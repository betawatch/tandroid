// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa1 implements sbf, tbf, t18 {
    public final /* synthetic */ ab1 a;

    public /* synthetic */ pa1(ab1 ab1Var) {
        this.a = ab1Var;
    }

    @Override // tbf
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = v6fVar.H;
        if (obj instanceof xa1) {
            this.a.i0(((xa1) obj).c, (wa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.r0((v6f) obj, (View) obj2);
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        return this.a.onInsetsInternal(view, b4gVar);
    }
}
