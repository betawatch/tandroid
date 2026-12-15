// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kqb implements ky7, my7 {
    public final /* synthetic */ mqb a;

    @Override // ky7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // my7
    public final void k(oy7 oy7Var, int i) {
        mqb mqbVar = this.a;
        mqbVar.b();
        goa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", goa.n1).apply();
        mqbVar.invalidate();
        try {
            oy7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
