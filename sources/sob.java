// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sob implements kx7, mx7 {
    public final /* synthetic */ uob a;

    @Override // kx7
    public final String d(int i) {
        return this.a.n[i];
    }

    @Override // mx7
    public final void i(ox7 ox7Var, int i) {
        uob uobVar = this.a;
        uobVar.b();
        uma.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", uma.m1).apply();
        uobVar.invalidate();
        try {
            ox7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
