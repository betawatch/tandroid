// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oob implements sy7, uy7 {
    public final /* synthetic */ qob a;

    @Override // sy7
    public final String b(int i) {
        return this.a.n[i];
    }

    @Override // uy7
    public final void f(wy7 wy7Var, int i) {
        qob qobVar = this.a;
        qobVar.b();
        fna.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", fna.n1).apply();
        qobVar.invalidate();
        try {
            wy7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
