// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oh7 extends ine {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ji7 b;

    public oh7(ji7 ji7Var, Context context) {
        this.b = ji7Var;
        this.a = context;
    }

    @Override // ine
    public final View d(int i) {
        return new di7(this.b, this.a, i);
    }

    @Override // ine
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // ine
    public final int h(int i) {
        return ((gi7) this.b.e.a.get(i)).a;
    }
}
