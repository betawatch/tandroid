// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class m97 extends dqc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ga7 b;

    public m97(ga7 ga7Var, Context context) {
        this.b = ga7Var;
        this.a = context;
    }

    @Override // dqc
    public final View d(int i) {
        return new aa7(this.b, this.a, i);
    }

    @Override // dqc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // dqc
    public final int h(int i) {
        return ((da7) this.b.e.a.get(i)).a;
    }
}
