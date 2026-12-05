// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class snb implements lw7, nw7 {
    public final /* synthetic */ unb a;

    @Override // lw7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // nw7
    public final void i(pw7 pw7Var, int i) {
        unb unbVar = this.a;
        unbVar.b();
        tla.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", tla.m1).apply();
        unbVar.invalidate();
        try {
            pw7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
