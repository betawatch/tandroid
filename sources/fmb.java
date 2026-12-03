// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fmb implements bv7, dv7 {
    public final /* synthetic */ hmb a;

    @Override // bv7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // dv7
    public final void e(fv7 fv7Var, int i) {
        hmb hmbVar = this.a;
        hmbVar.b();
        mka.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", mka.m1).apply();
        hmbVar.invalidate();
        try {
            fv7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
