// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mlb implements lu7, nu7 {
    public final /* synthetic */ olb a;

    @Override // lu7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // nu7
    public final void e(pu7 pu7Var, int i) {
        olb olbVar = this.a;
        olbVar.b();
        wja.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", wja.n1).apply();
        olbVar.invalidate();
        try {
            pu7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
