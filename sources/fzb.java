// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fzb implements k58, m58 {
    public final /* synthetic */ hzb a;

    @Override // k58
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // m58
    public final void f(o58 o58Var, int i) {
        hzb hzbVar = this.a;
        hzbVar.b();
        pwa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", pwa.n1).apply();
        hzbVar.invalidate();
        try {
            o58Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
