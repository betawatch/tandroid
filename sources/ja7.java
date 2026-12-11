// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ja7 extends uqc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ eb7 b;

    public ja7(eb7 eb7Var, Context context) {
        this.b = eb7Var;
        this.a = context;
    }

    @Override // uqc
    public final View d(int i) {
        return new ya7(this.b, this.a, i);
    }

    @Override // uqc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // uqc
    public final int h(int i) {
        return ((bb7) this.b.e.a.get(i)).a;
    }
}
