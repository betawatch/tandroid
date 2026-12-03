// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class emb implements av7, cv7 {
    public final /* synthetic */ gmb a;

    @Override // av7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // cv7
    public final void e(ev7 ev7Var, int i) {
        gmb gmbVar = this.a;
        gmbVar.b();
        lka.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", lka.m1).apply();
        gmbVar.invalidate();
        try {
            ev7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
