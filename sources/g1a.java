// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class g1a implements zv7 {
    public final h1a a;
    public final x1c b;

    public g1a(h1a h1aVar, x1c x1cVar) {
        this.a = h1aVar;
        this.b = x1cVar;
    }

    @Override // zv7
    public final Layout a() {
        w1c w1cVar = this.b.b;
        if (w1cVar == null) {
            return null;
        }
        return w1cVar.a();
    }

    @Override // zv7
    public final boolean e() {
        return this.a.Q;
    }

    @Override // zv7
    public final View f() {
        return null;
    }

    @Override // zv7
    public final String g() {
        return this.a.P;
    }
}
