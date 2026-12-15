// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dqb implements hy7, jy7 {
    public final /* synthetic */ fqb a;

    @Override // hy7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // jy7
    public final void k(ly7 ly7Var, int i) {
        fqb fqbVar = this.a;
        fqbVar.b();
        doa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", doa.n1).apply();
        fqbVar.invalidate();
        try {
            ly7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
