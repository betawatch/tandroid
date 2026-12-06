// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba1 implements kkc, lkc, by7 {
    public final /* synthetic */ oa1 a;

    public /* synthetic */ ba1(oa1 oa1Var) {
        this.a = oa1Var;
    }

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = yfcVar.H;
        if (obj instanceof la1) {
            this.a.a0(((la1) obj).c, (ka1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((yfc) obj, (View) obj2);
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        return this.a.onInsetsInternal(view, zadVar);
    }
}
