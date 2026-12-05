// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a9b extends m8b {
    public xp1 E;
    public final int w;
    public final int x;
    public int y;

    public a9b(Context context, int i, int i2, mg0 mg0Var, int i3) {
        super(context, i2, mg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // m8b
    public final void b(o8b o8bVar) {
        int i;
        if (o8bVar == null || (i = this.y) < 0) {
            return;
        }
        o8bVar.a(this.w, this.x, i, this.E);
    }
}
