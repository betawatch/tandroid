// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gkb implements gt7, it7 {
    public final /* synthetic */ ikb a;

    @Override // gt7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // it7
    public final void e(kt7 kt7Var, int i) {
        ikb ikbVar = this.a;
        ikbVar.b();
        qia.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", qia.n1).apply();
        ikbVar.invalidate();
        try {
            kt7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
