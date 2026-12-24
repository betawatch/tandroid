// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t0c implements d68, f68 {
    public final /* synthetic */ v0c a;

    @Override // d68
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // f68
    public final void g(h68 h68Var, int i) {
        v0c v0cVar = this.a;
        v0cVar.b();
        yxa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", yxa.n1).apply();
        v0cVar.invalidate();
        try {
            h68Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
