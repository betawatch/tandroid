// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jjb implements js7, ls7 {
    public final /* synthetic */ ljb a;

    @Override // js7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // ls7
    public final void e(ns7 ns7Var, int i) {
        ljb ljbVar = this.a;
        ljbVar.b();
        rha.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", rha.n1).apply();
        ljbVar.invalidate();
        try {
            ns7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
