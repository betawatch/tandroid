// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f67 extends elc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ z67 b;

    public f67(z67 z67Var, Context context) {
        this.b = z67Var;
        this.a = context;
    }

    @Override // elc
    public final View d(int i) {
        return new t67(this.b, this.a, i);
    }

    @Override // elc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // elc
    public final int h(int i) {
        return ((w67) this.b.e.a.get(i)).a;
    }
}
