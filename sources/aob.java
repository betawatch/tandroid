// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class aob implements sw7, uw7 {
    public final /* synthetic */ cob a;

    @Override // sw7
    public final String d(int i) {
        return this.a.n[i];
    }

    @Override // uw7
    public final void h(ww7 ww7Var, int i) {
        cob cobVar = this.a;
        cobVar.b();
        fma.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", fma.m1).apply();
        cobVar.invalidate();
        try {
            ww7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
