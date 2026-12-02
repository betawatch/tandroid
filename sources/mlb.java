// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
