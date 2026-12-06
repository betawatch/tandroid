// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s97 extends kqc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ma7 b;

    public s97(ma7 ma7Var, Context context) {
        this.b = ma7Var;
        this.a = context;
    }

    @Override // kqc
    public final View d(int i) {
        return new ga7(this.b, this.a, i);
    }

    @Override // kqc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // kqc
    public final int h(int i) {
        return ((ja7) this.b.e.a.get(i)).a;
    }
}
