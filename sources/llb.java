// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class llb implements ku7, mu7 {
    public final /* synthetic */ nlb a;

    @Override // ku7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // mu7
    public final void e(ou7 ou7Var, int i) {
        nlb nlbVar = this.a;
        nlbVar.b();
        vja.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", vja.n1).apply();
        nlbVar.invalidate();
        try {
            ou7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
