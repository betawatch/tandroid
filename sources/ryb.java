// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ryb implements o48, q48 {
    public final /* synthetic */ tyb a;

    @Override // o48
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // q48
    public final void h(s48 s48Var, int i) {
        tyb tybVar = this.a;
        tybVar.b();
        hwa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", hwa.n1).apply();
        tybVar.invalidate();
        try {
            s48Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
