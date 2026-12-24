// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mi7 extends r5d {
    public final /* synthetic */ Context a;
    public final /* synthetic */ gj7 b;

    public mi7(gj7 gj7Var, Context context) {
        this.b = gj7Var;
        this.a = context;
    }

    @Override // r5d
    public final View d(int i) {
        return new aj7(this.b, this.a, i);
    }

    @Override // r5d
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // r5d
    public final int h(int i) {
        return ((dj7) this.b.e.a.get(i)).a;
    }
}
