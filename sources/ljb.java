// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ljb implements rv7, tv7 {
    public final /* synthetic */ njb a;

    @Override // rv7
    public final String b(int i) {
        return this.a.n[i];
    }

    @Override // tv7
    public final void f(vv7 vv7Var, int i) {
        njb njbVar = this.a;
        njbVar.b();
        oia.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", oia.n1).apply();
        njbVar.invalidate();
        try {
            vv7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
