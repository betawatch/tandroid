// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mzb implements p58, r58 {
    public final /* synthetic */ ozb a;

    @Override // p58
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // r58
    public final void g(t58 t58Var, int i) {
        ozb ozbVar = this.a;
        ozbVar.b();
        xwa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", xwa.n1).apply();
        ozbVar.invalidate();
        try {
            t58Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
