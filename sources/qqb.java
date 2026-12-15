// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qqb implements ny7, py7 {
    public final /* synthetic */ sqb a;

    @Override // ny7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // py7
    public final void k(ry7 ry7Var, int i) {
        sqb sqbVar = this.a;
        sqbVar.b();
        joa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", joa.n1).apply();
        sqbVar.invalidate();
        try {
            ry7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
