// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class b97 extends ooc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ v97 b;

    public b97(v97 v97Var, Context context) {
        this.b = v97Var;
        this.a = context;
    }

    @Override // ooc
    public final View d(int i) {
        return new p97(this.b, this.a, i);
    }

    @Override // ooc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // ooc
    public final int h(int i) {
        return ((s97) this.b.e.a.get(i)).a;
    }
}
