// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0c implements y58, a68 {
    public final /* synthetic */ o0c a;

    @Override // y58
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // a68
    public final void f(c68 c68Var, int i) {
        o0c o0cVar = this.a;
        o0cVar.b();
        pxa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", pxa.n1).apply();
        o0cVar.invalidate();
        try {
            c68Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
